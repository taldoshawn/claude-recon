package k67;

/* JADX INFO: loaded from: classes2.dex */
public final class gb implements p93.p {
    public final /* synthetic */ p93.p CF;
    public final /* synthetic */ boolean CG;

    public gb(p93.p pVar, boolean z) {
        this.CF = pVar;
        this.CG = z;
    }

    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        return J(qVar, new k47.dj(this, fVar, (byte) 18));
    }

    public final Object J(p93.q qVar, k47.dj djVar) {
        p51.j.F(djVar.CG);
        if (!djVar.CH) {
            g9 g9Var = new g9(qVar, this.CG);
            djVar.CH = true;
            Object objB = this.CF.B(g9Var, djVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
