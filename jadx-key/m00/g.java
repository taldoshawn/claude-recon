package m00;

import okhttp3.OkHttpClient;
import p52.b2;
import q20.bn;
import q20.br;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements q20.k {
    public final OkHttpClient B;

    public g(h hVar, p69.g gVar) {
        bn bnVarC = ((OkHttpClient) hVar.H.getValue()).C();
        if (hVar.W) {
            bnVarC.C(b2.D0(((OkHttpClient) hVar.H.getValue()).V, q20.t.J));
        }
        gVar.invoke(bnVarC);
        this.B = new OkHttpClient(bnVarC);
    }

    @Override // q20.k
    public final q20.l B(br brVar) {
        return this.B.B(brVar);
    }
}
