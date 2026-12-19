package d37;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g36.r CG;

    public /* synthetic */ s(g36.r rVar, byte b) {
        this.CF = b;
        this.CG = rVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        g36.r rVar = this.CG;
        switch (b) {
            case 0:
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    return Boolean.valueOf(g36.s.C(rVar));
                } finally {
                    j4.k.F(lVarB, lVarC, gVarG);
                }
            case 1:
                return Boolean.valueOf(g36.s.C(rVar));
            case 2:
                return Boolean.valueOf(g36.s.C(rVar));
            case 3:
                return ((g36.d) rVar).F();
            case 4:
                return Boolean.valueOf(g36.s.G(rVar));
            case 5:
                return Boolean.valueOf(g36.s.G(rVar));
            case 6:
                return Boolean.valueOf(g36.s.H(rVar));
            default:
                return Boolean.valueOf(g36.s.G(rVar));
        }
    }
}
