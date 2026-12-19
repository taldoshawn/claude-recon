package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class d3 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ d4 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d3(d4 d4Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = d4Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        d4 d4Var = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                i22.k kVar = d4Var.B;
                i22.m mVar = new i22.m(i22.bh.CK, "v1/code/chrome-use");
                mVar.R = true;
                i22.n nVarC = mVar.C();
                q09.d dVarSerializer = q14.b4.Companion.serializer();
                this.CJ = true;
                Object objC = kVar.C(nVarC, dVarSerializer, this);
                return objC == bVar ? bVar : objC;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                i22.k kVar2 = d4Var.B;
                i22.m mVar2 = new i22.m(i22.bh.CF, "v1/code/chrome-use");
                mVar2.R = true;
                i22.n nVarC2 = mVar2.C();
                g51.n nVarB = g51.p.B(d6.class);
                this.CJ = true;
                Object objC2 = kVar2.C(nVarC2, nVarB, this);
                return objC2 == bVar ? bVar : objC2;
        }
    }
}
