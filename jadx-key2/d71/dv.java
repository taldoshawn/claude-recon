package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class dv extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ d69.fq CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dv(boolean z, d69.fq fqVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = z;
        this.CK = fqVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        d64.df dfVarK;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        d69.fq fqVar = this.CK;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ && (dfVarK = fqVar.K()) != null) {
                    fqVar.P(dfVarK);
                }
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    d64.df dfVarK2 = fqVar.K();
                    if (dfVarK2 != null) {
                        fqVar.P(dfVarK2);
                    }
                    fqVar.P(fqVar.J());
                }
                return b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    o80.k.N();
                    return null;
                }
                d64.dm dmVar = fqVar.B1;
                this.CJ = true;
                dmVar.getClass();
                dmVar.X(new d64.dj(dmVar, this, (byte) 2));
                return p59.b.CF;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv(d69.fq fqVar) {
        super(2, null);
        this.CH = (byte) 2;
        this.CK = fqVar;
    }
}
