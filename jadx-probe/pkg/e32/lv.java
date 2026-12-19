package e32;

import d54.ss;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class lv {
    public static final f3.l B;
    public static final f3.c C;
    public static final h9.b7 D;
    public static final h9.b7 F;
    public static final float G;
    public static final float H;
    public static final float J;

    static {
        j93.b4.B.getClass();
        f3.l lVar = j93.b3.N;
        B = lVar;
        C = j93.bh.B4(lVar);
        D = new h9.b7(new d37.db((byte) 26), (byte) 0);
        F = new h9.b7(new c26.b5((byte) 13), (byte) 0);
        G = 16.0f;
        H = j93.bh.K().B8;
        J = 700.0f;
    }

    public static final void B(j6.w wVar, boolean z, boolean z8, i9.d dVar, i9.d dVar2, i9.d dVar3, i9.d dVar4, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-804363827);
        int iGQ = g51.d.GQ(bfVar, dVar4, i, g51.d.GM(bfVar, dVar3, i, g51.d.GJ(bfVar, dVar2, i, g51.d.GF(bfVar, dVar, i, g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, wVar, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            WeakHashMap weakHashMap = e4.f4.B4;
            e4.f fVar = e4.cx.F(bfVar).D;
            e4.f2 f2VarB = k67.cj.B(null, bfVar, 0, 1);
            e4.f fVar2 = e4.cx.F(bfVar).G;
            k67.d9 d9Var = (k67.d9) bfVar.Q(k67.dd.B);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new e4.cm();
                bfVar.CQ(objBV);
            }
            e4.cm cmVar = (e4.cm) objBV;
            j6.w wVarG = j6.s.CF;
            if (z) {
                bfVar.CD(100493640);
                wVarG = G(wVarG, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(100494677);
                bfVar.Z(false);
            }
            List listT = p52.v.T(dVar3, dVar2, dVar4, dVar);
            j6.w wVarTS = e4.q.B4(wVar, (p69.g) g51.r.B(bfVar, new lr(cmVar, (byte) 0))).TS(wVarG);
            boolean zL = bfVar.L(fVar2) | bfVar.L(d9Var) | g51.r.D(iGQ, 256) | bfVar.L(fVar) | bfVar.L(f2VarB);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new lt(fVar2, d9Var, cmVar, z8, fVar, f2VarB);
                bfVar.CQ(objBV2);
            }
            m1.ch chVar = (m1.ch) objBV2;
            i9.d dVarK = m1.x.K(listT);
            boolean zL2 = bfVar.L(chVar);
            Object objBV3 = bfVar.BV();
            if (zL2 || objBV3 == bsVar) {
                objBV3 = h0.ct.Z(chVar, bfVar);
            }
            g51.h.B(bfVar, wVarTS, (m1.c7) objBV3);
            d98.fq.W(0, dVarK, bfVar, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.cc(wVar, z, z8, dVar, dVar2, dVar3, dVar4, i);
        }
    }

    public static final void C(e4.d3 d3Var, j6.w wVar, i9.d dVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2084190659);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, dVar, i, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, d3Var, i, i))))) {
            if ((i24 & 2) != 0) {
                wVar = j6.s.CF;
            }
            Boolean bool = (Boolean) ((p69.b) bfVar.Q(g87.l.B)).invoke();
            boolean zBooleanValue = bool.booleanValue();
            h9.b7 b7Var = h0.bw.B;
            j93.b3 b3Var = j93.b4.B;
            h9.j.D(new h9.cs[]{e8.l.L(j93.b4.B(bfVar).B.DR(), b7Var), g99.h.B.B(bool)}, i9.k.G(395115779, new d45.c5((Object) wVar, zBooleanValue, (Object) d3Var, (Object) dVar, (byte) 15), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.pj((Object) d3Var, (Object) wVar, (Object) dVar, i, i24, (byte) 11);
        }
    }

    public static final void D(p69.j jVar, j6.w wVar, o6.h hVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-794449606);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, hVar, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.G5(bfVar, jVar, i, i))))) {
            if ((i24 & 4) != 0) {
                hVar = new o6.h(48.0f);
            }
            Boolean bool = (Boolean) ((p69.b) bfVar.Q(g87.l.B)).invoke();
            boolean zBooleanValue = bool.booleanValue();
            h9.b7 b7Var = h0.bw.B;
            j93.b3 b3Var = j93.b4.B;
            h9.j.D(new h9.cs[]{e8.l.L(j93.b4.B(bfVar).B.DR(), b7Var), g99.h.B.B(bool)}, i9.k.G(-726172550, new d45.c5((Object) wVar, zBooleanValue, (Object) hVar, (Object) jVar, (byte) 14), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.pj((Object) jVar, (Object) wVar, (Object) hVar, i, i24, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    public static final void F(Object obj, p69.g gVar, p69.g gVar2, h9.m mVar, int i, int i24) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1168185004);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, gVar2, i, g51.d.G9(bfVar, gVar, i, i24, g51.d.G5(bfVar, obj, i, i))))) {
            int i39 = i24 & 2;
            h9.bs bsVar = h9.l.B;
            if (i39 != 0) {
                Object objBV = bfVar.BV();
                if (objBV == bsVar) {
                    objBV = new e29.v((byte) 23);
                    bfVar.CQ(objBV);
                }
                gVar = (p69.g) objBV;
            }
            k61.h hVarBJ = k26.h.BJ(bfVar);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(obj);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var = (h9.c6) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(null);
                bfVar.CQ(objBV3);
            }
            h9.c6 c6Var2 = (h9.c6) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV4);
            }
            h9.c6 c6Var3 = (h9.c6) objBV4;
            if (!obj.equals(c6Var.getValue())) {
                c6Var.setValue(obj);
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    c6Var2.setValue(hVarBJ.BD() ? hVarBJ.BK() : null);
                    if (((k61.cm) c6Var2.getValue()) != null) {
                        z = ((Boolean) gVar.invoke(hVarBJ)).booleanValue();
                    }
                    c6Var3.setValue(Boolean.valueOf(z));
                    j4.k.F(lVarB, lVarC, gVarG);
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            }
            h9.c6 c6VarBS = h9.j.BS(gVar2, bfVar);
            k61.cm cmVar = (k61.cm) c6Var2.getValue();
            if (cmVar == null) {
                bfVar.CD(-719709501);
                bfVar.Z(false);
            } else {
                bfVar.CD(-719709500);
                h9.j.P(cmVar, obj, (p69.j) g51.r.C(bfVar, bfVar.L(hVarBJ) | bfVar.N(cmVar) | bfVar.L(c6VarBS), new d47.cf((Object) hVarBJ, (Object) cmVar, (Object) c6Var3, (Object) c6VarBS, (Object) c6Var2, (byte) 24)), bfVar);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.pj(obj, (Object) gVar, (Object) gVar2, i, i24, (byte) 10);
        }
    }

    public static final j6.w G(j6.w wVar, h9.m mVar) {
        e4.f2 f2VarB = k67.cj.B(null, mVar, 0, 1);
        WeakHashMap weakHashMap = e4.f4.B4;
        return e4.q.BM(wVar, new e4.ds(f2VarB, e4.cx.F(mVar).G));
    }

    public static final float H(h9.m mVar) {
        return ss.B(G, 2.0f, 0.0f, d98.fq.B((Number) ((h9.bf) mVar).Q(j93.d2.B), 768.0f, 0.0f), 0.0f);
    }

    public static final h9.c6 J(boolean z, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
        e4.f2 f2VarB = k67.cj.B(null, bfVar, 0, 1);
        WeakHashMap weakHashMap = e4.f4.B4;
        e4.f fVar = e4.cx.F(bfVar).D;
        e4.dz dzVarW = k67.bc_.W(bfVar);
        e4.f fVar2 = e4.cx.F(bfVar).G;
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        h9.c6 c6VarBS = h9.j.BS(Boolean.valueOf(z), bfVar);
        h9.c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
        boolean zL = bfVar.L(dtVar) | bfVar.L(bVar2);
        boolean z8 = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.L(bVar3)) && (i & 3072) != 2048) {
            z8 = false;
        }
        boolean z10 = zL | z8;
        boolean z11 = true;
        if ((((57344 & i) ^ 24576) <= 16384 || !bfVar.L(bVar4)) && (i & 24576) != 16384) {
            z11 = false;
        }
        h9.c6 c6VarBS3 = h9.j.BS((p69.g) g51.r.C(bfVar, z10 | z11, new e00.cj((Object) dtVar, bVar2, (Object) bVar3, (Object) bVar4, (byte) 20)), bfVar);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        h9.j.Q(new Object[]{dtVar, f2VarB, fVar, dzVarW, fVar2, dVar}, (p69.j) g51.r.C(bfVar, bfVar.L(dzVarW) | bfVar.L(dVar) | bfVar.L(fVar2) | bfVar.L(fVar) | bfVar.L(c6VarBS) | bfVar.L(c6VarBS2) | bfVar.L(c6VarBS3) | bfVar.L(f2VarB) | bfVar.L(dtVar), new d72.df(dzVarW, dVar, fVar2, fVar, f2VarB, dtVar, c6VarBS, c6VarBS2, c6VarBS3, c6Var)), bfVar);
        return c6Var;
    }
}
