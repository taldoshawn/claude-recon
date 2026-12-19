package p70;

/* JADX INFO: loaded from: classes2.dex */
public class z extends b1 implements p77.g {
    public z(Class cls, String str, String str2, int i) {
        super(f.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // p77.g
    public final void Q0() {
        ((p77.g) B()).Q0();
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
