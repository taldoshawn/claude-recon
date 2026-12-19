package p93;

import j84.b65;

/* JADX INFO: loaded from: classes6.dex */
public final class c7 extends p60.d {
    public p70.b7 CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ b65 CH;
    public int CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(b65 b65Var, p58.f fVar) {
        super(fVar);
        this.CH = b65Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CG = obj;
        this.CJ |= Integer.MIN_VALUE;
        return this.CH.emit(null, this);
    }
}
