package f89;

import i88.ck;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends p60.d {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public int CH;
    public /* synthetic */ Object CJ;
    public boolean CK;
    public Object CL;
    public Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, p58.f fVar, byte b) {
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
                return ((m) obj2).W(null, false, null, this);
            default:
                this.CJ = obj;
                return ((ck) obj2).P(null, false, this);
        }
    }
}
