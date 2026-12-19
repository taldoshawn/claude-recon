package e32;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g0 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ g0(i9.d dVar, Object obj, int i) {
        this.CF = (byte) 28;
        this.CJ = dVar;
        this.CH = obj;
        this.CG = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        int i = this.CG;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CJ;
        Object obj4 = this.CH;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((g1) obj4).B((i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                k7.N((k0) obj4, (rd) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 2:
                d98.gc gcVar = (d98.gc) obj4;
                p69.b bVar = (p69.b) obj3;
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (!bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar.C4();
                } else {
                    h47.d.F(this.CG, gcVar, bVar, null, bfVar, 0);
                }
                break;
            case 3:
                ((Integer) obj2).intValue();
                i3.b.K((p92.p) obj4, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                g27.b.B((j3.h) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                g82.br.D((e4.dg) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                g86.fk.B((g86.cn) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                h0.gf.B((h0.df) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                ((h0.gh) obj4).B((i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 9:
                ((Integer) obj2).intValue();
                h0.kt.B((n4.bs) obj4, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                h11.b1.D((h9.cf) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                f89.p.B((List) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 12:
                ((Integer) obj2).intValue();
                f89.p.F((p92.p) obj4, (p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((h19.bl) obj4).B((i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                h19.c0.C((j6.k) obj4, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((Integer) obj2).getClass();
                ((h19.bz) obj4).B((i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((Integer) obj2).getClass();
                h21.g.D((h21.b) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((Integer) obj2).intValue();
                h34.c9.C((p92.p) obj3, (String) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((Integer) obj2).intValue();
                h75.bc_.M((h9.c6) obj4, (h9.c6) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((Integer) obj2).getClass();
                com.anthropic.claude.login.f.F((c67.bw) obj4, (h76.b3) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((Integer) obj2).intValue();
                com.anthropic.claude.login.f.B((p92.p) obj4, (p69.g) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 21:
                ((Integer) obj2).intValue();
                h75.bm.F((h75.d2) obj4, (h75.k4) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((Integer) obj2).intValue();
                h75.bm.H((p92.p) obj4, (h0.jh) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((Integer) obj2).intValue();
                h75.bm.Q((h75.bp) obj4, (p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 24:
                ((Integer) obj2).intValue();
                h9.j.C((h9.cs) obj4, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 25:
                ((Integer) obj2).intValue();
                h9.j.D((h9.cs[]) obj4, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                ((i02.fq) obj4).B((p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 27:
                ((Integer) obj2).intValue();
                i36.bj.C((i36.j) obj4, (p69.b) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                ((i9.d) obj3).C(obj4, (h9.m) obj, h9.j.C2(i) | 1);
                break;
            default:
                ((Integer) obj2).getClass();
                j77.f0.H((j77.q) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }

    public /* synthetic */ g0(int i, d98.gc gcVar, p69.b bVar) {
        this.CF = (byte) 2;
        this.CG = i;
        this.CH = gcVar;
        this.CJ = bVar;
    }

    public /* synthetic */ g0(Object obj, Object obj2, int i, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = i;
    }
}
