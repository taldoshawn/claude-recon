package c17;

import androidx.work.OverwritingInputMerger;
import d2.fn;
import d54.ss;
import f62.bs;

/* JADX INFO: loaded from: classes.dex */
public final class z {
    public static final String B5 = c08.b1.G("WorkSpec");
    public static final bs B6 = new bs(10);
    public final String B;
    public long B0;
    public int B1;
    public final int B2;
    public String B3;
    public final Boolean B4;
    public c08.bc_ C;
    public final String D;
    public final String F;
    public c08.h G;
    public final c08.h H;
    public long J;
    public long K;
    public long L;
    public c08.d M;
    public final int N;
    public int P;
    public long Q;
    public long R;
    public final long S;
    public final long T;
    public boolean V;
    public int W;
    public final int X;
    public final int Z;

    public /* synthetic */ z(String str, c08.bc_ bc_Var, String str2, String str3, c08.h hVar, c08.h hVar2, long j, long j30, long j60, c08.d dVar, int i, int i24, long j68, long j90, long j100, long j101, boolean z, int i39, int i100, long j102, int i101, int i102, String str4, Boolean bool, int i103) {
        this(str, (i103 & 2) != 0 ? c08.bc_.CF : bc_Var, str2, (i103 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i103 & 16) != 0 ? c08.h.C : hVar, (i103 & 32) != 0 ? c08.h.C : hVar2, (i103 & 64) != 0 ? 0L : j, (i103 & 128) != 0 ? 0L : j30, (i103 & 256) != 0 ? 0L : j60, (i103 & 512) != 0 ? c08.d.M : dVar, (i103 & 1024) != 0 ? 0 : i, (i103 & 2048) != 0 ? 1 : i24, (i103 & 4096) != 0 ? 30000L : j68, (i103 & 8192) != 0 ? -1L : j90, (i103 & 16384) != 0 ? 0L : j100, (32768 & i103) != 0 ? -1L : j101, (65536 & i103) != 0 ? false : z, (131072 & i103) != 0 ? 1 : i39, (262144 & i103) != 0 ? 0 : i100, 0, (1048576 & i103) != 0 ? Long.MAX_VALUE : j102, (2097152 & i103) != 0 ? 0 : i101, (4194304 & i103) != 0 ? -256 : i102, (8388608 & i103) != 0 ? null : str4, (16777216 & i103) != 0 ? Boolean.FALSE : bool);
    }

    public static z C(z zVar, String str, c08.bc_ bc_Var, c08.h hVar, int i, long j, int i24, int i39, long j30, int i100, int i101) {
        if ((i101 & 1) != 0) {
            str = zVar.B;
        }
        if ((i101 & 2) != 0) {
            bc_Var = zVar.C;
        }
        String str2 = (i101 & 4) != 0 ? zVar.D : "androidx.work.multiprocess.RemoteListenableDelegatingWorker";
        String str3 = zVar.F;
        if ((i101 & 16) != 0) {
            hVar = zVar.G;
        }
        c08.h hVar2 = zVar.H;
        long j60 = zVar.J;
        long j68 = zVar.K;
        long j90 = zVar.L;
        c08.d dVar = zVar.M;
        if ((i101 & 1024) != 0) {
            i = zVar.N;
        }
        int i102 = zVar.P;
        long j100 = zVar.Q;
        if ((i101 & 8192) != 0) {
            j = zVar.R;
        }
        long j101 = zVar.S;
        long j102 = zVar.T;
        boolean z = zVar.V;
        int i103 = zVar.W;
        if ((262144 & i101) != 0) {
            i24 = zVar.X;
        }
        if ((524288 & i101) != 0) {
            i39 = zVar.Z;
        }
        if ((1048576 & i101) != 0) {
            j30 = zVar.B0;
        }
        if ((2097152 & i101) != 0) {
            i100 = zVar.B1;
        }
        return new z(str, bc_Var, str2, str3, hVar, hVar2, j60, j68, j90, dVar, i, i102, j100, j, j101, j102, z, i103, i24, i39, j30, i100, zVar.B2, zVar.B3, zVar.B4);
    }

    public final long B() {
        boolean z = false;
        if (this.C == c08.bc_.CF && this.N > 0) {
            z = true;
        }
        return b0.c.N(z, this.N, this.P, this.Q, this.R, this.X, D(), this.J, this.L, this.K, this.B0);
    }

    public final boolean D() {
        return this.K != 0;
    }

    public final void F(long j, long j30) {
        String str = B5;
        if (j < 900000) {
            c08.b1.D().H(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        this.K = j >= 900000 ? j : 900000L;
        if (j30 < 300000) {
            c08.b1.D().H(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j30 > this.K) {
            c08.b1.D().H(str, "Flex duration greater than interval duration; Changed to " + j);
        }
        this.L = p76.v.M(j30, 300000L, this.K);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return p70.q.H(this.B, zVar.B) && this.C == zVar.C && p70.q.H(this.D, zVar.D) && p70.q.H(this.F, zVar.F) && p70.q.H(this.G, zVar.G) && p70.q.H(this.H, zVar.H) && this.J == zVar.J && this.K == zVar.K && this.L == zVar.L && p70.q.H(this.M, zVar.M) && this.N == zVar.N && this.P == zVar.P && this.Q == zVar.Q && this.R == zVar.R && this.S == zVar.S && this.T == zVar.T && this.V == zVar.V && this.W == zVar.W && this.X == zVar.X && this.Z == zVar.Z && this.B0 == zVar.B0 && this.B1 == zVar.B1 && this.B2 == zVar.B2 && p70.q.H(this.B3, zVar.B3) && p70.q.H(this.B4, zVar.B4);
    }

    public final int hashCode() {
        int iB1 = c68.p.B1(this.B2, c68.p.B1(this.B1, fn.H(c68.p.B1(this.Z, c68.p.B1(this.X, c68.p.L(this.W, fn.J(fn.H(fn.H(fn.H(fn.H(c68.p.L(this.P, c68.p.B1(this.N, (fn.H(fn.H(fn.H((((e8.l.F(e8.l.F(((this.B.hashCode() * 31) + this.C.hashCode()) * 31, 31, this.D), 31, this.F) + this.G.hashCode()) * 31) + this.H.hashCode()) * 31, 31, this.J), 31, this.K), 31, this.L) + this.M.hashCode()) * 31, 31), 31), 31, this.Q), 31, this.R), 31, this.S), 31, this.T), 31, this.V), 31), 31), 31), 31, this.B0), 31), 31);
        String str = this.B3;
        int iHashCode = (iB1 + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool = this.B4;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return ss.N("{WorkSpec: ", this.B, "}");
    }

    public z(String str, c08.bc_ bc_Var, String str2, String str3, c08.h hVar, c08.h hVar2, long j, long j30, long j60, c08.d dVar, int i, int i24, long j68, long j90, long j100, long j101, boolean z, int i39, int i100, int i101, long j102, int i102, int i103, String str4, Boolean bool) {
        this.B = str;
        this.C = bc_Var;
        this.D = str2;
        this.F = str3;
        this.G = hVar;
        this.H = hVar2;
        this.J = j;
        this.K = j30;
        this.L = j60;
        this.M = dVar;
        this.N = i;
        this.P = i24;
        this.Q = j68;
        this.R = j90;
        this.S = j100;
        this.T = j101;
        this.V = z;
        this.W = i39;
        this.X = i100;
        this.Z = i101;
        this.B0 = j102;
        this.B1 = i102;
        this.B2 = i103;
        this.B3 = str4;
        this.B4 = bool;
    }
}
