package e32;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class hw implements Comparator {
    public final /* synthetic */ byte CF;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.CF) {
            case 0:
                break;
        }
        return p55.c.C((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
    }
}
