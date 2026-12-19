package f92;

import f62.j5;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ cj CG;

    public /* synthetic */ c7(cj cjVar, byte b) {
        this.CF = b;
        this.CG = cjVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        int i = 0;
        cj cjVar = this.CG;
        switch (b) {
            case 0:
                gf gfVar = new gf((g04.f) obj, cjVar);
                cjVar.R = gfVar;
                return gfVar;
            case 1:
                return new f88.fc(cjVar.J().D.B((f88.dx) obj));
            case 2:
                cjVar.BC = (g04.bf) obj;
                q[] qVarArr = cjVar.BB;
                int length = qVarArr.length;
                while (i < length) {
                    qVarArr[i].C();
                    i++;
                }
                return p51.b2.B;
            case 3:
                cjVar.G();
                q[] qVarArr2 = cjVar.BB;
                int length2 = qVarArr2.length;
                while (i < length2) {
                    qVarArr2[i].B();
                    i++;
                }
                cjVar.G();
                return p51.b2.B;
            case 4:
                bb bbVar = cjVar.B4.CH;
                p90.b0 b0Var = bbVar.F;
                bbVar.F = p90.b9.C();
                p51.b2 b2Var = p51.b2.B;
                b0Var.C5(b2Var);
                cjVar.BM = true;
                if (cjVar.BK != 32 && (!cjVar.G.B || cjVar.BL || cjVar.J().Z() != null || !cjVar.BN.isEmpty())) {
                    int i24 = cjVar.BK + 1;
                    cjVar.BK = i24;
                    cjVar.L(new d38.bl(i24, cjVar, (byte) 23));
                }
                return b2Var;
            default:
                return (f14.bs) cj.D(null, new f91.bv(cjVar, (j5) obj, (byte) 24), "rowFacts");
        }
    }
}
