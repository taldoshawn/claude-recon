package d71;

import f36.b68;
import j18.dl6;
import j84.bf9;
import j84.bq5;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class km implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ Object CK;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ km(boolean z, p69.j jVar, int i, int i24) {
        this.CF = (byte) 14;
        this.CG = z;
        this.CK = jVar;
        this.CJ = i;
        this.CH = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        String strB;
        boolean zBooleanValue;
        byte b = this.CF;
        int i = this.CJ;
        boolean z = this.CH;
        p51.b2 b2Var = p51.b2.B;
        boolean z8 = this.CG;
        Object obj3 = this.CK;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                g3.B3((q) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                d72.bf.N(z8, (g98.d) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                com.anthropic.claude.chat.bottomsheet.dp.B((ArrayList) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 3:
                ((Integer) obj2).intValue();
                com.anthropic.claude.chat.bottomsheet.dp.C((c91.bg.b) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                e46.p.M((f88.r3.b) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                d72.nt.B3((c91.bg) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 6:
                ((Integer) obj2).intValue();
                b68.P((dl6) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                ((h23.cs) obj3).B(z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                ((i05.c9) obj3).B(z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 9:
                i50.gb gbVar = (i50.gb) obj3;
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    boolean z10 = this.CH;
                    int i24 = this.CJ;
                    if (!z8) {
                        h9.bf bfVar = (h9.bf) mVar;
                        bfVar.CD(35066918);
                        gbVar.L(i24, 0, z10, bfVar);
                        bfVar.Z(false);
                    } else {
                        h9.bf bfVar2 = (h9.bf) mVar;
                        bfVar2.CD(35064837);
                        gbVar.F(i24, 3078, bfVar2, null, (p69.b) g51.r.C(bfVar2, false, new i06.n((byte) 16)), z10);
                        bfVar2.Z(false);
                    }
                }
                break;
            case 10:
                ((Integer) obj2).intValue();
                bf9.F((d09.g6) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                bq5.B((e4.cz) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 12:
                j76.j jVar = (j76.j) obj3;
                boolean z11 = jVar.B;
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    h9.bf bfVar3 = (h9.bf) mVar2;
                    if (z8) {
                        bfVar3.CD(-429314770);
                        j77.z.F(jVar, i, z, bfVar3, 0);
                    } else {
                        bfVar3.CD(-423775163);
                        if (z11) {
                            bfVar3.CD(-423742861);
                            bfVar3.Z(false);
                            strB = j77.cm.B0(jVar.C);
                        } else {
                            bfVar3.CD(-423652341);
                            k55.l lVarC0 = j78.c0.C0(bfVar3, 0, 1);
                            p80.h hVar = p80.j.CG;
                            strB = lVarC0.B(p80.l.W(i, p80.m.SECONDS), k55.b3.CF);
                            bfVar3.Z(false);
                        }
                        j93.b3 b3Var = j93.b4.B;
                        n4.bs bsVar = j93.b4.D(bfVar3).W.B.K;
                        long jT = o6.p.T(z ? 48 : 64);
                        String str = null;
                        if (z && z11) {
                            str = "tnum";
                        }
                        h0.kt.C(strB, null, j93.b4.B(bfVar3).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, n4.bs.B(bsVar, 0L, jT, null, null, null, str, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777149), bfVar3, 0, 0, 131066);
                    }
                    bfVar3.Z(false);
                }
                break;
            case 13:
                c91.c1 c1Var = (c91.c1) obj3;
                h9.m mVar3 = (h9.m) obj;
                if (!g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar3).C4();
                } else {
                    h9.b7 b7Var = k39.s.B;
                    if (z8) {
                        h9.bf bfVar4 = (h9.bf) mVar3;
                        bfVar4.CD(-1150440011);
                        bfVar4.Z(false);
                        zBooleanValue = true;
                    } else {
                        h9.bf bfVar5 = (h9.bf) mVar3;
                        bfVar5.CD(1902553037);
                        zBooleanValue = ((Boolean) bfVar5.Q(b7Var)).booleanValue();
                        bfVar5.Z(false);
                    }
                    h9.j.C(b7Var.B(Boolean.valueOf(zBooleanValue)), i9.k.G(-226222234, new j49.d8(c1Var, z, (byte) 6), mVar3), mVar3, 56);
                    h9.bf bfVar6 = (h9.bf) mVar3;
                    if (((c91.h) c1Var).F) {
                        bfVar6.CD(1902563948);
                        j77.cc.BM(null, i, bfVar6, 0);
                    } else {
                        bfVar6.CD(-1150023236);
                    }
                    bfVar6.Z(false);
                }
                break;
            case 14:
                ((Integer) obj2).getClass();
                j77.cc.D(z8, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1), z ? 1 : 0);
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((Integer) obj2).intValue();
                k67.fq.H((e7.b9) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                k67.fq.G((e6.b8) obj3, z8, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }

    public /* synthetic */ km(Object obj, boolean z, boolean z8, int i, byte b) {
        this.CF = b;
        this.CK = obj;
        this.CG = z;
        this.CH = z8;
        this.CJ = i;
    }

    public /* synthetic */ km(boolean z, Object obj, int i, boolean z8, byte b) {
        this.CF = b;
        this.CG = z;
        this.CK = obj;
        this.CJ = i;
        this.CH = z8;
    }

    public /* synthetic */ km(boolean z, Object obj, boolean z8, int i, byte b) {
        this.CF = b;
        this.CG = z;
        this.CK = obj;
        this.CH = z8;
        this.CJ = i;
    }
}
