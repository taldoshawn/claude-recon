package j82;

import d98.lv;

/* JADX INFO: loaded from: classes6.dex */
public final class f7 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ fh CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f7(fh fhVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = fhVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        fh fhVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.d1 d1Var = fhVar.B9;
                lv lvVar = new lv((byte) 22, 2, null);
                this.CJ = true;
                Object objB7 = p93.v.B7(d1Var, lvVar, this);
                return objB7 == bVar ? bVar : objB7;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.d1 d1Var2 = fhVar.B9;
                lv lvVar2 = new lv((byte) 25, 2, null);
                this.CJ = true;
                Object objB8 = p93.v.B7(d1Var2, lvVar2, this);
                return objB8 == bVar ? bVar : objB8;
        }
    }
}
