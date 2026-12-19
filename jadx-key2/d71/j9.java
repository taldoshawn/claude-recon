package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class j9 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.c7 CG;
    public final /* synthetic */ d69.bp CH;
    public final /* synthetic */ d69.g1 CJ;

    public /* synthetic */ j9(d69.c7 c7Var, d69.bp bpVar, d69.g1 g1Var, byte b) {
        this.CF = b;
        this.CG = c7Var;
        this.CH = bpVar;
        this.CJ = g1Var;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d69.g1 g1Var = this.CJ;
        d69.bp bpVar = this.CH;
        d69.c7 c7Var = this.CG;
        switch (b) {
            case 0:
                String str = ((d69.gj) obj).B;
                d69.dp dpVar = (d69.dp) obj2;
                if (!jb.H(c7Var, bpVar)) {
                    g1Var.BP(str, dpVar);
                }
                break;
            default:
                String str2 = ((d69.gj) obj).B;
                d69.dp dpVar2 = (d69.dp) obj2;
                if (!jb.H(c7Var, bpVar)) {
                    g1Var.BP(str2, dpVar2);
                }
                break;
        }
        return b2Var;
    }
}
