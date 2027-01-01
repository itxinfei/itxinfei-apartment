package com.itxinfei.apartment.web.app.mapper;

import com.itxinfei.apartment.model.entity.GraphInfo;
import com.itxinfei.apartment.model.enums.ItemType;
import com.itxinfei.apartment.web.app.vo.graph.GraphVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【graph_info(图片信息表)】的数据库操作Mapper
* @createDate 2023-07-26 11:12:39
* @Entity com.itxinfei.apartment.model.entity.GraphInfo
*/
public interface GraphInfoMapper extends BaseMapper<GraphInfo> {

    List<GraphVo> selectListByItemTypeAndId(ItemType itemType, Long id);

    List<GraphInfo> selectGraphInfoListByItemTypeAndId(ItemType itemType, Long id);
}




