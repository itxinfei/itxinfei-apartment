package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.model.entity.LabelInfo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【label_info(标签信息表)】的数据库操作Service
* @createDate 2023-07-26 11:12:39
*/
public interface LabelInfoService extends IService<LabelInfo> {

    List<LabelInfo> selectListByRoomId(Long id);

    List<LabelInfo> selectListByApartmentId(Long id);
}
