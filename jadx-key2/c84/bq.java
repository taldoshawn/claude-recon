package c84;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class bq {
    public final j4.b1 B = new j4.b1();

    public final Collection B(ArrayList arrayList, String str) {
        int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            linkedHashMap.put(obj, new bp(str));
        }
        this.B.putAll(linkedHashMap);
        return linkedHashMap.values();
    }
}
