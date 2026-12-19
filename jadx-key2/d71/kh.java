package d71;

import android.webkit.WebView;
import d54.ss;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class kh {
    public static final Set B = p52.t.D9(new String[]{"GET", "HEAD"});
    public static final Set C = p52.t.D9(new String[]{"/css", "/css2", "/icon"});
    public static final Set D = p52.t.D9(new String[]{"/l/font", "/icon/font"});
    public static final p79.v F = new p79.v("/_f/[A-Za-z0-9_-]+/");

    public static final b98.m B(WebView webView, String str, d68.bm bmVar) {
        if (!b98.r.C("DOCUMENT_START_SCRIPT")) {
            return null;
        }
        return b97.h.B(webView, ss.N("if(window===top)window.__frameSessionId='", str, "'"), p52.v.B1("https://" + bmVar.K0));
    }

    public static final mg C(q qVar, d68.bm bmVar, k84.dk dkVar, k84.c6 c6Var, p69.g gVar, p69.b bVar) {
        d69.g1 g1Var = qVar.B;
        hd hdVar = qVar.M;
        h5 h5Var = new h5(g1Var, (byte) 2);
        int i = 0;
        Class cls = null;
        mg mgVar = new mg(dkVar, qVar.R, bmVar, c6Var, new b70.b5(2, g1Var, cls, "", "8a60cee40223", i, (byte) 29), new d55.kv((Object) qVar, (Object) g1Var, (Object) gVar, (byte) 19), new d68.h6(1, g1Var, cls, "", "57fc2925e5dd", i, (byte) 24), new kg(2, g1Var, cls, "", "89cf06ba2d39", i, (byte) 0), h5Var, new d37.gd(g1Var, d69.g1.class, "mayOnlyDraw", "getMayOnlyDraw()Z", 0, (byte) 23), new d68.ch(g1Var, (byte) 16), new d68.ch(g1Var, (byte) 17), new hq(g1Var, qVar, (byte) 4), new kf(qVar, bVar, (byte) 0), new kf(qVar, bVar, (byte) 1), new d68.fx(qVar, (byte) 12), new d68.fx(qVar, (byte) 13));
        mgVar.D = new d37.jf((Object) h5Var, (Object) qVar, (Object) bVar, (Object) hdVar, (byte) 12);
        return mgVar;
    }
}
