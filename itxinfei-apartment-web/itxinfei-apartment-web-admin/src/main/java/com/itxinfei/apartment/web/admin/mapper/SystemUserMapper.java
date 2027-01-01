package com.itxinfei.apartment.web.admin.mapper;

import com.itxinfei.apartment.model.entity.SystemUser;
import com.itxinfei.apartment.web.admin.vo.apartment.ApartmentItemVo;
import com.itxinfei.apartment.web.admin.vo.apartment.ApartmentQueryVo;
import com.itxinfei.apartment.web.admin.vo.system.user.SystemUserItemVo;
import com.itxinfei.apartment.web.admin.vo.system.user.SystemUserQueryVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【system_user(员工信息表)】的数据库操作Mapper
* @createDate 2023-07-24 15:48:00
* @Entity com.itxinfei.apartment.model.SystemUser
*/
public interface SystemUserMapper extends BaseMapper<SystemUser> {
    IPage<SystemUserItemVo> systemUserPage(IPage<SystemUserItemVo> page,@Param("queryVo") SystemUserQueryVo queryVo);

}




