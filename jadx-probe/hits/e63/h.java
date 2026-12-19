package e63;

import d72.p1;
import e00.h4;
import f19.fs;
import f31.fr;
import f31.fz;
import f31.hl;
import f31.j0;
import f31.jd;
import f31.jx;
import f31.k2;
import f31.k8;
import h9.c6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k51.gp;
import k61.cc;
import m3.cf;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements p69.g {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ List CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;

    public /* synthetic */ h(cf cfVar, List list, cf cfVar2, boolean z, boolean z8, k61.h hVar, b5 b5Var, cf cfVar3, e6.b8 b8Var, gp gpVar, c6 c6Var) {
        h4 h4Var = h4.CG;
        this.CK = cfVar;
        this.CG = list;
        this.CL = cfVar2;
        this.CH = z;
        this.CJ = z8;
        this.CN = hVar;
        this.CP = b5Var;
        this.CM = cfVar3;
        this.JX = b8Var;
        this.JZ = gpVar;
        this.K0 = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:78:0x0280  */
    /* JADX WARN: Code duplicated, block: B:84:0x0290  */
    /* JADX WARN: Code duplicated, block: B:89:0x02a0  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        Object next;
        e6.n nVar;
        Integer numM;
        k2.d dVarN;
        Integer numM2;
        boolean z;
        boolean z8;
        k2.d dVarN2;
        Object next2;
        List list;
        hl hlVar;
        switch (this.CF) {
            case 0:
                cf cfVar = (cf) this.CK;
                List list2 = this.CG;
                cf cfVar2 = (cf) this.CL;
                boolean z10 = this.CH;
                boolean z11 = this.CJ;
                cc ccVar = (cc) this.CN;
                b5 b5Var = (b5) this.CP;
                cf cfVar3 = (cf) this.CM;
                e6.b8 b8Var = (e6.b8) this.JX;
                c48.d dVar = b8Var.G;
                gp gpVar = (gp) this.JZ;
                c6 c6Var = (c6) this.K0;
                h4 h4Var = h4.CG;
                b5 b5Var2 = b5.CF;
                ArrayList arrayList = null;
                if (list2 != null) {
                    List listDJ = p52.b2.DJ(list2, 2);
                    arrayList = new ArrayList(p52.b3.B5(listDJ, 10));
                    Iterator it = listDJ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((c0) it.next()).B.B);
                    }
                }
                cfVar.B = arrayList;
                boolean zH = p70.q.H(cfVar2.B, Boolean.valueOf(z10));
                cfVar2.B = Boolean.valueOf(z10);
                int i = (z11 ? 1 : 0) + (z10 ? 1 : 0);
                if (zH) {
                    Iterator itS = d37.b5.S(b8Var);
                    do {
                        next = null;
                        if (itS.hasNext()) {
                            next = itS.next();
                        }
                        nVar = (e6.n) next;
                        if (nVar != null || nVar.getIndex() <= ((h9.cf) dVar.C).N()) {
                            nVar = null;
                        }
                        numM = nVar != null ? p1.M(list2, i, nVar.getKey()) : null;
                        if (nVar != null && numM != null && numM.intValue() > nVar.getIndex() && (dVarN = p1.N(ccVar, c6Var, true)) != null && Float.intBitsToFloat((int) (dVarN.B & 4294967295L)) >= ((k2.f) c6Var.getValue()).C + nVar.getOffset()) {
                            b8Var.B(numM.intValue(), -nVar.getOffset());
                        }
                    } while (!p70.q.H(((e6.n) next).G(), "row"));
                    nVar = (e6.n) next;
                    if (nVar != null) {
                        nVar = null;
                    } else {
                        nVar = null;
                    }
                    if (nVar != null) {
                    }
                    if (nVar != null) {
                        b8Var.B(numM.intValue(), -nVar.getOffset());
                    }
                } else {
                    e6.n nVar2 = null;
                    if (z10 && (dVarN2 = p1.N(ccVar, c6Var, ccVar.BD())) != null) {
                        long j = dVarN2.B;
                        Iterator itS2 = d37.b5.S(b8Var);
                        while (true) {
                            next2 = null;
                            if (itS2.hasNext()) {
                                next2 = itS2.next();
                                e6.n nVar3 = (e6.n) next2;
                                if (p70.q.H(nVar3.G(), "row")) {
                                    int i24 = (int) (j & 4294967295L);
                                    if (Float.intBitsToFloat(i24) - ((k2.f) c6Var.getValue()).C < nVar3.getOffset() || Float.intBitsToFloat(i24) - ((k2.f) c6Var.getValue()).C >= nVar3.getOffset() + nVar3.C()) {
                                    }
                                }
                            }
                        }
                        nVar2 = (e6.n) next2;
                    }
                    if (nVar2 == null || (numM2 = p1.M(list2, i, nVar2.getKey())) == null) {
                        numM2 = null;
                    } else {
                        int iIntValue = numM2.intValue();
                        if (((h9.cf) dVar.C).N() == 0 && iIntValue == i) {
                            numM2 = null;
                        }
                    }
                    if (z10) {
                        z = true;
                        if (b5Var == b5Var2 && !p70.q.H(cfVar3.B, Boolean.TRUE)) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (numM2 == null) {
                        z8 = true;
                        if (((h9.cf) dVar.C).N() != 0 && !z) {
                            z8 = false;
                        }
                    } else {
                        z8 = false;
                    }
                    if (numM2 != null) {
                        int iIntValue2 = numM2.intValue();
                        j3.n nVar4 = e6.b8.B5;
                        b8Var.B(iIntValue2, 0);
                    } else if (z8) {
                        j3.n nVar5 = e6.b8.B5;
                        b8Var.B(0, 0);
                    }
                    if (z10 && b5Var == b5Var2 && !z8) {
                        gpVar.G(null);
                    }
                }
                return new b7.b9((byte) 6);
            default:
                List list3 = this.CG;
                String str = (String) this.CK;
                k8 k8Var = (k8) this.CL;
                boolean z12 = this.CH;
                boolean z13 = this.CJ;
                p80.n nVar6 = (p80.n) this.CM;
                String str2 = (String) this.CN;
                p69.g gVar = (p69.g) this.CP;
                j6.w wVar = (j6.w) this.JX;
                fz fzVar = (fz) this.JZ;
                p69.b bVar = (p69.b) this.K0;
                e6.b1 b1Var = (e6.b1) obj;
                p51.k kVar = (p51.k) p52.b2.C3(list3);
                String str3 = null;
                if (kVar != null && (list = (List) kVar.CG) != null && (hlVar = (hl) p52.b2.C3(list)) != null) {
                    str3 = hlVar.JX;
                }
                int i39 = 0;
                for (Object obj2 : list3) {
                    int i100 = i39 + 1;
                    if (i39 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    p51.k kVar2 = (p51.k) obj2;
                    jd jdVar = (jd) kVar2.CF;
                    List list4 = (List) kVar2.CG;
                    b1Var.C(e8.l.W("header-", jdVar.name()), "header", new i9.d(1150387093, new jx(jdVar, z12, z13, i39), true));
                    b1Var.F(list4.size(), new fr(new f29.b7((byte) 24), list4, (byte) 5), new f23.b7(new f29.b7((byte) 25), list4, (byte) 8), new i9.d(802480018, new k2(list4, nVar6, str2, gVar, z12, z13, str3, wVar), true));
                    i39 = i100;
                }
                if (str != null) {
                    e6.b1.D(b1Var, "filter-empty", null, new i9.d(-785776393, new fs(str, fzVar, (byte) 21), true), 2);
                }
                if (((Boolean) k8Var.L.getValue()).booleanValue() || (list3.isEmpty() && k8Var.H() && !((Boolean) k8Var.P.getValue()).booleanValue())) {
                    i9.d dVar2 = j0.X;
                    if (dVar2 == null) {
                        dVar2 = new i9.d(-376573728, new f20.bn((byte) 10), false);
                        j0.X = dVar2;
                    }
                    e6.b1.D(b1Var, "page-loading", null, dVar2, 2);
                } else if (!k8Var.N() && ((Boolean) k8Var.P.getValue()).booleanValue() && ((Integer) k8Var.V.getValue()) != null) {
                    e6.b1.D(b1Var, "pagination-retry", null, new i9.d(1426541847, new d51.br(bVar, (byte) 25), true), 2);
                } else if (!k8Var.N() && ((Integer) k8Var.V.getValue()) != null && !k8Var.H()) {
                    e6.b1.D(b1Var, "pagination-budget-parked", null, new i9.d(-1824637480, new d51.br(bVar, (byte) 26), true), 2);
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ h(List list, String str, k8 k8Var, boolean z, boolean z8, p80.n nVar, String str2, p69.g gVar, j6.w wVar, fz fzVar, p69.b bVar) {
        this.CG = list;
        this.CK = str;
        this.CL = k8Var;
        this.CH = z;
        this.CJ = z8;
        this.CM = nVar;
        this.CN = str2;
        this.CP = gVar;
        this.JX = wVar;
        this.JZ = fzVar;
        this.K0 = bVar;
    }
}
