package com.tsh.mes.mos.lib.data.orm.carrier.carrLotRel;

import org.springframework.stereotype.Component;

import com.tsh.mes.mos.lib.data.orm.carrier.carrStat.MnCarrStatWriter;
import com.tsh.mes.mos.lib.data.orm.lot.MnLotStatWriter;
import com.tsh.starter.befw.lib.core.lifecycle.RequestLifeCycleVo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class MnCarrLotRelWriter {

	@Getter
	private final MnCarrLotRelRepo repo;

	private final MnCarrLotRelReader reader;
	private final MnCarrStatWriter carrWriter;
	private final MnLotStatWriter lotWriter;

	public void updateWipStatCodeByCarr(RequestLifeCycleVo vo, String carrId, String wipStatCode) {

		MnCarrLotRel rel = this.reader.getCarrLotRelByCarr(vo, carrId);

		if (rel == null) {
			this.carrWriter.updateWipStatCode(vo, carrId, wipStatCode);
		} else {
			this.carrWriter.updateWipStatCode(vo, rel, wipStatCode);
			this.lotWriter.updateWipStatCode(vo, rel, wipStatCode);
		}
	}

}
