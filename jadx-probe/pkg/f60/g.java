package f60;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends g51.c implements h {
    public final List B;
    public final List C;
    public final String D;
    public final Set F;

    public g(List list, List list2, String str, Set set) {
        this.B = list;
        this.C = list2;
        this.D = str;
        this.F = set;
    }

    public static g B38(g gVar, ArrayList arrayList, String str, HashSet hashSet, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = gVar.B;
        }
        List list2 = gVar.C;
        if ((i & 4) != 0) {
            str = gVar.D;
        }
        Set set = hashSet;
        if ((i & 8) != 0) {
            set = gVar.F;
        }
        return new g(list, list2, str, set);
    }

    public final List B39() {
        return this.C;
    }

    public final String B40() {
        return this.D;
    }

    public final List B41() {
        return this.B;
    }

    public final String toString() {
        return "Whole";
    }

    public /* synthetic */ g(String str, ArrayList arrayList, ArrayList arrayList2) {
        this((List) arrayList, (List) arrayList2, str, (Set) p52.bc_.CF);
    }

    public /* synthetic */ g(ArrayList arrayList, ArrayList arrayList2, String str, Set set) {
        this((List) arrayList, (List) arrayList2, str, set);
    }
}
