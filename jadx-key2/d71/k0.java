package d71;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k65.w CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(k65.w wVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = wVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object objInvoke;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        k65.w wVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                wVar.B3 = false;
                k65.bw bwVar = wVar.B.S;
                if (bwVar == null || (objInvoke = bwVar.D.invoke(null, this)) != bVar) {
                    objInvoke = b2Var;
                }
                return objInvoke == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return wVar.C(this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cg cgVarBX = h9.j.BX(new jv(wVar, (byte) 8));
                k61.ck ckVar = new k61.ck((byte) 3, 2, null);
                this.CJ = true;
                Object objB7 = p93.v.B7(cgVarBX, ckVar, this);
                return objB7 == bVar ? bVar : objB7;
        }
    }
}
