package com.itxinfei.apartment.web.app.mapper;

import com.itxinfei.apartment.model.entity.LeaseAgreement;
import com.itxinfei.apartment.web.app.vo.agreement.AgreementItemVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【lease_agreement(租约信息表)】的数据库操作Mapper
* @createDate 2023-07-26 11:12:39
* @Entity com.itxinfei.apartment.model.entity.LeaseAgreement
*/
public interface LeaseAgreementMapper extends BaseMapper<LeaseAgreement> {


    List<AgreementItemVo> listAgreementItemByPhone(String phone);
}




