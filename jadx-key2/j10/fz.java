package j10;

import j18.bp2;
import j18.bp3;
import j18.r4;
import j18.w4;

/* JADX INFO: loaded from: classes2.dex */
public interface fz {
    static /* synthetic */ Object G8(fz fzVar, bp2 bp2Var, String str, String str2, String str3, g51.f fVar, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return fzVar.DL(bp2Var, str, str2, str3, fVar);
    }

    Object BD(String str, f34.ng ngVar);

    Object BT(String str, w4 w4Var, f34.cr crVar);

    Object C3(bp2 bp2Var, String str, f34.cr crVar);

    Object CQ(r4 r4Var, f34.fw fwVar);

    Object CW(bp2 bp2Var, String str, String str2, g51.f fVar);

    Object D4(bp2 bp2Var, String str, String str2, p58.f fVar);

    Object DL(bp2 bp2Var, String str, String str2, String str3, g51.f fVar);

    Object FC(String str, p58.f fVar);

    Object G3(bp2 bp2Var, g51.f fVar);

    Object P(bp3 bp3Var, f34.fw fwVar);
}
