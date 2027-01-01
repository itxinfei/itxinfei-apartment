package com.itxinfei.apartment.web.app.service.impl;

import com.itxinfei.apartment.model.enums.ItemType;
import com.itxinfei.apartment.web.app.vo.graph.GraphVo;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.apartment.model.entity.GraphInfo;
import com.itxinfei.apartment.web.app.service.GraphInfoService;
import com.itxinfei.apartment.web.app.mapper.GraphInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【graph_info(图片信息表)】的数据库操作Service实现
* @createDate 2023-07-26 11:12:39
*/
@Service
public class GraphInfoServiceImpl extends ServiceImpl<GraphInfoMapper, GraphInfo>
    implements GraphInfoService{
    @Autowired
    private GraphInfoMapper graphInfoMapper;
    @Override
    public List<GraphVo> selectListByItemTypeAndId(ItemType room, Long id) {
        return graphInfoMapper.selectListByItemTypeAndId(room,id);
    }

    @Override
    public List<GraphInfo> selectGraphInfoListByItemTypeAndId(ItemType room, Long id) {
        return graphInfoMapper.selectGraphInfoListByItemTypeAndId(room,id);
    }
}




