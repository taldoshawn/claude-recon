package j10;

import d54.b08;
import f16.vc;
import j18.b25;
import j18.ds8;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface b6 {
    static /* synthetic */ Object BB(b6 b6Var, String str, Integer num, String str2, boolean z, boolean z8, boolean z10, p58.f fVar, int i) {
        Boolean bool = Boolean.TRUE;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        Boolean bool2 = (i & 8) == 0 ? bool : null;
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            z8 = false;
        }
        boolean z11 = (i & 64) == 0;
        if ((i & 128) != 0) {
            z10 = false;
        }
        if ((i & 256) != 0) {
            bool = null;
        }
        return b6Var.DT(str, num, str2, bool2, z, z8, z11, z10, bool, fVar);
    }

    static /* synthetic */ Object DJ(b6 b6Var, String str, String str2, Integer num, String str3, boolean z, boolean z8, p58.f fVar, int i) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        boolean z10 = (i & 32) == 0;
        if ((i & 64) != 0) {
            z8 = false;
        }
        return b6Var.F9(str, str2, num, str3, z, z10, z8, fVar);
    }

    static /* synthetic */ Object DV(b6 b6Var, String str, String str2, String str3, j18.k2 k2Var, List list, ArrayList arrayList, String str4, b25 b25Var, j18.gh ghVar, boolean z, p58.f fVar, int i) {
        if ((i & 8) != 0) {
            k2Var = null;
        }
        int i24 = i & 16;
        p52.b9 b9Var = p52.b9.CF;
        if (i24 != 0) {
            list = b9Var;
        }
        List list2 = arrayList;
        if ((i & 32) != 0) {
            list2 = b9Var;
        }
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & 128) != 0) {
            b25Var = null;
        }
        if ((i & 512) != 0) {
            ghVar = null;
        }
        if ((i & 1024) != 0) {
            z = false;
        }
        return b6Var.FX(str, str2, str3, k2Var, list, list2, str4, b25Var, ghVar, z, fVar);
    }

    Object B8(String str, String str2, List list, p58.f fVar);

    Object B9(String str, String str2, long j, int i, p58.f fVar);

    Object BH(String str, String str2, String str3, p58.f fVar);

    Object BK(String str, String str2, p58.f fVar);

    Object C4(String str, String str2, String str3, p58.f fVar);

    Object C6(String str, String str2, String str3, p58.f fVar);

    Object C7(String str, String str2, int i, p58.f fVar);

    Object CH(String str, String str2, p58.f fVar);

    Object CJ(String str, String str2, Long l, p58.f fVar);

    Object CS(String str, String str2, j18.kn knVar, p58.f fVar);

    Object D6(String str, String str2, int i, p58.f fVar);

    Object D7(String str, String str2, String str3, p58.f fVar);

    Object DG(String str, String str2, String str3, String str4, p58.f fVar);

    Object DR(String str, String str2, String str3, String str4, p80.n nVar, q14.b4 b4Var, p58.f fVar);

    Object DT(String str, Integer num, String str2, Boolean bool, boolean z, boolean z8, boolean z10, boolean z11, Boolean bool2, p58.f fVar);

    Object F7(String str, String str2, String str3, p58.f fVar);

    Object F9(String str, String str2, Integer num, String str3, boolean z, boolean z8, boolean z10, p58.f fVar);

    Object FB(String str, String str2, p58.f fVar);

    Object FL(String str, String str2, int i, p58.f fVar);

    Object FM(String str, String str2, long j, int i, p58.f fVar);

    Object FQ(String str, String str2, p58.f fVar);

    Object FT(String str, String str2, boolean z, d71.gz gzVar);

    Object FV(String str, String str2, p58.f fVar);

    Object FX(String str, String str2, String str3, j18.k2 k2Var, List list, List list2, String str4, b25 b25Var, j18.gh ghVar, boolean z, p58.f fVar);

    Object G1(String str, int i, g51.f fVar);

    Object G6(String str, String str2, p58.f fVar);

    Object G7(String str, String str2, b08 b08Var);

    Object GB(String str, String str2, i97.l3 l3Var);

    Object GD(String str, String str2, ds8 ds8Var, p58.f fVar);

    Object N(String str, String str2, List list, p58.f fVar);

    Object Q(String str, String str2, Integer num, String str3, p58.f fVar);

    Object S(String str, List list, vc vcVar);

    Object Z(String str, String str2, j18.c7 c7Var, Long l, p60.l lVar);
}
