package k67;

/* JADX INFO: loaded from: classes6.dex */
public final class fl implements h9.dq {
    public final /* synthetic */ h9.c6 CF;
    public final /* synthetic */ h9.c6 CG;

    public fl(h9.c6 c6Var, h9.c6 c6Var2) {
        this.CF = c6Var;
        this.CG = c6Var2;
    }

    @Override // h9.dq
    public final Object getValue() {
        return Boolean.valueOf(!p70.q.H(this.CF.getValue(), this.CG.getValue()));
    }
}
