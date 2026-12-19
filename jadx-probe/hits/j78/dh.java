package j78;

import j84.nm;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class dh {
    public static final p76.n B = new p76.n(1, 99, 1);
    public static final Set C = p52.t.D9(new String[]{"stat_badge_value_line", "rows", "stat_badge_split"});
    public static final h9.b7 D = new h9.b7(new j57.bh((byte) 16), (byte) 1);
    public static final Set F = p52.t.D9(new String[]{"after_bills", "runway"});
    public static final Set G = p52.t.D9(new String[]{"merchants", "categories", "subscriptions", "bills", "recent_transactions", "days", "retirement"});
    public static final List H = p52.v.T(new f7("chat_ideas", null, null, new m7(true, m8.CG, null, null), 54), new f7("categories", null, null, null, 62), new f7("cash_flow", "stat_flow_month", null, null, 60), new f7("noticed", "insight", null, null, 60), new f7("accounts", null, null, null, 62), new f7("debt", null, null, null, 62), new f7("bills", null, null, null, 62), new f7("recent_transactions", "pills_rows_no_total", null, null, 60));
    public static final LinkedHashSet J = p52.bs.B8(j84.jh.M, j84.jh.L);
    public static final Set K = p52.t.D9(new String[]{"merchants", "categories", "days", "custom"});
    public static final Set L = p52.t.D9(new String[]{"account_history", "accounts", "after_bills", "bills", "budget", "calculator", "cash_flow", "categories", "chat_ideas", "daily_review", "days", "debt", "income", "investments", "merchants", "net_worth", "noticed", "recent_transactions", "runway", "spending", "subscriptions"});
    public static final p79.v M = new p79.v("[A-Za-z0-9_]{1,24}");
    public static final Set N = p52.t.D9(new String[]{"", "days"});
    public static final h9.b7 P = new h9.b7(new j57.bh((byte) 18), (byte) 1);
    public static final h9.b7 Q = new h9.b7(new j57.bh((byte) 19), (byte) 1);
    public static final h9.b7 R = new h9.b7(new j57.bh((byte) 20), (byte) 1);
    public static final h9.b7 S = new h9.b7(new j57.bh((byte) 21), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    public static final h39.b0 B(List list) {
        boolean z;
        Integer num;
        h39.b0 b0VarX = X(list);
        if (b0VarX != null) {
            return b0VarX;
        }
        Object objD9 = p52.b2.D9(list);
        d09.gt gtVar = objD9 instanceof d09.gt ? (d09.gt) objD9 : null;
        Object obj = null;
        if (gtVar != null) {
            dc dcVarBJ = BJ(gtVar.B, gtVar.C, false, Boolean.valueOf(gtVar.F), null, 48);
            if (dcVarBJ != null) {
                if (gtVar.D) {
                    dcVarBJ = null;
                }
                if (dcVarBJ != null) {
                    return new h39.b0(obj, dcVarBJ);
                }
            }
        } else {
            Object objCF = p52.b2.CF(list);
            d09.gt gtVar2 = objCF instanceof d09.gt ? (d09.gt) objCF : null;
            if (gtVar2 != null && (num = gtVar2.B) != null && num.intValue() == 0 && gtVar2.F && !gtVar2.C) {
                z = gtVar2.D ? false : true;
            }
            if (z) {
                list = p52.b2.BV(list, 1);
            }
            if (list.size() % 2 == 0) {
                ArrayList arrayListF0 = p52.b2.F0(list, 2, 2, true);
                ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListF0, 10));
                int size = arrayListF0.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayListF0.get(i);
                    i++;
                    List list2 = (List) obj2;
                    cn cnVarT = T((d09.h0) list2.get(0), (d09.h0) list2.get(1));
                    if (cnVarT != null) {
                        arrayList.add(cnVarT);
                    }
                }
                int size2 = arrayList.size();
                if (2 > size2 || size2 >= 100) {
                    arrayList = null;
                }
                b bVar = arrayList != null ? new b(arrayList, z) : null;
                if (bVar != null) {
                    return new h39.b0(obj, bVar);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0177  */
    /* JADX WARN: Code duplicated, block: B:107:0x0182  */
    /* JADX WARN: Code duplicated, block: B:109:0x018c  */
    /* JADX WARN: Code duplicated, block: B:110:0x018f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0194  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:267:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:341:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:410:0x0597  */
    /* JADX WARN: Code duplicated, block: B:487:0x0192 A[EDGE_INSN: B:487:0x0192->B:112:0x0192 BREAK  A[LOOP:3: B:105:0x017b->B:491:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x01b8 A[EDGE_INSN: B:492:0x01b8->B:122:0x01b8 BREAK  A[LOOP:4: B:114:0x019a->B:496:0x019a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:497:0x019a A[SYNTHETIC] */
    public static final h39.b0 B0(d09.ct ctVar, p69.b bVar) {
        Integer num;
        d09.dz dzVar;
        cc ccVar;
        boolean z;
        List list;
        dc dcVarB3;
        boolean z8;
        fl flVarBD;
        h39.b0 b0VarX;
        Object btVar;
        Integer numValueOf;
        q02.b9 b9Var;
        Iterator it;
        d09.g9 g9Var;
        cl cgVar;
        Iterator it2;
        Object next;
        ck ckVar;
        Integer num2;
        d09.h0 h0Var;
        Object obj;
        boolean z10;
        Object obj2 = null;
        if (p70.q.H(ctVar.C, "chat_ideas")) {
            List list2 = ctVar.F;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list2) {
                if (obj3 instanceof d09.d4) {
                    arrayList.add(obj3);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                if (arrayList.isEmpty()) {
                    z10 = false;
                    break;
                }
                int size = arrayList.size();
                int i = 0;
                do {
                    if (i >= size) {
                        z10 = false;
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                    z10 = true;
                } while (!j84.k5.J((d09.d4) obj));
                m8 m8VarBN = BN(ctVar);
                d09.gw gwVarBM = BM(ctVar);
                List list3 = gwVarBM != null ? gwVarBM.C : null;
                d09.gw gwVarBM2 = BM(ctVar);
                String str = gwVarBM2 != null ? gwVarBM2.D : null;
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (str == null || str.length() == 0) {
                    str = null;
                }
                m7 m7Var = new m7(z10, m8VarBN, list3, str);
                if (z10 && m8VarBN == m8.CF && list3 == null && str == null) {
                    m7Var = null;
                }
                if (m7Var != null) {
                    return new h39.b0(obj2, m7Var);
                }
            }
        } else {
            List list4 = ctVar.B5;
            if (list4 != null) {
                if (p70.q.H(ctVar.C, "cash_flow")) {
                    d09.bj bjVar = ctVar.X;
                    if (bjVar != null) {
                        return F(list4, p70.q.H(bjVar.K("chart"), "none"), S(bjVar) == 3);
                    }
                } else if (p70.q.H(ctVar.C, "debt")) {
                    if (ctVar.X != null) {
                        return M(list4);
                    }
                } else if (p70.q.H(ctVar.C, "accounts")) {
                    d09.bj bjVar2 = ctVar.X;
                    if (bjVar2 != null) {
                        d09.lw lwVarC = bjVar2.C("chart");
                        if (lwVarC != null ? p70.q.H(lwVarC.B(), Boolean.FALSE) : false) {
                            return B(list4);
                        }
                    }
                } else if (p70.q.H(ctVar.C, "calendar")) {
                    h39.b0 b0VarX2 = X(list4);
                    if (b0VarX2 != null) {
                        return b0VarX2;
                    }
                    List list5 = ctVar.F;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list5) {
                        if (obj4 instanceof d09.cq) {
                            arrayList2.add(obj4);
                        }
                    }
                    d09.cq cqVar = (d09.cq) p52.b2.D9(arrayList2);
                    if (cqVar != null && (b9Var = cqVar.B) != null) {
                        q02.n nVar = (q02.n) bVar.invoke();
                        Integer numValueOf2 = nVar != null ? Integer.valueOf(((b9Var.CF.lengthOfMonth() + nm.BT(b9Var, nVar)) + 6) / 7) : null;
                        if (P(ctVar.X) && list4.size() == 2 && (list4.get(0) instanceof d09.gh)) {
                            Object obj5 = list4.get(1);
                            d09.g9 g9Var2 = obj5 instanceof d09.g9 ? (d09.g9) obj5 : null;
                            if (g9Var2 == null || g9Var2.B) {
                                it = list4.iterator();
                                do {
                                    g9Var = null;
                                    if (it.hasNext()) {
                                        break;
                                        break;
                                    }
                                    h0Var = (d09.h0) it.next();
                                    if (h0Var instanceof d09.g9) {
                                        g9Var = (d09.g9) h0Var;
                                    } else {
                                        g9Var = null;
                                    }
                                } while (g9Var == null);
                                if (g9Var != null) {
                                    it2 = ck.CH.iterator();
                                    while (true) {
                                        next = null;
                                        if (it2.hasNext()) {
                                            break;
                                            break;
                                        }
                                        next = it2.next();
                                        ckVar = (ck) next;
                                        if (g9Var.B) {
                                            byte b = ckVar.CF;
                                            num2 = g9Var.C;
                                            if (num2 != null) {
                                                continue;
                                            }
                                        }
                                    }
                                    ck ckVar2 = (ck) next;
                                    if (ckVar2 != null) {
                                    }
                                    if (cgVar == null) {
                                        cgVar = cj.CH;
                                    }
                                } else {
                                    cgVar = cj.CH;
                                }
                            } else {
                                cgVar = ch.CH;
                            }
                        } else {
                            it = list4.iterator();
                            do {
                                g9Var = null;
                                if (it.hasNext()) {
                                    break;
                                }
                                h0Var = (d09.h0) it.next();
                                if (h0Var instanceof d09.g9) {
                                    g9Var = (d09.g9) h0Var;
                                } else {
                                    g9Var = null;
                                }
                            } while (g9Var == null);
                            if (g9Var != null) {
                                it2 = ck.CH.iterator();
                                while (true) {
                                    next = null;
                                    if (it2.hasNext()) {
                                        break;
                                    }
                                    next = it2.next();
                                    ckVar = (ck) next;
                                    if (g9Var.B) {
                                        byte b44 = ckVar.CF;
                                        num2 = g9Var.C;
                                        if (num2 != null && b44 == num2.intValue()) {
                                            break;
                                        }
                                    }
                                }
                                ck ckVar3 = (ck) next;
                                cgVar = ckVar3 != null ? new cg(ckVar3, g9Var.D) : null;
                                if (cgVar == null) {
                                    cgVar = cj.CH;
                                }
                            } else {
                                cgVar = cj.CH;
                            }
                        }
                        cm cmVar = null;
                        if (numValueOf2 != null) {
                            int iIntValue = numValueOf2.intValue();
                            if (4 > iIntValue || iIntValue >= 7) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                cmVar = new cm(numValueOf2.intValue(), cgVar);
                            }
                        }
                        if (cmVar != null) {
                            return new h39.b0(obj2, cmVar);
                        }
                    }
                } else if (p70.q.H(ctVar.C, "budget")) {
                    d09.bj bjVar3 = ctVar.X;
                    if (bjVar3 != null) {
                        d09.h0 h0Var2 = (d09.h0) p52.b2.D9(list4);
                        if (h0Var2 instanceof d09.gk) {
                            numValueOf = ((d09.gk) h0Var2).B;
                            if (numValueOf == null || numValueOf.intValue() < 0) {
                                numValueOf = null;
                            }
                        } else if (p70.q.H(h0Var2, d09.gc.INSTANCE)) {
                            numValueOf = 0;
                        } else {
                            if (!(h0Var2 instanceof d09.gt) && !(h0Var2 instanceof d09.gs) && !(h0Var2 instanceof d09.gg) && !p70.q.H(h0Var2, d09.gp.INSTANCE) && !(h0Var2 instanceof d09.gf) && !p70.q.H(h0Var2, d09.gm.INSTANCE) && !(h0Var2 instanceof d09.gl) && !(h0Var2 instanceof d09.gj) && !(h0Var2 instanceof d09.gh) && !(h0Var2 instanceof d09.g9) && !(h0Var2 instanceof d09.gw) && !p70.q.H(h0Var2, d09.g8.INSTANCE) && !p70.q.H(h0Var2, d09.gx.INSTANCE) && !p70.q.H(h0Var2, d09.gb.INSTANCE) && !p70.q.H(h0Var2, d09.gr.INSTANCE) && !(h0Var2 instanceof d09.gv) && !(h0Var2 instanceof d09.gz) && !p70.q.H(h0Var2, d09.gq.INSTANCE) && !p70.q.H(h0Var2, d09.gn.INSTANCE) && h0Var2 != null) {
                                o80.k.X();
                                return null;
                            }
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            int iIntValue2 = numValueOf.intValue();
                            Integer numD = bjVar3.D();
                            if ((numD != null ? numD.intValue() : 0) >= 2) {
                                if (iIntValue2 < 1) {
                                    iIntValue2 = 1;
                                }
                                numValueOf = Integer.valueOf(iIntValue2);
                            } else if (numValueOf.intValue() < 2) {
                                numValueOf = null;
                            }
                            dc dcVarBJ = BJ(numValueOf, false, false, null, null, 48);
                            if (dcVarBJ != null) {
                                return new h39.b0(obj2, dcVarBJ);
                            }
                        }
                    }
                } else if (!p70.q.H(ctVar.C, "investments")) {
                    if (p70.q.H(ctVar.C, "custom") && ctVar.B7 && (b0VarX = X(list4)) != null) {
                        return b0VarX;
                    }
                    if (p70.q.H(ctVar.C, "custom") && ((ctVar.B6 || ctVar.B7) && (flVarBD = j77.cm.BD(list4)) != null)) {
                        return new h39.b0(obj2, flVarBD);
                    }
                    if (p70.q.H(ctVar.C, "spending") || (p70.q.H(ctVar.C, "custom") && ctVar.B6)) {
                        bq bqVarJ = J(list4);
                        if (bqVarJ != null) {
                            return new h39.b0(obj2, bqVarJ);
                        }
                    } else if (p70.q.H(ctVar.C, "net_worth")) {
                        if (list4.isEmpty()) {
                            z8 = false;
                            break;
                        }
                        Iterator it3 = list4.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z8 = false;
                                break;
                            }
                            d09.h0 h0Var3 = (d09.h0) it3.next();
                            if (h0Var3 instanceof d09.gh) {
                                z8 = true;
                                if (((d09.gh) h0Var3).B) {
                                    break;
                                }
                            }
                        }
                        cc ccVar2 = new cc(z8, false);
                        if (!z8) {
                            ccVar2 = null;
                        }
                        if (ccVar2 != null) {
                            return new h39.b0(obj2, ccVar2);
                        }
                    } else {
                        boolean zContains = F.contains(ctVar.C);
                        d09.h0 h0Var4 = (d09.h0) p52.b2.C3(list4);
                        if (h0Var4 == null || ((!(h0Var4 instanceof d09.gg) || (!p70.q.H(ctVar.C, "categories") && !zContains)) && ((!h0Var4.equals(d09.gp.INSTANCE) || !p70.q.H(ctVar.C, "recent_transactions")) && ((!(h0Var4 instanceof d09.gf) || !p70.q.H(ctVar.C, "income")) && (!(h0Var4 instanceof d09.gh) || !p70.q.H(ctVar.C, "retirement")))))) {
                            h0Var4 = null;
                        }
                        d09.gg ggVar = h0Var4 instanceof d09.gg ? (d09.gg) h0Var4 : null;
                        if (ggVar == null || (num = ggVar.B) == null) {
                            num = null;
                        } else {
                            int iIntValue3 = num.intValue();
                            p76.n nVar2 = B;
                            int i24 = nVar2.CF;
                            if (iIntValue3 > nVar2.CG || i24 > iIntValue3) {
                                num = null;
                            }
                        }
                        d09.h0 h0Var5 = (d09.h0) p52.b2.D9(p52.b2.BT(list4, h0Var4 == null ? 0 : 1));
                        boolean z11 = h0Var5 instanceof d09.gt;
                        Set set = G;
                        if (z11) {
                            if (!set.contains(ctVar.C) && (!p70.q.H(ctVar.C, "income") || !(h0Var4 instanceof d09.gf) || ctVar.X == null)) {
                                h0Var5 = null;
                            }
                            d09.gt gtVar = (d09.gt) h0Var5;
                            if (gtVar != null && (dcVarB3 = B3(gtVar, ctVar.C)) != null) {
                                return new h39.b0(num, dcVarB3);
                            }
                        } else if (h0Var5 instanceof d09.gs) {
                            d09.gs gsVar = (d09.gs) h0Var5;
                            dc dcVarBJ2 = BJ(gsVar.B, gsVar.C, false, null, null, 48);
                            if (dcVarBJ2 != null) {
                                String str2 = ctVar.C;
                                if (p70.q.H(str2, "categories")) {
                                    return new h39.b0(num, dcVarBJ2);
                                }
                                if (p70.q.H(str2, "subscriptions")) {
                                    return new h39.b0(num, new fs(dcVarBJ2));
                                }
                            }
                        } else if (h0Var5 instanceof d09.gf) {
                            Iterator it4 = ctVar.F.iterator();
                            do {
                                dzVar = null;
                                if (!it4.hasNext()) {
                                    break;
                                }
                                d09.ch chVar = (d09.ch) it4.next();
                                d09.cd cdVar = chVar instanceof d09.cd ? (d09.cd) chVar : null;
                                if (cdVar != null && (list = cdVar.C) != null) {
                                    dzVar = (d09.dz) p52.b2.C3(list);
                                }
                            } while (dzVar == null);
                            if (dzVar != null) {
                                boolean zD1 = p79.x.D1(dzVar.B);
                                boolean z12 = !zD1;
                                if (!p70.q.H(ctVar.C, "runway")) {
                                    z = false;
                                    break;
                                }
                                d09.j9 j9Var = dzVar.C;
                                d09.j8 j8Var = j9Var instanceof d09.j8 ? (d09.j8) j9Var : null;
                                String str3 = j8Var != null ? j8Var.B : null;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                String string = p79.x.FG(str3).toString();
                                int i39 = 0;
                                while (true) {
                                    if (i39 >= string.length()) {
                                        z = false;
                                        break;
                                    }
                                    z = true;
                                    if (m90.l2.B4(string.charAt(i39))) {
                                        break;
                                    }
                                    i39++;
                                }
                                ccVar = new cc(z12, z);
                                if (zD1 && !z) {
                                    ccVar = null;
                                }
                            } else {
                                ccVar = null;
                            }
                            h39.b0 b0Var = new h39.b0(num, ccVar);
                            if (zContains && ctVar.X != null) {
                                return b0Var;
                            }
                        } else if (p70.q.H(h0Var5, d09.gm.INSTANCE)) {
                            h39.b0 b0Var2 = new h39.b0(num, dk.CH);
                            if (p70.q.H(ctVar.C, "income") && (h0Var4 instanceof d09.gf) && ctVar.X != null) {
                                return b0Var2;
                            }
                        } else if (p70.q.H(h0Var5, d09.gc.INSTANCE)) {
                            h39.b0 b0VarX3 = X(list4);
                            if (b0VarX3 != null && set.contains(ctVar.C) && !p70.q.H(ctVar.C, "days")) {
                                return b0VarX3;
                            }
                        } else if (!(h0Var5 instanceof d09.gg) && !p70.q.H(h0Var5, d09.gp.INSTANCE) && !(h0Var5 instanceof d09.gl) && !(h0Var5 instanceof d09.gj) && !(h0Var5 instanceof d09.gk) && !(h0Var5 instanceof d09.gh) && !(h0Var5 instanceof d09.g9) && !(h0Var5 instanceof d09.gw) && !p70.q.H(h0Var5, d09.g8.INSTANCE) && !p70.q.H(h0Var5, d09.gx.INSTANCE) && !p70.q.H(h0Var5, d09.gb.INSTANCE) && !p70.q.H(h0Var5, d09.gr.INSTANCE) && !(h0Var5 instanceof d09.gv) && !(h0Var5 instanceof d09.gz) && !p70.q.H(h0Var5, d09.gq.INSTANCE) && !p70.q.H(h0Var5, d09.gn.INSTANCE) && h0Var5 != null) {
                            o80.k.X();
                            return null;
                        }
                    }
                } else if (ctVar.X != null && p52.b2.BQ(C, ctVar.S)) {
                    h39.b0 b0VarX4 = X(list4);
                    if (b0VarX4 != null) {
                        return b0VarX4;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj6 : list4) {
                        if (!p70.q.H((d09.h0) obj6, d09.g8.INSTANCE)) {
                            arrayList3.add(obj6);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i100 = 0;
                    boolean z13 = false;
                    while (i100 < size2) {
                        Object obj7 = arrayList3.get(i100);
                        i100++;
                        if (z13) {
                            arrayList4.add(obj7);
                        } else if (!(((d09.h0) obj7) instanceof d09.gh)) {
                            arrayList4.add(obj7);
                            z13 = true;
                        }
                    }
                    Object objD9 = p52.b2.D9(arrayList4);
                    d09.gt gtVar2 = objD9 instanceof d09.gt ? (d09.gt) objD9 : null;
                    Object objD10 = p52.b2.D9(arrayList4);
                    d09.gv gvVar = objD10 instanceof d09.gv ? (d09.gv) objD10 : null;
                    if (gtVar2 != null) {
                        btVar = BJ(gtVar2.B, gtVar2.C, false, null, null, 48);
                        if (gtVar2.D) {
                            btVar = null;
                        }
                    } else if (gvVar != null) {
                        Integer num3 = gvVar.B;
                        if (num3 == null) {
                            btVar = null;
                        } else {
                            int iIntValue4 = num3.intValue();
                            if (1 > iIntValue4 || iIntValue4 >= 100) {
                                num3 = null;
                            }
                            if (num3 != null) {
                                btVar = new hs(num3.intValue());
                            } else {
                                btVar = null;
                            }
                        }
                    } else if (p70.q.H(p52.b2.C3(arrayList4), d09.gx.INSTANCE)) {
                        List listBT = p52.b2.BT(arrayList4, 1);
                        if (!listBT.isEmpty()) {
                            Iterator it5 = listBT.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    d09.h0 h0Var6 = (d09.h0) it5.next();
                                    if (!p70.q.H(h0Var6, d09.gb.INSTANCE) && !p70.q.H(h0Var6, d09.gr.INSTANCE)) {
                                        btVar = null;
                                    }
                                }
                            }
                        }
                        btVar = new bt(arrayList4.contains(d09.gr.INSTANCE));
                    } else {
                        btVar = null;
                    }
                    if (btVar != null) {
                        return new h39.b0(obj2, btVar);
                    }
                }
            }
        }
        return null;
    }

    public static final Map B1(List list, List list2, Set set) {
        return B7(list, list2, new df(set, (byte) 1));
    }

    public static final boolean B2(dc dcVar, d09.bj bjVar, int i) {
        boolean z = dcVar.K0;
        int i24 = dcVar.JX;
        if (bjVar == null) {
            return false;
        }
        d09.lw lwVarC = bjVar.C("top");
        if ((lwVarC != null ? lwVarC.F() : null) == null) {
            bjVar = null;
        }
        if (bjVar == null) {
            return false;
        }
        Integer numJ = bjVar.J();
        Integer numValueOf = numJ != null ? Integer.valueOf(numJ.intValue() + i) : null;
        if (numValueOf == null) {
            return z;
        }
        if (i24 <= numValueOf.intValue()) {
            return z && i24 != numValueOf.intValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    public static final dc B3(d09.gt gtVar, String str) {
        boolean z;
        Integer num = gtVar.B;
        boolean z8 = gtVar.C;
        boolean z10 = gtVar.D;
        Boolean boolValueOf = Boolean.valueOf(gtVar.F);
        d09.hb hbVar = gtVar.H;
        dd ddVar = null;
        if (hbVar != null) {
            if (!p70.q.H(str, "categories") && !p70.q.H(str, "retirement")) {
                hbVar = null;
            }
            if (hbVar != null) {
                int iOrdinal = hbVar.ordinal();
                if (iOrdinal == 0) {
                    ddVar = dd.CF;
                } else if (iOrdinal == 1) {
                    ddVar = dd.CG;
                } else if (iOrdinal == 2) {
                    ddVar = dd.CH;
                }
            }
        }
        if (gtVar.J) {
            z = p70.q.H(str, "subscriptions");
        }
        return BH(num, z8, z10, boolValueOf, ddVar, z);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0076, code lost:
    
        if (r9 == null) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final b69.bg B4(java.lang.String r6, d09.bj r7, j78.cz r8, q02.b9 r9, q02.s r10) {
        /*
            boolean r0 = r8 instanceof j78.bq
            if (r0 == 0) goto L7
            j78.bq r8 = (j78.bq) r8
            goto L8
        L7:
            r8 = 0
        L8:
            r3 = 0
            if (r8 == 0) goto L11
            int r0 = r8.B
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L11:
            java.lang.String r0 = "custom"
            boolean r0 = p70.q.H(r6, r0)
            r2 = 1
            if (r0 == 0) goto L27
            r0 = 6
            if (r3 == 0) goto L21
            int r0 = r3.intValue()
        L21:
            b69.bg r1 = new b69.bg
            r1.<init>(r0, r0, r2, r2)
            return r1
        L27:
            java.lang.String r0 = "spending"
            boolean r6 = p70.q.H(r6, r0)
            r5 = 0
            if (r6 == 0) goto L78
            if (r7 != 0) goto L37
            r0 = 1
            if (r3 == 0) goto L4e
            r0 = 0
            goto L4e
        L37:
            java.lang.String r0 = "bars"
            d09.lw r0 = r7.C(r0)
            r1 = 0
            if (r0 == 0) goto L44
            java.lang.String r1 = r0.F()
        L44:
            if (r1 != 0) goto L48
            java.lang.String r1 = ""
        L48:
            java.util.Set r0 = j78.dh.N
            boolean r0 = r0.contains(r1)
        L4e:
            if (r0 != 0) goto L5c
            if (r3 == 0) goto L78
            int r0 = r3.intValue()
            b69.bg r1 = new b69.bg
            r1.<init>(r0, r0, r2, r5)
            return r1
        L5c:
            if (r7 == 0) goto L6d
            java.lang.String r0 = "month"
            java.lang.String r7 = r7.K(r0)
            if (r7 == 0) goto L6d
            q02.b9 r0 = q02.bb.B(r7)
            if (r0 == 0) goto L6d
            r9 = r0
        L6d:
            if (r9 != 0) goto L79
            r9 = 0
            if (r10 == 0) goto L76
            q02.b9 r9 = l58.b.BH(r10)
        L76:
            if (r9 != 0) goto L79
        L78:
            return r5
        L79:
            java.time.YearMonth r3 = r9.CF
            int r4 = r3.lengthOfMonth()
            if (r10 == 0) goto L95
            q02.b9 r0 = l58.b.BH(r10)
            boolean r0 = r0.equals(r9)
            if (r0 != 0) goto L8c
            r10 = 0
        L8c:
            if (r10 == 0) goto L95
            java.time.LocalDate r0 = r10.CF
            int r0 = r0.getDayOfMonth()
            goto L99
        L95:
            int r0 = r3.lengthOfMonth()
        L99:
            b69.bg r1 = new b69.bg
            r1.<init>(r4, r0, r5, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j78.dh.B4(java.lang.String, d09.bj, j78.cz, q02.b9, q02.s):b69.bg");
    }

    public static final boolean B5(String str, d09.bj bjVar) {
        if (p70.q.H(str, "stat_badge_calendar")) {
            return true;
        }
        return (!p70.q.H(str, "stat_calendar") || bjVar == null || P(bjVar)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    public static final b10.l B6(q02.n nVar, q02.s sVar, cl clVar, q02.b9 b9Var) {
        Integer numValueOf;
        int iBT = nm.BT(b9Var, nVar);
        YearMonth yearMonth = b9Var.CF;
        int iLengthOfMonth = ((yearMonth.lengthOfMonth() + iBT) + 6) / 7;
        p76.n nVarX = p76.v.X(iBT, yearMonth.lengthOfMonth() + iBT);
        if (sVar == null) {
            numValueOf = null;
        } else {
            if (!l58.b.BH(sVar).equals(b9Var)) {
                sVar = null;
            }
            if (sVar == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf((sVar.CF.getDayOfMonth() + iBT) - 1);
            }
        }
        return new b10.l(iLengthOfMonth, (Object) nVarX, numValueOf, (Object) clVar, (byte) 14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v0, types: [p69.j] */
    public static final Map B7(List list, List list2, p69.j jVar) {
        p52.b9 b9Var = p52.b9.CF;
        if (list2 == null) {
            list2 = b9Var;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list2) {
            String str = ((f7) obj).B;
            Object objF = linkedHashMap.get(str);
            if (objF == null) {
                objF = t6.b8.F(str, linkedHashMap);
            }
            ((List) objF).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : list) {
            String str2 = ((d09.ct) obj2).C;
            Object objF2 = linkedHashMap2.get(str2);
            if (objF2 == null) {
                objF2 = t6.b8.F(str2, linkedHashMap2);
            }
            ((List) objF2).add(obj2);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str3 = (String) entry.getKey();
            List list3 = (List) entry.getValue();
            List list4 = (List) linkedHashMap.get(str3);
            if (list4 == null) {
                list4 = b9Var;
            }
            ?? arrayList2 = b9Var;
            if (list4.size() == list3.size()) {
                ArrayList arrayListF2 = p52.b2.F2(list3, list4);
                arrayList2 = new ArrayList();
                int size = arrayListF2.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayListF2.get(i);
                    i++;
                    p51.k kVar = (p51.k) obj3;
                    d09.ct ctVar = (d09.ct) kVar.CF;
                    Object objInvoke = jVar.invoke(ctVar, (f7) kVar.CG);
                    p51.k kVar2 = objInvoke != null ? new p51.k(ctVar.B, objInvoke) : null;
                    if (kVar2 != null) {
                        arrayList2.add(kVar2);
                    }
                }
            }
            p52.b7.BB(arrayList, arrayList2);
        }
        return p52.bk.BQ(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    public static final Integer B8(d09.bj bjVar, q02.b9 b9Var, q02.b9 b9Var2) {
        q02.b9 b9VarB;
        String strK;
        if (b9Var2 == null) {
            return null;
        }
        if (bjVar == null || (strK = bjVar.K("month")) == null || (b9VarB = q02.bb.B(strK)) == null) {
            b9VarB = b9Var;
            if (b9Var == null) {
                return null;
            }
        } else {
            if (b9VarB.CF.compareTo(b9Var2.CF) < 0) {
                b9VarB = null;
            }
            if (b9VarB == null) {
                b9VarB = b9Var;
                if (b9Var == null) {
                    return null;
                }
            }
        }
        int iB = q04.c.B(l58.b.Z(b9VarB) - l58.b.Z(b9Var2)) + 1;
        if (iB < 1) {
            iB = 1;
        }
        return Integer.valueOf(iB);
    }

    public static final LinkedHashMap B9(Map map, Set set, List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (!set.contains(str)) {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        d09.ct ctVar = (d09.ct) it.next();
                        if (!p70.q.H(ctVar.B, str) || !ctVar.Q) {
                        }
                    }
                }
            }
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }

    public static final ArrayList BB(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            f7 f7Var = (f7) obj;
            if (j81.dt.B.contains(f7Var.B) || p70.q.H(f7Var.B, "noticed")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            f7 f7VarB38 = (f7) obj2;
            if (!V(f7VarB38.B, f7VarB38.C)) {
                f7VarB38 = f7.B38(f7VarB38, null, 61);
            }
            arrayList2.add(f7VarB38);
        }
        return arrayList2;
    }

    public static final ArrayList BC(List list, boolean z, boolean z8, List list2) {
        List list3;
        Object next;
        if (list == null) {
            list = p52.b9.CF;
        }
        ArrayList arrayListBB = BB(list);
        if (!arrayListBB.isEmpty()) {
            return arrayListBB;
        }
        ArrayList arrayList = new ArrayList(p52.b3.B5(list2, 10));
        Iterator it = list2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            list3 = H;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            Iterator it2 = list3.iterator();
            do {
                next = null;
                if (!it2.hasNext()) {
                    break;
                }
                next = it2.next();
            } while (!p70.q.H(((f7) next).B, str));
            f7 f7Var = (f7) next;
            if (f7Var == null) {
                f7Var = new f7(str, null, null, null, 62);
            }
            arrayList.add(f7Var);
        }
        ArrayList arrayListBD = BD(BB(arrayList), z);
        if (arrayListBD.isEmpty()) {
            arrayListBD = BD(list3, z);
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayListBD, 10));
        int size = arrayListBD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBD.get(i);
            i++;
            f7 f7VarB38 = (f7) obj;
            if (z8 && p70.q.H(f7VarB38.B, "chat_ideas")) {
                f7VarB38 = f7.B38(f7VarB38, null, 55);
            }
            arrayList2.add(f7VarB38);
        }
        return arrayList2;
    }

    public static final ArrayList BD(List list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            f7 f7Var = (f7) obj;
            if (z || !p70.q.H(f7Var.B, "noticed")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final dc BF(d09.bj bjVar, dc dcVar, int i) {
        int i24 = dcVar.JX;
        Integer num = dcVar.JZ;
        Integer numJ = bjVar.J();
        if (numJ == null) {
            return dcVar;
        }
        int iIntValue = numJ.intValue();
        int iIntValue2 = i24;
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        boolean z = iIntValue <= iIntValue2 - i;
        if (z) {
            i24 = iIntValue + i;
        }
        Integer numValueOf = Integer.valueOf(i24);
        if (z) {
            num = null;
        }
        dc dcVarC = hc.C(numValueOf, num, true, null, null, false, 120);
        if (dcVarC != null) {
            return dcVarC;
        }
        p99.d.Q("Required value was null.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0116  */
    /* JADX WARN: Code duplicated, block: B:76:0x0120  */
    /* JADX WARN: Code duplicated, block: B:79:0x012e A[EDGE_INSN: B:79:0x012e->B:80:0x012f BREAK  A[LOOP:1: B:74:0x011a->B:118:?]] */
    public static final cz BG(d09.ct ctVar, Map map) {
        Object next;
        List list;
        Object next2;
        String str;
        d09.lw lwVar;
        boolean z;
        List listBT;
        Iterator it;
        byte b = 0;
        if (!ctVar.Q && ctVar.B8.isEmpty()) {
            if (p70.q.H(ctVar.C, "subscriptions")) {
                d0 d0Var = d0.K0;
                d0 d0VarBF = j77.z.BF(d09.bj.C.L(map));
                if (d0VarBF != null) {
                    if (map.size() != 1) {
                        d0VarBF = null;
                    }
                    if (d0VarBF != null) {
                        Object objD9 = p52.b2.D9(ctVar.F);
                        d09.c9 c9Var = objD9 instanceof d09.c9 ? (d09.c9) objD9 : null;
                        if (c9Var != null) {
                            h39.b0 b0VarB0 = B0(ctVar, new j57.bh((byte) 24));
                            cz czVar = b0VarB0 != null ? (cz) b0VarB0.CG : null;
                            dc dcVar = czVar instanceof dc ? (dc) czVar : null;
                            if (dcVar != null ? p70.q.H(dcVar.K1, Boolean.TRUE) : false) {
                                List<d09.h9> list2 = c9Var.C;
                                if (list2 == null || !list2.isEmpty()) {
                                    for (d09.h9 h9Var : list2) {
                                        if (h9Var.BH) {
                                            Integer num = h9Var.B2;
                                            int size = h9Var.B39().size();
                                            if (num == null || num.intValue() != size) {
                                            }
                                        }
                                    }
                                }
                                List<d09.h9> list3 = c9Var.C;
                                ArrayList arrayList = new ArrayList();
                                for (d09.h9 h9Var2 : list3) {
                                    p52.b7.BB(arrayList, h9Var2.BH ? h9Var2.B39() : p52.v.S(h9Var2));
                                }
                                Integer num2 = d0VarBF.JX;
                                int iIntValue = num2 != null ? num2.intValue() : arrayList.size();
                                int i = iIntValue + 1;
                                boolean z8 = arrayList.size() > i;
                                if (!z8) {
                                    z = false;
                                    break;
                                }
                                d09.bj bjVar = ctVar.X;
                                if (bjVar == null) {
                                    listBT = p52.b2.BT(p52.b2.DD(arrayList, new i50.cs((Object) new dg(b), (byte) 14)), iIntValue);
                                    if (!listBT.isEmpty()) {
                                        z = false;
                                        break;
                                    }
                                    it = listBT.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            z = false;
                                            break;
                                        }
                                        z = true;
                                    } while (((d09.h9) it.next()).L != d09.cn.CF);
                                } else {
                                    d09.lw lwVarC = bjVar.C("cadence");
                                    String strF = lwVarC != null ? lwVarC.F() : null;
                                    if ((strF != null && strF.length() != 0) || bjVar.K("month") != null) {
                                        z = false;
                                        break;
                                    }
                                    listBT = p52.b2.BT(p52.b2.DD(arrayList, new i50.cs((Object) new dg(b), (byte) 14)), iIntValue);
                                    if (!listBT.isEmpty()) {
                                        z = false;
                                        break;
                                    }
                                    it = listBT.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            z = false;
                                            break;
                                        }
                                        z = true;
                                    } while (((d09.h9) it.next()).L != d09.cn.CF);
                                }
                                return hc.C(Integer.valueOf(Math.min(arrayList.size(), i)), arrayList.size() > iIntValue ? null : 6, z8, Boolean.TRUE, null, z, 16);
                            }
                        }
                    }
                }
            } else if (p70.q.H(ctVar.C, "spending") && !map.containsKey("month")) {
                Iterator it2 = ctVar.Z.iterator();
                do {
                    next = null;
                    if (!it2.hasNext()) {
                        break;
                    }
                    next = it2.next();
                } while (!p70.q.H(((d09.dp) next).B, "category"));
                d09.dp dpVar = (d09.dp) next;
                if (dpVar != null && (list = dpVar.F) != null) {
                    Iterator it3 = list.iterator();
                    do {
                        next2 = null;
                        if (!it3.hasNext()) {
                            break;
                        }
                        next2 = it3.next();
                        str = ((d09.dv) next2).B;
                        lwVar = (d09.lw) map.get("category");
                    } while (!p70.q.H(str, lwVar != null ? lwVar.F() : null));
                    d09.dv dvVar = (d09.dv) next2;
                    if (dvVar != null && dvVar.H) {
                        return c5.CH;
                    }
                }
            }
        }
        return null;
    }

    public static final dc BH(Integer num, boolean z, boolean z8, Boolean bool, dd ddVar, boolean z10) {
        if (num == null) {
            return null;
        }
        if (num.intValue() < 1) {
            num = null;
        }
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        int i = iIntValue;
        if (z) {
            i = iIntValue + 2;
        }
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        if (!z) {
            numValueOf2 = null;
        }
        return hc.C(numValueOf, numValueOf2, z8, bool, ddVar, z10, 64);
    }

    public static /* synthetic */ dc BJ(Integer num, boolean z, boolean z8, Boolean bool, dd ddVar, int i) {
        if ((i & 16) != 0) {
            ddVar = null;
        }
        return BH(num, z, z8, bool, ddVar, false);
    }

    public static final cz BK(List list) {
        Iterator it = list.iterator();
        Object obj = null;
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (p70.q.H(((f7) next).B, "chat_ideas")) {
                obj = next;
                if (!z) {
                    z = true;
                }
            }
            obj = null;
            break;
        }
        f7 f7Var = (f7) obj;
        if (f7Var != null) {
            return f7Var.F;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    public static final Map BL(List list, List list2, Set set, Map map) {
        d09.ct ctVar;
        h39.b0 b0VarB0;
        cz czVar;
        LinkedHashMap linkedHashMapBJ = p52.bk.BJ(B7(list, list2, new df(set, (byte) 0)), B9(map, set, list));
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d09.ct ctVar2 = (d09.ct) it.next();
            if (ctVar2.Q) {
                ctVar = ctVar2;
                if (set.contains(ctVar2.B)) {
                    ctVar = null;
                }
            } else {
                ctVar = null;
            }
            p51.k kVar = null;
            if (ctVar != null && (b0VarB0 = B0(ctVar, new j57.bh((byte) 17))) != null && (czVar = (cz) b0VarB0.CG) != null) {
                kVar = new p51.k(ctVar2.B, czVar);
            }
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        return p52.bk.BK(linkedHashMapBJ, arrayList);
    }

    public static final d09.gw BM(d09.ct ctVar) {
        List<d09.h0> list = ctVar.B5;
        if (list == null) {
            return null;
        }
        for (d09.h0 h0Var : list) {
            d09.gw gwVar = h0Var instanceof d09.gw ? (d09.gw) h0Var : null;
            if (gwVar != null) {
                return gwVar;
            }
        }
        return null;
    }

    public static final m8 BN(d09.ct ctVar) {
        d09.gw gwVarBM = BM(ctVar);
        d09.hx hxVar = gwVarBM != null ? gwVarBM.B : null;
        if (hxVar != null) {
            int iOrdinal = hxVar.ordinal();
            if (iOrdinal == 1) {
                return m8.CG;
            }
            if (iOrdinal == 2) {
                return m8.CH;
            }
        }
        return m8.CF;
    }

    public static final List BP(List list, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((cw) obj).C.B);
        }
        Set setDZ = p52.b2.DZ(arrayList2);
        if (list == null) {
            list = p52.b9.CF;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (!setDZ.contains(((cw) obj2).C.B)) {
                arrayList3.add(obj2);
            }
        }
        return p52.b2.DD(p52.b2.CZ(arrayList3, arrayList), new dg((byte) 1));
    }

    public static final cz C(cz czVar) {
        if (!czVar.equals(c5.CH)) {
            if (czVar instanceof cc) {
                boolean z = ((cc) czVar).B;
                cc ccVar = new cc(z, false);
                if (z) {
                    return ccVar;
                }
            } else {
                if (!(czVar instanceof cm)) {
                    if (czVar.equals(dk.CH) || (czVar instanceof m7) || (czVar instanceof dc) || (czVar instanceof fs) || (czVar instanceof bh) || (czVar instanceof bw) || (czVar instanceof b) || (czVar instanceof bt) || (czVar instanceof hs) || (czVar instanceof fl) || (czVar instanceof bq)) {
                        return czVar;
                    }
                    o80.k.X();
                    return null;
                }
                cm cmVar = (cm) czVar;
                int i = cmVar.B;
                Integer numValueOf = Integer.valueOf(i);
                cl clVar = cmVar.C;
                cl clVar2 = ch.CH;
                if (!p70.q.H(clVar, clVar2)) {
                    clVar2 = cj.CH;
                }
                if (4 > i || i >= 7) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    return new cm(numValueOf.intValue(), clVar2);
                }
            }
        }
        return null;
    }

    public static final int D(Integer num, Integer num2) {
        Integer num3 = (Integer) p52.b2.CN(p52.t.C0(new Integer[]{num, num2}));
        return p76.v.K(num3 != null ? num3.intValue() : 1, 1, 99);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    public static final h39.b0 F(List list, boolean z, boolean z8) {
        h39.b0 b0VarX = X(list);
        if (b0VarX != null) {
            return b0VarX;
        }
        boolean zH = p70.q.H(p52.b2.CF(list), d09.gm.INSTANCE);
        if (zH) {
            list = p52.b2.BV(list, 1);
        }
        Object obj = null;
        Object objC4 = p52.b2.C4(list, 0);
        d09.gg ggVar = objC4 instanceof d09.gg ? (d09.gg) objC4 : null;
        Object objC5 = p52.b2.C4(list, ggVar != null ? 1 : 0);
        d09.gf gfVar = objC5 instanceof d09.gf ? (d09.gf) objC5 : null;
        if (gfVar != null) {
            if (list.size() == 2 && ggVar == null) {
                Object obj2 = list.get(1);
                d09.gj gjVar = obj2 instanceof d09.gj ? (d09.gj) obj2 : null;
                if (gjVar != null) {
                    Integer num = gjVar.B;
                    int iIntValue = num != null ? num.intValue() : 2;
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    if (1 > iIntValue || iIntValue >= 9) {
                        numValueOf = null;
                    }
                    bg bgVar = null;
                    if (numValueOf != null) {
                        int iIntValue2 = numValueOf.intValue();
                        boolean z10 = false;
                        if (z8 && iIntValue2 > 2) {
                            z10 = true;
                        }
                        bgVar = new bg(zH, iIntValue2, z10);
                    }
                    if (bgVar != null) {
                        return new h39.b0(obj, bgVar);
                    }
                }
            } else if (list.size() == 1 && !zH && z) {
                Integer numValueOf2 = gfVar.B;
                if (numValueOf2 == null) {
                    List list2 = gfVar.C;
                    numValueOf2 = null;
                    if (list2 != null) {
                        numValueOf2 = Integer.valueOf(list2.size());
                    }
                }
                int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : 3;
                Integer numValueOf3 = Integer.valueOf(iIntValue3);
                if (1 > iIntValue3 || iIntValue3 >= 9) {
                    numValueOf3 = null;
                }
                bf bfVar = numValueOf3 != null ? new bf(numValueOf3.intValue()) : null;
                if (bfVar != null) {
                    return new h39.b0(obj, bfVar);
                }
            } else if (list.size() == 4 && ggVar != null && (list.get(2) instanceof d09.gg)) {
                Object obj3 = list.get(3);
                d09.gl glVar = obj3 instanceof d09.gl ? (d09.gl) obj3 : null;
                if (glVar != null) {
                    Integer num2 = glVar.B;
                    Integer numValueOf4 = gfVar.B;
                    if (numValueOf4 == null) {
                        List list3 = gfVar.C;
                        numValueOf4 = null;
                        if (list3 != null) {
                            numValueOf4 = Integer.valueOf(list3.size());
                        }
                    }
                    int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : 3;
                    bd bdVar = null;
                    if (num2 != null) {
                        int iIntValue5 = num2.intValue();
                        if (1 > iIntValue5 || iIntValue5 >= 13 || 1 > iIntValue4 || iIntValue4 >= 9) {
                            num2 = null;
                        }
                        if (num2 != null) {
                            bdVar = new bd(num2.intValue(), iIntValue4, zH);
                        }
                    }
                    if (bdVar != null) {
                        Integer num3 = ggVar.B;
                        if (num3 != null) {
                            int iIntValue6 = num3.intValue();
                            p76.n nVar = B;
                            int i = nVar.CF;
                            if (iIntValue6 > nVar.CG || i > iIntValue6) {
                                num3 = null;
                            }
                        } else {
                            num3 = null;
                        }
                        return new h39.b0(num3, bdVar);
                    }
                }
            }
        }
        return null;
    }

    public static final dd G(dc dcVar, d09.bj bjVar, boolean z) {
        dd ddVar = dcVar.K2;
        if (ddVar != null) {
            return ddVar;
        }
        return (bjVar == null ? !dcVar.K0 || z : Q(bjVar)) ? dd.CH : dd.CF;
    }

    public static final int H(d09.bj bjVar, boolean z) {
        if (!z) {
            return 1;
        }
        d09.lw lwVarC = bjVar.C("shareOf");
        return (!p70.q.H(lwVarC != null ? lwVarC.F() : null, "income") || Q(bjVar)) ? 1 : 2;
    }

    public static final bq J(List list) {
        Object objCF = p52.b2.CF(list);
        d09.gz gzVar = objCF instanceof d09.gz ? (d09.gz) objCF : null;
        Integer num = gzVar != null ? gzVar.B : null;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (1 > iIntValue || iIntValue >= 100) {
            num = null;
        }
        if (num != null) {
            return new bq(num.intValue());
        }
        return null;
    }

    public static final Integer K(Integer num) {
        int iIntValue;
        if (num == null || 1 > (iIntValue = num.intValue()) || iIntValue >= 100) {
            return null;
        }
        return num;
    }

    public static final dc L(dc dcVar, q02.s sVar, d09.bj bjVar, int i, int i24) {
        String strK;
        int i39 = dcVar.JX;
        boolean z = dcVar.K0;
        if (i24 == 3 || B2(dcVar, bjVar, 1)) {
            return null;
        }
        q02.b9 b9VarB = null;
        if (bjVar != null && (strK = bjVar.K("month")) != null) {
            b9VarB = q02.bb.B(strK);
        }
        if (sVar == null) {
            return dcVar;
        }
        LocalDate localDate = sVar.CF;
        if (b9VarB != null && !b9VarB.equals(l58.b.BH(sVar))) {
            return dcVar;
        }
        int i100 = i39;
        if (z) {
            i100 = i39 + 1;
        }
        if (i100 > localDate.getDayOfMonth()) {
            return null;
        }
        if (z || dcVar.JZ != null) {
            return dcVar;
        }
        if (i24 != 2) {
            return hc.C(Integer.valueOf(Math.max(i39, Math.min(i, localDate.getDayOfMonth()))), null, false, dcVar.K1, null, false, 112);
        }
        return null;
    }

    public static final h39.b0 M(List list) {
        s pVar;
        cn cnVarT;
        h39.b0 b0VarX = X(list);
        if (b0VarX != null) {
            return b0VarX;
        }
        boolean z = p52.b2.C3(list) instanceof d09.gh;
        if (z) {
            list = p52.b2.BT(list, 1);
        }
        Object obj = null;
        cn cnVarT2 = T((d09.h0) p52.b2.C4(list, 0), (d09.h0) p52.b2.C4(list, 1));
        if (cnVarT2 != null) {
            int size = list.size();
            if (size != 2) {
                pVar = null;
                if (size != 3) {
                    if (size == 4 && (cnVarT = T((d09.h0) list.get(2), (d09.h0) list.get(3))) != null) {
                        pVar = new p(cnVarT);
                    }
                } else if (p70.q.H(list.get(2), d09.gm.INSTANCE)) {
                    pVar = r.CH;
                }
            } else {
                pVar = q.CH;
            }
            if (pVar != null) {
                return new h39.b0(obj, new bw(z, cnVarT2, pVar));
            }
        }
        return null;
    }

    public static final f7 N(String str, String str2, h39.b0 b0Var) {
        if (b0Var != null) {
            return new f7(str, str2, (Integer) b0Var.CF, (cz) b0Var.CG, 48);
        }
        return null;
    }

    public static final boolean P(d09.bj bjVar) {
        d09.lw lwVarC;
        String strF = null;
        if (bjVar != null && (lwVarC = bjVar.C("number")) != null) {
            strF = lwVarC.F();
        }
        return p70.q.H(strF, "days");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final boolean Q(d09.bj bjVar) {
        boolean z;
        d09.lw lwVarC = bjVar.C("within");
        String strF = lwVarC != null ? lwVarC.F() : null;
        if (strF != null) {
            z = strF.length() == 0;
        }
        return !z;
    }

    public static final h9.b7 R() {
        return D;
    }

    public static final int S(d09.bj bjVar) {
        d09.lw lwVarC = bjVar.C("transfers");
        if (lwVarC != null) {
            return p70.q.H(lwVarC.F(), "separate") ? 2 : 1;
        }
        d09.lw lwVarC2 = bjVar.C("transfersOut");
        if (!(lwVarC2 != null ? p70.q.H(lwVarC2.B(), Boolean.TRUE) : false)) {
            return 1;
        }
        d09.lw lwVarC3 = bjVar.C("countTransfers");
        return lwVarC3 != null ? p70.q.H(lwVarC3.B(), Boolean.TRUE) : false ? 3 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    public static final cn T(d09.h0 h0Var, d09.h0 h0Var2) {
        dc dcVarBJ;
        boolean z;
        d09.gt gtVar = h0Var2 instanceof d09.gt ? (d09.gt) h0Var2 : null;
        if (gtVar == null) {
            return null;
        }
        if (!(h0Var instanceof d09.gg) || gtVar.D || gtVar.F) {
            gtVar = null;
        }
        if (gtVar == null || (dcVarBJ = BJ(gtVar.B, gtVar.C, false, Boolean.FALSE, null, 48)) == null) {
            return null;
        }
        if (!gtVar.G) {
            z = gtVar.C;
        }
        return new cn(dcVarBJ, z);
    }

    public static final boolean V(String str, String str2) {
        if (p52.b2.BQ(j84.jh.M, str2)) {
            return true;
        }
        return p70.q.H(str, "custom") && p52.b2.BQ(j84.jh.L, str2);
    }

    /* JADX WARN: Code duplicated, block: B:153:0x028a  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:163:0x02be  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:166:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:172:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:96:0x0198  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final ArrayList W(List list) {
        cw cwVar;
        Integer num;
        dc dcVarBJ;
        h39.b0 b0VarF;
        dc dcVarB3;
        dc dcVarB4;
        cz czVarB3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String str = ((d09.fp) obj).B;
            Object objF = linkedHashMap.get(str);
            if (objF == null) {
                objF = t6.b8.F(str, linkedHashMap);
            }
            ((List) objF).add(obj);
        }
        Collection<List> collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        for (List list2 : collectionValues) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                String str2 = (String) ((d09.fp) obj2).C.get("surface");
                if (str2 == null) {
                    str2 = "chat";
                }
                if (str2.equals("chat")) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList2.get(i);
                i++;
                d09.fp fpVar = (d09.fp) obj3;
                Map mapBF = p52.bk.BF(fpVar.C, "surface");
                List list3 = fpVar.D;
                if (list3 == null) {
                    cwVar = null;
                } else {
                    if (!mapBF.isEmpty()) {
                        for (Map.Entry entry : mapBF.entrySet()) {
                            String str3 = (String) entry.getKey();
                            String str4 = (String) entry.getValue();
                            p79.v vVar = M;
                            if (!vVar.H(str3) || (!p70.q.H(str4, "*") && !vVar.H(str4))) {
                                list3 = null;
                            }
                        }
                    }
                    if (list3 != null) {
                        String str5 = fpVar.B;
                        Object objC3 = p52.b2.C3(list3);
                        d09.gg ggVar = objC3 instanceof d09.gg ? (d09.gg) objC3 : null;
                        if (ggVar == null || !p70.q.H(str5, "categories")) {
                            ggVar = null;
                        }
                        if (ggVar == null || (num = ggVar.B) == null) {
                            num = null;
                        } else {
                            int iIntValue = num.intValue();
                            p76.n nVar = B;
                            int i24 = nVar.CF;
                            if (iIntValue > nVar.CG || i24 > iIntValue) {
                                num = null;
                            }
                        }
                        d09.h0 h0Var = (d09.h0) p52.b2.D9(p52.b2.BT(list3, ggVar == null ? 0 : 1));
                        d09.gt gtVar = h0Var instanceof d09.gt ? (d09.gt) h0Var : null;
                        d09.gs gsVar = h0Var instanceof d09.gs ? (d09.gs) h0Var : null;
                        Object obj4 = null;
                        cz czVarBJ = null;
                        dc dcVarBJ2 = gsVar != null ? BJ(gsVar.B, gsVar.C, false, null, null, 48) : null;
                        f7 f7Var = null;
                        switch (str5.hashCode()) {
                            case -2137146394:
                                if (str5.equals("accounts")) {
                                    if (dcVarBJ2 != null) {
                                        f7Var = new f7(str5, "stat_meter_rows", num, dcVarBJ2, 48);
                                    } else if (str5.equals("accounts")) {
                                        f7Var = N(str5, "rows", B(list3));
                                    } else if (gtVar != null && (dcVarB3 = B3(gtVar, str5)) != null) {
                                        f7Var = new f7(str5, "rows", num, dcVarB3, 48);
                                    }
                                }
                                break;
                            case -2122862140:
                                if (str5.equals("spending")) {
                                    f7Var = new f7(str5, "stat_day_bars", null, J(list3), 52);
                                    if (!(p52.b2.C3(list3) instanceof d09.gf)) {
                                        f7Var = null;
                                    }
                                }
                                break;
                            case -1378177211:
                                if (str5.equals("budget")) {
                                    d09.h0 h0Var2 = (d09.h0) p52.b2.D9(list3);
                                    if (h0Var2 instanceof d09.gk) {
                                        czVarBJ = BJ(((d09.gk) h0Var2).B, false, false, null, null, 48);
                                    } else if (p70.q.H(h0Var2, d09.gc.INSTANCE)) {
                                        czVarBJ = c5.CH;
                                    }
                                    if (czVarBJ != null) {
                                        f7Var = new f7(str5, null, null, czVarBJ, 54);
                                    } else {
                                        f7Var = null;
                                    }
                                }
                                break;
                            case -330553344:
                                if (str5.equals("investments")) {
                                    h39.b0 b0VarX = X(list3);
                                    if (b0VarX == null) {
                                        b0VarX = null;
                                        if (gtVar != null) {
                                            if (gtVar.D) {
                                                gtVar = null;
                                            }
                                            if (gtVar != null && (dcVarBJ = BJ(gtVar.B, gtVar.C, false, null, null, 48)) != null) {
                                                b0VarX = new h39.b0(obj4, dcVarBJ);
                                            }
                                        }
                                    }
                                    f7Var = N(str5, "rows", b0VarX);
                                }
                                break;
                            case -178324674:
                                if (str5.equals("calendar")) {
                                    Object objCF = p52.b2.CF(list3);
                                    d09.g9 g9Var = objCF instanceof d09.g9 ? (d09.g9) objCF : null;
                                    if (g9Var != null) {
                                        if (p52.b2.C1(list3) instanceof d09.gh) {
                                            List listBV = p52.b2.BV(p52.b2.BT(list3, 1), 1);
                                            if (!listBV.isEmpty()) {
                                                Iterator it = listBV.iterator();
                                                while (it.hasNext()) {
                                                    if (!p70.q.H((d09.h0) it.next(), d09.g8.INSTANCE)) {
                                                        g9Var = null;
                                                    }
                                                }
                                            }
                                        } else {
                                            g9Var = null;
                                        }
                                        if (g9Var != null) {
                                            String str6 = list3.contains(d09.g8.INSTANCE) ? "stat_badge_calendar" : "stat_calendar";
                                            cm cmVar = new cm(5, ch.CH);
                                            if (g9Var.F != null) {
                                                cmVar = null;
                                            }
                                            f7Var = new f7(str5, str6, null, cmVar, 52);
                                        }
                                    }
                                }
                                break;
                            case 3079315:
                                if (str5.equals("debt")) {
                                    f7Var = N(str5, null, M(list3));
                                }
                                break;
                            case 93740364:
                                if (str5.equals("bills")) {
                                    if (gtVar != null && (dcVarB4 = B3(gtVar, str5)) != null) {
                                        f7Var = new f7(str5, null, null, dcVarB4, 54);
                                    }
                                }
                                break;
                            case 756565690:
                                if (str5.equals("cash_flow") && (b0VarF = F(list3, true, false)) != null) {
                                    f7Var = N(str5, ((cz) b0VarF.CG) instanceof bg ? "stat_flow_month" : null, b0VarF);
                                }
                                break;
                            case 1296516636:
                                if (str5.equals("categories")) {
                                    if (dcVarBJ2 != null) {
                                        f7Var = new f7(str5, "stat_meter_rows", num, dcVarBJ2, 48);
                                    } else if (str5.equals("accounts")) {
                                        f7Var = N(str5, "rows", B(list3));
                                    } else if (gtVar != null) {
                                        f7Var = new f7(str5, "rows", num, dcVarB3, 48);
                                    }
                                }
                                break;
                            case 1515679659:
                                if (str5.equals("merchants")) {
                                    if (gtVar != null) {
                                        f7Var = new f7(str5, null, null, dcVarB4, 54);
                                    }
                                }
                                break;
                            case 1987365622:
                                if (str5.equals("subscriptions")) {
                                    if (dcVarBJ2 != null) {
                                        czVarB3 = new fs(dcVarBJ2);
                                    } else {
                                        czVarB3 = null;
                                        if (gtVar != null) {
                                            czVarB3 = B3(gtVar, str5);
                                        }
                                    }
                                    if (czVarB3 != null) {
                                        f7Var = new f7(str5, null, null, czVarB3, 54);
                                    }
                                }
                                break;
                        }
                        if (f7Var != null) {
                            cwVar = new cw(mapBF, f7Var);
                        } else {
                            cwVar = null;
                        }
                    } else {
                        cwVar = null;
                    }
                }
                if (cwVar != null) {
                    arrayList3.add(cwVar);
                }
            }
            int size2 = arrayList3.size();
            int i39 = 0;
            int i100 = 0;
            while (true) {
                if (i100 < size2) {
                    Object obj5 = arrayList3.get(i100);
                    i100++;
                    if (!((cw) obj5).B.isEmpty()) {
                        i39++;
                    }
                } else {
                    i39 = -1;
                }
            }
            p52.b7.BB(arrayList, p52.b2.DJ(arrayList3, i39 < 0 ? arrayList3.size() : i39 + 1));
        }
        return arrayList;
    }

    public static final h39.b0 X(List list) {
        h39.b0 b0Var = new h39.b0(null, c5.CH);
        if (p70.q.H(p52.b2.D9(list), d09.gc.INSTANCE)) {
            return b0Var;
        }
        return null;
    }

    public static final String Z(d09.ct ctVar) {
        if (P(ctVar.X) || !(p70.q.H(ctVar.S, "stat_badge_calendar") || p70.q.H(ctVar.S, "stat_calendar"))) {
            return ctVar.S;
        }
        return ctVar.X != null ? "stat_badge_calendar" : "stat_calendar";
    }
}
