package d37;

import c70.sb;

/* JADX INFO: loaded from: classes4.dex */
public final class k3 extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ int CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(int i, e86.c1 c1Var) {
        super(1, null);
        this.CH = (byte) 3;
        this.CK = i;
        this.CJ = c1Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        e86.c1 c1Var;
        int i;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CJ;
        int i24 = this.CK;
        switch (b) {
            case 0:
                p51.j.F(obj);
                c68.m.H((c68.b1) obj2, new c70.c(i24, (byte) 26));
                break;
            case 1:
                p51.j.F(obj);
                c68.m.H((c68.b1) obj2, new sb(i24, (byte) 14));
                break;
            case 2:
                p51.j.F(obj);
                c68.b1 b1Var = (c68.b1) obj2;
                int iX = d2.fn.X(i24);
                int i39 = 2;
                if (iX != 0) {
                    i39 = 3;
                    if (iX != 1) {
                        i39 = 4;
                        if (iX != 2) {
                            i39 = 5;
                            if (iX != 3) {
                                i39 = 6;
                            }
                        }
                    }
                }
                c68.m.H(b1Var, new c70.c(i39, (byte) 12));
                break;
            default:
                p51.j.F(obj);
                if (i24 != 0 && i24 != (i = (c1Var = (e86.c1) obj2).KH)) {
                    c68.m.H(c1Var.CN, new c70.bx(i24, i, (byte) 2));
                    c1Var.KH = i24;
                }
                break;
        }
        return b2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k3(c68.b1 b1Var, int i, byte b) {
        super(1, null);
        this.CH = b;
        this.CJ = b1Var;
        this.CK = i;
    }
}
