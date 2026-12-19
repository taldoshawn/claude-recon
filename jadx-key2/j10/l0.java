package j10;

import j18.bl6;
import j18.d10;
import j18.dp5;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ l6 CJ;
    public final /* synthetic */ q14.n CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(l6 l6Var, q14.n nVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = l6Var;
        this.CK = nVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        q14.n nVar = this.CK;
        l6 l6Var = this.CJ;
        switch (b) {
            case 0:
                p51.j.F(obj);
                return q15.b1.B0(l6Var.D, nVar, g51.p.B(dp5.class), null);
            default:
                p51.j.F(obj);
                return new bl6((d10) q15.b1.B0(l6Var.D, nVar, g51.p.B(d10.class), null));
        }
    }
}
