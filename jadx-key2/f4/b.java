package f4;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements m1.c7 {
    public static final b B = new b();

    @Override // m1.c7
    public final m1.c8 C(m1.cc ccVar, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iH = 0;
        while (iH < size) {
            iH = e8.l.H((m1.c6) list.get(iH), j, arrayList, iH, 1);
        }
        return ccVar.C7(o6.b.M(j), o6.b.L(j), p52.bb.CF, new c55.r(arrayList, (byte) 19));
    }
}
