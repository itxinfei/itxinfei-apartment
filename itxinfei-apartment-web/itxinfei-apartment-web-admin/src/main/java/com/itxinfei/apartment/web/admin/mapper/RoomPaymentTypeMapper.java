package com.itxinfei.apartment.web.admin.mapper;

import com.itxinfei.apartment.model.entity.PaymentType;
import com.itxinfei.apartment.model.entity.RoomPaymentType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【room_payment_type(房间&支付方式关联表)】的数据库操作Mapper
* @createDate 2023-07-24 15:48:00
* @Entity com.itxinfei.apartment.model.RoomPaymentType
*/
public interface RoomPaymentTypeMapper extends BaseMapper<RoomPaymentType> {

    List<PaymentType> selectListByRoomId(Long id);
}




