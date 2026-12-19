package e32;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kb implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k53.f CG;

    public /* synthetic */ kb(k53.f fVar, byte b) {
        this.CF = b;
        this.CG = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0050  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        String str;
        byte b = this.CF;
        k53.f fVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(((String) fVar.P.getValue()) != null);
            case 1:
                g3.w wVar = fVar.B;
                long j = wVar.G().CJ;
                if (n4.br.F(j)) {
                    return k30.b.K(wVar.G().CH, (int) (j >> 32), fVar.C);
                }
                return null;
            case 2:
                p76.n nVarC = fVar.C();
                if (nVarC != null) {
                    return fVar.B.G().CH.subSequence(nVarC.CF + 1, nVarC.CG + 1).toString();
                }
                return null;
            case 3:
                if (fVar.C() != null) {
                    z = p70.q.H(fVar.C(), (p76.n) fVar.J.getValue());
                }
                return Boolean.valueOf(z);
            default:
                return (p70.q.H(fVar.C(), (p76.n) fVar.J.getValue()) || (str = (String) fVar.P.getValue()) == null) ? p52.b9.CF : (List) fVar.D.invoke((List) fVar.H.getValue(), str);
        }
    }
}
