package p93;

import f34.dq;

/* JADX INFO: loaded from: classes.dex */
public final class c8 extends p60.d {
    public /* synthetic */ Object CF;
    public final /* synthetic */ dq CG;
    public int CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(dq dqVar, p58.f fVar) {
        super(fVar);
        this.CG = dqVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CH |= Integer.MIN_VALUE;
        return this.CG.emit(null, this);
    }
}
