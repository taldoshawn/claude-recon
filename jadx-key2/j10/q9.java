package j10;

import j18.d09;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class q9 extends p60.d {
    public String CF;
    public Iterator CG;
    public d09 CH;
    public String CJ;
    public int CK;
    public long CL;
    public /* synthetic */ Object CM;
    public final /* synthetic */ qb CN;
    public byte CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(qb qbVar, p58.f fVar) {
        super(fVar);
        this.CN = qbVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CM = obj;
        return this.CN.B(null, null, this);
    }
}
