package p93;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class d2 extends p94.d {
    public final AtomicReference B = new AtomicReference(null);

    @Override // p94.d
    public final boolean B(Object obj) {
        AtomicReference atomicReference = this.B;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(v.F);
        return true;
    }

    @Override // p94.d
    public final p58.f[] C(Object obj) {
        this.B.set(null);
        return p94.c.B;
    }
}
