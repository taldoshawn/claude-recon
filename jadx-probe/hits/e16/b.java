package e16;

import d37.ht;
import d37.v;
import d58.t;
import d62.b7;
import e00.b1;
import e00.cc;
import e00.fs;
import e4.b5;
import e4.cj;
import e4.d3;
import e4.dn;
import e4.q;
import e6.b8;
import f44.fp;
import f44.hz;
import f44.k5;
import f44.l0;
import f44.lv;
import f88.qr;
import f88.qs;
import g51.r;
import h14.fw;
import h9.bf;
import h9.ct;
import h9.m;
import j6.s;
import j6.w;
import java.util.List;
import k67.cd;
import n1.x;
import p52.b9;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static final void B(qs qsVar, w wVar, fw fwVar, p69.j jVar, List list, boolean z, p69.b bVar, boolean z8, m mVar, int i, int i24) {
        p69.j jVarG;
        i9.d dVarG;
        bf bfVar = (bf) mVar;
        bfVar.CG(-941706560);
        int iF5 = g51.d.F5(bfVar, z8, i, i24, g51.d.GS(bfVar, bVar, i, i24, g51.d.D6(bfVar, z, i, i24, g51.d.HL(bfVar, list, i, i24, g51.d.GH(bfVar, jVar, i, i24, g51.d.BH(bfVar, fwVar, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, qsVar, i, i))))))));
        if (g51.d.JB(bfVar, iF5)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 8) != 0) {
                    jVar = null;
                }
                if ((i24 & 16) != 0) {
                    list = b9.CF;
                }
                if ((i24 & 64) != 0) {
                    bVar = null;
                }
                int i39 = i24 & 128;
                wVar = s.CF;
                if (i39 != 0) {
                    z8 = false;
                }
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            boolean zD = r.D(iF5, 4);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = h27.d.H(qsVar);
                bfVar.CQ(objBV);
            }
            k5 k5VarP = l0.P((h26.r) objBV, null, null, (p69.j) r.C(bfVar, false, new t((byte) 9, 2, null)), 3, null, bfVar, 196608, 206);
            b8 b8VarH = cd.H(0, bfVar, 1);
            d3 d3VarD = q.D(0.0f, 0.0f, 0.0f, fwVar.C, 7);
            if (jVar == null) {
                bfVar.CD(347603400);
                List list2 = list.isEmpty() ? null : list;
                if (list2 == null) {
                    bfVar.CD(347603399);
                    bfVar.Z(false);
                    jVarG = null;
                } else {
                    bfVar.CD(347603400);
                    jVarG = i9.k.G(-1193441749, new cc(list2, fwVar, (byte) 18), bfVar);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(1258137173);
                bfVar.Z(false);
                jVarG = jVar;
            }
            qr qrVar = qsVar.G;
            if (qrVar == null) {
                bfVar.CD(347812557);
                bfVar.Z(false);
            } else {
                bfVar.CD(347841232);
                jVarG = i9.k.G(-1660789533, new cc(jVarG, qrVar, (byte) 19), bfVar);
                bfVar.Z(false);
            }
            p69.b bVar2 = bVar;
            if (z) {
                bfVar.CD(1258151676);
                dVarG = i9.k.G(1116990237, new d43.l(bVar2, (byte) 20), bfVar);
                bfVar.Z(false);
            } else if (bVar != null) {
                bfVar.CD(1258153711);
                dVarG = i9.k.G(-1119074156, new d43.l(bVar2, (byte) 21), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(348214781);
                bfVar.Z(false);
                dVarG = null;
            }
            boolean z10 = z8;
            if (jVarG == null) {
                bfVar.CD(348255392);
                l0.B(k5VarP, d3VarD, wVar, b8VarH, false, z10, null, null, null, null, dVarG, null, null, null, null, null, null, 0, null, null, null, bfVar, ((iF5 << 3) & 896) | 24584 | ((iF5 >> 6) & 458752), 0, 0, 2096064);
                bfVar.Z(false);
            } else {
                bfVar.CD(348457946);
                g51.h.B(bfVar, q.BB(dn.D(wVar, 1.0f), 0.0f, fwVar.D, 0.0f, 0.0f, 13), b5.B(q.D, j6.c.K1, bfVar, 0));
                jVarG.invoke(bfVar, 0);
                l0.B(k5VarP, d3VarD, new cj(1.0f, true), b8VarH, false, z10, null, null, null, null, dVarG, null, null, null, null, null, null, 0, null, null, null, bfVar, ((iF5 >> 6) & 458752) | 24584, 0, 0, 2096064);
                bfVar.Z(true);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b7(qsVar, wVar, fwVar, jVar, list, z, bVar, z8, i, i24);
        }
    }

    public static final void C(qs qsVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(281248969);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, qsVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            boolean zD = r.D(iB5, 4);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = h27.d.H(qsVar);
                bfVar.CQ(objBV);
            }
            fp.S(x.B(wVar, (p69.g) r.C(bfVar, false, new e15.f((byte) 4))), (h26.r) objBV, 0.3f, 12, 0, false, null, null, null, 0, bfVar, 0, 1008);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b1(qsVar, wVar, i, (byte) 13);
        }
    }

    public static final void D(qr qrVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1872358946);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(qrVar.ordinal()) ? 4 : 2) | i;
        }
        if (g51.d.J9(bfVar, i24)) {
            int iOrdinal = qrVar.ordinal();
            int i39 = 1;
            if (iOrdinal != 0) {
                i39 = 2;
                if (iOrdinal != 1) {
                    i39 = 3;
                    if (iOrdinal != 2) {
                        i39 = 4;
                    }
                }
            }
            fp.B6(null, i39, bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fs(qrVar, i, (byte) 10);
        }
    }

    public static final void F(qs qsVar, w wVar, p69.b bVar, boolean z, m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1957296887);
        int iC6 = g51.d.C6(bfVar, z, i, i24, g51.d.GD(bfVar, bVar, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, qsVar, i, i))));
        if (g51.d.JC(bfVar, iC6)) {
            if ((i24 & 4) != 0) {
                bVar = null;
            }
            wVar = s.CF;
            g51.h.B(bfVar, dn.H(wVar, 1.0f), b5.B(q.D, j6.c.K1, bfVar, 0));
            qr qrVar = qsVar.G;
            if (qrVar == null) {
                bfVar.CD(51044206);
            } else {
                bfVar.CD(51044207);
                D(qrVar, bfVar, 0);
            }
            bfVar.Z(false);
            String str = qsVar.B;
            qs.d dVar = qsVar.D;
            hz.F(str, str, dVar != null ? dVar.B : 0, dVar != null ? dVar.C : 0, null, null, z, null, null, false, null, bfVar, (iC6 << 9) & 3670016, 0, 1968);
            G(bVar, bfVar, (iC6 >> 6) & 14);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ht(qsVar, wVar, bVar, z, i, i24);
        }
    }

    public static final void G(p69.b bVar, m mVar, int i) {
        i9.d dVarG;
        bf bfVar = (bf) mVar;
        bfVar.CG(-2002760664);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, bVar, i, i))) {
            if (bVar == null) {
                bfVar.CD(1442821516);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(1442821517);
                dVarG = i9.k.G(1504535635, new d43.l(bVar, (byte) 22), bfVar);
                bfVar.Z(false);
            }
            lv.BF(null, dVarG, bfVar, 0, 1);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new v(bVar, false, i, (byte) 18);
        }
    }
}
