package f92;

import c61.kw;
import f88.k3;
import f88.pl;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
public final class c6 extends q {
    public final f62.n CH;
    public final f66.k CJ;
    public final p51.p CK;
    public final HashMap CL;
    public final HashSet CM;
    public boolean CN;
    public String CP;
    public final f34.g JX;
    public final e98.bn JZ;

    public c6(cj cjVar) {
        super(cjVar);
        f62.n nVar = cjVar.F;
        this.CH = nVar;
        this.CJ = new f66.k(nVar, k26.h.B3(cjVar.D));
        this.CK = p51.j.D(new f91.bv(cjVar, this, (byte) 12));
        this.CL = new HashMap();
        this.CM = new HashSet();
        this.JX = nVar.N7() ? new f34.g(cjVar) : null;
        this.JZ = nVar.GF() ? new e98.bn((Object) cjVar, (Object) this, (byte) 22) : null;
    }

    public static final boolean V(c6 c6Var, String str, String str2) {
        String strL;
        pl plVar;
        gf gfVar = (gf) c6Var.CG;
        k3 k3Var = (k3) d98.fq.H(gfVar.BL().B, str);
        if (k3Var == null || (plVar = k3Var.C1) == null || (strL = plVar.B) == null) {
            strL = f88.f8.L(gfVar.B.G, str);
        }
        return p70.q.H(p79.x.FG(strL).toString(), str2);
    }

    @Override // f92.q
    public final void D() {
        if (this.CN) {
            f62.n nVar = this.CH;
            if (nVar.B4()) {
                nVar.GG();
            }
        }
    }

    public final kw T() {
        cj cjVar = (cj) this.CF;
        return new kw(k26.h.B3(cjVar.D), cjVar.B4.CN, -130);
    }
}
