package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.FacilityInfo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【facility_info(配套信息表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface FacilityInfoService extends IService<FacilityInfo> {

    List<FacilityInfo> selectListByRoomId(Long id);
}
