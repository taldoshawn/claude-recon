package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends bw {
    public static final w D = new w(x.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((double[]) obj).length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((v) obj).G(cVar.B6(this.C, i));
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new v(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new v();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        double[] dArr = (double[]) obj;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.H(this.C, i24, dArr[i24]);
        }
    }
}
