package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.ApartmentLabel;
import com.itxinfei.apartment.model.entity.LabelInfo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【apartment_label(公寓标签关联表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface ApartmentLabelService extends IService<ApartmentLabel> {

    List<LabelInfo> selectListByApartmentId(Long id);
}
