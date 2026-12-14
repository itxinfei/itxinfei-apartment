package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.web.app.vo.user.LoginVo;
import com.itxinfei.apartment.web.app.vo.user.UserInfoVo;

public interface LoginService {


    void sendCode(String phone);

    String login(LoginVo loginVo);

    UserInfoVo getUserInfoId(Long userId);
}
