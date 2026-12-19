package j82;

import c70.jm;
import c70.mj;
import d09.n1;
import d09.n2;
import d09.n3;
import d09.nm;
import d09.nn;
import d09.np;
import d09.nq;
import d09.nr;
import d09.ns;
import d09.nt;
import d09.nv;
import d09.nw;
import d09.nx;
import d09.nz;
import d09.p0;
import d09.p1;
import d09.p2;
import d09.p3;
import d09.p4;
import d09.p5;
import d09.p6;
import d09.p7;
import d09.p9;
import d09.pb;
import d09.rs;
import d09.rt;
import d09.rv;
import d09.rw;
import d09.s1;
import d09.s3;
import d09.s8;
import d71.px;
import h34.gf;
import j83.k9;
import j83.kb;
import j83.kc;
import j83.kd;
import j83.kf;
import j83.kg;
import j83.kh;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public final class fh {
    public static final long BL;
    public static final long BM;
    public static final long BN;
    public static final long BP;
    public static final long BQ;
    public static final long BR;
    public static final long BS;
    public static final long BT;
    public static final long BV;
    public static final long BW;
    public static final long BX;
    public static final long BZ;
    public static final long C0;
    public static final long C1;
    public static final long C2;
    public static final long C3;
    public static final long C4;
    public static final long C5;
    public static final long C6;
    public static final long C7;
    public static final long C8;
    public static final /* synthetic */ int C9 = 0;
    public final String B;
    public d44.w B2;
    public dq B6;
    public dm B7;
    public dq B8;
    public b09.b BC;
    public i02.dl BD;
    public p90.cx BF;
    public j78.d8 BG;
    public dh BJ;
    public int BK;
    public final pb C;
    public final cj D;
    public final fl F;
    public final h43.bv G;
    public final i46.bn H;
    public final i46.bp J;
    public final g90.g8 K;
    public final p90.b8 L;
    public final g12.z M;
    public final p80.z N;
    public final g73.b P;
    public final p69.g Q;
    public final e58.b0 R;
    public final j29.bf S;
    public final j57.b0 T;
    public final j57.b0 V;
    public final j57.b0 W;
    public final j57.b0 X;
    public final fk Z;
    public final h9.cj B0 = h9.j.BH(d6.CF);
    public final h9.cj B1 = h9.j.BH(null);
    public final h9.cf B3 = new h9.cf(0);
    public final h9.cj B4 = h9.j.BH(null);
    public final h9.cj B5 = h9.j.BH(null);
    public final p93.d1 B9 = p93.v.D(0);
    public final h9.cj BB = h9.j.BH(Boolean.FALSE);
    public final h9.cj BH = h9.j.BH(null);

    static {
        pb.B.getClass();
        BL = p9.C;
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        BM = p80.l.W(10, mVar);
        BN = p80.l.W(60, mVar);
        BP = p80.l.W(35, mVar);
        BQ = p80.l.W(120, mVar);
        p80.m mVar2 = p80.m.MINUTES;
        BR = p80.l.W(30, mVar2);
        BS = p80.l.W(3, mVar);
        BT = p80.l.W(1, mVar);
        BV = p80.l.W(14, mVar2);
        BW = p80.l.W(10, mVar);
        BX = p80.l.W(10, mVar);
        long jW = p80.l.W(155, mVar);
        BZ = jW;
        C0 = p80.j.B1(p80.j.B1(jW, p80.l.W(65, mVar)), p80.l.W(5, mVar));
        C1 = p80.l.W(85, mVar);
        C2 = p80.l.W(85, mVar);
        C3 = p80.l.W(5, mVar2);
        C4 = p80.l.W(4, mVar2);
        C5 = p80.l.W(2, mVar2);
        C6 = p80.l.W(50, mVar);
        C7 = p80.l.W(30, mVar);
        C8 = p80.l.W(450, mVar);
    }

    public fh(String str, pb pbVar, cj cjVar, fl flVar, h43.bv bvVar, i46.bn bnVar, i46.bp bpVar, g90.g8 g8Var, p90.b8 b8Var, g12.z zVar, g62.d dVar, g73.b bVar, p69.g gVar, e58.b0 b0Var, j29.bf bfVar, j57.b0 b0Var2, j57.b0 b0Var3, j57.b0 b0Var4, j57.b0 b0Var5, fk fkVar) {
        this.B = str;
        this.C = pbVar;
        this.D = cjVar;
        this.F = flVar;
        this.G = bvVar;
        this.H = bnVar;
        this.J = bpVar;
        this.K = g8Var;
        this.L = b8Var;
        this.M = zVar;
        this.N = dVar;
        this.P = bVar;
        this.Q = gVar;
        this.R = b0Var;
        this.S = bfVar;
        this.T = b0Var2;
        this.V = b0Var3;
        this.W = b0Var4;
        this.X = b0Var5;
        this.Z = fkVar;
    }

    public static boolean B0(d5 d5Var) {
        return (d5Var == d5.CF || d5Var == d5.CL) ? false : true;
    }

    public static boolean B7(cs csVar) {
        if (csVar instanceof cl) {
            s1 s1Var = ((cl) csVar).B;
            if (!(s1Var instanceof rt) && !(s1Var instanceof rv)) {
                return false;
            }
        } else if (!(csVar instanceof cm) && !p70.q.H(csVar, cq.CH)) {
            if (p70.q.H(csVar, cp.CH) || p70.q.H(csVar, bm.CH) || p70.q.H(csVar, cr.CH) || p70.q.H(csVar, cn.CH)) {
                return false;
            }
            o80.k.X();
            return false;
        }
        return true;
    }

    public static long BB(d5 d5Var) {
        return (d5Var == d5.JX || d5Var == d5.CP) ? C2 : C3;
    }

    public static cs BH(cs csVar, p80.t tVar) {
        rs rsVar;
        long jB;
        cl clVar = csVar instanceof cl ? (cl) csVar : null;
        s1 s1Var = clVar != null ? clVar.B : null;
        rw rwVar = !(s1Var instanceof rw) ? null : (rw) s1Var;
        if (rwVar != null && (rsVar = rwVar.B) != null) {
            long j = rsVar.C;
            if (tVar != null) {
                jB = tVar.B();
            } else {
                p80.h hVar = p80.j.CG;
                jB = 0;
            }
            csVar = new cl(new rw(new rs(rsVar.B, ((p80.j) d37.b5.B8(new p80.j(p80.j.B1(j, jB)), 0L)).CF, rsVar.D)));
        }
        return csVar;
    }

    public static dg BN() {
        return new dg(null, 10, dn.CJ, false, null, null, false, false, false, 504);
    }

    public static Object D(p90.bd bdVar, g29.g gVar) {
        Object objB = gVar.CG;
        try {
            if (gVar.CH) {
                p51.j.F(objB);
            } else {
                p51.j.F(objB);
                gVar.CH = true;
                objB = bdVar.B(gVar);
                p59.b bVar = p59.b.CF;
                if (objB == bVar) {
                    return bVar;
                }
            }
            return (cs) objB;
        } catch (CancellationException unused) {
            p90.b9.X(gVar.getContext());
            return cr.CH;
        }
    }

    public static dg J(p7 p7Var, dp dpVar, d09.m mVar, boolean z, String str, boolean z8, boolean z10, boolean z11) {
        dg dgVar;
        boolean zH = p70.q.H(p7Var, nr.CH);
        d5 d5Var = d5.CG;
        ns nsVar = ns.CH;
        if (zH || p70.q.H(p7Var, nsVar)) {
            dgVar = new dg(d5.CF, 2, dn.CG, false, str, mVar, false, p70.q.H(p7Var, nsVar), false, 328);
        } else {
            boolean zH2 = p70.q.H(p7Var, nq.CH);
            d5 d5Var2 = d5.CM;
            dn dnVar = dn.CH;
            if (zH2) {
                int iOrdinal = dpVar.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    d5Var2 = d5Var;
                } else if (iOrdinal != 2) {
                    d5Var2 = null;
                }
                dgVar = new dg(d5Var2, dpVar != dp.CG ? 3 : 4, dnVar, false, null, null, false, false, z11, 248);
            } else if (p70.q.H(p7Var, nw.CH)) {
                boolean z12 = true;
                if (!z8 && dpVar != dp.CJ) {
                    z12 = false;
                }
                dgVar = new dg(d5.CH, 3, dnVar, false, str, null, z12, false, false, 424);
            } else {
                boolean zH3 = p70.q.H(p7Var, p0.CH);
                d5 d5Var3 = d5.CJ;
                if (zH3) {
                    dgVar = new dg(d5Var3, 3, dnVar, z, null, null, false, false, false, 496);
                } else if (p70.q.H(p7Var, p1.CH)) {
                    dgVar = new dg(d5Var3, 3, dnVar, true, null, null, false, false, false, 496);
                } else if (p70.q.H(p7Var, p3.CH)) {
                    dgVar = new dg(d5.CK, 3, dnVar, false, null, null, false, false, false, 504);
                } else if (p70.q.H(p7Var, np.CH)) {
                    dgVar = new dg(d5.CL, 3, dnVar, false, null, null, false, false, false, 504);
                } else if (p70.q.H(p7Var, nv.CH)) {
                    dgVar = new dg(d5Var2, 3, dnVar, false, null, null, false, false, false, 504);
                } else if (p70.q.H(p7Var, nt.CH)) {
                    dgVar = new dg(d5.CN, 3, dnVar, false, null, null, false, false, false, 504);
                } else {
                    boolean zH4 = p70.q.H(p7Var, nz.CH);
                    dn dnVar2 = dn.CJ;
                    if (zH4) {
                        dgVar = new dg(null, 6, dnVar2, false, null, null, false, false, false, 504);
                    } else if (p70.q.H(p7Var, p2.CH) || p70.q.H(p7Var, p5.CH)) {
                        dgVar = new dg(null, 10, dnVar2, false, null, null, false, false, false, 504);
                    } else if (p70.q.H(p7Var, p6.CH)) {
                        dgVar = new dg(null, 9, dnVar2, false, null, null, false, false, false, 504);
                    } else {
                        if (!p70.q.H(p7Var, p4.CH) && !(p7Var instanceof nn) && !p70.q.H(p7Var, nx.CH)) {
                            o80.k.X();
                            return null;
                        }
                        dgVar = new dg(null, 9, dn.CF, false, null, null, false, false, false, 504);
                    }
                }
            }
        }
        return z10 ? new dg(d5Var, 4, dgVar.D, false, null, null, false, false, false, 504) : dgVar;
    }

    public static /* synthetic */ dg K(p7 p7Var, dp dpVar, d09.m mVar, boolean z, String str, boolean z8, boolean z10, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            z8 = false;
        }
        return J(p7Var, dpVar, mVar, z, str, z8, false, z10);
    }

    public static final void M(p70.b2 b2Var, fh fhVar, p70.b7 b7Var, dh dhVar, cs csVar) {
        if (b2Var.CF) {
            if (!p70.q.H(csVar, cn.CH) && !p70.q.H(csVar, cp.CH)) {
                b2Var.CF = false;
                b7Var.CF = null;
                return;
            }
            p80.t tVarD7 = fhVar.N.B().D7(C8);
            p80.t tVar = (p80.t) ((Map) fhVar.D.J.getValue()).get(new nm(dhVar.J));
            if (tVar != null) {
                int i = ck.C;
                if (p80.j.J(tVarD7.B(), tVar.B()) > 0) {
                    tVarD7 = tVar;
                }
            }
            b7Var.CF = tVarD7;
        }
    }

    public static final Object N(dh dhVar, p70.b7 b7Var, p70.b7 b7Var2, p70.b2 b2Var, fh fhVar, b10.l lVar, cx cxVar, p80.t tVar, p70.b2 b2Var2, p70.b7 b7Var3, p70.b7 b7Var4, p58.f fVar) {
        b2Var2.CF = false;
        b7Var3.CF = null;
        io.sentry.config.f fVar2 = dhVar.K;
        fVar2.M(bp.CJ);
        ((p93.d1) fVar2.CJ).R(null, Boolean.FALSE);
        b7Var.CF = dp.CG;
        dhVar.T.setValue(gb.CF);
        p80.t tVar2 = (p80.t) b7Var2.CF;
        if (tVar2 != null) {
            b7Var4.CF = tVar2;
        }
        b2Var.CF = true;
        return fhVar.F(cj.M(fhVar.D, fhVar.B, lVar, cxVar, new s3(null), tVar, null, 96), fVar);
    }

    public static final Object P(dh dhVar, p69.g gVar, p58.f fVar) {
        return p93.v.B6(p93.v.M(new g80.m((Object) gVar, (Object) dhVar, (byte) 25)), fVar);
    }

    public final void B(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-938758610);
        int iG5 = g51.d.G5(bfVar, this, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            j77.f7.M(this, this.F, this.G, bfVar, iG5 & 14);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg(this, i, (byte) 2);
        }
    }

    public final boolean B1() {
        if (B2()) {
            return true;
        }
        dh dhVarZ = Z();
        return (dhVarZ == null || !((Boolean) dhVarZ.B3.getValue()).booleanValue() || dhVarZ.B()) ? false : true;
    }

    public final boolean B2() {
        dh dhVarZ;
        dh dhVarZ2;
        dh dhVarZ3;
        kh khVarJ = this.R.J();
        if (!(khVarJ instanceof kb)) {
            if (khVarJ instanceof kg) {
                k9 k9Var = ((kg) khVarJ).CG;
                if (k9Var == null || ((p80.t) k9Var.D.getValue()) != null) {
                }
            } else if (!p70.q.H(khVarJ, kd.CH) && !(khVarJ instanceof kf) && !(khVarJ instanceof kc)) {
                o80.k.X();
                return false;
            }
            dm dmVarB3 = B3();
            if ((dmVarB3 == null || !dmVarB3.C() || ((dw) dmVarB3.H.getValue()) == dw.CF) && (((dhVarZ = Z()) == null || !((Boolean) dhVarZ.B0.getValue()).booleanValue()) && !S() && (((dhVarZ2 = Z()) == null || !((Boolean) dhVarZ2.BB.getValue()).booleanValue()) && (((dhVarZ3 = Z()) == null || !((Boolean) dhVarZ3.BC.getValue()).booleanValue()) && !this.F.C())))) {
                return false;
            }
        }
        return true;
    }

    public final dm B3() {
        return (dm) this.B5.getValue();
    }

    public final d6 B4() {
        return (d6) this.B0.getValue();
    }

    public g2 B5() {
        if (X() != null) {
            return g2.CH;
        }
        return (!BG() || S()) ? g2.CG : g2.CF;
    }

    public final int B6() {
        dh dhVarZ = Z();
        if (dhVarZ == null) {
            return 0;
        }
        if (!(dhVarZ.C() instanceof dt)) {
            dhVarZ = null;
        }
        if (dhVarZ != null) {
            return dhVarZ.F == g3.CF ? 2 : 1;
        }
        return 0;
    }

    public final dm B8() {
        return (dm) this.B4.getValue();
    }

    public final f6 B9() {
        return (f6) this.B1.getValue();
    }

    public final void BC() {
        b09.b bVar = this.BC;
        this.BC = null;
        dm dmVarB8 = B8();
        if (dmVarB8 != null) {
            this.B4.setValue(null);
            BS(null);
            BJ(dmVarB8);
        }
        C1();
        C3(bVar != null ? bVar.CG : null);
        BT(d6.CF);
        this.B1.setValue(null);
    }

    public final void BD(boolean z) {
        p93.d1 d1Var;
        Object value;
        int i;
        dm dmVarB8;
        do {
            d1Var = this.B9;
            value = d1Var.getValue();
            int iIntValue = ((Number) value).intValue();
            i = z ? iIntValue + 1 : iIntValue - 1;
        } while (!d1Var.P(value, Integer.valueOf(i)));
        Boolean boolValueOf = Boolean.valueOf(i > 0);
        h9.cj cjVar = this.BB;
        cjVar.setValue(boolValueOf);
        if (((Boolean) cjVar.getValue()).booleanValue() || (dmVarB8 = B8()) == null) {
            return;
        }
        C2(dmVarB8);
    }

    public final boolean BF() {
        return Z() != null;
    }

    public final boolean BG() {
        dh dhVarZ = Z();
        return dhVarZ != null && (dhVarZ.C() instanceof dt);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    public final void BJ(dm dmVar) {
        cx cxVar;
        C2(dmVar);
        s8 s8Var = dmVar.B;
        b10.l lVarD = s8Var.F.D(null, 0).D();
        int iOrdinal = s8Var.F.F.ordinal();
        if (iOrdinal == 0) {
            cxVar = cv.CH;
        } else if (iOrdinal == 1) {
            cxVar = cw.CH;
        } else if (iOrdinal != 3) {
            cxVar = ct.CH;
        } else {
            cxVar = cv.CH;
        }
        cj.M(this.D, this.B, lVarD, cxVar, new s3(null), dmVar.C, null, 96);
    }

    public final void BK(dh dhVar, boolean z) {
        dhVar.X.setValue(Boolean.TRUE);
        this.Q.invoke(Boolean.valueOf(z));
    }

    public final gf BL(dh dhVar, String str) {
        return new gf(dhVar, str, this, (byte) 29);
    }

    public final boolean BM() {
        p80.t tVar;
        if (!((Boolean) this.W.invoke()).booleanValue()) {
            return false;
        }
        fl flVar = this.F;
        if (!flVar.D() || B1() || !flVar.F() || B3() != null) {
            return false;
        }
        dq dqVar = this.B8;
        return dqVar == null || (tVar = dqVar.F) == null || tVar.D();
    }

    public final p69.g BP(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-526851676);
        p77.b bVar = (p70.m) g51.r.C(bfVar, bfVar.L(this), new fc(1, this, null, "", "46a2af7045c4", 0, (byte) 0));
        if (!((Boolean) this.K.invoke()).booleanValue()) {
            bVar = null;
        }
        bfVar.Z(false);
        return (p69.g) bVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    public final fz BQ(boolean z) {
        boolean z8;
        String str;
        d44.w wVar = this.B2;
        if (wVar == null) {
            dh dhVarZ = Z();
            if (dhVarZ == null || (str = dhVarZ.G) == null) {
                return null;
            }
            return new b09.b(str, (byte) 12);
        }
        d5 d5Var = (d5) wVar.D;
        p80.t tVar = (p80.t) wVar.F;
        String str2 = (String) wVar.B;
        if (str2 == null) {
            return null;
        }
        boolean z10 = p80.j.J(tVar.B(), C4) <= 0 && p80.j.J(((p80.t) wVar.G).B(), C3) <= 0;
        if (z) {
            int iOrdinal = d5Var.ordinal();
            if (iOrdinal == 5) {
                z10 = true;
            } else {
                if (iOrdinal != 8) {
                    if (iOrdinal == 9) {
                    }
                } else if (p80.j.J(tVar.B(), C5) <= 0) {
                    z10 = true;
                }
                z10 = false;
            }
            z8 = z10;
        }
        fx fxVar = new fx(str2, d5Var);
        if (z8) {
            return fxVar;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    public final boolean BR(dh dhVar, mj mjVar) {
        boolean zEquals;
        String str = dhVar.D;
        if (str == null) {
            return false;
        }
        String strP = this.H.B.P();
        if (strP == null) {
            zEquals = true;
            if (str != null) {
                zEquals = false;
            }
        } else if (str != null) {
            zEquals = strP.equals(str);
        } else {
            zEquals = false;
        }
        if (zEquals) {
            return this.J.D(mjVar);
        }
        return false;
    }

    public final void BS(dm dmVar) {
        this.B5.setValue(dmVar);
    }

    public final void BT(d6 d6Var) {
        this.B0.setValue(d6Var);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f1 A[PHI: r9 r10 r13 r14 r15 r38
      0x01f1: PHI (r9v2 j82.dh) = (r9v0 j82.dh), (r9v3 j82.dh) binds: [B:97:0x01a2, B:101:0x01ef] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r10v8 long) = (r10v5 long), (r10v9 long) binds: [B:97:0x01a2, B:101:0x01ef] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r13v6 int) = (r13v1 int), (r13v7 int) binds: [B:97:0x01a2, B:101:0x01ef] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r14v4 int) = (r14v1 int), (r14v5 int) binds: [B:97:0x01a2, B:101:0x01ef] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r15v5 j82.dn) = (r15v1 j82.dn), (r15v6 j82.dn) binds: [B:97:0x01a2, B:101:0x01ef] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r38v2 p80.t) = (r38v0 p80.t), (r38v3 p80.t) binds: [B:97:0x01a2, B:101:0x01ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:105:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:112:0x020c  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02da  */
    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x023d, code lost:
    
        if (r3 != r34) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0302, code lost:
    
        if (p90.b9.W(r0, r39) == r34) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e6, code lost:
    
        if (r3 != r34) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:152:0x0302 -> B:154:0x0305). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BV(j82.dh r36, j82.dg r37, p80.t r38, j82.fd r39) {
        /*
            Method dump skipped, instruction units count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.fh.BV(j82.dh, j82.dg, p80.t, j82.fd):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x025c  */
    /* JADX WARN: Code duplicated, block: B:11:0x00cb A[DONT_INVERT, PHI: r7 r10 r11 r12 r13 r15 r28
      0x00cb: PHI (r7v1 p80.t) = 
      (r7v0 p80.t)
      (r7v5 p80.t)
      (r7v5 p80.t)
      (r7v5 p80.t)
      (r7v5 p80.t)
      (r7v5 p80.t)
      (r7v9 p80.t)
      (r7v11 p80.t)
      (r7v13 p80.t)
      (r7v15 p80.t)
      (r7v17 p80.t)
     binds: [B:3:0x001b, B:195:0x044e, B:126:0x034b, B:123:0x0322, B:109:0x02de, B:101:0x0288, B:8:0x007b, B:7:0x0064, B:6:0x004d, B:5:0x0036, B:4:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r10v1 j82.dh) = 
      (r10v0 j82.dh)
      (r10v4 j82.dh)
      (r10v4 j82.dh)
      (r10v4 j82.dh)
      (r10v4 j82.dh)
      (r10v4 j82.dh)
      (r10v6 j82.dh)
      (r10v7 j82.dh)
      (r10v8 j82.dh)
      (r10v9 j82.dh)
      (r10v10 j82.dh)
     binds: [B:3:0x001b, B:195:0x044e, B:126:0x034b, B:123:0x0322, B:109:0x02de, B:101:0x0288, B:8:0x007b, B:7:0x0064, B:6:0x004d, B:5:0x0036, B:4:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r11v1 int) = 
      (r11v0 int)
      (r11v5 int)
      (r11v5 int)
      (r11v6 int)
      (r11v5 int)
      (r11v5 int)
      (r11v9 int)
      (r11v10 int)
      (r11v11 int)
      (r11v12 int)
      (r11v13 int)
     binds: [B:3:0x001b, B:195:0x044e, B:126:0x034b, B:123:0x0322, B:109:0x02de, B:101:0x0288, B:8:0x007b, B:7:0x0064, B:6:0x004d, B:5:0x0036, B:4:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r12v1 j82.f0) = 
      (r12v0 j82.f0)
      (r12v6 j82.f0)
      (r12v4 j82.f0)
      (r12v4 j82.f0)
      (r12v4 j82.f0)
      (r12v4 j82.f0)
      (r12v10 j82.f0)
      (r12v11 j82.f0)
      (r12v12 j82.f0)
      (r12v13 j82.f0)
      (r12v14 j82.f0)
     binds: [B:3:0x001b, B:195:0x044e, B:126:0x034b, B:123:0x0322, B:109:0x02de, B:101:0x0288, B:8:0x007b, B:7:0x0064, B:6:0x004d, B:5:0x0036, B:4:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r13v1 java.lang.String) = 
      (r13v0 java.lang.String)
      (r13v4 java.lang.String)
      (r13v4 java.lang.String)
      (r13v4 java.lang.String)
      (r13v4 java.lang.String)
      (r13v4 java.lang.String)
      (r13v6 java.lang.String)
      (r13v7 java.lang.String)
      (r13v8 java.lang.String)
      (r13v9 java.lang.String)
      (r13v10 java.lang.String)
     binds: [B:3:0x001b, B:195:0x044e, B:126:0x034b, B:123:0x0322, B:109:0x02de, B:101:0x0288, B:8:0x007b, B:7:0x0064, B:6:0x004d, B:5:0x0036, B:4:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r15v1 p80.t) = 
      (r15v0 p80.t)
      (r15v5 p80.t)
      (r15v5 p80.t)
      (r15v5 p80.t)
      (r15v5 p80.t)
      (r15v5 p80.t)
      (r15v9 p80.t)
      (r15v11 p80.t)
      (r15v13 p80.t)
      (r15v15 p80.t)
      (r15v17 p80.t)
     binds: [B:3:0x001b, B:195:0x044e, B:126:0x034b, B:123:0x0322, B:109:0x02de, B:101:0x0288, B:8:0x007b, B:7:0x0064, B:6:0x004d, B:5:0x0036, B:4:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r28v1 p80.t) = 
      (r28v0 p80.t)
      (r28v5 p80.t)
      (r28v5 p80.t)
      (r28v5 p80.t)
      (r28v5 p80.t)
      (r28v5 p80.t)
      (r28v9 p80.t)
      (r28v11 p80.t)
      (r28v13 p80.t)
      (r28v15 p80.t)
      (r28v17 p80.t)
     binds: [B:3:0x001b, B:195:0x044e, B:126:0x034b, B:123:0x0322, B:109:0x02de, B:101:0x0288, B:8:0x007b, B:7:0x0064, B:6:0x004d, B:5:0x0036, B:4:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:12:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:14:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:17:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:197:0x0451  */
    /* JADX WARN: Code duplicated, block: B:19:0x0109 A[PHI: r7 r10 r11 r12 r13 r14 r15 r28
      0x0109: PHI (r7v2 p80.t) = (r7v1 p80.t), (r7v1 p80.t), (r7v4 p80.t) binds: [B:16:0x00d7, B:18:0x0107, B:10:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r10v2 j82.dh) = (r10v1 j82.dh), (r10v1 j82.dh), (r10v3 j82.dh) binds: [B:16:0x00d7, B:18:0x0107, B:10:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r11v2 int) = (r11v1 int), (r11v1 int), (r11v3 int) binds: [B:16:0x00d7, B:18:0x0107, B:10:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r12v2 j82.f0) = (r12v1 j82.f0), (r12v1 j82.f0), (r12v3 j82.f0) binds: [B:16:0x00d7, B:18:0x0107, B:10:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v1 java.lang.String), (r13v3 java.lang.String) binds: [B:16:0x00d7, B:18:0x0107, B:10:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r14v1 int) = (r14v0 int), (r14v0 int), (r14v2 int) binds: [B:16:0x00d7, B:18:0x0107, B:10:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r15v2 p80.t) = (r15v1 p80.t), (r15v1 p80.t), (r15v4 p80.t) binds: [B:16:0x00d7, B:18:0x0107, B:10:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r28v2 p80.t) = (r28v1 p80.t), (r28v1 p80.t), (r28v4 p80.t) binds: [B:16:0x00d7, B:18:0x0107, B:10:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0118  */
    /* JADX WARN: Code duplicated, block: B:25:0x0126  */
    /* JADX WARN: Code duplicated, block: B:27:0x0129  */
    /* JADX WARN: Code duplicated, block: B:29:0x0137  */
    /* JADX WARN: Code duplicated, block: B:31:0x013b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0143  */
    /* JADX WARN: Code duplicated, block: B:36:0x0175 A[PHI: r3 r6 r7 r10 r11 r12 r13 r14 r15 r16 r28
      0x0175: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v0 java.lang.Object) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r6v3 int) = (r6v1 int), (r6v4 int) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r7v5 p80.t) = (r7v2 p80.t), (r7v7 p80.t) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r10v4 j82.dh) = (r10v2 j82.dh), (r10v5 j82.dh) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r11v4 int) = (r11v2 int), (r11v8 int) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r12v4 j82.f0) = (r12v2 j82.f0), (r12v9 j82.f0) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r13v4 java.lang.String) = (r13v2 java.lang.String), (r13v5 java.lang.String) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r14v3 int) = (r14v1 int), (r14v4 int) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r15v5 p80.t) = (r15v2 p80.t), (r15v7 p80.t) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r16v3 int) = (r16v1 int), (r16v4 int) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r28v5 p80.t) = (r28v2 p80.t), (r28v7 p80.t) binds: [B:35:0x0173, B:9:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0189  */
    /* JADX WARN: Code duplicated, block: B:40:0x0190  */
    /* JADX WARN: Code duplicated, block: B:42:0x019b  */
    /* JADX WARN: Code duplicated, block: B:51:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x0204  */
    /* JADX WARN: Code duplicated, block: B:80:0x020c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0220  */
    /* JADX WARN: Code duplicated, block: B:83:0x0229  */
    /* JADX WARN: Code duplicated, block: B:85:0x022d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0233  */
    /* JADX WARN: Code duplicated, block: B:88:0x023d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0241  */
    /* JADX WARN: Code duplicated, block: B:95:0x024f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0288 -> B:11:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x02de -> B:11:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0322 -> B:11:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x034b -> B:11:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x044e -> B:11:0x00cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object BW(j82.dh r24, java.lang.String r25, p80.t r26, p80.t r27, p80.t r28, j82.ff r29) {
        /*
            Method dump skipped, instruction units count: 1128
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.fh.BW(j82.dh, java.lang.String, p80.t, p80.t, p80.t, j82.ff):java.lang.Object");
    }

    public final j78.d8 BX() {
        j78.d8 d8Var = this.BG;
        this.BG = null;
        return d8Var;
    }

    public final Object BZ(d5 d5Var, boolean z, String str, d09.m mVar, boolean z8, boolean z10, boolean z11, boolean z12, long j, fg fgVar) {
        p80.t tVarB;
        Object objC2 = fgVar.JZ;
        p51.j.F(objC2);
        if (fgVar.K1) {
            j = fgVar.JX;
            z12 = fgVar.CP;
            z11 = fgVar.CN;
            z10 = fgVar.CM;
            z8 = fgVar.CL;
            z = fgVar.CK;
            tVarB = fgVar.CJ;
            mVar = fgVar.CH;
            str = fgVar.CG;
            d5Var = fgVar.CF;
        } else {
            tVarB = this.N.B();
            f7 f7Var = new f7(this, (byte) 1);
            fgVar.CF = d5Var;
            fgVar.CG = str;
            fgVar.CH = mVar;
            fgVar.CJ = tVarB;
            fgVar.CK = z;
            fgVar.CL = z8;
            fgVar.CM = z10;
            fgVar.CN = z11;
            fgVar.CP = z12;
            fgVar.JX = j;
            fgVar.K1 = true;
            objC2 = p90.b9.C2(j, f7Var, fgVar);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        if (((Integer) objC2) == null) {
            return Boolean.FALSE;
        }
        if (p80.j.J(tVarB.B(), j) >= 0) {
            return Boolean.FALSE;
        }
        boolean z13 = z12;
        boolean z14 = z11;
        boolean z15 = z10;
        boolean z16 = z8;
        d09.m mVar2 = mVar;
        String str2 = str;
        this.B1.setValue(new f6(d5Var, z, str2, mVar2, z16, z15, z14, z13));
        return Boolean.TRUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r3 == r4) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0024 -> B:9:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(long r8, d67.w r10) {
        /*
            r7 = this;
            java.lang.Object r3 = r10.CH
            p51.j.F(r3)
            byte r0 = r10.CJ
            p59.b r4 = p59.b.CF
            r2 = 1
            r5 = 2
            r6 = 0
            if (r0 == 0) goto L13
            long r8 = r10.CG
            if (r0 == r2) goto L26
            goto L36
        L13:
            d98.lv r0 = new d98.lv
            r1 = 21
            r0.<init>(r1, r5, r6)
            r10.CG = r8
            r10.CJ = r2
            p93.d1 r1 = r7.B9
            java.lang.Object r0 = p93.v.B7(r1, r0, r10)
            if (r0 == r4) goto L35
        L26:
            j82.f7 r0 = new j82.f7
            r0.<init>(r7, r6)
            r10.CG = r8
            r10.CJ = r5
            java.lang.Object r3 = p90.b9.C2(r8, r0, r10)
            if (r3 != r4) goto L36
        L35:
            return r4
        L36:
            if (r3 != 0) goto L13
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.fh.C(long, d67.w):java.lang.Object");
    }

    public final long C0(boolean z) {
        d44.w wVar = this.B2;
        if (wVar != null) {
            d5 d5Var = (d5) wVar.D;
            if (!wVar.C || (!B0(d5Var) && d5Var != d5.CL)) {
                wVar = null;
            }
            if (wVar != null) {
                return p80.j.B1(z ? C3 : BB((d5) wVar.D), ((p80.t) wVar.G).B());
            }
        }
        return p80.j.CH;
    }

    public final void C1() {
        dm dmVar = this.B7;
        if (dmVar == null) {
            return;
        }
        this.B7 = null;
        if (B3() == null) {
            BS(dmVar);
            return;
        }
        g59.b1 b1Var = g59.b1.B;
        List listT = p52.v.T("native_link", "set_aside_link_lost");
        g59.b1.K(g59.z.CH, "A bank link that a press had set aside could not come back, because another link was in hand; its end will not be finished.", new g59.b2[0], null, listT, 40);
    }

    public final void C2(dm dmVar) {
        if (dmVar.J == null) {
            return;
        }
        dmVar.J = null;
        dmVar.K = false;
        p90.b9.BF(this.M, null, 0, new fb(this, dmVar, (byte) 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public final void C3(String str) {
        dh dhVar = this.BJ;
        if (dhVar != null) {
            if (str != null) {
                String str2 = dhVar.G;
                if (!(str2 != null ? str2.equals(str) : false)) {
                    dhVar = null;
                }
            } else {
                dhVar = null;
            }
            if (dhVar != null) {
                this.BJ = null;
                if (Z() != null) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.K(g59.z.CH, "A repair's follow-up that a press had set aside could not come back, because another link was followed; its ending will not be told.", new g59.b2[0], null, p52.v.T("native_link", "set_aside_repair_lost"), 40);
                } else if (dhVar.B()) {
                    this.B2 = dhVar.B4;
                } else {
                    this.BH.setValue(dhVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[PHI: r3 r4
      0x0062: PHI (r3v1 j82.dm) = (r3v2 j82.dm), (r3v5 j82.dm) binds: [B:20:0x0060, B:6:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r4v3 j82.bz) = (r4v4 j82.bz), (r4v7 j82.bz) binds: [B:20:0x0060, B:6:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        if (r6 == r7) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x008a -> B:29:0x008d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C4(h91.cl r13) {
        /*
            r12 = this;
            java.lang.Object r6 = r13.CH
            p51.j.F(r6)
            byte r0 = r13.CK
            p59.b r7 = p59.b.CF
            r9 = 1
            r10 = 0
            r11 = 2
            if (r0 == 0) goto L2a
            if (r0 == r9) goto L21
            java.lang.Object r8 = r13.CM
            j82.dm r8 = (j82.dm) r8
            java.lang.Object r5 = r13.CJ
            p90.bd r5 = (p90.bd) r5
            java.lang.Object r4 = r13.CL
            j82.bz r4 = (j82.bz) r4
            java.lang.Object r3 = r13.CG
            j82.dm r3 = (j82.dm) r3
            goto L8d
        L21:
            java.lang.Object r4 = r13.CL
            j82.bz r4 = (j82.bz) r4
            java.lang.Object r3 = r13.CG
            j82.dm r3 = (j82.dm) r3
            goto L62
        L2a:
            j82.dm r3 = r12.B8()
            if (r3 != 0) goto L33
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L33:
            j82.cj r0 = r12.D
            j82.bz r4 = r0.F
            boolean r0 = r3.C()
            if (r0 != 0) goto L3e
            r4 = 0
        L3e:
            if (r4 != 0) goto L43
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L43:
            j82.dm r0 = r12.B8()
            if (r0 != r3) goto Lb8
            d98.lv r5 = new d98.lv
            r0 = 26
            r5.<init>(r0, r11, r10)
            r13.CG = r3
            r13.CL = r4
            r13.CJ = r10
            r13.CM = r10
            r13.CK = r9
            p93.d1 r0 = r12.B9
            java.lang.Object r0 = p93.v.B7(r0, r5, r13)
            if (r0 == r7) goto L8c
        L62:
            j82.dm r0 = r12.B8()
            if (r0 != r3) goto Lb8
            p90.bf r5 = r3.J
            if (r5 != 0) goto L7b
            j78.m2 r0 = new j78.m2
            r1 = 5
            r0.<init>(r4, r3, r12, r1)
            g12.z r1 = r12.M
            r2 = 3
            p90.bf r5 = p90.b9.M(r1, r10, r10, r0, r2)
            r3.J = r5
        L7b:
            r13.CG = r3
            r13.CL = r4
            r13.CJ = r5
            r13.CM = r3
            r13.CK = r11
            java.lang.Object r6 = r5.V(r13)
            r8 = r3
            if (r6 != r7) goto L8d
        L8c:
            return r7
        L8d:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r0 = r6.booleanValue()
            r1 = 0
            if (r0 == 0) goto L9b
            p90.bf r0 = r3.J
            if (r0 != r5) goto L9b
            r1 = 1
        L9b:
            r8.K = r1
            j82.dm r0 = r12.B8()
            if (r0 != r3) goto L43
            p90.bf r0 = r3.J
            if (r0 != r5) goto L43
            boolean r0 = r3.K
            if (r0 == 0) goto Lae
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        Lae:
            h9.cj r0 = r12.B4
            r0.setValue(r10)
            r0 = 4
            r12.Q(r0, r10)
            goto L43
        Lb8:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.fh.C4(h91.cl):java.lang.Object");
    }

    public final void C5(int i, String str, n3 n3Var, int i24, int i39) {
        if (str == null) {
            str = null;
        }
        String str2 = null;
        if (n3Var != null) {
            Set set = j78.bb.B;
            n1 n1Var = n3Var instanceof n1 ? (n1) n3Var : null;
            if (n1Var != null) {
                str2 = n1Var.C;
            }
        }
        Integer num = null;
        if (n3Var != null) {
            Set set2 = j78.bb.B;
            n2 n2Var = n3Var instanceof n2 ? (n2) n3Var : null;
            if (n2Var != null) {
                num = n2Var.B;
            }
        }
        c68.m.H(this.H, new c70.p9(i, str, str2, num, i24, i39));
    }

    public final Object F(p90.bd bdVar, p58.f fVar) {
        return D(bdVar, new g29.g(this, fVar, (byte) 25));
    }

    public final void G(dh dhVar, int i) {
        if (dhVar.W) {
            return;
        }
        dhVar.W = true;
        String str = dhVar.D;
        if (str != null) {
            i46.bn bnVar = this.H;
            String strP = bnVar.B.P();
            if (strP != null ? strP.equals(str) : false) {
                String str2 = dhVar.B;
                if (str2 == null) {
                    str2 = null;
                }
                bnVar.L(new jm(str2, dhVar.BH, i, dhVar.BJ, dhVar.BK, (byte) 1), new c68.b9(str, null));
            }
        }
    }

    public final void H(dh dhVar) {
        G(dhVar, dhVar.P ? 7 : 1);
        String str = dhVar.C;
        this.R.M(str);
        this.F.J(str);
        p90.cx cxVar = dhVar.N;
        if (cxVar != null) {
            cxVar.J(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0594  */
    /* JADX WARN: Code duplicated, block: B:158:0x060c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0612  */
    /* JADX WARN: Code duplicated, block: B:165:0x0669  */
    /* JADX WARN: Code duplicated, block: B:167:0x066e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0674  */
    /* JADX WARN: Code duplicated, block: B:173:0x067b  */
    /* JADX WARN: Code duplicated, block: B:178:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:184:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:188:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:197:0x0774  */
    /* JADX WARN: Code duplicated, block: B:199:0x077c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0788  */
    /* JADX WARN: Code duplicated, block: B:203:0x0796  */
    /* JADX WARN: Code duplicated, block: B:205:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:206:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:208:0x0804  */
    /* JADX WARN: Code duplicated, block: B:210:0x0808  */
    /* JADX WARN: Code duplicated, block: B:212:0x081d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0825  */
    /* JADX WARN: Code duplicated, block: B:216:0x0829  */
    /* JADX WARN: Code duplicated, block: B:218:0x082d  */
    /* JADX WARN: Code duplicated, block: B:220:0x0848  */
    /* JADX WARN: Code duplicated, block: B:222:0x084e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0877  */
    /* JADX WARN: Code duplicated, block: B:236:0x087b  */
    /* JADX WARN: Code duplicated, block: B:46:0x03cf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:158:0x060c, B:163:0x0662], limit reached: 408 */
    /* JADX WARN: Path cross not found for [B:197:0x0774, B:190:0x06f0], limit reached: 408 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [p90.c7] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13, types: [p90.c7] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [p90.c7] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [p90.c7] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v4, types: [p90.bd] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v13, types: [p90.bd] */
    /* JADX WARN: Type inference failed for: r7v15, types: [p90.bd] */
    /* JADX WARN: Type inference failed for: r7v19, types: [p90.bd] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, p90.bd] */
    /* JADX WARN: Type inference failed for: r7v23, types: [p90.bd] */
    /* JADX WARN: Type inference failed for: r7v27, types: [p90.bd] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.Object, p90.c7] */
    /* JADX WARN: Type inference failed for: r7v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:278:0x0a0d -> B:156:0x0604). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:307:0x0b7b -> B:156:0x0604). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:309:0x0bca -> B:311:0x0bcd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object L(j82.dh r44, b10.l r45, j82.cx r46, j82.dl r47, j82.dp r48, p80.t r49, p80.t r50, j82.f8 r51) {
        /*
            Method dump skipped, instruction units count: 3328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.fh.L(j82.dh, b10.l, j82.cx, j82.dl, j82.dp, p80.t, p80.t, j82.f8):java.lang.Object");
    }

    public final void Q(int i, String str) {
        dm dmVarB3 = B3();
        if (dmVarB3 == null) {
            return;
        }
        String str2 = dmVarB3.F;
        if (((dw) dmVarB3.H.getValue()) != dw.CF) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.K(g59.z.CH, "A bank link whose screens had opened was about to be ended as one that never opened; it goes on.", new g59.b2[0], null, p52.v.T("native_link", "unopened_end_of_an_opened_link"), 40);
        } else {
            BS(null);
            C3(str2);
            BT(d6.CJ);
            C5(i, str, null, str2 == null ? dmVarB3.B() : 3, dmVarB3.B());
            BJ(dmVarB3);
            C1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public final void R(String str, String str2, p80.t tVar, String str3, b10.l lVar, cx cxVar, dl dlVar, dp dpVar, int i) {
        boolean z;
        p80.t tVarB = this.N.B();
        boolean z8 = dlVar instanceof dj;
        if (z8 && ((dj) dlVar).F) {
            z = cxVar instanceof cv;
        }
        io.sentry.config.f fVar = new io.sentry.config.f(z);
        int iBN = 3;
        if (str3 == null) {
            if (dlVar instanceof dk) {
                iBN = j77.f6.BN(cxVar);
                if (iBN == 2) {
                    iBN = 0;
                }
            } else {
                iBN = j77.f6.BN(cxVar);
            }
        }
        dh dhVar = new dh(str, str2, this.H.B.P(), i, dlVar.B(), tVarB, cxVar, str3, tVar, (String) lVar.CH, fVar, iBN);
        boolean z10 = dlVar instanceof dk;
        if (z10 && ((dk) dlVar).B == null) {
            dhVar.W = true;
            dhVar.J();
        }
        byte b = 0;
        if (dhVar.M && z10) {
            this.D.B1((String) lVar.CH, new d8(dhVar, b));
        }
        if (z8 && (((dj) dlVar).B instanceof s3)) {
            dhVar.B0.setValue(Boolean.FALSE);
        }
        this.BH.setValue(dhVar);
        p90.cx cxVarBF = p90.b9.BF(this.L, null, 0, new px(this, dhVar, lVar, cxVar, dlVar, dpVar, tVarB, tVar, str2), 3);
        dhVar.N = cxVarBF;
        cxVarBF.BM(new d9(this, dhVar));
    }

    public final boolean S() {
        return ((b) ((h9.cj) this.G.CK).getValue()) != null;
    }

    public final boolean T() {
        dh dhVarZ = Z();
        return (dhVarZ != null && dhVarZ.K.G()) || !((Set) this.D.K.getValue()).isEmpty();
    }

    public final boolean V() {
        dh dhVarZ = Z();
        return dhVarZ != null && ((Boolean) dhVarZ.Z.getValue()).booleanValue();
    }

    public final boolean W() {
        f6 f6VarB9 = B9();
        return f6VarB9 != null && f6VarB9.C;
    }

    public final d5 X() {
        f6 f6VarB9 = B9();
        if (f6VarB9 != null) {
            return f6VarB9.B;
        }
        return null;
    }

    public final dh Z() {
        return (dh) this.BH.getValue();
    }

    public final String toString() {
        String strD = p70.b8.B(fh.class).D();
        return strD == null ? "" : strD;
    }
}
