package com.itxinfei.apartment.web.app.service;

import com.itxinfei.apartment.model.entity.LeaseAgreement;
import com.itxinfei.apartment.web.app.vo.agreement.AgreementDetailVo;
import com.itxinfei.apartment.web.app.vo.agreement.AgreementItemVo;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【lease_agreement(租约信息表)】的数据库操作Service
* @createDate 2023-07-26 11:12:39
*/
public interface LeaseAgreementService extends IService<LeaseAgreement> {

    List<AgreementItemVo> listAgreementItemByPhone(String phone);

    AgreementDetailVo getAgreementDetailById(Long id);
}
