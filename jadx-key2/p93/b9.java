package p93;

import d54.t5;

/* JADX INFO: loaded from: classes.dex */
public final class b9 extends p60.l implements p69.l {
    public boolean CF;
    public /* synthetic */ Throwable CG;
    public /* synthetic */ long CH;
    public final /* synthetic */ t5 CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(p69.j jVar, p58.f fVar) {
        super(4, fVar);
        this.CJ = (t5) jVar;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        b9 b9Var = new b9(this.CJ, (p58.f) obj4);
        b9Var.CG = (Throwable) obj2;
        b9Var.CH = jLongValue;
        return b9Var.invokeSuspend(p51.b2.B);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.CG;
        long j = this.CH;
        boolean z = this.CF;
        boolean z8 = false;
        if (!z) {
            p51.j.F(obj);
            if (j < Long.MAX_VALUE) {
                this.CG = null;
                this.CH = j;
                this.CF = true;
                obj = this.CJ.invoke(th, this);
                p59.b bVar = p59.b.CF;
                if (obj == bVar) {
                    return bVar;
                }
            }
            return Boolean.valueOf(z8);
        }
        if (!z) {
            p99.d.Q("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        p51.j.F(obj);
        if (((Boolean) obj).booleanValue()) {
            z8 = true;
        }
        return Boolean.valueOf(z8);
    }
}
