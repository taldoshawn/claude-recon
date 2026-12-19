package d37;

import d54.b03;
import d54.b09;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gk implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ b09 CG;

    public /* synthetic */ gk(b09 b09Var, byte b) {
        this.CF = b;
        this.CG = b09Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        b09 b09Var = this.CG;
        switch (b) {
            case 0:
                b09Var.C(new b03((String) obj));
                break;
            default:
                b09Var.D(((g35.h) obj).B);
                break;
        }
        return b2Var;
    }
}
