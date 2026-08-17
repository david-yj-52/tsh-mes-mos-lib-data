package com.tsh.mes.mos.lib.data.orm.carrier.carrLotRel;

import org.springframework.stereotype.Repository;

import com.tsh.starter.befw.lib.core.data.constant.UseStatCd;
import com.tsh.starter.befw.lib.core.data.orm.common.repo.BaseJpaRepository;

@Repository
public interface MnCarrLotRelRepo extends BaseJpaRepository<MnCarrLotRel, String> {

	MnCarrLotRel findFirstByCarrIdOrderAndUseStatCdOrderByModifiedAt(String carrId, UseStatCd useStatCd);

	MnCarrLotRel findFirstByLotIdOrderAndUseStatCdOrderByModifiedAt(String lotId, UseStatCd useStatCd);
}
