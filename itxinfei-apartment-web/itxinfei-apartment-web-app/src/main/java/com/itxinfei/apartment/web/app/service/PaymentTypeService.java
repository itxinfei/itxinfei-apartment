package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.model.entity.PaymentType;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【payment_type(支付方式表)】的数据库操作Service
* @createDate 2023-07-26 11:12:39
*/
public interface PaymentTypeService extends IService<PaymentType> {


    List<PaymentType> selectListByRoomId(Long id);

    PaymentType selectPaymentTypeById(Long paymentTypeId);

    List<PaymentType> listByRoomId(Long id);
}
