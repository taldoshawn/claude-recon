package d37;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class f8 {
    public static boolean B = true;
    public static int C = -1;
    public static WeakReference D;
    public static final WeakHashMap F = new WeakHashMap();
    public static final WeakHashMap G = new WeakHashMap();
    public static WeakReference H;
    public static p51.q J;

    public static final k2.f B(n4.bn bnVar, int i) {
        k3.l lVar;
        p51.q qVar = J;
        if (qVar != null) {
            int iIntValue = ((Number) qVar.CF).intValue();
            int iIntValue2 = ((Number) qVar.CG).intValue();
            if (i != iIntValue && i != iIntValue2 - 1) {
                qVar = null;
            }
            if (qVar != null && (lVar = (k3.l) qVar.CH) != null) {
                return lVar.K();
            }
        }
        return bnVar.C(i);
    }

    public static final k3.l C(n4.bn bnVar, int i, int i24) {
        k3.l lVar;
        if (!B) {
            k3.l lVarP = bnVar.P(i, i24);
            J = null;
            return lVarP;
        }
        synchronized (F) {
            try {
                HashMap mapD = D(bnVar);
                Long lValueOf = Long.valueOf((((long) i) << 32) | ((long) i24));
                Object objP = mapD.get(lValueOf);
                if (objP == null) {
                    objP = bnVar.P(i, i24);
                    mapD.put(lValueOf, objP);
                }
                lVar = (k3.l) objP;
            } catch (Throwable th) {
                throw th;
            }
        }
        J = new p51.q(Integer.valueOf(i), Integer.valueOf(i24), lVar);
        return j77.f5.BB(lVar);
    }

    public static HashMap D(n4.bn bnVar) {
        n4.w wVar = bnVar.C;
        WeakHashMap weakHashMap = F;
        Object obj = weakHashMap.get(wVar);
        Object obj2 = obj;
        if (obj == null) {
            String str = bnVar.B.B.CG;
            WeakHashMap weakHashMap2 = G;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(str);
            if (weakReference == null) {
                weakReference = H;
            }
            n4.bn bnVar2 = weakReference != null ? (n4.bn) weakReference.get() : null;
            int iN = bnVar2 != null ? p26.p.N(bnVar, bnVar2) : 0;
            WeakReference weakReference2 = new WeakReference(bnVar);
            weakHashMap2.put(str, weakReference2);
            H = weakReference2;
            Map map = (Map) weakHashMap.get(bnVar2 != null ? bnVar2.C : null);
            if (map == null) {
                map = p52.bb.CF;
            }
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((int) ((Number) entry.getKey()).longValue()) < iN) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
            weakHashMap.put(wVar, map2);
            obj2 = map2;
        }
        return (HashMap) obj2;
    }
}
