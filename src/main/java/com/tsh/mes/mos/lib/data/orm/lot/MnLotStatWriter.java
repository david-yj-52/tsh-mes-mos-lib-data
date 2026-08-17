package com.tsh.mes.mos.lib.data.orm.lot;

import org.springframework.stereotype.Component;

import com.tsh.mes.mos.lib.data.orm.carrier.carrLotRel.MnCarrLotRel;
import com.tsh.starter.befw.lib.core.lifecycle.RequestLifeCycleVo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class MnLotStatWriter {

	@Getter
	private final MnLotStatRepo repo;

	private final MnLotStatReader reader;

	public void updateWipStatCode(RequestLifeCycleVo vo, MnCarrLotRel rel, String wipStatCd) {
		this.updateWipStatCode(vo, rel.getLotId(), wipStatCd);
	}

	private void updateWipStatCode(RequestLifeCycleVo vo, String lotId, String wipStatCd) {
		MnLotStat lotStat = this.reader.getLotStat(vo, lotId);
		lotStat.setWipStatCd(wipStatCd);
		this.repo.save(lotStat);
	}

}
