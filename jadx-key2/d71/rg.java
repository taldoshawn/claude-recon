package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class rg extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public /* synthetic */ d69.gh CG;
    public /* synthetic */ boolean CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CF = b;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d69.gh ghVar = (d69.gh) obj;
        Boolean bool = (Boolean) obj2;
        int i = 3;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                rg rgVar = new rg((byte) 0, i, (p58.f) obj3);
                rgVar.CG = ghVar;
                rgVar.CH = zBooleanValue;
                return rgVar.invokeSuspend(b2Var);
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                rg rgVar2 = new rg((byte) 1, i, (p58.f) obj3);
                rgVar2.CG = ghVar;
                rgVar2.CH = zBooleanValue2;
                return rgVar2.invokeSuspend(b2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z;
        switch (this.CF) {
            case 0:
                d69.gh ghVar = this.CG;
                boolean z8 = this.CH;
                p51.j.F(obj);
                if (ghVar == d69.gh.CF) {
                    z = z8;
                }
                return Boolean.valueOf(z);
            default:
                d69.gh ghVar2 = this.CG;
                boolean z10 = this.CH;
                p51.j.F(obj);
                return z10 ? (d69.gh) p55.c.H(ghVar2, d69.gh.CG) : ghVar2;
        }
    }
}
