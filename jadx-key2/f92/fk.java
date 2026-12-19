package f92;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fk extends p70.n implements p69.g {
    public static final fk CF = new fk(1, null, "", "53deffec119a", 1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v3, types: [p52.b9] */
    @Override // p69.g
    public final Object invoke(Object obj) {
        ?? arrayList;
        bl blVar = (bl) obj;
        int iD = blVar.D();
        if (iD == 0) {
            arrayList = p52.b9.CF;
        } else {
            arrayList = new ArrayList(iD);
            do {
                arrayList.add(new gz(blVar.L(), blVar.K(), blVar.M(), blVar.M(), blVar.B()));
                iD--;
            } while (iD > 0);
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new k32.z(((gz) it.next()).B));
        }
        Set setDZ = p52.b2.DZ(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = ((gz) it2.next()).C;
            if (str == null) {
                str = null;
            }
            k32.z zVar = str != null ? new k32.z(str) : null;
            if (zVar != null) {
                arrayList3.add(zVar);
            }
        }
        Set setDZ2 = p52.b2.DZ(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p52.b7.BB(arrayList4, ((gz) it3.next()).F);
        }
        ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayList4, 10));
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList4.get(i);
            i++;
            arrayList5.add(new k32.dq((String) obj2));
        }
        Set setDZ3 = p52.b2.DZ(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (((gz) obj3).D) {
                arrayList6.add(obj3);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        int size2 = arrayList6.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj4 = arrayList6.get(i24);
            i24++;
            String str2 = ((gz) obj4).C;
            if (str2 == null) {
                str2 = null;
            }
            k32.z zVar2 = str2 != null ? new k32.z(str2) : null;
            if (zVar2 != null) {
                arrayList7.add(zVar2);
            }
        }
        Set setDZ4 = p52.b2.DZ(arrayList7);
        ArrayList arrayList8 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            p52.b7.BB(arrayList8, ((gz) it4.next()).G);
        }
        ArrayList arrayList9 = new ArrayList(p52.b3.B5(arrayList8, 10));
        int size3 = arrayList8.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj5 = arrayList8.get(i39);
            i39++;
            arrayList9.add(new k32.dq((String) obj5));
        }
        return new c79.dp(setDZ, setDZ2, setDZ3, setDZ4, p52.b2.DZ(arrayList9));
    }
}
