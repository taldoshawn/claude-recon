package e32;

/* JADX INFO: loaded from: classes.dex */
public final class fw implements d3.bf {
    public final /* synthetic */ p69.g CF;
    public final /* synthetic */ h9.dq CG;
    public final /* synthetic */ h9.c6 CH;

    public fw(p69.g gVar, h9.dq dqVar, h9.c6 c6Var) {
        this.CF = gVar;
        this.CG = dqVar;
        this.CH = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002e  */
    @Override // d3.bf, d3.p
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final o98.d B(d3.db dbVar) {
        d3.ck ckVar;
        if (((Number) this.CG.getValue()).floatValue() >= 1.0f) {
            Boolean bool = (Boolean) this.CH.getValue();
            bool.booleanValue();
            if (((Boolean) this.CF.invoke(bool)).booleanValue()) {
                ckVar = g4.H;
            } else {
                ckVar = g4.J;
            }
        } else {
            ckVar = g4.H;
        }
        return ckVar.B(dbVar);
    }
}
