package p92;

import io.sentry.hl;
import kotlinx.coroutines.internal.UndeliveredElementException;
import p70.b8;
import p90.d8;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends k {
    public final int K7;

    public w(int i, int i24, p69.g gVar) {
        super(i, gVar);
        this.K7 = i24;
        if (i24 == 1) {
            hl.M(b8.B(k.class).D(), "This implementation does not support suspension for senders, use ", " instead");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        p99.d.B5(e8.l.P(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    @Override // p92.k
    public final boolean B9() {
        return this.K7 == 2;
    }

    public final Object BT(Object obj, boolean z) {
        p69.g gVar;
        UndeliveredElementException undeliveredElementExceptionK;
        p51.b2 b2Var = p51.b2.B;
        if (this.K7 == 3) {
            Object objG = super.G(obj);
            if (!(objG instanceof s) || (objG instanceof r)) {
                return objG;
            }
            if (z && (gVar = this.CG) != null && (undeliveredElementExceptionK = l43.z.K(gVar, obj, null)) != null) {
                throw undeliveredElementExceptionK;
            }
        } else {
            Object obj2 = m.F;
            v vVar = (v) k.CN.get(this);
            while (true) {
                long andIncrement = k.CJ.getAndIncrement(this);
                long j = 1152921504606846975L & andIncrement;
                boolean zB6 = B6(andIncrement, false);
                int i = m.C;
                long j30 = i;
                long j60 = j / j30;
                int i24 = (int) (j % j30);
                if (vVar.CJ != j60) {
                    v vVarT = T(j60, vVar);
                    if (vVarT != null) {
                        vVar = vVarT;
                    } else if (zB6) {
                        return new r(B0());
                    }
                }
                int iBQ = BQ(vVar, i24, obj, j, obj2, zB6);
                if (iBQ == 0) {
                    vVar.C();
                    return b2Var;
                }
                if (iBQ != 1) {
                    if (iBQ != 2) {
                        if (iBQ == 3) {
                            p99.d.Q("unexpected");
                            return null;
                        }
                        if (iBQ == 4) {
                            if (j < Z()) {
                                vVar.C();
                            }
                            return new r(B0());
                        }
                        if (iBQ == 5) {
                            vVar.C();
                        }
                    } else {
                        if (zB6) {
                            vVar.L();
                            return new r(B0());
                        }
                        d8 d8Var = !(obj2 instanceof d8) ? null : (d8) obj2;
                        if (d8Var != null) {
                            d8Var.C(vVar, i + i24);
                        }
                        Q((vVar.CJ * j30) + ((long) i24));
                    }
                }
            }
        }
        return b2Var;
    }

    @Override // p92.k, p92.b2
    public final Object G(Object obj) {
        return BT(obj, false);
    }

    @Override // p92.k, p92.b2
    public final Object N(Object obj, p58.f fVar) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionK;
        if (!(BT(obj, true) instanceof r)) {
            return p51.b2.B;
        }
        p69.g gVar = this.CG;
        if (gVar == null || (undeliveredElementExceptionK = l43.z.K(gVar, obj, null)) == null) {
            throw B0();
        }
        l58.b.C(undeliveredElementExceptionK, B0());
        throw undeliveredElementExceptionK;
    }
}
