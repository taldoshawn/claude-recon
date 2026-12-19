package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class qj extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 0;
    public boolean CJ;
    public final /* synthetic */ String CK;
    public final /* synthetic */ h9.c6 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(boolean z, String str, h9.c6 c6Var) {
        super(2, null);
        this.CJ = z;
        this.CK = str;
        this.CL = c6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CK;
        h9.c6 c6Var = this.CL;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (!this.CJ && !p70.q.H((String) c6Var.getValue(), str)) {
                    this.CJ = true;
                    Object objC = qk.C(45, this);
                    p59.b bVar = p59.b.CF;
                    if (objC == bVar) {
                        return bVar;
                    }
                }
                c6Var.setValue(str);
                return b2Var;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    c6Var.setValue(str);
                }
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(String str, h9.c6 c6Var) {
        super(2, null);
        this.CK = str;
        this.CL = c6Var;
    }
}
