package j10;

import j18.bm3;
import j18.d85;
import j18.db9;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k4 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ l6 CG;

    public /* synthetic */ k4(l6 l6Var, byte b) {
        this.CF = b;
        this.CG = l6Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        l6 l6Var = this.CG;
        switch (b) {
            case 0:
                l6Var.B1.G(new db9((bm3) obj));
                break;
            default:
                l6Var.B1.G(new d85((List) obj));
                break;
        }
        return p51.b2.B;
    }
}
