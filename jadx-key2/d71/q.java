package d71;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.anthropic.claude.core.telemetry.SilentException;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public final d69.g1 B;
    public final boolean B0;
    public final p69.g B1;
    public p51.k B2;
    public boolean B3;
    public volatile d70.bv B4;
    public final Object B5;
    public p51.k B6;
    public b98.m B7;
    public final Set C;
    public final com.anthropic.claude.artifact.frame.state.c D;
    public final d69.f0 F;
    public final d69.c7 G;
    public final d69.bp H;
    public final d69.cx J;
    public final d70.b5 K;
    public final p69.g L;
    public final hd M;
    public final k84.dj N;
    public final d57.b3 P;
    public final k84.h6 Q;
    public final k84.hn R;
    public final k84.g0 S;
    public final g56.k T;
    public final jj V;
    public final boolean W;
    public final d70.c X;
    public final d70.c1 Z;

    public q(d69.g1 g1Var, Set set, com.anthropic.claude.artifact.frame.state.c cVar, d69.f0 f0Var, hd hdVar, d69.c7 c7Var, d69.bp bpVar, k84.dj djVar, d57.b3 b3Var, k84.h6 h6Var, k84.hn hnVar, d69.cx cxVar, k84.g0 g0Var, d3 d3Var, d70.b5 b5Var, g56.k kVar, jj jjVar, boolean z, d70.c cVar2, d70.c1 c1Var, boolean z8, p69.g gVar, p69.g gVar2, int i) {
        jjVar = (i & 65536) != 0 ? null : jjVar;
        z = (i & 131072) != 0 ? false : z;
        this.B = g1Var;
        this.C = set;
        this.D = cVar;
        this.F = f0Var;
        this.G = c7Var;
        this.H = bpVar;
        this.J = cxVar;
        this.K = b5Var;
        this.L = gVar;
        this.M = hdVar;
        this.N = djVar;
        this.P = b3Var;
        this.Q = h6Var;
        this.R = hnVar;
        this.S = g0Var;
        this.T = kVar;
        this.V = jjVar;
        this.W = z;
        this.X = cVar2;
        this.Z = c1Var;
        this.B0 = z8;
        this.B1 = gVar2;
        this.B5 = new Object();
    }

    public static Object D(WebView webView, h hVar) {
        p51.j.F(hVar.CG);
        if (!hVar.CJ) {
            hVar.CJ = true;
            p90.s sVar = new p90.s(1, m90.kb.Z(hVar));
            sVar.B0();
            webView.postVisualStateCallback(0L, new j(sVar, (byte) 0));
            Object objV = sVar.V();
            p59.b bVar = p59.b.CF;
            if (objV == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public static Object G(q qVar, h hVar) {
        p51.j.F(hVar.CG);
        if (!hVar.CJ) {
            k84.hn hnVar = qVar.R;
            hVar.CJ = true;
            Object objC = k84.hn.C(hnVar, hVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public static final void H(int i, Handler handler, WebView webView, q qVar) {
        byte b = 0;
        if (i != 0) {
            handler.postDelayed(new b58.cl(i, handler, webView, qVar), 100L);
            webView.evaluateJavascript("location.href === 'about:blank'", new b(handler, qVar, webView, b));
            return;
        }
        if (b98.r.C("GET_WEB_VIEW_RENDERER") && b98.r.C("WEB_VIEW_RENDERER_TERMINATE")) {
            try {
                b98.b0 b0VarH = b97.h.H(webView);
                if (b0VarH != null) {
                    b0VarH.B();
                }
            } catch (Exception e) {
                SilentException silentException = new SilentException("destroying an artifact page failed and was caught: ".concat(i3.b.B4(e)));
                f04.ds.BW(silentException, e);
                SilentException.B(silentException, null, null, 7);
            }
        }
        handler.removeCallbacksAndMessages(null);
        qVar.J(webView);
        b0.c.Z(webView);
    }

    public static Object N(WebView webView, String str, p58.f fVar) {
        p90.s sVar = new p90.s(1, m90.kb.Z(fVar));
        sVar.B0();
        webView.evaluateJavascript(str, new k(sVar, (byte) 0));
        return sVar.V();
    }

    public static Object R(WebView webView, boolean z, l lVar) {
        k56.m mVar;
        Object objC = lVar.CH;
        p51.j.F(objC);
        if (!lVar.CJ) {
            if (Build.VERSION.SDK_INT >= 34) {
                Context context = webView.getContext();
                context.getClass();
                AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
                if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                    AtomicReference atomicReference = k56.n.B;
                    mVar = new k56.m(k56.n.C.get(), k56.n.F());
                    if (!k56.n.F() && !g3.BJ(webView)) {
                        k84.cg cgVar = webView instanceof k84.cg ? (k84.cg) webView : null;
                        int i = cgVar != null ? cgVar.KJ : 0;
                        lVar.CK = webView;
                        lVar.CL = mVar;
                        lVar.CG = z;
                        lVar.CJ = true;
                        int i24 = k65.cc.C;
                        objC = k65.cc.C(webView, i, new k58.bf(lVar, (byte) 13));
                        p59.b bVar = p59.b.CF;
                        if (objC == bVar) {
                            return bVar;
                        }
                    }
                }
            }
            return null;
        }
        z = lVar.CG;
        mVar = (k56.m) lVar.CL;
        webView = (WebView) lVar.CK;
        Bitmap bitmap = (Bitmap) objC;
        if (bitmap != null) {
            AtomicReference atomicReference2 = k56.n.B;
            if (!k56.n.G(mVar) && !g3.BJ(webView)) {
                if (z) {
                    int width = bitmap.getWidth() - ((int) (webView.getResources().getDisplayMetrics().density * 8.0f));
                    new Canvas(bitmap).drawBitmap(Bitmap.createBitmap(bitmap, width - 1, 0, 1, bitmap.getHeight()), (Rect) null, new Rect(width, 0, bitmap.getWidth(), bitmap.getHeight()), (Paint) null);
                }
                return new k3.g(bitmap);
            }
            bitmap.recycle();
        }
        return null;
    }

    public static Object X(WebView webView, long j, p69.b bVar, p pVar) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        WebView webView2 = webView;
        Object objN = pVar.CK;
        p51.j.F(objN);
        if (pVar.CL) {
            fIntBitsToFloat2 = pVar.CJ;
            fIntBitsToFloat = pVar.CH;
            bVar = pVar.CG;
            webView2 = pVar.CF;
        } else {
            int[] iArr = new int[2];
            webView2.getLocationInWindow(iArr);
            fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - iArr[0];
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - iArr[1];
            String strQ = z7.d.Q("document.elementFromPoint(", fIntBitsToFloat, " / devicePixelRatio, ", fIntBitsToFloat2, " / devicePixelRatio)?.id === 'frame-content'");
            pVar.CF = webView2;
            pVar.CG = (c68.b2) bVar;
            pVar.CH = fIntBitsToFloat;
            pVar.CJ = fIntBitsToFloat2;
            pVar.CL = true;
            objN = N(webView2, strQ, pVar);
            p59.b bVar2 = p59.b.CF;
            if (objN == bVar2) {
                return bVar2;
            }
        }
        boolean zBooleanValue = ((Boolean) objN).booleanValue();
        p51.b2 b2Var = p51.b2.B;
        if (zBooleanValue && ((Boolean) bVar.invoke()).booleanValue()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long tapTimeout = jUptimeMillis - ((long) ViewConfiguration.getTapTimeout());
            for (p51.k kVar : p52.v.T(new p51.k(new Integer(0), new Long(tapTimeout)), new p51.k(new Integer(1), new Long(jUptimeMillis)))) {
                int iIntValue = ((Number) kVar.CF).intValue();
                long jLongValue = ((Number) kVar.CG).longValue();
                MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                pointerProperties.toolType = 1;
                MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                pointerCoords.x = fIntBitsToFloat;
                pointerCoords.y = fIntBitsToFloat2;
                pointerCoords.pressure = 1.0f;
                pointerCoords.size = 1.0f;
                MotionEvent motionEventObtain = MotionEvent.obtain(tapTimeout, jLongValue, iIntValue, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, 0, 0, 4098, 0);
                webView2.dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
            k84.cg cgVar = webView2 instanceof k84.cg ? (k84.cg) webView2 : null;
            if (cgVar != null) {
                cgVar.Q();
            }
        }
        return b2Var;
    }

    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final void C(WebView webView, boolean z, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-190702022);
        int iW = g51.d.W(bfVar, z, i, g51.d.G5(bfVar, webView, i, i));
        if (g51.d.J6(bfVar, iW)) {
            k51.kd.B(webView, z, bfVar, iW & 126);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.r((Object) this, (Object) webView, z, i, (byte) 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r3.B(new d70.bg(r3, r4, r1)) == r2) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(c67.s r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r4.CG
            p51.j.F(r0)
            byte r0 = r4.CH
            p59.b r2 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto Lf
            if (r0 == r1) goto L1c
            goto L2f
        Lf:
            r4.CH = r1
            d71.h r0 = new d71.h
            r0.<init>(r3, r4, r1)
            java.lang.Object r0 = G(r3, r0)
            if (r0 == r2) goto L2e
        L1c:
            d70.c1 r3 = r3.Z
            if (r3 == 0) goto L2f
            r0 = 2
            r4.CH = r0
            d70.bg r0 = new d70.bg
            r0.<init>(r3, r4, r1)
            java.lang.Object r0 = r3.B(r0)
            if (r0 != r2) goto L2f
        L2e:
            return r2
        L2f:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.q.F(c67.s):java.lang.Object");
    }

    public final void J(WebView webView) {
        synchronized (this.B5) {
            try {
                p51.k kVar = this.B6;
                if ((kVar != null ? (WebView) kVar.CF : null) == webView) {
                    this.B6 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean K() {
        return (this.G.B() instanceof d69.c3) && this.B.BC();
    }

    public final d69.g1 L() {
        return this.B;
    }

    public final Object M(WebView webView, d68.bm bmVar, c72.b9 b9Var) {
        d70.c cVar;
        Object objC = b9Var.CH;
        p59.b bVar = p59.b.CF;
        p51.j.F(objC);
        if (b9Var.CJ) {
            cVar = (d70.c) b9Var.CK;
            webView = (WebView) b9Var.CG;
        } else {
            cVar = this.X;
            if (cVar == null) {
                return Boolean.FALSE;
            }
            Context context = webView.getContext();
            context.getClass();
            String str = cVar.D;
            k84.h6 h6Var = this.Q;
            k84.dk dkVarB = this.N.B(9);
            k84.hn hnVar = this.R;
            b9Var.CG = webView;
            b9Var.CK = cVar;
            b9Var.CJ = true;
            int i = f6.C;
            objC = f6.C(context, bmVar, str, h6Var, dkVarB, hnVar, new c67.bq(b9Var, (byte) 19));
            if (objC == bVar) {
                return bVar;
            }
        }
        d70.bt btVar = (d70.bt) objC;
        if (btVar == null) {
            return Boolean.FALSE;
        }
        WebViewClient webViewClient = webView.getWebViewClient();
        mg mgVar = webViewClient instanceof mg ? (mg) webViewClient : null;
        p51.b2 b2Var = null;
        if (mgVar != null) {
            mgVar.B0 = new p51.k(webView, new d68.k5((Object) btVar, (Object) cVar, (byte) 11));
            b2Var = p51.b2.B;
        }
        return Boolean.valueOf(b2Var != null);
    }

    public final void P(Object obj, boolean z) {
        q8.c0 bsVar;
        WebView webView = (WebView) obj;
        b0.c.BV(webView, z);
        int i = 0;
        if (z && !this.B.M0.contains(d68.bg.PlainPageInCard)) {
            i = 4;
        }
        webView.setVisibility(i);
        k84.cg cgVar = webView instanceof k84.cg ? (k84.cg) webView : null;
        if (cgVar != null) {
            cgVar.JZ = z;
        }
        c cVar = new c((byte) 0);
        if (!z) {
            cVar = null;
        }
        webView.setOnGenericMotionListener(cVar);
        d dVar = new d();
        if (!z) {
            dVar = null;
        }
        webView.setOnHoverListener(dVar);
        f fVar = new f();
        if (!z) {
            fVar = null;
        }
        webView.setOnDragListener(fVar);
        b58.f8 f8Var = new b58.f8((byte) 19);
        if (!z) {
            f8Var = null;
        }
        Field field = q8.bc_.B;
        q8.b2.C(webView, f8Var);
        if (z) {
            int i24 = Build.VERSION.SDK_INT;
            if (i24 >= 36) {
                bsVar = new q8.bz();
            } else if (i24 >= 35) {
                bsVar = new q8.bx();
            } else if (i24 >= 34) {
                bsVar = new q8.bw();
            } else if (i24 >= 31) {
                bsVar = new q8.bv();
            } else if (i24 >= 30) {
                bsVar = new q8.bt();
            } else {
                bsVar = i24 >= 29 ? new q8.bs() : new q8.br();
            }
            q8.bc_.D(webView, bsVar.C());
        }
    }

    public final void Q(d70.b5 b5Var, Object obj) {
        jj jjVar;
        boolean zH = p70.q.H(this.F.T(), Boolean.FALSE);
        this.B.BJ();
        this.B.H();
        this.B.BK();
        if (obj != null) {
            d69.g1 g1Var = this.B;
            if (g1Var.K3.getValue() != obj) {
                obj = null;
            } else {
                g1Var.K3.setValue(null);
                j83.h0 h0Var = g1Var.LS;
                if (h0Var != null) {
                    ((LinkedHashMap) h0Var.CG).clear();
                }
            }
            if (obj != null) {
                if (((Boolean) this.B.MM.getValue()).booleanValue() || this.B.MJ.B()) {
                    WebView webView = (WebView) obj;
                    Handler handler = new Handler(Looper.getMainLooper());
                    b0.c.BV(webView, true);
                    k67.fq.B4(webView);
                    J(webView);
                    webView.stopLoading();
                    webView.loadUrl("about:blank");
                    H(20, handler, webView, this);
                } else if (this.B.L8 && this.K != null) {
                    WebView webView2 = (WebView) obj;
                    J(webView2);
                    webView2.stopLoading();
                    webView2.loadUrl("about:blank");
                    this.K.D(obj, false);
                } else if (b5Var != null) {
                    b5Var.D(obj, zH);
                } else {
                    WebView webView3 = (WebView) obj;
                    J(webView3);
                    b0.c.Z(webView3);
                }
            }
        }
        if (b5Var == null && (jjVar = this.V) != null) {
            jd jdVarC = jjVar.C();
            if (jdVarC != null) {
                jdVarC.D.D();
            }
            jd jdVarC2 = jjVar.C();
            if (jdVarC2 != null) {
                jdVarC2.F.CH = null;
            }
        }
        this.D.B();
        d69.cx cxVar = this.J;
        if (cxVar != null) {
            cxVar.B();
        }
    }

    public final boolean S(d69.dx dxVar) {
        jj jjVar = this.V;
        if (jjVar != null) {
            jg jgVar = jjVar.B;
            if (jgVar.J() || this.B.L7) {
                com.anthropic.claude.artifact.frame.state.c cVar = jjVar.J;
                q qVar = jjVar.H;
                d69.g1 g1Var = qVar.B;
                if (dxVar instanceof d69.b0) {
                    if (!j69.h.T(g1Var.M0)) {
                        return true;
                    }
                    g1Var.D((d69.b0) dxVar, (d68.f2) jgVar.F.invoke(dxVar));
                    return true;
                }
                if (dxVar instanceof d69.cj) {
                    p69.g gVar = jjVar.C;
                    d69.cj cjVar = (d69.cj) dxVar;
                    if (((Boolean) gVar.invoke(new k32.t(cjVar.C))).booleanValue()) {
                        qVar.F.B9(dxVar);
                        return true;
                    }
                    g1Var.G(null, cjVar.B, cjVar.C, false);
                    return true;
                }
                boolean z = dxVar instanceof d69.dd;
                d68.bg bgVar = d68.bg.SaveFile;
                if (z) {
                    d69.dd ddVar = (d69.dd) dxVar;
                    if (ddVar.H != 0 || !g1Var.M0.contains(bgVar)) {
                        return true;
                    }
                    cVar.H(ddVar.B);
                    return true;
                }
                if (dxVar instanceof d69.dg) {
                    if (!g1Var.M0.contains(bgVar)) {
                        return true;
                    }
                    cVar.H(((d69.dg) dxVar).B);
                    return true;
                }
                if ((dxVar instanceof d69.b1) || (dxVar instanceof d69.b3) || dxVar.equals(d69.d.CH) || (dxVar instanceof d69.b) || (dxVar instanceof d69.cc) || (dxVar instanceof d69.f) || (dxVar instanceof d69.g) || (dxVar instanceof d69.b5) || (dxVar instanceof d69.b6) || (dxVar instanceof d69.p) || (dxVar instanceof d69.q) || (dxVar instanceof d69.b4) || (dxVar instanceof d69.bh) || (dxVar instanceof d69.bk) || (dxVar instanceof d69.bm) || (dxVar instanceof d69.bq) || (dxVar instanceof d69.cb) || (dxVar instanceof d69.cg) || (dxVar instanceof d69.d5) || (dxVar instanceof d69.fj) || (dxVar instanceof d69.dc) || (dxVar instanceof d69.df) || (dxVar instanceof d69.dw) || (dxVar instanceof d69.fg) || (dxVar instanceof d69.b7) || (dxVar instanceof d69.bj) || (dxVar instanceof d69.d1) || (dxVar instanceof d69.ch) || (dxVar instanceof d69.d4) || (dxVar instanceof d69.fr) || (dxVar instanceof d69.cq)) {
                    return true;
                }
                o80.k.X();
                return false;
            }
        }
        return false;
    }

    public final void T(View view) {
        k84.b9 b9Var = view instanceof k84.b9 ? (k84.b9) view : null;
        hd hdVar = this.M;
        d70.b5 b5Var = null;
        if (b9Var != null && hdVar != null && hdVar.C == b9Var) {
            b9Var.KX = null;
            hdVar.C = null;
            hdVar.D = null;
        }
        boolean z = view instanceof WebView;
        if (z) {
            WebView webView = (WebView) view;
            if (k84.r.Z(webView)) {
                k84.b9 b9Var2 = webView instanceof k84.b9 ? (k84.b9) webView : null;
                if (b9Var2 != null && hdVar != null && hdVar.C == b9Var2) {
                    b9Var2.KX = null;
                    hdVar.C = null;
                    hdVar.D = null;
                }
                Q(null, webView);
                return;
            }
        }
        Object obj = z ? (WebView) view : null;
        if (this.B.BC() && !jb.H(this.G, this.H)) {
            b5Var = this.K;
        }
        Q(b5Var, obj);
    }

    public final void V(Object obj, boolean z) {
        WebView webView = (WebView) obj;
        if (z) {
            webView.onPause();
        } else {
            webView.onResume();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00af, code lost:
    
        if (r5 == r7) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object W(c67.bg r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.q.W(c67.bg):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public final boolean Z(h9.bf bfVar) {
        boolean z;
        bfVar.CD(-1039915006);
        g16.b2 b2VarB = g17.b.B(bfVar);
        boolean zL = bfVar.L(b2VarB);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = (k84.g5) b2VarB.J(k84.g5.class, null);
            bfVar.CQ(objBV);
        }
        k84.g5 g5Var = (k84.g5) objBV;
        if (g5Var != null) {
            z = g5Var.F() ? false : true;
        }
        boolean z8 = !z;
        bfVar.Z(false);
        return z8;
    }
}
