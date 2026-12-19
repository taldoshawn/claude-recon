package i20;

import i13.cv;
import java.util.ArrayList;
import okhttp3.OkHttpClient;
import q20.bn;

/* JADX INFO: loaded from: classes2.dex */
public final class bc_ {
    public final bm B;

    public bc_(bm bmVar) {
        this.B = bmVar;
    }

    public final OkHttpClient B(OkHttpClient okHttpClient) {
        bn bnVarC = okHttpClient.C();
        cv cvVar = new cv(okHttpClient.M, (byte) 1);
        ArrayList arrayList = bnVarC.D;
        arrayList.add(cvVar);
        arrayList.add(this.B);
        return new OkHttpClient(bnVarC);
    }
}
