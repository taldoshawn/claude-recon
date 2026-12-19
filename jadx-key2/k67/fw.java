package k67;

/* JADX INFO: loaded from: classes6.dex */
public final class fw implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ fv CG;

    public /* synthetic */ fw(fv fvVar, byte b) {
        this.CF = b;
        this.CG = fvVar;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        ft ftVar = ft.CF;
        fv fvVar = this.CG;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    fvVar.H.setValue(Boolean.FALSE);
                    fvVar.G.setValue(ftVar);
                }
                break;
            default:
                ((Boolean) obj).getClass();
                if (((Boolean) fvVar.C.invoke()).booleanValue() && !((Boolean) fvVar.B.invoke()).booleanValue()) {
                    ftVar = ft.CG;
                }
                fvVar.G.setValue(ftVar);
                break;
        }
        return b2Var;
    }
}
