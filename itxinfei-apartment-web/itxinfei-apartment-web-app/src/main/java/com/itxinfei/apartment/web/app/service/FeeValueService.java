package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.model.entity.FeeValue;
import com.itxinfei.apartment.web.app.vo.fee.FeeValueVo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【fee_value(杂项费用值表)】的数据库操作Service
* @createDate 2023-07-26 11:12:39
*/
public interface FeeValueService extends IService<FeeValue> {

    List<FeeValueVo> selectListByApartmentId(Long apartmentId);
}
