package e32;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gn extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gn(k0 k0Var, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CG = k0Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                return new gn(k0Var, fVar, (byte) 0);
            case 1:
                return new gn(k0Var, fVar, (byte) 1);
            case 2:
                return new gn(k0Var, fVar, (byte) 2);
            case 3:
                return new gn(k0Var, fVar, (byte) 3);
            default:
                return new gn(k0Var, fVar, (byte) 4);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object value;
        Map mapBL;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                p51.j.F(obj);
                k0Var.B84(null);
                break;
            case 1:
                p51.j.F(obj);
                k0Var.PV();
                break;
            case 2:
                p51.j.F(obj);
                k0Var.NX = null;
                if (!k0Var.Z8() && k0Var.VB() == null && !k0Var.KG.D(k0Var.TQ())) {
                    k0Var.RN = null;
                }
                break;
            case 3:
                p51.j.F(obj);
                h70.x xVar = k0Var.CM;
                String str = k0Var.CK.D;
                String strTQ = k0Var.TQ();
                p93.d1 d1Var = xVar.K;
                do {
                    value = d1Var.getValue();
                    mapBL = (Map) value;
                    Set set = (Set) z7.d.H(str, mapBL);
                    if (set != null) {
                        mapBL = p52.bk.BL(mapBL, new p51.k(new k32.c(str), p52.bs.B5(set, new k32.bp(strTQ))));
                    }
                } while (!d1Var.P(value, mapBL));
                break;
            default:
                p51.j.F(obj);
                k0Var.BD1();
                break;
        }
        return b2Var;
    }
}
