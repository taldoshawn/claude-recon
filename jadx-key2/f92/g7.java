package f92;

import f88.k3;
import f88.k9;
import f88.kt;
import f88.kw;
import f88.l6;
import f88.m3;
import f88.n7;
import f88.v4;
import f88.vl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class g7 {
    public final cj B;
    public final gf C;
    public volatile boolean D;
    public f60.x F;
    public boolean G;
    public boolean H;
    public f60.fw J;
    public p90.cx K;
    public ArrayList L;
    public List M = p52.b9.CF;
    public boolean N;

    public g7(cj cjVar) {
        this.B = cjVar;
        this.C = cjVar.J();
    }

    public final void B() {
        gf gfVar = this.C;
        g04.f fVar = gfVar.B;
        ArrayList arrayList = this.L;
        if (arrayList != null) {
            this.L = null;
            gfVar.C7.setValue(Boolean.FALSE);
            if (this.F == f60.x.CG) {
                this.F = null;
            }
            p83.j<kw> jVarC9 = fVar.C9();
            f88.dx dxVarC1 = fVar.C1();
            Map map = dxVarC1 != null ? dxVarC1.B : null;
            if (map == null) {
                map = p52.bb.CF;
            }
            D(arrayList);
            if (jVarC9 == null || !jVarC9.isEmpty()) {
                for (kw kwVar : jVarC9) {
                    if (kwVar instanceof kt) {
                        k3 k3Var = ((kt) kwVar).CF;
                        String str = k3Var != null ? k3Var.C : null;
                        if (map.containsKey(str != null ? new k32.d5(str) : null)) {
                            return;
                        }
                    }
                }
            }
            gfVar.BZ(jVarC9);
        }
    }

    public final String C() {
        f88.dx dxVarC1 = this.C.B.C1();
        if (dxVarC1 == null) {
            return null;
        }
        if (this.F == null || this.L != null) {
            dxVarC1 = null;
        }
        if (dxVarC1 == null) {
            return null;
        }
        String str = dxVarC1.C;
        String str2 = null;
        if (str != null) {
            k32.d5 d5Var = new k32.d5(str);
            k3 k3Var = (k3) d98.fq.H(dxVarC1.B, d5Var.B);
            if (k3Var == null || k3Var.D != c84.d0.CG || k3Var.G) {
                d5Var = null;
            }
            if (d5Var != null) {
                str2 = d5Var.B;
            }
        }
        k32.d5 d5Var2 = str2 != null ? new k32.d5(str2) : null;
        if (d5Var2 != null) {
            return d5Var2.B;
        }
        return null;
    }

    public final void D(List list) {
        p83.l lVar;
        gf gfVar = this.C;
        g04.f fVar = gfVar.B;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(f81.b9.CL(((k9) it.next()).B));
        }
        Set setKeySet = gfVar.BL().B.keySet();
        f88.dx dxVarC1 = fVar.C1();
        Iterable iterable = null;
        if (dxVarC1 != null && (lVar = dxVarC1.B) != null) {
            iterable = (p83.g) lVar.keySet();
        }
        if (iterable == null) {
            iterable = p52.bc_.CF;
        }
        Set setB6 = p52.bs.B6(setKeySet, iterable);
        f88.ch chVarD8 = fVar.D8();
        k3 k3Var = (k3) p52.b2.CF(arrayList);
        gfVar.F7(chVarD8.H(k3Var != null ? k3Var.B : null));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            p52.b7.BB(arrayList2, ((k9) it2.next()).C);
        }
        k3 k3Var2 = (k3) p52.b2.CF(arrayList);
        f07.bs.T(gfVar, new f60.g((List) arrayList, (List) arrayList2, k3Var2 != null ? k3Var2.B : null, setB6));
        this.B.B8.JX = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r0.F.DJ(k26.h.B3(r0.D)) == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(f34.hq r6) {
        /*
            r5 = this;
            java.lang.Object r3 = r6.CG
            p59.b r4 = p59.b.CF
            p51.j.F(r3)
            byte r0 = r6.CH
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L10
            if (r0 == r1) goto L20
            return r2
        L10:
            f92.cj r0 = r5.B
            e92.kl r0 = r0.G
            java.lang.Object r0 = r0.D
            m06.d r0 = (m06.d) r0
            r6.CH = r1
            java.lang.Object r3 = r0.C0(r6)
            if (r3 == r4) goto L65
        L20:
            boolean r0 = r3 instanceof f60.f8
            if (r0 == 0) goto L27
            f60.f8 r3 = (f60.f8) r3
            goto L28
        L27:
            r3 = 0
        L28:
            if (r3 == 0) goto L67
            java.lang.Object r3 = r3.B
            f60.fw r3 = (f60.fw) r3
            if (r3 == 0) goto L67
            f92.cj r0 = r5.B
            f92.f3 r0 = r0.B8
            java.lang.String r0 = r0.KV
            boolean r1 = r3.P
            if (r1 != 0) goto L66
            java.lang.String r1 = r3.N
            boolean r1 = p70.q.H(r1, r0)
            if (r1 == 0) goto L54
            if (r0 == 0) goto L66
            f92.cj r0 = r5.B
            f62.n r1 = r0.F
            k26.g r0 = r0.D
            java.lang.String r0 = k26.h.B3(r0)
            boolean r0 = r1.DJ(r0)
            if (r0 != 0) goto L66
        L54:
            f92.cj r5 = r5.B
            e92.kl r0 = r5.G
            java.lang.Object r0 = r0.F
            d98.d22 r0 = (d98.d22) r0
            r1 = 2
            r6.CH = r1
            java.lang.Object r0 = r0.C(r6)
            if (r0 != r4) goto L67
        L65:
            return r4
        L66:
            return r3
        L67:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.g7.F(f34.hq):java.lang.Object");
    }

    public final void G() {
        p90.cx cxVar = this.K;
        cj cjVar = this.B;
        if (cxVar != null && cxVar.S()) {
            gn gnVar = cjVar.B8.CL;
            if (((v4) gnVar.D.getValue()) == null) {
                p90.b9.BF(gnVar.B.P, null, 0, new f43.q((Object) gnVar, (byte) 14), 3);
            }
        }
        if (this.K != null) {
            return;
        }
        this.G = true;
        this.K = p90.b9.BF(cjVar.P, null, 0, new d58.v(this, (byte) 20), 3);
    }

    public final boolean H(f60.fw fwVar) {
        cj cjVar = this.B;
        f3 f3Var = cjVar.B8;
        if (fwVar.B.isEmpty() || f3Var.B6() || this.F != null) {
            return false;
        }
        f88.f1 f1VarJ = J(new f88.f1(p70.q.H(fwVar.D, Boolean.TRUE), fwVar.G, (String) null, fwVar.H, fwVar.J, (n7) null, (Long) null, (String) null, false, false, (String) null, (String) null, (c84.c8) null, (vl) null, (String) null, (String) null, (p80.n) null, false, (l6) null, fwVar.M, (Long) null, fwVar.L.BK(), 3669988));
        gf gfVar = this.C;
        gfVar.BV.setValue(f1VarJ);
        this.J = f3Var.B3() ? fwVar : null;
        if (f3Var.B3() || gfVar.B.DW() != null) {
            return false;
        }
        this.F = f60.x.CF;
        D(cjVar.T.B4(fwVar.B));
        f9 f9Var = f3Var.CK;
        String str = fwVar.S;
        if (str == null) {
            f9Var.getClass();
            return true;
        }
        f9Var.B0 = str;
        f9Var.Z = f60.g8.CG;
        f9Var.B1 = fwVar.T;
        f9Var.B2 = fwVar.V;
        return true;
    }

    public final f88.f1 J(f88.f1 f1Var) {
        m3 m3Var = f1Var.B2;
        m3 m3VarB = m3.B(m3Var, null, false, false, false, false, this.C.B.C2() ? true : m3Var.M, null, m3Var.P.BG(this.M), null, null, null, null, null, null, false, null, -5121, 63);
        return m3VarB == m3Var ? f1Var : f88.f1.B(f1Var, false, null, null, null, null, false, false, false, null, null, null, m3VarB, 4194303);
    }
}
