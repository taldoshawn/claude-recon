package d37;

/* JADX INFO: loaded from: classes.dex */
public final class kh implements k84.hl {
    public final h9.cj C;

    public kh(p93.cf cfVar, g12.b bVar) {
        int iOrdinal = ((i20.bh) cfVar.CF.getValue()).ordinal();
        this.C = h9.j.BH(iOrdinal != 0 ? (iOrdinal == 1 || iOrdinal == 2) ? k84.hk.CG : k84.hk.CH : k84.hk.CF);
        p90.b9.BF(bVar, null, 0, new c63.j((Object) cfVar, (Object) this, (p58.f) null, (byte) 5), 3);
    }

    @Override // k84.hl
    public final k84.hk F() {
        return (k84.hk) this.C.getValue();
    }
}
