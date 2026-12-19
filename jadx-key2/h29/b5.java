package h29;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class b5 implements Comparator {
    public final /* synthetic */ byte CF;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.CF) {
            case 0:
                return p55.c.C((Integer) ((Map.Entry) obj).getValue(), (Integer) ((Map.Entry) obj2).getValue());
            default:
                return Float.valueOf(((d00.bk) obj).C).compareTo(Float.valueOf(((d00.bk) obj2).C));
        }
    }
}
