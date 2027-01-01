package com.itxinfei.apartment.web.admin.service.impl;

import com.itxinfei.apartment.model.entity.AttrKey;
import com.itxinfei.apartment.web.admin.mapper.AttrKeyMapper;
import com.itxinfei.apartment.web.admin.service.AttrKeyService;
import com.itxinfei.apartment.web.admin.vo.attr.AttrKeyVo;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【attr_key(房间基本属性表)】的数据库操作Service实现
* @createDate 2023-07-24 15:48:00
*/
@Service
public class AttrKeyServiceImpl extends ServiceImpl<AttrKeyMapper, AttrKey>
    implements AttrKeyService{

    @Autowired
    private AttrKeyMapper mapper;
    @Override
    public List<AttrKeyVo> listAttrInfo() {
     return mapper.listAttrInfo();
    }
}




