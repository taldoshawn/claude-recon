package p92;

import h0.ct;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p90.d8;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends p96.w {
    public final k CM;
    public final /* synthetic */ AtomicReferenceArray CN;

    public v(long j, v vVar, k kVar, int i) {
        super(j, vVar, i);
        this.CM = kVar;
        this.CN = new AtomicReferenceArray(m.C * 2);
    }

    @Override // p96.w
    public final int J() {
        return m.C;
    }

    @Override // p96.w
    public final void K(int i, p58.k kVar) {
        k kVar2;
        int i24 = m.C;
        boolean z = i >= i24;
        if (z) {
            i -= i24;
        }
        Object obj = this.CN.get(i * 2);
        while (true) {
            Object objP = P(i);
            boolean z8 = objP instanceof d8;
            kVar2 = this.CM;
            if (z8 || (objP instanceof b3)) {
                if (N(i, objP, z ? m.M : m.N)) {
                    R(i, null);
                    Q(i, !z);
                    if (z) {
                        kVar2.getClass();
                        p69.g gVar = kVar2.CG;
                        if (gVar != null) {
                            l43.z.J(gVar, obj, kVar);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objP == m.M || objP == m.N) {
                    break;
                }
                if (objP != m.J && objP != m.H) {
                    if (objP == m.L || objP == m.F || objP == m.P) {
                        return;
                    }
                    p99.d.Q(ct.S(objP, "unexpected state: "));
                    return;
                }
            }
        }
        R(i, null);
        if (z) {
            kVar2.getClass();
            p69.g gVar2 = kVar2.CG;
            if (gVar2 != null) {
                l43.z.J(gVar2, obj, kVar);
            }
        }
    }

    public final boolean N(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i24 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.CN;
            if (atomicReferenceArray.compareAndSet(i24, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i24) == obj);
        return false;
    }

    public final Object P(int i) {
        return this.CN.get((i * 2) + 1);
    }

    public final void Q(int i, boolean z) {
        if (z) {
            k kVar = this.CM;
            kVar.getClass();
            kVar.BS((((long) m.C) * this.CJ) + ((long) i));
        }
        L();
    }

    public final void R(int i, Object obj) {
        this.CN.set(i * 2, obj);
    }

    public final void S(int i, Object obj) {
        this.CN.set((i * 2) + 1, obj);
    }
}
