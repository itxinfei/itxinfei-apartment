package com.itxinfei.apartment.web.admin.mapper;

import com.itxinfei.apartment.model.entity.LeaseTerm;
import com.itxinfei.apartment.model.entity.RoomLeaseTerm;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【room_lease_term(房间租期管理表)】的数据库操作Mapper
* @createDate 2023-07-24 15:48:00
* @Entity com.itxinfei.apartment.model.RoomLeaseTerm
*/
public interface RoomLeaseTermMapper extends BaseMapper<RoomLeaseTerm> {

    List<LeaseTerm> selectListByRoomId(Long id);
}




