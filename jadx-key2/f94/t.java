package f94;

import c84.g4;
import d98.fq;
import f88.k3;
import f88.kq;
import f88.tp;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t implements p69.g {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ bc_ CG;
    public final /* synthetic */ long CH;

    public /* synthetic */ t(long j, bc_ bc_Var) {
        this.CH = j;
        this.CG = bc_Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        Object next;
        k3 k3Var;
        byte b = this.CF;
        long j = this.CH;
        bc_ bc_Var = this.CG;
        switch (b) {
            case 0:
                g04.bf bfVar = (g04.bf) obj;
                bfVar.B();
                g04.b8.BH((g04.h) bfVar.C, kq.CH, j);
                bc_Var.CT("sse stop completed", new g59.b2("ending", "confirmed"));
                return p51.b2.B;
            default:
                d27.g gVar = (d27.g) obj;
                c72.bt btVar = null;
                if (gVar instanceof d27.d) {
                    g04.b2 b2Var = bc_Var.KN;
                    Iterator it = b2Var.N.BC().values().iterator();
                    while (true) {
                        next = null;
                        if (it.hasNext()) {
                            next = it.next();
                            Long lH = ((tp) next).H();
                            if (lH == null || lH.longValue() != j) {
                            }
                        }
                    }
                    tp tpVar = (tp) next;
                    if (tpVar != null && (k3Var = (k3) fq.H(b2Var.N.BL().B, tpVar.C)) != null) {
                        if (!k3Var.G || k3Var.H) {
                            k3Var = null;
                        }
                        if (k3Var != null) {
                            if (p70.q.H(k3Var.C(), "user_canceled")) {
                                btVar = new c72.bt("ended_as_stopped");
                            } else {
                                Set set = g4.B;
                                if (g4.B(k3Var.C())) {
                                    btVar = new c72.bt("stop_failed_reply_ended");
                                }
                            }
                        }
                    }
                }
                return btVar == null ? c72.b.N(gVar) : btVar;
        }
    }

    public /* synthetic */ t(bc_ bc_Var, long j) {
        this.CG = bc_Var;
        this.CH = j;
    }
}
