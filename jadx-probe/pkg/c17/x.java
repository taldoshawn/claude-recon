package c17;

import b05.dg;
import d2.fn;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public final String B;
    public final c08.bc_ C;
    public final c08.h D;
    public final long F;
    public final long G;
    public final long H;
    public final c08.d J;
    public final int K;
    public final int L;
    public final long M;
    public final long N;
    public final int P;
    public final int Q;
    public final long R;
    public final int S;
    public final List T;
    public final String V;
    public final List W;

    public x(String str, c08.bc_ bc_Var, c08.h hVar, long j, long j30, long j60, c08.d dVar, int i, int i24, long j68, long j90, int i39, int i100, long j100, int i101, List list, String str2, List list2) {
        this.B = str;
        this.C = bc_Var;
        this.D = hVar;
        this.F = j;
        this.G = j30;
        this.H = j60;
        this.J = dVar;
        this.K = i;
        this.L = i24;
        this.M = j68;
        this.N = j90;
        this.P = i39;
        this.Q = i100;
        this.R = j100;
        this.S = i101;
        this.T = list;
        this.V = str2;
        this.W = list2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    public final c08.bd B() {
        boolean z;
        List list = this.W;
        c08.h hVar = !list.isEmpty() ? (c08.h) list.get(0) : c08.h.C;
        UUID uuidFromString = UUID.fromString(this.B);
        uuidFromString.getClass();
        HashSet hashSet = new HashSet(this.T);
        long j = this.G;
        c08.bb bbVar = j != 0 ? new c08.bb(j, this.H) : null;
        c08.bc_ bc_Var = this.C;
        int i = this.K;
        long j30 = this.F;
        c08.bc_ bc_Var2 = c08.bc_.CF;
        long jN = Long.MAX_VALUE;
        if (bc_Var == bc_Var2) {
            String str = z.B5;
            if (bc_Var == bc_Var2) {
                z = i > 0;
            }
            jN = b0.c.N(z, i, this.L, this.M, this.N, this.P, j != 0, j30, this.H, j, this.R);
        }
        return new c08.bd(uuidFromString, bc_Var, hashSet, this.D, hVar, i, this.Q, this.J, j30, bbVar, jN, this.S, this.V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return p70.q.H(this.B, xVar.B) && this.C == xVar.C && p70.q.H(this.D, xVar.D) && this.F == xVar.F && this.G == xVar.G && this.H == xVar.H && this.J.equals(xVar.J) && this.K == xVar.K && this.L == xVar.L && this.M == xVar.M && this.N == xVar.N && this.P == xVar.P && this.Q == xVar.Q && this.R == xVar.R && this.S == xVar.S && this.T.equals(xVar.T) && p70.q.H(this.V, xVar.V) && this.W.equals(xVar.W);
    }

    public final int hashCode() {
        return this.W.hashCode() + e8.l.F(e8.l.G(c68.p.B1(this.S, fn.H(c68.p.B1(this.Q, c68.p.B1(this.P, fn.H(fn.H(c68.p.L(this.L, c68.p.B1(this.K, (this.J.hashCode() + fn.H(fn.H(fn.H((this.D.hashCode() + ((this.C.hashCode() + (this.B.hashCode() * 31)) * 31)) * 31, 31, this.F), 31, this.G), 31, this.H)) * 31, 31), 31), 31, this.M), 31, this.N), 31), 31), 31, this.R), 31), 31, this.T), 31, this.V);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkInfoPojo(id=");
        sb.append(this.B);
        sb.append(", state=");
        sb.append(this.C);
        sb.append(", output=");
        sb.append(this.D);
        sb.append(", initialDelay=");
        sb.append(this.F);
        c68.p.X(sb, ", intervalDuration=", this.G, ", flexDuration=");
        sb.append(this.H);
        sb.append(", constraints=");
        sb.append(this.J);
        sb.append(", runAttemptCount=");
        sb.append(this.K);
        sb.append(", backoffPolicy=");
        sb.append(dg.Z(this.L));
        c68.p.X(sb, ", backoffDelayDuration=", this.M, ", lastEnqueueTime=");
        sb.append(this.N);
        sb.append(", periodCount=");
        sb.append(this.P);
        sb.append(", generation=");
        sb.append(this.Q);
        sb.append(", nextScheduleTimeOverride=");
        sb.append(this.R);
        sb.append(", stopReason=");
        sb.append(this.S);
        sb.append(", tags=");
        sb.append(this.T);
        sb.append(", workerClassName=");
        sb.append(this.V);
        sb.append(", progress=");
        sb.append(this.W);
        sb.append(")");
        return sb.toString();
    }
}
