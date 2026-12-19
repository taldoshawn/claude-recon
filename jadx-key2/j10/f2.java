package j10;

import j18.f22;
import j18.zg;

/* JADX INFO: loaded from: classes.dex */
public final class f2 {
    public final i22.k B;
    public final String C;

    public f2(i22.k kVar, String str) {
        this.B = kVar;
        this.C = str;
    }

    public final Object B(String str, String str2, i87.j jVar) {
        Object objC = jVar.CG;
        p51.j.F(objC);
        if (!jVar.CH) {
            i22.m mVar = new i22.m(i22.bh.CF, "api/organizations/{organizationId}/cowork/scheduled_tasks/{triggerId}/runs");
            i94.b.P(mVar, this.C, str);
            mVar.S("cursor", str2);
            i22.n nVarC = mVar.C();
            g51.n nVarBQ = i93.m.BQ();
            jVar.CH = true;
            objC = this.B.C(nVarC, nVarBQ, jVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((zg) fVar.CG).B38());
    }

    public final Object C(String str, f22 f22Var, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CJ, "api/organizations/{organizationId}/cowork/scheduled_tasks/{triggerId}");
        i94.b.P(mVar, this.C, str);
        i93.m.C5(mVar);
        mVar.K(f22Var, i93.b3.BQ());
        return this.B.C(mVar.C(), i93.p.C1(), fVar);
    }
}
