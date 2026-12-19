package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class dw extends g51.l implements p69.j {
    public /* synthetic */ int CF;
    public final /* synthetic */ k61.cc CG;
    public final /* synthetic */ h9.c6 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw(k61.cc ccVar, h9.c6 c6Var, p58.f fVar) {
        super(2, fVar);
        this.CG = ccVar;
        this.CH = c6Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        dw dwVar = new dw(this.CG, this.CH, fVar);
        dwVar.CF = ((g35.h) obj).B;
        return dwVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        int i = this.CF;
        p51.j.F(obj);
        this.CG.B6(((g35.b) ((g35.j) this.CH.getValue())).C(i));
        return p51.b2.B;
    }
}
