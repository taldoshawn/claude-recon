package d71;

import j84.cz6;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rb implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ m4.dt CG;
    public final /* synthetic */ h9.dq CH;

    public /* synthetic */ rb(m4.dt dtVar, h9.dq dqVar, byte b) {
        this.CF = b;
        this.CG = dtVar;
        this.CH = dqVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        h9.dq dqVar = this.CH;
        m4.dt dtVar = this.CG;
        switch (b) {
            case 0:
                boolean z = false;
                if (dtVar.C() && dqVar.getValue() == z9.w.CK) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                h9.b7 b7Var = cz6.B;
                boolean z8 = true;
                if (!((Boolean) ((p69.b) dqVar.getValue()).invoke()).booleanValue() && !dtVar.C()) {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
        }
    }
}
