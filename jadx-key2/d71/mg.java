package d71;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class mg extends k84.dh {
    public static final /* synthetic */ int B1 = 0;
    public volatile p51.k B0;
    public final d68.bm F;
    public final k84.c6 G;
    public final b70.b5 H;
    public final d55.kv J;
    public final d68.h6 K;
    public final kg L;
    public final h5 M;
    public final d37.gd N;
    public final d68.ch P;
    public final d68.ch Q;
    public final hq R;
    public final kf S;
    public final kf T;
    public final d68.fx V;
    public final d68.fx W;
    public final Handler X;
    public volatile b2 Z;

    public mg(k84.dk dkVar, k84.hn hnVar, d68.bm bmVar, k84.c6 c6Var, b70.b5 b5Var, d55.kv kvVar, d68.h6 h6Var, kg kgVar, h5 h5Var, d37.gd gdVar, d68.ch chVar, d68.ch chVar2, hq hqVar, kf kfVar, kf kfVar2, d68.fx fxVar, d68.fx fxVar2) {
        super(dkVar, hnVar);
        this.F = bmVar;
        this.G = c6Var;
        this.H = b5Var;
        this.J = kvVar;
        this.K = h6Var;
        this.L = kgVar;
        this.M = h5Var;
        this.N = gdVar;
        this.P = chVar;
        this.Q = chVar2;
        this.R = hqVar;
        this.S = kfVar;
        this.T = kfVar2;
        this.V = fxVar;
        this.W = fxVar2;
        this.X = new Handler(Looper.getMainLooper());
    }

    public static WebResourceResponse G(d70.bt btVar) {
        return new WebResourceResponse(btVar.C, btVar.D, btVar.B, "Held", btVar.F, new ByteArrayInputStream(btVar.G));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3 A[RETURN] */
    public static boolean J(WebResourceRequest webResourceRequest, d69.gc gcVar) {
        boolean zContains;
        String encodedPath = webResourceRequest.getUrl().getEncodedPath();
        if (encodedPath == null) {
            encodedPath = "";
        }
        String host = webResourceRequest.getUrl().getHost();
        if (host == null) {
            zContains = false;
        } else {
            int iHashCode = host.hashCode();
            if (iHashCode != 1185752591) {
                if (iHashCode == 1323011262 && host.equals("fonts.gstatic.com") && (kh.D.contains(encodedPath) || !(!p79.b5.C5(encodedPath, "/s/", false) || p79.x.CF(encodedPath, "..", false) || p79.x.CG(encodedPath, '%')))) {
                    zContains = true;
                } else {
                    zContains = false;
                }
            } else if (host.equals("fonts.googleapis.com")) {
                zContains = kh.C.contains(encodedPath);
            } else {
                zContains = false;
            }
        }
        String encodedQuery = webResourceRequest.getUrl().getEncodedQuery();
        List<String> listDQ = p79.x.DQ(encodedQuery != null ? encodedQuery : "", new char[]{'&', ';'}, 0, 6);
        ArrayList arrayList = new ArrayList(p52.b3.B5(listDQ, 10));
        for (String str : listDQ) {
            arrayList.add(p79.x.F2(str, '=', str));
        }
        if (gcVar != null && gcVar.B && gcVar.B() && zContains) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str2 = (String) obj;
                    if (p79.b5.BX(str2, "key") || p79.x.CG(str2, '%')) {
                    }
                }
                if (k92.b8.B3(webResourceRequest)) {
                    return true;
                }
            } else if (k92.b8.B3(webResourceRequest)) {
                return true;
            }
        }
        return false;
    }

    public static boolean K(WebResourceRequest webResourceRequest) {
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders == null) {
            requestHeaders = p52.bb.CF;
        }
        if (!requestHeaders.isEmpty()) {
            for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (p79.b5.BX(key, "Accept")) {
                    value.getClass();
                    if (p79.b5.C5(value, "text/html", false)) {
                        return true;
                    }
                }
                if (p79.b5.BX(key, "Upgrade-Insecure-Requests")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void M(mg mgVar, WebView webView, KeyEvent keyEvent) {
        super.onUnhandledKeyEvent(webView, keyEvent);
    }

    public static WebResourceResponse P(int i) {
        Map mapSingletonMap = Collections.singletonMap("Content-Security-Policy", "default-src 'none'; sandbox");
        mapSingletonMap.getClass();
        return new WebResourceResponse("text/plain", "UTF-8", i, "Not opened", mapSingletonMap, null);
    }

    @Override // k84.dh
    public final boolean D(Uri uri) {
        String strP;
        String scheme = uri.getScheme();
        String host = uri.getHost();
        String encodedPath = uri.getEncodedPath();
        int port = uri.getPort();
        Set set = d68.f9.B;
        if (p70.q.H(scheme, "https") && host != null && (port == -1 || port == 443)) {
            d68.bm bmVar = this.F;
            if (host.equals(d68.f9.K(bmVar)) || d68.f9.R(host, encodedPath, bmVar)) {
                return true;
            }
            if (host.equals(bmVar.K0) && (strP = k84.bk.P(encodedPath)) != null && (d68.f9.S(strP, bmVar) || p79.b5.C5(strP, "/api/frame/", false))) {
                return true;
            }
        }
        return false;
    }

    public final void F(WebView webView) {
        p51.k kVar = this.B0;
        if ((kVar != null ? (WebView) kVar.CF : null) == webView) {
            this.B0 = null;
        }
        b2 b2Var = this.Z;
        if (b2Var != null) {
            if (((k84.b9) b2Var.C) != webView) {
                b2Var = null;
            }
            if (b2Var != null) {
                this.Z = null;
                b98.m mVar = (b98.m) b2Var.D;
                if (mVar != null) {
                    mVar.B.remove();
                }
                ((d70.bw) b2Var.B).B();
            }
        }
    }

    public final boolean H(WebResourceRequest webResourceRequest) {
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders == null) {
            requestHeaders = p52.bb.CF;
        }
        if (requestHeaders.isEmpty()) {
            return false;
        }
        for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (p79.b5.BX(key, "Origin")) {
                if (p70.q.H(value, "https://" + this.F.K0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean L(Uri uri) {
        String scheme = uri.getScheme();
        String host = uri.getHost();
        String encodedPath = uri.getEncodedPath();
        int port = uri.getPort();
        Set set = d68.f9.B;
        if (p70.q.H(scheme, "https") && (port == -1 || port == 443)) {
            d68.bm bmVar = this.F;
            if (p70.q.H(host, bmVar.K0) && d68.f9.S(encodedPath, bmVar)) {
                if (((Boolean) this.N.get()).booleanValue()) {
                    String encodedQuery = uri.getEncodedQuery();
                    if (encodedQuery == null) {
                        encodedQuery = "";
                    }
                    List listDQ = p79.x.DQ(encodedQuery, new char[]{'&'}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listDQ) {
                        String str = (String) obj;
                        if (p70.q.H(Uri.decode(p79.x.F2(str, '=', str)), "via")) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.equals(p52.v.S("via=preload"))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void N(WebView webView, p69.b bVar) {
        this.X.post(new b08.bv((Object) this, (Object) webView, (Object) bVar, (byte) 19));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        b2 b2Var = this.Z;
        if (b2Var != null) {
            if (((k84.b9) b2Var.C) != webView) {
                b2Var = null;
            }
            if (b2Var != null) {
                b98.m mVar = (b98.m) b2Var.D;
                if (mVar != null) {
                    mVar.B.remove();
                }
                b2Var.D = null;
            }
        }
        if (((Boolean) this.M.invoke(webView)).booleanValue()) {
            this.T.invoke();
        }
        N(webView, new md(this, (byte) 1));
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        F(webView);
        N(webView, new md(this, (byte) 0));
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (((Boolean) this.M.invoke(webView)).booleanValue()) {
            this.S.invoke();
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
            N(webView, new d38.bl(this, webResourceError != null ? webResourceError.getErrorCode() : -1, (byte) 6));
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
            N(webView, new kj(this, webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null, (byte) 11));
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // k84.dh, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView != null) {
            b0.c.Z(webView);
        }
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        return true;
    }

    @Override // k84.dh, android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        k84.bk.Q(this.G, keyEvent, new d67.l((Object) this, (Object) webView, (Object) keyEvent, (byte) 25));
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0253  */
    /* JADX WARN: Code duplicated, block: B:114:0x025b  */
    /* JADX WARN: Code duplicated, block: B:124:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x0300  */
    /* JADX WARN: Code duplicated, block: B:145:0x0314  */
    /* JADX WARN: Code duplicated, block: B:147:0x031a  */
    /* JADX WARN: Code duplicated, block: B:150:0x0324  */
    /* JADX WARN: Code duplicated, block: B:155:0x0341  */
    /* JADX WARN: Code duplicated, block: B:157:0x0365  */
    /* JADX WARN: Code duplicated, block: B:159:0x036d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0375 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:199:0x0440  */
    /* JADX WARN: Code duplicated, block: B:229:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:231:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:235:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:237:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:239:0x0508  */
    /* JADX WARN: Code duplicated, block: B:242:0x0510  */
    /* JADX WARN: Code duplicated, block: B:244:0x051a  */
    /* JADX WARN: Code duplicated, block: B:246:0x0526  */
    /* JADX WARN: Code duplicated, block: B:247:0x052a  */
    /* JADX WARN: Code duplicated, block: B:252:0x055b  */
    /* JADX WARN: Code duplicated, block: B:254:0x0578  */
    /* JADX WARN: Code duplicated, block: B:256:0x057b  */
    /* JADX WARN: Code duplicated, block: B:258:0x0582  */
    /* JADX WARN: Code duplicated, block: B:260:0x0588  */
    /* JADX WARN: Code duplicated, block: B:262:0x058b  */
    /* JADX WARN: Code duplicated, block: B:263:0x058f  */
    /* JADX WARN: Code duplicated, block: B:264:0x0592  */
    /* JADX WARN: Code duplicated, block: B:274:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:316:0x0689  */
    /* JADX WARN: Code duplicated, block: B:335:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:337:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:339:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:342:0x070a  */
    /* JADX WARN: Code duplicated, block: B:343:0x070d  */
    /* JADX WARN: Code duplicated, block: B:345:0x0711  */
    /* JADX WARN: Code duplicated, block: B:346:0x0714 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x0716  */
    /* JADX WARN: Code duplicated, block: B:348:0x0719 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:349:0x071b  */
    /* JADX WARN: Code duplicated, block: B:350:0x071e  */
    /* JADX WARN: Code duplicated, block: B:355:0x0733  */
    /* JADX WARN: Code duplicated, block: B:357:0x0736  */
    /* JADX WARN: Code duplicated, block: B:358:0x073b  */
    /* JADX WARN: Code duplicated, block: B:379:0x0339 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x0368 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:? A[LOOP:3: B:148:0x031e->B:381:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03d0, code lost:
    
        if (p79.x.CF(r16 != null ? r16 : "", "%00", false) != false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x049a, code lost:
    
        if (d68.f9.T(r25.getUrl().getHost(), r25.getUrl().getEncodedPath(), r3) != false) goto L213;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:337:0x06f3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00f2, please report this as an issue */
    @Override // k84.dh, android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView r24, android.webkit.WebResourceRequest r25) {
        /*
            Method dump skipped, instruction units count: 1873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.mg.shouldInterceptRequest(android.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
    }

    @Override // k84.dh, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String host;
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return true;
        }
        Uri url = webResourceRequest.getUrl();
        url.getClass();
        if (L(url)) {
            return false;
        }
        Uri url2 = webResourceRequest.getUrl();
        url2.getClass();
        boolean zHasGesture = webResourceRequest.hasGesture();
        boolean zIsRedirect = webResourceRequest.isRedirect();
        d68.bm bmVar = this.F;
        if (!zHasGesture || zIsRedirect || k92.b8.B4(url2, bmVar) || !((p70.q.H(url2.getScheme(), "https") || p70.q.H(url2.getScheme(), "http")) && url2.getUserInfo() == null && url2.getPort() == -1 && (host = url2.getHost()) != null && host.length() != 0)) {
            Uri url3 = webResourceRequest.getUrl();
            url3.getClass();
            N(webView, new mf(this, k92.b8.B4(url3, bmVar), (byte) 0));
            return true;
        }
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        N(webView, new kj(this, string, (byte) 12));
        return true;
    }
}
