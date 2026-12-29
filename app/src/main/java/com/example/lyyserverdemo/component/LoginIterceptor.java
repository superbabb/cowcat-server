package com.example.lyyserverdemo.component;

import androidx.annotation.NonNull;

import com.yanzhenjie.andserver.annotation.Interceptor;
import com.yanzhenjie.andserver.framework.HandlerInterceptor;
import com.yanzhenjie.andserver.framework.handler.RequestHandler;
import com.yanzhenjie.andserver.http.HttpRequest;
import com.yanzhenjie.andserver.http.HttpResponse;

/**
 * 拦截器
 * @author Yingyong Lao
 * 创建时间 2022/5/14 23:06
 * @version 1.0
 */
@Interceptor
public class LoginIterceptor implements HandlerInterceptor {
    public static final String LOGIN_ATTRIBUTE = "USER.LOGIN.SIGN";
    @Override
    public boolean onIntercept(@NonNull HttpRequest request, @NonNull HttpResponse response, @NonNull RequestHandler handler) throws Exception {
        // 局域网使用，不再拦截未登录请求
        return false;
    }
}
