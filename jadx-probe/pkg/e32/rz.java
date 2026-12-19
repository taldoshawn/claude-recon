package e32;

/* JADX INFO: loaded from: classes6.dex */
public final class rz implements m4.cg {
    public final /* synthetic */ m4.cg B;
    public final /* synthetic */ m4.cg C;
    public final /* synthetic */ p69.b D;

    public rz(k63.d dVar, p69.b bVar) {
        this.C = dVar;
        this.D = bVar;
        this.B = dVar;
    }

    @Override // m4.cg
    public final Object B(p58.f fVar) {
        return this.B.B(fVar);
    }

    @Override // m4.cg
    public final Object C(m4.cd cdVar, p58.f fVar) {
        CharSequence charSequenceH = cdVar != null ? k38.j.H(cdVar) : null;
        if (charSequenceH != null && charSequenceH.length() != 0) {
            this.D.invoke();
        }
        Object objC = this.C.C(cdVar, fVar);
        return objC == p59.b.CF ? objC : p51.b2.B;
    }
}
