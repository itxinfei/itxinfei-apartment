package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.model.entity.AttrValue;
import com.itxinfei.apartment.web.app.vo.attr.AttrValueVo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【attr_value(房间基本属性值表)】的数据库操作Service
* @createDate 2023-07-26 11:12:39
*/
public interface AttrValueService extends IService<AttrValue> {

    List<AttrValueVo> selectListByRoomId(Long id);
}
