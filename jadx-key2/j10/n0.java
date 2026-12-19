package j10;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 extends g51.c implements n2 {
    public final List B;
    public final boolean C;
    public final String D;
    public final List F;
    public final String G;
    public final n3 H;
    public final mz J;

    public n0(int i, String str, String str2, List list) {
        boolean z = (i & 2) == 0;
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 16) != 0 ? null : str2;
        this.B = list;
        this.C = z;
        this.D = str;
        this.F = null;
        this.G = str2;
    }

    public final String B38() {
        return this.G;
    }
}
