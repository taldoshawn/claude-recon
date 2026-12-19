package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class b3 extends bw {
    public static final b3 D = new b3(b4.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((float[]) obj).length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((b2) obj).G(cVar.Q(this.C, i));
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new b2(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new b2();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        float[] fArr = (float[]) obj;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.R(this.C, i24, fArr[i24]);
        }
    }
}
