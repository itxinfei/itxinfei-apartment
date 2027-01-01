package com.itxinfei.apartment.web.app.mapper;

import com.itxinfei.apartment.model.entity.ViewAppointment;
import com.itxinfei.apartment.web.app.vo.appointment.AppointmentItemVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【view_appointment(预约看房信息表)】的数据库操作Mapper
* @createDate 2023-07-26 11:12:39
* @Entity com.itxinfei.apartment.model.entity.ViewAppointment
*/
public interface ViewAppointmentMapper extends BaseMapper<ViewAppointment> {


    List<AppointmentItemVo> listAppointmentItemByUserId(Long userId);
}




