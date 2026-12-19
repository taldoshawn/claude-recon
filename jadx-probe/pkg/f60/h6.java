package f60;

import f88.kx;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class h6 extends g51.c {
    public final String B;
    public final String C;
    public final String D;
    public final String F;
    public final boolean G;
    public final List H;
    public final List J;
    public final String K;
    public final gd L;
    public final kx M;
    public final c84.bn N;
    public final fb P;
    public final boolean Q;

    public /* synthetic */ h6(String str, String str2, String str3, String str4, boolean z, ArrayList arrayList, List list, String str5, gd gdVar, c84.bn bnVar, boolean z8, int i) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? false : z, arrayList, (i & 64) != 0 ? p52.b9.CF : list, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : gdVar, null, bnVar, null, z8);
    }

    public static h6 B38(h6 h6Var, kx kxVar, fb fbVar, int i) {
        String str = h6Var.B;
        String str2 = h6Var.C;
        String str3 = h6Var.D;
        String str4 = h6Var.F;
        boolean z = h6Var.G;
        List list = h6Var.H;
        List list2 = h6Var.J;
        String str5 = h6Var.K;
        gd gdVar = h6Var.L;
        if ((i & 512) != 0) {
            kxVar = h6Var.M;
        }
        c84.bn bnVar = h6Var.N;
        if ((i & 2048) != 0) {
            fbVar = h6Var.P;
        }
        boolean z8 = h6Var.Q;
        h6Var.getClass();
        return new h6(str, str2, str3, str4, z, list, list2, str5, gdVar, kxVar, bnVar, fbVar, z8);
    }

    public final c84.bn B39() {
        return this.N;
    }

    public final gd B40() {
        return this.L;
    }

    public final fb B41() {
        return this.P;
    }

    public final boolean B42() {
        return this.G;
    }

    public final kx B43() {
        return this.M;
    }

    public final String B44() {
        return this.F;
    }

    public final List B45() {
        return this.J;
    }

    public final List B46() {
        return this.H;
    }

    public final boolean B47() {
        return this.Q;
    }

    public final String NR() {
        return this.D;
    }

    public final String S7() {
        return this.B;
    }

    public h6(String str, String str2, String str3, String str4, boolean z, List list, List list2, String str5, gd gdVar, kx kxVar, c84.bn bnVar, fb fbVar, boolean z8) {
        this.B = str;
        this.C = str2;
        this.D = str3;
        this.F = str4;
        this.G = z;
        this.H = list;
        this.J = list2;
        this.K = str5;
        this.L = gdVar;
        this.M = kxVar;
        this.N = bnVar;
        this.P = fbVar;
        this.Q = z8;
    }
}
