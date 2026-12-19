package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class k7 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ g36.r CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k7(g36.r rVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = rVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        g36.r rVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                rVar.getClass();
                return g36.r.D(rVar, new g09.d(rVar, this, (byte) 17)) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return g36.r.D(rVar, new g09.d(rVar, this, (byte) 17)) == bVar ? bVar : b2Var;
        }
    }
}
