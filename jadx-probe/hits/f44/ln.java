package f44;

import d54.ss;
import j18.c91;
import j18.cm8;
import j18.cq8;
import j18.ct4;
import j18.cv3;
import j18.cv6;
import j18.cv8;
import j18.cx1;
import j18.cx8;
import j18.dh0;
import j18.dz0;
import j18.rq;
import j18.rt;
import j18.sv;
import j18.t4;
import j18.x6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class ln extends g51.c {
    public final String JX;
    public final String JZ;
    public final String K0;
    public final String K1;
    public final String K2;
    public final String K3;
    public final String K4;
    public final String K5;
    public final String K6;
    public final boolean K7;
    public final String K8;
    public final rt K9;
    public final String KB;
    public final b6 KC;
    public final cq8 KD;
    public final boolean KF;
    public final dz0 KG;
    public final cx8 KH;
    public final List KJ;
    public final cm8 KK;
    public final cv3 KL;
    public final String KM;
    public final Map KN;
    public final boolean KP;
    public final String KQ;
    public final String KR;
    public final String KS;
    public final String KT;
    public final Boolean KV;
    public final x6 KW;
    public final boolean KX;
    public final boolean KZ;
    public final cx1 L0;
    public final c91 L1;
    public final cv8 L2;
    public final boolean L3;
    public final ct4 L4;
    public final boolean L5;
    public final boolean L6;
    public final k27.j L7;
    public final boolean L8;
    public final t4 L9;
    public final j18.nh LB;
    public final String LC;
    public final boolean LD;
    public final p80.n LF;
    public final boolean LG;

    public ln(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, rt rtVar, String str11, b6 b6Var, cq8 cq8Var, boolean z8, dz0 dz0Var, cx8 cx8Var, List list, cm8 cm8Var, cv3 cv3Var, String str12, Map map, boolean z10, String str13, String str14, String str15, String str16, Boolean bool, x6 x6Var, boolean z11, boolean z12, cx1 cx1Var, c91 c91Var, cv8 cv8Var, boolean z13, ct4 ct4Var, boolean z14, boolean z15, k27.j jVar, boolean z16, t4 t4Var, j18.nh nhVar, String str17, boolean z17, p80.n nVar) {
        this.JX = str;
        this.JZ = str2;
        this.K0 = str3;
        this.K1 = str4;
        this.K2 = str5;
        this.K3 = str6;
        this.K4 = str7;
        this.K5 = str8;
        this.K6 = str9;
        this.K7 = z;
        this.K8 = str10;
        this.K9 = rtVar;
        this.KB = str11;
        this.KC = b6Var;
        this.KD = cq8Var;
        this.KF = z8;
        this.KG = dz0Var;
        this.KH = cx8Var;
        this.KJ = list;
        this.KK = cm8Var;
        this.KL = cv3Var;
        this.KM = str12;
        this.KN = map;
        this.KP = z10;
        this.KQ = str13;
        this.KR = str14;
        this.KS = str15;
        this.KT = str16;
        this.KV = bool;
        this.KW = x6Var;
        this.KX = z11;
        this.KZ = z12;
        this.L0 = cx1Var;
        this.L1 = c91Var;
        this.L2 = cv8Var;
        this.L3 = z13;
        this.L4 = ct4Var;
        this.L5 = z14;
        this.L6 = z15;
        this.L7 = jVar;
        this.L8 = z16;
        this.L9 = t4Var;
        this.LB = nhVar;
        this.LC = str17;
        this.LD = z17;
        this.LF = nVar;
        this.LG = dh0.B(map);
    }

    public static ln B38(ln lnVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, rt rtVar, String str10, b6 b6Var, cq8 cq8Var, boolean z, dz0 dz0Var, cx8 cx8Var, List list, cm8 cm8Var, cv3 cv3Var, String str11, Map map, boolean z8, String str12, String str13, String str14, String str15, Boolean bool, x6 x6Var, boolean z10, boolean z11, cx1 cx1Var, c91 c91Var, cv8 cv8Var, boolean z12, ct4 ct4Var, boolean z13, k27.j jVar, boolean z14, t4 t4Var, j18.nh nhVar, String str16, int i, int i24) {
        if ((i & 1) != 0) {
            str = lnVar.JX;
        }
        String str17 = lnVar.JZ;
        if ((i & 4) != 0) {
            str2 = lnVar.K0;
        }
        if ((i & 8) != 0) {
            str3 = lnVar.K1;
        }
        if ((i & 16) != 0) {
            str4 = lnVar.K2;
        }
        if ((i & 32) != 0) {
            str5 = lnVar.K3;
        }
        if ((i & 64) != 0) {
            str6 = lnVar.K4;
        }
        if ((i & 128) != 0) {
            str7 = lnVar.K5;
        }
        if ((i & 256) != 0) {
            str8 = lnVar.K6;
        }
        boolean z15 = (i & 512) != 0 ? lnVar.K7 : true;
        if ((i & 1024) != 0) {
            str9 = lnVar.K8;
        }
        if ((i & 2048) != 0) {
            rtVar = lnVar.K9;
        }
        if ((i & 4096) != 0) {
            str10 = lnVar.KB;
        }
        if ((i & 8192) != 0) {
            b6Var = lnVar.KC;
        }
        if ((i & 16384) != 0) {
            cq8Var = lnVar.KD;
        }
        if ((32768 & i) != 0) {
            z = lnVar.KF;
        }
        if ((65536 & i) != 0) {
            dz0Var = lnVar.KG;
        }
        if ((131072 & i) != 0) {
            cx8Var = lnVar.KH;
        }
        if ((262144 & i) != 0) {
            list = lnVar.KJ;
        }
        if ((524288 & i) != 0) {
            cm8Var = lnVar.KK;
        }
        if ((1048576 & i) != 0) {
            cv3Var = lnVar.KL;
        }
        if ((2097152 & i) != 0) {
            str11 = lnVar.KM;
        }
        if ((4194304 & i) != 0) {
            map = lnVar.KN;
        }
        if ((8388608 & i) != 0) {
            z8 = lnVar.KP;
        }
        if ((16777216 & i) != 0) {
            str12 = lnVar.KQ;
        }
        if ((33554432 & i) != 0) {
            str13 = lnVar.KR;
        }
        if ((67108864 & i) != 0) {
            str14 = lnVar.KS;
        }
        if ((134217728 & i) != 0) {
            str15 = lnVar.KT;
        }
        if ((268435456 & i) != 0) {
            bool = lnVar.KV;
        }
        if ((536870912 & i) != 0) {
            x6Var = lnVar.KW;
        }
        if ((1073741824 & i) != 0) {
            z10 = lnVar.KX;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            z11 = lnVar.KZ;
        }
        if ((i24 & 1) != 0) {
            cx1Var = lnVar.L0;
        }
        if ((i24 & 2) != 0) {
            c91Var = lnVar.L1;
        }
        if ((i24 & 4) != 0) {
            cv8Var = lnVar.L2;
        }
        if ((i24 & 8) != 0) {
            z12 = lnVar.L3;
        }
        if ((i24 & 16) != 0) {
            ct4Var = lnVar.L4;
        }
        boolean z16 = (i24 & 32) != 0 ? lnVar.L5 : true;
        if ((i24 & 64) != 0) {
            z13 = lnVar.L6;
        }
        if ((i24 & 128) != 0) {
            jVar = lnVar.L7;
        }
        if ((i24 & 256) != 0) {
            z14 = lnVar.L8;
        }
        if ((i24 & 512) != 0) {
            t4Var = lnVar.L9;
        }
        if ((i24 & 1024) != 0) {
            nhVar = lnVar.LB;
        }
        if ((i24 & 2048) != 0) {
            str16 = lnVar.LC;
        }
        boolean z17 = (i24 & 4096) != 0 ? lnVar.LD : false;
        p80.n nVar = (i24 & 8192) != 0 ? lnVar.LF : null;
        lnVar.getClass();
        return new ln(str, str17, str2, str3, str4, str5, str6, str7, str8, z15, str9, rtVar, str10, b6Var, cq8Var, z, dz0Var, cx8Var, list, cm8Var, cv3Var, str11, map, z8, str12, str13, str14, str15, bool, x6Var, z10, z11, cx1Var, c91Var, cv8Var, z12, ct4Var, z16, z13, jVar, z14, t4Var, nhVar, str16, z17, nVar);
    }

    @Override // g51.c
    public final Object B37() {
        Boolean boolValueOf = Boolean.valueOf(this.K7);
        String str = this.KB;
        return new Object[]{this.JX, this.JZ, this.K0, this.K1, this.K2, this.K3, this.K4, this.K5, this.K6, boolValueOf, this.K8, this.K9, str != null ? new k32.cz(str) : null, this.KC, this.KD, Boolean.valueOf(this.KF), this.KG, this.KH, this.KJ, this.KK, this.KL, this.KM, this.KN, Boolean.valueOf(this.KP), this.KQ, this.KR, this.KS, this.KT, this.KV, this.KW, Boolean.valueOf(this.KX), Boolean.valueOf(this.KZ), this.L0, this.L1, this.L2, Boolean.valueOf(this.L3), this.L4, Boolean.valueOf(this.L5), Boolean.valueOf(this.L6), this.L7, Boolean.valueOf(this.L8), this.L9, this.LB, new bj(this.LC), Boolean.valueOf(this.LD), this.LF};
    }

    public final String B39() {
        String str;
        if (!B51() || (str = this.KQ) == null || p79.x.D1(str)) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    public final fs B40() {
        String strD;
        q14.n nVar;
        String strD2;
        boolean z;
        cq8 cq8Var = this.KD;
        if (cq8Var != null) {
            if (!B52() || B53() || B56()) {
                cq8Var = null;
            }
            if (cq8Var != null) {
                Map map = this.KN;
                q14.n nVar2 = (q14.n) map.get("folder");
                if (nVar2 != null && (strD = lp.D(nVar2)) != null && (nVar = (q14.n) map.get("computer_name")) != null && (strD2 = lp.D(nVar)) != null) {
                    if (p70.q.H(cq8Var.C, strD2)) {
                        String strFL = p79.x.FL(cq8Var.B, '/', '\\');
                        for (int iCQ = p79.x.CQ(strFL); -1 < iCQ; iCQ--) {
                            char cCharAt = strFL.charAt(iCQ);
                            if (cCharAt == '/' || cCharAt == '\\') {
                                strFL = strFL.substring(iCQ + 1);
                                break;
                            }
                        }
                        z = strFL.equals(strD);
                    }
                    String str = cq8Var.B;
                    fs fsVar = new fs(strD, strD2, str, (byte) 0);
                    if (z && str.length() <= 10000 && lp.B(cq8Var.B)) {
                        return fsVar;
                    }
                }
            }
        }
        return null;
    }

    public final String B41() {
        String strB39 = B39();
        if (strB39 == null || B50() || this.LG) {
            return null;
        }
        return strB39;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    public final k2 B42() {
        String str;
        String strB;
        q14.b9 b9VarQ;
        q14.b9 b9VarQ2;
        String strB2;
        if (this.K4 == null || this.K5 == null || (str = this.KM) == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = k27.k.CG;
        k27.k kVarC9 = j78.bx.C9(this.K1);
        if (kVarC9 == null) {
            return null;
        }
        Map map = this.KN;
        Object obj = map.get("paths");
        q14.f fVar = obj instanceof q14.f ? (q14.f) obj : null;
        ArrayList arrayList = null;
        if (fVar != null) {
            arrayList = new ArrayList(p52.b3.B5(fVar, 10));
            for (q14.n nVar : fVar.CF) {
                Set set = lp.B;
                try {
                    b9VarQ2 = q14.p.Q(nVar);
                } catch (Exception unused) {
                    b9VarQ2 = null;
                }
                if (b9VarQ2 == null) {
                    return null;
                }
                if (!b9VarQ2.D()) {
                    b9VarQ2 = null;
                }
                if (b9VarQ2 == null || (strB2 = b9VarQ2.B()) == null) {
                    return null;
                }
                arrayList.add(strB2);
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        LinkedHashSet linkedHashSet2 = k27.k.CG;
        q14.n nVar2 = (q14.n) map.get("device");
        if (nVar2 != null) {
            Set set2 = lp.B;
            try {
                b9VarQ = q14.p.Q(nVar2);
            } catch (Exception unused2) {
                b9VarQ = null;
            }
            if (b9VarQ == null) {
                strB = null;
            } else {
                if (!b9VarQ.D()) {
                    b9VarQ = null;
                }
                if (b9VarQ != null) {
                    strB = b9VarQ.B();
                } else {
                    strB = null;
                }
            }
        } else {
            strB = null;
        }
        if (strB == null || !k27.k.CH.H(strB)) {
            strB = null;
        }
        return new k2(kVarC9, arrayList, str, strB);
    }

    public final boolean B43() {
        if (this.L2 == null) {
            return ((!this.KP || this.L8 || p70.q.H(this.KV, Boolean.TRUE) || B57() || B52() || this.L9 != null) && !B50() && this.K8 == null) ? false : true;
        }
        cv6 cv6VarB45 = B45();
        return (cv6VarB45 != null ? cv6VarB45.F : null) != null;
    }

    public final rq B44() {
        rt rtVar = this.K9;
        if (rtVar instanceof rq) {
            return (rq) rtVar;
        }
        return null;
    }

    public final cv6 B45() {
        cv8 cv8Var = this.L2;
        cv6 cv6Var = cv8Var instanceof cv6 ? (cv6) cv8Var : null;
        if (cv6Var == null || !this.L3 || this.LG) {
            return null;
        }
        return cv6Var;
    }

    public final boolean B46() {
        Map map = this.KN;
        if (map == null || !k27.b.G(this.K0)) {
            return false;
        }
        Object obj = map.get("featureDisabled");
        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
        return map.containsKey("tccState") || (b9Var != null ? p70.q.H(q14.p.H(b9Var), Boolean.TRUE) : false);
    }

    public final ArrayList B47() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.KJ) {
            k09.k kVar = (k09.k) obj;
            if (kVar.C && !kVar.F) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((k09.k) obj2).B);
        }
        return arrayList2;
    }

    public final c91 B48() {
        c91 c91Var = this.L1;
        if (c91Var == null || !B49()) {
            return null;
        }
        return c91Var;
    }

    public final boolean B49() {
        if (B46() || B51() || this.L2 != null || this.L5) {
            return false;
        }
        Set set = k27.b.B;
        return !k27.b.D(this.K1) && this.L9 == null && !B59() && !B54() && this.K8 == null && B44() == null;
    }

    public final boolean B50() {
        return p70.q.H(this.K1, "mcp__remote-devices__Claude_Browser__request_access") && p70.q.H(this.K0, "browser:request_access");
    }

    public final boolean B51() {
        return (!p79.b5.C5(this.K0, "browser:", false) || B52() || B57() || B54()) ? false : true;
    }

    public final boolean B52() {
        Set set = k27.b.B;
        return k27.b.F(this.K1);
    }

    public final boolean B53() {
        String str;
        if (!B52()) {
            return false;
        }
        Map map = this.KN;
        if (p70.q.H(map.keySet(), lp.B)) {
            Collection collectionValues = map.values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                str = this.K1;
                if (str.length() > 150) {
                }
            } else {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    String strD = lp.D((q14.n) it.next());
                    if (strD == null || strD.length() > 150 || !lp.B(strD)) {
                        return true;
                    }
                }
                str = this.K1;
                if (str.length() > 150 && lp.B(str)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean B54() {
        Set set = k27.b.B;
        String str = this.K1;
        if (k27.b.H(str)) {
            return true;
        }
        return k27.b.P(str, this.KN.keySet()) && !B59();
    }

    public final boolean B55() {
        if (!this.L5) {
            return false;
        }
        if (this.L6) {
            return true;
        }
        qq qqVar = (qq) ld.C(this).CG;
        boolean z = qqVar.KG;
        String str = qqVar.K0;
        return z || q7.B7(str, true) < str.length();
    }

    public final boolean B56() {
        Set set = k27.b.B;
        String str = this.K1;
        if (!k27.b.D(str)) {
            return false;
        }
        if (str.length() <= 0) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!k27.c.D(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean B57() {
        Set set = k27.b.B;
        return k27.b.M(this.K1);
    }

    public final boolean B58() {
        return (!B57() || k33.t.S(this.K4) == null || k33.t.S(this.K5) == null) ? false : true;
    }

    public final boolean B59() {
        if (!this.KF || !p70.q.H(this.K1, "mcp__remote-browser__browser_form_request")) {
            return false;
        }
        Map map = this.KN;
        if (!map.containsKey("tab_url")) {
            return false;
        }
        Set set = k27.b.B;
        return k27.b.B.containsAll(map.keySet()) && p70.q.H(map.get("with_code"), q14.p.B(Boolean.TRUE));
    }

    public final boolean B60() {
        return (B52() || this.L5 || B56() || B54() || (this.L9 instanceof sv) || B59()) ? false : true;
    }

    public final String B61(String str) {
        String str2 = this.KR;
        if (str2 == null || this.L8 || this.K8 != null) {
            return null;
        }
        if (str == null || str2.equals(str)) {
            return str2;
        }
        return null;
    }

    public final String toString() {
        return ss.P(d2.fn.P("PendingToolApproval(requestId=", this.JX, ", toolUseId=", this.JZ, ", rawToolName="), this.K1, ")");
    }
}
