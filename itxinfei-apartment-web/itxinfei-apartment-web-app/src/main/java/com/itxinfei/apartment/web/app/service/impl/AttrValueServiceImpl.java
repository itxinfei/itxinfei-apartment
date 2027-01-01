package com.itxinfei.apartment.web.app.service.impl;

import com.itxinfei.apartment.web.app.vo.attr.AttrValueVo;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.apartment.model.entity.AttrValue;
import com.itxinfei.apartment.web.app.service.AttrValueService;
import com.itxinfei.apartment.web.app.mapper.AttrValueMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【attr_value(房间基本属性值表)】的数据库操作Service实现
* @createDate 2023-07-26 11:12:39
*/
@Service
public class AttrValueServiceImpl extends ServiceImpl<AttrValueMapper, AttrValue>
    implements AttrValueService{
    @Autowired
    private AttrValueMapper attrValueMapper;
    @Override
    public List<AttrValueVo> selectListByRoomId(Long id) {
        return attrValueMapper.selectListByRoomId(id);
    }
}




