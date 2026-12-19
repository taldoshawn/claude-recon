package e32;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class qx extends g51.c {
    public final String B;
    public final qn C;
    public final List D;
    public final List F;

    public qx(String str, qn qnVar, ArrayList arrayList, ArrayList arrayList2) {
        this.B = str;
        this.C = qnVar;
        this.D = arrayList;
        this.F = arrayList2;
    }

    public final ArrayList B38() {
        return p52.b2.CZ(p52.v.V(this.C), this.D);
    }

    public final ArrayList B39() {
        List listS = p52.v.S(this.B);
        ArrayList arrayListB38 = B38();
        ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListB38, 10));
        int size = arrayListB38.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB38.get(i);
            i++;
            arrayList.add(((qn) obj).B);
        }
        ArrayList arrayListCZ = p52.b2.CZ(listS, arrayList);
        List list = this.F;
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((qp) it.next()).B);
        }
        return p52.b2.CZ(arrayListCZ, arrayList2);
    }

    public final qn B40() {
        return this.C;
    }

    public final String getTitle() {
        return this.B;
    }
}
