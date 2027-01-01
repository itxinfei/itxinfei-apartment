package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.ApartmentInfo;
import com.itxinfei.apartment.web.admin.vo.apartment.ApartmentDetailVo;
import com.itxinfei.apartment.web.admin.vo.apartment.ApartmentItemVo;
import com.itxinfei.apartment.web.admin.vo.apartment.ApartmentQueryVo;
import com.itxinfei.apartment.web.admin.vo.apartment.ApartmentSubmitVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【apartment_info(公寓信息表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface ApartmentInfoService extends IService<ApartmentInfo> {

    void saveOrUpdateApartment(ApartmentSubmitVo apartmentSubmitVo);

    void customApartmentPage(Page<ApartmentItemVo> page, ApartmentQueryVo queryVo);

    ApartmentDetailVo getApartmentDetailById(Long id);

    void customRemoveById(Long id);

}
