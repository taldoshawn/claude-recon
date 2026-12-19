package com.anthropic.claude.app;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends g51.f implements p69.g {
    public boolean CH;
    public final /* synthetic */ h29.b7 CJ;
    public final /* synthetic */ String CK;
    public final /* synthetic */ p69.g CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(h29.b7 b7Var, String str, p69.g gVar) {
        super(1, null);
        this.CJ = b7Var;
        this.CK = str;
        this.CL = gVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (this.CH) {
            return obj;
        }
        p69.g gVar = this.CL;
        h29.b7 b7Var = this.CJ;
        b7.j jVar = new b7.j(gVar, b7Var, (byte) 8);
        this.CH = true;
        b7Var.getClass();
        Object objB7 = b7Var.B7(this.CK, jVar, new f66.b(b7Var, this, (byte) 15));
        p59.b bVar = p59.b.CF;
        return objB7 == bVar ? bVar : objB7;
    }
}
