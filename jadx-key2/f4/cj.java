package f4;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cj implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ cs CG;

    public /* synthetic */ cj(cs csVar, byte b) {
        this.CF = b;
        this.CG = csVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        cs csVar = this.CG;
        switch (b) {
            case 0:
                csVar.D(((k2.d) obj).B, g8.b5.F);
                break;
            case 1:
                l8.x xVar = (l8.x) obj;
                csVar.H(l8.m.S(xVar, false));
                xVar.B();
                break;
            default:
                l8.x xVar2 = (l8.x) obj;
                csVar.H(l8.m.S(xVar2, false));
                xVar2.B();
                break;
        }
        return b2Var;
    }
}
