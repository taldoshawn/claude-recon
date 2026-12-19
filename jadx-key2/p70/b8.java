package p70;

import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b8 {
    public static final b9 B;

    static {
        b9 b9Var;
        try {
            b9Var = (b9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            b9Var = null;
        }
        if (b9Var == null) {
            b9Var = new b9();
        }
        B = b9Var;
    }

    @NeverInline
    public static h B(Class cls) {
        B.getClass();
        return new h(cls);
    }

    public static void C(t tVar) {
        B.getClass();
    }
}
