package com.tsh.mes.mos.lib.data.combination;

import com.tsh.mes.mos.lib.data.orm.carrier.carrStat.MnCarrStat;
import com.tsh.mes.mos.lib.data.orm.lot.MnLotStat;

public record CarrLotStatResult(MnCarrStat carrStat, MnLotStat lotStat) {
}
