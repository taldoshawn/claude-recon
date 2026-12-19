package p70;

import d54.ss;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.UninitializedPropertyAccessException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    public static final Object[] B = new Object[0];

    public static boolean B(float f, Float f22) {
        return f22 != null && f == f22.floatValue();
    }

    public static boolean C(Double d, double d42) {
        return d != null && d.doubleValue() == d42;
    }

    public static boolean D(Double d, Double d42) {
        if (d == null) {
            return d42 == null;
        }
        return d42 != null && d.doubleValue() == d42.doubleValue();
    }

    public static boolean F(Float f, float f22) {
        return f != null && f.floatValue() == f22;
    }

    public static boolean G(Float f, Float f22) {
        if (f == null) {
            return f22 == null;
        }
        return f22 != null && f.floatValue() == f22.floatValue();
    }

    public static boolean H(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int J(int i, int i24) {
        if (i < i24) {
            return -1;
        }
        return i == i24 ? 0 : 1;
    }

    public static int K(long j, long j30) {
        if (j < j30) {
            return -1;
        }
        return j == j30 ? 0 : 1;
    }

    public static void L(Throwable th, String str) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i24 = 0; i24 < length; i24++) {
            if (str.equals(stackTrace[i24].getClassName())) {
                i = i24;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static void M(String str) {
        UninitializedPropertyAccessException uninitializedPropertyAccessException = new UninitializedPropertyAccessException(ss.N("lateinit property ", str, " has not been initialized"));
        L(uninitializedPropertyAccessException, q.class.getName());
        throw uninitializedPropertyAccessException;
    }

    public static final Object[] N(Collection collection) {
        int size = collection.size();
        Object[] objArr = B;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i = 0;
        while (true) {
            int i24 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i24 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i39 = ((i24 * 3) + 1) >>> 1;
                if (i39 <= i24) {
                    i39 = 2147483645;
                    if (i24 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i39);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i24);
            }
            i = i24;
        }
    }

    public static final Object[] P(Collection collection, Object[] objArr) {
        objArr.getClass();
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = objArr;
                int i = 0;
                if (size > objArr.length) {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i24 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i24 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i39 = ((i24 * 3) + 1) >>> 1;
                        if (i39 <= i24) {
                            i39 = 2147483645;
                            if (i24 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i39);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i24);
                        }
                        objArr[i24] = null;
                        return objArr;
                    }
                    i = i24;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }
}
