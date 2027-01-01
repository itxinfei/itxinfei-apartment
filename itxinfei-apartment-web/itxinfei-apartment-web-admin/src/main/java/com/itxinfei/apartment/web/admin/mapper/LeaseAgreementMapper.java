package com.itxinfei.apartment.web.admin.mapper;

import com.itxinfei.apartment.model.entity.LeaseAgreement;
import com.itxinfei.apartment.web.admin.vo.agreement.AgreementQueryVo;
import com.itxinfei.apartment.web.admin.vo.agreement.AgreementVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

/**
* @author itxinfei（心飞为你飞）
* @description 针对表【lease_agreement(租约信息表)】的数据库操作Mapper
* @createDate 2023-07-24 15:48:00
* @Entity com.itxinfei.apartment.model.LeaseAgreement
*/
public interface LeaseAgreementMapper extends BaseMapper<LeaseAgreement> {

    IPage<AgreementVo> customLeaseAgreementPage(IPage<AgreementVo> page, AgreementQueryVo queryVo);
}




