package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class fw extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ q CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fw(q qVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = qVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        q qVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (qVar.W(new c67.bg(qVar, this, (byte) 7)) == bVar) {
                        return bVar;
                    }
                }
                return p51.b2.B;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cg cgVarBX = h9.j.BX(new d68.fx(qVar, (byte) 9));
                d27.t tVar = new d27.t((byte) 18, 2, null);
                this.CJ = true;
                Object objB7 = p93.v.B7(cgVarBX, tVar, this);
                return objB7 == bVar ? bVar : objB7;
        }
    }
}
