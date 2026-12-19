package com.anthropic.claude.app;

import h9.c6;

/* JADX INFO: loaded from: classes.dex */
public final class b2 extends g51.l implements p69.j {
    public boolean CF;
    public final /* synthetic */ p93.p CG;
    public final /* synthetic */ c6 CH;
    public final /* synthetic */ j29.c CJ;
    public final /* synthetic */ c6 CK;
    public final /* synthetic */ p69.j CL;
    public final /* synthetic */ c6 CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(p93.p pVar, c6 c6Var, j29.c cVar, c6 c6Var2, p69.j jVar, c6 c6Var3, p58.f fVar) {
        super(2, fVar);
        this.CG = pVar;
        this.CH = c6Var;
        this.CJ = cVar;
        this.CK = c6Var2;
        this.CL = jVar;
        this.CM = c6Var3;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new b2(this.CG, this.CH, this.CJ, this.CK, this.CL, this.CM, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CF) {
            b1 b1Var = new b1(this.CH, this.CJ, this.CK, this.CL, this.CM);
            this.CF = true;
            Object objB = this.CG.B(b1Var, this);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
