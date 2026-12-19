package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jt implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ k65.w CH;

    public /* synthetic */ jt(boolean z, k65.w wVar, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = wVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        k65.w wVar = this.CH;
        boolean z = this.CG;
        switch (b) {
            case 0:
                boolean z8 = false;
                if (z && wVar != null && ((Boolean) wVar.BH.getValue()).booleanValue()) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            default:
                if (!z && !wVar.B2()) {
                    wVar.G();
                }
                return p51.b2.B;
        }
    }
}
