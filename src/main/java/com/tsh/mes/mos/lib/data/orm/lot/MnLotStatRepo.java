package com.tsh.mes.mos.lib.data.orm.lot;

import org.springframework.stereotype.Repository;

import com.tsh.starter.befw.lib.core.data.constant.UseStatCd;
import com.tsh.starter.befw.lib.core.data.orm.common.repo.BaseJpaRepository;

@Repository
public interface MnLotStatRepo extends BaseJpaRepository<MnLotStat, String> {

	MnLotStat findFirstByTenantAndLotIdAndUseStatCdOrderByModifiedAt(String tenant, String lotId, UseStatCd useStatCd);
}
