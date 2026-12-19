package j10;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class fl implements p69.g {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ b64.q CG;
    public final /* synthetic */ fm CH;

    public /* synthetic */ fl(b64.q qVar, fm fmVar) {
        this.CG = qVar;
        this.CH = fmVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        fm fmVar = this.CH;
        b64.q qVar = this.CG;
        switch (b) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                long j = fmVar.C;
                fmVar.C = Math.max(0L, jLongValue) + j;
                long jMax = Math.max(0L, jLongValue) + fmVar.F;
                fmVar.F = jMax;
                fmVar.D = Math.max(fmVar.D, jMax);
                if ((fmVar.C >> 20) > (j >> 20)) {
                    qVar.BR(fmVar, Boolean.TRUE);
                }
                break;
            default:
                qVar.BR(fmVar, null);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ fl(fm fmVar, b64.q qVar) {
        this.CH = fmVar;
        this.CG = qVar;
    }
}
