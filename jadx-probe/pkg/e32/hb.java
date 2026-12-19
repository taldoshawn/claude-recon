package e32;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class hb extends g51.c {
    public final String B;
    public final String C;
    public final Set D;
    public final Set F;
    public final h7 G;
    public final boolean H;

    public hb(String str, String str2, Set set, Set set2, h7 h7Var, boolean z) {
        this.B = str;
        this.C = str2;
        this.D = set;
        this.F = set2;
        this.G = h7Var;
        this.H = z;
    }

    public static hb B38(hb hbVar, int i) {
        String str = hbVar.B;
        String str2 = hbVar.C;
        Set set = hbVar.D;
        Set set2 = hbVar.F;
        h7 h7Var = (i & 16) != 0 ? hbVar.G : null;
        boolean z = (i & 32) != 0 ? hbVar.H : true;
        hbVar.getClass();
        return new hb(str, str2, set, set2, h7Var, z);
    }

    public final Set B39() {
        return this.D;
    }

    public final boolean B40() {
        return this.H;
    }

    public final String B41() {
        return this.B;
    }

    public final h7 B42() {
        return this.G;
    }

    public final String getText() {
        return this.C;
    }

    public /* synthetic */ hb(String str, String str2, HashSet hashSet, HashSet hashSet2, h7 h7Var) {
        this(str, str2, hashSet, hashSet2, h7Var, false);
    }
}
