package g51;

import java.lang.reflect.Field;
import java.util.Comparator;
import p79.x;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String name = ((Field) obj).getName();
        name.getClass();
        String strDB = x.DB(name, 2, ' ');
        String name2 = ((Field) obj2).getName();
        name2.getClass();
        return p55.c.C(strDB, x.DB(name2, 2, ' '));
    }
}
