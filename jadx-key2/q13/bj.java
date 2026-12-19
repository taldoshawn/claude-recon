package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class bj extends bw {
    public static final bj D = new bj(bk.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((long[]) obj).length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((bh) obj).G(cVar.B3(this.C, i));
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new bh(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new bh();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        long[] jArr = (long[]) obj;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.N(this.C, i24, jArr[i24]);
        }
    }
}
