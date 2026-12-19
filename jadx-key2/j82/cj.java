package j82;

import d09.mw;
import d09.mx;
import d09.n0;
import d09.n1;
import d09.n2;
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
import d09.rz;
import d09.s0;
import d09.s2;
import d09.s3;
import d09.s4;
import d09.s5;
import d09.s6;
import d09.s9;
import i97.k2;
import j78.j0;
import j78.j9;
import j81.q1;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cj {
    public static final long B0;
    public static final long B1;
    public static final long B2;
    public static final Set B3;
    public static final long Q;
    public static final long R;
    public static final long S;
    public static final long T;
    public static final long V;
    public static final long W;
    public static final long X;
    public static final long Z;
    public final j0 B;
    public final g12.z C;
    public final j81.r D;
    public final bz F;
    public final c3 G;
    public final p93.d1 H;
    public final p93.d1 J;
    public final h9.cj K;
    public final LinkedHashSet L;
    public final LinkedHashSet M;
    public final LinkedHashMap N;
    public Map P;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        Q = p80.l.W(60, mVar);
        pb.B.getClass();
        R = p9.B();
        S = p80.l.W(10, mVar);
        T = p80.l.W(120, mVar);
        V = p80.l.W(60, mVar);
        W = p80.l.W(80, mVar);
        X = p80.l.W(150, mVar);
        Z = p80.l.W(10, mVar);
        B0 = p80.l.W(165, mVar);
        B1 = p80.l.W(60, mVar);
        B2 = p80.l.W(10, mVar);
        B3 = p52.t.D9(new Integer[]{408, 429, 499});
    }

    public cj(j0 j0Var, g12.z zVar, j81.r rVar, bz bzVar) {
        this.B = j0Var;
        this.C = zVar;
        this.D = rVar;
        this.F = bzVar;
        this.G = new c3(zVar);
        p52.bb bbVar = p52.bb.CF;
        this.H = p93.v.D(bbVar);
        this.J = p93.v.D(bbVar);
        this.K = h9.j.BH(p52.bc_.CF);
        this.L = new LinkedHashSet();
        this.M = new LinkedHashSet();
        this.N = new LinkedHashMap();
        this.P = bbVar;
    }

    public static boolean G(cs csVar) {
        if (csVar instanceof cl) {
            cl clVar = (cl) csVar;
            return p70.q.H(clVar.B38(), rz.CH) || p70.q.H(clVar.B38(), s0.CH);
        }
        if (p70.q.H(csVar, cp.CH) || p70.q.H(csVar, cr.CH) || p70.q.H(csVar, cn.CH)) {
            return true;
        }
        if ((csVar instanceof cm) || p70.q.H(csVar, cq.CH) || p70.q.H(csVar, bm.CH)) {
            return false;
        }
        o80.k.X();
        return false;
    }

    public static boolean H(p7 p7Var) {
        if (p7Var.equals(nr.CH) || p7Var.equals(ns.CH) || p7Var.equals(nq.CH) || p7Var.equals(nw.CH) || p7Var.equals(p0.CH) || p7Var.equals(p1.CH) || p7Var.equals(p3.CH) || p7Var.equals(np.CH) || p7Var.equals(nv.CH) || p7Var.equals(nt.CH) || p7Var.equals(p2.CH) || p7Var.equals(p5.CH)) {
            return true;
        }
        if (p7Var.equals(p4.CH) || p7Var.equals(nz.CH) || p7Var.equals(p6.CH) || p7Var.equals(nx.CH) || (p7Var instanceof nn)) {
            return false;
        }
        o80.k.X();
        return false;
    }

    public static /* synthetic */ p90.bd M(cj cjVar, String str, b10.l lVar, cx cxVar, s6 s6Var, p80.t tVar, p69.g gVar, int i) {
        j9 j9Var = new j9((byte) 11);
        if ((i & 64) != 0) {
            gVar = new q1((byte) 3);
        }
        return cjVar.L(str, lVar, cxVar, s6Var, tVar, j9Var, gVar);
    }

    public static final boolean P(cj cjVar, s6 s6Var, b10.l lVar, int i) {
        c5 c5Var = (c5) ((Map) cjVar.H.getValue()).get(nm.B(lVar.N()));
        if ((s6Var instanceof s3) || c5Var == null) {
            return false;
        }
        return c5Var.B39() || c5Var.B40() != i;
    }

    public static p80.j Z(mx mxVar) {
        boolean z = mxVar instanceof n1;
        long j = Q;
        if (z) {
            n1 n1Var = (n1) mxVar;
            p80.j jVarB40 = n1Var.B40();
            if (jVarB40 != null) {
                j = jVarB40.CF;
            }
            p80.j jVar = new p80.j(j);
            if (p70.q.H(n1Var.T(), "temporarily_unavailable") || p70.q.H(n1Var.T(), "rate_limited")) {
                return jVar;
            }
            return null;
        }
        if (!(mxVar instanceof n2)) {
            if (mxVar.equals(n0.CH) || mxVar.equals(mw.CH)) {
                return null;
            }
            o80.k.X();
            return null;
        }
        p80.j jVar2 = new p80.j(j);
        Integer numB38 = ((n2) mxVar).B38();
        if (numB38 == null || numB38.intValue() != 429) {
            return null;
        }
        return jVar2;
    }

    public final Enum B(String str, String str2, p80.t tVar, p69.b bVar, j08.r rVar) {
        Object objK = rVar.CH;
        p51.j.F(objK);
        byte b = rVar.CJ;
        c6 c6Var = c6.CH;
        LinkedHashSet linkedHashSet = this.L;
        p59.b bVar2 = p59.b.CF;
        if (b == 0) {
            if (!linkedHashSet.contains(nm.B(str2))) {
                p80.t tVar2 = (p80.t) this.P.get(nm.B(str2));
                if (tVar2 == null || p80.j.J(tVar2.B(), B1) >= 0) {
                    this.P = p52.bk.BL(this.P, new p51.k(nm.B(str2), tVar));
                    pb pbVar = (pb) this.B.invoke();
                    rVar.CG = str2;
                    rVar.CK = tVar;
                    rVar.CM = bVar;
                    rVar.CJ = (byte) 1;
                    objK = pbVar.K(str, str2, rVar);
                    if (objK != bVar2) {
                    }
                    return bVar2;
                }
                return c6.CF;
            }
            return c6Var;
        }
        bVar = (p69.b) rVar.CM;
        if (b != 1) {
            return c6Var;
        }
        tVar = (p80.t) rVar.CK;
        str2 = (String) rVar.CG;
        s9 s9Var = objK instanceof s9 ? (s9) objK : null;
        if (s9Var == null || !s9Var.P8()) {
            if (s9Var != null && H(s9Var.B41())) {
                this.P = p52.bk.BF(this.P, nm.B(str2));
                if (linkedHashSet.add(nm.B(str2))) {
                    this.G.C(tVar, new j9((byte) 10));
                    p80.t tVarD7 = tVar.D7(B0);
                    rVar.CG = null;
                    rVar.CK = null;
                    rVar.CM = null;
                    rVar.CJ = (byte) 2;
                    if (W(str2, tVarD7, false, new d71.l(this, rVar, (byte) 21)) == bVar2) {
                        return bVar2;
                    }
                }
                return c6Var;
            }
        } else if (!linkedHashSet.contains(nm.B(str2)) && ((Boolean) bVar.invoke()).booleanValue()) {
            return c6.CG;
        }
        return c6.CF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (p90.b9.W(r7, r10) == r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r3 == r4) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(p80.t r6, long r7, p69.g r9, i97.k2 r10) {
        /*
            r5 = this;
            java.lang.Object r3 = r10.CG
            p51.j.F(r3)
            byte r0 = r10.CJ
            r2 = 1
            if (r0 == 0) goto L13
            java.lang.Object r6 = r10.CK
            p80.t r6 = (p80.t) r6
            p80.t r6 = (p80.t) r6
            if (r0 == r2) goto L51
            goto L4c
        L13:
            long r0 = r6.B()
            long r0 = p80.j.B2(r0, r7)
            r3 = 0
            int r0 = p80.j.J(r0, r3)
            if (r0 < 0) goto L26
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L26:
            p59.b r4 = p59.b.CF
            if (r9 != 0) goto L38
            r0 = r6
            p80.t r0 = (p80.t) r0
            r10.CK = r0
            r10.CJ = r2
            java.lang.Object r10 = p90.b9.W(r7, r10)
            if (r10 != r4) goto L51
            goto L4b
        L38:
            j82.cb r0 = new j82.cb
            r0.<init>(r5, r9)
            r1 = r6
            p80.t r1 = (p80.t) r1
            r10.CK = r1
            r1 = 2
            r10.CJ = r1
            java.lang.Object r3 = p90.b9.C2(r7, r0, r10)
            if (r3 != r4) goto L4c
        L4b:
            return r4
        L4c:
            if (r3 == 0) goto L51
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L51:
            boolean r0 = r6.D()
            r0 = r0 ^ r2
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.cj.B0(p80.t, long, p69.g, i97.k2):java.lang.Object");
    }

    public final void B1(String str, p69.b bVar) {
        if (this.M.contains(nm.B(str))) {
            bVar.invoke();
            return;
        }
        nm nmVarB = nm.B(str);
        nm nmVarB2 = nm.B(str);
        LinkedHashMap linkedHashMap = this.N;
        Collection collection = (List) linkedHashMap.get(nmVarB2);
        if (collection == null) {
            collection = p52.b9.CF;
        }
        linkedHashMap.put(nmVarB, p52.b2.D0(collection, bVar));
    }

    public final Object C(c9 c9Var, j47.b6 b6Var) {
        Object objG = b6Var.CG;
        p51.j.F(objG);
        if (b6Var.CH) {
            c9Var = (c9) b6Var.CJ;
        } else {
            b6Var.CJ = c9Var;
            b6Var.CH = true;
            objG = c9Var.G(b6Var);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        boolean zG = G((cs) objG);
        c3 c3Var = this.G;
        if (!zG) {
            c3Var.C(c9Var.B(), new j9((byte) 10));
        }
        c3Var.C(c9Var.B().D7(B0), new j9((byte) 10));
        return objG;
    }

    public final p90.bf D(p69.g gVar) {
        this.D.B();
        return p90.b9.M(this.C, null, 0, new cb(gVar, this), 3);
    }

    public final p90.bd F(String str, b10.l lVar, p80.t tVar, boolean z, p69.b bVar, boolean z8) {
        if (bVar != null) {
            B1(lVar.N(), bVar);
        }
        return !this.L.add(nm.B(lVar.N())) ? p90.b9.B(cr.CH) : D(new cd(z, new c9(this, str, lVar, tVar.D7(ck.C()), 0), this, lVar, z8));
    }

    public final void J(bs bsVar, c9 c9Var) {
        if (!bsVar.B()) {
            List list = c0.B;
            c0.D();
        }
        p80.t tVarB = c9Var.B();
        c3 c3Var = this.G;
        c3Var.C(tVarB, new j9((byte) 10));
        c3Var.C(c9Var.B().D7(B0), new j9((byte) 10));
        p90.b9.BF(this.C, null, 0, new h92.l(bsVar, c9Var, this, (byte) 17), 3);
    }

    public final Object K(c9 c9Var, p58.f fVar) {
        boolean zD = c9Var.D();
        p51.b2 b2Var = p51.b2.B;
        if (!zD) {
            this.L.remove(nm.B(c9Var.C().N()));
            return b2Var;
        }
        this.G.C(c9Var.B(), new j9((byte) 10));
        Object objV = V(c9Var, false, fVar);
        return objV == p59.b.CF ? objV : b2Var;
    }

    public final p90.bd L(String str, b10.l lVar, cx cxVar, s6 s6Var, p80.t tVar, p69.b bVar, p69.g gVar) {
        b13.cj cjVar;
        boolean zEquals = cxVar.equals(cv.CH);
        s4 s4Var = s4.CH;
        s5 s5Var = s5.CH;
        final byte b = 0;
        final byte b44 = 1;
        final byte b56 = 2;
        if (!zEquals) {
            boolean zEquals2 = cxVar.equals(cw.CH);
            cr crVar = cr.CH;
            if (!zEquals2) {
                if (!cxVar.equals(ct.CH)) {
                    o80.k.X();
                    return null;
                }
                if (s6Var.equals(s4Var)) {
                    return F(str, lVar, tVar.D7(tVar.B()), false, bVar, false);
                }
                if ((s6Var instanceof s3) || (s6Var instanceof s2) || s6Var.equals(s5Var)) {
                    return p90.b9.B(crVar);
                }
                o80.k.X();
                return null;
            }
            if (s6Var.equals(s4Var)) {
                return D(new cf(new c9(this, str, lVar, tVar, 0), this));
            }
            final byte b78 = 3;
            if (s6Var instanceof s3) {
                cjVar = new b13.cj(3, (cs) crVar, true, new p69.g(this) { // from class: j82.c4
                    public final /* synthetic */ cj CG;

                    {
                        this.CG = this;
                    }

                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        long j;
                        byte b88 = b56;
                        cj cjVar2 = this.CG;
                        mx mxVar = (mx) obj;
                        switch (b88) {
                            case 0:
                                cjVar2.getClass();
                                return cj.Z(mxVar);
                            case 1:
                                cjVar2.getClass();
                                return cj.Z(mxVar);
                            case 2:
                                cjVar2.getClass();
                                long j30 = cj.B2;
                                if (!(mxVar instanceof n1)) {
                                    if (!(mxVar instanceof n2)) {
                                        if (p70.q.H(mxVar, n0.CH)) {
                                            return new p80.j(j30);
                                        }
                                        if (p70.q.H(mxVar, mw.CH)) {
                                            return null;
                                        }
                                        o80.k.X();
                                        return null;
                                    }
                                    p80.j jVar = new p80.j(j30);
                                    Integer numB38 = ((n2) mxVar).B38();
                                    if (numB38 == null || cj.B3.contains(numB38) || numB38.intValue() >= 500) {
                                        return jVar;
                                    }
                                    return null;
                                }
                                n1 n1Var = (n1) mxVar;
                                String strT = n1Var.T();
                                if (strT == null) {
                                    return null;
                                }
                                int iHashCode = strT.hashCode();
                                if (iHashCode == -1625724613) {
                                    if (!strT.equals("rate_limited")) {
                                        return null;
                                    }
                                    p80.j jVarB40 = n1Var.B40();
                                    if (jVarB40 != null) {
                                        long j60 = jVarB40.CF;
                                        p80.h hVar = p80.j.CG;
                                        if (p80.j.J(j60, p80.l.W(1, p80.m.SECONDS)) < 0) {
                                            jVarB40 = null;
                                        }
                                        if (jVarB40 != null) {
                                            j30 = jVarB40.CF;
                                        }
                                    }
                                    return new p80.j(j30);
                                }
                                if (iHashCode != -1307356897) {
                                    if (iHashCode == 778975750 && strT.equals("internal_error")) {
                                        return new p80.j(j30);
                                    }
                                    return null;
                                }
                                if (!strT.equals("temporarily_unavailable")) {
                                    return null;
                                }
                                p80.j jVarB41 = n1Var.B40();
                                if (jVarB41 != null) {
                                    j = jVarB41.CF;
                                } else {
                                    p80.h hVar2 = p80.j.CG;
                                    j = 0;
                                }
                                return (p80.j) d37.b5.B8(new p80.j(j), j30);
                            default:
                                cjVar2.getClass();
                                return cj.Z(mxVar);
                        }
                    }
                });
            } else {
                if (!(s6Var instanceof s2) && !s6Var.equals(s5Var)) {
                    o80.k.X();
                    return null;
                }
                cjVar = new b13.cj(b, new p69.g(this) { // from class: j82.c4
                    public final /* synthetic */ cj CG;

                    {
                        this.CG = this;
                    }

                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        long j;
                        byte b88 = b78;
                        cj cjVar2 = this.CG;
                        mx mxVar = (mx) obj;
                        switch (b88) {
                            case 0:
                                cjVar2.getClass();
                                return cj.Z(mxVar);
                            case 1:
                                cjVar2.getClass();
                                return cj.Z(mxVar);
                            case 2:
                                cjVar2.getClass();
                                long j30 = cj.B2;
                                if (!(mxVar instanceof n1)) {
                                    if (!(mxVar instanceof n2)) {
                                        if (p70.q.H(mxVar, n0.CH)) {
                                            return new p80.j(j30);
                                        }
                                        if (p70.q.H(mxVar, mw.CH)) {
                                            return null;
                                        }
                                        o80.k.X();
                                        return null;
                                    }
                                    p80.j jVar = new p80.j(j30);
                                    Integer numB38 = ((n2) mxVar).B38();
                                    if (numB38 == null || cj.B3.contains(numB38) || numB38.intValue() >= 500) {
                                        return jVar;
                                    }
                                    return null;
                                }
                                n1 n1Var = (n1) mxVar;
                                String strT = n1Var.T();
                                if (strT == null) {
                                    return null;
                                }
                                int iHashCode = strT.hashCode();
                                if (iHashCode == -1625724613) {
                                    if (!strT.equals("rate_limited")) {
                                        return null;
                                    }
                                    p80.j jVarB40 = n1Var.B40();
                                    if (jVarB40 != null) {
                                        long j60 = jVarB40.CF;
                                        p80.h hVar = p80.j.CG;
                                        if (p80.j.J(j60, p80.l.W(1, p80.m.SECONDS)) < 0) {
                                            jVarB40 = null;
                                        }
                                        if (jVarB40 != null) {
                                            j30 = jVarB40.CF;
                                        }
                                    }
                                    return new p80.j(j30);
                                }
                                if (iHashCode != -1307356897) {
                                    if (iHashCode == 778975750 && strT.equals("internal_error")) {
                                        return new p80.j(j30);
                                    }
                                    return null;
                                }
                                if (!strT.equals("temporarily_unavailable")) {
                                    return null;
                                }
                                p80.j jVarB41 = n1Var.B40();
                                if (jVarB41 != null) {
                                    j = jVarB41.CF;
                                } else {
                                    p80.h hVar2 = p80.j.CG;
                                    j = 0;
                                }
                                return (p80.j) d37.b5.B8(new p80.j(j), j30);
                            default:
                                cjVar2.getClass();
                                return cj.Z(mxVar);
                        }
                    }
                });
            }
        } else if (s6Var.equals(s5Var)) {
            cjVar = new b13.cj(b, new p69.g(this) { // from class: j82.c4
                public final /* synthetic */ cj CG;

                {
                    this.CG = this;
                }

                @Override // p69.g
                public final Object invoke(Object obj) {
                    long j;
                    byte b88 = b;
                    cj cjVar2 = this.CG;
                    mx mxVar = (mx) obj;
                    switch (b88) {
                        case 0:
                            cjVar2.getClass();
                            return cj.Z(mxVar);
                        case 1:
                            cjVar2.getClass();
                            return cj.Z(mxVar);
                        case 2:
                            cjVar2.getClass();
                            long j30 = cj.B2;
                            if (!(mxVar instanceof n1)) {
                                if (!(mxVar instanceof n2)) {
                                    if (p70.q.H(mxVar, n0.CH)) {
                                        return new p80.j(j30);
                                    }
                                    if (p70.q.H(mxVar, mw.CH)) {
                                        return null;
                                    }
                                    o80.k.X();
                                    return null;
                                }
                                p80.j jVar = new p80.j(j30);
                                Integer numB38 = ((n2) mxVar).B38();
                                if (numB38 == null || cj.B3.contains(numB38) || numB38.intValue() >= 500) {
                                    return jVar;
                                }
                                return null;
                            }
                            n1 n1Var = (n1) mxVar;
                            String strT = n1Var.T();
                            if (strT == null) {
                                return null;
                            }
                            int iHashCode = strT.hashCode();
                            if (iHashCode == -1625724613) {
                                if (!strT.equals("rate_limited")) {
                                    return null;
                                }
                                p80.j jVarB40 = n1Var.B40();
                                if (jVarB40 != null) {
                                    long j60 = jVarB40.CF;
                                    p80.h hVar = p80.j.CG;
                                    if (p80.j.J(j60, p80.l.W(1, p80.m.SECONDS)) < 0) {
                                        jVarB40 = null;
                                    }
                                    if (jVarB40 != null) {
                                        j30 = jVarB40.CF;
                                    }
                                }
                                return new p80.j(j30);
                            }
                            if (iHashCode != -1307356897) {
                                if (iHashCode == 778975750 && strT.equals("internal_error")) {
                                    return new p80.j(j30);
                                }
                                return null;
                            }
                            if (!strT.equals("temporarily_unavailable")) {
                                return null;
                            }
                            p80.j jVarB41 = n1Var.B40();
                            if (jVarB41 != null) {
                                j = jVarB41.CF;
                            } else {
                                p80.h hVar2 = p80.j.CG;
                                j = 0;
                            }
                            return (p80.j) d37.b5.B8(new p80.j(j), j30);
                        default:
                            cjVar2.getClass();
                            return cj.Z(mxVar);
                    }
                }
            });
        } else {
            if (!s6Var.equals(s4Var) && !(s6Var instanceof s2) && !(s6Var instanceof s3)) {
                o80.k.X();
                return null;
            }
            cjVar = new b13.cj(b56, new p69.g(this) { // from class: j82.c4
                public final /* synthetic */ cj CG;

                {
                    this.CG = this;
                }

                @Override // p69.g
                public final Object invoke(Object obj) {
                    long j;
                    byte b88 = b44;
                    cj cjVar2 = this.CG;
                    mx mxVar = (mx) obj;
                    switch (b88) {
                        case 0:
                            cjVar2.getClass();
                            return cj.Z(mxVar);
                        case 1:
                            cjVar2.getClass();
                            return cj.Z(mxVar);
                        case 2:
                            cjVar2.getClass();
                            long j30 = cj.B2;
                            if (!(mxVar instanceof n1)) {
                                if (!(mxVar instanceof n2)) {
                                    if (p70.q.H(mxVar, n0.CH)) {
                                        return new p80.j(j30);
                                    }
                                    if (p70.q.H(mxVar, mw.CH)) {
                                        return null;
                                    }
                                    o80.k.X();
                                    return null;
                                }
                                p80.j jVar = new p80.j(j30);
                                Integer numB38 = ((n2) mxVar).B38();
                                if (numB38 == null || cj.B3.contains(numB38) || numB38.intValue() >= 500) {
                                    return jVar;
                                }
                                return null;
                            }
                            n1 n1Var = (n1) mxVar;
                            String strT = n1Var.T();
                            if (strT == null) {
                                return null;
                            }
                            int iHashCode = strT.hashCode();
                            if (iHashCode == -1625724613) {
                                if (!strT.equals("rate_limited")) {
                                    return null;
                                }
                                p80.j jVarB40 = n1Var.B40();
                                if (jVarB40 != null) {
                                    long j60 = jVarB40.CF;
                                    p80.h hVar = p80.j.CG;
                                    if (p80.j.J(j60, p80.l.W(1, p80.m.SECONDS)) < 0) {
                                        jVarB40 = null;
                                    }
                                    if (jVarB40 != null) {
                                        j30 = jVarB40.CF;
                                    }
                                }
                                return new p80.j(j30);
                            }
                            if (iHashCode != -1307356897) {
                                if (iHashCode == 778975750 && strT.equals("internal_error")) {
                                    return new p80.j(j30);
                                }
                                return null;
                            }
                            if (!strT.equals("temporarily_unavailable")) {
                                return null;
                            }
                            p80.j jVarB41 = n1Var.B40();
                            if (jVarB41 != null) {
                                j = jVarB41.CF;
                            } else {
                                p80.h hVar2 = p80.j.CG;
                                j = 0;
                            }
                            return (p80.j) d37.b5.B8(new p80.j(j), j30);
                        default:
                            cjVar2.getClass();
                            return cj.Z(mxVar);
                    }
                }
            });
        }
        c5 c5Var = (c5) ((Map) this.H.getValue()).get(nm.B(lVar.N()));
        return D(new cg(this, str, lVar, s6Var, tVar, gVar, cjVar, c5Var != null ? c5Var.B40() : 0));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x008b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0091  */
    /* JADX WARN: Code duplicated, block: B:20:0x00bf A[PHI: r3 r4 r5 r6 r7 r9 r10 r11 r13 r14 r15 r18
      0x00bf: PHI (r3v12 java.lang.Object) = (r3v27 java.lang.Object), (r3v0 java.lang.Object) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r4v2 b13.cj) = (r4v4 b13.cj), (r4v8 b13.cj) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r5v2 p80.t) = (r5v3 p80.t), (r5v8 p80.t) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r6v4 p69.g) = (r6v5 p69.g), (r6v8 p69.g) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r7v2 java.lang.String) = (r7v3 java.lang.String), (r7v6 java.lang.String) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r9v2 d09.s6) = (r9v3 d09.s6), (r9v6 d09.s6) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r10v2 b10.l) = (r10v3 b10.l), (r10v6 b10.l) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r11v2 int) = (r11v3 int), (r11v6 int) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r13v2 int) = (r13v3 int), (r13v9 int) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r14v2 int) = (r14v3 int), (r14v6 int) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r15v2 p69.g) = (r15v3 p69.g), (r15v6 p69.g) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r18v1 int) = (r18v2 int), (r18v5 int) binds: [B:19:0x00bd, B:10:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:33:0x012c A[PHI: r0 r3 r4 r5 r6 r7 r9 r10 r11 r13 r14 r15 r18
      0x012c: PHI (r0v2 long) = (r0v24 long), (r0v44 long) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r3v1 java.lang.Object) = (r3v21 java.lang.Object), (r3v0 java.lang.Object) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r4v1 b13.cj) = (r4v2 b13.cj), (r4v10 b13.cj) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r5v1 p80.t) = (r5v2 p80.t), (r5v10 p80.t) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r6v3 p69.g) = (r6v4 p69.g), (r6v9 p69.g) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r7v1 java.lang.String) = (r7v2 java.lang.String), (r7v7 java.lang.String) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r9v1 d09.s6) = (r9v2 d09.s6), (r9v7 d09.s6) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r10v1 b10.l) = (r10v2 b10.l), (r10v7 b10.l) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r11v1 int) = (r11v2 int), (r11v7 int) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r13v1 int) = (r13v2 int), (r13v10 int) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r14v1 int) = (r14v2 int), (r14v7 int) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r15v1 p69.g) = (r15v2 p69.g), (r15v7 p69.g) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r18v0 int) = (r18v1 int), (r18v6 int) binds: [B:32:0x012a, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x014e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0152  */
    /* JADX WARN: Code duplicated, block: B:45:0x0158  */
    /* JADX WARN: Code duplicated, block: B:95:0x0245  */
    /* JADX WARN: Code duplicated, block: B:97:0x0249  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0150 -> B:67:0x01eb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0195 -> B:48:0x0198). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object N(java.lang.String r20, b10.l r21, d09.s6 r22, p80.t r23, p69.g r24, b13.cj r25, int r26, j82.ch r27) {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.cj.N(java.lang.String, b10.l, d09.s6, p80.t, p69.g, b13.cj, int, j82.ch):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0098  */
    /* JADX WARN: Code duplicated, block: B:14:0x009b  */
    /* JADX WARN: Code duplicated, block: B:17:0x009f  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:36:0x012d  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ab  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0120, code lost:
    
        if (r4 == r12) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0129, code lost:
    
        if (((java.lang.Boolean) r4).booleanValue() == false) goto L72;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0120 -> B:33:0x0123). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q(java.lang.String r15, java.lang.String r16, p80.t r17, boolean r18, p69.g r19, d38.gn r20) {
        /*
            Method dump skipped, instruction units count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.cj.Q(java.lang.String, java.lang.String, p80.t, boolean, p69.g, d38.gn):java.lang.Object");
    }

    public final void R(String str) {
        p93.d1 d1Var;
        Object value;
        Map mapBL;
        do {
            d1Var = this.H;
            value = d1Var.getValue();
            mapBL = (Map) value;
            c5 c5Var = (c5) mapBL.get(nm.B(str));
            if (c5Var != null) {
                mapBL = p52.bk.BL(mapBL, new p51.k(nm.B(str), c5.B38(c5Var)));
            }
        } while (!d1Var.P(value, mapBL));
    }

    public final void S(String str, p80.t tVar, long j) {
        p93.d1 d1Var;
        Object value;
        do {
            d1Var = this.J;
            value = d1Var.getValue();
        } while (!d1Var.P(value, p52.bk.BL((Map) value, new p51.k(nm.B(str), tVar.D7(tVar.B()).D7(j)))));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d A[PHI: r3 r11
      0x009d: PHI (r3v9 p90.bf) = (r3v8 p90.bf), (r3v14 p90.bf) binds: [B:28:0x009b, B:10:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r11v3 j82.c9) = (r11v2 j82.c9), (r11v10 j82.c9) binds: [B:28:0x009b, B:10:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00df A[RETURN] */
    public final Object T(c9 c9Var, j08.r rVar) {
        p90.bf bfVarD;
        cj cjVar;
        boolean zG;
        Object objL = rVar.CH;
        p51.j.F(objL);
        byte b = rVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            rVar.CG = c9Var;
            rVar.CJ = (byte) 1;
            objL = c9Var.L(rVar);
            if (objL != bVar) {
            }
            return bVar;
        }
        if (b == 1) {
            c9Var = (c9) rVar.CG;
        } else {
            if (b == 3) {
                c9Var = (c9) rVar.CG;
                if (((Boolean) objL).booleanValue()) {
                    bfVarD = D(new cf(this, c9Var));
                    rVar.CG = c9Var;
                    rVar.CK = bfVarD;
                    rVar.CJ = (byte) 5;
                    if (bfVarD.C6(rVar) != bVar) {
                        if (!bfVarD.isCancelled()) {
                            rVar.CG = c9Var;
                            rVar.CK = null;
                            rVar.CL = this;
                            rVar.CJ = (byte) 6;
                            objL = bfVarD.B(rVar);
                            cjVar = this;
                            if (objL != bVar) {
                            }
                        }
                        return b2Var;
                    }
                } else {
                    rVar.CG = null;
                    rVar.CJ = (byte) 4;
                    if (K(c9Var, rVar) == bVar) {
                        return b2Var;
                    }
                }
                return bVar;
            }
            if (b == 5) {
                bfVarD = (p90.bf) rVar.CK;
                c9Var = (c9) rVar.CG;
                if (!bfVarD.isCancelled()) {
                    rVar.CG = c9Var;
                    rVar.CK = null;
                    rVar.CL = this;
                    rVar.CJ = (byte) 6;
                    objL = bfVarD.B(rVar);
                    cjVar = this;
                    if (objL != bVar) {
                    }
                    return bVar;
                }
                return b2Var;
            }
            if (b != 6) {
                return b2Var;
            }
            cjVar = (cj) rVar.CL;
            c9Var = (c9) rVar.CG;
        }
        cjVar.getClass();
        zG = G((cs) objL);
        rVar.CG = null;
        rVar.CK = null;
        rVar.CL = null;
        if (zG) {
            rVar.CJ = (byte) 7;
            if (X(c9Var, new k2(this, rVar, (byte) 28)) == bVar) {
                return bVar;
            }
            return b2Var;
        }
        rVar.CJ = (byte) 8;
        if (V(c9Var, false, rVar) == bVar) {
            return bVar;
        }
        return b2Var;
        if (((Boolean) objL).booleanValue()) {
            String strN = c9Var.C().N();
            rVar.CG = c9Var;
            rVar.CJ = (byte) 3;
            q14.w wVar = bz.K;
            bz bzVar = this.F;
            objL = bzVar.B(strN, 2, false, new j47.b6(bzVar, rVar, (byte) 25));
            if (objL != bVar) {
                if (((Boolean) objL).booleanValue()) {
                    rVar.CG = null;
                    rVar.CJ = (byte) 4;
                    if (K(c9Var, rVar) == bVar) {
                        return b2Var;
                    }
                } else {
                    bfVarD = D(new cf(this, c9Var));
                    rVar.CG = c9Var;
                    rVar.CK = bfVarD;
                    rVar.CJ = (byte) 5;
                    if (bfVarD.C6(rVar) != bVar) {
                        if (!bfVarD.isCancelled()) {
                            rVar.CG = c9Var;
                            rVar.CK = null;
                            rVar.CL = this;
                            rVar.CJ = (byte) 6;
                            objL = bfVarD.B(rVar);
                            cjVar = this;
                            if (objL != bVar) {
                                cjVar.getClass();
                                zG = G((cs) objL);
                                rVar.CG = null;
                                rVar.CK = null;
                                rVar.CL = null;
                                if (zG) {
                                    rVar.CJ = (byte) 7;
                                    if (X(c9Var, new k2(this, rVar, (byte) 28)) == bVar) {
                                    }
                                } else {
                                    rVar.CJ = (byte) 8;
                                    if (V(c9Var, false, rVar) == bVar) {
                                    }
                                }
                            }
                        }
                        return b2Var;
                    }
                }
            }
        } else {
            rVar.CG = null;
            rVar.CJ = (byte) 2;
            if (K(c9Var, rVar) != bVar) {
                return b2Var;
            }
        }
        return bVar;
    }

    public final Object V(c9 c9Var, boolean z, p58.f fVar) {
        Object objW = W(c9Var.C().N(), c9Var.B().D7(B0), z, new d71.l(this, fVar, (byte) 21));
        return objW == p59.b.CF ? objW : p51.b2.B;
    }

    public final Object W(String str, p80.t tVar, boolean z, d71.l lVar) {
        p51.j.F(lVar.CH);
        if (lVar.CJ) {
            z = lVar.CG;
            str = (String) lVar.CK;
        } else {
            this.G.C(tVar, new j62.s(this, str, (byte) 23));
            lVar.CK = str;
            lVar.CG = z;
            lVar.CJ = true;
            bz bzVar = this.F;
            Object objF = bzVar.F(str, z, new bx(bzVar, lVar, (byte) 0));
            p59.b bVar = p59.b.CF;
            if (objF == bVar) {
                return bVar;
            }
        }
        LinkedHashSet linkedHashSet = this.M;
        if (z) {
            linkedHashSet.add(nm.B(str));
            List list = (List) this.N.remove(nm.B(str));
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((p69.b) it.next()).invoke();
                }
            }
        } else {
            linkedHashSet.remove(nm.B(str));
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x004e A[RETURN] */
    public final Object X(c9 c9Var, k2 k2Var) {
        Object objL = k2Var.CG;
        p51.j.F(objL);
        byte b = k2Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            k2Var.CK = c9Var;
            k2Var.CJ = (byte) 1;
            objL = c9Var.L(k2Var);
            if (objL != bVar) {
            }
            return bVar;
        }
        c9Var = (c9) k2Var.CK;
        if (b != 1) {
            return b2Var;
        }
        if (!((Boolean) objL).booleanValue()) {
            k2Var.CK = null;
            k2Var.CJ = (byte) 2;
            if (K(c9Var, k2Var) == bVar) {
                return bVar;
            }
            return b2Var;
        }
        List list = c0.B;
        c0.B();
        this.G.C(c9Var.B(), new j9((byte) 10));
        k2Var.CK = null;
        k2Var.CJ = (byte) 3;
        if (V(c9Var, true, k2Var) == bVar) {
            return bVar;
        }
        return b2Var;
    }
}
