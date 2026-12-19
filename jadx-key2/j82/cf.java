package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class cf extends g51.f implements p69.g {
    public final /* synthetic */ byte CH = 0;
    public boolean CJ;
    public final /* synthetic */ cj CK;
    public final /* synthetic */ c9 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(c9 c9Var, cj cjVar) {
        super(1, null);
        this.CL = c9Var;
        this.CK = cjVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        c9 c9Var = this.CL;
        cj cjVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    obj = c9Var.G(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                cjVar.getClass();
                if (cj.G((cs) obj)) {
                    p90.b9.BF(cjVar.C, null, 0, new cc(c9Var, cjVar), 3);
                }
                return obj;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objC = cjVar.C(c9Var, new j47.b6(cjVar, this, (byte) 26));
                return objC == bVar ? bVar : objC;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(cj cjVar, c9 c9Var) {
        super(1, null);
        this.CK = cjVar;
        this.CL = c9Var;
    }
}
