package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class fb extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ fh CK;
    public final /* synthetic */ dm CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fb(fh fhVar, dm dmVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = fhVar;
        this.CL = dmVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        dm dmVar = this.CL;
        fh fhVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                bz bzVar = fhVar.D.F;
                String str = dmVar.D;
                this.CJ = true;
                return bzVar.K(str, new bx(bzVar, this, (byte) 3)) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                bz bzVar2 = fhVar.D.F;
                String str2 = dmVar.D;
                this.CJ = true;
                return bzVar2.J(str2, new bx(bzVar2, this, (byte) 2)) == bVar ? bVar : b2Var;
        }
    }
}
