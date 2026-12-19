package com.anthropic.claude.sentry;

import f04.f0;
import h9.cx;
import h9.cz;
import h9.d5;
import j01.bq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p52.b2;
import p52.b3;
import p69.g;
import p69.j;
import p70.b8;
import p78.t;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final void B(Throwable th, p69.b bVar, g gVar) {
        List listCB = t.CB(t.C8(t.BZ(th, new bq((byte) 19)), 8));
        Iterable iterable = (Iterable) bVar.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            Throwable th2 = (Throwable) obj;
            if (!listCB.isEmpty()) {
                Iterator it = listCB.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((Throwable) it.next()) != th2);
            }
            arrayList.add(obj);
        }
        List listDJ = b2.DJ(arrayList, 3);
        Throwable th3 = (Throwable) b2.C3(listDJ);
        gVar.invoke(th3 != null ? k30.b.V(b8.B(th3.getClass())) : "none");
        List listB1 = l58.b.B1(th);
        if (!listB1.isEmpty()) {
            Iterator it2 = listB1.iterator();
            while (it2.hasNext()) {
                if (((Throwable) it2.next()) instanceof HeldCompositionError) {
                    return;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(b3.B5(listDJ, 10));
        Iterator it3 = listDJ.iterator();
        while (it3.hasNext()) {
            arrayList2.add(f0.BW((Throwable) it3.next(), new j() { // from class: com.anthropic.claude.sentry.b
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    return new HeldCompositionError(k30.b.V((p77.c) obj2).concat(" (message removed)"), (Throwable) obj3);
                }
            }));
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            th.addSuppressed((Throwable) obj2);
        }
    }

    public static final ArrayList C() {
        Iterable iterable = (Iterable) d5.B7.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            cx cxVar = (cx) ((cz) it.next()).B.B0.getValue();
            Throwable thB = cxVar != null ? cxVar.B() : null;
            if (thB != null) {
                arrayList.add(thB);
            }
        }
        return arrayList;
    }
}
