package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class nq implements l07.h {
    public final h9.cj B = h9.j.BH(null);

    @Override // l07.h
    public final void C(l07.g gVar) {
        h9.cj cjVar = this.B;
        if (((l07.g) cjVar.getValue()) == gVar) {
            cjVar.setValue(null);
        }
    }

    @Override // l07.h
    public final void D(l07.g gVar) {
        this.B.setValue(gVar);
    }
}
