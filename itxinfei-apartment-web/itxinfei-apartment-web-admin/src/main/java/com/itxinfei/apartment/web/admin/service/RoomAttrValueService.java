package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.RoomAttrValue;
import com.itxinfei.apartment.web.admin.vo.attr.AttrValueVo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【room_attr_value(房间&基本属性值关联表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface RoomAttrValueService extends IService<RoomAttrValue> {

    List<AttrValueVo> selectListByRoomId(Long id);
}
