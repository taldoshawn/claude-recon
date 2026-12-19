package j10;

import com.anthropic.claude.sessions.api.EventsPageTooLarge;
import com.anthropic.claude.sessions.api.PageNotJudged;
import d98.c04;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ft {
    public final String B;
    public final p69.b C;
    public final p90.cx D;
    public final AtomicReference F;
    public final boolean G;
    public final long H;
    public volatile boolean J;
    public final long K;

    public ft(String str, p69.b bVar, p90.cx cxVar, AtomicReference atomicReference, boolean z, long j) {
        this.B = str;
        this.C = bVar;
        this.D = cxVar;
        this.F = atomicReference;
        this.G = z;
        this.H = j;
        this.J = !z;
        this.K = ((Number) bVar.invoke()).longValue();
    }

    public final void B() {
        this.D.J(null);
        this.F.set(null);
    }

    public final long C() {
        return this.H;
    }

    public final String D() {
        return this.B;
    }

    public final boolean F() {
        return this.J;
    }

    public final boolean G() {
        boolean zS = this.D.S();
        p69.b bVar = this.C;
        if (!zS) {
            return ((Number) bVar.invoke()).longValue() - this.K <= 5000;
        }
        fs fsVar = (fs) this.F.get();
        return fsVar != null && (fsVar.B instanceof d27.f) && ((Number) bVar.invoke()).longValue() - fsVar.D <= this.H;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [p90.cm, p90.cx] */
    /* JADX WARN: Type inference failed for: r3v1, types: [p90.cm] */
    /* JADX WARN: Type inference failed for: r3v3, types: [j10.fs] */
    /* JADX WARN: Type inference failed for: r3v4, types: [j10.fs] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final Object H(int i, boolean z, c04 c04Var) {
        int i24;
        Object obj = c04Var.CK;
        boolean z8 = c04Var.CL;
        ?? r6 = this.D;
        try {
            if (z8) {
                i24 = c04Var.CH;
                z = c04Var.CJ;
                i = c04Var.CG;
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                i24 = !r6.S() ? 1 : 0;
                c04Var.CG = i;
                c04Var.CJ = z;
                c04Var.CH = i24;
                c04Var.CL = true;
                Object objC6 = r6.C6(c04Var);
                p59.b bVar = p59.b.CF;
                if (objC6 == bVar) {
                    return bVar;
                }
            }
            r6.J(null);
            r6 = (fs) this.F.getAndSet(null);
            if (r6 != 0) {
                int i39 = r6.C;
                ?? r7 = r6;
                if (i39 != i) {
                    r7 = 0;
                }
                if (r7 != 0) {
                    d27.g gVar = r7.B;
                    if (gVar != null) {
                        boolean z10 = true;
                        if (!(gVar instanceof d27.f)) {
                            boolean z11 = gVar instanceof d27.b;
                            boolean z12 = this.G;
                            if (!z11) {
                                Throwable th = ((d27.c) gVar).B;
                                if (th instanceof EventsPageTooLarge) {
                                    z10 = z;
                                } else if (z12 && (i24 == 0 || (th instanceof PageNotJudged))) {
                                    z10 = false;
                                }
                            } else if (z12 && (i24 == 0 || ((d27.b) gVar).CF == 404)) {
                                z10 = false;
                            }
                        } else if (((Number) this.C.invoke()).longValue() - r7.D > this.H) {
                            z10 = false;
                        }
                        if (z10) {
                            return gVar;
                        }
                    } else {
                        o80.k.X();
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            r6.J(null);
            throw th2;
        }
    }

    public final Object J(int i, boolean z, p58.f fVar) {
        return H(i, z, new c04(this, fVar, (byte) 1));
    }

    public /* synthetic */ ft(String str, j01.b1 b1Var, p90.cx cxVar, AtomicReference atomicReference, long j) {
        this(str, b1Var, cxVar, atomicReference, false, j);
    }
}
