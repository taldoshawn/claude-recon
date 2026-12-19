package j10;

import com.anthropic.claude.core.telemetry.ClaudeRegionUnavailableException;

/* JADX INFO: loaded from: classes6.dex */
public final class k9 extends g51.c implements kd {
    public final d27.d B;

    public k9(d27.d dVar) {
        this.B = dVar;
    }

    public final d27.d B38() {
        return this.B;
    }

    public final Integer B39() {
        d27.d dVar = this.B;
        d27.b bVar = dVar instanceof d27.b ? (d27.b) dVar : null;
        if (bVar != null) {
            return Integer.valueOf(bVar.CF);
        }
        return null;
    }

    public final boolean B40() {
        Integer numB39;
        Throwable th;
        d27.d dVar = this.B;
        d27.c cVar = dVar instanceof d27.c ? (d27.c) dVar : null;
        if (cVar != null && (th = cVar.B) != null && (g59.q.R(th) || (th instanceof ClaudeRegionUnavailableException))) {
            return false;
        }
        p76.n nVar = new p76.n(400, 499, 1);
        Integer numB310 = B39();
        return numB310 == null || !nVar.J(numB310.intValue()) || ((numB39 = B39()) != null && numB39.intValue() == 408);
    }

    public final String B41() {
        return c68.c4.C(this.B);
    }
}
