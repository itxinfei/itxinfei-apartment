package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.RoomInfo;
import com.itxinfei.apartment.web.admin.vo.room.RoomDetailVo;
import com.itxinfei.apartment.web.admin.vo.room.RoomItemVo;
import com.itxinfei.apartment.web.admin.vo.room.RoomQueryVo;
import com.itxinfei.apartment.web.admin.vo.room.RoomSubmitVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【room_info(房间信息表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface RoomInfoService extends IService<RoomInfo> {

    void customRemoveRoomById(Long id);

    void saveOrUpdateRoom(RoomSubmitVo roomSubmitVo);

    void customRoomPage(Page<RoomItemVo> page, RoomQueryVo queryVo);

    RoomDetailVo getRoomDetailById(Long id);

}
