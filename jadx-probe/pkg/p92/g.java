package p92;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g extends p70.n implements p69.k {
    public static final g CF = new g(3, null, "", "45495226e8dc", 0);

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        k kVar = (k) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k.CJ;
        kVar.getClass();
        if (obj3 == m.P) {
            obj3 = new r(kVar.W());
        }
        return new t(obj3);
    }
}
