package p70;

/* JADX INFO: loaded from: classes2.dex */
public class s extends v implements p77.f, p77.h {
    public s(Class cls, String str, String str2) {
        super(f.NO_RECEIVER, cls, str, str2, 1);
    }

    public final void C() {
        ((s) B()).C();
    }

    public final void D() {
        ((s) B()).D();
    }

    public void F(Object obj) {
        D();
        throw null;
    }

    @Override // p70.f
    public final p77.b computeReflected() {
        b8.B.getClass();
        return this;
    }

    public Object get() {
        C();
        throw null;
    }

    @Override // p69.b
    public final Object invoke() {
        return get();
    }
}
