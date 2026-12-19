package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends bw {
    public static final r D = new r(s.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((char[]) obj).length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((q) obj).G(cVar.H(this.C, i));
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new q(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new q();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        char[] cArr = (char[]) obj;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.B5(this.C, i24, cArr[i24]);
        }
    }
}
