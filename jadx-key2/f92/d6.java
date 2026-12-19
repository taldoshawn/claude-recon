package f92;

import f33.cb2;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class d6 extends q {
    public final HashMap CH;
    public final boolean CJ;
    public long CK;
    public List CL;
    public volatile List CM;
    public dl CN;
    public final d3 CP;
    public final d3 JX;
    public final d3 JZ;
    public final d3 K0;
    public final b19.bd K1;
    public final d5 K2;

    public d6(cj cjVar) {
        super(cjVar);
        this.CH = new HashMap();
        this.CJ = cjVar.L.contains(f62.dp.JX);
        this.CM = p52.b9.CF;
        d3 d3Var = new d3(this);
        if (!cjVar.F.JP() && !cjVar.C.K) {
            d3Var = null;
        }
        this.CP = d3Var;
        this.JX = new d3(this);
        this.JZ = cjVar.J ? new d3(this) : null;
        this.K0 = cjVar.L.contains(f62.dp.CL) ? new d3(this) : null;
        b19.bd bdVar = new b19.bd();
        bdVar.CG = this;
        bdVar.CH = cjVar;
        bdVar.CF = this.CJ ? 65536 : 16384;
        this.K1 = cjVar.F.LW() ? bdVar : null;
        this.K2 = cjVar.F.GT() ? new d5(cjVar, this) : null;
    }

    public static Object Z(d6 d6Var, f15.gb gbVar, long j, p58.f fVar, int i) {
        if ((i & 2) != 0) {
            j = 75000;
        }
        return d6Var.W(gbVar, j, (i & 4) != 0, new cb2(d6Var, fVar, (byte) 22));
    }

    @Override // f92.q
    public final void B() {
        gf gfVar = (gf) this.CG;
        Collection collectionValues = this.CH.values();
        collectionValues.getClass();
        Collection collection = collectionValues;
        boolean z = false;
        if (!collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (((d2) it.next()).B.F()) {
                    z = true;
                    break;
                }
            }
        }
        gfVar.J.setValue(Boolean.valueOf(z));
    }

    public final boolean B0() {
        return ((gf) this.CG).B5() && !((cj) this.CF).B4.CH.D.S();
    }

    public final int B1() {
        Collection collectionValues = this.CH.values();
        collectionValues.getClass();
        Collection collection = collectionValues;
        if (collection.isEmpty()) {
            return 0;
        }
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((d2) it.next()).C && (i = i + 1) < 0) {
                p52.v.B2();
                throw null;
            }
        }
        return i;
    }

    public final boolean B2() {
        cj cjVar = (cj) this.CF;
        return f60.gz.H(k26.h.B3(cjVar.D)) && cjVar.G.B && ((gf) this.CG).Z() == null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[PHI: r6 r7 r12
      0x0052: PHI (r6v7 java.lang.Object) = (r6v4 java.lang.Object), (r6v0 java.lang.Object) binds: [B:15:0x0050, B:6:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r7v2 f92.d2) = (r7v1 f92.d2), (r7v4 f92.d2) binds: [B:15:0x0050, B:6:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r12v2 f15.gb) = (r12v1 f15.gb), (r12v6 f15.gb) binds: [B:15:0x0050, B:6:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        if (r6 == r8) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B3(f15.gb r12, f41.d2 r13) {
        /*
            r11 = this;
            java.lang.Object r6 = r13.CG
            p51.j.F(r6)
            byte r9 = r13.CH
            p59.b r8 = p59.b.CF
            r0 = r11
            r4 = r13
            r1 = 1
            r2 = 0
            r5 = 2
            if (r9 == 0) goto L23
            if (r9 == r1) goto L1e
            java.lang.Object r7 = r13.CK
            f92.d2 r7 = (f92.d2) r7
            java.lang.Object r12 = r13.CJ
            f15.gb r12 = (f15.gb) r12
            if (r9 == r5) goto L52
            goto L6a
        L1e:
            java.lang.Object r12 = r13.CJ
            f15.gb r12 = (f15.gb) r12
            goto L2e
        L23:
            r13.CJ = r12
            r13.CH = r1
            r1 = r12
            java.lang.Object r6 = Z(r0, r1, r2, r4, r5)
            if (r6 == r8) goto L69
        L2e:
            r7 = r6
            f92.d2 r7 = (f92.d2) r7
            java.lang.Object r1 = r11.CF
            f92.cj r1 = (f92.cj) r1
            f92.ct r6 = r1.B2
            r9 = 0
            if (r7 == 0) goto L3c
            f92.dl r9 = r7.H
        L3c:
            r13.CJ = r12
            r13.CK = r7
            r13.CH = r5
            r6.getClass()
            f72.x r1 = new f72.x
            r10 = 12
            r1.<init>(r6, r13, r10)
            java.lang.Object r6 = r6.B0(r9, r1)
            if (r6 == r8) goto L69
        L52:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r1 = r6.booleanValue()
            if (r1 == 0) goto L6d
            r1 = 0
            r13.CJ = r1
            r13.CK = r1
            r1 = 3
            r13.CH = r1
            r1 = r12
            java.lang.Object r6 = Z(r0, r1, r2, r4, r5)
            if (r6 != r8) goto L6a
        L69:
            return r8
        L6a:
            f92.d2 r6 = (f92.d2) r6
            return r6
        L6d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.d6.B3(f15.gb, f41.d2):java.lang.Object");
    }

    @Override // f92.q
    public final void D() {
        ((cj) this.CF).L(new d1(this, (byte) 0));
    }

    public final Object T(String str, String str2, String str3, f72.x xVar) {
        dl dlVar;
        Object objZ = xVar.CG;
        p51.j.F(objZ);
        if (!xVar.CH) {
            String strR = m.R(((cj) this.CF).H);
            bm bmVar = new bm();
            bmVar.M(11);
            bmVar.H(strR);
            bmVar.G(str);
            bmVar.G(str2);
            bmVar.G(str3);
            f15.gb gbVar = new f15.gb(new h7(70, bmVar.L()), new f91.db((byte) 19));
            xVar.CH = true;
            objZ = Z(this, gbVar, 300000L, xVar, 4);
            p59.b bVar = p59.b.CF;
            if (objZ == bVar) {
                return bVar;
            }
        }
        d2 d2Var = (d2) objZ;
        if (d2Var == null || (dlVar = d2Var.H) == null) {
            return (d2Var != null ? (p51.b2) d2Var.G : null) != null ? f60.df.CH : f60.dh.CH;
        }
        return new f60.dg(dlVar.C(), null);
    }

    public final boolean V(dl dlVar) {
        com.anthropic.claude.api.errors.b bVarB;
        return B2() && (bVarB = dlVar.B()) != null && f60.gz.G(bVarB);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    public final Object W(f15.gb gbVar, long j, boolean z, cb2 cb2Var) throws Throwable {
        d2 d2Var;
        d2 d2Var2;
        cj cjVar = (cj) this.CF;
        Object objZ = cb2Var.CH;
        byte b = 17;
        if (cb2Var.CJ) {
            d2Var = (d2) cb2Var.CG;
            d2Var2 = (d2) cb2Var.CK;
            try {
                p51.j.F(objZ);
            } catch (Throwable th) {
                th = th;
                if (d2Var2.B.C5(Boolean.FALSE)) {
                    cjVar.L(new f91.bv(this, d2Var2, b));
                }
                throw th;
            }
        } else {
            p51.j.F(objZ);
            p90.b0 b0Var = new p90.b0(p90.b9.B5(cjVar.P.CF));
            d2Var = new d2(b0Var, z, gbVar);
            cjVar.L(new c9(d2Var, this, gbVar, (byte) 3));
            d2Var2 = d2Var;
            try {
                e92.bb bbVar = cjVar.H.D;
                long jLongValue = ((Number) bbVar.invoke()).longValue() + j;
                Boolean bool = Boolean.FALSE;
                cb2Var.CK = d2Var;
                cb2Var.CG = d2Var;
                cb2Var.CJ = true;
                objZ = f07.b5.Z(b0Var, bbVar, jLongValue, bool, cb2Var);
                p59.b bVar = p59.b.CF;
                if (objZ == bVar) {
                    return bVar;
                }
            } catch (Throwable th2) {
                th = th2;
                if (d2Var2.B.C5(Boolean.FALSE)) {
                    cjVar.L(new f91.bv(this, d2Var2, b));
                }
                throw th;
            }
        }
        if (!p70.q.H(objZ, Boolean.TRUE)) {
            d2Var = null;
        }
        if (d2Var2.B.C5(Boolean.FALSE)) {
            cjVar.L(new f91.bv(this, d2Var2, b));
        }
        return d2Var;
    }
}
