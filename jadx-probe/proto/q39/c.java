package q39;

import d94.w;
import l6.g;
import okhttp3.OkHttpClient;
import q20.bq;
import q20.br;
import q20.l;
import q24.q;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements b {
    public final /* synthetic */ OkHttpClient B;

    public /* synthetic */ c(OkHttpClient okHttpClient) {
        this.B = okHttpClient;
    }

    public final w B(br brVar, g gVar) {
        if (brVar.D.B("Accept") == null) {
            bq bqVarB = brVar.B();
            bqVarB.D.B("Accept", "text/event-stream");
            brVar = new br(bqVarB);
        }
        w wVar = new w(brVar, gVar);
        l lVarB = this.B.B(brVar);
        ((q) lVarB).C4(wVar);
        wVar.CJ = lVarB;
        return wVar;
    }
}
