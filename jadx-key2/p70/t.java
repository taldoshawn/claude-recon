package p70;

import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: classes2.dex */
public class t extends v implements p77.g, p77.h {
    @NeverInline
    public t(Class cls, String str, String str2, int i) {
        super(f.NO_RECEIVER, cls, str, str2, i);
    }

    public final void C() {
        ((t) B()).C();
    }

    public void D(Object obj, Object obj2) {
        C();
        throw null;
    }

    @Override // p77.g
    public final void Q0() {
        ((t) B()).Q0();
    }

    @Override // p70.f
    public final p77.b computeReflected() {
        b8.B.getClass();
        return this;
    }

    public Object get(Object obj) {
        Q0();
        throw null;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        return get(obj);
    }
}
