package com.tsh.mes.mos.lib.data.orm.carrier.carrStat;

import org.springframework.stereotype.Component;

import com.tsh.starter.befw.lib.core.data.constant.UseStatCd;
import com.tsh.starter.befw.lib.core.lifecycle.RequestLifeCycleVo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class MnCarrStatReader {

	@Getter
	private final MnCarrStatRepo repo;

	public MnCarrStat getCarrStat(RequestLifeCycleVo vo, String carrId) {
		return this.getFirstCarrStat(vo, carrId);
	}

	private MnCarrStat getFirstCarrStat(RequestLifeCycleVo vo, String carrId) {
		MnCarrStat stat = repo.findFirstByTenantAndCarrIdAndUseStatCdOrderByModifiedAt(
			vo.getTenantId(), carrId, UseStatCd.Usable);
		if (stat == null) {
			throw new NullPointerException("not found carr: " + carrId);
		}
		return stat;
	}
}
