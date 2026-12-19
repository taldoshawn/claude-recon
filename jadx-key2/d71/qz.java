package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qz implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ r5 CG;

    public /* synthetic */ qz(r5 r5Var, byte b) {
        this.CF = b;
        this.CG = r5Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        r5 r5Var = this.CG;
        boolean z = false;
        switch (b) {
            case 0:
                r5Var.H.put("below the page", (m1.bh) obj);
                r5Var.H();
                return b2Var;
            case 1:
                r5Var.F = (m1.bh) obj;
                r5Var.H();
                return b2Var;
            case 2:
                r5Var.G = (m1.bh) obj;
                r5Var.H();
                return b2Var;
            case 3:
                k2.d dVar = (k2.d) obj;
                k2.f fVar = (k2.f) r5Var.J.getValue();
                if (fVar != null && !fVar.B(dVar.B)) {
                }
                return Boolean.valueOf(!z);
            default:
                k2.d dVar2 = (k2.d) obj;
                k2.f fVarG = r5Var.G((m1.bh) r5Var.H.get("below the page"));
                if (fVarG != null && !fVarG.B(dVar2.B)) {
                }
                return Boolean.valueOf(!z);
        }
        z = true;
        return Boolean.valueOf(!z);
    }
}
