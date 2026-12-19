package d37;

import d54.bc4;
import d98.mm;

/* JADX INFO: loaded from: classes.dex */
public final class bv implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ bv(Object obj, Object obj2, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    @Override // p69.b
    public final Object invoke() {
        d68.j9 j9Var;
        boolean zC;
        byte b = this.CF;
        Object obj = this.CG;
        Object obj2 = this.CJ;
        Object obj3 = this.CH;
        switch (b) {
            case 0:
                k3.b1 b1Var = (k3.b1) ((h9.c6) obj).getValue();
                long j = b1Var.B;
                k61.c cVar = (k61.c) obj2;
                if (!((Boolean) ((p69.b) obj3).invoke()).booleanValue() || cVar.B()) {
                    return null;
                }
                return b1Var;
            case 1:
                if (!((Boolean) ((h9.c6) obj).getValue()).booleanValue()) {
                    ((p69.g) obj3).invoke((bc4) obj2);
                }
                return p51.b2.B;
            case 2:
                d68.l2 l2Var = (d68.l2) ((p69.b) obj3).invoke();
                String strC = null;
                if (l2Var != null) {
                    p69.g gVar = (p69.g) obj;
                    p69.g gVar2 = (p69.g) obj2;
                    if (!l2Var.N() || !((Boolean) gVar.invoke(k32.c2.B(l2Var.C()))).booleanValue() || !((Boolean) gVar2.invoke(l2Var)).booleanValue()) {
                        l2Var = null;
                    }
                    if (l2Var != null) {
                        strC = l2Var.C();
                    }
                }
                if (strC != null) {
                    return k32.c2.B(strC);
                }
                return null;
            case 3:
                d68.l2 l2Var2 = (d68.l2) ((p69.b) obj3).invoke();
                String strD = null;
                if (l2Var2 != null) {
                    k32.c2 c2VarB = k32.c2.B(l2Var2.C());
                    d70.x xVar = (d70.x) obj;
                    g16.b2 b2Var = (g16.b2) obj2;
                    String strD2 = c2VarB.D();
                    if (xVar.CX.C()) {
                        d68.jk jkVar = xVar.BX;
                        if ((jkVar != null ? jkVar.D(strD2) : 0) != 3 || ((j9Var = (d68.j9) b2Var.J(d68.j9.class, null)) != null && g36.s.H(j9Var.F))) {
                            c2VarB = null;
                        }
                    } else {
                        c2VarB = null;
                    }
                    if (c2VarB != null) {
                        strD = c2VarB.D();
                    }
                }
                if (strD != null) {
                    return k32.c2.B(strD);
                }
                return null;
            case 4:
                mm mmVar = (mm) obj;
                String strD3 = null;
                if (mmVar.X4() && mmVar.WP()) {
                    e92.hb hbVar = (e92.hb) obj3;
                    p69.g gVar3 = (p69.g) obj2;
                    String strP = hbVar.P();
                    k32.c2 c2Var = (k32.c2) hbVar.BM.getValue();
                    strD3 = c2Var != null ? c2Var.D() : null;
                    if (strP == null) {
                        zC = true;
                        if (strD3 != null) {
                            zC = false;
                        }
                    } else if (strD3 != null) {
                        zC = k32.c2.C(strP, strD3);
                    } else {
                        zC = false;
                    }
                    strD3 = hbVar.Z(zC, new e46.l(gVar3, (byte) 8));
                }
                if (strD3 != null) {
                    return k32.c2.B(strD3);
                }
                return null;
            default:
                b64.q qVar = ((mm) obj3).T2;
                k32.bp bpVar = (k32.bp) ((h9.dq) obj2).getValue();
                String strW = qVar.W(bpVar != null ? bpVar.B : null, (f04.bw) ((h9.c6) obj).getValue());
                if (strW != null) {
                    return new k32.bp(strW);
                }
                return null;
        }
    }

    public /* synthetic */ bv(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }

    public /* synthetic */ bv(Object obj, Object obj2, p69.b bVar, byte b) {
        this.CF = b;
        this.CH = bVar;
        this.CG = obj;
        this.CJ = obj2;
    }
}
