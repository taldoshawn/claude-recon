package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class c3 extends bw {
    public static final c3 D = new c3(c4.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((short[]) obj).length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((c2) obj).G(cVar.BB(this.C, i));
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new c2(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new c2();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        short[] sArr = (short[]) obj;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.P(this.C, i24, sArr[i24]);
        }
    }
}
