package com.tsh.mes.mos.lib.data.orm.movement.transferJob;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.tsh.starter.befw.lib.core.data.orm.common.repo.BaseJpaRepository;

@Repository
public interface MnTransferJobRepo extends BaseJpaRepository<MnTransferJob, String> {

	List<MnTransferJob> findByTenantIdAndCarrIdOrderByModifiedAt(String tenantId, String carrId);

	List<MnTransferJob> findByTenantIdAndCarrIdAndJobIdOrderByModifiedAt(String tenantId, String carrId, String jobId);

}
