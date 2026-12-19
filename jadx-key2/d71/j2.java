package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j2 implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ j83.h0 CH;

    public /* synthetic */ j2(j83.h0 h0Var, p69.b bVar) {
        this.CH = h0Var;
        this.CG = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        j83.h0 h0Var = this.CH;
        p69.b bVar = this.CG;
        switch (b) {
            case 0:
                d68.f fVar = bVar != null ? (d68.f) bVar.invoke() : null;
                if (!((Boolean) ((h9.cj) h0Var.CH).getValue()).booleanValue() || fVar == d68.f.WaitsOnYou) {
                    return fVar == null ? d68.f.Idle : fVar;
                }
                return d68.f.Working;
            default:
                d68.f fVar2 = (d68.f) bVar.invoke();
                if (fVar2 != null) {
                    return new p51.k(fVar2, h0Var != null ? (q14.b4) ((h9.cj) h0Var.CJ).getValue() : null);
                }
                return null;
        }
    }

    public /* synthetic */ j2(p69.b bVar, j83.h0 h0Var) {
        this.CG = bVar;
        this.CH = h0Var;
    }
}
