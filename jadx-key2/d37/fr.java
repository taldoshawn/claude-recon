package d37;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class fr implements h9.dq {
    public final p69.b CF;
    public volatile p51.k CG;

    public fr(p69.b bVar) {
        this.CF = bVar;
    }

    @Override // h9.dq
    public final Object getValue() {
        boolean zEquals;
        p51.k kVar = this.CG;
        if (kVar != null) {
            Object obj = kVar.CF;
            ArrayList arrayList = (ArrayList) kVar.CG;
            if (arrayList == null || !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    p51.k kVar2 = (p51.k) obj2;
                    h9.dq dqVar = (h9.dq) kVar2.CF;
                    Object obj3 = kVar2.CG;
                    Object value = dqVar.getValue();
                    if (value == null) {
                        value = p51.b2.B;
                    }
                    if (obj3 instanceof WeakReference) {
                        zEquals = true;
                        if (value != ((WeakReference) obj3).get()) {
                            zEquals = false;
                        }
                    } else {
                        zEquals = value.equals(obj3);
                    }
                    if (!zEquals) {
                    }
                }
            }
            return obj;
        }
        ArrayList arrayList2 = new ArrayList();
        p70.b2 b2Var = new p70.b2();
        b2Var.CF = true;
        Object objD = j4.k.D(new b7.j(b2Var, arrayList2, (byte) 10), this.CF);
        p51.k kVar3 = new p51.k(objD, arrayList2);
        if (!b2Var.CF) {
            kVar3 = null;
        }
        this.CG = kVar3;
        return objD;
    }
}
