package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class fm {
    public long B;
    public long C;
    public long D;
    public long F;
    public final Object G;

    public fm(long j, long j30, long j60, long[] jArr) {
        this.B = j;
        this.C = j30;
        this.D = j60;
        this.G = jArr;
        this.F = 0L;
    }

    public long B() {
        return this.C;
    }

    public long[] C() {
        return (long[]) this.G;
    }

    public long D() {
        return this.D;
    }

    public long F() {
        return this.B;
    }

    public fm(int i) {
        this.G = new int[i][];
    }
}
