package c84;

/* JADX INFO: loaded from: classes.dex */
public final class g7 extends p60.l implements p69.l {
    public boolean CF;
    public /* synthetic */ String CG;
    public /* synthetic */ String CH;
    public /* synthetic */ boolean CJ;
    public final /* synthetic */ c CK;
    public final /* synthetic */ String CL;
    public final /* synthetic */ String CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(c cVar, String str, String str2, p58.f fVar) {
        super(4, fVar);
        this.CK = cVar;
        this.CL = str;
        this.CM = str2;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String strG = ((k32.fm) obj).G();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        String str = this.CL;
        String str2 = this.CM;
        g7 g7Var = new g7(this.CK, str, str2, (p58.f) obj4);
        g7Var.CG = strG;
        g7Var.CH = (String) obj2;
        g7Var.CJ = zBooleanValue;
        return g7Var.invokeSuspend(p51.b2.B);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        String str = this.CG;
        String str2 = this.CH;
        boolean z = this.CJ;
        p51.j.F(obj);
        if (this.CF) {
            return obj;
        }
        dn dnVar = new dn(0, p52.v.S(new c91.cg(str2)), z, str);
        this.CG = null;
        this.CH = null;
        this.CJ = z;
        this.CF = true;
        Object objK = ((f) this.CK).K(this.CL, this.CM, dnVar, this);
        p59.b bVar = p59.b.CF;
        return objK == bVar ? bVar : objK;
    }
}
