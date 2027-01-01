package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.LeaseTerm;
import com.baomidou.mybatisplus.spring.service.IService;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【lease_term(租期)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface LeaseTermService extends IService<LeaseTerm> {

    LeaseTerm selectById(Long leaseTermId);
}
