package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ rp CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(rp rpVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = rpVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        rp rpVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cg cgVarBX = h9.j.BX(new h(rpVar, (byte) 0));
                j jVar = new j((byte) 0, 2, null);
                this.CJ = true;
                Object objB7 = p93.v.B7(cgVarBX, jVar, this);
                return objB7 == bVar ? bVar : objB7;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    d3.g gVar = rpVar.D;
                    Float f = new Float(1.0f);
                    d3.d9 d9VarB7 = d3.h.B7(150, 0, j93.cp.R, 2);
                    this.CJ = true;
                    if (d3.g.C(gVar, f, d9VarB7, null, null, this, 12) == bVar) {
                        return bVar;
                    }
                }
                return p51.b2.B;
        }
    }
}
