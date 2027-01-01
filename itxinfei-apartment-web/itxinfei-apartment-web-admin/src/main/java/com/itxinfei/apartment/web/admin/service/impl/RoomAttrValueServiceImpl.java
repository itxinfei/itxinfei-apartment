package com.itxinfei.apartment.web.admin.service.impl;

import com.itxinfei.apartment.model.entity.AttrValue;
import com.itxinfei.apartment.web.admin.mapper.AttrValueMapper;
import com.itxinfei.apartment.web.admin.vo.attr.AttrValueVo;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.apartment.model.entity.RoomAttrValue;
import com.itxinfei.apartment.web.admin.service.RoomAttrValueService;
import com.itxinfei.apartment.web.admin.mapper.RoomAttrValueMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【room_attr_value(房间&基本属性值关联表)】的数据库操作Service实现
* @createDate 2023-07-24 15:48:00
*/
@Service
public class RoomAttrValueServiceImpl extends ServiceImpl<RoomAttrValueMapper, RoomAttrValue>
    implements RoomAttrValueService{
    @Autowired
    private AttrValueMapper attrValueMapper;
    @Override
    public List<AttrValueVo> selectListByRoomId(Long id) {
        return attrValueMapper.selectListByRoomId(id);
    }
}




