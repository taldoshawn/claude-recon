package d37;

import d54.tp;
import f16.b63;
import f16.b65;
import f16.c22;
import f16.c23;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g9 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 1;
    public boolean CJ;
    public int CK;
    public final /* synthetic */ h9.c6 CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(c22 c22Var, c23 c23Var, List list, int i, h9.c6 c6Var, com.anthropic.claude.code.remote.state.c cVar, h0.jh jhVar, k55.n nVar, h9.c6 c6Var2) {
        super(2, null);
        this.CM = c22Var;
        this.CN = c23Var;
        this.CP = list;
        this.CK = i;
        this.CL = c6Var;
        this.JX = cVar;
        this.JZ = jhVar;
        this.K0 = nVar;
        this.K1 = c6Var2;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        int i;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CP;
        Object obj3 = this.CN;
        Object obj4 = this.CM;
        Object obj5 = this.K1;
        Object obj6 = this.K0;
        Object obj7 = this.JZ;
        Object obj8 = this.JX;
        h9.c6 c6Var = this.CL;
        Object obj9 = p59.b.CF;
        switch (b) {
            case 0:
                h61.c cVar = (h61.c) obj8;
                n nVar = (n) obj3;
                h61.d dVar = (h61.d) obj4;
                p51.j.F(obj);
                if (!this.CJ) {
                    String str = dVar.G;
                    i = 0;
                    if (str != null && (!k32.dg.C(str).equals(k32.dg.C(((g66.bg) obj6).F)))) {
                        i = 1;
                    }
                    if (i == 0 && nVar.D() == null && ((tp) obj2).B()) {
                        long j = d44.z.B;
                        g8 g8Var = new g8((g21.k) obj5, (byte) 0);
                        this.CK = i;
                        this.CJ = true;
                        if (p90.b9.C2(j, g8Var, this) != obj9) {
                        }
                    }
                    return obj9;
                }
                i = this.CK;
                obj9 = b2Var;
                if (cVar.M(dVar)) {
                    cVar.P(dVar);
                    if (i != 0 || nVar.D() == null) {
                        ((k54.k) obj7).B(g65.m.BD(dVar.D, "no_universal_links"), "OnOpenRipplingGardenEffect");
                    } else {
                        ((p69.b) c6Var.getValue()).invoke();
                    }
                }
                return obj9;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                c6Var.setValue(Boolean.FALSE);
                int i24 = this.CK;
                this.CJ = true;
                return b65.G((com.anthropic.claude.code.remote.state.c) obj8, (h0.jh) obj7, (k55.n) obj6, (h9.c6) obj5, (c22) obj4, (c23) obj3, (List) obj2, i24, new b63(this, (byte) 0)) == obj9 ? obj9 : b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(h61.d dVar, n nVar, tp tpVar, h61.c cVar, k54.k kVar, g66.bg bgVar, g21.k kVar2, h9.c6 c6Var) {
        super(2, null);
        this.CM = dVar;
        this.CN = nVar;
        this.CP = tpVar;
        this.JX = cVar;
        this.JZ = kVar;
        this.K0 = bgVar;
        this.K1 = kVar2;
        this.CL = c6Var;
    }
}
