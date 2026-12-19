package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 {
    public static final long[] G = new long[0];
    public final q11.g B;
    public final j07.c0 C;
    public long D;
    public final long[] F;

    public b0(q11.g gVar, p69.j jVar) {
        this.B = gVar;
        this.C = (j07.c0) jVar;
        int iG = gVar.G();
        if (iG <= 64) {
            this.D = iG != 64 ? (-1) << iG : 0L;
            this.F = G;
            return;
        }
        this.D = 0L;
        int i = (iG - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iG & 63) != 0) {
            jArr[i - 1] = (-1) << iG;
        }
        this.F = jArr;
    }
}
