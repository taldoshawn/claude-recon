package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class w {
    public long B;
    public long C;
    public long D;

    public w(long j, long j30) {
        this.B = j;
        this.C = j30;
    }

    public final long B() {
        return this.C;
    }

    public final long C() {
        return this.B;
    }

    public final long D() {
        return this.D;
    }

    public final void F(long j) {
        this.C = j;
    }

    public final void G(long j) {
        this.B = j;
    }

    public final void H(long j) {
        this.B -= j;
        this.D += j;
    }
}
