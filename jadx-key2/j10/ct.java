package j10;

import d54.b08;
import f16.bz6;
import f16.rp;
import f16.vc;
import f33.cw8;
import j18.bm9;
import j18.d22;
import j18.ds3;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ct {
    static /* synthetic */ Object FJ(ct ctVar, boolean z, String str, Integer num, boolean z8, String str2, p58.f fVar, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        boolean z10 = (i & 16) == 0;
        if ((i & 32) != 0) {
            z8 = false;
        }
        if ((i & 64) != 0) {
            str2 = null;
        }
        return ctVar.CG(z, str, num, z10, z8, str2, fVar);
    }

    Object B0(String str, p58.f fVar);

    Object B4(String str, String str2, Integer num, boolean z, p60.l lVar);

    Object B7(String str, b08 b08Var);

    Object BJ(String str, f33.qc qcVar);

    Object BM(String str, String str2, boolean z, Boolean bool, String str3, Boolean bool2, String str4, p58.f fVar);

    Object BN(String str, String str2, boolean z, g51.l lVar);

    Object BX(String str, String str2, g51.f fVar);

    Object C0(String str, String str2, f34.ch chVar);

    Object C1(String str, ds3 ds3Var, String str2, Integer num, p58.f fVar);

    Object C5(String str, String str2, String str3, String str4, String str5, j18.g9 g9Var, p58.f fVar);

    Object CC(String str, String str2, String str3, g51.f fVar);

    Object CG(boolean z, String str, Integer num, boolean z8, boolean z10, String str2, p58.f fVar);

    Object D0(String str, String str2, String str3, cw8 cw8Var);

    Object D3(String str, boolean z, e81.g9 g9Var);

    Object D5(String str, List list, f33.qc qcVar);

    Object D9(String str, p58.f fVar);

    Object DD(String str, p58.f fVar);

    Object DQ(String str, String str2, rp rpVar);

    Object DX(String str, j18.k0 k0Var, String str2, j18.j2 j2Var, j18.j2 j2Var2, String str3, String str4, f34.cz czVar);

    Object F3(String str, bz6 bz6Var);

    Object F4(String str, j18.jj jjVar, int i, f33.db dbVar);

    Object F5(String str, String str2, f34.ch chVar);

    Object FN(String str, j18.j3 j3Var, d68.h8 h8Var);

    Object FR(String str, boolean z, e81.g9 g9Var);

    Object FS(String str, String str2, String str3, String str4, bm9 bm9Var, String str5, d55.bg bgVar);

    Object FZ(String str, vc vcVar);

    Object G2(String str, g51.l lVar);

    Object G4(String str, vc vcVar);

    Object G5(String str, p58.f fVar);

    Object G9(String str, f15.lt ltVar);

    Object GC(p58.f fVar);

    Object GG(String str, f15.lt ltVar);

    Object J(String str, p58.f fVar);

    Object M(String str, p58.f fVar);

    Object V(String str, d22 d22Var, String str2, String str3, String str4, String str5, List list, List list2, String str6, String str7, e82.bk bkVar);
}
