package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class dp extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ d64.dm CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dp(d64.dm dmVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = dmVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        d64.dm dmVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    o80.k.N();
                    return null;
                }
                this.CJ = true;
                dmVar.getClass();
                dmVar.X(new d64.dj(dmVar, this, (byte) 2));
                return bVar;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    o80.k.N();
                    return null;
                }
                this.CJ = true;
                dmVar.getClass();
                dmVar.X(new d64.dj(dmVar, this, (byte) 2));
                return bVar;
        }
    }
}
