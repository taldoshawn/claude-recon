package f60;

import f88.m3;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fw extends g51.c {
    public final List B;
    public final List C;
    public final Boolean D;
    public final Boolean F;
    public final String G;
    public final String H;
    public final String J;
    public final Long K;
    public final m3 L;
    public final String M;
    public final String N;
    public final boolean P;
    public final Long Q;
    public final String R;
    public final String S;
    public final boolean T;
    public final boolean V;

    public /* synthetic */ fw(List list, List list2, Boolean bool, Boolean bool2, String str, String str2, String str3, Long l, m3 m3Var, String str4, String str5, Long l52, String str6, boolean z, boolean z8, int i) {
        this(list, list2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : str, str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : l, m3Var, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : str5, (i & 2048) == 0, (i & 4096) != 0 ? null : l52, null, (i & 16384) != 0 ? null : str6, (32768 & i) != 0 ? false : z, (65536 & i) != 0 ? false : z8);
    }

    public static fw B38(fw fwVar, List list, String str, int i) {
        if ((i & 1) != 0) {
            list = fwVar.B;
        }
        List list2 = fwVar.C;
        Boolean bool = fwVar.D;
        Boolean bool2 = fwVar.F;
        String str2 = fwVar.G;
        String str3 = fwVar.H;
        String str4 = fwVar.J;
        Long l = fwVar.K;
        m3 m3Var = fwVar.L;
        String str5 = fwVar.M;
        String str6 = fwVar.N;
        boolean z = fwVar.P;
        Long l52 = fwVar.Q;
        if ((i & 8192) != 0) {
            str = fwVar.R;
        }
        String str7 = fwVar.S;
        boolean z8 = fwVar.T;
        boolean z10 = fwVar.V;
        fwVar.getClass();
        return new fw(list, list2, bool, bool2, str2, str3, str4, l, m3Var, str5, str6, z, l52, str, str7, z8, z10);
    }

    public fw(List list, List list2, Boolean bool, Boolean bool2, String str, String str2, String str3, Long l, m3 m3Var, String str4, String str5, boolean z, Long l52, String str6, String str7, boolean z8, boolean z10) {
        this.B = list;
        this.C = list2;
        this.D = bool;
        this.F = bool2;
        this.G = str;
        this.H = str2;
        this.J = str3;
        this.K = l;
        this.L = m3Var;
        this.M = str4;
        this.N = str5;
        this.P = z;
        this.Q = l52;
        this.R = str6;
        this.S = str7;
        this.T = z8;
        this.V = z10;
    }
}
