package j82;

import d09.mw;
import d09.mz;
import d09.n0;
import d09.n1;
import d09.n2;
import d09.n3;
import d09.nm;
import d09.pb;
import d09.sf;
import d09.td;
import d37.hd;
import j78.j0;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class fk {
    public static final Set J = p52.t.D9(new String[]{"not_found", "native_link_unavailable", "invalid_arguments", "rate_limited", "temporarily_unavailable", "internal_error", "unknown_tool"});
    public static final long K;
    public static final long L;
    public static final long M;
    public final h41.z B;
    public final g12.z C;
    public final j0 D;
    public final p80.z F = p80.w.B;
    public final LinkedHashMap G = new LinkedHashMap();
    public boolean H;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        K = p80.l.W(1, mVar);
        L = p80.l.W(5, mVar);
        M = p80.l.W(300, p80.m.MILLISECONDS);
    }

    public fk(h41.z zVar, g12.z zVar2, j0 j0Var) {
        this.B = zVar;
        this.C = zVar2;
        this.D = j0Var;
    }

    public final void B(fj fjVar) {
        p80.t tVarF;
        if (fjVar.R() || fjVar.S() || fjVar.P().isEmpty()) {
            return;
        }
        if (fjVar.C() || fjVar.L() < 4) {
            p90.c7 c7VarQ = fjVar.Q();
            if (c7VarQ != null) {
                c7VarQ.J(null);
            }
            p70.b6 b6Var = new p70.b6();
            b6Var.CF = fjVar.C() ? M : K;
            if (!fjVar.C() && (tVarF = fjVar.F()) != null) {
                b6Var.CF = ((p80.j) d37.b5.K(new p80.j(b6Var.CF), p80.j.B1(L, tVarF.B()))).CF;
            }
            p80.t tVarD = fjVar.D();
            if (tVarD != null) {
                b6Var.CF = ((p80.j) d37.b5.K(new p80.j(b6Var.CF), p80.j.B9(tVarD.B()))).CF;
            }
            fjVar.B4(p90.b9.BF(this.C, null, 0, new f94.b5((Object) b6Var, (Object) fjVar, (Object) fjVar.D(), (Object) this, (byte) 23), 3));
        }
    }

    public final void C(String str, String str2) {
        nm nmVarB = nm.B(str2);
        LinkedHashMap linkedHashMap = this.G;
        Object fjVar = linkedHashMap.get(nmVarB);
        if (fjVar == null) {
            fjVar = new fj(str, str2);
            linkedHashMap.put(nmVarB, fjVar);
        }
        fj fjVar2 = (fj) fjVar;
        if (fjVar2.R()) {
            return;
        }
        fjVar2.V();
        B(fjVar2);
    }

    public final Object D(fj fjVar, hd hdVar) {
        p80.t tVarD;
        int iG;
        Object objD = hdVar.CH;
        p51.j.F(objD);
        byte b = hdVar.CJ;
        p80.z zVar = this.F;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            if (!fjVar.R() && !fjVar.S() && fjVar.G() > fjVar.H() && ((tVarD = fjVar.D()) == null || !tVarD.F())) {
                if (fjVar.C()) {
                    fjVar.B1(fjVar.J() + 1);
                } else if (fjVar.L() < 5) {
                    fjVar.B3(fjVar.L() + 1);
                }
                p90.c7 c7VarQ = fjVar.Q();
                if (c7VarQ != null) {
                    c7VarQ.J(null);
                }
                fjVar.B4(null);
                fjVar.B0(true);
                fjVar.X(zVar.B());
                fjVar.W(null);
                iG = fjVar.G();
                pb pbVar = (pb) this.B.invoke();
                String strM = fjVar.M();
                String strB = fjVar.B();
                List listDT = p52.b2.DT(fjVar.P());
                td tdVar = (td) fjVar.N().invoke();
                hdVar.CK = fjVar;
                hdVar.CG = iG;
                hdVar.CJ = (byte) 1;
                objD = pbVar.D(strM, strB, listDT, iG, tdVar, hdVar);
                if (objD != bVar) {
                }
                return bVar;
            }
            return b2Var;
        }
        if (b != 1) {
            return b2Var;
        }
        iG = hdVar.CG;
        fjVar = (fj) hdVar.CK;
        n3 n3Var = (n3) objD;
        fjVar.B0(false);
        if (n3Var instanceof mz) {
            int iOrdinal = ((sf) ((mz) n3Var).B38()).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                fjVar.Z(iG);
            } else if (iOrdinal == 3) {
                fjVar.T();
            }
        } else if (n3Var instanceof n1) {
            n1 n1Var = (n1) n3Var;
            p80.j jVarB40 = n1Var.B40();
            if (jVarB40 != null) {
                fjVar.W(zVar.B().D7(jVarB40.CF));
            } else {
                fjVar.T();
                List listT = p52.v.T("native_link", "steps_refused");
                Map mapSingletonMap = Collections.singletonMap("error_code", j77.fc.BX(n1Var.B38()));
                mapSingletonMap.getClass();
                f04.dp.C8(listT, g59.z.CG, "The bank server refused report_native_link_steps, or does not have that tool, and gave no retry time. The app sends no more steps from the bank provider's screens for this link.", null, false, mapSingletonMap, null, 184);
            }
        } else if (!p70.q.H(n3Var, mw.CH) && !(n3Var instanceof n2) && !p70.q.H(n3Var, n0.CH)) {
            o80.k.X();
            return null;
        }
        if (fjVar.C() && fjVar.J() >= 2) {
            fjVar.T();
        }
        if (fjVar.R()) {
            fjVar.P().clear();
        }
        boolean zK = fjVar.K();
        fjVar.B2(false);
        if (!fjVar.R()) {
            if (zK && fjVar.D() == null) {
                hdVar.CK = null;
                hdVar.CG = iG;
                hdVar.CJ = (byte) 2;
                if (F(fjVar, hdVar) == bVar) {
                    return bVar;
                }
            } else if (zK || fjVar.G() > iG || (fjVar.C() && fjVar.G() > fjVar.H())) {
                B(fjVar);
            }
        }
        return b2Var;
    }

    public final Object F(fj fjVar, p58.f fVar) {
        return D(fjVar, new hd(this, fVar, (byte) 16));
    }
}
