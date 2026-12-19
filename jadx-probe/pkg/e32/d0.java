package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g3.w CG;

    public /* synthetic */ d0(g3.w wVar, byte b) {
        this.CF = b;
        this.CG = wVar;
    }

    @Override // p69.b
    public final Object invoke() {
        CharSequence charSequence;
        byte b = this.CF;
        boolean z = false;
        g3.w wVar = this.CG;
        switch (b) {
            case 0:
                return wVar.G().CH;
            case 1:
                return Boolean.valueOf(wVar.G().CH.length() == 0);
            case 2:
                if (wVar != null && (charSequence = wVar.G().CH) != null && charSequence.length() > 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                return Boolean.valueOf(wVar.G().CH.length() > 0);
            default:
                return Boolean.valueOf(p79.x.CG(wVar.G().CH, '`'));
        }
    }
}
