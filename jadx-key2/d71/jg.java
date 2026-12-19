package d71;

import android.app.Activity;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class jg {
    public final p90.b8 B;
    public final d55.h2 C;
    public final d68.gr D;
    public final d68.gs F;
    public final d68.gr G;
    public final d68.gs H;
    public jj J;
    public p96.f K;
    public d70.b3 M;
    public p90.cx N;
    public Object P;
    public boolean Q;
    public boolean S;
    public final LinkedHashSet L = new LinkedHashSet();
    public final h9.cf R = new h9.cf(0);

    public jg(p90.b8 b8Var, d55.h2 h2Var, d68.gr grVar, d68.gs gsVar, d68.gr grVar2, d68.gs gsVar2) {
        this.B = b8Var;
        this.C = h2Var;
        this.D = grVar;
        this.F = gsVar;
        this.G = grVar2;
        this.H = gsVar2;
    }

    public static void G(jj jjVar) {
        if (!jjVar.D()) {
            jjVar.B();
            return;
        }
        q qVar = jjVar.H;
        Object value = qVar.B.K3.getValue();
        if (value != null) {
            qVar.T((WebView) value);
        }
        qVar.B.Q();
    }

    public final void B() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        this.D.invoke();
        jj jjVar = this.J;
        if (jjVar == null || this.P != null) {
            return;
        }
        if (this.L.isEmpty() || this.M != null) {
            L();
            this.J = null;
            G(jjVar);
            p96.f fVar = this.K;
            if (fVar != null) {
                p90.b9.Q(fVar, null);
            }
            this.K = null;
            d2.fn.Q(1, this.R);
        }
    }

    public final void C() {
        jd jdVarC;
        Activity activity;
        WebSettings settings;
        d70.b3 b3Var = this.M;
        if (b3Var != null) {
            this.M = (d70.b3) this.C.invoke(new j1(0, this, null, "", "0990a550b42a", 0, (byte) 1));
            b3Var.B();
        }
        jj jjVar = this.J;
        if (jjVar == null || (jdVarC = jjVar.C()) == null) {
            return;
        }
        k84.bd bdVar = jdVarC.D;
        if (bdVar.F == null && bdVar.X == null) {
            k84.cg cgVar = bdVar.N;
            if (cgVar != null && (settings = cgVar.getSettings()) != null) {
                settings.setOffscreenPreRaster(true);
            }
            WeakReference weakReference = bdVar.W;
            if (weakReference == null || (activity = (Activity) weakReference.get()) == null) {
                return;
            }
            bdVar.F(activity);
        }
    }

    public final boolean D() {
        jj jjVar = this.J;
        if (jjVar == null) {
            return false;
        }
        q qVar = jjVar.H;
        return (qVar.B.K3.getValue() == null || qVar.B.B9()) ? false : true;
    }

    public final void F() {
        jj jjVar = this.J;
        if (jjVar == null) {
            return;
        }
        this.J = null;
        L();
        jjVar.B();
        p96.f fVar = this.K;
        if (fVar != null) {
            p90.b9.Q(fVar, null);
        }
        this.K = null;
        h9.cf cfVar = this.R;
        cfVar.P(cfVar.N() + 1);
        this.D.invoke();
    }

    public final boolean H() {
        jj jjVar = this.J;
        if (jjVar == null) {
            return false;
        }
        d69.g1 g1Var = jjVar.H.B;
        d69.gc gcVar = g1Var.L9;
        if (gcVar != null && gcVar.C()) {
            d69.gc gcVar2 = g1Var.L9;
            if (gcVar2 == null) {
                return false;
            }
            d69.gb gbVar = (d69.gb) gcVar2.D.getValue();
            if (gbVar != d69.gb.CH && gbVar != d69.gb.CJ) {
                return false;
            }
            if (g1Var.B2() != null && !g1Var.B4()) {
                return false;
            }
        } else if (!g1Var.B3() || g1Var.B2() != null) {
            return false;
        }
        return true;
    }

    public final boolean J() {
        return this.M != null;
    }

    public final void K(jj jjVar) {
        Class cls = null;
        if (this.Q) {
            this.J = null;
            G(jjVar);
            p96.f fVar = this.K;
            if (fVar != null) {
                p90.b9.Q(fVar, null);
            }
            this.K = null;
            d2.fn.Q(1, this.R);
            return;
        }
        if (!jjVar.D()) {
            if (!this.L.isEmpty()) {
                q qVar = jjVar.H;
                if (qVar.B.K3.getValue() == null || qVar.B.B9()) {
                    return;
                }
            }
            F();
            return;
        }
        d70.b3 b3Var = (d70.b3) this.C.invoke(new j1(0, this, cls, "", "0990a550b42a", 0, (byte) 2));
        if (b3Var == null) {
            return;
        }
        this.M = b3Var;
        jjVar.H(true);
        p96.f fVar2 = this.K;
        this.N = fVar2 != null ? p90.b9.BF(fVar2, null, 4, new d69.fp((Object) this, (Object) jjVar, (byte) 10), 1) : null;
    }

    public final void L() {
        d70.b3 b3Var = this.M;
        if (b3Var != null) {
            b3Var.B();
        }
        this.M = null;
        p90.cx cxVar = this.N;
        if (cxVar != null) {
            cxVar.J(null);
        }
        this.N = null;
    }
}
