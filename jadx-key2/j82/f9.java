package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class f9 extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ fh CK;
    public final /* synthetic */ p90.bd CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f9(fh fhVar, p90.bd bdVar, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = fhVar;
        this.CL = bdVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p90.bd bdVar = this.CL;
        fh fhVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objF = fhVar.F(bdVar, this);
                return objF == bVar ? bVar : objF;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objF2 = fhVar.F(bdVar, this);
                return objF2 == bVar ? bVar : objF2;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objF3 = fhVar.F(bdVar, this);
                return objF3 == bVar ? bVar : objF3;
        }
    }
}
