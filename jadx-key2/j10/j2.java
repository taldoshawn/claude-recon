package j10;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface j2 {
    static /* synthetic */ Object CZ(j2 j2Var, String str, String str2, String str3, String str4, Map map, String str5, p58.f fVar, int i) {
        if ((i & 16) != 0) {
            map = p52.bb.CF;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        return j2Var.L(str, str2, str3, str4, map, str5, fVar);
    }

    Object B(String str, String str2, String str3, String str4, f52.b0 b0Var);

    Object BG(String str, p58.f fVar);

    Object BS(String str, p58.f fVar);

    Object CR(String str, String str2, String str3, p58.f fVar);

    Object DZ(String str, String str2, i97.l3 l3Var);

    Object F6(String str, String str2, String str3, String str4, Map map, p58.f fVar);

    Object FF(String str, String str2, String str3, String str4, String str5, p58.f fVar);

    Object GF(String str, String str2, p58.f fVar);

    Object L(String str, String str2, String str3, String str4, Map map, String str5, p58.f fVar);
}
