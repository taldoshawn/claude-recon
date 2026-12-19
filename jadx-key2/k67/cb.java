package k67;

import j83.xc;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class cb {
    public final boolean B;
    public fb D;
    public dg F;
    public final d5.dl C = new d5.dl(0);
    public final LinkedHashMap G = new LinkedHashMap();
    public final ArrayList H = new ArrayList();

    public cb(boolean z) {
        this.B = z;
    }

    public final Object B(p93.cg cgVar, xc xcVar) throws Throwable {
        Object obj;
        Object obj2 = xcVar.CJ;
        boolean z = xcVar.CH;
        ArrayList arrayList = this.H;
        if (z) {
            obj = xcVar.CG;
            try {
                p51.j.F(obj2);
                arrayList.remove(obj);
                return p51.b2.B;
            } catch (Throwable th) {
                th = th;
                arrayList.remove(obj);
                throw th;
            }
        }
        p51.j.F(obj2);
        obj = new Object();
        arrayList.add(obj);
        try {
            j24.cx cxVar = new j24.cx(this, obj, (byte) 28);
            xcVar.CG = obj;
            xcVar.CH = true;
            Object objB = cgVar.B(cxVar, xcVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
            arrayList.remove(obj);
            return p51.b2.B;
        } catch (Throwable th2) {
            th = th2;
            arrayList.remove(obj);
            throw th;
        }
    }
}
