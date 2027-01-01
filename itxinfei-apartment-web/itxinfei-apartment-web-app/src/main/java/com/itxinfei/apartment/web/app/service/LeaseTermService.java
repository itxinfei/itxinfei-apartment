package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.model.entity.LeaseTerm;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【lease_term(租期)】的数据库操作Service
* @createDate 2023-07-26 11:12:39
*/
public interface LeaseTermService extends IService<LeaseTerm> {

    List<LeaseTerm> selectListByRoomId(Long id);

    LeaseTerm selectLeaseTermById(Long leaseTermId);

    List<LeaseTerm> listByRoomId(Long id);
}
