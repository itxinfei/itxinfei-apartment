package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.model.entity.RoomInfo;
import com.itxinfei.apartment.web.app.vo.room.RoomDetailVo;
import com.itxinfei.apartment.web.app.vo.room.RoomItemVo;
import com.itxinfei.apartment.web.app.vo.room.RoomQueryVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;

import java.math.BigDecimal;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【room_info(房间信息表)】的数据库操作Service
* @createDate 2023-07-26 11:12:39
*/
public interface RoomInfoService extends IService<RoomInfo> {


    void roomInfoPage(Page<RoomItemVo> page, RoomQueryVo queryVo);

    RoomDetailVo getRoomDetailById(Long id);

    BigDecimal selectMinRentByApartmentId(Long id);

    void pageItemByApartmentId(Page<RoomItemVo> page, Long id);

    RoomInfo selectRoomById(Long roomId);
}
