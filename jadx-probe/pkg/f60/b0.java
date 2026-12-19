package f60;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        List list = b1.B;
        return Integer.valueOf(list.indexOf(((g59.m) obj).B)).compareTo(Integer.valueOf(list.indexOf(((g59.m) obj2).B)));
    }
}
