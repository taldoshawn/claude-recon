package f89;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends p60.d {
    public b CF;
    public ArrayList CG;
    public b CH;
    public Integer CJ;
    public boolean CK;
    public int CL;
    public /* synthetic */ Object CM;
    public final /* synthetic */ m CN;
    public boolean CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m mVar, k kVar) {
        super(kVar);
        this.CN = mVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CM = obj;
        return this.CN.K(null, null, false, this);
    }
}
