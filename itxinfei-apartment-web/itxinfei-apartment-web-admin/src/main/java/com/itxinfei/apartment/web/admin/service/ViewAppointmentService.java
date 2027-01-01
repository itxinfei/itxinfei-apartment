package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.ViewAppointment;
import com.itxinfei.apartment.web.admin.vo.appointment.AppointmentQueryVo;
import com.itxinfei.apartment.web.admin.vo.appointment.AppointmentVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【view_appointment(预约看房信息表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface ViewAppointmentService extends IService<ViewAppointment> {

    void customAppointmentPage(Page<AppointmentVo> page, AppointmentQueryVo queryVo);
}
