package f89;

import d98.d07;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends g51.c {
    public final List B;
    public final boolean C;
    public final String D;
    public final int F;
    public final d07 G;

    public d(List list, boolean z, String str, int i, d07 d07Var) {
        this.B = list;
        this.C = z;
        this.D = str;
        this.F = i;
        this.G = d07Var;
    }

    public static d B38(d dVar, d07 d07Var) {
        return new d(dVar.B, dVar.C, dVar.D, dVar.F, d07Var);
    }

    public final d07 B39() {
        return this.G;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000c  */
    public final boolean B40(List list, int i, int i24, boolean z, String str, int i39) {
        boolean zEquals;
        if (this.C == z) {
            String str2 = this.D;
            if (str2 == null) {
                zEquals = true;
                if (str != null) {
                    zEquals = false;
                }
            } else if (str != null) {
                zEquals = str2.equals(str);
            } else {
                zEquals = false;
            }
            if (!zEquals || this.F != i39 || this.B.size() != i24 - i) {
                return false;
            }
            int size = this.B.size();
            for (int i100 = 0; i100 < size; i100++) {
                if (this.B.get(i100) != list.get(i + i100)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public /* synthetic */ d(List list, boolean z, String str, int i, d07 d07Var, int i24) {
        this(list, z, str, i, d07Var);
    }
}
