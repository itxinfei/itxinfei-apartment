package com.itxinfei.apartment.web.admin.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.apartment.model.entity.FacilityInfo;
import com.itxinfei.apartment.web.admin.service.FacilityInfoService;
import com.itxinfei.apartment.web.admin.mapper.FacilityInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【facility_info(配套信息表)】的数据库操作Service实现
* @createDate 2023-07-24 15:48:00
*/
@Service
public class FacilityInfoServiceImpl extends ServiceImpl<FacilityInfoMapper, FacilityInfo>
    implements FacilityInfoService{
    @Autowired
    private FacilityInfoMapper facilityInfoMapper;
    @Override
    public List<FacilityInfo> selectListByRoomId(Long id) {
        return facilityInfoMapper.queryFacilityInfoList(id);
    }
}




