package e87;

import c70.jz;
import c70.w6;
import d64.dl;
import e86.bn;
import e86.bp;
import e86.bq;
import e86.br;
import f16.bt1;
import f16.bt2;
import f16.bt3;
import f16.jx;
import f16.kk;
import h9.cj;
import i22.bh;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b1 {
    public final cj B;
    public int C;
    public final Object D;
    public final Object F;
    public final Serializable G;
    public Object H;
    public Object J;
    public final Object K;
    public final Object L;

    public b1(d28.t tVar, String str, String str2) {
        this.D = tVar;
        this.F = str;
        this.G = str2;
        this.B = h9.j.BH(null);
        this.H = h9.j.BH(null);
        this.J = h9.j.BH(null);
        this.K = h9.j.BH(Boolean.FALSE);
        this.L = h9.j.BH(p52.bc_.CF);
    }

    public void B(br brVar) {
        b3 b3VarL = L();
        boolean z = (b3VarL != null ? b3VarL.JX : null) instanceof bp;
        b3 b3VarL2 = L();
        this.B.setValue(b3VarL2 != null ? new b3(brVar, b3VarL2.JZ, b3VarL2.K0, b3VarL2.K1, b3VarL2.K2, b3VarL2.K3, b3VarL2.K4, b3VarL2.K5) : null);
        if (brVar.equals(bq.CH)) {
            d28.b bVarH = H();
            ((cj) this.H).setValue(bVarH != null ? new d28.b(p52.b9.CF, bVarH.C, bVarH.D, bVarH.F, false, bVarH.H, 0) : null);
            if (z) {
                ((cj) this.J).setValue(null);
            }
            ((cj) this.L).setValue(p52.bc_.CF);
        }
    }

    public d27.d C(d27.g gVar) {
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (!(gVar instanceof d27.f)) {
            return (d27.d) gVar;
        }
        d28.q qVar = (d28.q) ((d27.f) gVar).CG;
        d28.r rVar = qVar.B;
        bq bqVar = bq.CH;
        br bpVar = bqVar;
        if (rVar != null) {
            bpVar = new bp(rVar.B, rVar.C, rVar.D);
        }
        b3 b3VarL = L();
        boolean z = (b3VarL != null ? b3VarL.JX : null) instanceof bp;
        List list = qVar.F;
        p52.b9 b9Var = p52.b9.CF;
        if (list == null) {
            list = b9Var;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bn bnVarC2 = d74.x.C2((d28.l) it.next());
            if (bnVarC2 != null) {
                arrayList.add(bnVarC2);
            }
        }
        d28.l lVar = qVar.G;
        bn bnVarC3 = lVar != null ? d74.x.C2(lVar) : null;
        String str = qVar.J;
        k32.bp bpVar2 = new k32.bp((String) this.G);
        if (!qVar.K) {
            bpVar2 = null;
        }
        this.B.setValue(new b3(bpVar, arrayList, bnVarC3, str, bpVar2 != null ? bpVar2.B : null, qVar.C, qVar.D, qVar.H));
        if (bpVar.equals(bqVar)) {
            d28.b bVarH = H();
            ((cj) this.H).setValue(bVarH != null ? new d28.b(b9Var, bVarH.C, bVarH.D, bVarH.F, false, bVarH.H, 0) : null);
            if (z) {
                ((cj) this.J).setValue(null);
            }
            ((cj) this.L).setValue(p52.bc_.CF);
        }
        return null;
    }

    public bt3 D(String str) {
        bt2 bt2Var = (bt2) this.J;
        if (bt2Var == null || p79.x.D1(str)) {
            return null;
        }
        return new bt3(((Number) ((jx) this.G).invoke()).longValue() - bt2Var.C, bt2Var.D, !p70.q.H(p79.x.FG(str).toString(), bt2Var.B));
    }

    public void F(bt3 bt3Var) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.K;
        int i = bt3Var.D;
        if (linkedHashSet.add(Integer.valueOf(i))) {
            bt2 bt2Var = (bt2) this.J;
            if (bt2Var != null && bt2Var.D == i) {
                this.J = null;
            }
            c68.b1 b1Var = (c68.b1) this.D;
            String str = (String) ((kk) this.F).invoke();
            if (str == null) {
                str = "";
            }
            c68.m.H(b1Var, new w6(str, bt3Var.C, bt3Var.B, null));
        }
    }

    public void G(int i) {
        this.B.setValue(null);
        Long l = (Long) this.H;
        if (l != null) {
            long jLongValue = l.longValue();
            this.H = null;
            c68.b1 b1Var = (c68.b1) this.D;
            String str = (String) ((kk) this.F).invoke();
            if (str == null) {
                str = "";
            }
            c68.m.H(b1Var, new jz(str, i, ((Number) ((jx) this.G).invoke()).longValue() - jLongValue, null));
        }
    }

    public d28.b H() {
        return (d28.b) ((cj) this.H).getValue();
    }

    public bt1 J() {
        return (bt1) this.B.getValue();
    }

    public br K() {
        b3 b3VarL = L();
        if (b3VarL != null) {
            return b3VarL.JX;
        }
        return null;
    }

    public b3 L() {
        return (b3) this.B.getValue();
    }

    public void M() {
        if (J() == null) {
            return;
        }
        G(4);
    }

    public Object N(e73.c cVar) {
        Object objG = cVar.CG;
        p51.j.F(objG);
        if (cVar.CH) {
            this = (b1) cVar.CJ;
        } else {
            d28.t tVar = (d28.t) this.D;
            String str = (String) this.F;
            String str2 = (String) this.G;
            cVar.CJ = this;
            cVar.CH = true;
            objG = ((d28.v) tVar).G(str, str2, cVar);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        return this.C((d27.g) objG);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    public Object P(dl dlVar) throws Throwable {
        int i;
        cj cjVar = (cj) this.K;
        Object objC = dlVar.CH;
        if (dlVar.CJ) {
            i = dlVar.CG;
            try {
                p51.j.F(objC);
            } catch (Throwable th) {
                th = th;
                if (i == this.C) {
                    cjVar.setValue(Boolean.FALSE);
                }
                throw th;
            }
        } else {
            p51.j.F(objC);
            i = this.C + 1;
            this.C = i;
            cjVar.setValue(Boolean.TRUE);
            try {
                d28.t tVar = (d28.t) this.D;
                String str = (String) this.F;
                String str2 = (String) this.G;
                dlVar.CG = i;
                dlVar.CJ = true;
                i22.k kVar = ((d28.v) tVar).B;
                i22.m mVar = new i22.m(bh.CF, "organizations/{organization}/chat_conversations/{chat}/share_access");
                mVar.N("organization", str);
                mVar.N("chat", str2);
                objC = kVar.C(mVar.C(), d28.j.B, dlVar);
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            } catch (Throwable th2) {
                th = th2;
                if (i == this.C) {
                    cjVar.setValue(Boolean.FALSE);
                }
                throw th;
            }
        }
        d27.g gVar = (d27.g) objC;
        if (i == this.C) {
            S(gVar);
        }
        if (i == this.C) {
            cjVar.setValue(Boolean.FALSE);
        }
        return p51.b2.B;
    }

    public Object Q(g51.f fVar) {
        return P(new dl(this, fVar, (byte) 5));
    }

    public Object R(e67.v vVar) {
        Object objG = vVar.CG;
        p51.j.F(objG);
        if (!vVar.CH) {
            d28.t tVar = (d28.t) this.D;
            String str = (String) this.F;
            String str2 = (String) this.G;
            vVar.CH = true;
            objG = ((d28.v) tVar).G(str, str2, vVar);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objG;
        d28.q qVar = (d28.q) d27.n.Z(gVar);
        if ((qVar != null ? qVar.B : null) == null) {
            return Boolean.FALSE;
        }
        C(gVar);
        return Boolean.TRUE;
    }

    public void S(d27.g gVar) {
        cj cjVar = (cj) this.L;
        cj cjVar2 = (cj) this.H;
        cj cjVar3 = (cj) this.J;
        if (gVar == null) {
            o80.k.X();
            return;
        }
        boolean z = gVar instanceof d27.f;
        p52.bc_ bc_Var = p52.bc_.CF;
        if (!z) {
            d27.d dVar = (d27.d) gVar;
            if (!d27.n.L(dVar)) {
                cjVar3.setValue(com.anthropic.claude.ui.components.error.b.H(dVar));
                return;
            }
            cjVar2.setValue(null);
            cjVar3.setValue(null);
            cjVar.setValue(bc_Var);
            return;
        }
        d28.b bVar = (d28.b) ((d27.f) gVar).CG;
        b3 b3VarL = L();
        if (b3VarL != null && (!(b3VarL.JX instanceof bp))) {
            bVar = new d28.b(p52.b9.CF, bVar.C, bVar.D, bVar.F, false, bVar.H, 0);
        }
        cjVar2.setValue(bVar);
        cjVar3.setValue(null);
        cjVar.setValue(bc_Var);
    }

    public b1(c68.b1 b1Var, kk kkVar, jx jxVar) {
        this.D = b1Var;
        this.F = kkVar;
        this.G = jxVar;
        this.B = h9.j.BH(null);
        this.K = new LinkedHashSet();
        this.L = new LinkedHashSet();
    }
}
