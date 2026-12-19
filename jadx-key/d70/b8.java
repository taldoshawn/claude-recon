package d70;

import i22.c5;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes5.dex */
public final class b8 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g16.b2 CG;
    public final /* synthetic */ g16.b0 CH;

    public /* synthetic */ b8(g16.b2 b2Var, g16.b0 b0Var, byte b) {
        this.CF = b;
        this.CG = b2Var;
        this.CH = b0Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        g16.b0 b0Var = this.CH;
        g16.b2 b2Var = this.CG;
        switch (b) {
            case 0:
                return (i22.b6) b2Var.G(i22.b6.class, b0Var);
            case 1:
                return (OkHttpClient) b2Var.G(OkHttpClient.class, b0Var);
            default:
                return (c5) b2Var.G(c5.class, b0Var);
        }
    }
}
