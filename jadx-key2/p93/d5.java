package p93;

/* JADX INFO: loaded from: classes6.dex */
public final class d5 extends p60.d {
    public /* synthetic */ Object CF;
    public final /* synthetic */ d6 CG;
    public int CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(d6 d6Var, p58.f fVar) {
        super(fVar);
        this.CG = d6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CH |= Integer.MIN_VALUE;
        this.CG.B(null, this);
        return p59.b.CF;
    }
}
