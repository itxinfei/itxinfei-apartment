package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.model.entity.ApartmentInfo;
import com.itxinfei.apartment.web.app.vo.apartment.ApartmentDetailVo;
import com.itxinfei.apartment.web.app.vo.apartment.ApartmentItemVo;
import com.baomidou.mybatisplus.spring.service.IService;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【apartment_info(公寓信息表)】的数据库操作Service
* @createDate 2023-07-26 11:12:39
*/
public interface ApartmentInfoService extends IService<ApartmentInfo> {

    ApartmentItemVo getApartmentItemVoById(Long apartmentId);

    ApartmentDetailVo getApartmentDetailById(Long id);

    ApartmentInfo selectApartmentById(Long apartmentId);
}
