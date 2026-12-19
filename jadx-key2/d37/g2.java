package d37;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class g2 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 0;
    public boolean CJ;
    public final /* synthetic */ h9.c6 CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;
    public final /* synthetic */ Object K4;
    public final /* synthetic */ Serializable K5;
    public final /* synthetic */ Object K6;
    public final /* synthetic */ Object K7;
    public final /* synthetic */ Object K8;
    public final /* synthetic */ Object K9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(f26.f fVar, f26.bc_ bc_Var, c68.b1 b1Var, c70.kq kqVar, f26.d dVar, h9.c6 c6Var, p69.g gVar, String str, String str2, String str3, String str4, String str5, String str6, f34.v vVar, boolean z, String str7, f26.d dVar2) {
        super(2, null);
        this.CM = fVar;
        this.CN = bc_Var;
        this.CP = b1Var;
        this.JX = kqVar;
        this.JZ = dVar;
        this.CK = c6Var;
        this.K0 = gVar;
        this.K1 = str;
        this.K2 = str2;
        this.K3 = str3;
        this.K4 = str4;
        this.K5 = str5;
        this.K6 = str6;
        this.K7 = vVar;
        this.CL = z;
        this.K8 = str7;
        this.K9 = dVar2;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.K9;
        Object obj3 = this.K8;
        Object obj4 = this.K7;
        Object obj5 = this.K6;
        Serializable serializable = this.K5;
        Object obj6 = this.K4;
        Object obj7 = this.K3;
        Object obj8 = this.K2;
        Object obj9 = this.K1;
        Object obj10 = this.K0;
        Object obj11 = this.JZ;
        Object obj12 = this.JX;
        Object obj13 = this.CP;
        Object obj14 = this.CN;
        Object obj15 = this.CM;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                boolean z = this.CJ;
                h9.c6 c6Var = this.CK;
                if (!z) {
                    p69.g gVar = (p69.g) c6Var.getValue();
                    this.CJ = true;
                    if (gVar.invoke(this) == bVar) {
                        return bVar;
                    }
                }
                d44.p pVar = (d44.p) obj4;
                h9.c6 c6Var2 = (h9.c6) obj10;
                h9.c6 c6Var3 = (h9.c6) obj9;
                h9.c6 c6Var4 = (h9.c6) obj8;
                gm.P(pVar, (d44.fp) obj6, (g20.b) obj3, (h59.g) obj7, (h9.c6) obj15, (h9.c6) obj14, (h9.c6) obj13, c6Var, (h9.c6) obj12, (h9.c6) obj11, c6Var2, c6Var3, c6Var4, (h9.cf) obj2, (p70.b7) serializable, (p90.b8) obj5, this.CL);
                return b2Var;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    p90.cr crVar = p90.cr.CG;
                    f25.bq bqVar = new f25.bq((f26.f) obj15, (f26.bc_) obj14, (c68.b1) obj13, (c70.kq) obj12, (f26.d) obj11, this.CK, (p69.g) obj10, (String) obj9, (String) obj8, (String) obj7, (String) obj6, (String) serializable, (String) obj5, (f34.v) obj4, this.CL, (String) obj3, (f26.d) obj2);
                    this.CJ = true;
                    if (p90.b9.BX(crVar, bqVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(d44.p pVar, d44.fp fpVar, g20.b bVar, h59.g gVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, h9.c6 c6Var5, h9.c6 c6Var6, h9.c6 c6Var7, h9.c6 c6Var8, h9.c6 c6Var9, h9.cf cfVar, p70.b7 b7Var, p90.b8 b8Var, boolean z) {
        super(2, null);
        this.CK = c6Var;
        this.CL = z;
        this.K3 = gVar;
        this.K4 = fpVar;
        this.CM = c6Var2;
        this.K5 = b7Var;
        this.K6 = b8Var;
        this.K7 = pVar;
        this.K8 = bVar;
        this.CN = c6Var3;
        this.CP = c6Var4;
        this.JX = c6Var5;
        this.JZ = c6Var6;
        this.K9 = cfVar;
        this.K0 = c6Var7;
        this.K1 = c6Var8;
        this.K2 = c6Var9;
    }
}
