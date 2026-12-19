package j10;

import i97.w7;

/* JADX INFO: loaded from: classes6.dex */
public final class jx extends p60.d {
    public final /* synthetic */ byte CF = 1;
    public Object CG;
    public String CH;
    public int CJ;
    public byte CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public Object CP;
    public Object JX;
    public Object JZ;
    public Object K0;
    public Object K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx(j81.mf mfVar, w7 w7Var) {
        super(w7Var);
        this.K1 = mfVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CG = obj;
                return jz.P(null, null, null, null, null, null, null, null, this);
            default:
                this.K0 = obj;
                return ((j81.mf) this.K1).H(null, this);
        }
    }

    public jx(p58.f fVar) {
        super(fVar);
    }
}
