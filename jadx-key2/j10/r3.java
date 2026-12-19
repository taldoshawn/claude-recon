package j10;

import j18.f27;
import j18.f43;
import j18.rn;
import j18.zn;

/* JADX INFO: loaded from: classes4.dex */
public final class r3 implements r1 {
    public final i22.k B;

    public r3(i22.k kVar) {
        this.B = kVar;
    }

    public final Object B(rn rnVar, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/webhook-triggers");
        mVar.H("Anthropic-Beta", "ccr-triggers-2026-01-30");
        mVar.K(rnVar, g51.p.B(rn.class));
        return this.B.C(mVar.C(), g51.p.B(f43.class), fVar);
    }

    public final Object C(String str, r2 r2Var) {
        Object objC = r2Var.CG;
        p51.j.F(objC);
        if (!r2Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/webhook-triggers");
            mVar.H("Anthropic-Beta", "ccr-triggers-2026-01-30");
            if (str == null) {
                str = null;
            }
            mVar.S("routine_trigger_id", str);
            i22.n nVarC = mVar.C();
            g51.n nVarB = g51.p.B(zn.class);
            r2Var.CJ = true;
            objC = this.B.C(nVarC, nVarB, r2Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (!(gVar instanceof d27.f)) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((zn) fVar.CG).B);
    }

    public final Object D(String str, f27 f27Var, r2 r2Var) {
        Object objC = r2Var.CG;
        p51.j.F(objC);
        if (!r2Var.CJ) {
            i22.m mVar = new i22.m(i22.bh.CJ, "v1/code/webhook-triggers/{triggerId}");
            mVar.H("Anthropic-Beta", "ccr-triggers-2026-01-30");
            mVar.N("triggerId", str);
            mVar.K(f27Var, g51.p.B(f27.class));
            i22.n nVarC = mVar.C();
            g51.n nVarB = g51.p.B(f43.class);
            r2Var.CJ = true;
            objC = this.B.C(nVarC, nVarB, r2Var);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (!(gVar instanceof d27.f)) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((f43) fVar.CG).B);
    }
}
