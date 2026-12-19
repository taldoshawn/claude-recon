package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class cf implements cz, f, p94.t {
    public final /* synthetic */ cz CF;
    private final p90.c7 job;

    public cf(cz czVar, p90.c7 c7Var) {
        this.CF = czVar;
        this.job = c7Var;
    }

    @Override // p93.p
    public final Object B(q qVar, p58.f fVar) {
        return this.CF.B(qVar, fVar);
    }

    @Override // p94.t
    public final p D(p58.k kVar, int i, int i24) {
        return (((i < 0 || i >= 2) && i != -2) || i24 != 2) ? v.BC(this, kVar, i, i24) : this;
    }

    @Override // p93.cz
    public final Object getValue() {
        return this.CF.getValue();
    }
}
