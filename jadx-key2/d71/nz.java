package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nz implements p69.b {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ l4.c CG;
    public final /* synthetic */ p69.b CH;

    public /* synthetic */ nz(l4.c cVar, p69.b bVar) {
        this.CG = cVar;
        this.CH = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        boolean z = false;
        p69.b bVar = this.CH;
        l4.c cVar = this.CG;
        switch (b) {
            case 0:
                if (!((Boolean) bVar.invoke()).booleanValue() && cVar.B() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                if (cVar.B() == 1 && ((Boolean) bVar.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ nz(p69.b bVar, l4.c cVar) {
        this.CH = bVar;
        this.CG = cVar;
    }
}
