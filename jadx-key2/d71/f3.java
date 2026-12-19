package d71;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f3 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Context CG;
    public final /* synthetic */ k84.h6 CH;

    public /* synthetic */ f3(Context context, k84.h6 h6Var, byte b) {
        this.CF = b;
        this.CG = context;
        this.CH = h6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        k84.h6 h6Var = this.CH;
        Context context = this.CG;
        switch (b) {
            case 0:
                return new k84.cg(context, h6Var);
            case 1:
                return new k84.b2(context, h6Var, true, false);
            default:
                return new k84.cg(context, h6Var);
        }
    }
}
