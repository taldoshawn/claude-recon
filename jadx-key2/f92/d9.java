package f92;

import f36.b74;
import f88.lj;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d9 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ dk CG;
    public final /* synthetic */ String CH;

    public /* synthetic */ d9(dk dkVar, String str, byte b) {
        this.CF = b;
        this.CG = dkVar;
        this.CH = str;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    @Override // p69.b
    public final Object invoke() {
        boolean zEquals;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CH;
        dk dkVar = this.CG;
        switch (b) {
            case 0:
                cj cjVar = dkVar.CF;
                cjVar.J().B.K(str);
                cjVar.B8.JX = true;
                break;
            case 1:
                fd fdVar = dkVar.CF.X;
                bd bdVarW = fdVar.W(str);
                gf gfVar = (gf) fdVar.CG;
                if (f89.p.B3(gfVar, str) || (bdVarW != null && bdVarW.G)) {
                    fdVar.V(str);
                } else if (bdVarW != null) {
                    String str2 = bdVarW.B;
                    if (bdVarW.H) {
                        f89.p.B4(gfVar, str2, ((cj) fdVar.CF).K());
                        fdVar.B1(str2);
                    }
                }
                break;
            case 2:
                b14.k kVar = dkVar.CF.B4.CJ;
                String str3 = (String) kVar.CK;
                if (str == null) {
                    zEquals = true;
                    if (str3 != null) {
                        zEquals = false;
                    }
                } else if (str3 != null) {
                    zEquals = str.equals(str3);
                } else {
                    zEquals = false;
                }
                if (!zEquals) {
                    kVar.CK = str;
                    kVar.N();
                }
                break;
            default:
                bb bbVarS = dkVar.S();
                cj cjVar2 = bbVarS.B;
                gf gfVar2 = bbVarS.C;
                lj ljVar = (lj) gfVar2.BL().F().J.get(new k32.dx(str));
                if (ljVar == null || ljVar.D) {
                    cj.H(g04.bd.CN);
                } else {
                    gfVar2.BS(new f53.d4(str, (byte) 10));
                    f75.f fVar = new f75.f(bbVarS, str, (byte) 23);
                    bm bmVar = new bm();
                    bmVar.M(11);
                    bmVar.H(str);
                    byte[] bArrL = bmVar.L();
                    if (!cjVar2.J().B8()) {
                        f88.g6.H(12, cjVar2.Q(fVar), bArrL, cjVar2);
                    } else {
                        cjVar2.L(new b74(fVar, (byte) 7));
                    }
                }
                break;
        }
        return b2Var;
    }
}
