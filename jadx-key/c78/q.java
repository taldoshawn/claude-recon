package c78;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final class q implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g16.b2 CG;
    public final /* synthetic */ g16.b0 CH;

    public /* synthetic */ q(g16.b2 b2Var, g16.b0 b0Var, byte b) {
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
                return (i22.k) b2Var.G(i22.k.class, b0Var);
            case 1:
                return (OkHttpClient) b2Var.G(OkHttpClient.class, b0Var);
            case 2:
                return (OkHttpClient) b2Var.G(OkHttpClient.class, b0Var);
            case 3:
                return (t1.j) b2Var.G(t1.j.class, b0Var);
            case 4:
                return (t1.j) b2Var.G(t1.j.class, b0Var);
            default:
                return (i22.bf) b2Var.G(i22.bf.class, b0Var);
        }
    }
}
