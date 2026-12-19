package d71;

import android.webkit.WebView;
import com.anthropic.claude.core.telemetry.SilentException;

/* JADX INFO: loaded from: classes3.dex */
public final class jj {
    public final jg B;
    public final p69.g C;
    public final f34.rf D;
    public final h9.cj F;
    public final h9.cj G;
    public final q H;
    public final com.anthropic.claude.artifact.frame.state.c J;

    public jj(jg jgVar, p69.g gVar, kz kzVar) {
        jh jhVar = jh.CF;
        jh jhVar2 = jh.CF;
        this.B = jgVar;
        this.C = gVar;
        this.D = new f34.rf((byte) 2);
        this.F = h9.j.BH(null);
        this.G = h9.j.BH(null);
        p51.k kVar = (p51.k) kzVar.invoke(this);
        q qVar = (q) kVar.CF;
        com.anthropic.claude.artifact.frame.state.c cVar = (com.anthropic.claude.artifact.frame.state.c) kVar.CG;
        this.H = qVar;
        this.J = cVar;
    }

    public final void B() {
        hd hdVar;
        q qVar = this.H;
        Object value = qVar.B.K3.getValue();
        if (value != null) {
            WebView webView = (WebView) value;
            k84.b9 b9Var = webView instanceof k84.b9 ? (k84.b9) webView : null;
            if (b9Var != null && (hdVar = qVar.M) != null && hdVar.C == b9Var) {
                b9Var.KX = null;
                hdVar.C = null;
                hdVar.D = null;
            }
            qVar.Q(null, webView);
        }
        try {
            f34.rf rfVar = this.D;
            rfVar.C = true;
            rfVar.B();
        } catch (Exception e) {
            SilentException silentException = new SilentException("destroying an artifact page failed and was caught: ".concat(i3.b.B4(e)));
            f04.ds.BW(silentException, e);
            SilentException.B(silentException, null, null, 7);
        }
        qVar.B.Q();
    }

    public final jd C() {
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            return (jd) this.D.C();
        } finally {
            j4.k.F(lVarB, lVarC, gVarG);
        }
    }

    public final boolean D() {
        q qVar = this.H;
        return qVar.B.BC() && !jb.H(qVar.G, qVar.H) && qVar.R.G();
    }

    public final void F(String str) {
        Object value;
        if (this.H.B.L8 && (value = this.H.B.K3.getValue()) != null) {
            this.H.V(value, false);
        }
        Object value2 = this.H.B.K3.getValue();
        if (value2 != null) {
            q qVar = this.H;
            qVar.getClass();
            WebView webView = (WebView) value2;
            synchronized (qVar.B5) {
                qVar.B6 = null;
                webView.getSettings().setCacheMode(-1);
            }
        }
        this.H.B.BZ(str);
        this.H.F.BG();
    }

    public final jd G(int i) {
        jd jdVarC = C();
        f34.rf rfVar = this.D;
        if (jdVarC != null && jdVarC.B != i) {
            try {
                rfVar.B();
            } catch (Exception e) {
                SilentException silentException = new SilentException("destroying an artifact page failed and was caught: ".concat(i3.b.B4(e)));
                f04.ds.BW(silentException, e);
                SilentException.B(silentException, null, null, 7);
            }
        }
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            k84.bb bbVarC = rfVar.C();
            j4.k.F(lVarB, lVarC, gVarG);
            if (bbVarC == null) {
                bbVarC = (jd) jh.CF.invoke(Integer.valueOf(i));
                if (rfVar.C) {
                    bbVarC.end();
                } else {
                    rfVar.B.setValue(bbVarC);
                }
            }
            return (jd) bbVarC;
        } catch (Throwable th) {
            j4.k.F(lVarB, lVarC, gVarG);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public final void H(boolean z) {
        com.anthropic.claude.artifact.frame.state.c cVar;
        d69.bb bbVar;
        boolean z8;
        q qVar = this.H;
        Object value = qVar.B.K3.getValue();
        if (value != null) {
            if (!z) {
                d69.g1 g1Var = qVar.B;
                if (!g1Var.L7) {
                    z8 = g1Var.N();
                }
            }
            b0.c.BV((WebView) value, z8);
        }
        if (!z || (bbVar = (cVar = this.J).R) == null) {
            return;
        }
        cVar.F(bbVar, true);
    }
}
