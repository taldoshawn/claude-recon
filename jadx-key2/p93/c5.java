package p93;

import d54.lp;

/* JADX INFO: loaded from: classes.dex */
public final class c5 extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ lp CH;
    public q CJ;
    public p70.b7 CK;
    public int CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(lp lpVar, p58.f fVar) {
        super(fVar);
        this.CH = lpVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CG |= Integer.MIN_VALUE;
        return this.CH.B(null, this);
    }
}
