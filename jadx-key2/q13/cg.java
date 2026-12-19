package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class cg extends bw {
    public static final cg D = new cg(ch.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((p51.x) obj).CF.length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((cf) obj).G(cVar.V(this.C, i).M());
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new cf(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new cf();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        long[] jArr = ((p51.x) obj).CF;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.B2(this.C, i24).T(jArr[i24]);
        }
    }
}
