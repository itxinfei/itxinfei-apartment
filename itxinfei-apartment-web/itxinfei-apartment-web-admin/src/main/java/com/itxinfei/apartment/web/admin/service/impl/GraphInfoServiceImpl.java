package com.itxinfei.apartment.web.admin.service.impl;

import com.itxinfei.apartment.model.enums.ItemType;
import com.itxinfei.apartment.web.admin.vo.graph.GraphVo;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.apartment.model.entity.GraphInfo;
import com.itxinfei.apartment.web.admin.service.GraphInfoService;
import com.itxinfei.apartment.web.admin.mapper.GraphInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【graph_info(图片信息表)】的数据库操作Service实现
* @createDate 2023-07-24 15:48:00
*/
@Service
public class GraphInfoServiceImpl extends ServiceImpl<GraphInfoMapper, GraphInfo>
    implements GraphInfoService{
    @Autowired
    private GraphInfoMapper graphInfoMapper;
    @Override
    public List<GraphVo> selectListByItemTypeAndId(ItemType apartment, Long id) {
        return graphInfoMapper.queryGraphVoList(id,apartment);
    }
}




