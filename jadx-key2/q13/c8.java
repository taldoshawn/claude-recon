package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class c8 extends bw {
    public static final c8 D = new c8(c9.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((p51.s) obj).CF.length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((c7) obj).G(cVar.V(this.C, i).BD());
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new c7(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new c7();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        byte[] bArr = ((p51.s) obj).CF;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.B2(this.C, i24).J(bArr[i24]);
        }
    }
}
