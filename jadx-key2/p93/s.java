package p93;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ c17.b4 CH;
    public q CJ;
    public Iterator CK;
    public int CL;
    public int CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(c17.b4 b4Var, p58.f fVar) {
        super(fVar);
        this.CH = b4Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CG |= Integer.MIN_VALUE;
        return this.CH.B(null, this);
    }
}
