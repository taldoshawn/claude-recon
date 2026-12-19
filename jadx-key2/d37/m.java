package d37;

import android.net.Uri;
import c70.pk;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.router.model.Destination;
import d54.b33;
import d54.b34;
import d54.b54;
import d54.b83;
import d54.bc5;
import d54.bh4;
import d54.bj0;
import d54.bj1;
import d54.r4;
import d54.ss;
import d54.xg;
import d54.zd;
import d98.b64;
import d98.b73;
import d98.bb2;
import d98.c02;
import d98.c10;
import d98.mm;
import d98.qh;
import d98.sq;
import d98.x9;
import e32.l7;
import e32.nd;
import e32.p2;
import e32.rr;
import j18.d15;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    public /* synthetic */ m(f04.cp cpVar, p51.k kVar, p70.b2 b2Var, h9.c6 c6Var, h9.c6 c6Var2) {
        this.CF = (byte) 28;
        this.CG = cpVar;
        this.CJ = kVar;
        this.CH = b2Var;
        this.CK = c6Var;
        this.CL = c6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x003f  */
    private final Object B() {
        boolean z;
        f04.cp cpVar = (f04.cp) this.CG;
        p51.k kVar = (p51.k) this.CJ;
        p70.b2 b2Var = (p70.b2) this.CH;
        h9.c6 c6Var = (h9.c6) this.CK;
        h9.c6 c6Var2 = (h9.c6) this.CL;
        if (((Boolean) ((p69.g) c6Var.getValue()).invoke(cpVar.C())).booleanValue() && p70.q.H(((p69.b) c6Var2.getValue()).invoke(), kVar)) {
            z = b2Var.CF;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0243  */
    /* JADX WARN: Code duplicated, block: B:113:0x0289  */
    /* JADX WARN: Code duplicated, block: B:142:0x035e  */
    /* JADX WARN: Code duplicated, block: B:235:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:262:0x0686  */
    /* JADX WARN: Code duplicated, block: B:315:0x0786  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:426:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:429:0x0a80  */
    /* JADX WARN: Code duplicated, block: B:433:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:449:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:458:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:501:0x0a8f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0212  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        ListIterator listIterator;
        Object objPrevious;
        l04.bb bbVar;
        boolean z8;
        Object next;
        l04.bb bbVarM;
        String str;
        String str2;
        String str3;
        boolean z10;
        boolean z11;
        h70.b2 b2VarV9;
        h70.b2 b2VarV10;
        boolean z12;
        boolean z13;
        int iIntValue;
        Integer numXN;
        boolean zEquals;
        int i = 0;
        byte b = 8;
        byte b44 = 0;
        switch (this.CF) {
            case 0:
                r rVar = (r) this.CG;
                b7.b0 b0Var = (b7.b0) this.CH;
                p51.k kVar = (p51.k) this.CJ;
                g21.k kVar2 = ((n) this.CK).B;
                g21.n nVar = (g21.n) this.CL;
                return Boolean.valueOf((((Boolean) rVar.invoke()).booleanValue() || !b0Var.invoke().equals(kVar)) ? g21.p.N(kVar2, nVar) : g21.p.C(kVar2, nVar));
            case 1:
                g33.n nVar2 = (g33.n) this.CG;
                g56.b9 b9Var = (g56.b9) this.CH;
                g66.bg bgVar = (g66.bg) this.CJ;
                String str4 = bgVar.D;
                g67.w wVar = (g67.w) this.CK;
                c68.b1 b1Var = (c68.b1) this.CL;
                if (!nVar2.C() && i3.b.B3(b9Var, str4, wVar)) {
                    z = c68.m.B(b1Var, str4, bgVar.F);
                }
                return Boolean.valueOf(z);
            case 2:
                h9.dq dqVar = (h9.dq) this.CG;
                p70.b7 b7Var = (p70.b7) this.CH;
                p70.b2 b2Var = (p70.b2) this.CJ;
                b00.j jVar = (b00.j) this.CK;
                Destination destination = (Destination) this.CL;
                l04.cp cpVar = (l04.cp) dqVar.getValue();
                if (b7Var.CF == null && (bbVarM = cpVar.M()) != null) {
                    if (!p70.q.H(bbVarM.C, destination)) {
                        bbVarM = null;
                    }
                    if (bbVarM != null) {
                        b7Var.CF = new l04.bf(bbVarM.B);
                    }
                }
                l04.fq fqVarG = cpVar.G();
                List list = fqVarG != null ? fqVarG.H : null;
                if (list == null) {
                    list = p52.b9.CF;
                }
                l04.bf bfVar = (l04.bf) b7Var.CF;
                if (bfVar != null) {
                    int i24 = bfVar.CF;
                    Iterator it = list.iterator();
                    do {
                        next = null;
                        if (it.hasNext()) {
                            next = it.next();
                        }
                        bbVar = (l04.bb) next;
                        if (bbVar == null) {
                            listIterator = list.listIterator(list.size());
                            do {
                                objPrevious = null;
                                if (listIterator.hasPrevious()) {
                                    objPrevious = listIterator.previous();
                                }
                                if (b7Var.CF != null) {
                                    objPrevious = null;
                                }
                                bbVar = (l04.bb) objPrevious;
                            } while (!p70.q.H(((l04.bb) objPrevious).C, destination));
                            if (b7Var.CF != null) {
                                objPrevious = null;
                            }
                            bbVar = (l04.bb) objPrevious;
                        }
                    } while (((l04.bb) next).B != i24);
                    bbVar = (l04.bb) next;
                    if (bbVar == null) {
                        listIterator = list.listIterator(list.size());
                        do {
                            objPrevious = null;
                            if (listIterator.hasPrevious()) {
                                objPrevious = listIterator.previous();
                            }
                            if (b7Var.CF != null) {
                                objPrevious = null;
                            }
                            bbVar = (l04.bb) objPrevious;
                        } while (!p70.q.H(((l04.bb) objPrevious).C, destination));
                        if (b7Var.CF != null) {
                            objPrevious = null;
                        }
                        bbVar = (l04.bb) objPrevious;
                    }
                } else {
                    listIterator = list.listIterator(list.size());
                    do {
                        objPrevious = null;
                        if (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                        }
                        if (b7Var.CF != null) {
                            objPrevious = null;
                        }
                        bbVar = (l04.bb) objPrevious;
                    } while (!p70.q.H(((l04.bb) objPrevious).C, destination));
                    if (b7Var.CF != null) {
                        objPrevious = null;
                    }
                    bbVar = (l04.bb) objPrevious;
                }
                if (bbVar != null) {
                    b2Var.CF = ((Boolean) jVar.invoke(bbVar)).booleanValue();
                }
                boolean z14 = bbVar != null;
                boolean z15 = b2Var.CF;
                l04.bb bbVarM2 = cpVar.M();
                if (bbVarM2 != null) {
                    if (!l04.bf.C(bbVarM2.B, bbVar != null ? new l04.bf(bbVar.B) : null)) {
                        z8 = ((Boolean) jVar.invoke(bbVarM2)).booleanValue();
                    }
                }
                return new r4(z14, z15, z8, (l04.bf) b7Var.CF);
            case 3:
                b33 b33Var = (b33) this.CG;
                b83 b83Var = (b83) this.CH;
                g20.b bVar = (g20.b) this.CJ;
                d6 d6Var = (d6) this.CK;
                i88.bv bvVar = (i88.bv) this.CL;
                ArrayList arrayListB = b33Var.B();
                ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListB, 10));
                int size = arrayListB.size();
                int i39 = 0;
                while (i39 < size) {
                    Object obj = arrayListB.get(i39);
                    i39++;
                    arrayList.add(new l04.fk(((l04.fh) obj).JX));
                }
                return Boolean.valueOf(!bc5.G(b83Var.G ? p52.b9.CF : b83Var.D ? bc5.C : bc5.B, new d54.hd(arrayList, (byte) 1), new d2.c3((Object) bVar, (Object) d6Var, (Object) bvVar, (Object) b83Var, (byte) 13)).isEmpty());
            case 4:
                e81.f7 f7Var = (e81.f7) this.CG;
                f86.r rVar2 = (f86.r) this.CH;
                f34.kl klVar = (f34.kl) this.CJ;
                b54 b54Var = (b54) this.CK;
                bj1 bj1Var = (bj1) this.CL;
                boolean zG = rVar2.C.G();
                List listBW = f7Var.BW();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = listBW.iterator();
                while (it2.hasNext()) {
                    p52.b7.BB(arrayList2, ((e81.bj) it2.next()).D);
                }
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i100 = 0;
                while (i100 < size2) {
                    Object obj2 = arrayList2.get(i100);
                    i100++;
                    e81.bf bfVar2 = (e81.bf) obj2;
                    e81.b9 b9Var2 = bfVar2 instanceof e81.b9 ? (e81.b9) bfVar2 : null;
                    bh4 bh4Var = null;
                    if (b9Var2 != null) {
                        int iN = d54.dz.N(b9Var2);
                        if (iN == -1) {
                            o80.k.X();
                            return null;
                        }
                        if (iN != 0) {
                            e81.bc_ bc_Var = (e81.bc_) b9Var2;
                            str = null;
                            if (bc_Var.B39().ordinal() != 0) {
                                l04.fk fkVar = new l04.fk(b34.D);
                                if (bc_Var.J() == k26.b3.CJ && !p70.q.H(bc_Var.B41(), Boolean.FALSE)) {
                                    fkVar = null;
                                }
                                if (fkVar != null) {
                                    str = fkVar.B;
                                }
                            } else {
                                l04.fk fkVar2 = new l04.fk(b34.B);
                                if (!zG) {
                                    fkVar2 = null;
                                }
                                if (fkVar2 != null) {
                                    str = fkVar2.B;
                                }
                            }
                        } else {
                            str = b34.B;
                        }
                        if (str != null) {
                            bh4Var = new bh4(b9Var2.getKey(), str, b9Var2.J(), b9Var2.MV(), h02.bk.B9(b9Var2), 0);
                        }
                    }
                    if (bh4Var != null) {
                        arrayList3.add(bh4Var);
                    }
                }
                String str5 = (b54Var == null || b54Var.B.CD(h48.bn.PROJECTS, true)) ? b34.C : b34.D;
                Iterable iterable = klVar.D.B3() ? (List) klVar.K.getValue() : p52.b9.CF;
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(iterable, 10));
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    d15 d15VarB38 = ((f34.k7) it3.next()).B38();
                    f34.d0 d0Var = (f34.d0) klVar.B.getValue();
                    d0Var.getClass();
                    p80.n nVar3 = (p80.n) p52.b2.CG(p52.t.C0(new p80.n[]{d15VarB38.B47(), ss.K(d15VarB38.B46(), (Map) d0Var.C4.getValue())}));
                    if (nVar3 != null) {
                        Integer numB53 = d15VarB38.B53();
                        p80.n nVar4 = (p80.n) ss.K(d15VarB38.B46(), (Map) d0Var.C5.getValue());
                        if (nVar4 == null || nVar4.compareTo(nVar3) < 0) {
                            numB53 = null;
                        }
                        d15VarB38 = d15.B38(d15VarB38, null, null, null, null, null, null, null, nVar3, null, null, null, null, numB53, null, null, null, null, -266241, 7);
                    }
                    String strB46 = d15VarB38.B46();
                    k26.b3 b3VarL = xg.L(d15VarB38);
                    p80.n nVarB47 = d15VarB38.B47();
                    if (nVarB47 == null) {
                        p80.n nVar5 = p80.n.CH;
                        nVarB47 = p80.h.D();
                    }
                    arrayList4.add(new bh4(strB46, str5, b3VarL, nVarB47));
                }
                ArrayList arrayListCZ = p52.b2.CZ(arrayList3, arrayList4);
                if (bj1Var == null) {
                    return arrayListCZ;
                }
                j4.b1 b1Var2 = bj1Var.F;
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayListCZ.size();
                int i101 = 0;
                while (i101 < size3) {
                    Object obj3 = arrayListCZ.get(i101);
                    i101++;
                    if (!b1Var2.containsKey(((bh4) obj3).getKey())) {
                        arrayList5.add(obj3);
                    }
                }
                j4.t tVar = b1Var2.CJ;
                ArrayList arrayList6 = new ArrayList(p52.b3.B5(tVar, 10));
                Iterator it4 = tVar.iterator();
                while (((j4.bb) it4).hasNext()) {
                    bj0 bj0Var = (bj0) ((j4.b9) it4).next();
                    arrayList6.add(new bh4(bj0Var.HC().getKey(), bj0Var.B41(), bj0Var.J(), bj0Var.MV(), bj0Var.B40(), 0));
                }
                return p52.b2.CZ(arrayList5, arrayList6);
            case 5:
                p69.b bVar2 = (p69.b) this.CG;
                n nVar6 = (n) this.CK;
                h9.c6 c6Var = (h9.c6) this.CH;
                g20.b bVar3 = (g20.b) this.CJ;
                e81.f7 f7Var2 = (e81.f7) this.CL;
                boolean z16 = true;
                if (!((Boolean) bVar2.invoke()).booleanValue()) {
                    if (nVar6.C) {
                        z16 = false;
                    } else {
                        g21.k kVar3 = nVar6.B;
                        k.C.getClass();
                        if (!g21.p.N(kVar3, k.CN()) || !((Boolean) c6Var.getValue()).booleanValue() || !((Boolean) bVar3.F.getValue()).booleanValue() || !f7Var2.C4()) {
                            z16 = false;
                        }
                    }
                }
                return Boolean.valueOf(z16);
            case 6:
                d44.fp fpVar = (d44.fp) this.CG;
                g74.n nVar7 = (g74.n) this.CH;
                h59.g gVar = (h59.g) this.CJ;
                g66.bg bgVar2 = (g66.bg) this.CK;
                i44.p pVar = (i44.p) this.CL;
                p51.b2 b2Var2 = p51.b2.B;
                if (fpVar != null || nVar7.N().size() <= 1) {
                    h59.d dVar = (h59.d) gVar.N(fpVar != null ? fpVar.D : null);
                    if (dVar != null) {
                        if (dVar.JX != h59.c.ON_DEMAND_ONE) {
                            dVar = null;
                        }
                        if (dVar != null && (((str2 = dVar.JZ) == null || str2.equals(bgVar2.D)) && ((str3 = dVar.K0) == null || str3.equals(bgVar2.F)))) {
                            pVar.B.setValue(i44.n.CG);
                        }
                    }
                }
                return b2Var2;
            case 7:
                p69.b bVar4 = (p69.b) this.CG;
                d70.x xVar = (d70.x) this.CH;
                d68.fq fqVar = (d68.fq) this.CJ;
                d68.fl flVar = (d68.fl) this.CK;
                h9.c6 c6Var2 = (h9.c6) this.CL;
                d68.hb hbVar = (d68.hb) c6Var2.getValue();
                if (hbVar != null && !hbVar.PP()) {
                    bVar4.invoke();
                }
                d68.hb hbVar2 = (d68.hb) c6Var2.getValue();
                if (hbVar2 != null) {
                    xVar.Q(hbVar2);
                }
                c6Var2.setValue(null);
                d68.fm fmVar = (d68.fm) fqVar.C.getValue();
                if ((fmVar != null ? fmVar.B() : null) == flVar) {
                    fqVar.C.setValue(null);
                }
                return p51.b2.B;
            case 8:
                d68.g4 g4Var = (d68.g4) this.CG;
                k61.cc ccVar = (k61.cc) this.CH;
                d68.fq fqVar2 = (d68.fq) this.CJ;
                h9.c6 c6Var3 = (h9.c6) this.CK;
                h9.c6 c6Var4 = (h9.c6) this.CL;
                if (g4Var != null) {
                    boolean zBooleanValue = ((Boolean) c6Var3.getValue()).booleanValue();
                    boolean zBD = ccVar.BD();
                    boolean zBooleanValue2 = ((Boolean) c6Var4.getValue()).booleanValue();
                    boolean zD = fqVar2.D();
                    if (g4Var.D()) {
                        g21.k kVar4 = g4Var.B;
                        d68.bb.C.getClass();
                        if (!g21.p.N(kVar4, d68.bb.B4()) && !zBooleanValue && !zBD && !zBooleanValue2) {
                            z10 = zD ? false : true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            case 9:
                ((d77.g2) this.CG).B = ((c0.k) this.CH).D((String) this.CJ, new h34.bk((Uri) this.CK, (byte) 0), new d77.fw((d44.cv) this.CL, b44));
                return p51.b2.B;
            case 10:
                e36.cc ccVar2 = (e36.cc) this.CG;
                p2 p2Var = (p2) this.CH;
                d14.h hVar = (d14.h) this.CJ;
                p69.j jVar2 = (p69.j) this.CK;
                p69.b bVar5 = (p69.b) this.CL;
                boolean z17 = true;
                if (ccVar2 == null && !p70.q.H(p2Var, nd.B) && hVar == null && jVar2 == null && !((Boolean) bVar5.invoke()).booleanValue()) {
                    z17 = false;
                }
                return Boolean.valueOf(z17);
            case 11:
                e32.k0 k0Var = (e32.k0) this.CG;
                mm mmVar = (mm) this.CH;
                e92.l2 l2Var = (e92.l2) this.CJ;
                c92.b9 b9Var3 = (c92.b9) this.CK;
                String str6 = (String) this.CL;
                boolean zXQ = k0Var.XQ();
                e92.l4 l4Var = mmVar.W6;
                boolean z18 = false;
                if (((e92.l2) l4Var.BM.getValue()) == l2Var) {
                    l4Var.BM.setValue(null);
                    z18 = b9Var3 instanceof c92.b7;
                }
                if (z18 && zXQ) {
                    mmVar.QT.G(new k42.m(str6, null, null, 0, null, 62));
                }
                if (z18) {
                    z11 = zXQ ? false : true;
                }
                return Boolean.valueOf(z11);
            case 12:
                mm mmVar2 = (mm) this.CG;
                h9.c6 c6Var5 = (h9.c6) this.CH;
                h9.c6 c6Var6 = (h9.c6) this.CJ;
                h9.c6 c6Var7 = (h9.c6) this.CK;
                h9.c6 c6Var8 = (h9.c6) this.CL;
                c02 c02Var = (c02) ((l01.z) c6Var5.getValue()).D();
                boolean zBooleanValue3 = false;
                if (c02Var != null) {
                    int iOrdinal = c02Var.ordinal();
                    if (iOrdinal == 0) {
                        zBooleanValue3 = ((Boolean) c6Var6.getValue()).booleanValue();
                    } else if (iOrdinal != 1) {
                        zBooleanValue3 = ((Boolean) c6Var8.getValue()).booleanValue();
                    } else if (((Boolean) c6Var6.getValue()).booleanValue() || (((Boolean) c6Var7.getValue()).booleanValue() && mmVar2.PW.D() == null)) {
                        zBooleanValue3 = true;
                    }
                }
                return Boolean.valueOf(zBooleanValue3);
            case 13:
                mm mmVar3 = (mm) this.CG;
                f04.dr drVar = (f04.dr) this.CH;
                sq sqVar = (sq) this.CJ;
                e32.k0 k0Var2 = (e32.k0) this.CK;
                boolean z19 = false;
                if (((Boolean) ((h9.dq) this.CL).getValue()).booleanValue()) {
                    e32.k0 k0VarRZ = mmVar3.RZ();
                    d98.h7 h7Var = mmVar3.Q5;
                    if (h7Var == null) {
                        k0VarRZ.getClass();
                    } else if (h7Var == k0VarRZ.S5()) {
                    }
                    if (drVar == null && sqVar.J && (sqVar.K || (b2VarV9 = k0Var2.V9()) == null || b2VarV9.JZ != 1 || b2VarV9.B40())) {
                        z19 = true;
                    }
                }
                return Boolean.valueOf(z19);
            case 14:
                d98.cw cwVar = (d98.cw) this.CG;
                l56.f fVar = (l56.f) this.CH;
                mm mmVar4 = (mm) this.CJ;
                p69.b bVar6 = (p69.b) this.CK;
                e32.k0 k0Var3 = (e32.k0) this.CL;
                boolean z20 = true;
                if (!((Boolean) cwVar.F.invoke()).booleanValue() && fVar.F() != l56.d.CF && (!mmVar4.PW.H() || !((Boolean) bVar6.invoke()).booleanValue() || (b2VarV10 = k0Var3.V9()) == null || ((b2VarV10.B40() && !b2VarV10.B43()) || b2VarV10.JX == h70.b0.CF))) {
                    z20 = false;
                }
                return Boolean.valueOf(z20);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p90.b8 b8Var = (p90.b8) this.CG;
                mm mmVar5 = (mm) this.CH;
                h9.c6 c6Var9 = (h9.c6) this.CJ;
                k51.g8 g8Var = (k51.g8) this.CK;
                d98.d5 d5Var = (d98.d5) this.CL;
                h9.cj cjVarBH = h9.j.BH(Boolean.FALSE);
                p90.b9.BF(b8Var, null, 0, new d65.n(cjVarBH, (byte) 29), 3);
                return new e92.cf(mmVar5.RZ(), new d98.h9(mmVar5, (byte) 20), new zd(cjVarBH, (byte) 1), new d89.c1(mmVar5, new x9(c6Var9, (byte) 3), (byte) 22), new d98.h9(mmVar5, (byte) 21), new qh(g8Var, d5Var, b), new d98.h9(mmVar5, (byte) 22), new d98.h9(mmVar5, (byte) 23), new d98.h9(mmVar5, (byte) 24), new d98.h9(mmVar5, (byte) 25), new d98.h9(mmVar5, (byte) 26), mmVar5.NH.S == e37.bc_.CG);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return f07.x.FR((mm) this.CG, (g16.b2) this.CH, (g07.b) ((p51.p) this.CK).getValue(), (p90.b8) this.CJ, new x9((h9.c6) this.CL, (byte) 5));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                mm mmVar6 = (mm) this.CG;
                bb2 bb2Var = (bb2) this.CH;
                k15.p pVar2 = (k15.p) this.CJ;
                l08.j jVar3 = (l08.j) this.CK;
                p90.b8 b8Var2 = (p90.b8) this.CL;
                List listL = mmVar6.R6.L();
                if (mmVar6.TH() != 0) {
                    g21.k kVar5 = mmVar6.KX.B;
                    b64.C.getClass();
                    if (g21.p.C(kVar5, b64.J()) || listL.size() != 1) {
                        j77.ck.CR(jVar3, new ChatScreenModalBottomSheetDestination.ViewAllOutputs(3));
                    } else {
                        d98.g9 g9Var = (d98.g9) p52.b2.D7(listL);
                        if (bb2Var.B0() && (!(g9Var instanceof d98.g8) || pVar2.BL != null)) {
                            mmVar6.BB3.C(4, 2, 1);
                        }
                        d98.dm.J(g9Var, mmVar6.WM, jVar3, bb2Var, pk.WIGGLE_PRESENT_FILES, c70.cp.FILE_LIST, pVar2.BL, null, new b73(b8Var2, mmVar6, bb2Var, b44));
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h9.c6 c6Var10 = (h9.c6) this.CG;
                h9.c6 c6Var11 = (h9.c6) this.CH;
                k51.gp gpVar = (k51.gp) this.CJ;
                h9.c6 c6Var12 = (h9.c6) this.CK;
                h9.c6 c6Var13 = (h9.c6) this.CL;
                if (((Boolean) c6Var10.getValue()).booleanValue() && ((Boolean) c6Var11.getValue()).booleanValue()) {
                    z12 = true;
                    if (gpVar.B() == k51.c1.CG && (!((Boolean) c6Var12.getValue()).booleanValue() || !((Boolean) c6Var13.getValue()).booleanValue())) {
                        z12 = false;
                    }
                } else {
                    z12 = false;
                }
                return Boolean.valueOf(z12);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j77.dl dlVar = (j77.dl) this.CG;
                h9.c6 c6Var14 = (h9.c6) this.CH;
                h9.c6 c6Var15 = (h9.c6) this.CJ;
                h9.c6 c6Var16 = (h9.c6) this.CK;
                h9.c6 c6Var17 = (h9.c6) this.CL;
                if (((Boolean) ((p69.b) c6Var14.getValue()).invoke()).booleanValue()) {
                    return (String) c6Var15.getValue();
                }
                if (!((Boolean) c6Var16.getValue()).booleanValue() || ((Boolean) c6Var17.getValue()).booleanValue()) {
                    return null;
                }
                return (String) dlVar.KG.getValue();
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                e32.k0 k0Var4 = (e32.k0) this.CG;
                if (e32.ft.T((l7) this.CH, (j73.bg) this.CJ, (j77.f8) this.CK, (h9.c6) this.CL)) {
                    g21.k kVar6 = k0Var4.JZ.B;
                    e32.k2.C.getClass();
                    if (g21.p.C(kVar6, e32.k2.Q())) {
                        return j77.bb.CH;
                    }
                }
                return j77.bb.CF;
            case 21:
                e32.k0 k0Var5 = (e32.k0) this.CG;
                e32.ks ksVar = (e32.ks) this.CH;
                h9.c6 c6Var18 = (h9.c6) this.CJ;
                h9.dq dqVar2 = (h9.dq) this.CK;
                h9.c6 c6Var19 = (h9.c6) this.CL;
                if (!k0Var5.XX(ksVar) && k0Var5.B66(((Boolean) c6Var18.getValue()).booleanValue(), !((rr) dqVar2.getValue()).C) && !k0Var5.TB()) {
                    z13 = e32.ft.V(k0Var5, c6Var19);
                }
                return Boolean.valueOf(z13);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p69.k kVar7 = (p69.k) this.CG;
                e32.k0 k0Var6 = (e32.k0) this.CH;
                p69.b bVar7 = (p69.b) this.CJ;
                k1.b2 b2Var3 = (k1.b2) this.CK;
                k1.b2 b2Var4 = (k1.b2) this.CL;
                if (kVar7 == null && !k0Var6.XQ()) {
                    if (bVar7 != null) {
                        k1.b2 b2Var5 = k1.b2.C;
                        if (!b2Var3.B(7)) {
                            k51.l.C6(b2Var4);
                        }
                    } else {
                        k51.l.C6(b2Var4);
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                j77.bm bmVar = (j77.bm) this.CG;
                j77.bf bfVar3 = (j77.bf) this.CH;
                e32.k0 k0Var7 = (e32.k0) this.CJ;
                k47.c0 c0Var = (k47.c0) this.CK;
                h9.dq dqVar3 = (h9.dq) this.CL;
                j6.s sVar = j6.s.CF;
                if (bmVar != null) {
                    j77.c0 c0VarSZ = k0Var7.SZ();
                    if ((c0VarSZ != null ? c0VarSZ.D : null) != j77.bc_.TOOLBAR && !((Boolean) dqVar3.getValue()).booleanValue() && (!k26.b4.B6(c0Var) || k0Var7.SZ() == null)) {
                        bmVar = null;
                    }
                } else {
                    bmVar = null;
                }
                return j77.f0.R(sVar, bmVar, bfVar3.D, 14);
            case 24:
                o6.d dVar2 = (o6.d) this.CG;
                h9.c6 c6Var20 = (h9.c6) this.CH;
                h9.cf cfVar = (h9.cf) this.CJ;
                h9.c6 c6Var21 = (h9.c6) this.CK;
                h9.c6 c6Var22 = (h9.c6) this.CL;
                float fD1 = 0.0f;
                if (((Boolean) c6Var20.getValue()).booleanValue()) {
                    int iIntValue2 = ((Number) ((p69.b) c6Var21.getValue()).invoke()).intValue() - (((Boolean) c6Var22.getValue()).booleanValue() ? cfVar.N() : 0);
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    fD1 = dVar2.D1(iIntValue2);
                }
                return new o6.h(fD1);
            case 25:
                p69.b bVar8 = (p69.b) this.CG;
                p69.b bVar9 = (p69.b) this.CH;
                c10 c10Var = (c10) this.CJ;
                p69.b bVar10 = (p69.b) this.CK;
                mm mmVar7 = (mm) this.CL;
                boolean z21 = true;
                if (!((Boolean) bVar8.invoke()).booleanValue() && !((Boolean) bVar9.invoke()).booleanValue() && (c10Var == null || !((Boolean) bVar10.invoke()).booleanValue() || mmVar7.Q0.P())) {
                    z21 = false;
                }
                return Boolean.valueOf(z21);
            case 26:
                p69.b bVar11 = (p69.b) this.CG;
                f04.b0 b0Var2 = (f04.b0) this.CH;
                mm mmVar8 = (mm) this.CJ;
                p90.b8 b8Var3 = (p90.b8) this.CK;
                e6.b8 b8Var4 = (e6.b8) this.CL;
                bVar11.invoke();
                b0Var2.D(true);
                String strB = mmVar8.X3.CC.B();
                if (strB == null || (numXN = mmVar8.XN(strB)) == null) {
                    int iS6 = mmVar8.S6();
                    int iR = p52.v.R(mmVar8.SC());
                    if (iR < 0) {
                        iR = 0;
                    }
                    iIntValue = iS6 + iR;
                } else {
                    iIntValue = numXN.intValue();
                }
                p90.b9.BF(b8Var3, null, 0, new e54.c8(b8Var4, iIntValue, b44), 3);
                return p51.b2.B;
            case 27:
                p69.b bVar12 = (p69.b) this.CG;
                l04.bf bfVar4 = (l04.bf) this.CH;
                p69.b bVar13 = (p69.b) this.CJ;
                k58.bb bbVar2 = (k58.bb) this.CK;
                Chat chat = (Chat) this.CL;
                Destination destination2 = (Destination) bVar12.invoke();
                if (destination2 == null || bfVar4 == null) {
                    bVar13.invoke();
                } else {
                    l04.b6 b6Var = bbVar2.B;
                    p93.cz czVar = b6Var.D;
                    if (((l04.cp) czVar.getValue()).W(bfVar4.CF) != null) {
                        List listJ = ((l04.cp) czVar.getValue()).J();
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj4 : listJ) {
                            Destination destination3 = (Destination) obj4;
                            if ((destination3 instanceof Chat) && !destination3.equals(chat)) {
                                String strL = ((Chat) destination3).B.L();
                                String strL2 = chat.B.L();
                                if (strL == null) {
                                    zEquals = true;
                                    if (strL2 != null) {
                                        zEquals = false;
                                    }
                                } else if (strL2 != null) {
                                    zEquals = strL.equals(strL2);
                                } else {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    arrayList7.add(obj4);
                                }
                            }
                        }
                        b6Var.J(new l04.dc(bfVar4.CF, destination2, null, true, 44));
                        int size4 = arrayList7.size();
                        while (i < size4) {
                            Object obj5 = arrayList7.get(i);
                            i++;
                            b6Var.J(new l04.db((Destination) obj5));
                        }
                    }
                }
                return p51.b2.B;
            case 28:
                return B();
            default:
                g24.b bVar14 = (g24.b) this.CG;
                g21.b1 b1Var3 = (g21.b1) this.CH;
                try {
                    return bVar14.H(b1Var3.B, ((c78.cs) this.CJ).getKey(), ((Integer) this.CK).intValue(), (p80.n) this.CL);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e14) {
                    if (bVar14.P || !b1Var3.D) {
                        return null;
                    }
                    bVar14.P = true;
                    g59.b1 b1Var4 = g59.b1.B;
                    g59.b1.L(e14, "Could not record a flag exposure; later failures on this event queue go unreported", g59.z.CG, 8);
                    return null;
                }
        }
    }

    public /* synthetic */ m(p69.b bVar, n nVar, h9.c6 c6Var, g20.b bVar2, e81.f7 f7Var) {
        this.CF = (byte) 5;
        this.CG = bVar;
        this.CK = nVar;
        this.CH = c6Var;
        this.CJ = bVar2;
        this.CL = f7Var;
    }

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
        this.CL = obj5;
    }
}
