package com.itxinfei.apartment.web.app.service.impl;

import com.itxinfei.apartment.web.app.vo.fee.FeeValueVo;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.apartment.model.entity.FeeValue;
import com.itxinfei.apartment.web.app.service.FeeValueService;
import com.itxinfei.apartment.web.app.mapper.FeeValueMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【fee_value(杂项费用值表)】的数据库操作Service实现
* @createDate 2023-07-26 11:12:39
*/
@Service
public class FeeValueServiceImpl extends ServiceImpl<FeeValueMapper, FeeValue>
    implements FeeValueService{
    @Autowired
    private FeeValueMapper feeValueMapper;
    @Override
    public List<FeeValueVo> selectListByApartmentId(Long apartmentId) {
        return feeValueMapper.selectListByApartmentId(apartmentId);
    }
}




