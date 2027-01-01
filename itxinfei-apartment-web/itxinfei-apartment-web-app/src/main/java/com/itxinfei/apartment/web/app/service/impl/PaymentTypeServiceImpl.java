package com.itxinfei.apartment.web.app.service.impl;

import com.itxinfei.apartment.model.entity.PaymentType;
import com.itxinfei.apartment.web.app.mapper.PaymentTypeMapper;
import com.itxinfei.apartment.web.app.service.PaymentTypeService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【payment_type(支付方式表)】的数据库操作Service实现
* @createDate 2023-07-26 11:12:39
*/
@Service
public class PaymentTypeServiceImpl extends ServiceImpl<PaymentTypeMapper, PaymentType>
    implements PaymentTypeService{
    @Autowired
    private PaymentTypeMapper paymentTypeMapper;
    @Override
    public List<PaymentType> selectListByRoomId(Long id) {
        return paymentTypeMapper.selectListByRoomId(id);
    }

    @Override
    public PaymentType selectPaymentTypeById(Long paymentTypeId) {
        return paymentTypeMapper.selectPaymentTypeById(paymentTypeId);
    }

    @Override
    public List<PaymentType> listByRoomId(Long id) {
        return paymentTypeMapper.selectListByRoomId(id);
    }
}




