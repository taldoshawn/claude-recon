package c17;

import androidx.work.impl.WorkDatabase;
import c61.bh6;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.code.remote.navigation.CodeProjectLink;
import com.anthropic.router.model.Destination;
import d54.kl;
import f16.w6;
import f62.bs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;

    public /* synthetic */ c(String str, byte b) {
        this.CF = b;
        this.CG = str;
    }

    /* JADX WARN: Code duplicated, block: B:190:0x044d  */
    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        boolean z;
        boolean zH;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CG;
        byte b44 = 0;
        switch (b) {
            case 0:
                b87.d dVarGX = ((b87.b) obj).GX("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
                try {
                    dVarGX.C2(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (dVarGX.GS()) {
                        arrayList.add(dVarGX.FX(0));
                    }
                    dVarGX.close();
                    return arrayList;
                } catch (Throwable th) {
                    dVarGX.close();
                    throw th;
                }
            case 1:
                b87.d dVarGX2 = ((b87.b) obj).GX("SELECT long_value FROM Preference where `key`=?");
                try {
                    dVarGX2.C2(1, str);
                    Long lValueOf = null;
                    if (dVarGX2.GS() && !dVarGX2.isNull(0)) {
                        lValueOf = Long.valueOf(dVarGX2.getLong(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    dVarGX2.close();
                }
            case 2:
                b87.d dVarGX3 = ((b87.b) obj).GX("DELETE FROM SystemIdInfo where work_spec_id=?");
                try {
                    dVarGX3.C2(1, str);
                    dVarGX3.GS();
                    return b2Var;
                } finally {
                    dVarGX3.close();
                }
            case 3:
                b87.d dVarGX4 = ((b87.b) obj).GX("DELETE from WorkProgress where work_spec_id=?");
                try {
                    dVarGX4.C2(1, str);
                    dVarGX4.GS();
                    return b2Var;
                } finally {
                    dVarGX4.close();
                }
            case 4:
                b87.d dVarGX5 = ((b87.b) obj).GX("SELECT state FROM workspec WHERE id=?");
                try {
                    dVarGX5.C2(1, str);
                    c08.bc_ bc_VarBL = null;
                    if (dVarGX5.GS()) {
                        Integer numValueOf = dVarGX5.isNull(0) ? null : Integer.valueOf((int) dVarGX5.getLong(0));
                        if (numValueOf != null) {
                            bc_VarBL = f81.b9.BL(numValueOf.intValue());
                        }
                        break;
                    }
                    return bc_VarBL;
                } finally {
                    dVarGX5.close();
                }
            case 5:
                b87.d dVarGX6 = ((b87.b) obj).GX("SELECT COUNT(*) > 0 FROM workspec WHERE id=? AND state=0 AND schedule_requested_at<>-1");
                try {
                    dVarGX6.C2(1, str);
                    if (dVarGX6.GS()) {
                        z = ((int) dVarGX6.getLong(0)) != 0;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    dVarGX6.close();
                }
            case 6:
                b87.d dVarGX7 = ((b87.b) obj).GX("DELETE FROM workspec WHERE id=?");
                try {
                    dVarGX7.C2(1, str);
                    dVarGX7.GS();
                    return b2Var;
                } finally {
                    dVarGX7.close();
                }
            case 7:
                b87.d dVarGX8 = ((b87.b) obj).GX("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    dVarGX8.C2(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (dVarGX8.GS()) {
                        String strFX = dVarGX8.FX(0);
                        c08.bc_ bc_VarBL2 = f81.b9.BL((int) dVarGX8.getLong(1));
                        w wVar = new w();
                        wVar.B = strFX;
                        wVar.C = bc_VarBL2;
                        arrayList2.add(wVar);
                    }
                    dVarGX8.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    dVarGX8.close();
                    throw th2;
                }
            case 8:
                b87.d dVarGX9 = ((b87.b) obj).GX("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                try {
                    dVarGX9.C2(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (dVarGX9.GS()) {
                        byte[] blob = dVarGX9.getBlob(0);
                        c08.h hVar = c08.h.C;
                        arrayList3.add(q33.k.B0(blob));
                    }
                    dVarGX9.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    dVarGX9.close();
                    throw th3;
                }
            case 9:
                b87.d dVarGX10 = ((b87.b) obj).GX("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    dVarGX10.C2(1, str);
                    ArrayList arrayList4 = new ArrayList();
                    while (dVarGX10.GS()) {
                        arrayList4.add(dVarGX10.FX(0));
                    }
                    dVarGX10.close();
                    return arrayList4;
                } catch (Throwable th4) {
                    dVarGX10.close();
                    throw th4;
                }
            case 10:
                b87.b bVar = (b87.b) obj;
                b87.d dVarGX11 = bVar.GX("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?");
                try {
                    dVarGX11.C2(1, str);
                    dVarGX11.GS();
                    return Integer.valueOf(p6.f.BH(bVar));
                } finally {
                    dVarGX11.close();
                }
            case 11:
                b87.d dVarGX12 = ((b87.b) obj).GX("SELECT * FROM workspec WHERE id=?");
                try {
                    dVarGX12.C2(1, str);
                    int iB3 = q33.k.B3(dVarGX12, "id");
                    int iB4 = q33.k.B3(dVarGX12, "state");
                    int iB5 = q33.k.B3(dVarGX12, "worker_class_name");
                    int iB6 = q33.k.B3(dVarGX12, "input_merger_class_name");
                    int iB7 = q33.k.B3(dVarGX12, "input");
                    int iB8 = q33.k.B3(dVarGX12, "output");
                    int iB9 = q33.k.B3(dVarGX12, "initial_delay");
                    int iB10 = q33.k.B3(dVarGX12, "interval_duration");
                    int iB11 = q33.k.B3(dVarGX12, "flex_duration");
                    int iB12 = q33.k.B3(dVarGX12, "run_attempt_count");
                    int iB13 = q33.k.B3(dVarGX12, "backoff_policy");
                    int iB14 = q33.k.B3(dVarGX12, "backoff_delay_duration");
                    int iB15 = q33.k.B3(dVarGX12, "last_enqueue_time");
                    int iB16 = q33.k.B3(dVarGX12, "minimum_retention_duration");
                    int iB17 = q33.k.B3(dVarGX12, "schedule_requested_at");
                    int iB18 = q33.k.B3(dVarGX12, "run_in_foreground");
                    int iB19 = q33.k.B3(dVarGX12, "out_of_quota_policy");
                    int iB20 = q33.k.B3(dVarGX12, "period_count");
                    int iB21 = q33.k.B3(dVarGX12, "generation");
                    int iB22 = q33.k.B3(dVarGX12, "next_schedule_time_override");
                    int iB23 = q33.k.B3(dVarGX12, "next_schedule_time_override_generation");
                    int iB24 = q33.k.B3(dVarGX12, "stop_reason");
                    int iB25 = q33.k.B3(dVarGX12, "trace_tag");
                    int iB26 = q33.k.B3(dVarGX12, "backoff_on_system_interruptions");
                    int iB27 = q33.k.B3(dVarGX12, "required_network_type");
                    int iB28 = q33.k.B3(dVarGX12, "required_network_request");
                    int iB29 = q33.k.B3(dVarGX12, "requires_charging");
                    int iB30 = q33.k.B3(dVarGX12, "requires_device_idle");
                    int iB31 = q33.k.B3(dVarGX12, "requires_battery_not_low");
                    int iB32 = q33.k.B3(dVarGX12, "requires_storage_not_low");
                    int iB33 = q33.k.B3(dVarGX12, "trigger_content_update_delay");
                    int iB34 = q33.k.B3(dVarGX12, "trigger_max_content_delay");
                    int iB35 = q33.k.B3(dVarGX12, "content_uri_triggers");
                    z zVar = null;
                    if (dVarGX12.GS()) {
                        String strFX2 = dVarGX12.FX(iB3);
                        c08.bc_ bc_VarBL3 = f81.b9.BL((int) dVarGX12.getLong(iB4));
                        String strFX3 = dVarGX12.FX(iB5);
                        String strFX4 = dVarGX12.FX(iB6);
                        byte[] blob2 = dVarGX12.getBlob(iB7);
                        c08.h hVar2 = c08.h.C;
                        c08.h hVarB0 = q33.k.B0(blob2);
                        c08.h hVarB1 = q33.k.B0(dVarGX12.getBlob(iB8));
                        long j = dVarGX12.getLong(iB9);
                        long j30 = dVarGX12.getLong(iB10);
                        long j60 = dVarGX12.getLong(iB11);
                        int i = (int) dVarGX12.getLong(iB12);
                        int iBH = f81.b9.BH((int) dVarGX12.getLong(iB13));
                        long j68 = dVarGX12.getLong(iB14);
                        long j90 = dVarGX12.getLong(iB15);
                        long j100 = dVarGX12.getLong(iB16);
                        long j101 = dVarGX12.getLong(iB17);
                        boolean z8 = ((int) dVarGX12.getLong(iB18)) != 0;
                        int iBK = f81.b9.BK((int) dVarGX12.getLong(iB19));
                        int i24 = (int) dVarGX12.getLong(iB20);
                        int i39 = (int) dVarGX12.getLong(iB21);
                        long j102 = dVarGX12.getLong(iB22);
                        int i100 = (int) dVarGX12.getLong(iB23);
                        int i101 = (int) dVarGX12.getLong(iB24);
                        String strFX5 = dVarGX12.isNull(iB25) ? null : dVarGX12.FX(iB25);
                        Integer numValueOf2 = dVarGX12.isNull(iB26) ? null : Integer.valueOf((int) dVarGX12.getLong(iB26));
                        zVar = new z(strFX2, bc_VarBL3, strFX3, strFX4, hVarB0, hVarB1, j, j30, j60, new c08.d(f81.b9.CG(dVarGX12.getBlob(iB28)), f81.b9.BJ((int) dVarGX12.getLong(iB27)), ((int) dVarGX12.getLong(iB29)) != 0, ((int) dVarGX12.getLong(iB30)) != 0, ((int) dVarGX12.getLong(iB31)) != 0, ((int) dVarGX12.getLong(iB32)) != 0, dVarGX12.getLong(iB33), dVarGX12.getLong(iB34), f81.b9.R(dVarGX12.getBlob(iB35))), i, iBH, j68, j90, j100, j101, z8, iBK, i24, i39, j102, i100, i101, strFX5, numValueOf2 != null ? Boolean.valueOf(numValueOf2.intValue() != 0) : null);
                        break;
                    }
                    return zVar;
                } finally {
                    dVarGX12.close();
                }
            case 12:
                b87.d dVarGX13 = ((b87.b) obj).GX("DELETE FROM worktag WHERE work_spec_id=?");
                try {
                    dVarGX13.C2(1, str);
                    dVarGX13.GS();
                    return b2Var;
                } finally {
                    dVarGX13.close();
                }
            case 13:
                b87.d dVarGX14 = ((b87.b) obj).GX("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
                try {
                    dVarGX14.C2(1, str);
                    ArrayList arrayList5 = new ArrayList();
                    while (dVarGX14.GS()) {
                        arrayList5.add(dVarGX14.FX(0));
                    }
                    dVarGX14.close();
                    return arrayList5;
                } catch (Throwable th5) {
                    dVarGX14.close();
                    throw th5;
                }
            case 14:
                bs bsVar = z.B6;
                bd bdVarB2 = ((WorkDatabase) obj).B2();
                List list = (List) f81.b9.BX(bdVarB2.B, true, true, new b8(str, bdVarB2, b44));
                bsVar.getClass();
                ArrayList arrayList6 = null;
                if (list != null) {
                    arrayList6 = new ArrayList(p52.b3.B5(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList6.add(((x) it.next()).B());
                    }
                }
                arrayList6.getClass();
                return arrayList6;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return Boolean.valueOf(!p79.b5.C5((String) obj, str, false));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Boolean.valueOf(!p70.q.H((String) obj, str));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                n1.b6.B4(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                n1.b6.BG(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                n1.b9 b9Var = (n1.b9) obj;
                n1.b6.B4(str, b9Var);
                n1.b6.BK(b9Var, 5);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                Destination destination = (Destination) obj;
                if (destination instanceof CodeProjectLink) {
                    zH = p70.q.H(((CodeProjectLink) destination).B, str);
                } else {
                    Chat chat = destination instanceof Chat ? (Chat) destination : null;
                    String strN = chat != null ? chat.B.N() : null;
                    boolean zEquals = strN != null ? strN.equals(str) : false;
                    zH = true;
                    if (!zEquals) {
                        w6 w6VarB5 = kl.B5(destination);
                        String strB43 = w6VarB5 != null ? w6VarB5.B43() : null;
                        if (!(strB43 != null ? strB43.equals(str) : false)) {
                            zH = false;
                        }
                    }
                }
                return Boolean.valueOf(zH);
            case 21:
                n1.b6.BQ(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                n1.b6.B4(str, (n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                n1.b6.BQ(str, (n1.b9) obj);
                return b2Var;
            case 24:
                n1.b9 b9Var2 = (n1.b9) obj;
                if (str == null) {
                    n1.b6.L(b9Var2);
                }
                return b2Var;
            case 25:
                n1.b6.BG(str, (n1.b9) obj);
                return b2Var;
            case 26:
                n1.b6.B4(str, (n1.b9) obj);
                return b2Var;
            case 27:
                String str2 = ((e37.j) obj).N;
                boolean zEquals2 = false;
                if (str2 == null) {
                    if (str == null) {
                        zEquals2 = true;
                    }
                } else if (str != null) {
                    zEquals2 = str2.equals(str);
                }
                return Boolean.valueOf(zEquals2);
            case 28:
                n1.b6.BQ(str, (n1.b9) obj);
                return b2Var;
            default:
                String str3 = ((bh6) obj).CJ;
                if (str == null) {
                    str = null;
                }
                return Boolean.valueOf(!p70.q.H(str3, str));
        }
    }
}
