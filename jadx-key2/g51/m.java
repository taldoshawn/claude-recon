package g51;

import d2.fn;
import m90.jk;
import p48.z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends p48.n {
    public transient q41.p CJ;

    public static final class b {
        public static void B(q41.l lVar, long j) {
            while (true) {
                long j30 = j >>> 7;
                if (j30 == 0) {
                    lVar.FJ((int) j);
                    return;
                } else {
                    lVar.FJ((((int) j) & 127) | 128);
                    j = j30;
                }
            }
        }
    }

    public static final q41.l J(p48.v vVar, int i, q41.l lVar) {
        if (lVar == null) {
            lVar = new q41.l();
        }
        long j = ((long) i) << 3;
        int iN = vVar.N();
        if (iN == 0) {
            p99.d.Q("Required value was null.");
            return null;
        }
        int iX = fn.X(iN);
        if (iX == 0) {
            b.B(lVar, j);
            b.B(lVar, vVar.X());
            return lVar;
        }
        if (iX == 1) {
            b.B(lVar, j | 1);
            lVar.FS(jk.CF(vVar.S()));
            return lVar;
        }
        if (iX == 2) {
            q41.p pVarQ = vVar.Q();
            b.B(lVar, j | 2);
            b.B(lVar, pVarQ.L());
            lVar.F0(pVarQ);
            return lVar;
        }
        if (iX != 3) {
            o80.k.X();
            return null;
        }
        b.B(lVar, j | 5);
        lVar.FR(jk.CD(vVar.R()));
        return lVar;
    }

    public final int D() {
        q41.p pVar = this.CJ;
        return (pVar != null ? pVar.hashCode() : 0) * 31;
    }

    public final boolean F(Object obj) {
        return p70.q.H(this.CJ, ((m) obj).CJ);
    }

    public final void G(q41.l lVar) {
        this.CJ = lVar != null ? lVar.DM(lVar.CG) : null;
    }

    public final void H(m mVar) {
        this.CJ = mVar != null ? mVar.CJ : null;
    }

    public final void K(z zVar) {
        q41.p pVar = this.CJ;
        if (pVar != null) {
            zVar.F(pVar);
        }
    }
}
