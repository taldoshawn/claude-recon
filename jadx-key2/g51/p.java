package g51;

import g51.t.b;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import p70.b8;
import q13.bq;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final ConcurrentHashMap B = new ConcurrentHashMap(1024);

    public static final n B(Class cls) {
        ConcurrentHashMap concurrentHashMap = B;
        q09.d nVar = (q09.d) concurrentHashMap.get(cls);
        if (nVar == null) {
            nVar = new n(cls, null);
            q09.d dVar = (q09.d) concurrentHashMap.putIfAbsent(cls, nVar);
            if (dVar != null) {
                nVar = dVar;
            }
        }
        return (n) nVar;
    }

    public static final q09.d C(Class cls) throws IllegalAccessException {
        q09.d dVarF;
        ConcurrentHashMap concurrentHashMap = B;
        q09.d dVar = (q09.d) concurrentHashMap.get(cls);
        if (dVar != null) {
            return dVar;
        }
        t tVar = new t(cls);
        t.b bVar = tVar.new b(1);
        String str = tVar.D;
        char cCharAt = str.charAt(0);
        List list = tVar.C;
        if (cCharAt == 'E' || cCharAt == 'e') {
            Object[] enumConstants = cls.getEnumConstants();
            enumConstants.getClass();
            Enum[] enumArr = (Enum[]) enumConstants;
            if (str.charAt(0) == 'e') {
                dVarF = new c77.g((String) list.get(0), enumArr);
            } else {
                Annotation[] annotationArrB = bVar.B();
                int length = enumArr.length;
                String[] strArr = new String[length];
                int i = 0;
                while (i < length) {
                    int i24 = i + 1;
                    String lowerCase = (String) list.get(i24);
                    if (p70.q.H(lowerCase, "=")) {
                        lowerCase = null;
                    } else if (p70.q.H(lowerCase, "^")) {
                        lowerCase = enumArr[i].name().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    }
                    strArr[i] = lowerCase;
                    i = i24;
                }
                Annotation[][] annotationArr = new Annotation[enumArr.length][];
                while (bVar.F(',')) {
                    annotationArr[bVar.G() - '0'] = bVar.B();
                }
                dVarF = bq.F((String) list.get(0), enumArr, strArr, annotationArr, annotationArrB);
            }
        } else if (cCharAt == 'o') {
            String str2 = (String) list.get(0);
            Object obj = cls.getDeclaredField("INSTANCE").get(null);
            obj.getClass();
            dVarF = new c77.g(str2, obj, bVar.B());
        } else if (cCharAt != 's') {
            dVarF = new n(cls, tVar);
        } else {
            Annotation[] annotationArrB2 = bVar.B();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            while (bVar.B != t.this.D.length()) {
                Class clsH = bVar.H();
                arrayList.add(b8.B(clsH));
                arrayList2.add(bVar.F('=') ? bVar.C() : C(clsH));
            }
            dVarF = new q09.h((String) list.get(0), b8.B(cls), (p77.c[]) arrayList.toArray(new p77.c[0]), (q09.d[]) arrayList2.toArray(new q09.d[0]), annotationArrB2);
        }
        q09.d dVar2 = (q09.d) concurrentHashMap.putIfAbsent(cls, dVarF);
        return dVar2 == null ? dVarF : dVar2;
    }
}
