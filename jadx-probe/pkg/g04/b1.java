package g04;

import d98.fq;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ b2 CG;
    public final /* synthetic */ p69.g CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b1(b2 b2Var, p69.g gVar, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CG = b2Var;
        this.CH = gVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        p69.g gVar = this.CH;
        b2 b2Var = this.CG;
        switch (b) {
            case 0:
                return new b1(b2Var, gVar, fVar, (byte) 0);
            default:
                return new b1(b2Var, gVar, fVar, (byte) 1);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.CF;
        p69.g gVar = this.CH;
        switch (b) {
            case 0:
                b2 b2Var = this.CG;
                p51.j.F(obj);
                try {
                    b2Var.F(gVar, new f11.l(1, b2Var, null, "", "eb4cb04d6232", 0, (byte) 21));
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    b2Var.D(th);
                }
                return p51.b2.B;
            default:
                p70.b7 b7VarT = fq.T(obj);
                bd bdVarF = this.CG.F(gVar, new d38.z(b7VarT, (byte) 5));
                Throwable th2 = (Throwable) b7VarT.CF;
                if (th2 == null) {
                    return bdVarF;
                }
                throw th2;
        }
    }
}
