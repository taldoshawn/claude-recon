package k08;

import d08.c6;
import d08.dc;
import d38.gr;
import d54.tk;
import d98.fq;
import dalvik.annotation.optimization.NeverInline;
import e32.ch;
import f34.cx;
import h9.cj;
import j83.xc;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k07.dp;
import k32.cz;
import p93.cd;
import p93.cl;
import p93.d1;

/* JADX INFO: loaded from: classes2.dex */
public final class bk implements dc {
    public static final cx P;
    public final String B;
    public final n C;
    public final v D;
    public final g12.z F;
    public final d08.bq G;
    public p90.cx J;
    public final cj L;
    public final cl M;
    public final cd N;
    public final q00.d H = new q00.d();
    public final d1 K = p93.v.D(new bd(0, true));

    static {
        c72.cj cjVar = new c72.cj((byte) 14);
        String.CASE_INSENSITIVE_ORDER.getClass();
        P = new cx(cjVar, (byte) 3);
    }

    public bk(String str, n nVar, v vVar, g12.z zVar, d08.bq bqVar) {
        j4.f fVarB9;
        cj cjVarBH;
        this.B = str;
        this.C = nVar;
        this.D = vVar;
        this.F = zVar;
        this.G = bqVar;
        z zVar2 = new z(1, p52.b9.CF);
        if (j4.s.C.Z() != null) {
            cjVarBH = h9.j.BH(zVar2);
        } else {
            j4.l lVarK = j4.s.K();
            j4.f fVar = lVarK instanceof j4.f ? (j4.f) lVarK : null;
            if (fVar == null || (fVarB9 = fVar.B9(null, null)) == null) {
                p99.d.Q("Cannot create a mutable snapshot of a read-only snapshot");
                throw null;
            }
            try {
                j4.l lVarN = fVarB9.N();
                try {
                    cjVarBH = h9.j.BH(zVar2);
                    j4.l.W(lVarN);
                    fq.Z(fVarB9);
                } catch (Throwable th) {
                    j4.l.W(lVarN);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    fVarB9.D();
                    throw th3;
                }
            }
        }
        this.L = cjVarBH;
        cl clVarC = p93.v.C(0, Integer.MAX_VALUE, 0, 5);
        this.M = clVarC;
        this.N = p93.v.F(clVarC);
    }

    public static Object B2(bk bkVar, p58.f fVar) {
        bkVar.getClass();
        return bkVar.B1(false, new d38.k(bkVar, fVar, (byte) 3));
    }

    public static Object G(bk bkVar, boolean z, p69.g gVar, p58.f fVar, int i) {
        boolean z8 = (i & 1) != 0;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            gVar = new dp((byte) 18);
        }
        bkVar.getClass();
        return bkVar.F(z8, z, gVar, new e87.d(bkVar, fVar, (byte) 4));
    }

    public static c6 T(c6 c6Var, c6 c6Var2) {
        String str;
        String str2;
        return (c6Var2 == null || (str = c6Var2.B2) == null || p79.x.D1(str) || c6Var2.B5 || !((str2 = c6Var.B2) == null || p79.x.D1(str2)) || c6Var.B6) ? c6Var : c6.B(c6Var, null, null, null, null, null, null, c6Var2.B2, c6Var2.B5, null, null, false, false, null, -37748737, 7);
    }

    public final c6 B(String str) {
        if (str == null) {
            return null;
        }
        Iterator it = Q().B.iterator();
        Object obj = null;
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (p70.q.H(((c6) next).C, str)) {
                obj = next;
                if (!z) {
                    z = true;
                }
            }
            obj = null;
            break;
        }
        c6 c6Var = (c6) obj;
        if (c6Var == null || !c6Var.R.contains(d08.k.CG)) {
            return null;
        }
        return c6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a4, code lost:
    
        if (r2 == r5) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(java.lang.String r9, boolean r10, d38.gr r11) {
        /*
            r8 = this;
            p93.d1 r4 = r8.K
            java.lang.Object r2 = r11.CH
            p51.j.F(r2)
            byte r0 = r11.CJ
            p59.b r5 = p59.b.CF
            r1 = 1
            r7 = 0
            if (r0 == 0) goto L22
            boolean r10 = r11.CG
            if (r0 == r1) goto L19
            java.lang.Object r9 = r11.CL
            java.lang.String r9 = (java.lang.String) r9
            goto La7
        L19:
            java.lang.Object r2 = r11.CK
            q00.d r2 = (q00.d) r2
            java.lang.Object r9 = r11.CL
            java.lang.String r9 = (java.lang.String) r9
            goto L32
        L22:
            r11.CL = r9
            q00.d r2 = r8.H
            r11.CK = r2
            r11.CG = r10
            r11.CJ = r1
            java.lang.Object r0 = r2.B(r7, r11)
            if (r0 == r5) goto La6
        L32:
            java.lang.Object r0 = r4.getValue()     // Catch: java.lang.Throwable -> L56
            k08.bd r0 = (k08.bd) r0     // Catch: java.lang.Throwable -> L56
            boolean r6 = r0.G     // Catch: java.lang.Throwable -> L56
            d08.c6 r3 = r8.J(r9)     // Catch: java.lang.Throwable -> L56
            if (r10 == 0) goto L5c
            if (r6 != 0) goto L58
            java.lang.Object r0 = r4.getValue()     // Catch: java.lang.Throwable -> L56
            k08.bd r0 = (k08.bd) r0     // Catch: java.lang.Throwable -> L56
            java.util.Map r0 = r0.D     // Catch: java.lang.Throwable -> L56
            k32.cz r1 = new k32.cz     // Catch: java.lang.Throwable -> L56
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L56
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L8f
            goto L58
        L56:
            r0 = move-exception
            goto Lb2
        L58:
            r8.V(r7)     // Catch: java.lang.Throwable -> L56
            goto L8f
        L5c:
            if (r3 == 0) goto L7f
            java.lang.Boolean r0 = r3.G     // Catch: java.lang.Throwable -> L56
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L56
            boolean r0 = p70.q.H(r0, r1)     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L7f
            q14.b4 r0 = r3.S     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L7f
            java.util.List r0 = r3.L     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L7f
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L56
            if (r0 != 0) goto L7f
            k08.b7 r0 = new k08.b7     // Catch: java.lang.Throwable -> L56
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L56
            r2.S(r7)
            return r0
        L7f:
            if (r6 == 0) goto L8f
            java.lang.Object r0 = r4.getValue()     // Catch: java.lang.Throwable -> L56
            k08.bd r0 = (k08.bd) r0     // Catch: java.lang.Throwable -> L56
            k08.bb r8 = r8.Z(r3, r0)     // Catch: java.lang.Throwable -> L56
            r2.S(r7)
            return r8
        L8f:
            r2.S(r7)
            k08.bj r0 = new k08.bj
            r0.<init>(r9, r7)
            r11.CL = r9
            r11.CK = r7
            r11.CG = r10
            r1 = 2
            r11.CJ = r1
            java.lang.Object r2 = p93.v.B7(r4, r0, r11)
            if (r2 != r5) goto La7
        La6:
            return r5
        La7:
            k08.bd r2 = (k08.bd) r2
            d08.c6 r0 = r8.J(r9)
            k08.bb r8 = r8.Z(r0, r2)
            return r8
        Lb2:
            r2.S(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k08.bk.B0(java.lang.String, boolean, d38.gr):java.lang.Object");
    }

    public final Object B1(boolean z, d38.k kVar) {
        q00.d dVar;
        p51.j.F(kVar.CH);
        if (kVar.CJ) {
            z = kVar.CG;
            dVar = (q00.d) kVar.CK;
        } else {
            dVar = this.H;
            kVar.CK = dVar;
            kVar.CG = z;
            kVar.CJ = true;
            Object objB = dVar.B(null, kVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        try {
            return V(z);
        } finally {
            dVar.S(null);
        }
    }

    public final void B3(int i) {
        Object value = this.K.getValue();
        bd bdVar = (bd) value;
        if (bdVar.B != i || (bdVar.J == null && bdVar.D.isEmpty() && bdVar.F.isEmpty() && bdVar.K.isEmpty())) {
            value = null;
        }
        bd bdVar2 = (bd) value;
        if (bdVar2 != null) {
            List<c6> list = Q().B;
            if (list == null || !list.isEmpty()) {
                for (c6 c6Var : list) {
                    if (c6Var.BL && !bdVar2.K.contains(new cz(c6Var.B))) {
                        B4(new i20.bk(bdVar2, (byte) 27));
                        return;
                    }
                }
            }
        }
    }

    public final void B4(p69.g gVar) {
        this.L.setValue(z.B(Q(), (List) gVar.invoke(Q().B), 0, 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        if (p93.v.B7(r5, r0, r7) == r4) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(j83.qb r7) {
        /*
            r6 = this;
            p93.d1 r5 = r6.K
            java.lang.Object r0 = r7.CG
            p51.j.F(r0)
            byte r0 = r7.CH
            p59.b r4 = p59.b.CF
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 != r2) goto L47
            java.lang.Object r3 = r7.CJ
            q00.d r3 = (q00.d) r3
            goto L22
        L16:
            q00.d r3 = r6.H
            r7.CJ = r3
            r7.CH = r2
            java.lang.Object r0 = r3.B(r1, r7)
            if (r0 == r4) goto L46
        L22:
            java.lang.Object r0 = r5.getValue()     // Catch: java.lang.Throwable -> L30
            k08.bd r0 = (k08.bd) r0     // Catch: java.lang.Throwable -> L30
            boolean r0 = r0.G     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L32
            r6.V(r1)     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r0 = move-exception
            goto L4a
        L32:
            r3.S(r1)
            j88.r r0 = new j88.r
            r2 = 4
            r0.<init>(r2)
            r7.CJ = r1
            r1 = 2
            r7.CH = r1
            java.lang.Object r7 = p93.v.B7(r5, r0, r7)
            if (r7 != r4) goto L47
        L46:
            return r4
        L47:
            p51.b2 r0 = p51.b2.B
            return r0
        L4a:
            r3.S(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k08.bk.C(j83.qb):java.lang.Object");
    }

    public final Object D(e30.p pVar) {
        p51.j.F(pVar.CG);
        if (!pVar.CJ) {
            j88.r rVar = new j88.r((byte) 5);
            pVar.CJ = true;
            Object objB7 = p93.v.B7(this.K, rVar, pVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        if (r2 == r3) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(boolean r8, boolean r9, p69.g r10, e87.d r11) {
        /*
            r7 = this;
            java.lang.Object r2 = r11.CK
            p51.j.F(r2)
            byte r0 = r11.CL
            p59.b r3 = p59.b.CF
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L21
            boolean r9 = r11.CH
            if (r0 == r1) goto L16
            java.lang.Object r10 = r11.CM
            p69.g r10 = (p69.g) r10
            goto L91
        L16:
            boolean r8 = r11.CG
            java.lang.Object r2 = r11.CJ
            q00.d r2 = (q00.d) r2
            java.lang.Object r10 = r11.CM
            p69.g r10 = (p69.g) r10
            goto L33
        L21:
            r11.CM = r10
            q00.d r2 = r7.H
            r11.CJ = r2
            r11.CG = r8
            r11.CH = r9
            r11.CL = r1
            java.lang.Object r0 = r2.B(r6, r11)
            if (r0 == r3) goto L90
        L33:
            k08.z r4 = r7.Q()     // Catch: java.lang.Throwable -> L54
            boolean r0 = r4.C()     // Catch: java.lang.Throwable -> L54
            java.util.List r5 = r4.B
            if (r0 == 0) goto L56
            java.lang.Object r0 = r10.invoke(r5)     // Catch: java.lang.Throwable -> L54
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L54
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L56
            k08.b1 r0 = new k08.b1     // Catch: java.lang.Throwable -> L54
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L54
            r2.S(r6)
            return r0
        L54:
            r0 = move-exception
            goto Lc4
        L56:
            p90.cx r0 = r7.J     // Catch: java.lang.Throwable -> L54
            p93.d1 r5 = r7.K
            if (r0 == 0) goto L62
            boolean r0 = r0.F()     // Catch: java.lang.Throwable -> L54
            if (r0 == r1) goto L77
        L62:
            boolean r0 = r4.C()     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L74
            if (r8 == 0) goto L77
            java.lang.Object r0 = r5.getValue()     // Catch: java.lang.Throwable -> L54
            k08.bd r0 = (k08.bd) r0     // Catch: java.lang.Throwable -> L54
            boolean r0 = r0.H     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L77
        L74:
            r7.V(r9)     // Catch: java.lang.Throwable -> L54
        L77:
            r2.S(r6)
            k08.bf r2 = new k08.bf
            r2.<init>(r7, r10, r6)
            r11.CM = r10
            r11.CJ = r6
            r11.CG = r8
            r11.CH = r9
            r0 = 2
            r11.CL = r0
            java.lang.Object r2 = p93.v.B7(r5, r2, r11)
            if (r2 != r3) goto L91
        L90:
            return r3
        L91:
            k08.bd r2 = (k08.bd) r2
            k08.z r7 = r7.Q()
            boolean r0 = r7.C()
            java.util.List r3 = r7.B
            if (r0 != 0) goto La2
            k08.b3 r0 = k08.b3.CH
            return r0
        La2:
            java.lang.Object r0 = r10.invoke(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb4
            k08.b1 r0 = new k08.b1
            r0.<init>(r3)
            return r0
        Lb4:
            boolean r0 = r2.H
            if (r0 == 0) goto Lbe
            k08.b2 r0 = new k08.b2
            r0.<init>(r3)
            return r0
        Lbe:
            k08.b0 r0 = new k08.b0
            r0.<init>(r3)
            return r0
        Lc4:
            r2.S(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k08.bk.F(boolean, boolean, p69.g, e87.d):java.lang.Object");
    }

    public final Object H(String str, boolean z, e30.p pVar) {
        Object objB0 = pVar.CG;
        p51.j.F(objB0);
        if (!pVar.CJ) {
            pVar.CJ = true;
            objB0 = B0(str, z, new gr(this, pVar, (byte) 28));
            p59.b bVar = p59.b.CF;
            if (objB0 == bVar) {
                return bVar;
            }
        }
        return ((bb) objB0).B8();
    }

    public final c6 J(String str) {
        return (c6) R().get(new cz(str));
    }

    public final Object K(xc xcVar) {
        q00.d dVar;
        p90.cx cxVar;
        p51.j.F(xcVar.CG);
        if (xcVar.CH) {
            dVar = (q00.d) xcVar.CJ;
        } else {
            dVar = this.H;
            xcVar.CJ = dVar;
            xcVar.CH = true;
            Object objB = dVar.B(null, xcVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        try {
            if (!Q().C() && ((cxVar = this.J) == null || !cxVar.F())) {
                V(false);
            }
            return p51.b2.B;
        } finally {
            dVar.S(null);
        }
    }

    public final Object L(p58.f fVar) {
        return K(new xc(this, fVar, (byte) 13));
    }

    public final boolean M() {
        return ((bd) this.K.getValue()).H;
    }

    public final boolean N() {
        bd bdVar = (bd) this.K.getValue();
        return bdVar.H && p70.q.H(bdVar.J, Boolean.TRUE);
    }

    public final Throwable P() {
        return ((bd) this.K.getValue()).C;
    }

    @NeverInline
    public final z Q() {
        return (z) this.L.getValue();
    }

    public final Map R() {
        return (Map) Q().D.getValue();
    }

    public final List S() {
        return (List) Q().F.getValue();
    }

    public final p90.cx V(boolean z) {
        d1 d1Var = this.K;
        int i = ((bd) d1Var.getValue()).B + 1;
        bd bdVar = new bd(i, false);
        d1Var.getClass();
        d1Var.R(null, bdVar);
        p90.cx cxVar = this.J;
        if (cxVar != null) {
            cxVar.J(null);
        }
        p90.cx cxVarBF = p90.b9.BF(this.F, null, 0, new bh(this, z, i, null), 3);
        this.J = cxVarBF;
        cxVarBF.BM(new tk(this, i, (byte) 6));
        return cxVarBF;
    }

    public final void W(p69.g gVar) {
        this.L.setValue(new z(Q().D() ? 4 : 3, (List) gVar.invoke(Q().B)));
    }

    public final void X(String str, String str2) {
        c6 c6VarJ = J(str);
        if (c6VarJ != null) {
            boolean z = false;
            B4(new ch(p52.v.S(c6.B(c6VarJ, null, null, null, null, null, null, str2, false, null, null, false, false, null, -104857601, 7)), z, z));
        }
    }

    public final bb Z(c6 c6Var, bd bdVar) {
        if (c6Var == null) {
            return Q().C() ? b5.CH : b9.CH;
        }
        if (bdVar.C(c6Var.B)) {
            return new b7(c6Var);
        }
        return bdVar.H ? new b8(c6Var) : new b6(c6Var);
    }
}
