package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jf implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ jj CG;

    public /* synthetic */ jf(jj jjVar, byte b) {
        this.CF = b;
        this.CG = jjVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        jj jjVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(jjVar.D());
            case 1:
                return jjVar.H.J;
            default:
                return Boolean.valueOf(jjVar.H.B.MC.C());
        }
    }
}
