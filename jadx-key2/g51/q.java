package g51;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static final Unsafe B;

    static {
        Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(null);
        obj.getClass();
        B = (Unsafe) obj;
    }

    public static final String B(int i) {
        int i24 = i - 20;
        if (i24 < 0) {
            return String.valueOf("BCDFGHJKLMNPQRSTVWXZ".charAt(i));
        }
        char cCharAt = "BCDFGHJKLMNPQRSTVWXZ".charAt(i24 / 30);
        char cCharAt2 = "0123456789BCDFGHJKLMNPQRSTVWXZ".charAt(i24 % 30);
        StringBuilder sb = new StringBuilder();
        sb.append(cCharAt);
        sb.append(cCharAt2);
        return sb.toString();
    }
}
