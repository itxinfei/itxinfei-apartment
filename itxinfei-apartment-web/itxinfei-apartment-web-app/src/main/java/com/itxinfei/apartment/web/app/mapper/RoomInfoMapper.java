package com.itxinfei.apartment.web.app.mapper;

import com.itxinfei.apartment.model.entity.RoomInfo;
import com.itxinfei.apartment.web.app.vo.room.RoomItemVo;
import com.itxinfei.apartment.web.app.vo.room.RoomQueryVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【room_info(房间信息表)】的数据库操作Mapper
* @createDate 2023-07-26 11:12:39
* @Entity com.itxinfei.apartment.model.entity.RoomInfo
*/
public interface RoomInfoMapper extends BaseMapper<RoomInfo> {


    IPage<RoomItemVo> roomInfoPage(IPage<RoomItemVo> page, @Param("queryVo") RoomQueryVo queryVo);

    RoomInfo selectRoomById(Long id);

    BigDecimal selectMinRentByApartmentId(Long id);

    IPage<RoomItemVo> pageItemByApartmentId(Page<RoomItemVo> page, Long id);
}