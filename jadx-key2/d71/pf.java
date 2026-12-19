package d71;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pf implements p69.k {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ long CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    public /* synthetic */ pf(j6.w wVar, h9.c6 c6Var, long j, p26.q qVar, p26.r rVar, p26.l lVar, HashMap map, o6.d dVar) {
        this.CH = wVar;
        this.CJ = c6Var;
        this.CG = j;
        this.CK = qVar;
        this.CL = rVar;
        this.CM = lVar;
        this.CN = map;
        this.CP = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0318  */
    /* JADX WARN: Code duplicated, block: B:101:0x031f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0329  */
    /* JADX WARN: Code duplicated, block: B:104:0x032c  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x034c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0279  */
    /* JADX WARN: Code duplicated, block: B:70:0x027e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0293  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a1 A[LOOP:3: B:72:0x028d->B:76:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:88:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:90:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x0301  */
    /* JADX WARN: Code duplicated, block: B:98:0x030c  */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iNextIndex;
        Object next;
        Integer num;
        int iIntValue;
        Iterator it;
        int i;
        boolean z;
        ArrayList arrayList;
        int i24;
        int i39;
        String strCJ;
        String str;
        String strConcat;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = h9.l.B;
        Object obj5 = this.CP;
        Object obj6 = this.CN;
        Object obj7 = this.CM;
        Object obj8 = this.CL;
        Object obj9 = this.CK;
        Object obj10 = this.CJ;
        Object obj11 = this.CH;
        switch (b) {
            case 0:
                n4.bs bsVar = (n4.bs) obj11;
                n4.bq bqVar = (n4.bq) obj10;
                String str2 = (String) obj9;
                p69.l lVar = (p69.l) obj7;
                String str3 = (String) obj8;
                m3.cf cfVar = (m3.cf) obj6;
                o5.m mVar = (o5.m) obj5;
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar2, g51.d.F(mVar2, b4Var, iIntValue2, iIntValue2))) {
                    int iM = o6.b.M(b4Var.C);
                    h9.bf bfVar = (h9.bf) mVar2;
                    p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.L(bsVar) | bfVar.J(iM) | bfVar.L(bqVar), new d44.d(bqVar, bsVar, iM, (byte) 3));
                    boolean zL = bfVar.L(str2) | bfVar.L(gVar);
                    Object objBV = bfVar.BV();
                    if (zL || objBV == obj4) {
                        List listCB = p78.t.CB(new p78.b6(p79.v.D(pk.B, str2), new fb((byte) 21)));
                        List listBV = p52.b2.BV(listCB, 1);
                        ListIterator listIterator = listBV.listIterator(listBV.size());
                        while (true) {
                            iNextIndex = -1;
                            if (listIterator.hasPrevious()) {
                                if (p79.x.CG((String) listIterator.previous(), '@')) {
                                    iNextIndex = listIterator.nextIndex();
                                }
                            }
                        }
                        if (iNextIndex < 0) {
                            iNextIndex = 0;
                        }
                        ArrayList arrayListCZ = p52.b2.CZ(p52.v.S(0), new p76.n(iNextIndex + 1, p52.v.R(listCB), 1));
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayListCZ.size();
                        int i100 = 0;
                        while (i100 < size) {
                            Object obj12 = arrayListCZ.get(i100);
                            i100++;
                            int iIntValue3 = ((Number) obj12).intValue();
                            if (!pk.F(listCB, iIntValue3) || ((String) listCB.get(iIntValue3 - 1)).length() > 1) {
                                arrayList2.add(obj12);
                            }
                        }
                        List listDK = p52.b2.DK(arrayList2, 16);
                        Iterator it2 = listDK.iterator();
                        do {
                            next = null;
                            if (it2.hasNext()) {
                                next = it2.next();
                            }
                            num = (Integer) next;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = ((Number) p52.b2.CC(listDK)).intValue();
                            }
                            it = listCB.iterator();
                            i = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    i = -1;
                                } else if (!p79.x.CG((String) it.next(), '@')) {
                                    i++;
                                }
                            }
                            z = false;
                            if (iIntValue > 0 && ((Boolean) gVar.invoke(p52.b2.C9(p52.b2.DJ(listCB, i + 1), "\u2060", null, null, null, 62))).booleanValue()) {
                                z = true;
                            }
                            List listDJ = p52.b2.DJ(listCB, iIntValue);
                            arrayList = new ArrayList(p52.b3.B5(listDJ, 10));
                            i24 = 0;
                            for (Object obj13 : listDJ) {
                                i39 = i24 + 1;
                                if (i24 >= 0) {
                                    p52.v.B3();
                                    throw null;
                                }
                                strCJ = (String) obj13;
                                if (i24 == iIntValue - 1) {
                                    if (pk.F(listCB, iIntValue)) {
                                        strCJ = p79.x.CJ(strCJ, 1);
                                    }
                                    strConcat = e8.l.B8(strCJ, "\n");
                                } else if (i24 >= i && z) {
                                    strConcat = e8.l.B8(strCJ, "\u2060");
                                } else if (p79.x.CG(".@", p79.x.D2(strCJ))) {
                                    strConcat = strCJ.concat("\n");
                                } else {
                                    String strCJ2 = p79.x.CJ(strCJ, 1);
                                    if (strCJ.length() > 1) {
                                        str = "\u200b";
                                    } else {
                                        str = "";
                                    }
                                    strConcat = strCJ2 + str + p79.x.D2(strCJ) + "\u2060";
                                }
                                arrayList.add(strConcat);
                                i24 = i39;
                            }
                            objBV = p52.b2.C9(arrayList, "", null, null, null, 62).concat(pk.G(listCB, iIntValue));
                            bfVar.CQ(objBV);
                        } while (!((Boolean) gVar.invoke(pk.G(listCB, ((Number) next).intValue()))).booleanValue());
                        num = (Integer) next;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = ((Number) p52.b2.CC(listDK)).intValue();
                        }
                        it = listCB.iterator();
                        i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i = -1;
                            } else if (!p79.x.CG((String) it.next(), '@')) {
                                i++;
                            }
                        }
                        z = false;
                        if (iIntValue > 0) {
                            z = true;
                        }
                        List listDJ2 = p52.b2.DJ(listCB, iIntValue);
                        arrayList = new ArrayList(p52.b3.B5(listDJ2, 10));
                        i24 = 0;
                        while (r16.hasNext()) {
                            i39 = i24 + 1;
                            if (i24 >= 0) {
                                p52.v.B3();
                                throw null;
                            }
                            strCJ = (String) obj13;
                            if (i24 == iIntValue - 1) {
                                if (pk.F(listCB, iIntValue)) {
                                    strCJ = p79.x.CJ(strCJ, 1);
                                }
                                strConcat = e8.l.B8(strCJ, "\n");
                            } else if (i24 >= i) {
                                if (p79.x.CG(".@", p79.x.D2(strCJ))) {
                                    strConcat = strCJ.concat("\n");
                                } else {
                                    String strCJ3 = p79.x.CJ(strCJ, 1);
                                    if (strCJ.length() > 1) {
                                        str = "\u200b";
                                    } else {
                                        str = "";
                                    }
                                    strConcat = strCJ3 + str + p79.x.D2(strCJ) + "\u2060";
                                }
                            } else if (p79.x.CG(".@", p79.x.D2(strCJ))) {
                                strConcat = strCJ.concat("\n");
                            } else {
                                String strCJ4 = p79.x.CJ(strCJ, 1);
                                if (strCJ.length() > 1) {
                                    str = "\u200b";
                                } else {
                                    str = "";
                                }
                                strConcat = strCJ4 + str + p79.x.D2(strCJ) + "\u2060";
                            }
                            arrayList.add(strConcat);
                            i24 = i39;
                        }
                        objBV = p52.b2.C9(arrayList, "", null, null, null, 62).concat(pk.G(listCB, iIntValue));
                        bfVar.CQ(objBV);
                    }
                    h0.kt.D((n4.l) lVar.invoke((String) objBV, gVar, bfVar, 0), k56.h8.BV(j6.s.CF, str3, bqVar, (p69.b) g51.r.C(bfVar, bfVar.N(cfVar), new ph(cfVar, (byte) 0))), this.CG, null, 0L, null, null, 0L, null, mVar, 0L, 0, false, 0, 0, null, (p69.g) g51.r.C(bfVar, bfVar.N(cfVar), new d37.hr(cfVar, (byte) 3)), bsVar, bfVar, 0, 0, 130040);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            default:
                j6.w wVar = (j6.w) obj11;
                h9.c6 c6Var = (h9.c6) obj10;
                p26.q qVar = (p26.q) obj9;
                p26.r rVar = (p26.r) obj8;
                p26.l lVar2 = (p26.l) obj7;
                Map map = (Map) obj6;
                o6.d dVar = (o6.d) obj5;
                String str4 = (String) obj;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((h9.bf) mVar3).L(str4) ? 4 : 2;
                }
                h9.bf bfVar2 = (h9.bf) mVar3;
                if (bfVar2.C1((iIntValue4 & 19) != 18, iIntValue4 & 1)) {
                    boolean zL2 = bfVar2.L(c6Var);
                    Object objBV2 = bfVar2.BV();
                    if (zL2 || objBV2 == obj4) {
                        objBV2 = new p26.m(c6Var, (byte) 0);
                        bfVar2.CQ(objBV2);
                    }
                    j6.w wVarJ = k0.l.J(wVar, (p69.g) objBV2);
                    long j = this.CG;
                    boolean zN = bfVar2.N(map) | bfVar2.K(j) | bfVar2.L(c6Var) | bfVar2.N(qVar) | bfVar2.N(rVar) | bfVar2.N(lVar2);
                    Object objBV3 = bfVar2.BV();
                    if (zN || objBV3 == obj4) {
                        objBV3 = new p26.n(j, qVar, rVar, lVar2, c6Var, map);
                        bfVar2.CQ(objBV3);
                    }
                    m1.c7 c7Var = (m1.c7) objBV3;
                    int iHashCode = Long.hashCode(bfVar2.BV);
                    i9.j jVarS = bfVar2.S();
                    j6.w wVarD = j6.b.D(bfVar2, wVarJ);
                    m3.h.JN.getClass();
                    bfVar2.CJ();
                    if (bfVar2.BT) {
                        bfVar2.R(m3.b9.L4);
                    } else {
                        bfVar2.CT();
                    }
                    h9.j.BW(bfVar2, c7Var, m3.g.G);
                    h9.j.BW(bfVar2, jVarS, m3.g.F);
                    h9.j.BW(bfVar2, Integer.valueOf(iHashCode), m3.g.H);
                    h9.j.BR(bfVar2);
                    h9.j.BW(bfVar2, wVarD, m3.g.D);
                    h9.b7 b7Var = p25.b4.B;
                    boolean z8 = true;
                    if (((Number) bfVar2.Q(b7Var)).intValue() > 0) {
                        bfVar2.CD(-1431383935);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(1062206002);
                        z8 = bfVar2.Q(p26.c8.F) != null;
                        bfVar2.Z(false);
                    }
                    if (z8) {
                        bfVar2.CD(-1431313151);
                        h9.j.D(new h9.cs[]{b7Var.B(0), p26.c8.F.B(null)}, i9.k.G(-199620756, new k47.v((Object) lVar2, (Object) dVar, (Object) str4, (byte) 29), bfVar2), bfVar2, 48);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(-1431135459);
                        lVar2.L.invoke(dVar, str4, bfVar2, Integer.valueOf((iIntValue4 << 3) & 112));
                        bfVar2.Z(false);
                    }
                    bfVar2.Z(true);
                } else {
                    bfVar2.C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ pf(n4.bs bsVar, n4.bq bqVar, String str, p69.l lVar, String str2, m3.cf cfVar, long j, o5.m mVar) {
        this.CH = bsVar;
        this.CJ = bqVar;
        this.CK = str;
        this.CM = lVar;
        this.CL = str2;
        this.CN = cfVar;
        this.CG = j;
        this.CP = mVar;
    }
}
