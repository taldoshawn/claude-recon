package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class ck extends bw {
    public static final ck D = new ck(cl.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((p51.b1) obj).CF.length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((cj) obj).G(cVar.V(this.C, i).S());
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new cj(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new cj();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        short[] sArr = ((p51.b1) obj).CF;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.B2(this.C, i24).W(sArr[i24]);
        }
    }
}
