package g51;

import g51.t.b;
import io.sentry.hl;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import p52.b9;
import p52.bb;
import p52.bc_;
import q13.b5;
import q13.bs;
import q13.c6;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class n implements b5 {
    public final Class B;
    public final t C;
    public volatile b D;

    public static final class b extends bs {
        public final t Q;
        public final long R;
        public final long S;
        public final Class T;
        public final d[] V;
        public volatile c[] W;

        /* JADX WARN: Code duplicated, block: B:20:0x006f  */
        /* JADX WARN: Illegal instructions before constructor call */
        public b(n nVar, t tVar) {
            Boolean bool;
            int iG;
            List list = tVar.C;
            super((String) list.get(0), nVar, list.size() - 2);
            this.Q = tVar;
            this.T = tVar.B;
            t.b bVar = tVar.new b(1);
            if (bVar.F('H')) {
                this.T = bVar.H();
            }
            while (bVar.F('@')) {
                Object objJ = bVar.J(null);
                objJ.getClass();
                P((Annotation) objJ);
            }
            int i = this.D;
            d[] dVarArr = new d[i];
            int i24 = 0;
            while (i24 < i) {
                if (bVar.F('A')) {
                    bool = Boolean.TRUE;
                } else {
                    bool = null;
                    if (bVar.F('N')) {
                        bool = Boolean.FALSE;
                    }
                }
                char cG = bVar.G();
                if (cG != 'c') {
                    iG = cG == 'k' ? bVar.G() - '0' : 0;
                }
                int i39 = -1;
                if (bVar.F('V')) {
                    i39 = bVar.B;
                    bVar.D();
                }
                boolean zF = bVar.F('?');
                char cCharAt = (zF || bVar.F('!')) ? 'O' : this.Q.D.charAt(bVar.B);
                int i100 = i24 + 1;
                N((String) this.Q.C.get(i100), cG != ':');
                if (cG == ':') {
                    this.R |= 1 << i24;
                } else if (cG != 'n' && cG != 'z') {
                    this.S |= 1 << i24;
                }
                d dVar = new d(bool, cG, iG, i39, zF, bVar.B, cCharAt);
                bVar.D();
                while (bVar.F('@')) {
                    Object objJ2 = bVar.J(null);
                    objJ2.getClass();
                    Annotation annotation = (Annotation) objJ2;
                    List[] listArr = this.H;
                    List arrayList = listArr[this.F];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                        listArr[this.F] = arrayList;
                    }
                    arrayList.add(annotation);
                }
                dVarArr[i24] = dVar;
                i24 = i100;
            }
            this.V = dVarArr;
        }

        public final q09.d Q(int i) {
            d dVar = this.V[i];
            q09.d dVar2 = dVar.K;
            if (dVar2 != null) {
                return dVar2;
            }
            Object objJ = this.Q.new b(dVar.H).J(S()[i].D);
            Unsafe unsafe = q.B;
            q09.d dVar3 = (q09.d) objJ;
            dVar.K = dVar3;
            return dVar3;
        }

        public final Object R(d dVar, Object obj) {
            char c = dVar.C;
            if (c == '0') {
                return 0;
            }
            if (c == 'L') {
                return 0L;
            }
            if (c == 'c') {
                return this.Q.B(dVar.D, obj);
            }
            if (c == 'e') {
                return "";
            }
            if (c == 'f') {
                return Boolean.FALSE;
            }
            if (c == 's') {
                return bc_.CF;
            }
            if (c == 't') {
                return Boolean.TRUE;
            }
            switch (c) {
                case 'k':
                    Object obj2 = dVar.L;
                    if (obj2 != null) {
                        return obj2;
                    }
                    Object objB = this.Q.B(dVar.D, obj);
                    dVar.L = objB;
                    return objB;
                case 'l':
                    return b9.CF;
                case 'm':
                    return bb.CF;
                default:
                    return null;
            }
        }

        public final c[] S() throws NoSuchFieldException {
            c[] cVarArr = this.W;
            if (cVarArr != null) {
                return cVarArr;
            }
            int length = this.V.length;
            c[] cVarArr2 = new c[length];
            for (int i = 0; i < length; i++) {
                Field declaredField = this.T.getDeclaredField(q.B(i));
                declaredField.getClass();
                int i24 = this.V[i].F;
                Class clsH = null;
                if (i24 >= 0) {
                    clsH = this.Q.new b(i24).H();
                }
                cVarArr2[i] = new c(declaredField, clsH);
            }
            this.W = cVarArr2;
            return cVarArr2;
        }
    }

    public static final class c {
        public final Class B;
        public final long C;
        public final Class D;
        public final c F;
        public final Field G;

        public c(Field field, Class cls) throws NoSuchFieldException {
            this.B = cls;
            this.C = q.B.objectFieldOffset(field);
            Class<?> type = field.getType();
            type.getClass();
            this.D = type;
            c cVar = null;
            if (cls != null) {
                Field declaredField = cls.getDeclaredField(q.B(0));
                declaredField.getClass();
                cVar = new c(declaredField, null);
            }
            this.F = cVar;
            field = type.isPrimitive() ? field : null;
            if (field == null) {
                field = null;
            } else {
                field.setAccessible(true);
            }
            this.G = field;
        }

        public final void B(Object obj, Object obj2) throws IllegalAccessException {
            Field field = this.G;
            if (field != null) {
                field.set(obj, obj2);
                return;
            }
            q.B.putObject(obj, this.C, this.D.cast(obj2));
        }
    }

    public static final class d {
        public final Boolean B;
        public final char C;
        public final int D;
        public final int F;
        public final boolean G;
        public final int H;
        public final char J;
        public volatile q09.d K;
        public volatile Object L;

        public d(Boolean bool, char c, int i, int i24, boolean z, int i39, char c3) {
            this.B = bool;
            this.C = c;
            this.D = i;
            this.F = i24;
            this.G = z;
            this.H = i39;
            this.J = c3;
        }
    }

    public n(Class cls, t tVar) {
        this.B = cls;
        this.C = tVar;
    }

    public final b C() {
        b bVar = this.D;
        if (bVar != null) {
            return bVar;
        }
        t tVar = this.C;
        if (tVar == null) {
            tVar = new t(this.B);
        }
        b bVar2 = new b(this, tVar);
        synchronized (this) {
            b bVar3 = this.D;
            if (bVar3 == null) {
                this.D = bVar2;
            } else {
                bVar2 = bVar3;
            }
        }
        return bVar2;
    }

    @Override // q13.b5
    public final q09.d[] childSerializers() {
        b bVarC = C();
        d[] dVarArr = bVarC.V;
        int length = dVarArr.length;
        q09.d[] dVarArr2 = new q09.d[length];
        for (int i = 0; i < length; i++) {
            dVarArr2[i] = dVarArr[i].G ? q10.b.C(bVarC.Q(i)) : bVarC.Q(i);
        }
        return dVarArr2;
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) throws IllegalAccessException, NoSuchFieldException {
        Unsafe unsafe;
        long j;
        boolean z;
        c cVar;
        b bVarC = C();
        t tVar = bVarC.Q;
        long j30 = bVarC.R;
        d[] dVarArr = bVarC.V;
        c[] cVarArrS = bVarC.S();
        q12.c cVarC = fVar.C(bVarC);
        Object objAllocateInstance = q.B.allocateInstance(bVarC.T);
        cVarC.getClass();
        long j60 = 0;
        while (true) {
            int iR = cVarC.R(bVarC);
            if (iR == -1) {
                cVarC.B5(bVarC);
                if ((j60 & j30) != j30) {
                    c6.D(new int[]{(int) j60, (int) (j60 >>> 32)}, new int[]{(int) j30, (int) (j30 >>> 32)}, bVarC);
                    throw null;
                }
                long j68 = bVarC.S;
                long j90 = ~j60;
                while (true) {
                    j68 &= j90;
                    if (j68 == 0) {
                        break;
                    }
                    int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j68);
                    cVarArrS[iNumberOfTrailingZeros].B(objAllocateInstance, bVarC.R(dVarArr[iNumberOfTrailingZeros], objAllocateInstance));
                    j90 = j68 - 1;
                }
                if (tVar.D.charAt(0) == 'C') {
                    tVar.B(-1, objAllocateInstance);
                }
                q.B.storeFence();
                return objAllocateInstance;
            }
            if (iR < 0 || iR >= dVarArr.length) {
                hl.D(iR);
                return null;
            }
            d dVar = dVarArr[iR];
            c cVar2 = cVarArrS[iR];
            char c3 = dVar.J;
            if (c3 == 'D') {
                q.B.putLong(objAllocateInstance, cVar2.C, Double.doubleToRawLongBits(cVarC.B6(bVarC, iR)));
            } else if (c3 == 'F') {
                q.B.putInt(objAllocateInstance, cVar2.C, Float.floatToRawIntBits(cVarC.Q(bVarC, iR)));
            } else if (c3 == 'T') {
                q.B.putObject(objAllocateInstance, cVar2.C, cVarC.P(bVarC, iR));
            } else if (c3 == 'Z') {
                if (cVarC.L(bVarC, iR)) {
                    unsafe = q.B;
                    j = cVar2.C;
                    z = true;
                } else if (((1 << iR) & j60) != 0) {
                    unsafe = q.B;
                    j = cVar2.C;
                    z = false;
                }
                unsafe.putBoolean(objAllocateInstance, j, z);
            } else if (c3 == 'I') {
                q.B.putInt(objAllocateInstance, cVar2.C, cVarC.X(bVarC, iR));
            } else if (c3 != 'J') {
                Object objBC = dVar.G ? cVarC.BC(bVarC, iR, bVarC.Q(iR), null) : cVarC.BF(bVarC, iR, bVarC.Q(iR), null);
                if (objBC != null && (cVar = cVar2.F) != null) {
                    Class cls = cVar2.B;
                    Object objCast = cls != null ? cls.cast(objBC) : null;
                    if (objCast == null) {
                        p99.d.Q("Required value was null.");
                        return null;
                    }
                    Field field = cVar.G;
                    objBC = field != null ? field.get(objCast) : q.B.getObject(objCast, cVar.C);
                }
                cVar2.B(objAllocateInstance, objBC);
            } else {
                q.B.putLong(objAllocateInstance, cVar2.C, cVarC.B3(bVarC, iR));
            }
            j60 |= 1 << iR;
        }
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:65:0x0122  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4 A[SYNTHETIC] */
    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) throws IllegalAccessException, NoSuchFieldException {
        char c3;
        Field field;
        Object object;
        c cVar;
        q09.d dVarQ;
        Unsafe unsafe;
        Class cls;
        b bVarC = C();
        d[] dVarArr = bVarC.V;
        Object objCast = bVarC.T.cast(obj);
        if (objCast == null) {
            p99.d.Q("Required value was null.");
            return;
        }
        c[] cVarArrS = bVarC.S();
        q12.d dVarC = gVar.C(bVarC);
        int length = dVarArr.length;
        for (int i = 0; i < length; i++) {
            d dVar = dVarArr[i];
            c cVar2 = cVarArrS[i];
            char c4 = dVar.C;
            boolean z = dVar.G;
            if (c4 == ':') {
                c3 = dVar.J;
                if (c3 == 'D') {
                    dVarC.H(bVarC, i, Double.longBitsToDouble(q.B.getLong(objCast, cVar2.C)));
                } else if (c3 == 'F') {
                    dVarC.R(bVarC, i, Float.intBitsToFloat(q.B.getInt(objCast, cVar2.C)));
                } else if (c3 == 'T') {
                    Object object2 = q.B.getObject(objCast, cVar2.C);
                    object2.getClass();
                    dVarC.BD(bVarC, i, (String) object2);
                } else if (c3 == 'Z') {
                    dVarC.BF(bVarC, i, q.B.getBoolean(objCast, cVar2.C));
                } else if (c3 == 'I') {
                    dVarC.B9(i, q.B.getInt(objCast, cVar2.C), bVarC);
                } else if (c3 != 'J') {
                    field = cVar2.G;
                    if (field != null) {
                        object = field.get(objCast);
                    } else {
                        object = q.B.getObject(objCast, cVar2.C);
                    }
                    cVar = cVar2.F;
                    if (cVar != null && (object != null || !z)) {
                        unsafe = q.B;
                        cls = cVar2.B;
                        if (cls == null) {
                            p99.d.Q("Required value was null.");
                            return;
                        } else {
                            Object objAllocateInstance = unsafe.allocateInstance(cls);
                            cVar.B(objAllocateInstance, object);
                            object = objAllocateInstance;
                        }
                    }
                    dVarQ = bVarC.Q(i);
                    if (z) {
                        dVarC.L(bVarC, i, dVarQ, object);
                    } else {
                        dVarQ.getClass();
                        dVarC.K(bVarC, i, dVarQ, object);
                    }
                } else {
                    dVarC.N(bVarC, i, q.B.getLong(objCast, cVar2.C));
                }
            } else {
                Boolean bool = dVar.B;
                if (bool != null ? bool.booleanValue() : dVarC.BB()) {
                    c3 = dVar.J;
                    if (c3 == 'D') {
                        dVarC.H(bVarC, i, Double.longBitsToDouble(q.B.getLong(objCast, cVar2.C)));
                    } else if (c3 == 'F') {
                        dVarC.R(bVarC, i, Float.intBitsToFloat(q.B.getInt(objCast, cVar2.C)));
                    } else if (c3 == 'T') {
                        Object object3 = q.B.getObject(objCast, cVar2.C);
                        object3.getClass();
                        dVarC.BD(bVarC, i, (String) object3);
                    } else if (c3 == 'Z') {
                        dVarC.BF(bVarC, i, q.B.getBoolean(objCast, cVar2.C));
                    } else if (c3 == 'I') {
                        dVarC.B9(i, q.B.getInt(objCast, cVar2.C), bVarC);
                    } else if (c3 != 'J') {
                        field = cVar2.G;
                        if (field != null) {
                            object = field.get(objCast);
                        } else {
                            object = q.B.getObject(objCast, cVar2.C);
                        }
                        cVar = cVar2.F;
                        if (cVar != null) {
                            unsafe = q.B;
                            cls = cVar2.B;
                            if (cls == null) {
                                p99.d.Q("Required value was null.");
                                return;
                            } else {
                                Object objAllocateInstance2 = unsafe.allocateInstance(cls);
                                cVar.B(objAllocateInstance2, object);
                                object = objAllocateInstance2;
                            }
                        }
                        dVarQ = bVarC.Q(i);
                        if (z) {
                            dVarC.L(bVarC, i, dVarQ, object);
                        } else {
                            dVarQ.getClass();
                            dVarC.K(bVarC, i, dVarQ, object);
                        }
                    } else {
                        dVarC.N(bVarC, i, q.B.getLong(objCast, cVar2.C));
                    }
                } else {
                    Field field2 = cVar2.G;
                    Object object4 = field2 != null ? field2.get(objCast) : q.B.getObject(objCast, cVar2.C);
                    char c40 = dVar.C;
                    boolean zH = true;
                    if (c40 != 'n') {
                        if (c40 != 'z') {
                            zH = p70.q.H(object4, bVarC.R(dVar, objCast));
                        } else if (!p70.q.H(object4, Boolean.FALSE) && !p70.q.H(object4, 0)) {
                            zH = true;
                            if (!p70.q.H(object4, 0L)) {
                                zH = false;
                            }
                        }
                    } else if (object4 != null) {
                        zH = false;
                    }
                    if (zH) {
                        continue;
                    } else {
                        c3 = dVar.J;
                        if (c3 == 'D') {
                            dVarC.H(bVarC, i, Double.longBitsToDouble(q.B.getLong(objCast, cVar2.C)));
                        } else if (c3 == 'F') {
                            dVarC.R(bVarC, i, Float.intBitsToFloat(q.B.getInt(objCast, cVar2.C)));
                        } else if (c3 == 'T') {
                            Object object5 = q.B.getObject(objCast, cVar2.C);
                            object5.getClass();
                            dVarC.BD(bVarC, i, (String) object5);
                        } else if (c3 == 'Z') {
                            dVarC.BF(bVarC, i, q.B.getBoolean(objCast, cVar2.C));
                        } else if (c3 == 'I') {
                            dVarC.B9(i, q.B.getInt(objCast, cVar2.C), bVarC);
                        } else if (c3 != 'J') {
                            field = cVar2.G;
                            if (field != null) {
                                object = field.get(objCast);
                            } else {
                                object = q.B.getObject(objCast, cVar2.C);
                            }
                            cVar = cVar2.F;
                            if (cVar != null) {
                                unsafe = q.B;
                                cls = cVar2.B;
                                if (cls == null) {
                                    p99.d.Q("Required value was null.");
                                    return;
                                } else {
                                    Object objAllocateInstance3 = unsafe.allocateInstance(cls);
                                    cVar.B(objAllocateInstance3, object);
                                    object = objAllocateInstance3;
                                }
                            }
                            dVarQ = bVarC.Q(i);
                            if (z) {
                                dVarC.L(bVarC, i, dVarQ, object);
                            } else {
                                dVarQ.getClass();
                                dVarC.K(bVarC, i, dVarQ, object);
                            }
                        } else {
                            dVarC.N(bVarC, i, q.B.getLong(objCast, cVar2.C));
                        }
                    }
                }
            }
        }
        dVarC.F();
    }
}
