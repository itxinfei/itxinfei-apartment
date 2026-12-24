package com.itxinfei.apartment.web.admin.custom.interceptor;
import com.itxinfei.apartment.context.LoginUserContext;

import com.itxinfei.apartment.common.exception.LeaseException;
import com.itxinfei.apartment.common.result.ResultCodeEnum;
import com.itxinfei.apartment.common.utils.JwtUtil;
import com.itxinfei.apartment.common.utils.ThreadLocalUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Created with IntelliJ IDEA.
 *
 * @Author: itxinfei
 * @Date: 2024/01/25/11:31
 * @Description:
 */
@Component
@Slf4j
public class AuthenticationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String token = request.getHeader("access_token");

        if (StringUtils.isBlank(token)){
            //没有牌
            throw  new LeaseException(ResultCodeEnum.ADMIN_LOGIN_AUTH);
        }

        String username = (String) JwtUtil.parseToken(token).get("username");

        ThreadLocalUtils.put(username);

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        LoginUserContext.clear();
    }
}