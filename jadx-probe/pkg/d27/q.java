package d27;

/* JADX INFO: loaded from: classes.dex */
public final class q extends g51.c implements s {
    public final long B;
    public final double C;
    public final long D;

    public /* synthetic */ q(int i, long j, long j30) {
        this(j, 2.0d, (i & 4) != 0 ? Long.MAX_VALUE : j30);
    }

    @Override // d27.s
    public final long PQ(int i) {
        double d = this.B;
        for (int i24 = 0; i24 < i; i24++) {
            d *= this.C;
        }
        long j = (long) d;
        long j30 = this.D;
        return j > j30 ? j30 : j;
    }

    public q(long j, double d, long j30) {
        this.B = j;
        this.C = d;
        this.D = j30;
    }
}
