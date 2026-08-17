package com.tsh.mes.mos.lib.data.orm.carrier.carrStat;

import org.springframework.stereotype.Repository;

import com.tsh.starter.befw.lib.core.data.constant.UseStatCd;
import com.tsh.starter.befw.lib.core.data.orm.common.repo.BaseJpaRepository;

@Repository
public interface MnCarrStatRepo extends BaseJpaRepository<MnCarrStat, String> {

	MnCarrStat findFirstByTenantAndCarrIdAndUseStatCdOrderByModifiedAt(String tenant, String carrId,
		UseStatCd useStatCd);
}
