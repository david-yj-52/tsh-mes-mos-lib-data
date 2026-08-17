package com.tsh.mes.mos.lib.data.orm.lot;

import org.springframework.stereotype.Component;

import com.tsh.starter.befw.lib.core.data.constant.UseStatCd;
import com.tsh.starter.befw.lib.core.lifecycle.RequestLifeCycleVo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class MnLotStatReader {

	@Getter
	private final MnLotStatRepo repo;

	public MnLotStat getLotStat(RequestLifeCycleVo vo, String lotId) {
		return this.repo.findFirstByTenantAndLotIdAndUseStatCdOrderByModifiedAt(vo.getTenantId(),
			lotId, UseStatCd.Usable);
	}
}
