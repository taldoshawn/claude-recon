package j10;

import j18.dz8;
import j18.f26;
import j18.zm;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class qr implements qp {
    public final i22.k B;
    public final nl C;

    public qr(i22.k kVar, nl nlVar) {
        this.B = kVar;
        this.C = nlVar;
    }

    public final Object C(String str, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CK, "v1/code/triggers/{triggerId}");
        mVar.H("Anthropic-Beta", "ccr-triggers-2026-01-30");
        mVar.N("triggerId", str);
        return this.B.C(mVar.C(), q13.cm.C, fVar);
    }

    public final Object D(String str, qq qqVar) {
        Object objC = qqVar.CG;
        p51.j.F(objC);
        if (!qqVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/triggers/{triggerId}");
            mVar.H("Anthropic-Beta", "ccr-triggers-2026-01-30");
            mVar.N("triggerId", str);
            i22.n nVarC = mVar.C();
            g51.n nVarB = g51.p.B(dz8.class);
            qqVar.CJ = true;
            objC = this.B.C(nVarC, nVarB, qqVar);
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
        return new d27.f(fVar.CF, ((dz8) fVar.CG).B);
    }

    public final Object F(String str, p58.f fVar) {
        return D(str, new qq(this, fVar, (byte) 0));
    }

    public final Object G(int i, int i24, List list, boolean z, boolean z8, String str, String str2, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/triggers");
        mVar.H("Anthropic-Beta", "ccr-triggers-2026-01-30");
        mVar.P(new Integer(i), "limit");
        mVar.P(new Integer(i24), "offset");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mVar.S("exclude_tags", (String) it.next());
            }
        }
        if (z) {
            mVar.R("exclude_session_bound_one_shots", Boolean.TRUE);
        }
        if (z8) {
            mVar.R("exclude_completed_run_once", Boolean.TRUE);
        }
        if (str != null) {
            mVar.S("persistent_session_id", new k32.f5(str).B);
        }
        if (str2 != null) {
            mVar.S("hearth_channel_id", new k32.f2(str2).B);
        }
        return this.B.C(mVar.C(), g51.p.B(zm.class), fVar);
    }

    public final Object H(String str, f26 f26Var, qq qqVar) {
        Object objC = qqVar.CG;
        p51.j.F(objC);
        if (!qqVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/triggers/{triggerId}");
            mVar.H("Anthropic-Beta", "ccr-triggers-2026-01-30");
            mVar.N("triggerId", str);
            i93.m.C5(mVar);
            mVar.K(f26Var, g51.p.B(f26.class));
            i22.n nVarC = mVar.C();
            g51.n nVarB = g51.p.B(dz8.class);
            qqVar.CJ = true;
            objC = this.B.C(nVarC, nVarB, qqVar);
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
        return new d27.f(fVar.CF, ((dz8) fVar.CG).B);
    }
}
