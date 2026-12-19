package f75;

import b08.c1;
import c61.c68;
import c72.bf;
import com.anthropic.claude.networking.sse.SseStreamException;
import d54.dz;
import d54.ss;
import d98.fq;
import d98.jj;
import f04.dp;
import f04.fh;
import f14.c4;
import f36.b74;
import f36.k6;
import f60.b5;
import f60.d4;
import f60.db;
import f60.dc;
import f60.dj;
import f60.dk;
import f60.fr;
import f60.fv;
import f60.gz;
import f60.hc;
import f60.hf;
import f60.jk;
import f60.jl;
import f76.br;
import f76.bs;
import f76.bt;
import f84.b6;
import f84.bh;
import f84.cq;
import f84.cz;
import f84.d1;
import f84.d2;
import f84.d6;
import f84.dl;
import f88.bc_;
import f88.cv;
import f88.cw;
import f88.dx;
import f88.k3;
import f88.kc;
import f88.kp;
import f88.kq;
import f88.kt;
import f88.kv;
import f88.kw;
import f88.lw;
import f88.tp;
import f92.bb;
import f92.bx;
import f92.bz;
import f92.ct;
import f92.f3;
import f92.gm;
import f92.h7;
import g04.b3;
import g04.b8;
import h9.cj;
import j10.c0;
import j10.c7;
import j18.bj9;
import j18.bk4;
import j18.ds2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import k32.d5;
import k32.f5;
import p52.bm;
import p70.b7;
import p90.bd;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ f(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0346  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:231:0x054f  */
    /* JADX WARN: Code duplicated, block: B:284:0x0686  */
    /* JADX WARN: Code duplicated, block: B:300:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:303:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:342:0x07ba  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        Object objPrevious;
        bs bsVar;
        c68 c68Var;
        boolean z;
        boolean z8;
        Long lH;
        boolean zEquals;
        int i;
        boolean zEquals2;
        k3 k3Var;
        Throwable iOException;
        boolean z10 = false;
        boolean z11 = false;
        switch (this.CF) {
            case 0:
                ((bf) this.CG).C(((Throwable) obj) == null ? f07.l.C3((dj) ((bd) this.CH).W()) : c72.bs.CH);
                return p51.b2.B;
            case 1:
                HashMap map = (HashMap) this.CG;
                List list = (List) this.CH;
                c68 c68Var2 = (c68) obj;
                String str = c68Var2.CK;
                if (map.containsKey(str)) {
                    return (String) map.get(str);
                }
                bs bsVar2 = new bs(c68Var2, f70.j.S(c68Var2));
                ListIterator listIterator = list.listIterator(list.size());
                do {
                    objPrevious = null;
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                    }
                    bsVar = (bs) objPrevious;
                    if (bsVar == null && (c68Var = bsVar.B) != null) {
                        return c68Var.CK;
                    }
                } while (p55.c.F((bs) objPrevious, bsVar2, bt.CJ.CF) >= 0);
                bsVar = (bs) objPrevious;
                return bsVar == null ? null : null;
            case 2:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.CG;
                br brVar = (br) this.CH;
                c68 c68Var3 = (c68) obj;
                String str2 = (String) linkedHashMap.get(c68Var3.CK);
                return str2 == null ? (String) brVar.invoke(c68Var3) : str2;
            case 3:
                f78.bf bfVar = (f78.bf) this.CG;
                String str3 = (String) this.CH;
                i22.m mVar = (i22.m) obj;
                if (bfVar != null) {
                    mVar.J(bfVar.B);
                }
                mVar.H("x-organization-uuid", str3);
                mVar.P = true;
                return p51.b2.B;
            case 4:
                f80.n nVar = (f80.n) obj;
                return ss.B7(nVar.JX, (HashSet) this.CG) ? "" : (String) ((k6) this.CH).invoke(nVar);
            case 5:
                HashMap map2 = (HashMap) this.CG;
                f fVar = (f) this.CH;
                f80.n nVar2 = (f80.n) obj;
                d5 d5Var = new d5(nVar2.JX);
                Object obj2 = map2.get(d5Var);
                Object obj3 = obj2;
                if (obj2 == null) {
                    String strJ = f80.l.J((String) fVar.invoke(nVar2));
                    map2.put(d5Var, strJ);
                    obj3 = strJ;
                }
                return (String) obj3;
            case 6:
                HashMap map3 = (HashMap) this.CG;
                HashSet hashSet = (HashSet) this.CH;
                String str4 = ((f80.n) obj).JX;
                if (map3.containsKey(new d5(str4))) {
                    z = ss.B7(str4, hashSet);
                }
                return Boolean.valueOf(z);
            case 7:
                c1 c1Var = (c1) this.CG;
                f84.h hVar = (f84.h) this.CH;
                g04.bf bfVar2 = (g04.bf) obj;
                bfVar2.B();
                dl dlVar = (dl) bfVar2.C;
                int iOrdinal = hVar.ordinal();
                if (iOrdinal == 0) {
                    c1Var.F = true;
                    c1Var.S(dlVar, c1Var.G());
                } else if (iOrdinal != 1) {
                    bfVar2.B();
                    c1Var.F = false;
                    c1Var.G = dlVar.FQ();
                    f84.br brVarG = c1Var.G();
                    if (dlVar.FH() && brVarG != null) {
                        c1Var.S(dlVar, f84.br.B38(brVarG, Math.min(brVarG.B, 2), false, 2));
                        if (dlVar.B.CP() instanceof fr) {
                            bfVar2.D(new d1(2, false, null));
                            com.anthropic.claude.conversation.channel.f.CL(bfVar2);
                            com.anthropic.claude.conversation.channel.f.D7(bfVar2);
                        }
                    }
                    c1.N(bfVar2);
                } else if (c1Var.F) {
                    c1Var.G = dlVar.FQ();
                    c1Var.M(bfVar2);
                }
                return p51.b2.B;
            case 8:
                c4 c4Var = (c4) this.CG;
                b7 b7Var = (b7) this.CH;
                Throwable th = (Throwable) obj;
                Integer numC = b6.C(th);
                if (c4Var != null) {
                    c4Var.C(th, numC != null);
                }
                if (numC != null) {
                    b7Var.CF = numC;
                    g31.j jVar = g31.j.CG;
                    c48.m mVar2 = g31.l.B;
                    if (mVar2 != null && mVar2.H(jVar)) {
                        mVar2.J(jVar, "ChannelThreads", "The channel refused the stream with HTTP " + numC + ". Not retrying until the stream is opened again.");
                    }
                }
                return Boolean.valueOf(numC != null);
            case 9:
                cz czVar = (cz) this.CG;
                d27.d dVar = (d27.d) this.CH;
                g04.bf bfVar3 = (g04.bf) obj;
                p51.b2 b2Var = p51.b2.B;
                bfVar3.B();
                dl dlVar2 = (dl) bfVar3.C;
                d2 d2Var = (d2) czVar;
                long j = d2Var.CF.C;
                bh bhVar = (bh) dlVar2.BF.getValue();
                if (bhVar == null || bhVar.B != j) {
                    bhVar = null;
                }
                if (bhVar == null || bhVar.D.contains(new f5(d2Var.CF.B))) {
                    if (bhVar != null) {
                        dlVar2.G5(null);
                    }
                    kv kvVarG = dc.G(dlVar2);
                    if (kvVarG != null) {
                        z8 = kvVarG.D == j;
                    }
                    if (z8) {
                        if (z8) {
                            b8.BH(dlVar2, kp.CH, j);
                        }
                        b8.BQ(dlVar2, j);
                        if (dVar != null) {
                            bfVar3.D(new cq(new dk(dVar)));
                        }
                    } else {
                        Collection<tp> collectionValues = dlVar2.B.BC().values();
                        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                            for (tp tpVar : collectionValues) {
                                if (!tpVar.J() && (lH = tpVar.H()) != null && lH.longValue() == j) {
                                    if (z8) {
                                        b8.BH(dlVar2, kp.CH, j);
                                    }
                                    b8.BQ(dlVar2, j);
                                    if (dVar != null) {
                                        bfVar3.D(new cq(new dk(dVar)));
                                    }
                                }
                            }
                        }
                    }
                }
                return b2Var;
            case 10:
                com.anthropic.claude.conversation.channel.f fVar2 = (com.anthropic.claude.conversation.channel.f) this.CG;
                hc hcVar = (hc) this.CH;
                jk jkVar = hcVar.K7;
                g04.bf bfVar4 = (g04.bf) obj;
                bfVar4.B();
                dl dlVar3 = (dl) bfVar4.C;
                com.anthropic.claude.conversation.channel.f.B8(bfVar4);
                p83.j<kw> jVarC9 = dlVar3.B.C9();
                if (jVarC9 == null || !jVarC9.isEmpty()) {
                    for (kw kwVar : jVarC9) {
                        if (kwVar instanceof kt) {
                            kt ktVar = (kt) kwVar;
                            if (ktVar.KB.XP()) {
                                String strF = ktVar.F();
                                if ((strF != null ? strF.equals(hcVar.K0) : false) || p70.q.H(ktVar.CG.B, hcVar.JZ)) {
                                    bfVar4.C(g04.bd.CJ);
                                    throw null;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                g04.f fVar3 = dlVar3.B;
                f84.t tVar = (f84.t) dlVar3.BD.getValue();
                if (tVar != null) {
                    String str5 = tVar.G;
                    if (str5 != null) {
                        String str6 = jkVar != null ? jkVar.B : null;
                        if (str6 != null ? str5.equals(str6) : false) {
                            fVar2.CQ(bfVar4);
                        }
                    } else {
                        fVar2.CQ(bfVar4);
                    }
                }
                k26.s qVar = jkVar != null ? new k26.q(jkVar.B) : k26.r.INSTANCE;
                bh bhVar2 = (bh) dlVar3.BF.getValue();
                if (bhVar2 != null) {
                    if (!p70.q.H(bhVar2.C, qVar)) {
                        p83.n nVar3 = bhVar2.D;
                        String strFL = dlVar3.FL();
                        if (!p52.b2.BQ(nVar3, strFL != null ? new f5(strFL) : null) || !com.anthropic.claude.conversation.channel.f.D4(dlVar3, qVar)) {
                            bhVar2 = null;
                        }
                    }
                    if (bhVar2 != null) {
                        dlVar3.G5(null);
                        kv kvVarG2 = dc.G(dlVar3);
                        if (kvVarG2 != null && kvVarG2.D == bhVar2.B) {
                            b8.J(dlVar3);
                        }
                    }
                }
                hf hfVar = f89.p.P(dlVar3, hcVar, g04.b0.CG).B;
                hc hcVar2 = hfVar instanceof hc ? (hc) hfVar : null;
                if (hcVar2 != null) {
                    hcVar = hcVar2;
                }
                c1 c1Var2 = fVar2.K9;
                boolean z12 = true;
                if ((c1Var2 == null || !c1Var2.J()) && !com.anthropic.claude.conversation.channel.f.S(dlVar3)) {
                    jk jkVar2 = hcVar.K7;
                    String str7 = jkVar2 != null ? jkVar2.B : null;
                    ArrayList arrayListC4 = fh.C4(dlVar3);
                    if (arrayListC4.isEmpty()) {
                        z12 = false;
                    } else {
                        int size = arrayListC4.size();
                        int i24 = 0;
                        while (true) {
                            if (i24 < size) {
                                Object obj4 = arrayListC4.get(i24);
                                i24++;
                                kt ktVar2 = (kt) obj4;
                                String strB8 = fh.B8(ktVar2);
                                if (strB8 == null) {
                                    zEquals = true;
                                    if (str7 != null) {
                                        zEquals = false;
                                    }
                                } else if (str7 != null) {
                                    zEquals = strB8.equals(str7);
                                } else {
                                    zEquals = false;
                                }
                                if (!zEquals || (!fh.BH(ktVar2) && !fh.BJ(dlVar3, ktVar2))) {
                                }
                            } else {
                                z12 = false;
                            }
                        }
                    }
                }
                bfVar4.B();
                f89.p.B7(dlVar3, hcVar, bfVar4.F, z12, 4);
                com.anthropic.claude.conversation.channel.f.CX(dlVar3);
                if (dlVar3.FH()) {
                    fv fvVarCP = fVar3.CP();
                    fr frVar = fvVarCP instanceof fr ? (fr) fvVarCP : null;
                    if ((frVar != null ? frVar.CF : null) == f60.x.CH) {
                        com.anthropic.claude.conversation.channel.f.CL(bfVar4);
                    }
                }
                String str8 = hcVar.K0;
                String str9 = hcVar.JZ;
                String str10 = hcVar.K2;
                jk jkVar3 = hcVar.K7;
                List list2 = hcVar.K3;
                List list3 = hcVar.K4;
                fVar2.K8.getClass();
                d6 d6Var = new d6(str8, str9, str10, jkVar3, list2, list3, hcVar.K0);
                if (z12) {
                    dlVar3.BR.setValue(dlVar3.FG().BB(new d5(str9), d6Var));
                    p84.f fVarBuilder = fVar3.C9().builder();
                    ListIterator listIterator2 = fVarBuilder.listIterator(fVarBuilder.B());
                    while (true) {
                        i5.b bVar = (i5.b) listIterator2;
                        if (bVar.hasPrevious()) {
                            kw kwVar2 = (kw) ((p84.h) listIterator2).previous();
                            if (kwVar2 instanceof kt) {
                                kt ktVar3 = (kt) kwVar2;
                                if (p70.q.H(ktVar3.KB, lw.CH) && p70.q.H(ktVar3.CG.B, str9)) {
                                    i = bVar.CG;
                                }
                            }
                        } else {
                            i = -1;
                        }
                    }
                    Object obj5 = fVarBuilder.get(i);
                    obj5.getClass();
                    fVarBuilder.set(i, kt.B((kt) obj5, null, null, null, false, null, null, false, null, null, true, false, false, false, false, null, 4177919));
                    dlVar3.BZ(fVarBuilder.G());
                } else {
                    bfVar4.D(d6Var);
                }
                return p51.b2.B;
            case 11:
                k26.s sVar = (k26.s) this.CG;
                com.anthropic.claude.conversation.channel.f fVar4 = (com.anthropic.claude.conversation.channel.f) this.CH;
                g04.bf bfVar5 = (g04.bf) obj;
                cv cvVar = cv.CH;
                b3 b3Var = bfVar5.F;
                bfVar5.B();
                dl dlVar4 = (dl) bfVar5.C;
                if (q33.k.BZ(dlVar4, sVar) instanceof f87.h) {
                    bfVar5.C(g04.bd.CM);
                    throw null;
                }
                List listC8 = fh.C8(dlVar4, sVar);
                kt ktVarC3 = fh.C3(dlVar4, fh.B9(sVar));
                k3 k3Var2 = ktVarC3 != null ? ktVarC3.CF : null;
                String str11 = ktVarC3 != null ? ktVarC3.CH : null;
                if (k3Var2 == null && listC8.isEmpty() && str11 == null) {
                    bfVar5.C(g04.bd.CL);
                    throw null;
                }
                fVar4.CQ(bfVar5);
                dlVar4.G5(null);
                bfVar5.B();
                String str12 = null;
                if (ktVarC3 != null && (k3Var = ktVarC3.CG) != null) {
                    str12 = k3Var.B;
                }
                b8.F(dlVar4, b3Var, str12, ktVarC3 == null, null, 0L, false, sVar, 56);
                if (ktVarC3 != null && k3Var2 != null) {
                    com.anthropic.claude.conversation.channel.f.C2(bfVar5, new d4(k3Var2.B, (com.anthropic.claude.api.errors.b) null, (cw) cvVar, (f60.d6) null, true, false, false, false, 470));
                    String strB9 = fh.B8(ktVarC3);
                    bfVar5.B();
                    ArrayList arrayListC5 = fh.C4(dlVar4);
                    ArrayList arrayList = new ArrayList();
                    int size2 = arrayListC5.size();
                    int i39 = 0;
                    while (i39 < size2) {
                        Object obj6 = arrayListC5.get(i39);
                        i39++;
                        kt ktVar4 = (kt) obj6;
                        if (fh.BJ(dlVar4, ktVar4)) {
                            String strB10 = fh.B8(ktVar4);
                            if (strB10 == null) {
                                zEquals2 = true;
                                if (strB9 != null) {
                                    zEquals2 = false;
                                }
                            } else if (strB9 != null) {
                                zEquals2 = strB10.equals(strB9);
                            } else {
                                zEquals2 = false;
                            }
                            if (zEquals2) {
                                arrayList.add(obj6);
                            }
                        }
                    }
                    Iterator itF = dz.F(arrayList);
                    while (true) {
                        ListIterator listIterator3 = ((bm) itF).CG;
                        if (listIterator3.hasPrevious()) {
                            kt ktVar5 = (kt) listIterator3.previous();
                            dlVar4.BR.setValue(dlVar4.FG().B5(new d5(ktVar5.CG.B)));
                            k3 k3Var3 = ktVar5.CF;
                            String str13 = null;
                            if (k3Var3 != null) {
                                str13 = k3Var3.B;
                            }
                            com.anthropic.claude.conversation.channel.f.C2(bfVar5, new d4(str13, (com.anthropic.claude.api.errors.b) null, (cw) cvVar, (f60.d6) null, false, false, false, false, 470));
                        } else {
                            kv kvVarG3 = dc.G(dlVar4);
                            if (kvVarG3 != null) {
                                b8.BH(dlVar4, kq.CH, kvVarG3.D);
                                b8.J(dlVar4);
                            }
                        }
                    }
                } else if (!listC8.isEmpty()) {
                    bfVar5.B();
                    dlVar4.G5(new bh(b3Var.B, sVar, p83.b.L(listC8)));
                    Iterator it = listC8.iterator();
                    while (it.hasNext()) {
                        String str14 = ((f5) it.next()).B;
                        bfVar5.B();
                        com.anthropic.claude.conversation.channel.b bVar2 = new com.anthropic.claude.conversation.channel.b(str14, b3Var.B);
                        dlVar4.BC.setValue(dlVar4.FW().BB(bVar2, Boolean.FALSE));
                        bfVar5.D(new d2(bVar2));
                    }
                } else if (ktVarC3 != null && str11 != null) {
                    String str15 = ktVarC3.CG.B;
                    bfVar5.B();
                    long j30 = b3Var.B;
                    String strB11 = fh.B9(sVar);
                    d5 d5Var2 = strB11 != null ? new d5(strB11) : null;
                    if (com.anthropic.claude.conversation.channel.f.D4(dlVar4, sVar)) {
                        d5Var2 = null;
                    }
                    f84.t tVar2 = new f84.t(str11, str15, j30, sVar, d5Var2 != null ? d5Var2.B : null);
                    bfVar5.D(new f84.d4(tVar2));
                    dlVar4.BD.setValue(tVar2);
                }
                return p51.b2.B;
            case 12:
                ((p69.j) this.CG).invoke((g04.bf) obj, (Throwable) this.CH);
                return p51.b2.B;
            case 13:
                f78.b7 b7Var2 = (f78.b7) this.CG;
                p69.g gVar = (p69.g) this.CH;
                g04.bf bfVar6 = (g04.bf) obj;
                bfVar6.B();
                b7Var2.invoke(bfVar6.C);
                gVar.invoke(bfVar6);
                return p51.b2.B;
            case 14:
                f84.dj djVar = (f84.dj) this.CG;
                p69.g gVar2 = (p69.g) this.CH;
                g04.bf bfVar7 = (g04.bf) obj;
                bfVar7.B();
                db dbVar = bfVar7.C;
                if (((p83.n) ((dl) dbVar).BQ.getValue()).contains(djVar)) {
                    bfVar7.B();
                    gVar2.invoke(dbVar);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                b7 b7Var3 = (b7) this.CG;
                com.anthropic.claude.conversation.channel.f fVar5 = (com.anthropic.claude.conversation.channel.f) this.CH;
                c7 c7Var = (c7) obj;
                f84.b0 b0Var = (f84.b0) b7Var3.CF;
                if (!(c7Var instanceof c0) || ((c0) c7Var).B.C == null) {
                    fVar5.KF.C(new f61.h(fVar5, c7Var, b0Var, (byte) 28));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                com.anthropic.claude.conversation.channel.f fVar6 = (com.anthropic.claude.conversation.channel.f) this.CG;
                bj9 bj9Var = (bj9) this.CH;
                g04.bf bfVar8 = (g04.bf) obj;
                b5 b5Var = com.anthropic.claude.conversation.channel.f.KQ;
                bfVar8.B();
                dl dlVar5 = (dl) bfVar8.C;
                if (!dlVar5.FZ().B(bj9Var.JZ)) {
                    bfVar8.B();
                    bj9 bj9Var2 = (bj9) fq.H(dlVar5.FR(), bj9Var.JX);
                    if (bj9Var2 != null) {
                        fVar6.F2(bfVar8, p52.v.S(bk4.V(bj9Var, bj9Var2)), false);
                    } else {
                        bfVar8.B();
                        if (!com.anthropic.claude.conversation.channel.f.BH(dlVar5, bj9Var)) {
                            fVar6.F3(bfVar8, bj9Var);
                        }
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                f84.b1 b1Var = (f84.b1) this.CG;
                f84.b0 b0Var2 = (f84.b0) this.CH;
                g04.bf bfVar9 = (g04.bf) obj;
                bfVar9.B();
                dl dlVar6 = (dl) bfVar9.C;
                b1Var.getClass();
                if (dlVar6.FP() == b0Var2) {
                    dlVar6.C2.setValue(null);
                    b1Var.M(dlVar6, b0Var2);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((ArrayList) ((dl) this.CG).J.G).remove(new ds2((String) this.CH));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Integer.valueOf(p55.c.F(((kc) obj).B(), (bc_) this.CH, ((p55.b) this.CG).CF));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                Map map4 = (Map) this.CG;
                f91.b1 b1Var2 = (f91.b1) this.CH;
                f91.b6 b6Var = (f91.b6) map4.get((String) obj);
                if (b6Var == null || b1Var2.G.contains(b6Var)) {
                    return null;
                }
                return b6Var;
            case 21:
                ((cj) this.CG).setValue(((p69.g) this.CH).invoke((f91.g) obj));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                jj jjVar = (jj) this.CG;
                b14.k kVar = (b14.k) this.CH;
                jl jlVar = (jl) jjVar.invoke();
                return new f92.b3(kVar, jlVar, gz.T(((db) obj).BL(), jlVar, false), ((f92.cj) kVar.CH).B4.T(jlVar, true));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                bb bbVar = (bb) this.CG;
                f92.dl dlVar7 = (f92.dl) obj;
                bbVar.C.BS(new f(dlVar7, (String) this.CH, (byte) 26));
                if (dlVar7 != null) {
                    bbVar.B.C(new dk(dlVar7.C()));
                }
                return p51.b2.B;
            case 24:
                bb bbVar2 = (bb) this.CG;
                h7 h7Var = (h7) this.CH;
                f92.cj cjVar = bbVar2.B;
                f fVar7 = new f(bbVar2, (p90.z) obj, (byte) 25);
                if (cjVar.J().B8()) {
                    cjVar.L(new b74(fVar7, (byte) 7));
                } else {
                    cjVar.M(new f92.s(cjVar.Q(fVar7), 12, h7Var.C));
                }
                return p51.b2.B;
            case 25:
                ((bb) this.CG).B.B(new f92.b5((p90.z) this.CH, (f92.dl) obj, z11 ? 1 : 0));
                return p51.b2.B;
            case 26:
                f92.dl dlVar8 = (f92.dl) this.CG;
                String str16 = (String) this.CH;
                dx dxVar = (dx) obj;
                return dlVar8 == null ? dp.C9(dxVar, str16) : dp.CD(dxVar, str16, false);
            case 27:
                bx bxVar = (bx) this.CG;
                ct ctVar = ((f92.cj) ((bz) this.CH).CF).B2;
                f78.bm bmVar = ctVar.JX;
                ctVar.JX = null;
                bxVar.G = new p51.k((f92.dl) obj, bmVar);
                return p51.b2.B;
            case 28:
                f92.dk dkVar = (f92.dk) this.CG;
                String str17 = (String) this.CH;
                gm gmVar = dkVar.CF.B0;
                gmVar.K7 = true;
                try {
                    f92.cj cjVar2 = (f92.cj) gmVar.CF;
                    f92.bm bmVar2 = new f92.bm();
                    bmVar2.H(str17);
                    cjVar2.M(new f92.s(19L, 120, bmVar2.L()));
                    return p51.b2.B;
                } finally {
                    gmVar.K7 = false;
                }
            default:
                f3 f3Var = (f3) this.CG;
                f92.dl dlVar9 = (f92.dl) this.CH;
                c4 c4Var2 = (c4) obj;
                f3Var.getClass();
                if (dlVar9 != null) {
                    Throwable th2 = dlVar9.P;
                    iOException = new SseStreamException(th2 != null ? f70.v.BR(th2) : dlVar9.C());
                } else {
                    iOException = new IOException("the stream ended before its first event");
                }
                c4Var2.C(iOException, false);
                return p51.b2.B;
        }
    }
}
