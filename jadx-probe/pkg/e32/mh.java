package e32;

/* JADX INFO: loaded from: classes.dex */
public final class mh implements e81.gm {
    public final e38.cv B;

    public mh(e38.cv cvVar) {
        this.B = cvVar;
    }

    @Override // e81.gm
    public final Object B(p58.f fVar) {
        return this.B.B(fVar);
    }

    @Override // e81.gm
    public final Object C(String str, p58.f fVar) {
        Object objJ = this.B.J(str, fVar);
        return objJ == p59.b.CF ? objJ : p51.b2.B;
    }

    @Override // e81.gm
    public final void F(String str) {
        this.B.K(str);
    }
}
