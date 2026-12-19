package c17;

import d2.fn;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p6.f {
    public final /* synthetic */ byte H;

    public /* synthetic */ j(byte b) {
        this.H = b;
    }

    @Override // p6.f
    public final void Q(b87.d dVar, Object obj) {
        switch (this.H) {
            case 0:
                h hVar = (h) obj;
                dVar.C2(1, hVar.B);
                dVar.B6(2, hVar.C.longValue());
                break;
            case 1:
                n nVar = (n) obj;
                dVar.C2(1, nVar.B);
                dVar.B6(2, nVar.C);
                dVar.B6(3, nVar.D);
                break;
            case 2:
                s sVar = (s) obj;
                dVar.C2(1, sVar.B);
                dVar.C2(2, sVar.C);
                break;
            case 3:
                z zVar = (z) obj;
                dVar.C2(1, zVar.B);
                dVar.B6(2, f81.b9.CB(zVar.C));
                dVar.C2(3, zVar.D);
                dVar.C2(4, zVar.F);
                c08.h hVar2 = c08.h.C;
                dVar.B7(5, q33.k.BT(zVar.G));
                dVar.B7(6, q33.k.BT(zVar.H));
                dVar.B6(7, zVar.J);
                dVar.B6(8, zVar.K);
                dVar.B6(9, zVar.L);
                dVar.B6(10, zVar.N);
                int iX = fn.X(zVar.P);
                int i = 0;
                if (iX != 0) {
                    i = 1;
                    if (iX != 1) {
                        o80.k.X();
                    }
                }
                dVar.B6(11, i);
                dVar.B6(12, zVar.Q);
                dVar.B6(13, zVar.R);
                dVar.B6(14, zVar.S);
                dVar.B6(15, zVar.T);
                dVar.B6(16, zVar.V ? 1L : 0L);
                int iX2 = fn.X(zVar.W);
                int i24 = 0;
                if (iX2 != 0) {
                    i24 = 1;
                    if (iX2 != 1) {
                        o80.k.X();
                    }
                }
                dVar.B6(17, i24);
                dVar.B6(18, zVar.X);
                dVar.B6(19, zVar.Z);
                dVar.B6(20, zVar.B0);
                dVar.B6(21, zVar.B1);
                dVar.B6(22, zVar.B2);
                String str = zVar.B3;
                if (str == null) {
                    dVar.BB(23);
                } else {
                    dVar.C2(23, str);
                }
                Boolean bool = zVar.B4;
                Integer numValueOf = bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null;
                if (numValueOf == null) {
                    dVar.BB(24);
                } else {
                    dVar.B6(24, numValueOf.intValue());
                }
                c08.d dVar2 = zVar.M;
                dVar.B6(25, f81.b9.BR(dVar2.B));
                dVar.B7(26, f81.b9.B2(dVar2.C));
                dVar.B6(27, dVar2.D ? 1L : 0L);
                dVar.B6(28, dVar2.F ? 1L : 0L);
                dVar.B6(29, dVar2.G ? 1L : 0L);
                dVar.B6(30, dVar2.H ? 1L : 0L);
                dVar.B6(31, dVar2.J);
                dVar.B6(32, dVar2.K);
                dVar.B7(33, f81.b9.C7(dVar2.L));
                break;
            default:
                bf bfVar = (bf) obj;
                dVar.C2(1, bfVar.B);
                dVar.C2(2, bfVar.C);
                break;
        }
    }

    @Override // p6.f
    public final String X() {
        switch (this.H) {
            case 0:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 2:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }
}
