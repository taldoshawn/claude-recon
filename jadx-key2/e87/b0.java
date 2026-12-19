package e87;

import c78.f0;
import c78.f2;
import c78.f3;
import d45.ct;
import d55.fc;
import d74.bm;
import e86.bd;
import e86.bg;
import h9.bs;
import h9.cj;
import h9.dl;
import i22.bh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k32.cl;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 {
    public final p90.b8 B;
    public final f0 C;
    public final d28.t D;
    public final String F;
    public final b1 G;
    public final ct H;
    public boolean N;
    public final h9.b3 Q;
    public final g3.w J = new g3.w((String) null, 3);
    public final cj K = h9.j.BH(w.CH);
    public final cj L = h9.j.BH(null);
    public final cj M = h9.j.BH(q.CH);
    public final cj P = h9.j.BH(Boolean.FALSE);

    public b0(p90.b8 b8Var, f0 f0Var, d28.t tVar, String str, b1 b1Var, ct ctVar) {
        this.B = b8Var;
        this.C = f0Var;
        this.D = tVar;
        this.F = str;
        this.G = b1Var;
        this.H = ctVar;
        byte b = 0;
        bs bsVar = bs.CL;
        k kVar = new k(this, b);
        f75.q qVar = dl.B;
        this.Q = new h9.b3(bsVar, kVar);
        p90.b9.BF(b8Var, null, 0, new l(this, b), 3);
    }

    public final k42.t B() {
        s sVarC = C();
        m mVar = sVarC instanceof m ? (m) sVarC : null;
        if (mVar == null) {
            return null;
        }
        d28.b bVarH = this.G.H();
        if (bVarH == null || !bVarH.D || F().length() <= 0 || bm.CC(F())) {
            mVar = null;
        }
        if (mVar != null) {
            return mVar.B;
        }
        return null;
    }

    public final s C() {
        return (s) this.M.getValue();
    }

    public final boolean D() {
        return !H() && bm.CC(F());
    }

    public final String F() {
        return fc.L(this.J.G().CH);
    }

    public final boolean G() {
        return (H() || D() || k33.b1.L(F()) < 3) ? false : true;
    }

    public final boolean H() {
        d28.b bVarH = this.G.H();
        return bVarH == null || !bVarH.F || ((Boolean) this.P.getValue()).booleanValue();
    }

    public final boolean J() {
        d28.b bVarH;
        boolean z;
        b bVar;
        String str;
        String strF = F();
        if (strF.length() != 0 && (bVarH = this.G.H()) != null) {
            s sVarC = C();
            if (p70.q.H(sVarC, q.CH) || p70.q.H(sVarC, p.CH)) {
                z = bVarH.D;
            } else {
                if (!(sVarC instanceof n) && !(sVarC instanceof m) && !p70.q.H(sVarC, r.CH)) {
                    o80.k.X();
                    return false;
                }
                z = false;
            }
            if (!z && (!D() || ((bVar = (b) this.L.getValue()) != null && (str = bVar.B) != null && str.equalsIgnoreCase(strF)))) {
                if (G()) {
                    z zVar = (z) this.K.getValue();
                    t tVar = zVar instanceof t ? (t) zVar : null;
                    if (tVar == null || !strF.equalsIgnoreCase(tVar.C7())) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final Object K(e73.c cVar) {
        b0 b0Var;
        Object mVar;
        Object objC = cVar.CG;
        p51.j.F(objC);
        if (cVar.CH) {
            b0Var = (b0) cVar.CJ;
        } else {
            cVar.CJ = this;
            cVar.CH = true;
            i22.k kVar = ((d28.v) this.D).B;
            i22.m mVar2 = new i22.m(bh.CF, "organizations/{organization}/grantable_share_groups");
            mVar2.N("organization", this.F);
            objC = kVar.C(mVar2.C(), g51.p.B(d28.b4.class), cVar);
            p59.b bVar = p59.b.CF;
            b0Var = this;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            List list = ((d28.b4) ((d27.f) gVar).CG).B;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!p79.x.D1(((d28.b3) obj).C)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                d28.b3 b3Var = (d28.b3) obj2;
                arrayList2.add(new bd(b3Var.B, b3Var.C));
            }
            mVar = new n(arrayList2);
        } else if (gVar instanceof d27.b) {
            d27.d dVar = (d27.d) gVar;
            if (d27.n.L(dVar) || bm.C9(dVar)) {
                mVar = r.CH;
            } else {
                g59.b1 b1Var = g59.b1.B;
                g59.b1.C("grantable_share_groups failed", new g59.b2[]{new g59.b2("code", new Integer(((d27.b) gVar).CF))}, "share");
                mVar = new m(com.anthropic.claude.ui.components.error.b.H(dVar));
            }
        } else {
            mVar = new m(com.anthropic.claude.ui.components.error.b.H((d27.d) gVar));
        }
        b0Var.M.setValue(mVar);
        this.N = false;
        return p51.b2.B;
    }

    public final Object L(String str, e39.bc_ bc_Var) {
        b0 b0Var;
        b bVar;
        Object obj;
        Object objC = bc_Var.CH;
        p51.j.F(objC);
        if (bc_Var.CJ) {
            b0Var = (b0) bc_Var.CK;
            str = (String) bc_Var.CG;
        } else {
            List listS = p52.v.S(new cl(str));
            bc_Var.CG = str;
            bc_Var.CK = this;
            bc_Var.CJ = true;
            f2 f2Var = (f2) this.C;
            f2Var.getClass();
            if (listS.isEmpty()) {
                p99.d.B3("findMembersByEmail needs at least one address");
                return null;
            }
            i22.k kVar = f2Var.B;
            i22.m mVar = new i22.m(bh.CF, "organizations/{organization_uuid}/members_v2");
            mVar.N("organization_uuid", this.F);
            mVar.S("types[]", "member");
            Iterator it = listS.iterator();
            while (it.hasNext()) {
                mVar.S("emails[]", ((cl) it.next()).B);
            }
            objC = kVar.C(mVar.C(), g51.p.B(f3.class), bc_Var);
            p59.b bVar2 = p59.b.CF;
            b0Var = this;
            if (objC == bVar2) {
                return bVar2;
            }
        }
        d27.g gVar = (d27.g) objC;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            ArrayList arrayListCS = bm.CS((f3) ((d27.f) gVar).CG);
            int size = arrayListCS.size();
            int i = 0;
            do {
                obj = null;
                if (i >= size) {
                    break;
                }
                obj = arrayListCS.get(i);
                i++;
            } while (!p79.b5.BX(((bg) obj).D, str));
            bVar = new b(str, (bg) obj);
        } else {
            if (bm.C9((d27.d) gVar)) {
                this.P.setValue(Boolean.TRUE);
            }
            bVar = new b(str, null);
        }
        b0Var.L.setValue(bVar);
        return p51.b2.B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        if (r3 == r8) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
    
        r3 = (d27.g) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009b, code lost:
    
        if (r3 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009d, code lost:
    
        r0 = r3 instanceof d27.f;
        r4 = r9.K;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a1, code lost:
    
        if (r0 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a3, code lost:
    
        r4.setValue(new e87.x(r10, d74.bm.CS((c78.f3) ((d27.f) r3).CG)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b5, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b6, code lost:
    
        r3 = (d27.d) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bc, code lost:
    
        if (d74.bm.C9(r3) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00be, code lost:
    
        r9.P.setValue(java.lang.Boolean.TRUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c5, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c6, code lost:
    
        r4.setValue(new e87.v(r10, com.anthropic.claude.ui.components.error.b.H(r3)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d2, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d3, code lost:
    
        o80.k.X();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d6, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        if (r0 != 1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(java.lang.String r10, d98.m1 r11) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e87.b0.M(java.lang.String, d98.m1):java.lang.Object");
    }
}
