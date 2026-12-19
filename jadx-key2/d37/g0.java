package d37;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g0 implements p69.g {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ h9.c6 CG;
    public final /* synthetic */ h9.c6 CH;
    public final /* synthetic */ h9.c6 CJ;
    public final /* synthetic */ h9.c6 CK;
    public final /* synthetic */ h9.c6 CL;
    public final /* synthetic */ h9.c6 CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;
    public final /* synthetic */ Object K4;

    public /* synthetic */ g0(d68.fp fpVar, d68.fq fqVar, d68.hb hbVar, g16.b2 b2Var, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, h9.c6 c6Var5, h9.c6 c6Var6, Map map, p69.b bVar, p69.g gVar, p69.g gVar2, p69.g gVar3) {
        this.CN = fpVar;
        this.CP = hbVar;
        this.JX = fqVar;
        this.CG = c6Var;
        this.JZ = bVar;
        this.K0 = map;
        this.K1 = gVar;
        this.K2 = b2Var;
        this.K3 = gVar2;
        this.K4 = gVar3;
        this.CH = c6Var2;
        this.CJ = c6Var3;
        this.CK = c6Var4;
        this.CL = c6Var5;
        this.CM = c6Var6;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        Object obj2 = this.K4;
        Object obj3 = this.K3;
        Object obj4 = this.K2;
        Object obj5 = this.K1;
        Object obj6 = this.K0;
        Object obj7 = this.JZ;
        Object obj8 = this.JX;
        Object obj9 = this.CP;
        Object obj10 = this.CN;
        switch (b) {
            case 0:
                p90.b8 b8Var = (p90.b8) obj5;
                d44.p pVar = (d44.p) obj4;
                h9.cf cfVar = (h9.cf) obj2;
                h9.c6 c6Var = (h9.c6) obj7;
                h9.c6 c6Var2 = (h9.c6) obj6;
                p70.b7 b7Var = new p70.b7();
                gm.P(pVar, (d44.fp) obj9, (g20.b) obj3, (h59.g) obj10, this.CG, this.CH, this.CJ, this.CK, this.CL, this.CM, (h9.c6) obj8, c6Var, c6Var2, cfVar, b7Var, b8Var, true);
                return new g6((b00.w) obj, b7Var, (byte) 0);
            default:
                d68.fp fpVar = (d68.fp) obj10;
                d68.hb hbVar = (d68.hb) obj9;
                d68.fq fqVar = (d68.fq) obj8;
                Map map = (Map) obj6;
                d68.fn fnVar = new d68.fn(fpVar, hbVar, new i9.d(-967542043, new d68.k4(fpVar, fqVar, hbVar, (g16.b2) obj4, this.CG, this.CH, this.CJ, this.CK, this.CL, this.CM, map, (p69.b) obj7, (p69.g) obj5, (p69.g) obj3, (p69.g) obj2), true));
                fqVar.N.setValue(fnVar);
                return new b61.x(fqVar, fnVar, (byte) 20);
        }
    }

    public /* synthetic */ g0(h59.g gVar, d44.fp fpVar, h9.c6 c6Var, p90.b8 b8Var, d44.p pVar, g20.b bVar, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, h9.c6 c6Var5, h9.c6 c6Var6, h9.cf cfVar, h9.c6 c6Var7, h9.c6 c6Var8, h9.c6 c6Var9) {
        this.CN = gVar;
        this.CP = fpVar;
        this.CG = c6Var;
        this.K1 = b8Var;
        this.K2 = pVar;
        this.K3 = bVar;
        this.CH = c6Var2;
        this.CJ = c6Var3;
        this.CK = c6Var4;
        this.CL = c6Var5;
        this.CM = c6Var6;
        this.K4 = cfVar;
        this.JX = c6Var7;
        this.JZ = c6Var8;
        this.K0 = c6Var9;
    }
}
