package j10;

import j18.b45;
import j18.bn9;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface k3 {
    public static final k2 B = k2.B;

    static Object B(k3 k3Var, String str, boolean z, Map map, boolean z8, String str2, String str3, boolean z10, String str4, boolean z11, String str5, String str6, String str7, bn9 bn9Var, g51.f fVar, int i) {
        if ((i & 4) != 0) {
            map = p52.bb.CF;
        }
        if ((i & 8) != 0) {
            z8 = false;
        }
        if ((i & 64) != 0) {
            z10 = false;
        }
        if ((i & 128) != 0) {
            str4 = null;
        }
        if ((i & 512) != 0) {
            str5 = null;
        }
        if ((i & 1024) != 0) {
            str6 = null;
        }
        if ((i & 2048) != 0) {
            str7 = null;
        }
        if ((i & 4096) != 0) {
            bn9Var = null;
        }
        l6 l6Var = (l6) k3Var;
        l6Var.getClass();
        return l6Var.BH(str, z, map, z8, str2, str3, z10, str4, z11, str5, str6, str7, bn9Var, new l1(l6Var, fVar, (byte) 4));
    }

    static Object C(k3 k3Var, String str, boolean z, b45 b45Var, Map map, String str2, String str3, String str4, g51.f fVar, int i) {
        boolean z8 = (i & 4) == 0;
        if ((i & 8) != 0) {
            b45Var = null;
        }
        if ((i & 16) != 0) {
            map = null;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        l6 l6Var = (l6) k3Var;
        l6Var.getClass();
        return l6Var.BP(str, z, z8, b45Var, map, str2, str3, str4, new e38.gl(l6Var, fVar, (byte) 2));
    }
}
