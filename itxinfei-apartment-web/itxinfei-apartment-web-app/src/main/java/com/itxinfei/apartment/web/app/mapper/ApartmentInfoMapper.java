package com.itxinfei.apartment.web.app.mapper;

import com.itxinfei.apartment.model.entity.ApartmentInfo;
import com.itxinfei.apartment.web.app.vo.apartment.ApartmentItemVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.math.BigDecimal;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【apartment_info(公寓信息表)】的数据库操作Mapper
* @createDate 2023-07-26 11:12:39
* @Entity com.itxinfei.apartment.model.entity.ApartmentInfo
*/
public interface ApartmentInfoMapper extends BaseMapper<ApartmentInfo> {


    ApartmentInfo selectApartmentById(Long id);

    ApartmentInfo selectApartmentDetailedById(Long id);
}




