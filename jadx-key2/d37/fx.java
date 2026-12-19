package d37;

import android.content.Context;
import android.net.Uri;
import com.anthropic.router.model.Destination;
import d54.nt;
import d54.tp;
import d54.vc;
import d54.xg;
import d98.b55;
import f16.b09;
import j81.nv;
import j84.c79;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fx implements p69.g {
    public final /* synthetic */ byte CF;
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

    public /* synthetic */ fx(d77.fs fsVar, c0.k kVar, String str, String str2, String str3, String str4, p90.b8 b8Var, h9.c6 c6Var, d77.d dVar, d77.g2 g2Var, Uri uri, d77.g2 g2Var2) {
        this.CF = (byte) 2;
        this.CH = fsVar;
        this.CJ = kVar;
        this.CK = str;
        this.CL = str2;
        this.CN = str3;
        this.CP = str4;
        this.CM = b8Var;
        this.CG = c6Var;
        this.JX = dVar;
        this.JZ = g2Var;
        this.K0 = uri;
        this.K1 = g2Var2;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x02ad A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x020b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0217  */
    /* JADX WARN: Code duplicated, block: B:45:0x0222  */
    /* JADX WARN: Code duplicated, block: B:48:0x0230  */
    /* JADX WARN: Code duplicated, block: B:57:0x0256  */
    /* JADX WARN: Code duplicated, block: B:59:0x025c  */
    /* JADX WARN: Code duplicated, block: B:61:0x026b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0280  */
    /* JADX WARN: Code duplicated, block: B:65:0x0283  */
    /* JADX WARN: Code duplicated, block: B:67:0x028d  */
    /* JADX WARN: Code duplicated, block: B:69:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:74:0x02af  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:81:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x02fc A[LOOP:4: B:82:0x02f0->B:84:0x02fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x030e  */
    /* JADX WARN: Code duplicated, block: B:86:0x033a  */
    /* JADX WARN: Code duplicated, block: B:98:0x03e2  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0217, please report this as an issue */
    @Override // p69.g
    public final Object invoke(Object obj) {
        p90.cx cxVarBF;
        boolean z;
        p51.k kVar;
        Destination destinationL;
        nt ntVar;
        boolean zBP;
        p69.g gVar;
        ArrayList arrayList;
        int size;
        int i;
        int i24;
        Iterator it;
        Object next;
        l04.bb bbVar;
        Iterator itS;
        ListIterator listIterator;
        l04.bb bbVar2;
        Object obj2;
        Object objPrevious;
        byte b = this.CF;
        Object obj3 = this.CG;
        Object obj4 = this.K0;
        Object obj5 = this.K1;
        Object obj6 = this.JZ;
        Object obj7 = this.JX;
        Object obj8 = this.CP;
        Object obj9 = this.CN;
        Object obj10 = this.CM;
        Object obj11 = this.CL;
        Object obj12 = this.CK;
        Object obj13 = this.CJ;
        Object obj14 = this.CH;
        boolean z8 = false;
        boolean z10 = false;
        boolean z11 = false;
        final byte b44 = 1;
        switch (b) {
            case 0:
                final h61.c cVar = (h61.c) obj14;
                d44.fp fpVar = (d44.fp) obj13;
                final h61.d dVar = (h61.d) obj12;
                d44.p pVar = (d44.p) obj11;
                p90.b8 b8Var = (p90.b8) obj10;
                h9.cf cfVar = (h9.cf) obj9;
                n nVar = (n) obj8;
                tp tpVar = (tp) obj7;
                k54.k kVar2 = (k54.k) obj6;
                g66.bg bgVar = (g66.bg) obj4;
                g21.k kVar3 = (g21.k) obj5;
                h9.c6 c6Var = (h9.c6) obj3;
                b00.w wVar = (b00.w) obj;
                if (cVar.G(fpVar != null ? fpVar.D : null, dVar)) {
                    String str = dVar.B;
                    String str2 = dVar.C;
                    g67.k kVarN = d44.ct.N("Notification");
                    pVar.getClass();
                    d44.d dVar2 = new d44.d((Object) pVar, (Object) "Notification", (int) b44, (byte) (z11 ? 1 : 0));
                    final boolean z12 = z10 ? 1 : 0;
                    p69.b bVar = new p69.b() { // from class: d37.fz
                        @Override // p69.b
                        public final Object invoke() {
                            byte b56 = z12;
                            p51.b2 b2Var = p51.b2.B;
                            h61.d dVar3 = dVar;
                            h61.c cVar2 = cVar;
                            switch (b56) {
                                case 0:
                                    cVar2.P(dVar3);
                                    return b2Var;
                                case 1:
                                    cVar2.P(dVar3);
                                    return b2Var;
                                default:
                                    return Boolean.valueOf(cVar2.M(dVar3));
                            }
                        }
                    };
                    p69.b bVar2 = new p69.b() { // from class: d37.fz
                        @Override // p69.b
                        public final Object invoke() {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            h61.d dVar3 = dVar;
                            h61.c cVar2 = cVar;
                            switch (b56) {
                                case 0:
                                    cVar2.P(dVar3);
                                    return b2Var;
                                case 1:
                                    cVar2.P(dVar3);
                                    return b2Var;
                                default:
                                    return Boolean.valueOf(cVar2.M(dVar3));
                            }
                        }
                    };
                    final byte b56 = 2;
                    p69.b bVar3 = new p69.b() { // from class: d37.fz
                        @Override // p69.b
                        public final Object invoke() {
                            byte b510 = b56;
                            p51.b2 b2Var = p51.b2.B;
                            h61.d dVar3 = dVar;
                            h61.c cVar2 = cVar;
                            switch (b510) {
                                case 0:
                                    cVar2.P(dVar3);
                                    return b2Var;
                                case 1:
                                    cVar2.P(dVar3);
                                    return b2Var;
                                default:
                                    return Boolean.valueOf(cVar2.M(dVar3));
                            }
                        }
                    };
                    g74.b1 b1Var = dVar.F;
                    if (d44.p.G(pVar, str, str2, kVarN, dVar2, bVar, bVar2, bVar3, b1Var, new d44.gf(dVar, "Notification", 1, b1Var), new ft(cfVar, (byte) 1), null, 1024)) {
                        cxVarBF = null;
                    } else {
                        cxVarBF = p90.b9.BF(b8Var, null, 0, new g9(dVar, nVar, tpVar, cVar, kVar2, bgVar, kVar3, c6Var), 3);
                    }
                } else {
                    cxVarBF = null;
                }
                return new g6(wVar, cxVarBF, (byte) 1);
            case 1:
                l04.b6 b6Var = (l04.b6) obj14;
                d6 d6Var = (d6) obj13;
                f86.r rVar = (f86.r) obj12;
                b55 b55Var = (b55) obj11;
                f33.gs gsVar = (f33.gs) obj10;
                b09 b09Var = (b09) obj9;
                j63.bb bbVar3 = (j63.bb) obj7;
                g74.b0 b0Var = (g74.b0) obj6;
                c68.b1 b1Var2 = (c68.b1) obj4;
                d54.fx fxVar = (d54.fx) obj5;
                j63.c3 c3Var = (j63.c3) obj;
                boolean zBooleanValue = ((Boolean) ((h9.c6) obj3).getValue()).booleanValue();
                k32.bp bpVar = (k32.bp) ((p69.b) obj8).invoke();
                String str3 = bpVar != null ? bpVar.B : null;
                vc vcVar = new vc(fxVar, z8, b44);
                p93.cz czVar = b6Var.D;
                l04.cp cpVar = (l04.cp) czVar.getValue();
                f23.b8 b8Var2 = f23.b8.B;
                l04.fq fqVarV = cpVar.V("code");
                boolean zB3 = bbVar3.B3(c3Var);
                int i39 = 2;
                if (zBooleanValue && !zB3) {
                    i39 = 3;
                }
                l04.dd ddVar = new l04.dd(i39, 0, 252, "code", false, false, false);
                if (fqVarV == null || !d6Var.B.F()) {
                    i13.t.H(bbVar3, b0Var, c3Var, b1Var2);
                    z = false;
                } else {
                    String strB38 = c3Var.B38();
                    d55.fb fbVar = new d55.fb(strB38, b09Var, (byte) 0);
                    l04.cp cpVar2 = (l04.cp) czVar.getValue();
                    Iterator it2 = cpVar2.B.iterator();
                    do {
                        kVar = null;
                        if (it2.hasNext()) {
                            l04.fq fqVar = (l04.fq) it2.next();
                            List list = fqVar.D;
                            ListIterator listIterator2 = list.listIterator(list.size());
                            while (true) {
                                objPrevious = null;
                                if (listIterator2.hasPrevious()) {
                                    objPrevious = listIterator2.previous();
                                    l04.bb bbVar4 = (l04.bb) objPrevious;
                                    Destination destination = bbVar4.C;
                                    if (d55.ff.D(destination, strB38, b09Var) || d55.ff.N(destination, strB38)) {
                                        if (((Boolean) vcVar.invoke(cpVar2, new l04.fk(fqVar.B), bbVar4.C)).booleanValue()) {
                                        }
                                    }
                                }
                            }
                            l04.bb bbVar5 = (l04.bb) objPrevious;
                            if (bbVar5 != null) {
                                kVar = new p51.k(new l04.fk(fqVar.B), bbVar5.C);
                            }
                        }
                        if (kVar != null) {
                            obj2 = kVar.CG;
                            if (!p70.q.H(cpVar2.L(), obj2)) {
                                Destination destination2 = (Destination) obj2;
                                l04.fk fkVar = (l04.fk) kVar.CF;
                                b6Var.J(new l04.d6(destination2, fkVar != null ? fkVar.B : null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                            }
                        } else {
                            destinationL = cpVar2.L();
                            byte b78 = 1;
                            if ((destinationL != null || !d55.ff.D(destinationL, strB38, b09Var)) && (!zB3 || !d54.kl.B0(b6Var, new d55.fb(strB38, b09Var, b78)))) {
                                xg.R(gsVar, b6Var, c70.k8.INCOMING_SHARE);
                                if ((str3 != null ? str3.equals(l60.d.J(strB38)) : false) || !d54.jw.C3(b6Var, str3, p52.v.S(new d55.fg(b09Var)))) {
                                    ntVar = new nt(fbVar, (byte) 6);
                                    zBP = b06.l.BP(fqVarV.H, ntVar, fbVar, new c17.d(strB38, (byte) 28));
                                    gVar = fbVar;
                                    if (zBP) {
                                        gVar = ntVar;
                                    }
                                    if (zBooleanValue) {
                                        b6Var.J(ddVar);
                                        Destination destinationK = d55.ff.K(zBP, rVar, strB38, b55Var);
                                        f23.b8 b8Var3 = f23.b8.B;
                                        b6Var.J(new l04.d6(destinationK, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                    } else {
                                        arrayList = fqVarV.H;
                                        size = arrayList.size();
                                        i = 0;
                                        i24 = 0;
                                        while (true) {
                                            if (i24 < size) {
                                                Object obj15 = arrayList.get(i24);
                                                i24++;
                                                bbVar2 = (l04.bb) obj15;
                                                if (((Boolean) gVar.invoke(bbVar2)).booleanValue() && !d55.ff.N(bbVar2.C, strB38)) {
                                                    i++;
                                                }
                                            } else {
                                                i = -1;
                                            }
                                        }
                                        if (i >= 0) {
                                            b6Var.J(ddVar);
                                            it = p52.b2.BT(fqVarV.H, i).iterator();
                                            do {
                                                next = null;
                                                if (it.hasNext()) {
                                                    next = it.next();
                                                }
                                                bbVar = (l04.bb) next;
                                                if (bbVar != null) {
                                                    b6Var.J(new l04.d8(bbVar.B, true));
                                                    ArrayList arrayList2 = fqVarV.H;
                                                    itS = c68.p.S(arrayList2.subList(i, arrayList2.indexOf(bbVar)));
                                                    while (true) {
                                                        listIterator = ((p52.bm) itS).CG;
                                                        if (listIterator.hasPrevious()) {
                                                            b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                        }
                                                    }
                                                } else {
                                                    b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                                    Destination destinationK2 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                                    f23.b8 b8Var4 = f23.b8.B;
                                                    b6Var.J(new l04.d6(destinationK2, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                                }
                                            } while (!((Boolean) gVar.invoke(next)).booleanValue());
                                            bbVar = (l04.bb) next;
                                            if (bbVar != null) {
                                                b6Var.J(new l04.d8(bbVar.B, true));
                                                ArrayList arrayList3 = fqVarV.H;
                                                itS = c68.p.S(arrayList3.subList(i, arrayList3.indexOf(bbVar)));
                                                while (true) {
                                                    listIterator = ((p52.bm) itS).CG;
                                                    if (listIterator.hasPrevious()) {
                                                        b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                    }
                                                }
                                            } else {
                                                b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                                Destination destinationK3 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                                f23.b8 b8Var5 = f23.b8.B;
                                                b6Var.J(new l04.d6(destinationK3, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                            }
                                        } else {
                                            b6Var.J(ddVar);
                                            Destination destinationK4 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                            f23.b8 b8Var6 = f23.b8.B;
                                            b6Var.J(new l04.d6(destinationK4, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                        }
                                    }
                                }
                            }
                        }
                        z = true;
                    } while (kVar == null);
                    if (kVar != null) {
                        obj2 = kVar.CG;
                        if (!p70.q.H(cpVar2.L(), obj2)) {
                            Destination destination3 = (Destination) obj2;
                            l04.fk fkVar2 = (l04.fk) kVar.CF;
                            b6Var.J(new l04.d6(destination3, fkVar2 != null ? fkVar2.B : null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                        }
                    } else {
                        destinationL = cpVar2.L();
                        byte b710 = 1;
                        if (destinationL != null) {
                            xg.R(gsVar, b6Var, c70.k8.INCOMING_SHARE);
                            if (str3 != null ? str3.equals(l60.d.J(strB38)) : false) {
                                ntVar = new nt(fbVar, (byte) 6);
                                zBP = b06.l.BP(fqVarV.H, ntVar, fbVar, new c17.d(strB38, (byte) 28));
                                gVar = fbVar;
                                if (zBP) {
                                    gVar = ntVar;
                                }
                                if (zBooleanValue) {
                                    arrayList = fqVarV.H;
                                    size = arrayList.size();
                                    i = 0;
                                    i24 = 0;
                                    while (true) {
                                        if (i24 < size) {
                                            Object obj16 = arrayList.get(i24);
                                            i24++;
                                            bbVar2 = (l04.bb) obj16;
                                            if (((Boolean) gVar.invoke(bbVar2)).booleanValue()) {
                                            }
                                        } else {
                                            i = -1;
                                        }
                                        i++;
                                    }
                                    if (i >= 0) {
                                        b6Var.J(ddVar);
                                        it = p52.b2.BT(fqVarV.H, i).iterator();
                                        do {
                                            next = null;
                                            if (it.hasNext()) {
                                                next = it.next();
                                            }
                                            bbVar = (l04.bb) next;
                                            if (bbVar != null) {
                                                b6Var.J(new l04.d8(bbVar.B, true));
                                                ArrayList arrayList4 = fqVarV.H;
                                                itS = c68.p.S(arrayList4.subList(i, arrayList4.indexOf(bbVar)));
                                                while (true) {
                                                    listIterator = ((p52.bm) itS).CG;
                                                    if (listIterator.hasPrevious()) {
                                                        b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                    }
                                                }
                                            } else {
                                                b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                                Destination destinationK5 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                                f23.b8 b8Var7 = f23.b8.B;
                                                b6Var.J(new l04.d6(destinationK5, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                            }
                                        } while (!((Boolean) gVar.invoke(next)).booleanValue());
                                        bbVar = (l04.bb) next;
                                        if (bbVar != null) {
                                            b6Var.J(new l04.d8(bbVar.B, true));
                                            ArrayList arrayList5 = fqVarV.H;
                                            itS = c68.p.S(arrayList5.subList(i, arrayList5.indexOf(bbVar)));
                                            while (true) {
                                                listIterator = ((p52.bm) itS).CG;
                                                if (listIterator.hasPrevious()) {
                                                    b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                }
                                            }
                                        } else {
                                            b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                            Destination destinationK6 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                            f23.b8 b8Var8 = f23.b8.B;
                                            b6Var.J(new l04.d6(destinationK6, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                        }
                                    } else {
                                        b6Var.J(ddVar);
                                        Destination destinationK7 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                        f23.b8 b8Var9 = f23.b8.B;
                                        b6Var.J(new l04.d6(destinationK7, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                    }
                                } else {
                                    b6Var.J(ddVar);
                                    Destination destinationK8 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                    f23.b8 b8Var10 = f23.b8.B;
                                    b6Var.J(new l04.d6(destinationK8, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                }
                            } else {
                                ntVar = new nt(fbVar, (byte) 6);
                                zBP = b06.l.BP(fqVarV.H, ntVar, fbVar, new c17.d(strB38, (byte) 28));
                                gVar = fbVar;
                                if (zBP) {
                                    gVar = ntVar;
                                }
                                if (zBooleanValue) {
                                    arrayList = fqVarV.H;
                                    size = arrayList.size();
                                    i = 0;
                                    i24 = 0;
                                    while (true) {
                                        if (i24 < size) {
                                            Object obj17 = arrayList.get(i24);
                                            i24++;
                                            bbVar2 = (l04.bb) obj17;
                                            if (((Boolean) gVar.invoke(bbVar2)).booleanValue()) {
                                            }
                                        } else {
                                            i = -1;
                                        }
                                        i++;
                                    }
                                    if (i >= 0) {
                                        b6Var.J(ddVar);
                                        it = p52.b2.BT(fqVarV.H, i).iterator();
                                        do {
                                            next = null;
                                            if (it.hasNext()) {
                                                next = it.next();
                                            }
                                            bbVar = (l04.bb) next;
                                            if (bbVar != null) {
                                                b6Var.J(new l04.d8(bbVar.B, true));
                                                ArrayList arrayList6 = fqVarV.H;
                                                itS = c68.p.S(arrayList6.subList(i, arrayList6.indexOf(bbVar)));
                                                while (true) {
                                                    listIterator = ((p52.bm) itS).CG;
                                                    if (listIterator.hasPrevious()) {
                                                        b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                    }
                                                }
                                            } else {
                                                b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                                Destination destinationK9 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                                f23.b8 b8Var11 = f23.b8.B;
                                                b6Var.J(new l04.d6(destinationK9, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                            }
                                        } while (!((Boolean) gVar.invoke(next)).booleanValue());
                                        bbVar = (l04.bb) next;
                                        if (bbVar != null) {
                                            b6Var.J(new l04.d8(bbVar.B, true));
                                            ArrayList arrayList7 = fqVarV.H;
                                            itS = c68.p.S(arrayList7.subList(i, arrayList7.indexOf(bbVar)));
                                            while (true) {
                                                listIterator = ((p52.bm) itS).CG;
                                                if (listIterator.hasPrevious()) {
                                                    b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                }
                                            }
                                        } else {
                                            b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                            Destination destinationK10 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                            f23.b8 b8Var12 = f23.b8.B;
                                            b6Var.J(new l04.d6(destinationK10, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                        }
                                    } else {
                                        b6Var.J(ddVar);
                                        Destination destinationK11 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                        f23.b8 b8Var13 = f23.b8.B;
                                        b6Var.J(new l04.d6(destinationK11, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                    }
                                } else {
                                    b6Var.J(ddVar);
                                    Destination destinationK12 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                    f23.b8 b8Var14 = f23.b8.B;
                                    b6Var.J(new l04.d6(destinationK12, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                }
                            }
                        } else {
                            xg.R(gsVar, b6Var, c70.k8.INCOMING_SHARE);
                            if (str3 != null ? str3.equals(l60.d.J(strB38)) : false) {
                                ntVar = new nt(fbVar, (byte) 6);
                                zBP = b06.l.BP(fqVarV.H, ntVar, fbVar, new c17.d(strB38, (byte) 28));
                                gVar = fbVar;
                                if (zBP) {
                                    gVar = ntVar;
                                }
                                if (zBooleanValue) {
                                    arrayList = fqVarV.H;
                                    size = arrayList.size();
                                    i = 0;
                                    i24 = 0;
                                    while (true) {
                                        if (i24 < size) {
                                            Object obj18 = arrayList.get(i24);
                                            i24++;
                                            bbVar2 = (l04.bb) obj18;
                                            if (((Boolean) gVar.invoke(bbVar2)).booleanValue()) {
                                            }
                                        } else {
                                            i = -1;
                                        }
                                        i++;
                                    }
                                    if (i >= 0) {
                                        b6Var.J(ddVar);
                                        it = p52.b2.BT(fqVarV.H, i).iterator();
                                        do {
                                            next = null;
                                            if (it.hasNext()) {
                                                next = it.next();
                                            }
                                            bbVar = (l04.bb) next;
                                            if (bbVar != null) {
                                                b6Var.J(new l04.d8(bbVar.B, true));
                                                ArrayList arrayList8 = fqVarV.H;
                                                itS = c68.p.S(arrayList8.subList(i, arrayList8.indexOf(bbVar)));
                                                while (true) {
                                                    listIterator = ((p52.bm) itS).CG;
                                                    if (listIterator.hasPrevious()) {
                                                        b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                    }
                                                }
                                            } else {
                                                b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                                Destination destinationK13 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                                f23.b8 b8Var15 = f23.b8.B;
                                                b6Var.J(new l04.d6(destinationK13, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                            }
                                        } while (!((Boolean) gVar.invoke(next)).booleanValue());
                                        bbVar = (l04.bb) next;
                                        if (bbVar != null) {
                                            b6Var.J(new l04.d8(bbVar.B, true));
                                            ArrayList arrayList9 = fqVarV.H;
                                            itS = c68.p.S(arrayList9.subList(i, arrayList9.indexOf(bbVar)));
                                            while (true) {
                                                listIterator = ((p52.bm) itS).CG;
                                                if (listIterator.hasPrevious()) {
                                                    b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                }
                                            }
                                        } else {
                                            b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                            Destination destinationK14 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                            f23.b8 b8Var16 = f23.b8.B;
                                            b6Var.J(new l04.d6(destinationK14, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                        }
                                    } else {
                                        b6Var.J(ddVar);
                                        Destination destinationK15 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                        f23.b8 b8Var17 = f23.b8.B;
                                        b6Var.J(new l04.d6(destinationK15, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                    }
                                } else {
                                    b6Var.J(ddVar);
                                    Destination destinationK16 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                    f23.b8 b8Var18 = f23.b8.B;
                                    b6Var.J(new l04.d6(destinationK16, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                }
                            } else {
                                ntVar = new nt(fbVar, (byte) 6);
                                zBP = b06.l.BP(fqVarV.H, ntVar, fbVar, new c17.d(strB38, (byte) 28));
                                gVar = fbVar;
                                if (zBP) {
                                    gVar = ntVar;
                                }
                                if (zBooleanValue) {
                                    arrayList = fqVarV.H;
                                    size = arrayList.size();
                                    i = 0;
                                    i24 = 0;
                                    while (true) {
                                        if (i24 < size) {
                                            Object obj19 = arrayList.get(i24);
                                            i24++;
                                            bbVar2 = (l04.bb) obj19;
                                            if (((Boolean) gVar.invoke(bbVar2)).booleanValue()) {
                                            }
                                        } else {
                                            i = -1;
                                        }
                                        i++;
                                    }
                                    if (i >= 0) {
                                        b6Var.J(ddVar);
                                        it = p52.b2.BT(fqVarV.H, i).iterator();
                                        do {
                                            next = null;
                                            if (it.hasNext()) {
                                                next = it.next();
                                            }
                                            bbVar = (l04.bb) next;
                                            if (bbVar != null) {
                                                b6Var.J(new l04.d8(bbVar.B, true));
                                                ArrayList arrayList10 = fqVarV.H;
                                                itS = c68.p.S(arrayList10.subList(i, arrayList10.indexOf(bbVar)));
                                                while (true) {
                                                    listIterator = ((p52.bm) itS).CG;
                                                    if (listIterator.hasPrevious()) {
                                                        b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                    }
                                                }
                                            } else {
                                                b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                                Destination destinationK17 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                                f23.b8 b8Var19 = f23.b8.B;
                                                b6Var.J(new l04.d6(destinationK17, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                            }
                                        } while (!((Boolean) gVar.invoke(next)).booleanValue());
                                        bbVar = (l04.bb) next;
                                        if (bbVar != null) {
                                            b6Var.J(new l04.d8(bbVar.B, true));
                                            ArrayList arrayList11 = fqVarV.H;
                                            itS = c68.p.S(arrayList11.subList(i, arrayList11.indexOf(bbVar)));
                                            while (true) {
                                                listIterator = ((p52.bm) itS).CG;
                                                if (listIterator.hasPrevious()) {
                                                    b6Var.J(new l04.d7(((l04.bb) listIterator.previous()).B, 4));
                                                }
                                            }
                                        } else {
                                            b6Var.J(new l04.d8(((l04.bb) fqVarV.H.get(i)).B, false));
                                            Destination destinationK18 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                            f23.b8 b8Var110 = f23.b8.B;
                                            b6Var.J(new l04.d6(destinationK18, "code", (l04.bf) null, true, (l04.d0) null, false, 0, false, false, 1012));
                                        }
                                    } else {
                                        b6Var.J(ddVar);
                                        Destination destinationK19 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                        f23.b8 b8Var111 = f23.b8.B;
                                        b6Var.J(new l04.d6(destinationK19, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                    }
                                } else {
                                    b6Var.J(ddVar);
                                    Destination destinationK110 = d55.ff.K(zBP, rVar, strB38, b55Var);
                                    f23.b8 b8Var112 = f23.b8.B;
                                    b6Var.J(new l04.d6(destinationK110, "code", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                                }
                            }
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                d77.fs fsVar = (d77.fs) obj14;
                c0.k kVar4 = (c0.k) obj13;
                String str4 = (String) obj12;
                String str5 = (String) obj11;
                final d77.g2 g2Var = (d77.g2) obj6;
                final d77.g2 g2Var2 = (d77.g2) obj5;
                d44.cv cvVar = new d44.cv((Object) kVar4, obj9, (Object) fsVar, obj8, obj10, obj3, obj7, (byte) 4);
                final byte b88 = 0;
                d77.f3 f3Var = new d77.f3(fsVar, new m(g2Var, kVar4, str4, (Uri) obj4, cvVar, (byte) 9), new p69.b() { // from class: d77.fv
                    @Override // p69.b
                    public final Object invoke() {
                        byte b100 = b88;
                        p51.b2 b2Var = p51.b2.B;
                        g2 g2Var3 = g2Var;
                        switch (b100) {
                            case 0:
                                c0.j jVar = g2Var3.B;
                                if (jVar != null) {
                                    jVar.C();
                                }
                                g2Var3.B = null;
                                break;
                            default:
                                c0.j jVar2 = g2Var3.B;
                                if (jVar2 != null) {
                                    jVar2.C();
                                }
                                g2Var3.B = null;
                                break;
                        }
                        return b2Var;
                    }
                });
                final byte b100 = 1;
                d77.f3 f3Var2 = new d77.f3(fsVar, new d3.br(g2Var2, kVar4, str5, cvVar, (byte) 16), new p69.b() { // from class: d77.fv
                    @Override // p69.b
                    public final Object invoke() {
                        byte b101 = b100;
                        p51.b2 b2Var = p51.b2.B;
                        g2 g2Var3 = g2Var2;
                        switch (b101) {
                            case 0:
                                c0.j jVar = g2Var3.B;
                                if (jVar != null) {
                                    jVar.C();
                                }
                                g2Var3.B = null;
                                break;
                            default:
                                c0.j jVar2 = g2Var3.B;
                                if (jVar2 != null) {
                                    jVar2.C();
                                }
                                g2Var3.B = null;
                                break;
                        }
                        return b2Var;
                    }
                });
                d77.g0.C(kVar4, str4, f3Var);
                d77.g0.C(kVar4, str5, f3Var2);
                return new d77.fz(kVar4, str4, f3Var, str5, f3Var2);
            case 3:
                n00.d dVar3 = (n00.d) obj14;
                e73.r rVar2 = (e73.r) obj13;
                p51.k kVar5 = (p51.k) obj12;
                g12.j jVar = (g12.j) obj11;
                i02.gv gvVar = (i02.gv) obj10;
                f62.bl blVar = (f62.bl) obj9;
                f62.c0 c0Var = (f62.c0) obj8;
                q20.s sVar = (q20.s) obj7;
                List list2 = (List) obj6;
                f62.c2 c2Var = (f62.c2) obj4;
                d47.bw bwVar = (d47.bw) obj5;
                p51.h hVar = (p51.h) obj3;
                f78.b6 b6Var2 = (f78.b6) obj;
                g16.b0 b0Var2 = f62.c4.B;
                String str6 = (String) rVar2.B;
                q20.bf bfVarB1 = i3.b.B1(null, str6, b6Var2.CF);
                if (bfVarB1 != null) {
                    return new f62.bq(bfVarB1, kVar5, f78.bd.B(str6), b6Var2, rVar2, jVar, gvVar, blVar, c0Var, sVar, dVar3, list2, c2Var, bwVar, hVar);
                }
                return null;
            default:
                j86.p pVar2 = (j86.p) obj14;
                p90.b4 b4Var = (p90.b4) obj7;
                Context context = (Context) obj6;
                d83.g gVar2 = (d83.g) obj4;
                return new j86.h(pVar2, (g12.z) obj13, (p93.cf) obj12, new j86.bx((d59.h) obj10, (d59.p) obj9, (g73.b) obj8, null), new c79(pVar2, b4Var, context, (g21.k) obj5, gVar2, (p69.b) obj3, (byte) 3), new nv(b4Var, context, gVar2, (byte) 12), (e37.c6) obj11, (p69.b) obj);
        }
    }

    public /* synthetic */ fx(j86.p pVar, g12.z zVar, p93.cf cfVar, e37.c6 c6Var, d59.h hVar, d59.p pVar2, g73.b bVar, p90.b4 b4Var, Context context, g21.k kVar, d83.g gVar, p69.b bVar2) {
        this.CF = (byte) 4;
        this.CH = pVar;
        this.CJ = zVar;
        this.CK = cfVar;
        this.CL = c6Var;
        this.CM = hVar;
        this.CN = pVar2;
        this.CP = bVar;
        this.JX = b4Var;
        this.JZ = context;
        this.K1 = kVar;
        this.K0 = gVar;
        this.CG = bVar2;
    }

    public /* synthetic */ fx(n00.d dVar, e73.r rVar, p51.k kVar, g12.j jVar, i02.gv gvVar, f62.bl blVar, f62.c0 c0Var, q20.s sVar, List list, f62.c2 c2Var, d47.bw bwVar, p51.h hVar, String str, String str2) {
        this.CF = (byte) 3;
        this.CH = dVar;
        this.CJ = rVar;
        this.CK = kVar;
        this.CL = jVar;
        this.CM = gvVar;
        this.CN = blVar;
        this.CP = c0Var;
        this.JX = sVar;
        this.JZ = list;
        this.K0 = c2Var;
        this.K1 = bwVar;
        this.CG = hVar;
    }

    public /* synthetic */ fx(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
        this.CM = obj5;
        this.CN = obj6;
        this.CP = obj7;
        this.JX = obj8;
        this.JZ = obj9;
        this.K0 = obj10;
        this.K1 = obj11;
        this.CG = c6Var;
    }
}
