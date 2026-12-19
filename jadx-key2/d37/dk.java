package d37;

import i97.ld;

/* JADX INFO: loaded from: classes3.dex */
public final class dk extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ p69.j CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk(p69.j jVar, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        p69.j jVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p80.j jVar2 = new p80.j(dl.B);
                this.CJ = true;
                return jVar.invoke(jVar2, this) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return jVar.invoke(ld.CG, this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                Boolean bool = Boolean.FALSE;
                this.CJ = true;
                Object objInvoke = jVar.invoke(bool, this);
                return objInvoke == bVar ? bVar : objInvoke;
        }
    }
}
