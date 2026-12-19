package b96;

import android.os.Parcel;
import android.os.Parcelable;
import d0.j;
import f62.bs;
import h0.ct;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public final j B;
    public final j C;
    public final j D;

    public c(j jVar, j jVar2, j jVar3) {
        this.B = jVar;
        this.C = jVar2;
        this.D = jVar3;
    }

    public abstract d B();

    public final Class C(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        j jVar = this.D;
        Class cls2 = (Class) jVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(ct.T(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        jVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method D(String str) throws NoSuchMethodException {
        j jVar = this.B;
        Method method = (Method) jVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, c.class.getClassLoader()).getDeclaredMethod("read", c.class);
        jVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method F(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        j jVar = this.C;
        Method method = (Method) jVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsC = C(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsC.getDeclaredMethod("write", cls, c.class);
        jVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean G(int i);

    public final int H(int i, int i24) {
        return !G(i24) ? i : ((d) this).G.readInt();
    }

    public final Parcelable J(Parcelable parcelable, int i) {
        if (!G(i)) {
            return parcelable;
        }
        return ((d) this).G.readParcelable(d.class.getClassLoader());
    }

    public final f K() {
        String string = ((d) this).G.readString();
        if (string == null) {
            return null;
        }
        try {
            return (f) D(string).invoke(null, B());
        } catch (ClassNotFoundException e) {
            bs.L("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e14) {
            bs.L("VersionedParcel encountered IllegalAccessException", e14);
            return null;
        } catch (NoSuchMethodException e97) {
            bs.L("VersionedParcel encountered NoSuchMethodException", e97);
            return null;
        } catch (InvocationTargetException e100) {
            if (e100.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e100.getCause());
            }
            bs.L("VersionedParcel encountered InvocationTargetException", e100);
            return null;
        }
    }

    public abstract void L(int i);

    public final void M(int i, int i24) {
        L(i24);
        ((d) this).G.writeInt(i);
    }

    public final void N(Parcelable parcelable, int i) {
        L(i);
        ((d) this).G.writeParcelable(parcelable, 0);
    }

    public final void P(f fVar) {
        if (fVar == null) {
            ((d) this).G.writeString(null);
            return;
        }
        try {
            ((d) this).G.writeString(C(fVar.getClass()).getName());
            d dVarB = B();
            try {
                F(fVar.getClass()).invoke(null, fVar, dVarB);
                Parcel parcel = dVarB.G;
                int i = dVarB.L;
                if (i >= 0) {
                    int i24 = dVarB.F.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i24);
                    parcel.writeInt(iDataPosition - i24);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                bs.L("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e14) {
                bs.L("VersionedParcel encountered IllegalAccessException", e14);
            } catch (NoSuchMethodException e97) {
                bs.L("VersionedParcel encountered NoSuchMethodException", e97);
            } catch (InvocationTargetException e100) {
                if (e100.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e100.getCause());
                }
                bs.L("VersionedParcel encountered InvocationTargetException", e100);
            }
        } catch (ClassNotFoundException e101) {
            bs.L(fVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e101);
        }
    }
}
