package j10;

import d54.ss;
import j18.b01;
import j18.b27;
import j18.b35;
import j18.b36;
import j18.b39;
import j18.b40;
import j18.b41;
import j18.b45;
import j18.b55;
import j18.b59;
import j18.b60;
import j18.cb0;
import j18.cb9;
import j18.cc0;
import j18.cc3;
import j18.cc5;
import j18.cc6;
import j18.cc7;
import j18.cc9;
import j18.cd0;
import j18.cd2;
import j18.cd5;
import j18.cd7;
import j18.cf1;
import j18.cf6;
import j18.cf8;
import j18.cf9;
import j18.cg0;
import j18.cg1;
import j18.cg3;
import j18.cg5;
import j18.ch1;
import j18.ch9;
import j18.cj2;
import j18.cj3;
import j18.cz7;
import j18.d82;
import j18.dp6;
import j18.dp7;
import j18.dp9;
import j18.dv4;
import j18.f12;
import j18.f33;
import j18.f73;
import j18.f74;
import j18.f75;
import j18.x8;
import j18.x9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class jt {
    public static final LinkedHashSet B = p52.bs.B8(p52.t.D9(new String[]{"ExitPlanMode", "AskUserQuestion", "Workflow", "SendUserMessage", "SendUserFile", "ReportFindings"}), dv4.B);
    public static final p79.v C = new p79.v("^@\"[^\"]*\"[\\s]*");
    public static final p76.k D;
    public static final Set F;

    static {
        p80.n nVar = p80.n.CH;
        D = new p76.k(p80.h.F("2000-01-01T00:00:00Z"), p80.h.F("2100-01-01T00:00:00Z"));
        F = p52.t.D9(new String[]{"task_started", "task_progress", "task_updated", "task_notification"});
    }

    public static final String B(cb9 cb9Var) {
        String strX;
        q14.n nVar = cb9Var.D;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        if (b4Var == null) {
            return null;
        }
        if (cb9Var.G != null || !p70.q.H(X(b4Var, "subtype"), "set_model") || p70.q.H(b4Var.get("only_if_model_is_current"), q14.p.B(Boolean.TRUE))) {
            b4Var = null;
        }
        if (b4Var == null || (strX = X(b4Var, "model")) == null) {
            return null;
        }
        if (p79.x.D1(strX) || strX.equals("default")) {
            strX = null;
        }
        if (strX != null) {
            return strX;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0103  */
    /* JADX WARN: Code duplicated, block: B:114:0x0119  */
    /* JADX WARN: Code duplicated, block: B:122:0x012d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0135  */
    /* JADX WARN: Code duplicated, block: B:161:0x018b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0190  */
    /* JADX WARN: Code duplicated, block: B:172:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:189:0x01d9 A[EDGE_INSN: B:189:0x01d9->B:190:0x01da BREAK  A[LOOP:0: B:180:0x01bb->B:188:0x01d7]] */
    /* JADX WARN: Code duplicated, block: B:191:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:196:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:222:0x025b  */
    /* JADX WARN: Code duplicated, block: B:252:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:290:0x0346  */
    /* JADX WARN: Code duplicated, block: B:293:0x034e  */
    /* JADX WARN: Code duplicated, block: B:354:0x0472  */
    /* JADX WARN: Code duplicated, block: B:377:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:413:0x0514  */
    /* JADX WARN: Code duplicated, block: B:455:0x0595  */
    /* JADX WARN: Code duplicated, block: B:463:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:90:0x00d5  */
    /* JADX WARN: Instruction removed from duplicated block: B:161:0x018b, please report this as an issue */
    public static b01 B0(List list, String str, String str2, String str3, String str4, List list2, ArrayList arrayList, String str5, String str6, boolean z, j18.pd pdVar, boolean z8, String str7, boolean z10, String str8, Integer num, cb0 cb0Var, boolean z11, Set set, boolean z12, boolean z13, p80.n nVar, b59 b59Var, Long l, String str9, boolean z14, boolean z15, boolean z16, cd0 cd0Var, cd7 cd7Var, String str10, boolean z17, boolean z18, int i, int i24) {
        boolean z19;
        boolean z20;
        boolean z21;
        cd0 cd0Var2;
        boolean z22;
        String strZ;
        b41 b35Var;
        b60 b60Var;
        boolean z23;
        h39.b0 b0Var;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        b41 b41Var;
        boolean z28;
        boolean z29;
        String strZ2;
        cc7 cc7Var;
        String strK;
        boolean z30;
        Object f12Var;
        String str11;
        String strD;
        String str12;
        String strD2;
        String strN;
        Object next;
        cd0 cd0Var3;
        int length;
        String str13;
        String str14;
        cd0 cd0Var4 = cd0Var;
        if ((i & 8) != 0) {
            str4 = null;
        }
        int i39 = i & 16;
        List list3 = p52.b9.CF;
        if (i39 != 0) {
            list2 = list3;
        }
        if ((i & 32) == 0) {
            list3 = arrayList;
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) != 0) {
            str6 = null;
        }
        if ((i & 256) != 0) {
            z = false;
        }
        if ((i & 512) != 0) {
            pdVar = null;
        }
        if ((i & 1024) != 0) {
            z8 = false;
        }
        if ((i & 2048) != 0) {
            str7 = null;
        }
        if ((i & 4096) != 0) {
            z10 = false;
        }
        if ((i & 8192) != 0) {
            str8 = null;
        }
        if ((i & 16384) != 0) {
            num = null;
        }
        if ((32768 & i) != 0) {
            cb0Var = null;
        }
        if ((65536 & i) != 0) {
            z11 = false;
        }
        if ((131072 & i) != 0) {
            set = p52.bc_.CF;
        }
        if ((262144 & i) != 0) {
            z12 = false;
        }
        if ((524288 & i) != 0) {
            z13 = false;
        }
        if ((2097152 & i) != 0) {
            b59Var = null;
        }
        if ((4194304 & i) != 0) {
            l = null;
        }
        if ((8388608 & i) != 0) {
            str9 = null;
        }
        if ((16777216 & i) != 0) {
            z14 = false;
        }
        if ((33554432 & i) != 0) {
            z15 = false;
        }
        if ((67108864 & i) != 0) {
            z16 = false;
        }
        if ((134217728 & i) != 0) {
            cd0Var4 = null;
        }
        if ((268435456 & i) != 0) {
            cd7Var = null;
        }
        if ((536870912 & i) != 0) {
            str10 = null;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            z18 = false;
        }
        boolean z31 = (i24 & 1) == 0;
        p70.b5 b5Var = new p70.b5();
        b5Var.CF = list2.size();
        if (cd0Var4 != null) {
            z19 = cd2.S(cd0Var4);
        }
        cd0 cd0Var5 = null;
        if (cd0Var4 != null && p70.q.H(cd0Var4.B, "peer")) {
            cd0Var5 = cd0Var4;
        }
        String strZ3 = null;
        if (cd0Var5 != null && (str14 = cd0Var5.F) != null) {
            strZ3 = p79.x.FG(str14).toString();
        }
        cc7 cc7Var2 = (cc7) p52.b2.D9(list);
        if (!(cc7Var2 instanceof cf9)) {
            z20 = cc7Var2 instanceof cg0;
        }
        if (z19 && ((strZ3 == null || strZ3.length() != 0) && !p52.b2.BQ(dx.L, strZ3))) {
            z21 = z20;
        }
        if (cd0Var5 != null) {
            Set set2 = cd2.B;
            if (p70.q.H(cd0Var5.B, "peer") && cd0Var5.K) {
                cd0Var2 = cd0Var5;
                if (!z17) {
                    cd0Var2 = null;
                }
            } else {
                cd0Var2 = null;
            }
        } else {
            cd0Var2 = null;
        }
        if (cd0Var5 != null) {
            z22 = cd0Var5.P;
        }
        if (cd0Var5 == null || (str13 = cd0Var5.M) == null || (strZ = Z(str13)) == null || (cd0Var2 == null && (!z22 || !z17))) {
            strZ = null;
        }
        boolean z32 = true;
        if ((cd0Var2 == null || (!cd0Var2.L && strZ == null)) && (!z22 || !z17)) {
            z32 = false;
        }
        b40 b40Var = b40.CH;
        if (cd0Var2 != null) {
            b35Var = b39.CH;
        } else if (cd0Var5 != null) {
            b35Var = new b35(cd0Var5 != null ? cd0Var5.D : null);
            if (!z21) {
                b35Var = null;
            }
        } else if (p70.q.H(cd0Var4 != null ? cd0Var4.B : null, "task-notification") && p70.q.H(cd0Var4.C, "peer-send-message")) {
            b35Var = new b35(cd0Var5 != null ? cd0Var5.D : null);
            if (!z21 && !z22) {
                b35Var = null;
            }
        } else {
            b35Var = null;
            if (p70.q.H(cd0Var4 != null ? cd0Var4.B : null, "coordinator")) {
                b35Var = b40Var;
            }
        }
        if (cd0Var4 == null) {
            b60Var = null;
        } else {
            if (z17) {
                cd0Var3 = cd0Var4;
                if (!p70.q.H(cd0Var4.B, "plugin")) {
                    cd0Var3 = null;
                }
            } else {
                cd0Var3 = null;
            }
            if (cd0Var3 != null) {
                String str15 = cd0Var3.D;
                if (str15 == null || 1 > (length = str15.length())) {
                    str15 = null;
                    break;
                }
                if (length >= 41) {
                    str15 = null;
                    break;
                }
                for (int i100 = 0; i100 < str15.length(); i100++) {
                    char cCharAt = str15.charAt(i100);
                    if (cCharAt >= 128 || !(Character.isLetterOrDigit(cCharAt) || p79.x.CG("-_.@", cCharAt))) {
                        str15 = null;
                        break;
                    }
                }
                b60Var = new b60(str15);
            } else {
                b60Var = null;
            }
        }
        if (b35Var == null && !z19) {
            z23 = b60Var != null;
        }
        if (cd0Var5 == null) {
            b0Var = null;
        } else {
            if (!z21 || cd0Var5.K || cd0Var5.L || cd0Var5.P || cd0Var5.J != null) {
                cd0Var5 = null;
            }
            if (cd0Var5 == null || strZ3 == null) {
                b0Var = null;
            } else {
                Iterator it = fd.B.iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                } while (!p79.b5.BW(strZ3, (String) ((p51.k) next).CG, false));
                p51.k kVar = (p51.k) next;
                if (kVar != null) {
                    j18.ns nsVar = (j18.ns) kVar.CF;
                    String string = p79.x.FJ(p79.x.DH(strZ3, (String) kVar.CG)).toString();
                    String string2 = p79.x.FG(k33.t.B5(string)).toString();
                    b0Var = new h39.b0(string, nsVar);
                    if (string2.length() <= 0 || dx.L.contains(string2)) {
                        b0Var = null;
                    }
                } else {
                    b0Var = null;
                }
            }
        }
        if (b60Var != null) {
            cc7 cc7Var3 = (cc7) p52.b2.D9(list);
            String strK2 = cc7Var3 != null ? cd2.K(cc7Var3) : null;
            cd7 cd7Var2 = cd7Var;
            String str16 = cd7Var != null ? cd7Var2.B : null;
            String str17 = b60Var.B;
            String str18 = cd7Var != null ? cd7Var2.C : null;
            if (strK2 == null || str16 == null) {
                str16 = null;
            } else {
                if (str18 == null || !p79.b5.BW(str18, "…", false) || str17 == null || !p79.b5.C5(str17, p79.x.DH(str18, "…"), false)) {
                    str18 = null;
                }
                if (str18 != null) {
                    str17 = str18;
                }
                if (!strK2.equals(str17 != null ? d98.fq.B5("The ", str17, " plugin sent a message:\n", str16, "\n\nThis is how Claude Code surfaces a prompt a plugin submits between turns — it starts this turn in the user's place. Address the message above.") : null)) {
                    LinkedHashMap linkedHashMapB = dl.B(strK2);
                    if (linkedHashMapB == null || (str11 = (String) linkedHashMapB.get("command-name")) == null || (strD = dl.D(str11)) == null) {
                        strN = null;
                    } else {
                        if (strD.length() == 0) {
                            strD = null;
                        }
                        if (strD == null || (str12 = (String) linkedHashMapB.get("command-message")) == null || (strD2 = dl.D(str12)) == null) {
                            strN = null;
                        } else {
                            if (strD2.length() == 0) {
                                strD2 = null;
                            }
                            if (strD2 == null || !(strD2.equals(strD) || "/".concat(strD2).equals(strD))) {
                                strN = null;
                            } else {
                                String str19 = (String) linkedHashMapB.get("command-args");
                                String strD3 = str19 != null ? dl.D(str19) : null;
                                if (strD3 == null) {
                                    strD3 = "";
                                }
                                String str20 = (String) linkedHashMapB.get("skill-format");
                                if (str20 == null) {
                                    strN = strD3.length() == 0 ? "/".concat(strD2) : j7.b.V("/", strD2, " ", strD3);
                                } else if (str20.equals("true")) {
                                    strN = ss.N("Skill(", strD2, ")");
                                    if (strD3.length() != 0) {
                                        strN = null;
                                    }
                                } else {
                                    strN = null;
                                }
                            }
                        }
                    }
                    if (!p70.q.H(strN, str16)) {
                        str16 = null;
                    }
                }
            }
            if (str16 != null) {
                strZ3 = Z(str16);
            } else {
                strZ3 = null;
            }
        } else if (z22 || !(cd0Var2 == null || z20)) {
            strZ3 = null;
        } else if (cd0Var2 == null) {
            if (b0Var != null) {
                strZ3 = (String) b0Var.CF;
            } else if (strZ3 == null || !z21) {
                strZ3 = null;
            }
        } else if (cd0Var2.L && strZ == null) {
            String str21 = cd0Var2.F;
            if (str21 != null) {
                strZ3 = Z(str21);
            } else {
                strZ3 = null;
            }
        } else {
            String str22 = cd0Var2.N;
            if (str22 == null || (strZ3 = Z(str22)) == null) {
                String str23 = cd0Var2.F;
                if (str23 != null) {
                    strZ3 = Z(str23);
                } else {
                    strZ3 = null;
                }
            }
        }
        p70.b7 b7Var = new p70.b7();
        b7Var.CF = pdVar;
        p70.b7 b7Var2 = new p70.b7();
        b7Var2.CF = b59Var;
        p70.b2 b2Var = new p70.b2();
        b2Var.CF = p70.q.H(str8, "usage_limit_reached");
        ArrayList arrayList2 = new ArrayList();
        int i101 = 0;
        for (Object obj : list) {
            int i102 = i101 + 1;
            if (i101 < 0) {
                p52.v.B3();
                throw null;
            }
            cc7 cc7Var4 = (cc7) obj;
            if (cc7Var4 == null) {
                o80.k.X();
                return null;
            }
            if (cc7Var4 instanceof cf9) {
                f12Var = str3.equals("assistant") ? B1(b7Var, b7Var2, b2Var, cb0Var, z12, ((cf9) cc7Var4).C) : B2(strZ3, z23, b5Var, ((cf9) cc7Var4).C);
            } else if (cc7Var4 instanceof cc5) {
                x9 x9Var = ((cc5) cc7Var4).C;
                f12Var = new x8(x9Var.D, x9Var.C, ss.L(i101, str, "/"));
            } else if (cc7Var4 instanceof cg0) {
                f12Var = str3.equals("assistant") ? B1(b7Var, b7Var2, b2Var, cb0Var, z12, ((cg0) cc7Var4).C) : B2(strZ3, z23, b5Var, ((cg0) cc7Var4).C);
            } else if (cc7Var4 instanceof cg1) {
                if (set.contains(cc7Var4)) {
                    Set set3 = dx.B;
                    String strF = dx.F(((cg1) cc7Var4).C);
                    if (strF.length() <= 0) {
                        strF = null;
                    }
                    if (strF != null) {
                        f12Var = new dp7(strF, false, 4);
                    } else {
                        f12Var = null;
                    }
                } else {
                    f12Var = new dp9(((cg1) cc7Var4).C);
                }
            } else if (cc7Var4 instanceof cf1) {
                f12Var = new dp9("");
            } else if (cc7Var4 instanceof ch1) {
                f12Var = new f12(((ch1) cc7Var4).B);
            } else {
                f12Var = null;
            }
            if (f12Var != null) {
                arrayList2.add(f12Var);
            }
            i101 = i102;
        }
        if (!z23 || b60Var != null || list.isEmpty()) {
            z24 = false;
            break;
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                z24 = false;
                break;
            }
            cc7 cc7Var5 = (cc7) it2.next();
            if (cc7Var5 == null) {
                o80.k.X();
                return null;
            }
            if ((cc7Var5 instanceof cg1) || (cc7Var5 instanceof cf1) || (cc7Var5 instanceof ch1)) {
                z30 = true;
            } else {
                z30 = false;
                if (cc7Var5 instanceof cc5) {
                    if (((cc5) cc7Var5).C.D.length() == 0) {
                        z30 = true;
                    }
                } else if ((cc7Var5 instanceof cg3) || (cc7Var5 instanceof cg5)) {
                    z30 = z31;
                }
            }
            z24 = true;
        } while (!z30);
        ArrayList arrayListCZ = p52.b2.CZ(list2, list3);
        if (arrayListCZ.isEmpty()) {
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                int i103 = 0;
                while (true) {
                    if (i103 < size) {
                        Object obj2 = arrayList2.get(i103);
                        i103++;
                        cz7 cz7Var = (cz7) obj2;
                        if ((cz7Var instanceof dp7) || ((cz7Var instanceof x8) && ((x8) cz7Var).JX.length() > 0)) {
                            z25 = false;
                        }
                    }
                }
            }
            z25 = true;
        } else {
            z25 = false;
        }
        if (z24) {
            z26 = true;
        } else {
            z26 = false;
            if (z32 && z25) {
                z26 = true;
            }
        }
        b27 b27Var = null;
        if (str10 != null && (strZ2 = Z(str10)) != null && (cc7Var = (cc7) p52.b2.D9(list)) != null && (strK = cd2.K(cc7Var)) != null) {
            b27Var = new b27(strZ2, strK);
        }
        if (arrayList2.isEmpty() && arrayListCZ.isEmpty() && !z26) {
            return null;
        }
        if (list.isEmpty()) {
            z27 = false;
            break;
        }
        Iterator it3 = list.iterator();
        do {
            if (!it3.hasNext()) {
                z27 = false;
                break;
            }
            z27 = true;
        } while (!(((cc7) it3.next()) instanceof cg5));
        j18.b bVar = str9 != null ? new j18.b(str9) : null;
        if (p70.q.H(b35Var, b40Var) || (b35Var != null && (!arrayList2.isEmpty() || z26 || z32))) {
            b41Var = b35Var;
        } else {
            b41Var = null;
            if (z19) {
                b41Var = b36.CH;
            }
        }
        if (b35Var != null && strZ3 != null) {
            z28 = z32 ? false : true;
        }
        if (str2 != null && z17) {
            z29 = p70.q.H(cd0Var4 != null ? cd0Var4.B : null, "human");
        }
        return new b01(str, str2, str3, arrayList2, false, null, null, null, null, null, null, null, null, false, z17, str4, arrayListCZ, z27, str5, str6, z, z8, str7, z10, str8, num, z11, z13, nVar, l, bVar, z14, false, z15, z16, null, null, b41Var, b60Var, b27Var, z28, strZ, b0Var != null ? (j18.ns) b0Var.CG : null, z26, z31, z18, null, null, z29, 540656, 98354);
    }

    public static final dp6 B1(p70.b7 b7Var, p70.b7 b7Var2, p70.b2 b2Var, cb0 cb0Var, boolean z, String str) {
        String strF = dx.F(str);
        if (strF.length() <= 0) {
            strF = null;
        }
        if (strF == null) {
            return null;
        }
        j18.pd pdVar = (j18.pd) b7Var.CF;
        if (pdVar != null) {
            b7Var.CF = null;
            return new j18.p4(strF, pdVar);
        }
        b59 b59Var = (b59) b7Var2.CF;
        if (b59Var != null) {
            b7Var2.CF = null;
            return new b55(strF, z, b59Var);
        }
        if (!b2Var.CF) {
            return new dp7(strF, z, 2);
        }
        b2Var.CF = false;
        return new f33(strF, cb0Var);
    }

    public static final dp7 B2(String str, boolean z, p70.b5 b5Var, String str2) {
        if (str == null) {
            if (z) {
                str = Z(str2);
            } else {
                Set set = dx.B;
                int i = b5Var.CF;
                if (i != 0) {
                    String strSubstring = str2;
                    String string = str2;
                    int i24 = 0;
                    if (i != 0) {
                        while (true) {
                            if (i24 >= i) {
                                string = p79.x.FG(strSubstring).toString();
                                break;
                            }
                            p79.s sVarC = C.C(strSubstring, 0);
                            if (sVarC == null) {
                                string = p79.x.FG(strSubstring).toString();
                                break;
                            }
                            strSubstring = strSubstring.substring(sVarC.D().CG + 1);
                            i24++;
                        }
                    }
                    if (string.length() < str2.length()) {
                        b5Var.CF = 0;
                    }
                    str2 = string;
                }
                str = dx.J(str2);
            }
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        return new dp7(str, false, 6);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public static final j18.cp B3(cf8 cf8Var) {
        boolean z;
        Integer num = 0;
        Integer num2 = cf8Var.B;
        if (num2 == null) {
            z = cf8Var.C == null;
        }
        if (z) {
            num2 = num;
        }
        num = z ? 0 : cf8Var.C;
        Long l = cf8Var.D;
        if (num2 != null && num != null && l != null) {
            j18.cp cpVar = new j18.cp(num2.intValue(), num.intValue(), l.longValue());
            if (!cpVar.B38() || cpVar.D != 0) {
                return cpVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    public static final List B4(List list, List list2, long j) {
        Object f73Var;
        int i;
        boolean z;
        Long l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f75 f75Var = (f75) it.next();
            linkedHashMap.put(M(f75Var), f75Var);
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            cj3 cj3Var = (cj3) it2.next();
            f75 f75Var2 = (f75) linkedHashMap.get(L(cj3Var));
            if (cj3Var instanceof cj2) {
                cj2 cj2Var = (cj2) cj3Var;
                f73Var = new f74(cj2Var.B, cj2Var.C);
            } else {
                f73Var = null;
                if (cj3Var instanceof ch9) {
                    f73 f73Var2 = f75Var2 instanceof f73 ? (f73) f75Var2 : null;
                    ch9 ch9Var = (ch9) cj3Var;
                    String str = ch9Var.D;
                    if (str == null) {
                        i = 1;
                    } else {
                        int iHashCode = str.hashCode();
                        if (iHashCode == -1001078227) {
                            boolean zEquals = str.equals("progress");
                            i = 2;
                            if (!zEquals) {
                                i = 1;
                            }
                        } else if (iHashCode == 3089282) {
                            boolean zEquals2 = str.equals("done");
                            i = 3;
                            if (!zEquals2) {
                                i = 1;
                            }
                        } else if (iHashCode == 96784904) {
                            boolean zEquals3 = str.equals("error");
                            i = 4;
                            if (!zEquals3) {
                                i = 1;
                            }
                        } else {
                            i = 1;
                        }
                    }
                    Long lValueOf = ch9Var.N;
                    if (lValueOf == null) {
                        lValueOf = null;
                        if (i != 1) {
                            long jLongValue = j;
                            if (f73Var2 != null && (l = f73Var2.K9) != null) {
                                jLongValue = l.longValue();
                            }
                            lValueOf = Long.valueOf(jLongValue);
                        }
                    }
                    int i24 = ch9Var.B;
                    String str2 = ch9Var.C;
                    Integer num = ch9Var.F;
                    String str3 = ch9Var.G;
                    Integer num2 = ch9Var.H;
                    Integer num3 = ch9Var.J;
                    Long l52 = ch9Var.K;
                    String str4 = ch9Var.L;
                    Long l53 = ch9Var.M;
                    String str5 = ch9Var.P;
                    String str6 = ch9Var.Q;
                    String str7 = ch9Var.R;
                    String str8 = ch9Var.S;
                    if (!p70.q.H(ch9Var.T, "remote")) {
                        z = ch9Var.V != null;
                    }
                    f73Var = new f73(i24, str2, i, num, str3, num2, num3, num3, l52, str4, l53, lValueOf, str5, str6, str7, str8, z, ch9Var.W, ch9Var.X, ch9Var.Z, ch9Var.B0, ch9Var.B1, ch9Var.B2, ch9Var.B3 != null, null, 16777216);
                }
            }
            if (f73Var != null) {
                linkedHashMap.put(L(cj3Var), f73Var);
            }
        }
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        return p52.b2.DT(collectionValues);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public static final p80.n C(String str, String str2) {
        p80.n nVarF;
        if (str == null || p79.x.D1(str)) {
            return null;
        }
        if (p79.x.D1(str)) {
            nVarF = null;
        } else {
            try {
                p80.n nVar = p80.n.CH;
                nVarF = p80.h.F(str);
            } catch (IllegalArgumentException unused) {
                nVarF = null;
            }
        }
        if (nVarF != null) {
            p76.k kVar = D;
            kVar.getClass();
            if (!l36.b.K(kVar, nVarF)) {
                nVarF = null;
            }
        } else {
            nVarF = null;
        }
        if (nVarF == null) {
            c92.h hVar = c92.k.B;
            c92.k.B(c92.j.CJ, str2, null);
        }
        return nVarF;
    }

    public static final d82 D(cc0 cc0Var) {
        String strX;
        String strX2;
        q14.b4 b4VarK = K(cc0Var);
        q14.n nVar = b4VarK != null ? (q14.n) b4VarK.get("commands") : null;
        q14.f fVar = nVar instanceof q14.f ? (q14.f) nVar : null;
        if (fVar == null) {
            return null;
        }
        List<q14.n> list = fVar.CF;
        Map linkedHashMap = new LinkedHashMap();
        for (q14.n nVar2 : list) {
            q14.b4 b4Var = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
            if (b4Var != null && (strX = X(b4Var, "name")) != null && (strX2 = X(b4Var, "description")) != null && !linkedHashMap.containsKey(strX)) {
                linkedHashMap.put(strX, strX2);
            }
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = p52.bb.CF;
        }
        ArrayList arrayList = new ArrayList();
        for (q14.n nVar3 : list) {
            q14.b4 b4Var2 = nVar3 instanceof q14.b4 ? (q14.b4) nVar3 : null;
            String strX3 = null;
            if (b4Var2 != null) {
                if (!p70.q.H(b4Var2.get("builtin"), q14.p.B(Boolean.TRUE))) {
                    b4Var2 = null;
                }
                if (b4Var2 != null) {
                    strX3 = X(b4Var2, "name");
                }
            }
            if (strX3 != null) {
                arrayList.add(strX3);
            }
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        if (linkedHashMap != null) {
            return new d82(arrayList, linkedHashMap);
        }
        return null;
    }

    public static final String F(cc0 cc0Var) {
        q14.n nVar;
        q14.b4 b4VarK = K(cc0Var);
        if (b4VarK == null || (nVar = (q14.n) b4VarK.get("current_model")) == null || (nVar instanceof q14.b1)) {
            return null;
        }
        if (X(b4VarK, "current_model") == null) {
            c92.h hVar = c92.k.B;
            c92.k.B(c92.j.CJ, "InitializeAck.current_model", null);
        }
        return G(cc0Var);
    }

    public static final String G(cc0 cc0Var) {
        String strX;
        q14.b4 b4VarK = K(cc0Var);
        if (b4VarK == null || (strX = X(b4VarK, "current_model")) == null || p79.x.D1(strX)) {
            return null;
        }
        return strX;
    }

    public static final p80.n H(cc9 cc9Var) {
        p80.n nVarC = C(cc9Var.B4, "SdkMessageEvent.timestamp");
        return nVarC == null ? C(cc9Var.B5, "SdkMessageEvent.created_at") : nVarC;
    }

    public static final boolean J(cc0.b bVar) {
        String str;
        return (bVar.B42() || (str = bVar.D) == null || !p79.b5.C5(str, "session_paused:", false)) ? false : true;
    }

    public static final q14.b4 K(cc0 cc0Var) {
        cc0.b bVar = cc0Var.D;
        q14.n nVar = null;
        if (bVar != null) {
            if (!bVar.B42()) {
                bVar = null;
            }
            if (bVar != null) {
                nVar = bVar.G;
            }
        }
        if (nVar instanceof q14.b4) {
            return (q14.b4) nVar;
        }
        return null;
    }

    public static final String L(cj3 cj3Var) {
        if (cj3Var instanceof ch9) {
            return z7.d.R("workflow_agent:", ((ch9) cj3Var).B);
        }
        return cj3Var instanceof cj2 ? z7.d.R("workflow_phase:", ((cj2) cj3Var).B) : z7.d.R("unknown:", cj3Var.getIndex());
    }

    public static final String M(f75 f75Var) {
        if (f75Var != null) {
            return f75Var instanceof f73 ? z7.d.R("workflow_agent:", ((f73) f75Var).JX) : z7.d.R("workflow_phase:", ((f74) f75Var).B);
        }
        o80.k.X();
        return null;
    }

    public static final boolean N(cc9 cc9Var, b01 b01Var) {
        return (cc9Var.BS || !i90.l.V(b01Var) || Q(cc9Var)) ? false : true;
    }

    public static final boolean P(cb9 cb9Var) {
        q14.n nVar = cb9Var.D;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        if (b4Var == null || !p70.q.H(X(b4Var, "subtype"), "interrupt")) {
            return false;
        }
        Object obj = b4Var.get("send_now");
        q14.b9 b9Var = !(obj instanceof q14.b9) ? null : (q14.b9) obj;
        return !(b9Var != null ? p70.q.H(q14.p.H(b9Var), Boolean.TRUE) : false);
    }

    public static final boolean Q(cc9 cc9Var) {
        cc7 cc7Var;
        String strK;
        if (cc9Var.F != null) {
            return false;
        }
        cc6 cc6Var = cc9Var.H;
        cd5 cd5Var = cc6Var instanceof cd5 ? (cd5) cc6Var : null;
        if (cd5Var == null || !p70.q.H(cd5Var.B, "user") || (cc7Var = (cc7) p52.b2.D9(cd5Var.C)) == null || (strK = cd2.K(cc7Var)) == null) {
            return false;
        }
        return dx.L.contains(strK);
    }

    public static final boolean R(cc9 cc9Var) {
        List<cc7> list;
        if (!cc9Var.BS || cc9Var.F != null || p70.q.H(cc9Var.B3, Boolean.FALSE) || Q(cc9Var)) {
            return false;
        }
        cc6 cc6Var = cc9Var.H;
        cd5 cd5Var = cc6Var instanceof cd5 ? (cd5) cc6Var : null;
        if (cd5Var == null || (list = cd5Var.C) == null || list.isEmpty()) {
            return false;
        }
        for (cc7 cc7Var : list) {
            Set set = cd2.B;
            if ((cc7Var instanceof cf9) || (cc7Var instanceof cg0)) {
                if (list.isEmpty()) {
                    return true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((cc7) it.next()) instanceof cg3) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    public static final ArrayList S(List list, List list2, long j) {
        f73 f73Var;
        boolean z;
        boolean z8;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof f73) {
                arrayList.add(obj);
            }
        }
        int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            linkedHashMap.put(Integer.valueOf(((f73) obj2).JX), obj2);
        }
        List<Object> listB4 = B4(list, list2, j);
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(listB4, 10));
        for (Object objB38 : listB4) {
            f73 f73Var2 = objB38 instanceof f73 ? (f73) objB38 : null;
            if (f73Var2 != null && (f73Var = (f73) linkedHashMap.get(Integer.valueOf(f73Var2.JX))) != null) {
                f73 f73Var3 = (f73) objB38;
                String str = f73Var3.K2;
                if (str == null) {
                    str = f73Var.K2;
                }
                String str2 = f73Var3.KB;
                String str3 = str2;
                if (str2 == null) {
                    str3 = f73Var.KB;
                }
                String str4 = f73Var3.KC;
                if (str4 == null) {
                    str4 = f73Var.KC;
                }
                Integer num = str2 != null ? f73Var3.K5 : f73Var.K5;
                String str5 = f73Var3.KD;
                if (str5 == null) {
                    str5 = f73Var.KD;
                }
                String str6 = f73Var3.KF;
                if (str6 == null) {
                    str6 = f73Var.KF;
                    if (!p70.q.H(f73Var.JZ, f73Var3.JZ)) {
                        str6 = null;
                    }
                }
                if (!f73Var3.KG) {
                    z = f73Var.KG;
                }
                if (!f73Var3.KH) {
                    z8 = f73Var.KH;
                }
                String str7 = f73Var3.KJ;
                if (str7 == null) {
                    str7 = f73Var.KJ;
                }
                String str8 = f73Var3.KK;
                if (str8 == null) {
                    str8 = f73Var.KK;
                }
                objB38 = f73.B38(f73Var3, str, null, num, null, str3, str4, str5, str6, z, z8, str7, str8, false, 32509807);
            }
            arrayList2.add(objB38);
        }
        return arrayList2;
    }

    public static final b45 T(cf6 cf6Var) {
        String str;
        String str2 = cf6Var.D;
        if (cf6Var.CX != null || (!(p70.q.H(str2, "init") || p70.q.H(str2, "status")) || (str = cf6Var.G) == null)) {
            return null;
        }
        b45 b45VarBB = i94.ch.BB(str);
        if (b45VarBB == null) {
            c92.h hVar = c92.k.B;
            c92.k.B(c92.j.CG, "SdkSystemEvent.permissionMode", null);
        }
        return b45VarBB;
    }

    public static final q14.b4 V(cb9 cb9Var) {
        q14.n nVar = cb9Var.D;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        if (b4Var != null && cb9Var.G == null && p70.q.H(X(b4Var, "subtype"), "set_permission_mode")) {
            return b4Var;
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final b45 W(cc3 cc3Var) {
        q14.b4 b4VarV;
        String strX;
        b45 b45VarT;
        cf6 cf6Var = cc3Var instanceof cf6 ? (cf6) cc3Var : null;
        if (cf6Var != null && (b45VarT = T(cf6Var)) != null) {
            return b45VarT;
        }
        cb9 cb9Var = cc3Var instanceof cb9 ? (cb9) cc3Var : null;
        if (cb9Var == null || (b4VarV = V(cb9Var)) == null || (strX = X(b4VarV, "mode")) == null) {
            return null;
        }
        switch (strX.hashCode()) {
            case -1532588420:
                if (strX.equals("bypassPermissions")) {
                    return b45.CL;
                }
                return null;
            case 3005871:
                if (strX.equals("auto")) {
                    return b45.CH;
                }
                return null;
            case 3443497:
                if (strX.equals("plan")) {
                    return b45.CG;
                }
                return null;
            case 604214145:
                if (strX.equals("acceptEdits")) {
                    return b45.CJ;
                }
                return null;
            case 1544803905:
                if (strX.equals("default")) {
                    return b45.CF;
                }
                return null;
            case 1838999848:
                if (strX.equals("dontAsk")) {
                    return b45.CK;
                }
                return null;
            default:
                return null;
        }
    }

    public static final String X(q14.b4 b4Var, String str) {
        Object obj = b4Var.get(str);
        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D()) {
            b9Var = null;
        }
        if (b9Var != null) {
            return q14.p.J(b9Var);
        }
        return null;
    }

    public static final String Z(String str) {
        String string = p79.x.FG(str).toString();
        if (string.length() <= 0) {
            return null;
        }
        Set set = dx.B;
        if (dx.L.contains(string)) {
            return null;
        }
        return string;
    }
}
