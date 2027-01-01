package com.itxinfei.apartment.web.admin.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.apartment.model.entity.LeaseTerm;
import com.itxinfei.apartment.web.admin.service.LeaseTermService;
import com.itxinfei.apartment.web.admin.mapper.LeaseTermMapper;
import org.springframework.stereotype.Service;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【lease_term(租期)】的数据库操作Service实现
* @createDate 2023-07-24 15:48:00
*/
@Service
public class LeaseTermServiceImpl extends ServiceImpl<LeaseTermMapper, LeaseTerm>
    implements LeaseTermService{
    @Override
    public LeaseTerm selectById(Long leaseTermId) {
        return this.getById(leaseTermId);
    }
}




