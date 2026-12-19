package g5;

import com.anthropic.claude.networking.sse.SseStreamException;
import e0.dw;

/* JADX INFO: loaded from: classes2.dex */
public final class b9 extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ long CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9(Object obj, Object obj2, p58.f fVar, byte b) {
        super(3, fVar);
        this.CF = b;
        this.CK = obj;
        this.CL = obj2;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.CL;
        Object obj5 = this.CK;
        switch (b) {
            case 0:
                long j = ((k2.d) obj2).B;
                b9 b9Var = new b9((e2.s) obj5, (b7) obj4, (p58.f) obj3, (byte) 0);
                b9Var.CJ = (dw) obj;
                b9Var.CH = j;
                return b9Var.invokeSuspend(b2Var);
            default:
                long j30 = ((p80.j) obj).CF;
                b9 b9Var2 = new b9((g36.r) obj5, (p70.b2) obj4, (p58.f) obj3, (byte) 1);
                b9Var2.CH = j30;
                b9Var2.CJ = (Throwable) obj2;
                return b9Var2.invokeSuspend(b2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z;
        d27.d dVar;
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        Object obj2 = this.CK;
        Object obj3 = this.CL;
        byte b44 = 1;
        switch (b) {
            case 0:
                dw dwVar = (dw) this.CJ;
                long j = this.CH;
                boolean z8 = this.CG;
                if (!z8) {
                    p51.j.F(obj);
                    e2.s sVar = (e2.s) obj2;
                    if (sVar != null) {
                        b8 b8Var = new b8(dwVar, (b7) obj3, j, sVar, null);
                        this.CJ = null;
                        this.CH = j;
                        this.CG = true;
                        if (p90.b9.T(b8Var, this) == bVar) {
                            return bVar;
                        }
                    }
                } else {
                    if (!z8) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p51.j.F(obj);
                }
                return p51.b2.B;
            default:
                p70.b2 b2Var = (p70.b2) obj3;
                g36.r rVar = (g36.r) obj2;
                long j30 = this.CH;
                Throwable th = (Throwable) this.CJ;
                p51.j.F(obj);
                if (!this.CG) {
                    g36.r rVar2 = null;
                    if (rVar != null) {
                        SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
                        Integer numD = null;
                        if (sseStreamException != null && (dVar = sseStreamException.CF) != null) {
                            numD = d27.n.D(dVar);
                        }
                        if (numD == null) {
                            rVar2 = rVar;
                        }
                    }
                    j03.b6 b6Var = new j03.b6(rVar2, b2Var, b44);
                    this.CJ = null;
                    this.CH = j30;
                    this.CG = true;
                    obj = p90.b9.C2(j30, b6Var, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                boolean z10 = obj != null;
                if (rVar != null) {
                    z = g36.s.H(rVar);
                }
                b2Var.CF = z;
                return Boolean.valueOf(z10);
        }
    }
}
