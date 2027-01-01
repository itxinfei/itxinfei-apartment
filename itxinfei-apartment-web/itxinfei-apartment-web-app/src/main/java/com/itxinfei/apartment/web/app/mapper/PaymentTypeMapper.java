package com.itxinfei.apartment.web.app.mapper;

import com.itxinfei.apartment.model.entity.PaymentType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【payment_type(支付方式表)】的数据库操作Mapper
* @createDate 2023-07-26 11:12:39
* @Entity com.itxinfei.apartment.model.entity.PaymentType
*/
public interface PaymentTypeMapper extends BaseMapper<PaymentType> {


    List<PaymentType> selectListByRoomId(Long id);

    PaymentType selectPaymentTypeById(Long id);
}




