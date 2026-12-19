package d71;

import d98.b45;
import d98.b79;
import d98.bm3;
import d98.w3;
import d98.zq;
import d98.zv;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q9 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ q9(int i, j93.b7 b7Var, j93.x xVar) {
        this.CF = (byte) 9;
        this.CG = i;
        this.CH = b7Var;
        this.CJ = xVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        String strT;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CG;
        Object obj3 = this.CJ;
        Object obj4 = this.CH;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                g3.M((h0.jh) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                g3.B1((List) obj4, (qg) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                d72.bf.G((e4.dg) obj4, (String) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                d72.br.B((d72.p9) obj4, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                d72.g0.D((d72.pw) obj4, (p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                d72.lw.W((d72.nl) obj4, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 6:
                ((Integer) obj2).intValue();
                d72.lw.R((d72.gb) obj4, (String) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 7:
                ((Integer) obj2).intValue();
                d72.rn.J((d72.q1) obj4, (p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                d72.rn.C((c79.dv) obj4, (String) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 9:
                j93.b7 b7Var = (j93.b7) obj4;
                j93.x xVar = (j93.x) obj3;
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    if (i < 10) {
                        h9.bf bfVar = (h9.bf) mVar;
                        bfVar.CD(1953540177);
                        strT = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f12000f, i, new Object[]{Integer.valueOf(i)}, bfVar);
                        bfVar.Z(false);
                    } else {
                        h9.bf bfVar2 = (h9.bf) mVar;
                        bfVar2.CD(1953543058);
                        strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140175, new Object[]{10}, bfVar2);
                        bfVar2.Z(false);
                    }
                    h0.kt.C(strT, null, xVar.B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, b7Var.K, mVar, 0, 0, 131066);
                }
                break;
            case 10:
                ((Integer) obj2).intValue();
                h47.d.B1((g82.s) obj4, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 11:
                ((Integer) obj2).intValue();
                d77.dv.F((d77.h) obj4, (p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                ((d77.cj) obj4).C((e4.b7) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                d73.l.F((d79.l) obj4, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                d73.l.C((String) obj4, (d79.bs) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((Integer) obj2).getClass();
                ((d8.j) obj4).B((d8.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((Integer) obj2).intValue();
                d81.m.P((Float) obj4, (String) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((Integer) obj2).getClass();
                d72.pf.N((d89.lg) obj4, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((Integer) obj2).intValue();
                d72.nx.B((d89.h9) obj4, (d89.l1) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((Integer) obj2).getClass();
                d72.rf.B4((d89.h3) obj4, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((Integer) obj2).getClass();
                d89.mr.B((d89.mm) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                d89.mr.F((d89.mn) obj4, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((Integer) obj2).getClass();
                d95.k.B((j6.w) obj4, (k3.b1) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((Integer) obj2).getClass();
                w3.J((b79) obj4, (k61.h) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 24:
                ((Integer) obj2).intValue();
                zq.W((p69.j) obj4, (h9.c6) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                b45.G((d98.mm) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                zv.J((e6.b8) obj4, (d3.bw) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 27:
                ((Integer) obj2).intValue();
                bm3.C((e89.ff) obj4, (p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                d72.nt.C((f88.gr) obj4, (p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                e00.b4.D((f88.c6) obj4, (j6.w) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }

    public /* synthetic */ q9(Object obj, Object obj2, int i, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = i;
    }
}
