package f92;

import c61.bn0;
import f16.bt3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class g4 {
    public final cj B;
    public g3 C;
    public final f75.g D;
    public final String F;
    public final gf G;
    public g1 H;
    public bt3 J;
    public b58.dv M;
    public long N;
    public final e98.bn P;
    public final HashMap K = new HashMap();
    public d L = new d();
    public final AtomicReference Q = new AtomicReference(null);
    public final HashSet R = new HashSet();

    public g4(cj cjVar) {
        this.B = cjVar;
        this.D = cjVar.H.L;
        this.F = (String) cjVar.G.J;
        this.G = cjVar.J();
        this.P = new e98.bn(cjVar);
    }

    public final void B(boolean z) {
        c72.c2 c2VarJ;
        cj cjVar = this.B;
        f3 f3Var = cjVar.B8;
        b58.dv dvVar = this.M;
        if (dvVar != null) {
            d44.w wVar = (d44.w) dvVar.CF;
            if (wVar == null && f3Var.BB()) {
                D(new c72.bv(12, "network", false, "connection_lost"));
            }
            if (wVar == null || (c2VarJ = wVar.J(cjVar.K(), z, f3Var.B5(), f3Var.BB(), false)) == null) {
                return;
            }
            D(c2VarJ);
        }
    }

    public final void C() {
        g2 g2Var = (g2) this.Q.getAndSet(null);
        if (g2Var == null) {
            return;
        }
        h4 h4VarBT = this.G.BT();
        if (h4VarBT == null || !h4VarBT.G) {
            h4VarBT = null;
        }
        String str = g2Var.B;
        int i = h4VarBT != null ? 4 : 6;
        long jH = H() - g2Var.C;
        bn0 bn0Var = h4VarBT != null ? h4VarBT.R : null;
        String str2 = this.F;
        this.D.C(new c70.gh(i, jH, null, str2, str), c72.h.WORKSPACE_UPGRADE, f75.b1.B(i, bn0Var, null), jH, str2);
    }

    public final void D(c72.c2 c2Var) {
        b58.dv dvVar = this.M;
        if (dvVar == null) {
            return;
        }
        this.M = null;
        this.B.B(new b6(dvVar, c2Var, (byte) 9));
    }

    public final c70.gf F(g1 g1Var, c70.gg ggVar, String str) {
        f88.f1 f1VarM = this.G.M();
        Boolean boolValueOf = f1VarM != null ? Boolean.valueOf(f1VarM.B) : null;
        Long l = (Long) g1Var.G;
        long j = g1Var.C;
        Long lValueOf = l != null ? Long.valueOf(H() - l.longValue()) : null;
        int i = g1Var.B;
        boolean zG = G();
        Long l52 = (Long) g1Var.F;
        return new c70.gf(this.F, boolValueOf, ggVar, lValueOf, i, zG, str, l52 != null ? Long.valueOf(l52.longValue() - j) : null, Boolean.valueOf(g1Var.D), Long.valueOf(H() - j));
    }

    public final boolean G() {
        gf gfVar = this.G;
        return q33.k.BB(q33.k.B6(gfVar)) || gfVar.J().D();
    }

    public final long H() {
        return ((Number) this.B.H.D.invoke()).longValue();
    }

    public final void J(long j, c72.c2 c2Var) {
        b58.dv dvVar = this.M;
        if (dvVar != null) {
            d44.w wVar = (d44.w) dvVar.CF;
            if (wVar != null && c2Var != null && !c2Var.equals(m.D)) {
                c72.c2 c2VarF = wVar.F(c2Var);
                if (c2VarF != null) {
                    D(c2VarF);
                    return;
                }
                return;
            }
            if (dvVar.CJ == j) {
                if (wVar != null) {
                    c2Var = null;
                }
                D(c2Var);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    public final void K(int i, dl dlVar) {
        boolean z;
        Throwable th;
        g1 g1Var = this.H;
        Long l = null;
        if (g1Var != null && (l = (Long) g1Var.F) == null) {
            l = (Long) g1Var.G;
        }
        if (l != null && dlVar != null && (th = dlVar.R) != null) {
            z = g59.q.M(th);
        }
        int iX = d2.fn.X(i);
        c70.gg ggVar = c70.gg.DELETED;
        c70.gg ggVar2 = c70.gg.RECEIVE_TIMEOUT;
        c70.gg ggVar3 = ggVar;
        switch (iX) {
            case 1:
                ggVar3 = c70.gg.CLOSED;
                break;
            case 2:
            case 3:
                ggVar3 = c70.gg.ENDED_CLEAN;
                break;
            case 4:
                if (!z) {
                    ggVar3 = c70.gg.DROPPED;
                } else {
                    ggVar3 = ggVar2;
                }
                break;
            case 5:
                ggVar3 = c70.gg.DORMANT;
                break;
            case 6:
                ggVar3 = c70.gg.TERMINAL;
                break;
            case 7:
                break;
            default:
                ggVar3 = ggVar2;
                break;
        }
        g1 g1Var2 = this.H;
        if (g1Var2 != null) {
            String strL = dlVar != null ? m.L(dlVar) : null;
            if (ggVar3 == ggVar || ggVar3 == ggVar2) {
                strL = null;
            }
            L(F(g1Var2, ggVar3, strL));
        }
        gf gfVar = this.G;
        if (i != 2) {
            f60.b1.C(gfVar, "hub stream disconnected", g04.b.BC("end", g04.b.B1(ggVar3)), new g59.b2("clean", Boolean.valueOf(i == 4)));
        } else if (this.H != null) {
            f60.b1.C(gfVar, "hub stream closed", new g59.b2("in_sight", Boolean.valueOf(this.B.B8.CH.L())));
        }
        this.H = null;
        if (i == 6 || i == 7) {
            String strL2 = dlVar != null ? m.L(dlVar) : null;
            f60.b1.C(gfVar, "hub stream ended on a terminal error", g04.b.BC("code", strL2 != null ? new g59.m(strL2) : null));
        }
        int iX2 = d2.fn.X(i);
        if (iX2 != 1) {
            if (iX2 == 3) {
                return;
            }
            if (iX2 != 5 && iX2 != 6 && iX2 != 7) {
                if (this.J == null && (gfVar.B.CP() instanceof f60.fr)) {
                    this.J = new bt3(H(), G());
                    return;
                }
                return;
            }
        }
        this.J = null;
    }

    public final void L(c70.p pVar) {
        this.B.B(new b6(this, pVar, (byte) 8));
    }
}
