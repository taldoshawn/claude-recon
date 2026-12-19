package d71;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lm implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ n6 CG;

    public /* synthetic */ lm(n6 n6Var, byte b) {
        this.CF = b;
        this.CG = n6Var;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        n6 n6Var = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CD(1367964006);
                List listC = n6Var.C(null, bfVar, 6);
                bfVar.Z(false);
                return listC;
            default:
                h9.bf bfVar2 = (h9.bf) mVar;
                bfVar2.CD(1913646630);
                List listC2 = n6Var.C(null, bfVar2, 6);
                bfVar2.Z(false);
                return listC2;
        }
    }
}
