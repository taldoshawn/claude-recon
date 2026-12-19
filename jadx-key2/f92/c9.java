package f92;

import android.app.Notification;
import android.app.NotificationManager;
import c61.bh6;
import c61.bl8;
import c61.bm5;
import c61.bm6;
import c61.d08;
import d54.ss;
import f19.kt;
import f60.jx;
import f88.hn;
import f88.hp;
import f88.hq;
import f88.hr;
import f88.hs;
import f88.hv;
import f88.hw;
import f88.hx;
import f88.hz;
import f88.j0;
import f88.j1;
import f88.j2;
import f88.j4;
import f88.j6;
import f88.j7;
import f88.j8;
import h0.lw;
import io.sentry.SentryOptions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c9 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ c9(Map map, cj cjVar, cb cbVar) {
        this.CF = (byte) 1;
        this.CJ = map;
        this.CG = cjVar;
        this.CH = cbVar;
    }

    public /* synthetic */ c9(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = obj2;
        this.CJ = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0336  */
    /* JADX WARN: Code duplicated, block: B:144:0x035f  */
    /* JADX WARN: Code duplicated, block: B:169:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:175:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:263:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:266:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:276:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:279:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:281:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:283:0x0600  */
    /* JADX WARN: Code duplicated, block: B:286:0x060b  */
    /* JADX WARN: Code duplicated, block: B:288:0x0626  */
    /* JADX WARN: Code duplicated, block: B:290:0x062a A[LOOP:5: B:285:0x0609->B:290:0x062a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:292:0x063b  */
    /* JADX WARN: Code duplicated, block: B:437:0x0918  */
    /* JADX WARN: Code duplicated, block: B:500:0x05ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x05b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x0636 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0193  */
    /* JADX WARN: Instruction removed from duplicated block: B:286:0x060b, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p69.b
    public final Object invoke() {
        String str;
        Object lVar;
        boolean zEquals;
        boolean z;
        ArrayList arrayList;
        boolean z8;
        String str2;
        String str3;
        bm6 bm6Var;
        String str4;
        int size;
        int i;
        String str5;
        String str6;
        bm6 bm6Var2;
        bl8 bl8Var;
        boolean z10;
        boolean z11;
        f60.b bVar;
        List list;
        float fFloatValue;
        boolean z12;
        String str7 = null;
        int i24 = 0;
        byte b = 2;
        boolean z13 = false;
        switch (this.CF) {
            case 0:
                cb cbVar = (cb) this.CH;
                cj cjVar = (cj) this.CG;
                ArrayList arrayList2 = (ArrayList) this.CJ;
                synchronized (cbVar.CG) {
                    if (cbVar.CH == arrayList2) {
                        cbVar.CH = null;
                    }
                    break;
                }
                long j = cbVar.CF;
                byte[] bArr = (byte[]) p52.b2.D9(arrayList2);
                if (bArr == null) {
                    int size2 = arrayList2.size();
                    int i39 = 0;
                    int length = 0;
                    while (i39 < size2) {
                        Object obj = arrayList2.get(i39);
                        i39++;
                        length += ((byte[]) obj).length;
                    }
                    bArr = new byte[length];
                    int size3 = arrayList2.size();
                    int i100 = 0;
                    int i101 = 0;
                    while (i101 < size3) {
                        Object obj2 = arrayList2.get(i101);
                        i101++;
                        byte[] bArr2 = (byte[]) obj2;
                        int length2 = bArr2.length + i100;
                        p52.t.BJ(bArr2, bArr, i100, 0, 0, 12);
                        i100 = length2;
                    }
                }
                f88.g6.H(0, j, bArr, cjVar);
                return p51.b2.B;
            case 1:
                Map map = (Map) this.CJ;
                cj cjVar2 = (cj) this.CG;
                cb cbVar2 = (cb) this.CH;
                List list2 = (List) map.get("date");
                if (list2 != null && (str = (String) p52.b2.C3(list2)) != null) {
                    d0 d0Var = cjVar2.B1;
                    long j30 = cbVar2.CK;
                    d0Var.getClass();
                    try {
                        lVar = q03.v.B((q03.v) q03.t.B.G(str));
                    } catch (Throwable th) {
                        lVar = new p51.l(th);
                    }
                    if (!(lVar instanceof p51.l)) {
                        d0Var.K3 = Long.valueOf(((p80.n) lVar).K() - j30);
                    }
                    break;
                }
                long j60 = cbVar2.CF;
                List list3 = (List) map.get("request-id");
                String str8 = list3 != null ? (String) p52.b2.C3(list3) : null;
                bm bmVar = new bm();
                bmVar.G(str8);
                f88.g6.H(1, j60, bmVar.L(), cjVar2);
                return p51.b2.B;
            case 2:
                String str9 = (String) this.CH;
                ct ctVar = (ct) this.CG;
                h5 h5Var = (h5) this.CJ;
                if (str9 != null) {
                    ctVar.K1 = false;
                }
                if (h5Var.C) {
                    ctVar.K0 = false;
                }
                if (h5Var.F) {
                    ctVar.K2.setValue(Boolean.FALSE);
                } else {
                    cq cqVar = (cq) ctVar.CK.getValue();
                    String str10 = cqVar != null ? cqVar.C : null;
                    if (str10 == null) {
                        zEquals = true;
                        if (str9 != null) {
                            zEquals = false;
                        }
                    } else if (str9 != null) {
                        zEquals = str10.equals(str9);
                    } else {
                        zEquals = false;
                    }
                    if (zEquals) {
                        ctVar.CK.setValue(null);
                    }
                }
                return p51.b2.B;
            case 3:
                d2 d2Var = (d2) this.CH;
                d6 d6Var = (d6) this.CG;
                f15.gb gbVar = (f15.gb) this.CJ;
                long j68 = d6Var.CK + 1;
                d6Var.CK = j68;
                d2Var.F = j68;
                d6Var.CH.put(Long.valueOf(j68), d2Var);
                cj cjVar3 = (cj) d6Var.CF;
                h7 h7Var = (h7) gbVar.CF;
                cjVar3.M(new s(d2Var.F, h7Var.B, h7Var.C));
                return p51.b2.B;
            case 4:
                d6 d6Var2 = (d6) this.CH;
                cj cjVar4 = (cj) this.CG;
                p82.c cVar = (p82.c) this.CJ;
                if (d6Var2.CJ && d6Var2.B0()) {
                    String strR = m.R(cjVar4.H);
                    String strD = cVar.D();
                    bm bmVar2 = new bm();
                    bmVar2.M(2);
                    bmVar2.H(strR);
                    bmVar2.G(strD);
                    bmVar2.M(0);
                    f88.g6.H(70, 0L, bmVar2.L(), cjVar4);
                }
                return p51.b2.B;
            case 5:
                f04.ds.CZ(((dk) this.CH).CF.J(), (String) this.CG, (c89.cd) this.CJ);
                return p51.b2.B;
            case 6:
                dk dkVar = (dk) this.CH;
                String str11 = (String) this.CG;
                List list4 = (List) this.CJ;
                d54.q qVar = dkVar.CF.B7.CL;
                if (qVar != null) {
                    ((LinkedHashMap) qVar.CL).put(new k32.fv(str11), list4);
                    qVar.CN = null;
                }
                return p51.b2.B;
            case 7:
                ((dk) this.CH).CF.B8.CK.F((Integer) this.CG, (String) this.CJ, true);
                return p51.b2.B;
            case 8:
                p51.b2 b2Var = p51.b2.B;
                dk dkVar2 = (dk) this.CH;
                hr hrVar = (hr) this.CG;
                j8 j8Var = (j8) this.CJ;
                bz bzVar = dkVar2.CF.B5;
                g04.bd bdVar = g04.bd.KJ;
                cj cjVar5 = (cj) bzVar.CF;
                if (bzVar.BD() && !(hrVar instanceof hq)) {
                    cq cqVar2 = (cq) cjVar5.B2.CK.getValue();
                    if (!hrVar.equals(cqVar2 != null ? cqVar2.B : null)) {
                        bzVar.B0(bdVar);
                        throw null;
                    }
                }
                if (hrVar instanceof hq) {
                    d0 d0Var2 = cjVar5.B1;
                    hq hqVar = (hq) hrVar;
                    j7 j7VarG = hs.G(j8Var, hqVar);
                    String strF = f60.dc.F((gf) d0Var2.CG);
                    cj cjVar6 = (cj) d0Var2.CF;
                    if (strF == null) {
                        g04.bd bdVar2 = g04.bd.K5;
                        cjVar6.getClass();
                        cj.H(bdVar2);
                    } else {
                        cjVar6.B(new n(j7VarG, d0Var2, hqVar, (byte) 3));
                    }
                } else if (hrVar instanceof f88.fm) {
                    f88.fm fmVar = (f88.fm) hrVar;
                    f88.n nVar = hs.B(j8Var, fmVar).JX;
                    if (nVar == f88.n.CF && fmVar.K0.CF == hp.CG) {
                        h9.cj cjVar7 = cjVar5.B2.CK;
                        cq cqVar3 = (cq) cjVar7.getValue();
                        if (cqVar3 != null) {
                            cqVar3.D.C5(b2Var);
                        }
                        cjVar7.setValue(null);
                    }
                    if (!fmVar.K8) {
                        f88.fm fmVarBP = bzVar.BP();
                        if (fmVarBP != null && bz.BG(fmVarBP, fmVar)) {
                            String str12 = fmVar.JX;
                            String str13 = fmVar.JZ;
                            d08 d08Var = f70.r.B(fmVar, nVar).CN;
                            bm6 bm6Var3 = d08Var != null ? d08Var.CK : null;
                            if (bm6Var3 != null) {
                                bz.BM(bzVar, str12, str13, bm6Var3.B(), null, 24);
                            } else {
                                p99.d.Q("Required value was null.");
                                return null;
                            }
                        } else {
                            bzVar.B0(g04.bd.KH);
                            throw null;
                        }
                    }
                } else if (hrVar instanceof hn) {
                    hn hnVar = (hn) hrVar;
                    j6 j6VarF = hs.F(j8Var, hnVar);
                    if (!p70.q.H(bzVar.B2().get(new k32.cj(hnVar.B)), hnVar.C)) {
                        boolean z14 = j6VarF instanceof j4;
                        if (z14) {
                            List list5 = hnVar.H;
                            if (list5 == null || !list5.isEmpty()) {
                                Iterator it = list5.iterator();
                                do {
                                    if (it.hasNext()) {
                                    }
                                } while (!p70.q.H(((f88.gq) it.next()).B, ((j4) j6VarF).B));
                            }
                            bzVar.B0(g04.bd.KK);
                            throw null;
                        }
                        hn hnVar2 = bzVar.B3().K;
                        if (hnVar2 == null || !bz.BG(hnVar2, hnVar)) {
                            hnVar2 = null;
                        }
                        boolean zIsEmpty = hnVar.B7.isEmpty();
                        if (hnVar2 == null && zIsEmpty) {
                            bzVar.B0(bdVar);
                            throw null;
                        }
                        j4 j4Var = z14 ? (j4) j6VarF : null;
                        if (hnVar2 != null && j4Var != null) {
                            if (hnVar2.B38().equals(hnVar.B38())) {
                                if (!zIsEmpty) {
                                    f63.l lVarB3 = bzVar.B3();
                                    String str14 = hnVar2.B;
                                    lVarB3.getClass();
                                    f70.bl blVar = f70.bl.B;
                                    bh6 bh6Var = (bh6) lVarB3.F.get(str14);
                                    String strBB = null;
                                    if (bh6Var != null && (bl8Var = bh6Var.CL) != null) {
                                        strBB = f70.bl.BB(bl8Var);
                                    }
                                    if (!p70.q.H(strBB, hnVar.B8)) {
                                    }
                                }
                                if (hnVar2 != null) {
                                    List listB1 = bzVar.B1(hnVar2.B);
                                    arrayList = new ArrayList();
                                    for (Object obj3 : listB1) {
                                        if (hnVar.B7.contains(((hn) obj3).B40())) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    if (j4Var == null) {
                                    }
                                    str2 = hnVar2.B;
                                    str3 = hnVar2.C;
                                    f70.bl blVar2 = f70.bl.B;
                                    d08 d08Var2 = f70.bl.C(hnVar, j6VarF).CN;
                                    if (d08Var2 != null) {
                                    }
                                    if (bm6Var != null) {
                                        byte[] bArrB = bm6Var.B();
                                        str4 = hnVar.C;
                                        if (zIsEmpty) {
                                            str4 = null;
                                        }
                                        bzVar.BL(str2, str3, bArrB, str4, z8);
                                        size = arrayList.size();
                                        i = 0;
                                        while (i < size) {
                                            Object obj4 = arrayList.get(i);
                                            i++;
                                            hn hnVar3 = (hn) obj4;
                                            str5 = hnVar3.B;
                                            str6 = hnVar3.C;
                                            j6 j6VarJ = hs.J(j6VarF);
                                            f70.bl blVar3 = f70.bl.B;
                                            d08 d08Var3 = f70.bl.C(hnVar3, j6VarJ).CN;
                                            if (d08Var3 != null) {
                                            }
                                            if (bm6Var2 != null) {
                                                bz.BM(bzVar, str5, str6, bm6Var2.B(), hnVar.C, 16);
                                            } else {
                                                p99.d.Q("Required value was null.");
                                                return null;
                                            }
                                        }
                                    } else {
                                        p99.d.Q("Required value was null.");
                                        return null;
                                    }
                                }
                            }
                            bzVar.B9(hnVar);
                            f60.b1.C((gf) bzVar.CG, "hub tool approval: allow not sent, the request changed since its card was drawn", bz.BB(hnVar2.B));
                        } else if (hnVar2 != null) {
                            List listB2 = bzVar.B1(hnVar2.B);
                            arrayList = new ArrayList();
                            while (r4.hasNext()) {
                                if (hnVar.B7.contains(((hn) obj3).B40())) {
                                    arrayList.add(obj3);
                                }
                            }
                            if (j4Var == null && j4Var.C && hnVar.B41()) {
                                z8 = cjVar5.B2.V();
                            }
                            str2 = hnVar2.B;
                            str3 = hnVar2.C;
                            f70.bl blVar4 = f70.bl.B;
                            d08 d08Var4 = f70.bl.C(hnVar, j6VarF).CN;
                            bm6Var = d08Var4 != null ? d08Var4.CK : null;
                            if (bm6Var != null) {
                                byte[] bArrB2 = bm6Var.B();
                                str4 = hnVar.C;
                                if (zIsEmpty) {
                                    str4 = null;
                                }
                                bzVar.BL(str2, str3, bArrB2, str4, z8);
                                size = arrayList.size();
                                i = 0;
                                while (i < size) {
                                    Object obj5 = arrayList.get(i);
                                    i++;
                                    hn hnVar4 = (hn) obj5;
                                    str5 = hnVar4.B;
                                    str6 = hnVar4.C;
                                    j6 j6VarJ2 = hs.J(j6VarF);
                                    f70.bl blVar5 = f70.bl.B;
                                    d08 d08Var5 = f70.bl.C(hnVar4, j6VarJ2).CN;
                                    bm6Var2 = d08Var5 != null ? d08Var5.CK : null;
                                    if (bm6Var2 != null) {
                                        bz.BM(bzVar, str5, str6, bm6Var2.B(), hnVar.C, 16);
                                    } else {
                                        p99.d.Q("Required value was null.");
                                        return null;
                                    }
                                }
                            } else {
                                p99.d.Q("Required value was null.");
                                return null;
                            }
                        }
                        if (!zIsEmpty) {
                            List listS = p52.v.S(new k32.cj(hnVar.B));
                            List list6 = hnVar.B7;
                            ArrayList arrayList3 = new ArrayList(p52.b3.B5(list6, 10));
                            Iterator it2 = list6.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(new k32.cj(((f88.gp) it2.next()).B));
                            }
                            bzVar.T(p52.b2.CZ(listS, arrayList3));
                        }
                    } else {
                        bzVar.B0(bdVar);
                        throw null;
                    }
                } else {
                    if (hrVar instanceof f88.gl) {
                        f88.gl glVar = (f88.gl) hrVar;
                        Map map2 = hs.D(j8Var, glVar).B;
                        f88.gl glVar2 = bzVar.B3().M;
                        if (glVar2 != null) {
                            if (!bz.BG(glVar2, glVar)) {
                                glVar2 = null;
                            }
                            if (glVar2 != null) {
                                if (glVar2.B39()) {
                                    if (!glVar2.equals(f88.gl.B38(glVar, glVar2.L))) {
                                        bzVar.B9(glVar);
                                    } else {
                                        String str15 = glVar2.B;
                                        String str16 = glVar2.C;
                                        d08 d08Var6 = f70.b6.B(glVar2, map2).CN;
                                        bm6 bm6Var4 = d08Var6 != null ? d08Var6.CK : null;
                                        if (bm6Var4 != null) {
                                            bz.BM(bzVar, str15, str16, bm6Var4.B(), null, 24);
                                        } else {
                                            p99.d.Q("Required value was null.");
                                            return null;
                                        }
                                    }
                                } else {
                                    bzVar.B0(g04.bd.KQ);
                                    throw null;
                                }
                            }
                        }
                        bzVar.B0(g04.bd.KL);
                        throw null;
                    }
                    if (hrVar instanceof f88.g8) {
                        f88.g8 g8Var = (f88.g8) hrVar;
                        j1 j1VarC = hs.C(j8Var, g8Var);
                        hv hvVar = hv.CH;
                        hn hnVar5 = bzVar.B3().K;
                        if (hnVar5 == null || !p70.q.H(hnVar5.B, g8Var.B)) {
                            hnVar5 = null;
                        }
                        f88.g8 g8VarBQ = hnVar5 != null ? bzVar.BQ() : bzVar.Z();
                        if (g8VarBQ != null) {
                            if (!bz.BG(g8VarBQ, g8Var)) {
                                g8VarBQ = null;
                            }
                            if (g8VarBQ != null) {
                                j0 j0Var = j1VarC instanceof j0 ? (j0) j1VarC : null;
                                if (j0Var != null && !j1VarC.equals(hvVar) && !g8VarBQ.equals(f88.g8.B38(g8Var, null, g8VarBQ.K, 383))) {
                                    bzVar.B9(g8Var);
                                } else {
                                    if (j1VarC instanceof hz) {
                                        z = g8VarBQ.J instanceof f88.fn;
                                    } else if (j1VarC.equals(hx.CH)) {
                                        z = g8VarBQ.J instanceof f88.fp;
                                    } else {
                                        z = true;
                                        if (!j1VarC.equals(hvVar) && !j1VarC.equals(hw.CH)) {
                                            o80.k.X();
                                            return null;
                                        }
                                    }
                                    byte[] bArrB3 = null;
                                    if (z) {
                                        if (hnVar5 != null) {
                                            d08 d08Var7 = f70.q.L(hnVar5, g8VarBQ, j1VarC).CN;
                                            bm6 bm6Var5 = d08Var7 != null ? d08Var7.CK : null;
                                            if (bm6Var5 == null) {
                                                p99.d.Q("Required value was null.");
                                                return null;
                                            }
                                            bArrB3 = bm6Var5.B();
                                        } else if (j0Var != null) {
                                            d08 d08Var8 = f70.q.B(g8VarBQ, j0Var).CN;
                                            bm6 bm6Var6 = d08Var8 != null ? d08Var8.CK : null;
                                            if (bm6Var6 == null) {
                                                p99.d.Q("Required value was null.");
                                                return null;
                                            }
                                            bArrB3 = bm6Var6.B();
                                        }
                                    }
                                    String str17 = g8VarBQ.B;
                                    String str18 = g8VarBQ.C;
                                    if (bArrB3 == null) {
                                        bzVar.B0(g04.bd.KP);
                                        throw null;
                                    }
                                    bz.BM(bzVar, str17, str18, bArrB3, null, 24);
                                }
                            }
                        }
                        bzVar.B0(g04.bd.KM);
                        throw null;
                    }
                    if (j8Var.equals(j2.CH)) {
                        String str19 = ((f88.dh) hrVar).B;
                        ArrayList arrayListB6 = bzVar.B6();
                        if (!arrayListB6.isEmpty()) {
                            int size4 = arrayListB6.size();
                            while (i24 < size4) {
                                Object obj6 = arrayListB6.get(i24);
                                i24++;
                                if (p70.q.H(((f88.dh) obj6).B, str19)) {
                                    String strBH = bzVar.BH(str19);
                                    if (strBH == null) {
                                        strBH = "";
                                    }
                                    Set set = f70.w.B;
                                    d08 d08Var9 = p6.f.CG(str19, new bm6(false ? 1 : 0, str7, bm5.CK, null, null, 1007)).CN;
                                    bm6 bm6Var7 = d08Var9 != null ? d08Var9.CK : null;
                                    if (bm6Var7 != null) {
                                        bz.BM(bzVar, str19, strBH, bm6Var7.B(), null, 24);
                                    } else {
                                        p99.d.Q("Required value was null.");
                                        return null;
                                    }
                                }
                            }
                        }
                        bzVar.B0(g04.bd.KN);
                        throw null;
                    }
                    p99.d.B3("a connector sign-in can only be declined");
                    return null;
                }
                return b2Var;
            case 9:
                fd fdVar = (fd) this.CH;
                String str20 = (String) this.CG;
                p90.b0 b0Var = (p90.b0) this.CJ;
                p51.b2 b2Var2 = p51.b2.B;
                bd bdVarW = fdVar.W(str20);
                if (bdVarW != null) {
                    if (!bdVarW.H || bdVarW.G) {
                        bdVarW = null;
                    } else if (!ss.B8(bdVarW.B, fdVar.CK)) {
                        bdVarW = null;
                    }
                    if (bdVarW != null) {
                        String str21 = bdVarW.B;
                        p69.g gVar = (p69.g) fdVar.CL.put(new k32.d5(str21), new d79.w(fdVar, b0Var));
                        if (gVar != null) {
                            gVar.invoke(Boolean.FALSE);
                        }
                        fdVar.B1(str21);
                    } else {
                        ((cj) fdVar.CF).B(new fb(b0Var, z13));
                    }
                } else {
                    ((cj) fdVar.CF).B(new fb(b0Var, z13));
                }
                return b2Var2;
            case 10:
                g7 g7Var = (g7) this.CH;
                f60.fw fwVar = (f60.fw) this.CG;
                jx jxVar = (jx) this.CJ;
                g7Var.G = false;
                gf gfVar = g7Var.C;
                cj cjVar8 = g7Var.B;
                f3 f3Var = cjVar8.B8;
                dr drVar = f3Var.CM.D;
                if (fwVar != null && (drVar == null || !drVar.L)) {
                    z10 = g7Var.H(fwVar);
                }
                if (fwVar != null && drVar != null && drVar.F == null) {
                    if (fwVar.P) {
                        list = p52.b9.CF;
                    } else {
                        list = fwVar.B;
                    }
                    drVar.F = list;
                    Long l = fwVar.Q;
                    drVar.G = l != null ? l.longValue() : 0L;
                }
                if (z10 && drVar != null) {
                    z11 = cjVar8.M;
                }
                gfVar.C8.setValue(Boolean.valueOf(z11));
                if (gfVar.B8() && !f3Var.BB()) {
                    cjVar8.P("savedCopy", dq.CJ);
                }
                f60.fc fcVarDD = gfVar.B.DD();
                f60.fc fcVarB = null;
                if (fcVarDD != null) {
                    if (fwVar != null && z10 && !gfVar.B4()) {
                        bVar = new f60.b(fwVar.B.size(), fwVar.K);
                    } else {
                        bVar = f60.b.D;
                    }
                    fcVarB = f60.fc.B(fcVarDD, null, bVar, null, 11);
                }
                gfVar.C6(fcVarB);
                f3Var.CL.D(jxVar);
                f3Var.JX = true;
                return p51.b2.B;
            case 11:
                e98.bn bnVar = (e98.bn) this.CH;
                p90.c7 c7Var = (p90.c7) this.CG;
                p69.b bVar2 = (p69.b) this.CJ;
                if (((p90.cx) bnVar.CH) == c7Var) {
                    bVar2.invoke();
                }
                return p51.b2.B;
            case 12:
                l4.c cVar2 = (l4.c) this.CH;
                k56.h5 h5Var2 = (k56.h5) this.CG;
                g00.z zVar = (g00.z) this.CJ;
                boolean z15 = false;
                if (cVar2.B() == 2 && ((h5Var2 == null || !h5Var2.D()) && !zVar.Z)) {
                    z15 = true;
                }
                return Boolean.valueOf(z15);
            case 13:
                ((p69.j) this.CH).invoke(((p69.b) this.CG).invoke(), (String) ((g02.h) ((h9.c6) this.CJ).getValue()).F.CG);
                return p51.b2.B;
            case 14:
                g06.j jVar = (g06.j) this.CH;
                h9.dq dqVar = (h9.dq) this.CG;
                l44.b bVar3 = (l44.b) this.CJ;
                p69.b bVar4 = jVar.C;
                if (bVar4 == null || !((Boolean) bVar4.invoke()).booleanValue()) {
                    fFloatValue = ((Number) dqVar.getValue()).floatValue();
                } else {
                    fFloatValue = 1.0f;
                    if (k30.b.Z(bVar3)) {
                        fFloatValue = 0.0f;
                    }
                }
                return Float.valueOf(fFloatValue);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return (Boolean) ((p69.g) this.CH).invoke(new g25.c((String) this.CG, (g79.c) this.CJ, b));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g25.c7 c7Var2 = (g25.c7) this.CH;
                String strC2 = (String) this.CG;
                q09.d dVar = (q09.d) this.CJ;
                HashMap map3 = g25.c7.CN;
                q41.bf bfVarD = c7Var2.D(false);
                q41.bf bfVarB = null;
                if (bfVarD != null) {
                    if (g25.c7.C()) {
                        strC2 = p79.b5.C2(strC2, ':', (char) 42889);
                    }
                    bfVarB = g25.bl.B(bfVarD, strC2.concat(".json"));
                }
                if (bfVarB != null) {
                    return c7Var2.J(bfVarB, dVar);
                }
                return null;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g34.g gVar2 = (g34.g) this.CH;
                g62.c cVar3 = (g62.c) this.CG;
                g48.k kVar = (g48.k) this.CJ;
                Runtime runtime = Runtime.getRuntime();
                return new g34.h((int) ((runtime.totalMemory() - runtime.freeMemory()) / SentryOptions.MAX_EVENT_SIZE_BYTES), (int) (((g34.c) gVar2).F / SentryOptions.MAX_EVENT_SIZE_BYTES), cVar3.B() - kVar.B);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((NotificationManager) this.CH).notify(((g42.c3) this.CG).B, (Notification) this.CJ);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g67.h hVar = (g67.h) this.CH;
                Set set2 = (Set) this.CG;
                g67.d dVar2 = (g67.d) this.CJ;
                ArrayList arrayList4 = hVar.J;
                ArrayList arrayList5 = new ArrayList();
                int size5 = arrayList4.size();
                int i102 = 0;
                while (i102 < size5) {
                    Object obj7 = arrayList4.get(i102);
                    i102++;
                    Set set3 = ((g67.d) obj7).B;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        Iterator it3 = set3.iterator();
                        while (it3.hasNext()) {
                            if (set2.contains(it3.next())) {
                                arrayList5.add(obj7);
                            }
                            break;
                        }
                    }
                }
                arrayList4.add(dVar2);
                return arrayList5;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g67.bn bnVar2 = (g67.bn) this.CH;
                g67.bj bjVar = (g67.bj) this.CG;
                g67.bm bmVar3 = (g67.bm) this.CJ;
                if (bnVar2.K() == bjVar) {
                    z12 = bjVar.B() == bmVar3;
                }
                return Boolean.valueOf(z12);
            case 21:
                c9 c9Var = (c9) this.CH;
                g67.bn bnVar3 = (g67.bn) this.CG;
                g67.bj bjVar2 = (g67.bj) this.CJ;
                if (((Boolean) c9Var.invoke()).booleanValue()) {
                    bnVar3.M(null);
                    bjVar2.B.F.invoke();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g67.bn bnVar4 = (g67.bn) this.CH;
                g67.bl blVar6 = (g67.bl) this.CG;
                c68.b2 b2Var3 = (c68.b2) this.CJ;
                if (bnVar4.D == blVar6) {
                    bnVar4.D = null;
                    b2Var3.invoke();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                k61.cc ccVar = (k61.cc) this.CH;
                l4.c cVar4 = (l4.c) this.CG;
                g82.b2 b2Var4 = (g82.b2) this.CJ;
                if (!ccVar.BD() && cVar4.B() != 2) {
                    b2Var4.G.setValue(g82.b0.CG);
                } else {
                    b2Var4.D.D(k51.c1.CF);
                }
                return p51.b2.B;
            case 24:
                k67.d4 d4Var = (k67.d4) this.CH;
                m4.dt dtVar = (m4.dt) this.CG;
                p69.b bVar5 = (p69.b) this.CJ;
                boolean z16 = false;
                if (((h9.cf) d4Var.C.CG).N() <= 0 && ((h9.cf) d4Var.F.CG).N() <= 0 && dtVar.C() && (bVar5 == null || !((Boolean) bVar5.invoke()).booleanValue())) {
                    z16 = true;
                }
                return Boolean.valueOf(z16);
            case 25:
                return Float.valueOf(((e6.b8) this.CH).P() ? ((List) this.CG).size() : ((Number) ((kt) this.CJ).invoke()).floatValue());
            case 26:
                h9.c6 c6Var = (h9.c6) this.CH;
                String str22 = (String) this.CG;
                h9.c6 c6Var2 = (h9.c6) this.CJ;
                if (((String) c6Var2.getValue()) == null && ((Boolean) c6Var.getValue()).booleanValue()) {
                    c6Var2.setValue(str22);
                }
                return p51.b2.B;
            case 27:
                p69.b bVar6 = (p69.b) this.CH;
                g95.b bVar7 = (g95.b) this.CG;
                p69.b bVar8 = (p69.b) this.CJ;
                bVar6.invoke();
                if (bVar7.G) {
                    bVar8.invoke();
                }
                return p51.b2.B;
            case 28:
                h0.h hVar2 = (h0.h) this.CH;
                o6.d dVar3 = (o6.d) this.CG;
                h9.c6 c6Var3 = (h9.c6) this.CJ;
                long jB4 = lw.B4(hVar2);
                return Boolean.valueOf(((k2.f) c6Var3.getValue()).B((((long) Float.floatToRawIntBits(dVar3.D9(o6.j.B(jB4)))) << 32) | (((long) Float.floatToRawIntBits(dVar3.D9(o6.j.C(jB4)))) & 4294967295L)));
            default:
                h01.x xVar = (h01.x) this.CH;
                h9.c6 c6Var4 = (h9.c6) this.CG;
                h9.c6 c6Var5 = (h9.c6) this.CJ;
                xVar.B = null;
                c6Var5.setValue(new h01.bx(p52.b2.DZ((List) c6Var4.getValue())));
                return p51.b2.B;
        }
    }
}
