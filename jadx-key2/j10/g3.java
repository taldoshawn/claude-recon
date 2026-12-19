package j10;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class g3 {
    public final String B;
    public final ArrayList C;
    public final long D;
    public final Set F;
    public final Set G;
    public final LinkedHashSet H;
    public final String J;
    public final long K;
    public final long L;
    public final String M;
    public boolean N = false;

    public g3(String str, ArrayList arrayList, long j, Set set, Set set2, LinkedHashSet linkedHashSet, String str2, long j30, long j60, String str3) {
        this.B = str;
        this.C = arrayList;
        this.D = j;
        this.F = set;
        this.G = set2;
        this.H = linkedHashSet;
        this.J = str2;
        this.K = j30;
        this.L = j60;
        this.M = str3;
    }

    public final Set B() {
        return this.F;
    }

    public final Set C() {
        return this.G;
    }

    public final List D() {
        return this.C;
    }

    public final long F() {
        return this.L;
    }

    public final String G() {
        return this.B;
    }

    public final void H() {
        this.N = true;
    }
}
