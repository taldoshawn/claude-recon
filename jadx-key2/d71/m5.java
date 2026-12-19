package d71;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class m5 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Boolean.valueOf(((r) obj2).D).compareTo(Boolean.valueOf(((r) obj).D));
    }
}
