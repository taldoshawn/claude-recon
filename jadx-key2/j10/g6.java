package j10;

import j18.cc3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class g6 {
    public final p69.b B = new j02.l(20);
    public final AtomicReference C = new AtomicReference(new j02.l(22));
    public final d08.bn D;

    public g6(g34.d dVar) {
        this.D = dVar != null ? dVar.B(new i99.cj((Object) this, (byte) 7)) : null;
    }

    public static boolean C(g3 g3Var, String str) {
        return j77.z.C0(g3Var.G()).equals(j77.z.C0(str));
    }

    public final boolean B(String str) {
        Collection collection = (List) ((p69.b) this.C.get()).invoke();
        if (collection == null) {
            collection = p52.b9.CF;
        }
        if (collection.isEmpty()) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (C((g3) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public final void D(g3 g3Var) {
        Object obj;
        List listDK;
        boolean zBooleanValue = ((Boolean) this.B.invoke()).booleanValue();
        AtomicReference atomicReference = this.C;
        if (!zBooleanValue) {
            atomicReference.set(new j02.l((byte) 21));
            return;
        }
        if (((ArrayList) g3Var.D()).size() <= 1000) {
            List listD = g3Var.D();
            if (!((ArrayList) listD).isEmpty()) {
                ArrayList arrayList = (ArrayList) listD;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (i94.cs.BZ((cc3) obj2)) {
                        return;
                    }
                }
            }
            List listD2 = g3Var.D();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = (ArrayList) listD2;
            int size2 = arrayList3.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj3 = arrayList3.get(i24);
                i24++;
                if (!g3Var.C().contains((cc3) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            if (m.K(arrayList2, g3Var.B()).isEmpty()) {
                p52.b9 b9Var = p52.b9.CF;
                if (i94.cs.BF(g3Var, b9Var)) {
                    return;
                }
                do {
                    obj = atomicReference.get();
                    List list = (List) ((p69.b) obj).invoke();
                    if (list == null) {
                        list = b9Var;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : list) {
                        if (!C((g3) obj4, g3Var.G())) {
                            arrayList4.add(obj4);
                        }
                    }
                    listDK = p52.b2.DK(arrayList4, 2);
                    g3Var.H();
                } while (!i97.bj.J(atomicReference, obj, i94.cs.BC(p52.b2.D0(listDK, g3Var))));
            }
        }
    }

    public final g3 F(String str, boolean z) {
        AtomicReference atomicReference;
        Object obj;
        p69.b bVar;
        ArrayList arrayList;
        Object next;
        do {
            atomicReference = this.C;
            obj = atomicReference.get();
            bVar = (p69.b) obj;
            Iterable iterable = (List) bVar.invoke();
            if (iterable == null) {
                iterable = p52.b9.CF;
            }
            arrayList = new ArrayList();
            for (Object obj2 : iterable) {
                if (!C((g3) obj2, str)) {
                    arrayList.add(obj2);
                }
            }
        } while (!i97.bj.J(atomicReference, obj, i94.cs.BC(arrayList)));
        List list = (List) bVar.invoke();
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!C((g3) next, str));
        g3 g3Var = (g3) next;
        if (g3Var == null || !z) {
            return null;
        }
        return g3Var;
    }
}
