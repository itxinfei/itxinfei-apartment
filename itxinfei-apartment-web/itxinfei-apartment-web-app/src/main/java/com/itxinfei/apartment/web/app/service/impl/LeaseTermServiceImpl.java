package com.itxinfei.apartment.web.app.service.impl;

import com.itxinfei.apartment.model.entity.LeaseTerm;
import com.itxinfei.apartment.web.app.mapper.LeaseTermMapper;
import com.itxinfei.apartment.web.app.service.LeaseTermService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author itxinfei（心飞为你飞）
 * @description 针对表【lease_term(租期)】的数据库操作Service实现
 * @createDate 2023-07-26 11:12:39
 */
@Service
public class LeaseTermServiceImpl extends ServiceImpl<LeaseTermMapper, LeaseTerm>
        implements LeaseTermService {
    @Autowired
    private LeaseTermMapper leaseTermMapper;

    @Override
    public List<LeaseTerm> selectListByRoomId(Long id) {
        return leaseTermMapper.selectListByRoomId(id);
    }

    @Override
    public LeaseTerm selectLeaseTermById(Long leaseTermId) {
        return leaseTermMapper.selectLeaseTermById(leaseTermId);
    }

    @Override
    public List<LeaseTerm> listByRoomId(Long id) {
        return leaseTermMapper.selectListByRoomId(id);
    }
}




