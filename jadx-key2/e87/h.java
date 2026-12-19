package e87;

import j11.cs;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends p60.d {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public boolean CH;
    public /* synthetic */ Object CJ;
    public boolean CK;
    public Object CL;
    public Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CN = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        Object obj2 = this.CN;
        switch (b) {
            case 0:
                this.CJ = obj;
                return ((j) obj2).N(null, null, false, false, this);
            default:
                this.CJ = obj;
                return ((cs) obj2).B0(false, null, null, false, null, this);
        }
    }
}
