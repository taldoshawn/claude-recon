package i13;

import e4.f3;
import k56.df;
import k56.dh;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b8 implements p69.g {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    public /* synthetic */ b8(c72.ch chVar, i22.bk bkVar, bc_ bc_Var, p69.g gVar, boolean z, boolean z8) {
        this.CJ = chVar;
        this.CK = bkVar;
        this.CL = bc_Var;
        this.CM = gVar;
        this.CG = z;
        this.CH = z8;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        switch (this.CF) {
            case 0:
                c72.ch chVar = (c72.ch) this.CJ;
                i22.bk bkVar = (i22.bk) this.CK;
                bc_ bc_Var = (bc_) this.CL;
                p69.g gVar = (p69.g) this.CM;
                boolean z = this.CG;
                boolean z8 = this.CH;
                i22.bl b9Var = (i22.bl) obj;
                String strD = b9Var.D("Content-Type");
                Long lB = bd.B(b9Var, bkVar, (i43.b) bc_Var.C.invoke());
                if (!z || z8) {
                    lB = null;
                }
                if (strD == null) {
                    strD = "";
                }
                if (p79.b5.C5(strD, "image/", false)) {
                    c72.ck ckVar = chVar.H;
                    synchronized (ckVar.D) {
                        ckVar.F.remove(chVar);
                    }
                } else {
                    chVar.B(lB);
                    if (!p79.b5.C5(strD, "text/event-stream", false) && !p79.b5.C5(strD, "application/connect+", false) && b9Var.T() != 101) {
                        b9Var = new b9(b9Var, chVar);
                    }
                }
                return gVar.invoke(b9Var);
            default:
                dh dhVar = (dh) this.CJ;
                Object obj2 = this.CK;
                boolean z10 = this.CG;
                boolean z11 = this.CH;
                d78.z zVar = new d78.z((h9.c6) this.CL, (h9.c6) this.CM, (byte) 6);
                dhVar.D.add(new df(obj2, zVar, z10, z11));
                return new f3(dhVar, zVar, (byte) 29);
        }
    }

    public /* synthetic */ b8(dh dhVar, Object obj, boolean z, boolean z8, h9.c6 c6Var, h9.c6 c6Var2) {
        this.CJ = dhVar;
        this.CK = obj;
        this.CG = z;
        this.CH = z8;
        this.CL = c6Var;
        this.CM = c6Var2;
    }
}
