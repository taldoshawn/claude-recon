package p93;

import d98.fq;

/* JADX INFO: loaded from: classes2.dex */
public final class cx implements cr {
    public final long B;
    public final long C;

    public cx(long j, long j30) {
        this.B = j;
        this.C = j30;
        if (j < 0) {
            p99.d.B5(fq.K(j, "stopTimeout(", " ms) cannot be negative"));
            throw null;
        }
        if (j30 >= 0) {
            return;
        }
        p99.d.B5(fq.K(j30, "replayExpiration(", " ms) cannot be negative"));
        throw null;
    }

    @Override // p93.cr
    public final p B(cz czVar) {
        return v.B0(new b5(br.D(czVar, new cw(this, null)), new b76.bs((byte) 2, 2, null), (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cx)) {
            return false;
        }
        cx cxVar = (cx) obj;
        return this.B == cxVar.B && this.C == cxVar.C;
    }

    public final int hashCode() {
        return (Long.hashCode(this.B) * 31) + Long.hashCode(this.C);
    }

    public final String toString() {
        p53.d dVar = new p53.d(2);
        long j = this.B;
        if (j > 0) {
            dVar.add("stopTimeout=" + j + "ms");
        }
        long j30 = this.C;
        if (j30 < Long.MAX_VALUE) {
            dVar.add("replayExpiration=" + j30 + "ms");
        }
        return q68.c.F(new StringBuilder("SharingStarted.WhileSubscribed("), p52.b2.C9(p52.v.J(dVar), null, null, null, null, 63), ')');
    }
}
