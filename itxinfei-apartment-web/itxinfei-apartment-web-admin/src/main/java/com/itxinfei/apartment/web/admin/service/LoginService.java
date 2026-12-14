package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.web.admin.vo.login.CaptchaVo;
import com.itxinfei.apartment.web.admin.vo.login.LoginVo;
import com.itxinfei.apartment.web.admin.vo.system.user.SystemUserInfoVo;

public interface LoginService {

    CaptchaVo getCaptcha();

    String login(LoginVo loginVo);

    SystemUserInfoVo getSystemUserInfoById(Long userId);

    SystemUserInfoVo info(String accountToken);
}
