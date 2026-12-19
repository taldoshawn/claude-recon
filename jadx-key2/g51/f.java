package g51;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends l implements Cloneable {
    public p58.f CF;
    public p58.k CG;

    public final f H(p58.f fVar) {
        if (this.CF != null) {
            p99.d.Q("A running suspend lambda can't be started again");
            return null;
        }
        Object objClone = clone();
        objClone.getClass();
        f fVar2 = (f) objClone;
        fVar2.CF = fVar;
        fVar2.CG = fVar.getContext();
        return fVar2;
    }

    public /* bridge */ Object clone() {
        return super.clone();
    }

    @Override // p60.b
    public p58.f create(Object obj, p58.f fVar) {
        return H(fVar);
    }

    @Override // p60.b
    public final p58.f getCompletion() {
        return this.CF;
    }

    @Override // p60.d, p58.f
    public final p58.k getContext() {
        p58.k kVar = this.CG;
        kVar.getClass();
        return kVar;
    }

    @Override // p60.b
    public final p58.f create(p58.f fVar) {
        return H(fVar);
    }
}
