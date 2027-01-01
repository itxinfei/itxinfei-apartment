package com.itxinfei.apartment.web.admin.mapper;

import com.itxinfei.apartment.model.entity.GraphInfo;
import com.itxinfei.apartment.model.enums.ItemType;
import com.itxinfei.apartment.web.admin.vo.graph.GraphVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【graph_info(图片信息表)】的数据库操作Mapper
* @createDate 2023-07-24 15:48:00
* @Entity com.itxinfei.apartment.model.GraphInfo
*/
public interface GraphInfoMapper extends BaseMapper<GraphInfo> {

    List<GraphVo> queryGraphVoList(@Param("id")Long id, @Param("itemType") ItemType apartment);
}




