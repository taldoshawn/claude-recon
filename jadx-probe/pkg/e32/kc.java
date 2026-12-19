package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kc implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k53.f CG;

    public /* synthetic */ kc(k53.f fVar, byte b) {
        this.CF = b;
        this.CG = fVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        k53.f fVar = this.CG;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) fVar.Q.getValue()).booleanValue();
                boolean z = !zBooleanValue;
                if (!zBooleanValue) {
                    fVar.B();
                }
                return Boolean.valueOf(z);
            default:
                return Boolean.valueOf(((String) fVar.P.getValue()) != null);
        }
    }
}
