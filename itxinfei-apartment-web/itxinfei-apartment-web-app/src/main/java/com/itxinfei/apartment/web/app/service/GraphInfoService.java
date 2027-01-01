package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.model.entity.GraphInfo;
import com.itxinfei.apartment.model.enums.ItemType;
import com.itxinfei.apartment.web.app.vo.graph.GraphVo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【graph_info(图片信息表)】的数据库操作Service
* @createDate 2023-07-26 11:12:39
*/
public interface GraphInfoService extends IService<GraphInfo> {

    List<GraphVo> selectListByItemTypeAndId(ItemType room, Long id);

    List<GraphInfo> selectGraphInfoListByItemTypeAndId(ItemType room, Long id);
}
