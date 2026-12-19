package f92;

import d98.kb;
import f36.b86;
import f41.kp;
import f60.hx;
import f60.j0;
import f60.k0;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class dg implements f60.bb, f60.bc_, f60.bg, f60.bh, f60.bl, f60.bm, f60.bn, f60.bp, f60.c0 {
    public final /* synthetic */ dk CF;

    public /* synthetic */ dg(dk dkVar) {
        this.CF = dkVar;
    }

    @Override // f60.bm
    public Object B(String str, f60.fz fzVar, p58.f fVar) {
        dk dkVar = this.CF;
        Object objB = dkVar.CF.S.B(new f84.dm(dkVar, str, fzVar, (byte) 6), fVar);
        return objB == p59.b.CF ? objB : p51.b2.B;
    }

    @Override // f60.bb
    public boolean B0() {
        return f60.dc.N(this.CF.CF.J()).contains(f88.dz.KH);
    }

    @Override // f60.bn
    public void B2(boolean z) {
        dk dkVar = this.CF;
        dkVar.CF.L(new dc(dkVar, z));
    }

    @Override // f60.bp
    public void B3() {
        dk dkVar = this.CF;
        dkVar.CF.L(new db(dkVar, (byte) 7));
    }

    @Override // f60.c0
    public void B8(String str) {
        dk dkVar = this.CF;
        dkVar.CF.L(new d9(dkVar, str, (byte) 3));
    }

    @Override // f60.bn
    public void BD() {
        dk dkVar = this.CF;
        dkVar.CF.L(new db(dkVar, (byte) 5));
    }

    @Override // f60.bp
    public Object BH(String str, kb kbVar) {
        dk dkVar = this.CF;
        Object objB = dkVar.CF.S.B(new f75.f(dkVar, str, (byte) 28), kbVar);
        return objB == p59.b.CF ? objB : p51.b2.B;
    }

    @Override // f60.bh
    public void BQ() {
        this.CF.CF.B8.CJ.D = true;
    }

    @Override // f60.bh
    public void BS() {
        dk dkVar = this.CF;
        dkVar.CF.L(new db(dkVar, (byte) 4));
    }

    @Override // f60.bn
    public void BZ(String str) {
        dk dkVar = this.CF;
        dkVar.CF.L(new d9(dkVar, str, (byte) 2));
    }

    @Override // f60.bl
    public Object C(String str, String str2, p58.f fVar) {
        b14.k kVar = this.CF.CF.B4.CJ;
        return p90.b9.BX(((cj) kVar.CH).H.C, new kp((Object) kVar, (Object) str, (Object) str2, (byte) 24), fVar);
    }

    @Override // f60.bh
    public void C2() {
        dk dkVar = this.CF;
        dkVar.CF.L(new db(dkVar, (byte) 3));
    }

    @Override // f60.bn
    public void CD() {
        dk dkVar = this.CF;
        dkVar.CF.L(new db(dkVar, (byte) 6));
    }

    @Override // f60.bc_
    public Object F(k0 k0Var, p58.f fVar) {
        bb bbVarS = this.CF.S();
        bbVarS.getClass();
        f60.dg dgVar = m.C;
        boolean zC = k0Var.C();
        Map map = k0Var.J;
        if (zC) {
            cj.H(g04.bd.KB);
            return dgVar;
        }
        Boolean bool = k0Var.H;
        g04.bd bdVar = g04.bd.KC;
        String str = null;
        String str2 = null;
        List list = null;
        if (bool != null && (p70.q.H(k0Var.C, hx.CH) || !k0.B(k0Var, j0.CH, null, null, null, null, null, false, false, 989).C())) {
            cj.H(bdVar);
            return dgVar;
        }
        k0 k0Var2 = null;
        if (!map.isEmpty() && !k0.B(k0Var, null, null, null, null, null, p52.bb.CF, false, false, 959).C()) {
            cj.H(bdVar);
            return dgVar;
        }
        if (k0Var.K != null) {
            if (k0.B(k0Var, null, null, null, null, null, null, false, false, 895).C()) {
                return bbVarS.F(new b7(bbVarS, new k(k0Var2, str, str2, k0Var.K, 7)), fVar);
            }
            cj.H(bdVar);
            return dgVar;
        }
        if (!map.values().contains(null)) {
            return bbVarS.F(new b7(bbVarS, new k(k0Var, str, str2, list, 14)), fVar);
        }
        cj.H(g04.bd.KD);
        return dgVar;
    }

    @Override // f60.bb
    public f88.dq L() {
        return (f88.dq) this.CF.CF.J().BR.getValue();
    }

    @Override // f60.bc_
    public Object M(String str, p58.f fVar) {
        bb bbVarS = this.CF.S();
        bbVarS.getClass();
        if (p79.x.D1(str)) {
            cj.H(g04.bd.KF);
            return m.C;
        }
        return bbVarS.F(new b7(bbVarS, new k(null, p79.x.FG(str).toString(), null, null, 13)), fVar);
    }

    @Override // f60.bg
    public Object N(String str, c84.p pVar, p58.f fVar) {
        bb bbVarS = this.CF.S();
        bbVarS.getClass();
        c84.r rVar = pVar.B;
        if (rVar == null) {
            cj.H(g04.bd.KS);
            return m.C;
        }
        String str2 = pVar.C;
        if (str2 == null || str2.length() == 0) {
            str2 = null;
        }
        return bbVarS.F(new b86((Object) bbVarS, str, (Object) pVar, (Object) str2, (Object) rVar, (byte) 6), fVar);
    }

    @Override // f60.bb
    public Object Z(p58.f fVar) {
        d6 d6Var = this.CF.CF.B6;
        return d6Var.B0() ? d6Var.T(null, null, null, new f72.x(d6Var, fVar, (byte) 13)) : new f60.dg(null, null);
    }
}
