package p93;

import k73.fw;

/* JADX INFO: loaded from: classes6.dex */
public final class bx extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ fw CH;
    public Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx(fw fwVar, p58.f fVar) {
        super(fVar);
        this.CH = fwVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CG |= Integer.MIN_VALUE;
        return this.CH.emit(null, this);
    }
}
