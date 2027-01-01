package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.FeeKey;
import com.itxinfei.apartment.web.admin.vo.fee.FeeKeyVo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【fee_key(杂项费用名称表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface FeeKeyService extends IService<FeeKey> {

    List<FeeKeyVo> listInfo();
}
