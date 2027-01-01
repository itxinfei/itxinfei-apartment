package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.ApartmentFeeValue;
import com.itxinfei.apartment.web.admin.vo.fee.FeeValueVo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【apartment_fee_value(公寓&杂费关联表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface ApartmentFeeValueService extends IService<ApartmentFeeValue> {

    List<FeeValueVo> selectListByApartmentId(Long id);
}
