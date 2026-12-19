package j10;

import com.anthropic.claude.api.errors.ClaudeApiError$ServerError;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class dc implements f3 {
    public static final Map C;
    public final i22.k B;

    static {
        p51.k kVar = new p51.k("host_mismatch", f5.CK);
        p51.k kVar2 = new p51.k("request_superseded", f5.CN);
        p51.k kVar3 = new p51.k("request_expired", f5.CL);
        p51.k kVar4 = new p51.k("host_already_covered", f5.JZ);
        p51.k kVar5 = new p51.k("profile_shared", f5.JX);
        p51.k kVar6 = new p51.k("org_network_policy", f5.CH);
        p51.k kVar7 = new p51.k("environment_not_editable", f5.CP);
        f5 f5Var = f5.CG;
        p51.k kVar8 = new p51.k("feature_disabled", f5Var);
        p51.k kVar9 = new p51.k("compliance_restricted", f5Var);
        f5 f5Var2 = f5.CF;
        C = p52.bk.BC(kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7, kVar8, kVar9, new p51.k("container_token", f5Var2), new p51.k("not_member", f5Var2));
    }

    public dc(i22.k kVar) {
        this.B = kVar;
    }

    public final Object B(String str, String str2, String str3, fc fcVar, i87.j jVar) {
        Object objC = jVar.CG;
        p51.j.F(objC);
        if (!jVar.CH) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/agent-proxy/environment-credentials/from-request");
            mVar.P = true;
            q09.d dVarSerializer = q14.b4.Companion.serializer();
            q14.b5 b5Var = new q14.b5();
            m90.jm.BG(b5Var, "session_id", str);
            m90.jm.BG(b5Var, "tool_use_id", str2);
            m90.jm.BG(b5Var, "host", str3);
            i94.bt.BC(b5Var, fcVar);
            mVar.K(b5Var.B(), dVarSerializer);
            i22.n nVarC = mVar.C();
            g51.n nVarB = g51.p.B(db.class);
            jVar.CH = true;
            objC = this.B.C(nVarC, nVarB, jVar);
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
        if (gVar instanceof d27.f) {
            db dbVar = (db) ((d27.f) gVar).CG;
            db.b bVar2 = dbVar.B;
            return ((bVar2 != null ? bVar2.B : null) != null || p70.q.H(dbVar.C, Boolean.TRUE)) ? f7.CH : new f4(false);
        }
        d27.d dVar = (d27.d) gVar;
        f5 f5Var = null;
        if (dVar instanceof d27.b) {
            d27.b bVar3 = (d27.b) dVar;
            int i = bVar3.CF;
            com.anthropic.claude.api.errors.b bVar4 = bVar3.CG;
            if (400 <= i && i < 500 && !c98.n.H(bVar4) && !(bVar4 instanceof ClaudeApiError$ServerError) && !c98.n.K(bVar4)) {
                String strR = bVar4.R();
                Map map = C;
                f5 f5Var2 = (f5) map.get(strR);
                if (f5Var2 != null) {
                    f5Var = f5Var2;
                } else {
                    f5 f5Var3 = (f5) map.get(bVar4.W());
                    if (f5Var3 != null) {
                        f5Var = f5Var3;
                    } else if (i != 400) {
                        if (i == 409 || i == 403) {
                            f5Var = f5.K0;
                        } else if (i == 404) {
                            f5Var = d27.n.T(dVar, "request_past_scan_limit") ? f5.CM : f5.CK;
                        }
                    } else if (strR != null && p79.b5.C5(strR, "host_", false)) {
                        f5Var = f5.CJ;
                    }
                }
            }
        }
        if (f5Var != null) {
            return new f6(f5Var);
        }
        boolean z = false;
        if (gVar instanceof d27.b) {
            d27.b bVar5 = (d27.b) gVar;
            if (bVar5.CF == 400 && !c98.n.H(bVar5.CG)) {
                z = true;
            }
        }
        return new f4(z);
    }
}
