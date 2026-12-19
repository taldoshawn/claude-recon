package p93;

import d68.h7;

/* JADX INFO: loaded from: classes5.dex */
public final class cv extends p60.d {
    public /* synthetic */ Object CF;
    public final /* synthetic */ h7 CG;
    public int CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv(h7 h7Var, p58.f fVar) {
        super(fVar);
        this.CG = h7Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CH |= Integer.MIN_VALUE;
        return this.CG.B(0, this);
    }
}
