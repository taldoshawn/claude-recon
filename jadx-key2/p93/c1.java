package p93;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends p60.l implements p69.j {
    public /* synthetic */ int CF;

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        c1 c1Var = new c1(2, fVar);
        c1Var.CF = ((Number) obj).intValue();
        return c1Var;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        return ((c1) create(Integer.valueOf(((Number) obj).intValue()), (p58.f) obj2)).invokeSuspend(p51.b2.B);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        int i = this.CF;
        p51.j.F(obj);
        return Boolean.valueOf(i > 0);
    }
}
