package d37;

import c70.rp;
import f36.mc;
import java.util.List;
import java.util.Map;
import k56.ml;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l4 implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;

    public /* synthetic */ l4(h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List list;
        String strQ;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        p52.bb bbVar = p52.bb.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CG;
        byte b44 = 16;
        byte b56 = 6;
        switch (b) {
            case 0:
                p69.j jVar = (p69.j) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar, jVar, iIntValue, iIntValue);
                if (g51.d.J6(mVar, iG5)) {
                    h2 h2Var = (h2) c6Var.getValue();
                    h9.bf bfVar = (h9.bf) mVar;
                    if (h2Var == null) {
                        bfVar.CD(795281256);
                    } else {
                        bfVar.CD(795281257);
                        f07.bv.B("zazzy-canyon-back", (p69.b) g51.r.C(bfVar, g51.r.D(iG5, 4) | bfVar.N(h2Var), new b00.b((Object) jVar, (Object) h2Var, (byte) 15)), bfVar, 6);
                    }
                    bfVar.Z(false);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                ((p69.k) c6Var.getValue()).invoke(num, bool, (rp) obj3);
                return b2Var;
            case 2:
                m1.cc ccVar = (m1.cc) obj;
                m1.c6 c6Var2 = (m1.c6) obj2;
                o6.b bVar = (o6.b) obj3;
                int iBX = ((int) (((o6.q) c6Var.getValue()).B >> 32)) > 0 ? ((int) (((o6.q) c6Var.getValue()).B >> 32)) + ccVar.BX(8.0f) : 0;
                m1.d2 d2VarBM = c6Var2.BM(o6.c.M(bVar.B, -iBX, 0, 2));
                return ccVar.C7(d2VarBM.CF + iBX, d2VarBM.CG, bbVar, new e32.f(d2VarBM, (byte) 7));
            case 3:
                p69.j jVar2 = (p69.j) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                int iG6 = g51.d.G5(mVar2, jVar2, iIntValue2, iIntValue2);
                if (g51.d.J6(mVar2, iG6)) {
                    g51.h.B(mVar2, k1.d.N(sVar, (p69.g) g51.r.C(mVar2, false, new f16.hd(c6Var, (byte) 17))), e4.z.D(j6.c.CF, false));
                    jVar2.invoke(mVar2, Integer.valueOf(iG6 & 14));
                    ((h9.bf) mVar2).Z(true);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 4:
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) mVar3;
                if (bfVar2.C1((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    g51.h.B(bfVar2, sVar, e4.b5.B(e4.q.D, j6.c.K1, bfVar2, 0));
                    e4.q.F(e4.dn.K(sVar, 16.0f), bfVar2);
                    Object objBV = bfVar2.BV();
                    if (objBV == h9.l.B) {
                        objBV = h9.j.BH(null);
                        bfVar2.CQ(objBV);
                    }
                    h9.c6 c6Var3 = (h9.c6) objBV;
                    k42.t tVar = (k42.t) c6Var.getValue();
                    if (tVar != null) {
                        c6Var3.setValue(tVar);
                    }
                    k42.t tVar2 = (k42.t) c6Var3.getValue();
                    if (tVar2 == null) {
                        bfVar2.CD(-753044873);
                    } else {
                        bfVar2.CD(-753044872);
                        f36.fw.BR(null, j77.fg.BB(tVar2, bfVar2, 0).CG, bfVar2, 0);
                    }
                    bfVar2.Z(false);
                    bfVar2.Z(true);
                } else {
                    bfVar2.C4();
                }
                return b2Var;
            case 5:
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar4;
                if (bfVar3.C1((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    String str = (String) c6Var.getValue();
                    j93.b3 b3Var = j93.b4.B;
                    h0.kt.C(str, androidx.compose.ui.platform.b.B(n1.x.C(e4.q.BB(e4.q.B8(e4.dn.H(sVar, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 4.0f, 7), false, (p69.g) g51.r.C(bfVar3, false, new mc(b44))), "member-typing-line"), j93.b4.B(bfVar3).D4, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, j93.b4.D(bfVar3).W.B.V, bfVar3, 0, 24960, 110584);
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            case 6:
                p69.b bVar2 = (p69.b) obj;
                int iIntValue5 = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) ((h9.m) obj2);
                bfVar4.CD(-1134748216);
                p69.k kVar = (p69.k) c6Var.getValue();
                if (kVar == null) {
                    bfVar4.CD(403503212);
                    list = null;
                } else {
                    bfVar4.CD(428658229);
                    list = (List) kVar.invoke(bVar2, bfVar4, Integer.valueOf(iIntValue5 & 14));
                }
                bfVar4.Z(false);
                if (list == null) {
                    list = p52.b9.CF;
                }
                bfVar4.Z(false);
                return list;
            case 7:
                e4.b2 b2Var2 = (e4.b2) obj;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar5, b2Var2, iIntValue6, iIntValue6);
                if (g51.d.J6(mVar5, iF)) {
                    h9.bf bfVar5 = (h9.bf) mVar5;
                    bfVar5.CD(99999515);
                    h02.b5.H(b2Var2, !((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar5, bfVar5.L(c6Var), new h13.x(c6Var, (byte) 27)), false, bfVar5, iF & 14, 4);
                    bfVar5.Z(false);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 8:
                ((Integer) obj3).getClass();
                h9.bf bfVar6 = (h9.bf) ((h9.m) obj2);
                bfVar6.CD(1552856504);
                e81.bf bfVar7 = (e81.bf) ((Map) c6Var.getValue()).get((String) obj);
                if (bfVar7 == null) {
                    bfVar6.CD(55390249);
                    strQ = null;
                } else {
                    bfVar6.CD(55390250);
                    if (bfVar7 instanceof e81.b7) {
                        strQ = ((e81.b7) bfVar7).CF.F;
                        if (strQ.length() == 0) {
                            strQ = null;
                        }
                    } else if (bfVar7 instanceof e81.bc_) {
                        strQ = ((e81.bc_) bfVar7).K0;
                    } else if (bfVar7 instanceof e81.b6) {
                        strQ = ((e81.b6) bfVar7).JZ;
                    } else if (bfVar7 instanceof e81.b8) {
                        strQ = ((e81.b8) bfVar7).JZ;
                    } else if (bfVar7 instanceof e81.bb) {
                        strQ = ((e81.bb) bfVar7).JX.C;
                    } else {
                        strQ = bfVar7 instanceof e81.b5 ? ((e81.b5) bfVar7).JX.C : ((e81.bd) bfVar7).JZ;
                    }
                    if (strQ == null) {
                        strQ = b5.Q(bfVar6, -956657169, R.string._0_resource_name_obfuscated_res_0x7f141303, bfVar6, false);
                    } else {
                        bfVar6.CD(-956657510);
                        bfVar6.Z(false);
                    }
                }
                bfVar6.Z(false);
                bfVar6.Z(false);
                return strQ;
            case 9:
                m1.cc ccVar2 = (m1.cc) obj;
                m1.d2 d2VarBM2 = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                int iBX2 = ((Boolean) c6Var.getValue()).booleanValue() ? ccVar2.BX(8.0f) : 0;
                return ccVar2.C7(d2VarBM2.CF, d2VarBM2.CG + (iBX2 * 2), bbVar, new i54.c9(d2VarBM2, iBX2, b56));
            case 10:
                m1.cc ccVar3 = (m1.cc) obj;
                m1.d2 d2VarBM3 = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                if (!ccVar3.BP()) {
                    c6Var.setValue(Integer.valueOf(d2VarBM3.CG));
                }
                return ccVar3.C7(d2VarBM3.CF, d2VarBM3.CG, bbVar, new i98.p(d2VarBM3, (byte) 24));
            case 11:
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                h9.bf bfVar8 = (h9.bf) mVar6;
                if (bfVar8.C1((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    h12.r.Q(g98.w.B(g98.d.F.C7, bfVar8, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140d54, bfVar8), ((Boolean) c6Var.getValue()).booleanValue(), (p69.g) g51.r.C(bfVar8, bfVar8.L(c6Var), new ml(c6Var, (byte) 17)), null, new n4.l(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140d55, bfVar8)), null, false, false, null, false, 0, null, bfVar8, 8, 0, 8144);
                } else {
                    bfVar8.C4();
                }
                return b2Var;
            default:
                ((p69.g) c6Var.getValue()).invoke(new l02.bq(((Boolean) obj).booleanValue(), (l02.bp) obj2, (String) obj3));
                return b2Var;
        }
    }
}
