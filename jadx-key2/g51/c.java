package g51;

import java.util.concurrent.ConcurrentHashMap;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public Object B37() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    public final boolean equals(Object obj) {
        boolean zH;
        Object objPutIfAbsent;
        if (this != obj) {
            if (obj != null && obj.getClass() == getClass()) {
                Object objB37 = B37();
                if (objB37 == this) {
                    Unsafe unsafe = k.D;
                    Class<?> cls = getClass();
                    ConcurrentHashMap concurrentHashMap = k.F;
                    Object kVar = concurrentHashMap.get(cls);
                    if (kVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, (kVar = new k(cls)))) != null) {
                        kVar = objPutIfAbsent;
                    }
                    k kVar2 = (k) kVar;
                    Unsafe unsafe2 = k.D;
                    long[] jArr = kVar2.B;
                    int length = jArr.length;
                    for (int i = 0; i < length; i++) {
                        long j = jArr[i];
                        char c = kVar2.C[i];
                        if (c != 'b') {
                            if (c == 'o') {
                                zH = p70.q.H(unsafe2.getObject(this, j), unsafe2.getObject(obj, j));
                            } else if (kVar2.B(this, i) == kVar2.B(obj, i)) {
                                zH = true;
                            } else {
                                zH = false;
                            }
                        } else if (unsafe2.getBoolean(this, j) == unsafe2.getBoolean(obj, j)) {
                            zH = true;
                        } else {
                            zH = false;
                        }
                        if (zH) {
                        }
                    }
                } else {
                    Object objB38 = ((c) obj).B37();
                    if (!(objB37 instanceof Object[])) {
                        return p70.q.H(objB37, objB38);
                    }
                    objB38.getClass();
                    Object[] objArr = (Object[]) objB38;
                    Object[] objArr2 = (Object[]) objB37;
                    int length2 = objArr2.length;
                    for (int i24 = 0; i24 < length2; i24++) {
                        if (p70.q.H(objArr2[i24], objArr[i24])) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode;
        Object objPutIfAbsent;
        Object objB37 = B37();
        if (objB37 != this) {
            if (!(objB37 instanceof Object[])) {
                if (objB37 != null) {
                    return objB37.hashCode();
                }
                return 0;
            }
            Object[] objArr = (Object[]) objB37;
            int length = objArr.length;
            int iHashCode2 = 0;
            for (int i = 0; i < length; i++) {
                Object obj = objArr[i];
                iHashCode2 = (iHashCode2 * 31) + (obj != null ? obj.hashCode() : 0);
            }
            return iHashCode2;
        }
        Unsafe unsafe = k.D;
        Class<?> cls = getClass();
        ConcurrentHashMap concurrentHashMap = k.F;
        Object kVar = concurrentHashMap.get(cls);
        if (kVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, (kVar = new k(cls)))) != null) {
            kVar = objPutIfAbsent;
        }
        k kVar2 = (k) kVar;
        Unsafe unsafe2 = k.D;
        long[] jArr = kVar2.B;
        int length2 = jArr.length;
        int i24 = 0;
        for (int i39 = 0; i39 < length2; i39++) {
            int i100 = i24 * 31;
            char c = kVar2.C[i39];
            if (c == 'b') {
                iHashCode = Boolean.hashCode(unsafe2.getBoolean(this, jArr[i39]));
            } else if (c == 'f' || c == 'i') {
                iHashCode = (int) kVar2.B(this, i39);
            } else if (c != 'o') {
                iHashCode = Long.hashCode(kVar2.B(this, i39));
            } else {
                Object object = unsafe2.getObject(this, jArr[i39]);
                iHashCode = object != null ? object.hashCode() : 0;
            }
            i24 = i100 + iHashCode;
        }
        return i24;
    }
}
