package c17;

import java.util.ArrayList;
import java.util.List;
import p52.bk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b8 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ bd CH;

    public /* synthetic */ b8(String str, bd bdVar, byte b) {
        this.CF = b;
        this.CG = str;
        this.CH = bdVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        byte b = this.CF;
        bd bdVar = this.CH;
        String str = this.CG;
        switch (b) {
            case 0:
                b87.b bVar = (b87.b) obj;
                b87.d dVarGX = bVar.GX("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason, worker_class_name FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    dVarGX.C2(1, str);
                    d0.j jVar = new d0.j(0);
                    d0.j jVar2 = new d0.j(0);
                    while (dVarGX.GS()) {
                        String strFX = dVarGX.FX(0);
                        if (!jVar.containsKey(strFX)) {
                            jVar.put(strFX, new ArrayList());
                        }
                        String strFX2 = dVarGX.FX(0);
                        if (!jVar2.containsKey(strFX2)) {
                            jVar2.put(strFX2, new ArrayList());
                        }
                    }
                    dVarGX.reset();
                    bdVar.C(bVar, jVar);
                    bdVar.B(bVar, jVar2);
                    ArrayList arrayList = new ArrayList();
                    while (dVarGX.GS()) {
                        String strFX3 = dVarGX.FX(0);
                        c08.bc_ bc_VarBL = f81.b9.BL((int) dVarGX.getLong(1));
                        byte[] blob = dVarGX.getBlob(2);
                        c08.h hVar = c08.h.C;
                        c08.h hVarB0 = q33.k.B0(blob);
                        int i = (int) dVarGX.getLong(3);
                        int i24 = (int) dVarGX.getLong(4);
                        long j = dVarGX.getLong(14);
                        long j30 = dVarGX.getLong(15);
                        long j60 = dVarGX.getLong(16);
                        int iBH = f81.b9.BH((int) dVarGX.getLong(17));
                        long j68 = dVarGX.getLong(18);
                        long j90 = dVarGX.getLong(19);
                        int i39 = (int) dVarGX.getLong(20);
                        long j100 = dVarGX.getLong(21);
                        int i100 = (int) dVarGX.getLong(22);
                        String strFX4 = dVarGX.FX(23);
                        int iBJ = f81.b9.BJ((int) dVarGX.getLong(5));
                        c18.f fVarCG = f81.b9.CG(dVarGX.getBlob(6));
                        boolean z = ((int) dVarGX.getLong(7)) != 0;
                        boolean z8 = ((int) dVarGX.getLong(8)) != 0;
                        boolean z10 = ((int) dVarGX.getLong(9)) != 0;
                        boolean z11 = false;
                        if (((int) dVarGX.getLong(10)) != 0) {
                            z11 = true;
                        }
                        c08.d dVar = new c08.d(fVarCG, iBJ, z, z8, z10, z11, dVarGX.getLong(11), dVarGX.getLong(12), f81.b9.R(dVarGX.getBlob(13)));
                        Object objB9 = bk.B9(jVar, dVarGX.FX(0));
                        objB9.getClass();
                        Object objB10 = bk.B9(jVar2, dVarGX.FX(0));
                        objB10.getClass();
                        arrayList.add(new x(strFX3, bc_VarBL, hVarB0, j, j30, j60, dVar, i, iBH, j68, j90, i39, i24, j100, i100, (List) objB9, strFX4, (List) objB10));
                        break;
                    }
                    return arrayList;
                } finally {
                    dVarGX.close();
                }
            default:
                b87.b bVar2 = (b87.b) obj;
                b87.d dVarGX2 = bVar2.GX("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason, worker_class_name FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    dVarGX2.C2(1, str);
                    d0.j jVar3 = new d0.j(0);
                    d0.j jVar4 = new d0.j(0);
                    while (dVarGX2.GS()) {
                        String strFX5 = dVarGX2.FX(0);
                        if (!jVar3.containsKey(strFX5)) {
                            jVar3.put(strFX5, new ArrayList());
                        }
                        String strFX6 = dVarGX2.FX(0);
                        if (!jVar4.containsKey(strFX6)) {
                            jVar4.put(strFX6, new ArrayList());
                        }
                    }
                    dVarGX2.reset();
                    bdVar.C(bVar2, jVar3);
                    bdVar.B(bVar2, jVar4);
                    ArrayList arrayList2 = new ArrayList();
                    while (dVarGX2.GS()) {
                        String strFX7 = dVarGX2.FX(0);
                        c08.bc_ bc_VarBL2 = f81.b9.BL((int) dVarGX2.getLong(1));
                        byte[] blob2 = dVarGX2.getBlob(2);
                        c08.h hVar2 = c08.h.C;
                        c08.h hVarB1 = q33.k.B0(blob2);
                        int i101 = (int) dVarGX2.getLong(3);
                        int i102 = (int) dVarGX2.getLong(4);
                        long j101 = dVarGX2.getLong(14);
                        long j102 = dVarGX2.getLong(15);
                        long j103 = dVarGX2.getLong(16);
                        int iBH2 = f81.b9.BH((int) dVarGX2.getLong(17));
                        long j104 = dVarGX2.getLong(18);
                        long j105 = dVarGX2.getLong(19);
                        int i103 = (int) dVarGX2.getLong(20);
                        long j106 = dVarGX2.getLong(21);
                        int i104 = (int) dVarGX2.getLong(22);
                        String strFX8 = dVarGX2.FX(23);
                        int iBJ2 = f81.b9.BJ((int) dVarGX2.getLong(5));
                        c18.f fVarCG2 = f81.b9.CG(dVarGX2.getBlob(6));
                        boolean z12 = ((int) dVarGX2.getLong(7)) != 0;
                        boolean z13 = ((int) dVarGX2.getLong(8)) != 0;
                        boolean z14 = ((int) dVarGX2.getLong(9)) != 0;
                        boolean z15 = false;
                        if (((int) dVarGX2.getLong(10)) != 0) {
                            z15 = true;
                        }
                        c08.d dVar2 = new c08.d(fVarCG2, iBJ2, z12, z13, z14, z15, dVarGX2.getLong(11), dVarGX2.getLong(12), f81.b9.R(dVarGX2.getBlob(13)));
                        Object objB11 = bk.B9(jVar3, dVarGX2.FX(0));
                        objB11.getClass();
                        Object objB12 = bk.B9(jVar4, dVarGX2.FX(0));
                        objB12.getClass();
                        arrayList2.add(new x(strFX7, bc_VarBL2, hVarB1, j101, j102, j103, dVar2, i101, iBH2, j104, j105, i103, i102, j106, i104, (List) objB11, strFX8, (List) objB12));
                        break;
                    }
                    return arrayList2;
                } finally {
                    dVarGX2.close();
                }
        }
    }
}
