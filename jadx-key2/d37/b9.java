package d37;

import androidx.lifecycle.LifecycleDestroyedException;

/* JADX INFO: loaded from: classes5.dex */
public final class b9 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ z9.x CK;
    public final /* synthetic */ p69.b CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9(z9.x xVar, p69.b bVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = xVar;
        this.CL = bVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        z9.w wVar = z9.w.CF;
        p69.b bVar = this.CL;
        p59.b bVar2 = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p98.f fVar = p90.bm.B;
                p91.d dVar = p96.q.B.CK;
                p58.k kVar = this.CG;
                kVar.getClass();
                boolean zFD = dVar.FD(kVar);
                z9.x xVar = this.CK;
                z9.w wVar2 = z9.w.CK;
                if (!zFD) {
                    if (xVar.C() == wVar) {
                        throw new LifecycleDestroyedException(null);
                    }
                    if (xVar.C().compareTo(wVar2) >= 0) {
                        bVar.invoke();
                        return b2Var;
                    }
                }
                b8 b8Var = new b8(bVar, (byte) 0);
                this.CJ = true;
                return l58.b.BZ(xVar, wVar2, zFD, dVar, b8Var, this) == bVar2 ? bVar2 : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p98.f fVar2 = p90.bm.B;
                p91.d dVar2 = p96.q.B.CK;
                p58.k kVar2 = this.CG;
                kVar2.getClass();
                boolean zFD2 = dVar2.FD(kVar2);
                z9.x xVar2 = this.CK;
                z9.w wVar3 = z9.w.CK;
                if (!zFD2) {
                    if (xVar2.C() == wVar) {
                        throw new LifecycleDestroyedException(null);
                    }
                    if (xVar2.C().compareTo(wVar3) >= 0) {
                        bVar.invoke();
                        return b2Var;
                    }
                }
                i75.b5 b5Var = new i75.b5(bVar, (byte) 3);
                this.CJ = true;
                return l58.b.BZ(xVar2, wVar3, zFD2, dVar2, b5Var, this) == bVar2 ? bVar2 : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p98.f fVar3 = p90.bm.B;
                p91.d dVar3 = p96.q.B.CK;
                p58.k kVar3 = this.CG;
                kVar3.getClass();
                boolean zFD3 = dVar3.FD(kVar3);
                z9.x xVar3 = this.CK;
                z9.w wVar4 = z9.w.CK;
                if (!zFD3) {
                    if (xVar3.C() == wVar) {
                        throw new LifecycleDestroyedException(null);
                    }
                    if (xVar3.C().compareTo(wVar4) >= 0) {
                        bVar.invoke();
                        return b2Var;
                    }
                }
                i75.b5 b5Var2 = new i75.b5(bVar, (byte) 7);
                this.CJ = true;
                return l58.b.BZ(xVar3, wVar4, zFD3, dVar3, b5Var2, this) == bVar2 ? bVar2 : b2Var;
        }
    }
}
