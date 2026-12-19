package p93;

import f34.dq;

/* JADX INFO: loaded from: classes.dex */
public final class bt extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ dq CH;
    public Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt(dq dqVar, p58.f fVar) {
        super(fVar);
        this.CH = dqVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CG |= Integer.MIN_VALUE;
        return this.CH.emit(null, this);
    }
}
