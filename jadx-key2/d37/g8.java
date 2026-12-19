package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class g8 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ g21.k CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g8(g21.k kVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = kVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        g21.k kVar = this.CK;
        p59.b bVar = p59.b.CF;
        byte b44 = 2;
        byte b56 = 0;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cg cgVarBX = h9.j.BX(new g7(kVar, b56));
                cm cmVar = new cm((byte) 2, 2, null);
                this.CJ = true;
                Object objB7 = p93.v.B7(cgVarBX, cmVar, this);
                return objB7 == bVar ? bVar : objB7;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cg cgVarBX2 = h9.j.BX(new g7(kVar, b44));
                d55.t tVar = new d55.t((byte) 3, 2, null);
                this.CJ = true;
                Object objB8 = p93.v.B7(cgVarBX2, tVar, this);
                return objB8 == bVar ? bVar : objB8;
        }
    }
}
