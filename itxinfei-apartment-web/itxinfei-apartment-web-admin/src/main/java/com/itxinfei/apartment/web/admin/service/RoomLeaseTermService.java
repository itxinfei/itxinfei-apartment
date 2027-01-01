package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.LeaseTerm;
import com.itxinfei.apartment.model.entity.RoomLeaseTerm;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【room_lease_term(房间租期管理表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface RoomLeaseTermService extends IService<RoomLeaseTerm> {

    List<LeaseTerm> selectListByRoomId(Long id);
}
