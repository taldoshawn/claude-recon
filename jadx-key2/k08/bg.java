package k08;

import f34.cx;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class bg extends p60.l implements p69.k {
    public /* synthetic */ Throwable CF;
    public final /* synthetic */ bk CG;
    public final /* synthetic */ int CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(bk bkVar, int i, p58.f fVar) {
        super(3, fVar);
        this.CG = bkVar;
        this.CH = i;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        bg bgVar = new bg(this.CG, this.CH, (p58.f) obj3);
        bgVar.CF = (Throwable) obj2;
        p51.b2 b2Var = p51.b2.B;
        bgVar.invokeSuspend(b2Var);
        return b2Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.CF;
        p51.j.F(obj);
        boolean z = th instanceof CancellationException;
        bk bkVar = this.CG;
        if (!z) {
            cx cxVar = bk.P;
            bkVar.L.setValue(z.B(bkVar.Q(), null, bkVar.Q().C() ? 3 : 5, 1));
        }
        cx cxVar2 = bk.P;
        bkVar.B3(this.CH);
        return p51.b2.B;
    }
}
