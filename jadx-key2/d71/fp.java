package d71;

import d54.vz;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fp implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.cr CG;
    public final /* synthetic */ boolean CH;

    public /* synthetic */ fp(d69.cr crVar, boolean z, byte b) {
        this.CF = b;
        this.CG = crVar;
        this.CH = z;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String strK;
        long jBQ;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        j6.w wVarP = j6.s.CF;
        boolean z = this.CH;
        d69.cr crVar = this.CG;
        switch (b) {
            case 0:
                e4.dg dgVar = (e4.dg) obj;
                h9.m mVar = (h9.m) obj2;
                if (!d55.fc.S((Integer) obj3, mVar, dgVar, mVar)) {
                    ((h9.bf) mVar).C4();
                } else {
                    k67.fq.F(rt.CK, n1.x.B(dgVar.C(wVarP, 1.0f, false), (p69.g) g51.r.C(mVar, false, new fb((byte) 2))), null, i9.k.G(1622695951, new fp(crVar, z, (byte) 1), mVar), mVar, 3072, 4);
                    e4.q.F(e4.dn.B2(wVarP, 3.0f), mVar);
                    g98.j.D(g98.d.F.BM, null, null, g98.l.CH, 0L, mVar, 3120, 20);
                }
                break;
            default:
                rt rtVar = (rt) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((h9.bf) mVar2).J(rtVar.ordinal()) ? 4 : 2;
                }
                if (!g51.d.J6(mVar2, iIntValue)) {
                    ((h9.bf) mVar2).C4();
                } else {
                    g51.h.B(mVar2, wVarP, e4.dc.B(e4.q.B, j6.c.JZ, mVar2, 48));
                    rt rtVar2 = rt.CF;
                    if (rtVar == rtVar2) {
                        h9.bf bfVar = (h9.bf) mVar2;
                        bfVar.CD(-1469503190);
                        int i = crVar.B;
                        if (z) {
                            bfVar.CD(-1469501672);
                            j93.b3 b3Var = j93.b4.B;
                            jBQ = j93.b4.B(mVar2).B.BQ();
                        } else {
                            bfVar.CD(-1469500494);
                            jBQ = ((k3.b1) bfVar.Q(h0.bw.B)).B;
                        }
                        bfVar.Z(false);
                        fs.C(jBQ, mVar2, i, 0);
                        bfVar.Z(false);
                    } else {
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        bfVar2.CD(-1469500025);
                        e4.q.F(e4.dn.B2(wVarP, 2.0f), mVar2);
                        bfVar2.Z(false);
                    }
                    String str = crVar.C;
                    if (str == null || rtVar == rt.CG) {
                        str = null;
                    }
                    if (rtVar == rt.CH) {
                        h9.bf bfVar3 = (h9.bf) mVar2;
                        bfVar3.CD(1690288934);
                        g98.j.D(g98.d.F.GJ, null, null, null, 0L, mVar2, 48, 28);
                        bfVar3.Z(false);
                    } else {
                        h9.bf bfVar4 = (h9.bf) mVar2;
                        bfVar4.CD(1690469509);
                        if (str == null) {
                            strK = d55.fc.K(bfVar4, -1469488326, R.string._0_resource_name_obfuscated_res_0x7f1402b3, mVar2, false);
                        } else {
                            bfVar4.CD(-1469488574);
                            bfVar4.Z(false);
                            strK = str;
                        }
                        j93.b3 b3Var2 = j93.b4.B;
                        n4.bs bsVar = j93.b4.D(mVar2).W.B.Q;
                        if (str != null) {
                            bfVar4.CD(-1469479402);
                            wVarP = m1.x.P(wVarP, new vz((k67.bc_.J(15, mVar2) * (rtVar != rtVar2 ? 3.0f : 4.5f)) + 0.0f, (byte) 2));
                        } else {
                            bfVar4.CD(-1469476877);
                        }
                        bfVar4.Z(false);
                        h0.kt.C(strK, wVarP, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bsVar, mVar2, 0, 24960, 110588);
                        bfVar4.Z(false);
                    }
                    ((h9.bf) mVar2).Z(true);
                }
                break;
        }
        return b2Var;
    }
}
