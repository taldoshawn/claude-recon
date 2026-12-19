package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class cb extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 1;
    public boolean CJ;
    public final /* synthetic */ cj CK;
    public final /* synthetic */ p69.g CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(cj cjVar, p69.g gVar) {
        super(2, null);
        this.CK = cjVar;
        this.CL = gVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p69.g gVar = this.CL;
        cj cjVar = this.CK;
        Object obj2 = p59.b.CF;
        switch (b) {
            case 0:
                j81.r rVar = cjVar.D;
                try {
                    if (!this.CJ) {
                        p51.j.F(obj);
                        this.CJ = true;
                        obj = gVar.invoke(this);
                        if (obj != obj2) {
                        }
                        return obj2;
                    }
                    p51.j.F(obj);
                    obj2 = (cs) obj;
                    rVar.C(true);
                    return obj2;
                } catch (Throwable th) {
                    rVar.C(true);
                    throw th;
                }
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.d1 d1Var = cjVar.H;
                e86.cp cpVar = new e86.cp(gVar, (byte) 8);
                this.CJ = true;
                Object objB7 = p93.v.B7(d1Var, cpVar, this);
                return objB7 == obj2 ? obj2 : objB7;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(p69.g gVar, cj cjVar) {
        super(2, null);
        this.CL = gVar;
        this.CK = cjVar;
    }
}
