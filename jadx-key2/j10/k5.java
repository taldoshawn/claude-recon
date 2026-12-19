package j10;

import d54.ss;
import j18.b03;
import j18.b45;
import j18.b48;
import j18.b54;
import j18.bn9;
import j18.cj7;
import j18.tt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k5 implements p69.b {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ String CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ boolean CM;
    public final /* synthetic */ boolean CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;

    public /* synthetic */ k5(com.anthropic.claude.sessions.store.f fVar, String str, List list, String str2, String str3, b03 b03Var, b45 b45Var, hx hxVar, cj7 cj7Var, boolean z, boolean z8, boolean z10, boolean z11, tt ttVar) {
        this.CP = fVar;
        this.CG = str;
        this.JX = list;
        this.CH = str2;
        this.CJ = str3;
        this.JZ = b03Var;
        this.K0 = b45Var;
        this.K1 = hxVar;
        this.K2 = cj7Var;
        this.CK = z;
        this.CL = z8;
        this.CM = z10;
        this.CN = z11;
        this.K3 = ttVar;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:153:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0105 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0138  */
    /* JADX WARN: Code duplicated, block: B:59:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x0149  */
    /* JADX WARN: Code duplicated, block: B:62:0x014c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x016c  */
    /* JADX WARN: Code duplicated, block: B:70:0x016f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0184  */
    /* JADX WARN: Code duplicated, block: B:78:0x019c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x019e  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:99:0x0212  */
    @Override // p69.b
    public final Object invoke() {
        List listS;
        String strJ;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i24;
        ArrayList arrayList4;
        int size3;
        int i39;
        q14.b4 b4Var;
        String strB9;
        q14.b4 b4Var2;
        q14.n nVar;
        q14.b4 b4Var3;
        q14.n nVar2;
        List list;
        b48 b48Var;
        String str;
        switch (this.CF) {
            case 0:
                boolean z = this.CK;
                String str2 = this.CG;
                l6 l6Var = (l6) this.K1;
                String str3 = this.CH;
                boolean z8 = this.CL;
                String str4 = this.CJ;
                boolean z10 = this.CM;
                Map map = (Map) this.K2;
                String str5 = (String) this.CP;
                boolean z11 = this.CN;
                String str6 = (String) this.JX;
                String str7 = (String) this.JZ;
                String str8 = (String) this.K0;
                bn9 bn9Var = (bn9) this.K3;
                if (z) {
                    List list2 = (List) ((Map) l6Var.BD.get()).get(str3);
                    Set set = m.B;
                    p52.b9 b9Var = p52.b9.CF;
                    String str9 = str2 != null ? str2 : "";
                    if (str9.length() != 0 && !k27.b.S(str9) && !m.H(str9) && !str9.equals("ClaudeInChromeDomain")) {
                        List list3 = m.J;
                        if (list3 == null || !list3.isEmpty()) {
                            Iterator it = list3.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    strJ = null;
                                    p51.k kVarBF = i94.b.BF(str9);
                                    if (kVarBF != null) {
                                    }
                                    if (p79.b5.C5(str9, "mcp__", false)) {
                                        if (list2 == null) {
                                            list2 = b9Var;
                                        }
                                        arrayList = new ArrayList();
                                        while (r16.hasNext()) {
                                            b48Var = (b48) obj;
                                            if (!p70.q.H(b48Var.B, "addRules")) {
                                            }
                                        }
                                        arrayList2 = new ArrayList();
                                        size = arrayList.size();
                                        i = 0;
                                        while (i < size) {
                                            Object obj = arrayList.get(i);
                                            i++;
                                            nVar2 = ((b48) obj).G;
                                            if (nVar2 instanceof q14.f) {
                                                list = (q14.f) nVar2;
                                            } else {
                                                list = null;
                                            }
                                            if (list == null) {
                                                list = b9Var;
                                            }
                                            p52.b7.BB(arrayList2, list);
                                        }
                                        arrayList3 = new ArrayList();
                                        size2 = arrayList2.size();
                                        i24 = 0;
                                        while (i24 < size2) {
                                            Object obj2 = arrayList2.get(i24);
                                            i24++;
                                            nVar = (q14.n) obj2;
                                            if (nVar instanceof q14.b4) {
                                                b4Var3 = (q14.b4) nVar;
                                            } else {
                                                b4Var3 = null;
                                            }
                                            if (b4Var3 != null) {
                                                arrayList3.add(b4Var3);
                                            }
                                        }
                                        arrayList4 = new ArrayList();
                                        size3 = arrayList3.size();
                                        i39 = 0;
                                        while (i39 < size3) {
                                            Object obj3 = arrayList3.get(i39);
                                            i39++;
                                            b4Var = (q14.b4) obj3;
                                            strB9 = m.B9(b4Var, "toolName");
                                            String strB10 = m.B9(b4Var, "ruleContent");
                                            if (b4Var.get("ruleContent") == null) {
                                                if (strJ != null) {
                                                    if (p70.q.H(strB9, "ClaudeInChromeDomain")) {
                                                        b4Var2 = null;
                                                    } else {
                                                        b4Var2 = null;
                                                    }
                                                } else if (strB9 == null) {
                                                    b4Var2 = null;
                                                } else {
                                                    b4Var2 = null;
                                                }
                                            } else if (strJ != null) {
                                                if (p70.q.H(strB9, "ClaudeInChromeDomain")) {
                                                    b4Var2 = null;
                                                } else {
                                                    b4Var2 = null;
                                                }
                                            } else if (strB9 == null) {
                                                b4Var2 = null;
                                            } else {
                                                b4Var2 = null;
                                            }
                                            if (b4Var2 != null) {
                                                arrayList4.add(b4Var2);
                                            }
                                        }
                                        List listBS = p52.b2.BS(arrayList4);
                                        if (listBS.isEmpty()) {
                                        }
                                    } else {
                                        if (list2 == null) {
                                            list2 = b9Var;
                                        }
                                        arrayList = new ArrayList();
                                        while (r16.hasNext()) {
                                            b48Var = (b48) obj;
                                            if (!p70.q.H(b48Var.B, "addRules")) {
                                            }
                                        }
                                        arrayList2 = new ArrayList();
                                        size = arrayList.size();
                                        i = 0;
                                        while (i < size) {
                                            Object obj4 = arrayList.get(i);
                                            i++;
                                            nVar2 = ((b48) obj4).G;
                                            if (nVar2 instanceof q14.f) {
                                                list = (q14.f) nVar2;
                                            } else {
                                                list = null;
                                            }
                                            if (list == null) {
                                                list = b9Var;
                                            }
                                            p52.b7.BB(arrayList2, list);
                                        }
                                        arrayList3 = new ArrayList();
                                        size2 = arrayList2.size();
                                        i24 = 0;
                                        while (i24 < size2) {
                                            Object obj5 = arrayList2.get(i24);
                                            i24++;
                                            nVar = (q14.n) obj5;
                                            if (nVar instanceof q14.b4) {
                                                b4Var3 = (q14.b4) nVar;
                                            } else {
                                                b4Var3 = null;
                                            }
                                            if (b4Var3 != null) {
                                                arrayList3.add(b4Var3);
                                            }
                                        }
                                        arrayList4 = new ArrayList();
                                        size3 = arrayList3.size();
                                        i39 = 0;
                                        while (i39 < size3) {
                                            Object obj6 = arrayList3.get(i39);
                                            i39++;
                                            b4Var = (q14.b4) obj6;
                                            strB9 = m.B9(b4Var, "toolName");
                                            String strB11 = m.B9(b4Var, "ruleContent");
                                            if (b4Var.get("ruleContent") == null) {
                                                if (strJ != null) {
                                                    if (p70.q.H(strB9, "ClaudeInChromeDomain")) {
                                                        b4Var2 = null;
                                                    } else {
                                                        b4Var2 = null;
                                                    }
                                                } else if (strB9 == null) {
                                                    b4Var2 = null;
                                                } else {
                                                    b4Var2 = null;
                                                }
                                            } else if (strJ != null) {
                                                if (p70.q.H(strB9, "ClaudeInChromeDomain")) {
                                                    b4Var2 = null;
                                                } else {
                                                    b4Var2 = null;
                                                }
                                            } else if (strB9 == null) {
                                                b4Var2 = null;
                                            } else {
                                                b4Var2 = null;
                                            }
                                            if (b4Var2 != null) {
                                                arrayList4.add(b4Var2);
                                            }
                                        }
                                        List listBS2 = p52.b2.BS(arrayList4);
                                        if (listBS2.isEmpty()) {
                                        }
                                    }
                                } else if (p79.b5.C5(str9, (String) it.next(), false)) {
                                    strJ = m.J(list2);
                                    if (strJ != null) {
                                        if (m.H(strJ)) {
                                            strJ = null;
                                        }
                                        if (strJ != null) {
                                            p51.k kVarBF2 = i94.b.BF(str9);
                                            String strW = kVarBF2 != null ? e8.l.W("mcp__", (String) kVarBF2.CF) : null;
                                            if (p79.b5.C5(str9, "mcp__", false) || strW != null) {
                                                if (list2 == null) {
                                                    list2 = b9Var;
                                                }
                                                arrayList = new ArrayList();
                                                for (Object obj7 : list2) {
                                                    b48Var = (b48) obj7;
                                                    if (!p70.q.H(b48Var.B, "addRules") && ((str = b48Var.F) == null || str.equals("allow"))) {
                                                        arrayList.add(obj7);
                                                    }
                                                }
                                                arrayList2 = new ArrayList();
                                                size = arrayList.size();
                                                i = 0;
                                                while (i < size) {
                                                    Object obj8 = arrayList.get(i);
                                                    i++;
                                                    nVar2 = ((b48) obj8).G;
                                                    if (nVar2 instanceof q14.f) {
                                                        list = (q14.f) nVar2;
                                                    } else {
                                                        list = null;
                                                    }
                                                    if (list == null) {
                                                        list = b9Var;
                                                    }
                                                    p52.b7.BB(arrayList2, list);
                                                }
                                                arrayList3 = new ArrayList();
                                                size2 = arrayList2.size();
                                                i24 = 0;
                                                while (i24 < size2) {
                                                    Object obj9 = arrayList2.get(i24);
                                                    i24++;
                                                    nVar = (q14.n) obj9;
                                                    if (nVar instanceof q14.b4) {
                                                        b4Var3 = (q14.b4) nVar;
                                                    } else {
                                                        b4Var3 = null;
                                                    }
                                                    if (b4Var3 != null) {
                                                        arrayList3.add(b4Var3);
                                                    }
                                                }
                                                arrayList4 = new ArrayList();
                                                size3 = arrayList3.size();
                                                i39 = 0;
                                                while (i39 < size3) {
                                                    Object obj10 = arrayList3.get(i39);
                                                    i39++;
                                                    b4Var = (q14.b4) obj10;
                                                    strB9 = m.B9(b4Var, "toolName");
                                                    String strB12 = m.B9(b4Var, "ruleContent");
                                                    if (b4Var.get("ruleContent") == null && strB12 == null) {
                                                        b4Var2 = null;
                                                    } else if (strJ != null) {
                                                        if (p70.q.H(strB9, "ClaudeInChromeDomain") || !p70.q.H(strB12, strJ)) {
                                                            b4Var2 = null;
                                                        } else {
                                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                            b4Var2 = new q14.b4(linkedHashMap);
                                                        }
                                                    } else if (strB9 == null && (strB9.equals(str9) || strB9.equals(strW))) {
                                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                        if (strB12 != null) {
                                                        }
                                                        b4Var2 = new q14.b4(linkedHashMap2);
                                                    } else {
                                                        b4Var2 = null;
                                                    }
                                                    if (b4Var2 != null) {
                                                        arrayList4.add(b4Var2);
                                                    }
                                                }
                                                List listBS3 = p52.b2.BS(arrayList4);
                                                listS = listBS3.isEmpty() ? null : p52.v.S(new b48("addRules", null, new q14.f(listBS3), 34));
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            strJ = null;
                            p51.k kVarBF3 = i94.b.BF(str9);
                            if (kVarBF3 != null) {
                            }
                            if (p79.b5.C5(str9, "mcp__", false)) {
                                if (list2 == null) {
                                    list2 = b9Var;
                                }
                                arrayList = new ArrayList();
                                while (r16.hasNext()) {
                                    b48Var = (b48) obj7;
                                    if (!p70.q.H(b48Var.B, "addRules")) {
                                    }
                                }
                                arrayList2 = new ArrayList();
                                size = arrayList.size();
                                i = 0;
                                while (i < size) {
                                    Object obj11 = arrayList.get(i);
                                    i++;
                                    nVar2 = ((b48) obj11).G;
                                    if (nVar2 instanceof q14.f) {
                                        list = (q14.f) nVar2;
                                    } else {
                                        list = null;
                                    }
                                    if (list == null) {
                                        list = b9Var;
                                    }
                                    p52.b7.BB(arrayList2, list);
                                }
                                arrayList3 = new ArrayList();
                                size2 = arrayList2.size();
                                i24 = 0;
                                while (i24 < size2) {
                                    Object obj12 = arrayList2.get(i24);
                                    i24++;
                                    nVar = (q14.n) obj12;
                                    if (nVar instanceof q14.b4) {
                                        b4Var3 = (q14.b4) nVar;
                                    } else {
                                        b4Var3 = null;
                                    }
                                    if (b4Var3 != null) {
                                        arrayList3.add(b4Var3);
                                    }
                                }
                                arrayList4 = new ArrayList();
                                size3 = arrayList3.size();
                                i39 = 0;
                                while (i39 < size3) {
                                    Object obj13 = arrayList3.get(i39);
                                    i39++;
                                    b4Var = (q14.b4) obj13;
                                    strB9 = m.B9(b4Var, "toolName");
                                    String strB13 = m.B9(b4Var, "ruleContent");
                                    if (b4Var.get("ruleContent") == null) {
                                        if (strJ != null) {
                                            if (p70.q.H(strB9, "ClaudeInChromeDomain")) {
                                                b4Var2 = null;
                                            } else {
                                                b4Var2 = null;
                                            }
                                        } else if (strB9 == null) {
                                            b4Var2 = null;
                                        } else {
                                            b4Var2 = null;
                                        }
                                    } else if (strJ != null) {
                                        if (p70.q.H(strB9, "ClaudeInChromeDomain")) {
                                            b4Var2 = null;
                                        } else {
                                            b4Var2 = null;
                                        }
                                    } else if (strB9 == null) {
                                        b4Var2 = null;
                                    } else {
                                        b4Var2 = null;
                                    }
                                    if (b4Var2 != null) {
                                        arrayList4.add(b4Var2);
                                    }
                                }
                                List listBS4 = p52.b2.BS(arrayList4);
                                if (listBS4.isEmpty()) {
                                }
                            } else {
                                if (list2 == null) {
                                    list2 = b9Var;
                                }
                                arrayList = new ArrayList();
                                while (r16.hasNext()) {
                                    b48Var = (b48) obj7;
                                    if (!p70.q.H(b48Var.B, "addRules")) {
                                    }
                                }
                                arrayList2 = new ArrayList();
                                size = arrayList.size();
                                i = 0;
                                while (i < size) {
                                    Object obj14 = arrayList.get(i);
                                    i++;
                                    nVar2 = ((b48) obj14).G;
                                    if (nVar2 instanceof q14.f) {
                                        list = (q14.f) nVar2;
                                    } else {
                                        list = null;
                                    }
                                    if (list == null) {
                                        list = b9Var;
                                    }
                                    p52.b7.BB(arrayList2, list);
                                }
                                arrayList3 = new ArrayList();
                                size2 = arrayList2.size();
                                i24 = 0;
                                while (i24 < size2) {
                                    Object obj15 = arrayList2.get(i24);
                                    i24++;
                                    nVar = (q14.n) obj15;
                                    if (nVar instanceof q14.b4) {
                                        b4Var3 = (q14.b4) nVar;
                                    } else {
                                        b4Var3 = null;
                                    }
                                    if (b4Var3 != null) {
                                        arrayList3.add(b4Var3);
                                    }
                                }
                                arrayList4 = new ArrayList();
                                size3 = arrayList3.size();
                                i39 = 0;
                                while (i39 < size3) {
                                    Object obj16 = arrayList3.get(i39);
                                    i39++;
                                    b4Var = (q14.b4) obj16;
                                    strB9 = m.B9(b4Var, "toolName");
                                    String strB14 = m.B9(b4Var, "ruleContent");
                                    if (b4Var.get("ruleContent") == null) {
                                        if (strJ != null) {
                                            if (p70.q.H(strB9, "ClaudeInChromeDomain")) {
                                                b4Var2 = null;
                                            } else {
                                                b4Var2 = null;
                                            }
                                        } else if (strB9 == null) {
                                            b4Var2 = null;
                                        } else {
                                            b4Var2 = null;
                                        }
                                    } else if (strJ != null) {
                                        if (p70.q.H(strB9, "ClaudeInChromeDomain")) {
                                            b4Var2 = null;
                                        } else {
                                            b4Var2 = null;
                                        }
                                    } else if (strB9 == null) {
                                        b4Var2 = null;
                                    } else {
                                        b4Var2 = null;
                                    }
                                    if (b4Var2 != null) {
                                        arrayList4.add(b4Var2);
                                    }
                                }
                                List listBS5 = p52.b2.BS(arrayList4);
                                if (listBS5.isEmpty()) {
                                }
                            }
                        }
                    }
                    if (listS == null) {
                        if (z8) {
                            p79.v vVar = hp.B;
                            String str10 = str2 != null ? str2 : "";
                            p51.k kVarBF4 = i94.b.BF(str10);
                            if (kVarBF4 != null) {
                                String str11 = (String) kVarBF4.CF;
                                String str12 = (String) kVarBF4.CG;
                                if (m.H(str10)) {
                                    listS = null;
                                } else {
                                    int i100 = 0;
                                    if (k27.b.S(str10)) {
                                        listS = null;
                                    } else {
                                        while (true) {
                                            if (i100 < str10.length()) {
                                                char cCharAt = str10.charAt(i100);
                                                if ('!' <= cCharAt && cCharAt < 127) {
                                                    i100++;
                                                }
                                            } else {
                                                String strB = hp.B(str11);
                                                if (!hp.C.contains(strB) && !hp.D.contains(strB) && (!strB.equals(hp.F) || !hp.G.contains(hp.B(str12)))) {
                                                    ArrayList arrayList5 = hp.H;
                                                    if (arrayList5 == null || !arrayList5.isEmpty()) {
                                                        int size4 = arrayList5.size();
                                                        int i101 = 0;
                                                        while (true) {
                                                            if (i101 < size4) {
                                                                Object obj17 = arrayList5.get(i101);
                                                                i101++;
                                                                if (p79.b5.BW(hp.B(str10), (String) obj17, false)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                                    listS = p52.v.S(new b48("addRules", null, new q14.f(p52.v.S(new q14.b4(linkedHashMap3))), 34));
                                                }
                                            }
                                            listS = null;
                                        }
                                    }
                                }
                            } else {
                                listS = null;
                            }
                        } else {
                            listS = null;
                        }
                    }
                } else {
                    listS = null;
                }
                if (z8 && listS == null) {
                    g31.j jVar = g31.j.CG;
                    c48.m mVar = g31.l.B;
                    if (mVar != null && mVar.H(jVar)) {
                        mVar.J(jVar, "Claude", ss.N("Scheduled-runs approval for ", str4, " carries no session rule; the run will ask again"));
                    }
                }
                g73.b bVar = l6Var.K;
                String strConcat = null;
                if (str5 != null) {
                    List list4 = b54.B;
                    strConcat = "The user doesn't want to proceed with this tool use. The tool use was rejected (eg. if it was a file edit, the new_string was NOT written to the file). To tell you how to proceed, the user said:\n".concat(str5);
                }
                return m.G(bVar, str3, str4, str2, z10, map, listS, strConcat, z11, false, str6, str7, str2 != null, null, str8, bn9Var, 24576);
            default:
                ((com.anthropic.claude.sessions.store.f) this.CP).B0(this.CG, (List) this.JX, this.CH, this.CJ, (b03) this.JZ, (b45) this.K0, (hx) this.K1, (cj7) this.K2, this.CK, this.CL, this.CM, this.CN, (tt) this.K3);
                return p51.b2.B;
        }
    }

    public /* synthetic */ k5(boolean z, String str, l6 l6Var, String str2, boolean z8, String str3, boolean z10, Map map, String str4, boolean z11, String str5, String str6, String str7, bn9 bn9Var) {
        this.CK = z;
        this.CG = str;
        this.K1 = l6Var;
        this.CH = str2;
        this.CL = z8;
        this.CJ = str3;
        this.CM = z10;
        this.K2 = map;
        this.CP = str4;
        this.CN = z11;
        this.JX = str5;
        this.JZ = str6;
        this.K0 = str7;
        this.K3 = bn9Var;
    }
}
