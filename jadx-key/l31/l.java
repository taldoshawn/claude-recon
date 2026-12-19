package l31;

import com.anthropic.voice.VoiceError;
import d54.ss;
import j77.f5;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p70.b8;
import q20.bx;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends l46.f {
    public final l33.b1 B;
    public final c42.w C;
    public final h D;
    public final AtomicBoolean F = new AtomicBoolean(false);
    public final AtomicBoolean G = new AtomicBoolean(false);

    public l(l33.b1 b1Var, c42.w wVar, h hVar) {
        this.B = b1Var;
        this.C = wVar;
        this.D = hVar;
    }

    public static IOException BR(Error error) {
        f5.C5(error, "A socket's listener threw an Error", 0, null, null, 124);
        return new IOException(ss.N("The socket's listener failed: ", b8.B(error.getClass()).D(), "."), error);
    }

    @Override // l46.f
    public final void B6(q38.j jVar, int i, String str) {
        try {
            this.G.set(true);
            this.B.P(new t(jVar, this), i, str);
        } catch (Throwable th) {
            th = th;
            if (th instanceof Error) {
                th = BR((Error) th);
            }
            BQ(jVar, th, null);
        }
    }

    @Override // l46.f
    public final void B7(q38.j jVar, int i, String str) throws IOException {
        try {
            this.B.B0(new t(jVar, this), i, str);
        } catch (Error e) {
            throw BR(e);
        }
    }

    @Override // l46.f
    public final void B8(q38.j jVar, Throwable th, bx bxVar) {
        l33.b3 b3Var = bxVar != null ? new l33.b3(bxVar.CJ, j78.bx.C3(bxVar)) : null;
        if (this.F.get()) {
            BQ(jVar, th, b3Var);
            return;
        }
        c42.w wVar = this.C;
        g gVar = wVar != null ? (g) wVar.CF : null;
        if (gVar == null || gVar.equals(d.CH)) {
            BQ(jVar, j78.bx.D5(th, b3Var != null ? Integer.valueOf(b3Var.B) : null), b3Var);
            return;
        }
        if (gVar.equals(c.CH)) {
            if (b3Var == null || l11.l.B(th, Integer.valueOf(b3Var.B)).CG) {
                BQ(jVar, j78.bx.D5(th, b3Var != null ? Integer.valueOf(b3Var.B) : null), b3Var);
                return;
            }
            VoiceError.Unsupported unsupportedC = l11.r.C("An interceptor of the host's OkHttpClient answered the voice connection's request by itself, without chain.proceed(). Nothing was dialled. Hand over a client whose interceptors pass a WebSocket's request on.");
            Set set = l33.b3.G;
            BQ(jVar, unsupportedC, l33.b2.B(unsupportedC));
            return;
        }
        if (gVar instanceof b) {
            VoiceError.Unsupported unsupportedC2 = l11.r.C("An interceptor of the host's OkHttpClient changed the scheme, host or port of the voice connection's address, or built its request anew. Nothing was dialled. Hand over a client whose interceptors change only the path, the query or the headers of that request.");
            Set set2 = l33.b3.G;
            BQ(jVar, unsupportedC2, l33.b2.B(unsupportedC2));
        } else {
            if (!(gVar instanceof f)) {
                o80.k.X();
                return;
            }
            if (b3Var == null) {
                b3Var = ((f) gVar).CF;
            }
            BQ(jVar, j78.bx.D5(th, Integer.valueOf(b3Var.B)), b3Var);
        }
    }

    @Override // l46.f
    public final void B9(q38.j jVar, String str) throws IOException {
        try {
            this.B.H(new t(jVar, this), str);
        } catch (Error e) {
            throw BR(e);
        }
    }

    @Override // l46.f
    public final void BB(q38.j jVar, q41.p pVar) throws IOException {
        try {
            this.B.W(new t(jVar, this), pVar.B2());
        } catch (Error e) {
            throw BR(e);
        }
    }

    @Override // l46.f
    public final void BC(q38.j jVar) throws IOException {
        try {
            this.F.set(true);
            this.B.B4(new t(jVar, this));
        } catch (Error e) {
            throw BR(e);
        }
    }

    public final void BQ(q38.j jVar, Throwable th, l33.b3 b3Var) {
        try {
            try {
                this.B.B2(new t(jVar, this), th, b3Var);
            } catch (Throwable th2) {
                th = th2;
                f5.C5(th, "A socket's listener failed while it was told of a failure", 0, null, null, 124);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
