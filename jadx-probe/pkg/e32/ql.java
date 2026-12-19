package e32;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ql implements e81.gm {
    public final e37.bb B;

    public ql(e37.bb bbVar) {
        this.B = bbVar;
    }

    @Override // e81.gm
    public final Object B(p58.f fVar) {
        e37.bb bbVar = this.B;
        return p90.b9.BX(bbVar.C.C(), new e37.b2(bbVar, (byte) 0), fVar);
    }

    @Override // e81.gm
    public final Object C(String str, p58.f fVar) throws Throwable {
        e37.bb bbVar = this.B;
        Object objS = bbVar.S(str, new jc(bbVar, fVar, (byte) 3));
        return objS == p59.b.CF ? objS : p51.b2.B;
    }

    @Override // e81.gm
    public final void F(String str) {
        Object obj;
        AtomicReference atomicReference = this.B.Q;
        do {
            obj = atomicReference.get();
        } while (!b05.dg.W(atomicReference, obj, p52.bs.B9((Set) obj, new k32.bp(str))));
    }
}
