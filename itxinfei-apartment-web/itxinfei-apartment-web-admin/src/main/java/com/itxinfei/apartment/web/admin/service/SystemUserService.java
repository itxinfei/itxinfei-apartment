package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.SystemUser;
import com.itxinfei.apartment.web.admin.vo.system.user.SystemUserItemVo;
import com.itxinfei.apartment.web.admin.vo.system.user.SystemUserQueryVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【system_user(员工信息表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface SystemUserService extends IService<SystemUser> {

    void systemUserPage(Page<SystemUserItemVo> page, SystemUserQueryVo queryVo);

    SystemUserItemVo getSystemUserById(Long id);
}
