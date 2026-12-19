package j10;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class q3 extends p60.d {
    public String CF;
    public fq CG;
    public List CH;
    public p70.b7 CJ;
    public p70.b6 CK;
    public p70.b5 CL;
    public long CM;
    public int CN;
    public int CP;
    public int JX;
    public int JZ;
    public /* synthetic */ Object K0;
    public final /* synthetic */ q5 K1;
    public boolean K2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(q5 q5Var, p58.f fVar) {
        super(fVar);
        this.K1 = q5Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.K0 = obj;
        return this.K1.C(null, 0L, null, 0, 0, this);
    }
}
