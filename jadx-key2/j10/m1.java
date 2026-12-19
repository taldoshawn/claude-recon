package j10;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m1 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ m5 CG;
    public final /* synthetic */ String CH;

    public /* synthetic */ m1(m5 m5Var, String str, byte b) {
        this.CF = b;
        this.CG = m5Var;
        this.CH = str;
    }

    @Override // p69.b
    public final Object invoke() {
        Set set;
        byte b = this.CF;
        String str = this.CH;
        m5 m5Var = this.CG;
        switch (b) {
            case 0:
                set = (Set) m5Var.L.getValue();
                break;
            default:
                set = (Set) m5Var.L.getValue();
                break;
        }
        return Boolean.valueOf(!d37.b5.B5(str, set));
    }
}
