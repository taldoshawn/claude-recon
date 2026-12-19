package k08;

import d54.ss;
import k88.jn;

/* JADX INFO: loaded from: classes6.dex */
public final class bj extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public final /* synthetic */ String CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bj(String str, byte b) {
        super(2, null);
        this.CJ = b;
        this.CK = str;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z;
        switch (this.CJ) {
            case 0:
                bd bdVar = (bd) this.CH;
                p51.j.F(obj);
                if (!bdVar.G) {
                    z = bdVar.C(this.CK);
                }
                return Boolean.valueOf(z);
            case 1:
                p51.j.F(obj);
                g31.c cVar = g31.c.CG;
                String str = this.CK;
                c48.m mVar = g31.l.B;
                if (mVar != null && mVar.H(cVar)) {
                    mVar.J(cVar, "Claude", ss.N("rememberBackClaim(\"", str, "\") is outside any entry or overlay, so Back will not reach it. Call it from inside a screen."));
                }
                return p51.b2.B;
            case 2:
                t5.b bVar = (t5.b) this.CH;
                p51.j.F(obj);
                if (p70.q.H(bVar.F(k80.f.G), this.CK)) {
                    k80.f.D(bVar);
                }
                return p51.b2.B;
            default:
                t5.b bVar2 = (t5.b) this.CH;
                p51.j.F(obj);
                Integer num = (Integer) bVar2.F(jn.D);
                int iHashCode = this.CK.hashCode();
                if (num != null && num.intValue() == iHashCode) {
                    bVar2.D();
                }
                return p51.b2.B;
        }
    }
}
