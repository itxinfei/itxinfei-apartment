package com.itxinfei.apartment.web.admin.service;

import com.itxinfei.apartment.model.entity.LeaseAgreement;
import com.itxinfei.apartment.web.admin.vo.agreement.AgreementQueryVo;
import com.itxinfei.apartment.web.admin.vo.agreement.AgreementVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【lease_agreement(租约信息表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface LeaseAgreementService extends IService<LeaseAgreement> {

    void customLeaseAgreementPage(Page<AgreementVo> page, AgreementQueryVo queryVo);

    AgreementVo getAgreementById(Long id);

}
