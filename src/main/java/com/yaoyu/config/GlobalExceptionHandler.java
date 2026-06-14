package com.yaoyu.config;

import com.yaoyu.common.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;

/**
 * 全局异常处理器
 *
 * 作用：
 * 1. 捕获所有 Controller 层抛出的异常
 * 2. 将数据库触发器的技术性错误转换成用户能看懂的提示
 * 3. 保证所有接口返回格式统一
 *
 * 关键路径：
 * 触发器抛出异常 → MyBatis包装为UncategorizedSQLException → Service层不处理 →
 * Controller层不处理 → GlobalExceptionHandler捕获 →
 * 转换成 Result.error() → 返回给前端
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 【核心】处理 MyBatis 包装的 SQL 异常（触发器异常必经此处）
     *
     * 触发器 SIGNAL SQLSTATE '45000' 被 MyBatis 包装成 UncategorizedSQLException
     * 必须捕获这个类型才能正确拦截触发器错误
     */
    @ExceptionHandler(UncategorizedSQLException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<String> handleUncategorizedSQLException(UncategorizedSQLException e) {
        String message = e.getCause() != null ? e.getCause().getMessage() : e.getMessage();
        return parseAndReturnSQLError(message);
    }

    /**
     * 处理唯一键冲突异常
     * 场景：用户名重复、邮箱重复等
     */
    @ExceptionHandler(DuplicateKeyException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<String> handleDuplicateKeyException(DuplicateKeyException e) {
        String message = e.getMessage();

        if (message != null && message.contains("username")) {
            return Result.error(400, "该用户名已被注册，请更换用户名");
        }

        return Result.error(400, "数据重复，请检查后重试");
    }

    /**
     * 处理原生 SQL 异常（备用，少数情况直接抛出此类型）
     */
    @ExceptionHandler(SQLException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<String> handleSQLException(SQLException e) {
        return parseAndReturnSQLError(e.getMessage());
    }

    /**
     * 内部方法：解析 SQL 错误信息，匹配触发器内容
     *
     * 触发器 1 (check_doctor_capacity) 的 MESSAGE_TEXT:
     *   '该医生今日号源已满，无法预约！'
     *
     * 触发器 2 (prevent_doctor_deletion) 的 MESSAGE_TEXT:
     *   '【报警警告】：该医生尚有未完成的预约记录，禁止执行删除操作！'
     */
    private Result<String> parseAndReturnSQLError(String message) {
        if (message != null) {
            // 来自 appointments 表的 check_doctor_capacity 触发器
            // 匹配关键词：号源已满 + 无法预约
            if (message.contains("号源已满") && message.contains("无法预约")) {
                return Result.error(400, "该医生今日号源已满，无法预约！请选择其他医生或时间");
            }

            // 来自 doctors 表的 prevent_doctor_deletion 触发器
            // 匹配关键词：【报警警告】 前缀
            if (message.contains("【报警警告】")) {
                // 提取【报警警告】： 后面的具体内容
                int startIndex = message.indexOf("】") + 1;
                // 跳过可能的全角冒号
                String detail = message.substring(startIndex).replaceFirst("^\\s*[\uff1a:]", "").trim();
                return Result.error(400, detail.isEmpty() ? "该医生尚有未完成的预约记录，禁止删除" : detail);
            }
        }
        return Result.error(500, "系统繁忙，请稍后重试");
    }

    /**
     * 处理非法参数异常
     */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<String> handleIllegalArgumentException(IllegalArgumentException e) {
        return Result.error(400, e.getMessage());
    }

    /**
     * 兜底处理：捕获所有未被上面处理的异常
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<String> handleException(Exception e) {
        // 生产环境应该记录日志
        System.err.println("系统异常：" + e.getMessage());
        e.printStackTrace();

        return Result.error(500, "系统繁忙，请稍后重试");
    }
}
