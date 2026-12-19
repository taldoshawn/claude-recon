package j10;

import j18.cf4;

/* JADX INFO: loaded from: classes6.dex */
public final class g8 extends p60.d {
    public cf4 CF;
    public long CG;
    public int CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ g9 CK;
    public byte CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(g9 g9Var, p58.f fVar) {
        super(fVar);
        this.CK = g9Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CJ = obj;
        return this.CK.B(null, this);
    }
}
