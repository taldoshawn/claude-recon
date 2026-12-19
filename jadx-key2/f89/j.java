package f89;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p60.d {
    public List CF;
    public f90.k CG;
    public ArrayList CH;
    public ArrayList CJ;
    public boolean CK;
    public int CL;
    public /* synthetic */ Object CM;
    public final /* synthetic */ m CN;
    public boolean CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, p58.f fVar) {
        super(fVar);
        this.CN = mVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CM = obj;
        return this.CN.P(null, null, false, this);
    }
}
