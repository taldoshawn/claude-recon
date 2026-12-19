package j10;

import j18.bn3;
import j18.bn5;
import j18.f79;
import j18.f81;
import j18.f85;
import j18.f86;
import j18.f88;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class l2 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ q14.n CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l2(q14.n nVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[LOOP:0: B:66:0x0108->B:104:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x010e  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0130  */
    /* JADX WARN: Code duplicated, block: B:76:0x0140  */
    /* JADX WARN: Code duplicated, block: B:81:0x0166 A[LOOP:2: B:79:0x0160->B:81:0x0166, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0194 A[LOOP:3: B:83:0x018e->B:85:0x0194, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object lVar;
        j18.pf pfVar;
        Object lVar2;
        Throwable thB;
        j18.pd pdVarB;
        j18.pb pbVar;
        List<j18.pb.b> list;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str;
        Iterator it;
        Object lVar3;
        switch (this.CH) {
            case 0:
                p51.j.F(obj);
                q14.n nVar = this.CJ;
                c92.j jVar = c92.j.CJ;
                try {
                    q14.w wVar = j18.p6.B;
                    g51.n nVarB = g51.p.B(j18.pg.class);
                    wVar.getClass();
                    lVar = (j18.pg) q15.b1.B0(wVar, nVar, nVarB, null);
                    break;
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                Throwable thB2 = p51.m.B(lVar);
                if (thB2 == null) {
                    j18.pg pgVar = (j18.pg) lVar;
                    long j = pgVar.C;
                    if (j >= 1) {
                        long j30 = pgVar.B;
                        if (j30 >= 0) {
                            Double d = pgVar.D;
                            Integer numValueOf = null;
                            if (d != null) {
                                int iC = p72.c.C(d.doubleValue());
                                if (iC < 0) {
                                    iC = 0;
                                }
                                numValueOf = Integer.valueOf(iC);
                            }
                            pfVar = new j18.pf(j30, j, numValueOf);
                        }
                        if (pfVar != null) {
                            return j18.nz.CH;
                        }
                        try {
                            q14.w wVar2 = j18.p6.B;
                            g51.n nVarB2 = g51.p.B(j18.pb.class);
                            wVar2.getClass();
                            lVar2 = (j18.pb) q15.b1.B0(wVar2, nVar, nVarB2, null);
                            break;
                        } catch (Throwable th2) {
                            lVar2 = new p51.l(th2);
                        }
                        thB = p51.m.B(lVar2);
                        if (thB == null) {
                            pbVar = (j18.pb) lVar2;
                            list = pbVar.F;
                            pdVarB = null;
                            if (list != null) {
                                if (list.isEmpty()) {
                                    arrayList = new ArrayList(p52.b3.B5(list, 10));
                                    for (j18.pb.b bVar : list) {
                                        String str2 = bVar.B;
                                        long j60 = bVar.C;
                                        str = bVar.D;
                                        if (str == null) {
                                            str = "";
                                        }
                                        arrayList.add(new j18.p9.c(str2, j60, str));
                                    }
                                    long j68 = pbVar.B;
                                    long j90 = pbVar.C;
                                    String str3 = pbVar.D;
                                    List<bn5> list2 = pbVar.G;
                                    arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
                                    for (bn5 bn5Var : list2) {
                                        arrayList2.add(new j18.p9.d(bn5Var.B, bn5Var.C, bn5Var.D));
                                    }
                                    List list3 = pbVar.H;
                                    List<bn3> list4 = pbVar.J;
                                    arrayList3 = new ArrayList(p52.b3.B5(list4, 10));
                                    for (bn3 bn3Var : list4) {
                                        arrayList3.add(new j18.p9.b(bn3Var.B, bn3Var.C));
                                    }
                                    pdVarB = j18.pc.B(new j18.p9(j68, j90, str3, arrayList, arrayList2, list3, arrayList3), "ContextUsageReplyRows");
                                    if (pdVarB == null) {
                                        pdVarB = null;
                                    } else if (pdVarB.F.isEmpty()) {
                                        c92.h hVar = c92.k.B;
                                        pdVarB = null;
                                        c92.k.B(jVar, "ContextUsageReplyRows", null);
                                    }
                                } else {
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        if (((j18.pb.b) it.next()).D == null) {
                                            pdVarB = null;
                                        }
                                    }
                                    arrayList = new ArrayList(p52.b3.B5(list, 10));
                                    while (r16.hasNext()) {
                                        String str4 = bVar.B;
                                        long j610 = bVar.C;
                                        str = bVar.D;
                                        if (str == null) {
                                            str = "";
                                        }
                                        arrayList.add(new j18.p9.c(str4, j610, str));
                                    }
                                    long j611 = pbVar.B;
                                    long j910 = pbVar.C;
                                    String str5 = pbVar.D;
                                    List<bn5> list5 = pbVar.G;
                                    arrayList2 = new ArrayList(p52.b3.B5(list5, 10));
                                    while (r16.hasNext()) {
                                        arrayList2.add(new j18.p9.d(bn5Var.B, bn5Var.C, bn5Var.D));
                                    }
                                    List list6 = pbVar.H;
                                    List<bn3> list7 = pbVar.J;
                                    arrayList3 = new ArrayList(p52.b3.B5(list7, 10));
                                    while (r16.hasNext()) {
                                        arrayList3.add(new j18.p9.b(bn3Var.B, bn3Var.C));
                                    }
                                    pdVarB = j18.pc.B(new j18.p9(j611, j910, str5, arrayList, arrayList2, list6, arrayList3), "ContextUsageReplyRows");
                                    if (pdVarB == null) {
                                        pdVarB = null;
                                    } else if (pdVarB.F.isEmpty()) {
                                        c92.h hVar2 = c92.k.B;
                                        pdVarB = null;
                                        c92.k.B(jVar, "ContextUsageReplyRows", null);
                                    }
                                }
                            }
                        } else {
                            c92.h hVar3 = c92.k.B;
                            c68.p.Z(thB, jVar, "ContextUsageReplyRows");
                            pdVarB = null;
                        }
                        return new j18.p0(pfVar, pdVarB);
                    }
                    c92.h hVar4 = c92.k.B;
                    c92.k.B(jVar, "ContextUsageTotalsReply", null);
                } else {
                    c92.h hVar5 = c92.k.B;
                    c68.p.Z(thB2, jVar, "ContextUsageTotalsReply");
                }
                pfVar = null;
                if (pfVar != null) {
                    return j18.nz.CH;
                }
                q14.w wVar3 = j18.p6.B;
                g51.n nVarB3 = g51.p.B(j18.pb.class);
                wVar3.getClass();
                lVar2 = (j18.pb) q15.b1.B0(wVar3, nVar, nVarB3, null);
                thB = p51.m.B(lVar2);
                if (thB == null) {
                    pbVar = (j18.pb) lVar2;
                    list = pbVar.F;
                    pdVarB = null;
                    if (list != null) {
                        if (list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (((j18.pb.b) it.next()).D == null) {
                                    pdVarB = null;
                                }
                            }
                            arrayList = new ArrayList(p52.b3.B5(list, 10));
                            while (r16.hasNext()) {
                                String str6 = bVar.B;
                                long j612 = bVar.C;
                                str = bVar.D;
                                if (str == null) {
                                    str = "";
                                }
                                arrayList.add(new j18.p9.c(str6, j612, str));
                            }
                            long j613 = pbVar.B;
                            long j911 = pbVar.C;
                            String str7 = pbVar.D;
                            List<bn5> list8 = pbVar.G;
                            arrayList2 = new ArrayList(p52.b3.B5(list8, 10));
                            while (r16.hasNext()) {
                                arrayList2.add(new j18.p9.d(bn5Var.B, bn5Var.C, bn5Var.D));
                            }
                            List list9 = pbVar.H;
                            List<bn3> list10 = pbVar.J;
                            arrayList3 = new ArrayList(p52.b3.B5(list10, 10));
                            while (r16.hasNext()) {
                                arrayList3.add(new j18.p9.b(bn3Var.B, bn3Var.C));
                            }
                            pdVarB = j18.pc.B(new j18.p9(j613, j911, str7, arrayList, arrayList2, list9, arrayList3), "ContextUsageReplyRows");
                            if (pdVarB == null) {
                                pdVarB = null;
                            } else if (pdVarB.F.isEmpty()) {
                                c92.h hVar6 = c92.k.B;
                                pdVarB = null;
                                c92.k.B(jVar, "ContextUsageReplyRows", null);
                            }
                        } else {
                            arrayList = new ArrayList(p52.b3.B5(list, 10));
                            while (r16.hasNext()) {
                                String str8 = bVar.B;
                                long j614 = bVar.C;
                                str = bVar.D;
                                if (str == null) {
                                    str = "";
                                }
                                arrayList.add(new j18.p9.c(str8, j614, str));
                            }
                            long j615 = pbVar.B;
                            long j912 = pbVar.C;
                            String str9 = pbVar.D;
                            List<bn5> list11 = pbVar.G;
                            arrayList2 = new ArrayList(p52.b3.B5(list11, 10));
                            while (r16.hasNext()) {
                                arrayList2.add(new j18.p9.d(bn5Var.B, bn5Var.C, bn5Var.D));
                            }
                            List list12 = pbVar.H;
                            List<bn3> list13 = pbVar.J;
                            arrayList3 = new ArrayList(p52.b3.B5(list13, 10));
                            while (r16.hasNext()) {
                                arrayList3.add(new j18.p9.b(bn3Var.B, bn3Var.C));
                            }
                            pdVarB = j18.pc.B(new j18.p9(j615, j912, str9, arrayList, arrayList2, list12, arrayList3), "ContextUsageReplyRows");
                            if (pdVarB == null) {
                                pdVarB = null;
                            } else if (pdVarB.F.isEmpty()) {
                                c92.h hVar7 = c92.k.B;
                                pdVarB = null;
                                c92.k.B(jVar, "ContextUsageReplyRows", null);
                            }
                        }
                    }
                } else {
                    c92.h hVar8 = c92.k.B;
                    c68.p.Z(thB, jVar, "ContextUsageReplyRows");
                    pdVarB = null;
                }
                return new j18.p0(pfVar, pdVarB);
            default:
                p51.j.F(obj);
                q14.n nVar2 = this.CJ;
                q14.b4 b4Var = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
                q14.n nVar3 = b4Var != null ? (q14.n) b4Var.get("diff") : null;
                f79 f79Var = null;
                if (nVar3 != null && !(nVar3 instanceof q14.b1)) {
                    try {
                        q14.w wVar4 = f88.B;
                        g51.n nVarB4 = g51.p.B(f79.class);
                        wVar4.getClass();
                        lVar3 = (f79) q15.b1.B0(wVar4, nVar3, nVarB4, null);
                    } catch (Throwable th3) {
                        lVar3 = new p51.l(th3);
                    }
                    Throwable thB3 = p51.m.B(lVar3);
                    if (thB3 != null) {
                        c92.h hVar9 = c92.k.B;
                        c68.p.Z(thB3, c92.j.CJ, "WorkspaceDiff");
                        lVar3 = null;
                    }
                    f79Var = (f79) lVar3;
                    break;
                }
                if (f79Var == null) {
                    return f86.CH;
                }
                return (!f79Var.C.isEmpty() || f79Var.B.B <= 0) ? new f81(f79Var) : new f85(f79Var.F);
        }
    }
}
