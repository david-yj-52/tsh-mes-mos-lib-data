package com.tsh.mes.mos.lib.data.orm.port;

import org.springframework.stereotype.Repository;

import com.tsh.starter.befw.lib.core.data.orm.common.repo.BaseJpaRepository;

@Repository
public interface MnPortDefRepo extends BaseJpaRepository<MnPortDef, String> {
}
