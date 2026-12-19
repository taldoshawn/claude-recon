package e32;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class qm {
    public static final AtomicReference B;
    public static final AtomicReference C;

    static {
        p52.bb bbVar = p52.bb.CF;
        B = new AtomicReference(bbVar);
        C = new AtomicReference(bbVar);
    }

    public static String B(String str) {
        return (String) ((Map) B.get()).get(new k32.cp(str));
    }

    public static String C(String str) {
        String strB = B(str);
        return strB == null ? (String) ((Map) C.get()).get(new k32.cp(str)) : strB;
    }

    public static void D(AtomicReference atomicReference, String str, String str2) {
        while (true) {
            Object obj = atomicReference.get();
            Map mapBL = p52.bk.BL((Map) obj, new p51.k(new k32.cp(str), str2));
            if (mapBL.size() > 32) {
                mapBL = p52.bk.BF(mapBL, p52.b2.C0(mapBL.keySet()));
            }
            while (!atomicReference.compareAndSet(obj, mapBL)) {
                if (atomicReference.get() != obj) {
                }
            }
            return;
        }
    }

    public static void F(String str, String str2) {
        D(B, str, str2);
    }

    public static void G(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e38.bg bgVar = (e38.bg) obj;
            D(C, bgVar.C.B, bgVar.BM());
        }
    }
}
