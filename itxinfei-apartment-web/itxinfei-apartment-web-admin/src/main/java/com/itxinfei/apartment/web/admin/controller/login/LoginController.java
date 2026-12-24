package com.itxinfei.apartment.web.admin.controller.login;


import com.itxinfei.apartment.common.exception.LeaseException;
import com.itxinfei.apartment.common.result.Result;
import com.itxinfei.apartment.common.result.ResultCodeEnum;
import com.itxinfei.apartment.common.utils.JwtUtil;
import com.itxinfei.apartment.context.LoginUserContext;
import com.itxinfei.apartment.web.admin.service.LoginService;
import com.itxinfei.apartment.web.admin.vo.login.CaptchaVo;
import com.itxinfei.apartment.web.admin.vo.login.LoginVo;
import com.itxinfei.apartment.web.admin.vo.system.user.SystemUserInfoVo;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "后台管理系统登录管理")
@RestController
@RequestMapping("/admin")
public class LoginController {

    @Autowired
    LoginService loginService;

    /**
    * @Description:
     *
     * http://www.yzcopen.com/img/imgbase64
    * @Param: []
    * @return: com.itxinfei.apartment.common.result.Result<com.itxinfei.apartment.web.admin.vo.login.CaptchaVo>
    * @Author: itxinfei
    * @Date: 2024/1/25
    */
    @Operation(summary = "获取图形验证码")
    @GetMapping("login/captcha")
    public Result<CaptchaVo> getCaptcha() {
        CaptchaVo captcha = loginService.getCaptcha();
        return Result.ok(captcha);
    }

    @Operation(summary = "登录")
    @PostMapping("login")
    public Result<String> login(@RequestBody LoginVo loginVo) {
        String token = loginService.login(loginVo);
        return Result.ok(token);
    }

    @Operation(summary = "获取登陆用户个人信息")
    @GetMapping("info")
    public Result<SystemUserInfoVo> info(@RequestHeader("access_token")String accountToken) {

        if (StringUtils.isBlank(accountToken)) {
            throw new LeaseException(ResultCodeEnum.ADMIN_LOGIN_AUTH);
        }

        SystemUserInfoVo systemUserInfoVo = loginService.info(accountToken);

        return Result.ok(systemUserInfoVo);
    }
}