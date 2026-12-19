package g51;

import c89.cf;
import d09.k1;
import d09.z6;
import d71.bb;
import d71.bj;
import j18.bk7;
import j18.dn6;
import j18.ds1;
import j18.ds2;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import k09.gg;
import k32.bn;
import k32.bp;
import k32.c1;
import k32.c2;
import k32.cn;
import k32.cp;
import k32.ct;
import k32.cv;
import k32.cx;
import k32.cz;
import k32.d4;
import k32.d5;
import k32.d6;
import k32.d7;
import k32.df;
import k32.dg;
import k32.dm;
import k32.dn;
import k32.f1;
import k32.f2;
import k32.f3;
import k32.f5;
import k32.fl;
import k32.fm;
import k32.fn;
import k32.fq;
import p52.b2;
import q13.b4;
import q13.b8;
import q13.bc_;
import q13.bf;
import q13.bk;
import q13.c5;
import q13.x;
import q14.b7;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final Class B;
    public final List C;
    public final String D;
    public volatile Method F;

    public final class b {
        public int B;

        public b(int i) {
            this.B = i;
        }

        public final Annotation[] B() {
            Annotation[] annotationArr = new Annotation[0];
            while (F('@')) {
                Object objJ = J(null);
                objJ.getClass();
                annotationArr = (Annotation[]) p52.t.CV(annotationArr, (Annotation) objJ);
            }
            return annotationArr;
        }

        public final q09.d C() {
            Object objJ = J(null);
            objJ.getClass();
            return (q09.d) objJ;
        }

        public final void D() {
            char cG = G();
            if (cG != '#') {
                if (cG == '(' || cG == '?' || cG == '[') {
                    D();
                    return;
                }
                if (cG != 'm') {
                    if (cG == '{') {
                        for (int i = 0; i < 2; i++) {
                            D();
                        }
                        return;
                    }
                    return;
                }
            }
            this.B++;
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0017  */
        public final boolean F(char c) {
            boolean z;
            int i = this.B;
            t tVar = t.this;
            if (i != tVar.D.length()) {
                z = tVar.D.charAt(this.B) == c;
            }
            if (z) {
                this.B++;
            }
            return z;
        }

        public final char G() {
            String str = t.this.D;
            int i = this.B;
            this.B = i + 1;
            return str.charAt(i);
        }

        public final Class H() {
            t tVar = t.this;
            if (tVar.D.charAt(this.B) >= 192) {
                Object objJ = J(null);
                objJ.getClass();
                return (Class) objJ;
            }
            this.B++;
            Class<?> type = tVar.B.getDeclaredField(q.B(G() - '0')).getType();
            type.getClass();
            return type;
        }

        public final Object J(Class cls) {
            char cG = G();
            t tVar = t.this;
            if (cG == '#') {
                return tVar.B(G() - '0', null);
            }
            if (cG == '(') {
                return new q13.g(C(), (byte) 1);
            }
            if (cG == '?') {
                return q10.b.C(C());
            }
            if (cG == 'D') {
                return x.B;
            }
            if (cG == 'F') {
                return b4.B;
            }
            if (cG == 'M') {
                if (cls != null) {
                    return p.C(cls);
                }
                p99.d.Q("Required value was null.");
                return null;
            }
            if (cG == 'T') {
                return c5.B;
            }
            if (cG == 'm') {
                Class<?> type = tVar.B.getDeclaredField(q.B(G() - '0')).getType();
                type.getClass();
                return p.C(type);
            }
            if (cG == '{') {
                return new bf(C(), C());
            }
            if (cG == 'I') {
                return bc_.B;
            }
            if (cG == 'J') {
                return bk.B;
            }
            if (cG == 'Z') {
                return q13.k.B;
            }
            if (cG == '[') {
                return new q13.g(C(), (byte) 0);
            }
            int i = cG - 192;
            ConcurrentHashMap concurrentHashMap = p.B;
            switch (i) {
                case 0:
                    return q14.r.B;
                case 1:
                    return new c75.b("type");
                case 2:
                    return c77.b.B;
                case 3:
                    return cv.class;
                case 4:
                    return c77.c.B;
                case 5:
                    return ct.B;
                case 6:
                    return b8.B;
                case 7:
                    return d4.B;
                case 8:
                    return d5.class;
                case 9:
                    return bn.B;
                case 10:
                    return bp.class;
                case 11:
                    return cn.B;
                case 12:
                    return b7.B;
                case 13:
                    return k32.b.B;
                case 14:
                    return new c75.b("state");
                case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                    return dn.class;
                case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                    return dm.B;
                case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                    return c1.H;
                case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                    return f5.class;
                case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                    return f3.B;
                case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                    return cp.class;
                case 21:
                    return k32.c.class;
                case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                    return gg.B;
                case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                    return cx.B;
                case 24:
                    return c2.class;
                case 25:
                    return cz.class;
                case 26:
                    return d7.class;
                case 27:
                    return d6.B;
                case 28:
                    return bj.B;
                case 29:
                    return df.B;
                case 30:
                    return dg.class;
                case 31:
                    return new c75.b("status");
                case 32:
                    return f2.class;
                case 33:
                    return f1.B;
                case 34:
                    return z6.F;
                case 35:
                    return k1.F;
                case 36:
                    return k26.b8.class;
                case 37:
                    return d08.cv.F;
                case 38:
                    return k26.b7.B;
                case 39:
                    return bk7.B;
                case 40:
                    return dn6.B;
                case 41:
                    return fm.class;
                case 42:
                    return fl.B;
                case 43:
                    return new c75.b("kind");
                case 44:
                    return bb.F;
                case 45:
                    return ds1.B;
                case 46:
                    return fq.class;
                case 47:
                    return fn.B;
                case 48:
                    return cf.B;
                case 49:
                    return ds2.class;
                case 50:
                    return new c75.b("template_key");
                default:
                    return q14.bb.B;
            }
        }
    }

    public t(Class cls) throws IllegalAccessException {
        this.B = cls;
        Object obj = cls.getDeclaredField("a").get(null);
        obj.getClass();
        List listDQ = p79.x.DQ((String) obj, new char[]{'\n'}, 0, 6);
        this.C = listDQ;
        this.D = (String) b2.CC(listDQ);
    }

    public final Object B(int i, Object obj) {
        Method declaredMethod = this.F;
        if (declaredMethod == null) {
            declaredMethod = this.B.getDeclaredMethod("a", Integer.TYPE, Object.class);
            this.F = declaredMethod;
        }
        try {
            return declaredMethod.invoke(null, Integer.valueOf(i), obj);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            targetException.getClass();
            throw targetException;
        }
    }
}
