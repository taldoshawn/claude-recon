package d71;

import android.webkit.WebView;
import f16.bn2;
import f16.bn5;
import j18.d09;

/* JADX INFO: loaded from: classes4.dex */
public final class k2 extends g51.l implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public boolean CG;
    public /* synthetic */ long CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(d69.g1 g1Var, q qVar, d69.f0 f0Var, h9.c6 c6Var, h9.c6 c6Var2, p58.f fVar) {
        super(2, fVar);
        this.CJ = g1Var;
        this.CK = qVar;
        this.CL = f0Var;
        this.CM = c6Var;
        this.CN = c6Var2;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CN;
        Object obj3 = this.CM;
        Object obj4 = this.CL;
        Object obj5 = this.CK;
        switch (b) {
            case 0:
                k2 k2Var = new k2((d69.g1) this.CJ, (q) obj5, (d69.f0) obj4, (h9.c6) obj3, (h9.c6) obj2, fVar);
                k2Var.CH = ((k2.d) obj).B;
                return k2Var;
            default:
                k2 k2Var2 = new k2((p70.b7) obj5, (bn5) obj4, (String) obj3, (String) obj2, this.CH, fVar);
                k2Var2.CJ = ((k32.f5) obj).B;
                return k2Var2;
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.CF;
        Object obj2 = this.CN;
        Object obj3 = this.CM;
        Object obj4 = this.CL;
        p59.b bVar = p59.b.CF;
        Object obj5 = this.CK;
        switch (b) {
            case 0:
                d69.g1 g1Var = (d69.g1) this.CJ;
                long j = this.CH;
                p51.j.F(obj);
                if (!this.CG && (value = g1Var.K3.getValue()) != null) {
                    c68.b2 b2Var = new c68.b2(value, g1Var, (d69.f0) obj4, (h9.c6) obj3, (h9.c6) obj2, (byte) 27);
                    this.CH = j;
                    this.CG = true;
                    if (q.X((WebView) value, j, b2Var, new p(this)) == bVar) {
                        return bVar;
                    }
                }
                return p51.b2.B;
            default:
                p70.b7 b7Var = (p70.b7) obj5;
                String str = (String) this.CJ;
                p51.j.F(obj);
                if (!this.CG) {
                    d09 d09Var = (d09) b7Var.CF;
                    if (d09Var != null) {
                        return d09Var;
                    }
                    bn5 bn5Var = (bn5) obj4;
                    j16.bn bnVar = bn5Var.K;
                    long j30 = this.CH;
                    this.CJ = null;
                    this.CG = true;
                    obj = p90.b9.BX(bn5Var.F.C(), new bn2(bn5Var, (String) obj3, (String) obj2, bnVar, str, j30), this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                d09 d09Var2 = (d09) obj;
                b7Var.CF = d09Var2;
                return d09Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(p70.b7 b7Var, bn5 bn5Var, String str, String str2, long j, p58.f fVar) {
        super(2, fVar);
        this.CK = b7Var;
        this.CL = bn5Var;
        this.CM = str;
        this.CN = str2;
        this.CH = j;
    }
}
