package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends bw {
    public static final m D = new m(n.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((byte[]) obj).length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((l) obj).G(cVar.BG(this.C, i));
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new l(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new l();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.X(this.C, i24, bArr[i24]);
        }
    }
}
