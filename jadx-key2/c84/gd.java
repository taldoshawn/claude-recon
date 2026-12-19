package c84;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class gd extends g51.c {
    public static final gd JX = new gd((Map) null, (Boolean) null, (String) null, (String) null, (String) null, 63);
    public final Map B;
    public final Boolean C;
    public final String D;
    public final String F;
    public final String G;
    public final n H;

    public /* synthetic */ gd(Map map, Boolean bool, String str, String str2, String str3, int i) {
        this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (n) null);
    }

    public static gd B38(gd gdVar, Map map, Boolean bool, String str, String str2, String str3, n nVar, int i) {
        if ((i & 1) != 0) {
            map = gdVar.B;
        }
        if ((i & 2) != 0) {
            bool = gdVar.C;
        }
        if ((i & 4) != 0) {
            str = gdVar.D;
        }
        if ((i & 8) != 0) {
            str2 = gdVar.F;
        }
        if ((i & 16) != 0) {
            str3 = gdVar.G;
        }
        if ((i & 32) != 0) {
            nVar = gdVar.H;
        }
        gdVar.getClass();
        return new gd(map, bool, str, str2, str3, nVar);
    }

    public gd(Map map, Boolean bool, String str, String str2, String str3, n nVar) {
        this.B = map;
        this.C = bool;
        this.D = str;
        this.F = str2;
        this.G = str3;
        this.H = nVar;
    }
}
