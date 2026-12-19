package d37;

import c70.s9;
import com.anthropic.claude.app.ClaudeAppOverlay;
import j78.m3;
import j84.bd4;
import j84.bd6;
import j84.c98;
import j84.ck0;
import j84.nm;
import j84.z7;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c8 implements p69.g {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;

    public /* synthetic */ c8(c68.b1 b1Var, j08.q qVar, p69.g gVar, d55.k5 k5Var, j08.p pVar, p90.b8 b8Var, g66.b2 b2Var, h9.c6 c6Var, String str, h9.c6 c6Var2, h29.b7 b7Var, h9.c6 c6Var3) {
        this.CH = b1Var;
        this.CJ = qVar;
        this.CG = gVar;
        this.CK = k5Var;
        this.CL = pVar;
        this.CM = b8Var;
        this.CN = b2Var;
        this.CP = c6Var;
        this.K0 = str;
        this.JX = c6Var2;
        this.K1 = b7Var;
        this.JZ = c6Var3;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x027f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0284  */
    /* JADX WARN: Code duplicated, block: B:125:0x028a  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:137:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[LOOP:0: B:38:0x00d1->B:143:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0112  */
    /* JADX WARN: Code duplicated, block: B:60:0x0118  */
    /* JADX WARN: Code duplicated, block: B:77:0x0149  */
    /* JADX WARN: Code duplicated, block: B:79:0x0159  */
    /* JADX WARN: Code duplicated, block: B:80:0x0164  */
    /* JADX WARN: Code duplicated, block: B:83:0x016e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0173  */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:89:0x017c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0184  */
    /* JADX WARN: Code duplicated, block: B:97:0x0197  */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x016e, please report this as an issue */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean zBooleanValue;
        String str;
        List listT;
        s9 s9Var;
        int i;
        boolean z;
        Collection collection;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        bd6 bd6Var;
        f80.m mVar;
        String strCQ;
        Iterator it;
        j78.k8 k8VarQX;
        boolean zSG;
        byte b = this.CF;
        Object obj2 = this.JX;
        Object obj3 = this.CP;
        Object obj4 = this.K1;
        Object obj5 = this.K0;
        Object obj6 = this.JZ;
        Object obj7 = this.CN;
        Object obj8 = this.CM;
        Object obj9 = this.CL;
        Object obj10 = this.CK;
        Object obj11 = this.CG;
        Object obj12 = this.CJ;
        Object obj13 = this.CH;
        boolean z14 = false;
        switch (b) {
            case 0:
                c68.b1 b1Var = (c68.b1) obj13;
                j08.q qVar = (j08.q) obj12;
                String str2 = (String) qVar.F;
                p69.g gVar = (p69.g) obj11;
                d55.k5 k5Var = (d55.k5) obj10;
                j08.p pVar = (j08.p) obj9;
                p90.b8 b8Var = (p90.b8) obj8;
                g66.b2 b2Var = (g66.b2) obj7;
                h9.c6 c6Var = (h9.c6) obj3;
                String str3 = (String) obj5;
                h9.c6 c6Var2 = (h9.c6) obj2;
                h29.b7 b7Var = (h29.b7) obj4;
                h9.c6 c6Var3 = (h9.c6) obj6;
                String str4 = (String) obj;
                p51.p pVar2 = com.anthropic.claude.app.p.B;
                if (g65.m.X(str4, "claude", false) && h05.k.CR(str4) != null && b2Var.C()) {
                    c68.m.H(b1Var, new c70.s(str2, (String) null, 30));
                    ClaudeAppOverlay.UpgradeToProBottomSheet upgradeToProBottomSheet = new ClaudeAppOverlay.UpgradeToProBottomSheet(null, null, null, false, 15);
                    if (p70.q.H(str2, "new_chat")) {
                        s9Var = s9.NEW_CHAT_GREETING;
                    } else {
                        s9Var = p70.q.H(str2, "experience_banner") ? s9.EXPERIENCE : s9.SERVER_ACTION;
                    }
                    upgradeToProBottomSheet.L = s9Var;
                    zBooleanValue = ((Boolean) gVar.invoke(upgradeToProBottomSheet)).booleanValue();
                } else {
                    k5Var.getClass();
                    zBooleanValue = true;
                    if (d55.w.D(str4)) {
                        g20.b bVar = k5Var.C;
                        d6 d6Var = k5Var.D;
                        i88.bv bvVar = k5Var.F;
                        h59.c cVar = h59.c.ON_DEMAND_ONE;
                        if (gm.B6(cVar, bVar, d6Var, bvVar, true) == h59.b.CF) {
                            k5Var.B.R(new h59.d(cVar, null, null, null, (g74.b1) ((p69.b) c6Var.getValue()).invoke(), null));
                        } else {
                            str = null;
                            if (qVar.H) {
                                if (dh.G(str4)) {
                                    listT = g65.m.T(str4);
                                    if (listT.size() == 2 || !p70.q.H(listT.get(0), "spotlight")) {
                                        listT = null;
                                    }
                                    if (listT != null || (str = (String) listT.get(1)) == null || !((p79.v) com.anthropic.claude.app.p.B.getValue()).H(str)) {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                            if (str == null) {
                                zBooleanValue = ((Boolean) pVar.C.invoke(str4)).booleanValue();
                            } else {
                                p90.b9.BF(b8Var, null, 0, new cb(str3, c6Var2, b7Var, str, gVar, c6Var3), 3);
                            }
                        }
                    } else {
                        str = null;
                        if (qVar.H) {
                            if (dh.G(str4)) {
                                listT = g65.m.T(str4);
                                if (listT.size() == 2) {
                                    listT = null;
                                } else {
                                    listT = null;
                                }
                                if (listT != null) {
                                    str = null;
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (str == null) {
                            zBooleanValue = ((Boolean) pVar.C.invoke(str4)).booleanValue();
                        } else {
                            p90.b9.BF(b8Var, null, 0, new cb(str3, c6Var2, b7Var, str, gVar, c6Var3), 3);
                        }
                    }
                }
                return Boolean.valueOf(zBooleanValue);
            case 1:
                p76.n nVar = (p76.n) obj13;
                e6.b1.G((e6.b1) obj, ((nVar.CG - nVar.CF) + 1) * 12, null, new i9.d(-600599685, new e50.r((h4.t) obj12, (h4.v) obj10, (p69.g) obj11, (h4.r) obj9, (Long) obj8, (h0.c8) obj7, (h0.hk) obj3, (h0.c4) obj2, (e6.b8) obj6, (k1.p) obj5, (p69.b) obj4), true), 6);
                return p51.b2.B;
            default:
                m3 m3Var = (m3) obj13;
                k61.h hVar = (k61.h) obj12;
                m4.dt dtVar = (m4.dt) obj11;
                p69.b bVar2 = (p69.b) obj10;
                l4.c cVar2 = (l4.c) obj9;
                p90.b8 b8Var2 = (p90.b8) obj8;
                p69.b bVar3 = (p69.b) obj7;
                k41.c cVar3 = (k41.c) obj6;
                String[] strArr = (String[]) obj5;
                ck0 ck0Var = (ck0) obj4;
                h9.c6 c6Var4 = (h9.c6) obj3;
                h9.c6 c6Var5 = (h9.c6) obj2;
                k42.t tVar = (k42.t) obj;
                int i24 = 1;
                if (tVar != m3Var.NV) {
                    i24 = 3;
                    if (tVar == m3Var.NW) {
                        i24 = 2;
                    }
                }
                boolean zBD = hVar.BD();
                if (dtVar.C() && !((Boolean) bVar2.invoke()).booleanValue()) {
                    z14 = true;
                }
                boolean zS9 = m3Var.S9();
                boolean z15 = false;
                if (m3Var.S8()) {
                    int i39 = z7.C;
                    if (nm.BH(cVar2)) {
                        z15 = true;
                    }
                }
                if (zBD) {
                    int iX = d2.fn.X(i24);
                    i = 1;
                    if (iX != 0) {
                        if (iX != 1 || !z14) {
                            i = 3;
                        } else if (zS9) {
                            i = 2;
                            if (!z15) {
                                i = 3;
                            }
                        }
                    }
                } else {
                    i = 3;
                }
                int iX2 = d2.fn.X(i);
                if (iX2 != 0) {
                    z = false;
                    if (iX2 == 1) {
                        p90.b9.BF(b8Var2, null, 0, new i02.d9((Object) m3Var, (Object) hVar, (Object) bVar2, (Object) tVar, (Object) c6Var5, (Object) c6Var4, (byte) 26), 3);
                    }
                    Collection collectionValues = m3Var.NX.values();
                    collectionValues.getClass();
                    collection = collectionValues;
                    if (collection.isEmpty()) {
                        z8 = false;
                        if (m3Var.SV(tVar)) {
                            z8 = true;
                        }
                    } else {
                        it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                if (((k42.t) it.next()) == tVar) {
                                    if (m3Var.RH() == null) {
                                        k8VarQX = m3Var.QX();
                                        if (!(k8VarQX instanceof j78.k2) || p70.q.H(k8VarQX, j78.k4.CH)) {
                                            zSG = true;
                                        } else if (k8VarQX instanceof j78.k3) {
                                            zSG = m3Var.SG(k8VarQX);
                                        } else {
                                            zSG = false;
                                            if (!(k8VarQX instanceof j78.k6)) {
                                                o80.k.X();
                                                return null;
                                            }
                                        }
                                        if (!zSG) {
                                            z8 = true;
                                        }
                                    }
                                }
                            }
                            z8 = false;
                            if (m3Var.SV(tVar) && m3Var.RP()) {
                                z8 = true;
                            }
                        }
                    }
                    z10 = false;
                    if (hVar.BD() && z8 && dtVar.C() && !((Boolean) bVar3.invoke()).booleanValue()) {
                        z10 = true;
                    }
                    z11 = false;
                    if (hVar.BD() && tVar == m3Var.P0 && !m3Var.RP()) {
                        z11 = true;
                    }
                    if (z10) {
                        strCQ = c98.CQ(tVar, (g35.j) c6Var4.getValue());
                        if (c98.C5(cVar3)) {
                            strArr[0] = strCQ;
                            m3Var.Q2.setValue(Boolean.TRUE);
                        } else {
                            hVar.B6(strCQ);
                        }
                    }
                    z12 = false;
                    if (hVar.BD()) {
                        mVar = m3Var.S7;
                        if (tVar == (mVar != null ? (k42.g) mVar.CK : null)) {
                            z12 = true;
                        }
                    }
                    if (z12) {
                        bd6Var = ck0Var.J;
                        if (bd6Var.C() == null) {
                            bd6Var.B.setValue(new bd4());
                        }
                    }
                    if (z && !z10 && !z11) {
                        z13 = z12;
                    }
                    return Boolean.valueOf(z13);
                }
                hVar.B6(c98.CQ(tVar, (g35.j) c6Var4.getValue()));
                z = true;
                Collection collectionValues2 = m3Var.NX.values();
                collectionValues2.getClass();
                collection = collectionValues2;
                if (collection.isEmpty()) {
                    it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            if (((k42.t) it.next()) == tVar) {
                                if (m3Var.RH() == null) {
                                    k8VarQX = m3Var.QX();
                                    if (k8VarQX instanceof j78.k2) {
                                        zSG = true;
                                    } else {
                                        zSG = true;
                                    }
                                    if (!zSG) {
                                        z8 = true;
                                    }
                                }
                            }
                        }
                        z8 = false;
                        if (m3Var.SV(tVar)) {
                            z8 = true;
                        }
                    }
                } else {
                    z8 = false;
                    if (m3Var.SV(tVar)) {
                        z8 = true;
                    }
                }
                z10 = false;
                if (hVar.BD()) {
                    z10 = true;
                }
                z11 = false;
                if (hVar.BD()) {
                    z11 = true;
                }
                if (z10) {
                    strCQ = c98.CQ(tVar, (g35.j) c6Var4.getValue());
                    if (c98.C5(cVar3)) {
                        strArr[0] = strCQ;
                        m3Var.Q2.setValue(Boolean.TRUE);
                    } else {
                        hVar.B6(strCQ);
                    }
                }
                z12 = false;
                if (hVar.BD()) {
                    mVar = m3Var.S7;
                    if (tVar == (mVar != null ? (k42.g) mVar.CK : null)) {
                        z12 = true;
                    }
                }
                if (z12) {
                    bd6Var = ck0Var.J;
                    if (bd6Var.C() == null) {
                        bd6Var.B.setValue(new bd4());
                    }
                }
                if (z) {
                }
                return Boolean.valueOf(z13);
        }
    }

    public /* synthetic */ c8(m3 m3Var, k61.h hVar, m4.dt dtVar, p69.b bVar, l4.c cVar, p90.b8 b8Var, p69.b bVar2, k41.c cVar2, String[] strArr, ck0 ck0Var, h9.c6 c6Var, h9.c6 c6Var2) {
        this.CH = m3Var;
        this.CJ = hVar;
        this.CG = dtVar;
        this.CK = bVar;
        this.CL = cVar;
        this.CM = b8Var;
        this.CN = bVar2;
        this.JZ = cVar2;
        this.K0 = strArr;
        this.K1 = ck0Var;
        this.CP = c6Var;
        this.JX = c6Var2;
    }

    public /* synthetic */ c8(p76.n nVar, h4.t tVar, h4.v vVar, p69.g gVar, h4.r rVar, Long l, h0.c8 c8Var, h0.hk hkVar, h0.c4 c4Var, e6.b8 b8Var, k1.p pVar, p69.b bVar) {
        this.CH = nVar;
        this.CJ = tVar;
        this.CK = vVar;
        this.CG = gVar;
        this.CL = rVar;
        this.CM = l;
        this.CN = c8Var;
        this.CP = hkVar;
        this.JX = c4Var;
        this.JZ = b8Var;
        this.K0 = pVar;
        this.K1 = bVar;
    }
}
