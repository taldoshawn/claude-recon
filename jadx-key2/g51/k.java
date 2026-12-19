package g51;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p52.b2;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final Unsafe D;
    public static final ConcurrentHashMap F;
    public final long[] B;
    public final char[] C;

    static {
        Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(null);
        obj.getClass();
        D = (Unsafe) obj;
        F = new ConcurrentHashMap();
    }

    public k(Class cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        declaredFields.getClass();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        List listDD = b2.DD(arrayList, new j());
        int size = listDD.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            Object obj = listDD.get(i);
            obj.getClass();
            jArr[i] = D.objectFieldOffset((Field) obj);
        }
        this.B = jArr;
        int size2 = listDD.size();
        char[] cArr = new char[size2];
        for (int i24 = 0; i24 < size2; i24++) {
            Class<?> type = ((Field) listDD.get(i24)).getType();
            char cCharAt = 'o';
            if (type.isPrimitive()) {
                cCharAt = type.getName().charAt(0);
            }
            cArr[i24] = cCharAt;
        }
        this.C = cArr;
    }

    public final long B(Object obj, int i) {
        char c = this.C[i];
        long[] jArr = this.B;
        Unsafe unsafe = D;
        if (c == 'd') {
            return Double.doubleToLongBits(Double.longBitsToDouble(unsafe.getLong(obj, jArr[i])));
        }
        if (c == 'f') {
            return Float.floatToIntBits(Float.intBitsToFloat(unsafe.getInt(obj, jArr[i])));
        }
        if (c == 'i') {
            return unsafe.getInt(obj, jArr[i]);
        }
        if (c == 'l') {
            return unsafe.getLong(obj, jArr[i]);
        }
        p99.d.Q("No reader for this field's type");
        return 0L;
    }
}
