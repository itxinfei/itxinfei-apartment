package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.AttrKey;
import com.itxinfei.apartment.web.admin.vo.attr.AttrKeyVo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【attr_key(房间基本属性表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface AttrKeyService extends IService<AttrKey> {

    List<AttrKeyVo> listAttrInfo();
}
