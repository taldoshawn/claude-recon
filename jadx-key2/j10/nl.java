package j10;

import j18.d30;
import j18.rb;
import j18.vg;
import j18.vj;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface nl {
    static /* synthetic */ Object FW(nl nlVar, String str, Integer num, List list, String str2, List list2, boolean z, p58.f fVar, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        boolean z8 = (i & 8) == 0;
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            list2 = null;
        }
        boolean z10 = (i & 64) == 0;
        if ((i & 128) != 0) {
            z = false;
        }
        return nlVar.FG(str, num, list, z8, str2, list2, z10, z, fVar);
    }

    Object B1(vj vjVar, p58.f fVar);

    Object B2(String str, g51.f fVar);

    Object BF(rb rbVar, String str, p58.f fVar);

    Object BL(String str, ArrayList arrayList, p58.f fVar);

    Object BR(String str, boolean z, d55.f2 f2Var);

    void BV(String str);

    Object BW(String str, String str2, j16.v vVar);

    Object C2(String str, d30 d30Var, p58.f fVar);

    Object CF(String str, boolean z, p58.f fVar);

    Object CM(String str, boolean z, p58.f fVar);

    Object CN(String str, p58.f fVar);

    Object CX(String str, j11.cq cqVar);

    Object D1(String str, String str2, boolean z, p58.f fVar);

    Object DN(String str, String str2, g51.f fVar);

    Object DP(String str, String str2, p58.f fVar);

    Object F(String str, g51.f fVar);

    Object FD(String str, String str2, ArrayList arrayList, f14.r rVar);

    Object FG(String str, Integer num, List list, boolean z, String str2, List list2, boolean z8, boolean z10, p58.f fVar);

    Object R(vg vgVar, d72.ck ckVar);

    Object T(rb rbVar, g51.f fVar);

    Object X(String str, String str2, p58.f fVar);
}
