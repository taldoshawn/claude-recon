package j10;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class mn implements Comparator {
    public final /* synthetic */ byte CF;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.CF) {
            case 0:
                return p55.c.C((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 1:
                return Integer.valueOf(((ql) obj).F).compareTo(Integer.valueOf(((ql) obj2).F));
            default:
                return Integer.valueOf(((ql) obj).F).compareTo(Integer.valueOf(((ql) obj2).F));
        }
    }
}
