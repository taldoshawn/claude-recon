package f47;

import f07.bv;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final bm B = new bm(Runtime.getRuntime().maxMemory() / 3);

    public static final OkHttpClient B(g16.b2 b2Var, OkHttpClient okHttpClient) {
        String strB = ((g37.j) b2Var.G(g37.j.class, null)).B();
        q20.bd bdVar = new q20.bd();
        bdVar.H(null, strB);
        return bv.CC(okHttpClient, bdVar.C());
    }
}
