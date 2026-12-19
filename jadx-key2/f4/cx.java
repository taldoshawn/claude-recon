package f4;

import c70.hc;
import c70.k0;
import c70.kb;
import c70.lt;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d2.fn;
import e00.g6;
import e89.f3;
import e89.qp;
import f16.bq0;
import f16.cq3;
import f16.dj9;
import f16.qz;
import f33.cd6;
import f33.cd8;
import f33.cn8;
import f33.dm3;
import f33.dm4;
import f33.dm6;
import f33.dm7;
import f33.gg;
import f34.k6;
import f34.sx;
import f34.tv;
import f36.bf7;
import f41.hk;
import f41.j6;
import f41.j7;
import f41.jg;
import f41.kh;
import f41.ks;
import f41.kw;
import f41.l7;
import f41.lf;
import f41.lj;
import f41.lw;
import f41.lx;
import f44.fk;
import f44.hb;
import f44.j0;
import f44.jq;
import f44.k5;
import f44.l2;
import f44.l4;
import f44.l5;
import f44.l9;
import f44.lh;
import f44.lk;
import f44.lv;
import f88.qs;
import h34.g7;
import h9.dq;
import j18.d59;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k32.fm;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cx implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ cx(byte b, h9.c6 c6Var, Object obj) {
        this.CF = b;
        this.CH = obj;
        this.CG = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0296  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:121:0x02db  */
    /* JADX WARN: Code duplicated, block: B:177:0x0460  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        Object next;
        j18.ch chVar;
        String str;
        int iC;
        cd8 cd8VarL;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CH;
        Object obj3 = this.CG;
        byte b44 = 9;
        char c = 0;
        obj = null;
        Object obj4 = null;
        c = 0;
        int i = 0;
        Object[] objArr = 0;
        byte b56 = 8;
        byte b78 = 1;
        byte b88 = 2;
        switch (b) {
            case 0:
                return new f39.j((h9.c6) obj3, (e2.s) obj2, (byte) 4);
            case 1:
                k54.bc_ bc_Var = (k54.bc_) obj2;
                h9.c6 c6Var = (h9.c6) obj3;
                String str2 = (String) obj;
                c6Var.setValue(k54.bg.L(str2));
                if (((String) c6Var.getValue()) == null) {
                    bc_Var.C(str2);
                }
                return b2Var;
            case 2:
                ((k6) obj3).invoke((String) obj);
                ((e89.k) obj2).C.invoke();
                return b2Var;
            case 3:
                j7 j7Var = (j7) obj2;
                String str3 = (String) obj;
                Iterator it = ((List) obj3).iterator();
                do {
                    next = null;
                    if (it.hasNext()) {
                        next = it.next();
                    }
                    chVar = (j18.ch) next;
                    if (chVar != null) {
                        j7Var.P1(chVar);
                    }
                    return b2Var;
                } while (!p70.q.H(((j18.ch) next).JX, str3));
                chVar = (j18.ch) next;
                if (chVar != null) {
                    j7Var.P1(chVar);
                }
                return b2Var;
            case 4:
                f41.x xVar = (f41.x) obj3;
                p69.g gVar = (p69.g) obj2;
                j18.ch chVar2 = (j18.ch) obj;
                if (xVar != null) {
                    c68.m.H(xVar.B, new hc(null, 2, (kb) xVar.C.invoke(), 1, (byte) 0));
                }
                gVar.invoke(new f88.q(chVar2.JX));
                return b2Var;
            case 5:
                f41.bf bfVar = (f41.bf) obj2;
                if (((gg) obj3).D((String) obj)) {
                    bfVar.CH.invoke();
                }
                return b2Var;
            case 6:
                ((e78.z) obj3).invoke((String) obj);
                ((p69.b) obj2).invoke();
                return b2Var;
            case 7:
                f41.c4 c4Var = (f41.c4) obj2;
                if (((gg) obj3).D((String) obj)) {
                    c68.m.H(c4Var.B, new k0((String) null, 1, (byte) 2));
                }
                return b2Var;
            case 8:
                lx lxVar = (lx) obj3;
                h9.cj cjVar = (h9.cj) obj2;
                if (((f41.cj) cjVar.getValue()) == ((f41.cj) obj)) {
                    cjVar.setValue(null);
                    j4.b1 b1Var = lxVar.CH;
                    for (Map.Entry entry : b1Var.C().D.entrySet()) {
                        String str4 = ((fm) entry.getKey()).B;
                        lw lwVar = (lw) entry.getValue();
                        Object obj5 = (dm7) lwVar.C.CL.getValue();
                        if ((obj5 instanceof dm3) && ((qs) lwVar.D.getValue()) == null) {
                            obj5 = dm6.CH;
                        }
                        if (p70.q.H(obj5, dm4.CH)) {
                            lwVar.C.onDestroy();
                            b1Var.remove(new fm(str4));
                        }
                    }
                }
                return b2Var;
            case 9:
                l7 l7Var = (l7) obj3;
                g7 g7Var = (g7) obj2;
                l7Var.CH.add(g7Var);
                return new f39.j(l7Var, g7Var, (byte) 5);
            case 10:
                dq dqVar = (dq) obj3;
                e00.lx lxVar2 = (e00.lx) obj2;
                f12.h hVar = (f12.h) obj;
                List list = ((h27.c) dqVar.getValue()).JZ.B;
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (p70.q.H(((h26.p) it2.next()).HV(), hVar.B)) {
                            c = 1;
                        }
                    }
                }
                com.anthropic.claude.chat.bottomsheet.cf.S(lxVar2.CG, new ChatScreenModalBottomSheetDestination.SessionEdits(k26.bj.CG, hVar.B, c != 0 ? ((h27.c) dqVar.getValue()).B38(hVar.B, hVar.C) : hVar.C, b56), lxVar2.CH, lxVar2.CJ);
                return b2Var;
            case 11:
                lf lfVar = (lf) obj3;
                hk hkVar = (hk) obj2;
                lfVar.CP.CF = hkVar;
                return new dj9(new j6(lfVar, hkVar, b44), (byte) 20);
            case 12:
                lf lfVar2 = (lf) obj2;
                cd6 cd6Var = lfVar2.JX;
                cn8 cn8Var = (cn8) obj;
                e19.db dbVar = (e19.db) ((f3) obj3);
                g6 g6Var = dbVar.D;
                if (dbVar.B.B.XB.BZ == null) {
                    g6Var = null;
                }
                if (g6Var != null) {
                    String strG = dbVar.G();
                    boolean zB = dbVar.B();
                    bf7 bf7Var = new bf7(1, dbVar, objArr == true ? 1 : 0, "", "556367761d46", 0, (byte) 15);
                    lt ltVar = lt.SEND_HOLD;
                    if (strG == null) {
                        iC = 5;
                        if (cn8Var != null && (cd8VarL = cd6Var.L()) != null) {
                            cd8VarL.H(cn8Var);
                        }
                    } else {
                        bq0 bq0VarCC = cq3.CC(strG);
                        if (bq0VarCC == null) {
                            str = strG;
                        } else {
                            if (!bq0VarCC.JX.CL) {
                                bq0VarCC = null;
                            }
                            if (bq0VarCC == null || (str = bq0VarCC.JZ) == null) {
                                str = strG;
                            }
                        }
                        cd6Var.getClass();
                        boolean zEquals = str.equals(strG);
                        if (p79.x.D1(str) || !zEquals) {
                            iC = cd6Var.C(str, ltVar, cn8Var);
                        } else {
                            iC = 6;
                            if (!zB) {
                                iC = cd6Var.C(str, ltVar, cn8Var);
                            }
                        }
                    }
                    int iX = fn.X(iC);
                    if (iX != 0) {
                        int i24 = R.string._0_resource_name_obfuscated_res_0x7f1423af;
                        if (iX != 1) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f142398;
                            if (iX != 2) {
                                i24 = R.string._0_resource_name_obfuscated_res_0x7f1423b2;
                                if (iX != 3) {
                                    i24 = R.string._0_resource_name_obfuscated_res_0x7f142396;
                                    if (iX == 4) {
                                        boolean zBooleanValue = ((Boolean) lfVar2.K1.getValue()).booleanValue();
                                        lfVar2.JZ = ltVar;
                                        lfVar2.K0 = zBooleanValue;
                                        g6Var.invoke();
                                    }
                                }
                            }
                        }
                        bf7Var.invoke(new k42.g(new g35.h(i24), null, null, null, 0, 30));
                    } else {
                        boolean zBooleanValue2 = ((Boolean) lfVar2.K1.getValue()).booleanValue();
                        lfVar2.JZ = ltVar;
                        lfVar2.K0 = zBooleanValue2;
                        g6Var.invoke();
                    }
                }
                return b2Var;
            case 13:
                jg jgVar = (jg) obj3;
                qp qpVar = (qp) obj2;
                jgVar.J.setValue(qpVar);
                return new f39.j(jgVar, qpVar, (byte) 6);
            case 14:
                tv tvVar = (tv) obj3;
                kh khVar = (kh) obj2;
                Object obj6 = (p80.n) obj;
                String strB = khVar.B();
                if (strB != null) {
                    k32.d7 d7Var = new k32.d7(strB);
                    d59 d59VarB3 = f41.cn.B3(khVar.B.CG);
                    List list2 = d59VarB3 != null ? d59VarB3.B2 : null;
                    if (list2 == null) {
                        list2 = p52.b9.CF;
                    }
                    if (list2.contains("cowork-remote")) {
                        d7Var = null;
                    }
                    String str5 = d7Var != null ? d7Var.B : null;
                    if (str5 != null) {
                        obj4 = (String) khVar.D.invoke(new k32.d7(str5));
                    }
                }
                return (c92.br) tvVar.invoke(obj6, obj4);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ks ksVar = (ks) obj3;
                qp qpVar2 = (qp) obj2;
                ksVar.CF.setValue(qpVar2);
                return new f39.j(ksVar, qpVar2, (byte) 7);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((Integer) obj).getClass();
                return ((kw) obj3).G((j16.x) obj2);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h9.cj cjVar2 = ((lj) obj2).JX;
                sx sxVar = (sx) ((qz) obj3).invoke((String) obj);
                int iOrdinal = sxVar.ordinal();
                if (iOrdinal == 0) {
                    cjVar2.setValue(Boolean.FALSE);
                } else if (iOrdinal == 2) {
                    cjVar2.setValue(Boolean.TRUE);
                }
                return sxVar;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                f44.d0 d0Var = (f44.d0) obj2;
                m1.bh bhVar = (m1.bh) obj;
                d0Var.D.D = bhVar;
                if (((Boolean) ((p69.b) ((h9.c6) obj3).getValue()).invoke()).booleanValue()) {
                    d0Var.J.invoke(m1.x.M(bhVar).BV(bhVar, true));
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                k3.l lVar = (k3.l) obj3;
                j93.x xVar2 = (j93.x) obj2;
                k6.f fVar = (k6.f) obj;
                j7.c cVarDG = fVar.DG();
                long jS = cVarDG.S();
                cVarDG.L().B();
                try {
                    ((k6.d) cVarDG.CG).B(lVar, 1);
                    k6.h.DJ(fVar, xVar2.B.BC(), 0L, 0L, 0.0f, null, null, 0, 126);
                    fVar.F1();
                    k6.h.C0(fVar, lVar, xVar2.DG, 0.0f, new k6.m(2.0f, 0.0f, 0, 0, null, 30), null, 0, 52);
                    return b2Var;
                } finally {
                    d37.b5.B1(cVarDG, jS);
                }
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return new f39.j((l2) obj3, (p69.b) obj2, b56);
            case 21:
                return new f39.j((j0) obj3, (boolean[]) obj2, b44);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                k39.w wVar = (k39.w) obj2;
                ArrayList arrayList = ((k5) obj3).J;
                int size = arrayList.size();
                while (i < size) {
                    Object obj7 = arrayList.get(i);
                    i++;
                    jq jqVar = (jq) obj7;
                    if (wVar != jqVar.F) {
                        jqVar.F = wVar;
                        for (hb hbVar : jqVar.D().JX) {
                            if (hbVar.H != null) {
                                hbVar.B(wVar);
                            }
                        }
                    }
                }
                return new f44.ks((byte) 0);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                fk fkVar = (fk) obj2;
                h9.c6 c6Var2 = (h9.c6) obj3;
                l2 l2Var = (l2) obj;
                String str6 = l2Var.B;
                String str7 = str6;
                if (!fkVar.B(l2Var)) {
                    str7 = null;
                }
                fkVar.N = str7;
                c6Var2.setValue(str6);
                return b2Var;
            case 24:
                k5 k5Var = (k5) obj2;
                l2 l2Var2 = (l2) obj;
                ((h9.c6) obj3).setValue(null);
                l2 l2VarK = k5Var.K();
                if (l2VarK == null) {
                    l2VarK = k5Var.J();
                }
                if (l2VarK != null) {
                    k5Var.N.setValue(l2VarK);
                } else if (p70.q.H(l2Var2.D(), l4.CH)) {
                    l2Var2.H(new l5(l2Var2.F()));
                    l2Var2.M.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 25:
                ((p69.j) obj3).invoke((l2) obj, ((l9) obj2).B);
                return b2Var;
            case 26:
                lk lkVar = (lk) obj3;
                String str8 = (String) obj2;
                lkVar.F.add(str8);
                return new f39.j(lkVar, str8, (byte) 11);
            case 27:
                l56.f fVar2 = (l56.f) obj3;
                lk lkVar2 = (lk) obj2;
                return new d45.cx(fVar2, k30.b.BC(fVar2, null, null, new lh(lkVar2, b78), new lh(lkVar2, b88), null, 39), lkVar2, (byte) 24);
            case 28:
                return Integer.valueOf((int) (n4.bq.B((n4.bq) obj3, (String) obj, (n4.bs) obj2, 0, false, 1, 0L, null, null, null, false, 2020).D >> 32));
            default:
                lv.BS((k6.h) obj, (List) obj3, (j93.x) obj2);
                return b2Var;
        }
    }

    public /* synthetic */ cx(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
