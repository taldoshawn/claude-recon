package j82;

import j84.bn0;
import j84.v1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class bb implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ bn0 CG;
    public final /* synthetic */ h9.c6 CH;

    public /* synthetic */ bb(bn0 bn0Var, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = bn0Var;
        this.CH = c6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        bn0 bn0Var = this.CG;
        h9.c6 c6Var = this.CH;
        switch (b) {
            case 0:
                c6Var.setValue(bn0Var);
                return b2Var;
            case 1:
                c6Var.setValue(bn0Var);
                return b2Var;
            case 2:
                bn0.N(this.CG, null, p52.v.S("rowDetails.failedMessage"), null, null, false, false, null, false, false, true, false, null, null, null, true, null, new v1(c6Var, (byte) 6), null, null, null, 0L, null, false, new c26.b5((byte) 13), 33390076);
                return b2Var;
            default:
                boolean z = false;
                if (!((Boolean) ((p69.b) c6Var.getValue()).invoke()).booleanValue() && !bn0Var.B7()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
