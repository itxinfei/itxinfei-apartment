package com.itxinfei.apartment.web.admin.service.impl;

import com.itxinfei.apartment.model.entity.FeeKey;
import com.itxinfei.apartment.web.admin.mapper.FeeKeyMapper;
import com.itxinfei.apartment.web.admin.service.FeeKeyService;
import com.itxinfei.apartment.web.admin.vo.fee.FeeKeyVo;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【fee_key(杂项费用名称表)】的数据库操作Service实现
* @createDate 2023-07-24 15:48:00
*/
@Service
public class FeeKeyServiceImpl extends ServiceImpl<FeeKeyMapper, FeeKey>
    implements FeeKeyService{

    @Autowired
    private FeeKeyMapper feeKeyMapper;

    @Override
    public List<FeeKeyVo> listInfo() {
        return feeKeyMapper.listFeeInfo();
    }
}




