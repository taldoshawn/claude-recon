package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class bb extends bw {
    public static final bb D = new bb(bc_.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((int[]) obj).length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((b9) obj).G(cVar.X(this.C, i));
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new b9(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new b9();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        int[] iArr = (int[]) obj;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.B9(i24, iArr[i24], this.C);
        }
    }
}
