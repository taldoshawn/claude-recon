package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class k4 extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ c68.b1 CJ;
    public final /* synthetic */ int CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k4(c68.b1 b1Var, int i, Object obj, byte b) {
        super(1, null);
        this.CH = b;
        this.CJ = b1Var;
        this.CK = i;
        this.CL = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CL;
        int i = this.CK;
        c68.b1 b1Var = this.CJ;
        switch (b) {
            case 0:
                p51.j.F(obj);
                h9.cf cfVar = (h9.cf) obj2;
                if (cfVar.N() > 0) {
                    c68.m.H(b1Var, new c70.bx(cfVar.N(), i, (byte) 7));
                }
                break;
            default:
                p51.j.F(obj);
                c68.m.H(b1Var, new c70.c5(i, ((h2.bs) obj2).B > 1, (byte) 12));
                break;
        }
        return b2Var;
    }
}
