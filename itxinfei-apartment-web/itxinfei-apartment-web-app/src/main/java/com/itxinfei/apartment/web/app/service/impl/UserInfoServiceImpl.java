package com.itxinfei.apartment.web.app.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.apartment.model.entity.UserInfo;
import com.itxinfei.apartment.web.app.service.UserInfoService;
import com.itxinfei.apartment.web.app.mapper.UserInfoMapper;
import org.springframework.stereotype.Service;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【user_info(用户信息表)】的数据库操作Service实现
* @createDate 2023-07-26 11:12:39
*/
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo>
    implements UserInfoService{

}




