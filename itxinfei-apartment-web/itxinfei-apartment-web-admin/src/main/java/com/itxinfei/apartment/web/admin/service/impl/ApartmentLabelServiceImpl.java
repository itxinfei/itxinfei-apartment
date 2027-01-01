package com.itxinfei.apartment.web.admin.service.impl;

import com.itxinfei.apartment.model.entity.LabelInfo;
import com.itxinfei.apartment.web.admin.mapper.LabelInfoMapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.apartment.model.entity.ApartmentLabel;
import com.itxinfei.apartment.web.admin.service.ApartmentLabelService;
import com.itxinfei.apartment.web.admin.mapper.ApartmentLabelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【apartment_label(公寓标签关联表)】的数据库操作Service实现
* @createDate 2023-07-24 15:48:00
*/
@Service
public class ApartmentLabelServiceImpl extends ServiceImpl<ApartmentLabelMapper, ApartmentLabel>
    implements ApartmentLabelService{
    @Autowired
    private LabelInfoMapper labelInfoMapper;
    @Override
    public List<LabelInfo> selectListByApartmentId(Long id) {
        return labelInfoMapper.queryLabelInfoList(id);
    }
}




