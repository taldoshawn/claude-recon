package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class p4 extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ p7 CK;
    public final /* synthetic */ j19.h CL;
    public final /* synthetic */ String CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p4(p7 p7Var, j19.h hVar, String str, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = p7Var;
        this.CL = hVar;
        this.CM = str;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        i22.bh bhVar = i22.bh.CG;
        String str = this.CM;
        p59.b bVar = p59.b.CF;
        p7 p7Var = this.CK;
        j19.h hVar = this.CL;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                i22.k kVar = p7Var.B;
                i22.m mVar = new i22.m(bhVar, p7.F(hVar).concat("/end"));
                p7.B(mVar, hVar, p7.L);
                mVar.K(new nz(str), g51.p.B(nz.class));
                i22.n nVarC = mVar.C();
                q13.cm cmVar = q13.cm.C;
                this.CJ = true;
                Object objC = kVar.C(nVarC, cmVar, this);
                return objC == bVar ? bVar : objC;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                i22.k kVar2 = p7Var.B;
                i22.m mVar2 = new i22.m(bhVar, p7.F(hVar).concat("/pulse"));
                p7.B(mVar2, hVar, p7.K);
                mVar2.K(new nz(str), g51.p.B(nz.class));
                i22.n nVarC2 = mVar2.C();
                g51.n nVarB = g51.p.B(p0.class);
                this.CJ = true;
                Object objB = b1.B(kVar2, nVarC2, nVarB, this);
                return objB == bVar ? bVar : objB;
        }
    }
}
