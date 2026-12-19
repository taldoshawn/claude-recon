package j10;

import j18.cc0;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gn {
    public final AtomicReference B = new AtomicReference(p52.bb.CF);

    public final void B(String str) {
        Map map;
        j18.q8 q8Var;
        p52.b9 b9Var = p52.b9.CF;
        cc0.b bVar = new cc0.b(str, "cancelled", null, null, null, b9Var, b9Var, null);
        loop0: while (true) {
            AtomicReference atomicReference = this.B;
            Object obj = atomicReference.get();
            map = (Map) obj;
            p51.k kVar = (p51.k) map.get(str);
            Map mapBF = map;
            if (kVar != null && (q8Var = (j18.q8) kVar.CF) != null && (q8Var instanceof j18.pv)) {
                mapBF = p52.bk.BF(map, str);
            }
            do {
                if (atomicReference.compareAndSet(obj, mapBF)) {
                    break loop0;
                }
            } while (atomicReference.get() == obj);
        }
        p51.k kVar2 = (p51.k) map.get(str);
        if (kVar2 != null) {
            if (!(((j18.q8) kVar2.CF) instanceof j18.pv)) {
                kVar2 = null;
            }
            if (kVar2 != null) {
                ((p90.b0) ((p90.z) kVar2.CG)).C5(bVar);
            }
        }
    }

    public final void C(String str, j18.q8 q8Var, p90.b0 b0Var) {
        while (true) {
            AtomicReference atomicReference = this.B;
            Object obj = atomicReference.get();
            Map mapBL = p52.bk.BL((Map) obj, new p51.k(str, new p51.k(q8Var, b0Var)));
            while (!atomicReference.compareAndSet(obj, mapBL)) {
                if (atomicReference.get() != obj) {
                }
            }
            return;
        }
    }

    public final p51.k D(String str) {
        while (true) {
            AtomicReference atomicReference = this.B;
            Object obj = atomicReference.get();
            Map map = (Map) obj;
            Map mapBF = p52.bk.BF(map, str);
            while (!atomicReference.compareAndSet(obj, mapBF)) {
                if (atomicReference.get() != obj) {
                }
            }
            return (p51.k) map.get(str);
        }
    }
}
