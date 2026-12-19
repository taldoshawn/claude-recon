package p70;

import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import m90.kb;
import p52.bk;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements p77.c, g {
    public static final Map C;
    public final Class B;

    static {
        List listT = p52.v.T(p69.b.class, p69.g.class, p69.j.class, p69.k.class, p69.l.class, p69.m.class, p69.n.class, p69.p.class, p69.q.class, p69.r.class, p69.c.class, i9.d.class, p69.d.class, p69.f.class, i9.d.class, i9.d.class, i9.d.class, i9.d.class, i9.d.class, i9.d.class, i9.d.class, i9.d.class, p69.h.class);
        ArrayList arrayList = new ArrayList(p52.b3.B5(listT, 10));
        int i = 0;
        for (Object obj : listT) {
            int i24 = i + 1;
            if (i < 0) {
                p52.v.B3();
                throw null;
            }
            arrayList.add(new p51.k((Class) obj, Integer.valueOf(i)));
            i = i24;
        }
        C = bk.BQ(arrayList);
    }

    public h(Class cls) {
        this.B = cls;
    }

    @Override // p70.g
    public final Class B() {
        return this.B;
    }

    public final String C() {
        String strG;
        Class cls = this.B;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strG2 = bb.G(cls.getName());
            return strG2 == null ? cls.getCanonicalName() : strG2;
        }
        Class<?> componentType = cls.getComponentType();
        String strConcat = null;
        if (componentType.isPrimitive() && (strG = bb.G(componentType.getName())) != null) {
            strConcat = strG.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String D() {
        String strK;
        Class cls = this.B;
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strK2 = bb.K(cls.getName());
                return strK2 == null ? cls.getSimpleName() : strK2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strK = bb.K(componentType.getName())) != null) {
                strConcat = strK.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return p79.x.DZ(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return p79.x.DX(simpleName, '$', simpleName);
        }
        return p79.x.DZ(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean F(Object obj) {
        Map map = C;
        map.getClass();
        Class clsV = this.B;
        Integer num = (Integer) map.get(clsV);
        if (num != null) {
            return bb.H(obj, num.intValue());
        }
        if (clsV.isPrimitive()) {
            clsV = kb.V(b8.B(clsV));
        }
        return clsV.isInstance(obj);
    }

    @NeverInline
    public final boolean equals(Object obj) {
        return (obj instanceof h) && kb.V(this).equals(kb.V((p77.c) obj));
    }

    public final int hashCode() {
        return kb.V(this).hashCode();
    }

    public final String toString() {
        return this.B.toString() + " (Kotlin reflection is not available)";
    }
}
