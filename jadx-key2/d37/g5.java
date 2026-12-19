package d37;

import d54.bp7;
import j83.w4;
import j84.bf2;
import j84.bf3;
import j84.bf4;
import j84.bn0;
import j84.ck0;
import j84.t4;
import j84.t9;
import j84.z6;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class g5 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 0;
    public boolean CJ;
    public final /* synthetic */ h9.c6 CK;
    public final /* synthetic */ h9.c6 CL;
    public final /* synthetic */ h9.c6 CM;
    public final /* synthetic */ h9.c6 CN;
    public Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;
    public final /* synthetic */ Object K4;
    public final /* synthetic */ Object K5;
    public final /* synthetic */ Object K6;
    public final /* synthetic */ Object K7;
    public final /* synthetic */ Object K8;
    public final /* synthetic */ Object K9;
    public final /* synthetic */ Object KB;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(t9 t9Var, ck0 ck0Var, l4.c cVar, t4 t4Var, boolean z, p69.j jVar, bn0 bn0Var, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, p69.g gVar, p69.g gVar2, p69.g gVar3, p69.b bVar, p69.b bVar2, k61.cc ccVar, z6 z6Var, p69.b bVar3) {
        super(2, null);
        this.CP = t9Var;
        this.JX = ck0Var;
        this.JZ = cVar;
        this.K0 = t4Var;
        this.CJ = z;
        this.K1 = jVar;
        this.K2 = bn0Var;
        this.CK = c6Var;
        this.CL = c6Var2;
        this.CM = c6Var3;
        this.CN = c6Var4;
        this.K3 = gVar;
        this.K4 = gVar2;
        this.K5 = gVar3;
        this.K6 = bVar;
        this.K7 = bVar2;
        this.K8 = ccVar;
        this.K9 = z6Var;
        this.KB = bVar3;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x008c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:50:0x0125  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        d9 d9Var;
        p69.g gVar;
        p69.j jVar;
        Object bf2Var;
        String strBG;
        Iterator it;
        byte b = this.CH;
        Object obj2 = this.KB;
        Object obj3 = this.K9;
        Object obj4 = this.K8;
        Object obj5 = this.K7;
        Object obj6 = this.K6;
        Object obj7 = this.K5;
        Object obj8 = this.K4;
        Object obj9 = this.K3;
        Object obj10 = this.K0;
        Object obj11 = this.JZ;
        Object obj12 = this.K1;
        p51.b2 b2Var = p51.b2.B;
        Object obj13 = this.K2;
        Object obj14 = this.JX;
        switch (b) {
            case 0:
                h59.g gVar2 = (h59.g) obj9;
                h59.d dVar = (h59.d) obj8;
                p51.j.F(obj);
                boolean z = this.CJ;
                h9.c6 c6Var = this.CM;
                h9.c6 c6Var2 = this.CL;
                h9.c6 c6Var3 = this.CK;
                if (z) {
                    d9Var = (d9) this.CP;
                } else {
                    d9Var = (d9) c6Var3.getValue();
                    bp7 bp7Var = d9Var != null ? d9Var.B : null;
                    if (d9Var == null || (gVar = d9Var.C) == null) {
                        gVar = g3.CF;
                    }
                    c62.b6 b6Var = new c62.b6((Object) c6Var2, (Object) c6Var, (byte) 3);
                    this.CP = d9Var;
                    this.CJ = true;
                    obj = q33.k.BK(bp7Var, gVar, b6Var, new c67.bl(this, (byte) 16));
                    p59.b bVar = p59.b.CF;
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                if (((d44.fm) obj) == d44.fm.CG && gVar2.M(dVar) && d9Var != null && (jVar = d9Var.D) != null && ((Boolean) jVar.invoke(dVar.JX, dVar.K2)).booleanValue()) {
                    gVar2.P(dVar);
                    return b2Var;
                }
                gm.P((d44.p) obj4, (d44.fp) obj7, (g20.b) obj3, gVar2, this.CN, (h9.c6) obj14, (h9.c6) obj11, (h9.c6) obj10, (h9.c6) obj12, (h9.c6) obj13, c6Var3, c6Var2, c6Var, (h9.cf) obj2, (p70.b7) obj6, (p90.b8) obj5, false);
                return b2Var;
            default:
                final bn0 bn0Var = (bn0) obj13;
                p69.j jVar2 = (p69.j) obj12;
                boolean z8 = this.CJ;
                ck0 ck0Var = (ck0) obj14;
                t9 t9Var = (t9) this.CP;
                p51.j.F(obj);
                List list = (List) this.CK.getValue();
                h9.c6 c6Var4 = this.CL;
                boolean zBooleanValue = ((Boolean) c6Var4.getValue()).booleanValue();
                j84.q qVar = j84.q.CH;
                j84.s sVar = j84.s.CH;
                Object rVar = sVar;
                if (!zBooleanValue) {
                    if (list == null || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                strBG = t9Var.D;
                                if (strBG == null) {
                                    strBG = j77.f6.BG(list, t9Var.F, t9Var.G);
                                } else {
                                    if (list == null && list.isEmpty()) {
                                        strBG = null;
                                    } else {
                                        it = list.iterator();
                                        do {
                                            if (!it.hasNext()) {
                                                strBG = null;
                                            }
                                        } while (!((j78.gw) it.next()).getKey().equals(strBG));
                                    }
                                    if (strBG == null) {
                                        strBG = j77.f6.BG(list, t9Var.F, t9Var.G);
                                    }
                                }
                                if (strBG != null) {
                                    rVar = new j84.r(strBG);
                                }
                            } else if (((j78.gw) it2.next()).getKey().equals(t9Var.C)) {
                                rVar = qVar;
                            }
                        }
                    } else {
                        strBG = t9Var.D;
                        if (strBG == null) {
                            strBG = j77.f6.BG(list, t9Var.F, t9Var.G);
                        } else {
                            if (list == null) {
                                it = list.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        strBG = null;
                                    }
                                } while (!((j78.gw) it.next()).getKey().equals(strBG));
                            } else {
                                it = list.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        strBG = null;
                                    }
                                } while (!((j78.gw) it.next()).getKey().equals(strBG));
                            }
                            if (strBG == null) {
                                strBG = j77.f6.BG(list, t9Var.F, t9Var.G);
                            }
                        }
                        if (strBG != null) {
                            rVar = new j84.r(strBG);
                        }
                    }
                }
                final List listC0 = p52.t.C0(new w4[]{((p69.b) this.CM.getValue()).invoke(), ck0Var.J.C()});
                boolean z10 = t9Var.H;
                Object obj15 = t9Var.J;
                String str = t9Var.C;
                final boolean z11 = false;
                if (z10 && ((l4.c) obj11).B() == 2) {
                    z11 = true;
                }
                boolean z12 = t9Var.K;
                h9.c6 c6Var5 = this.CN;
                if (z12 && (!z11 || ((t4) obj10).D.contains(str))) {
                    if (!z8) {
                        jVar2.invoke(obj15, str);
                    }
                    c6Var5.setValue(null);
                    return b2Var;
                }
                boolean z13 = obj15 instanceof j78.bv;
                boolean zEquals = rVar.equals(qVar);
                bf4 bf4Var = bf4.CH;
                bf3 bf3Var = bf3.CH;
                if (zEquals) {
                    if (z8 || z11) {
                        bf2Var = new bf2(str);
                    } else {
                        bf2Var = bf3Var;
                        if (!z13) {
                            bf2Var = new bf2(str);
                        }
                    }
                } else {
                    if (!(rVar instanceof j84.r)) {
                        boolean zEquals2 = rVar.equals(sVar);
                        bf2Var = bf4Var;
                        if (!zEquals2) {
                            o80.k.X();
                        }
                        return null;
                    }
                    bf2Var = new bf2(((j84.r) rVar).B);
                }
                if (bf2Var.equals(bf3Var)) {
                    jVar2.invoke(obj15, str);
                } else if (bf2Var instanceof bf2) {
                    final int iH = ck0Var.H(listC0);
                    final int i = bn0Var.BZ;
                    final p69.g gVar3 = (p69.g) obj9;
                    final p69.g gVar4 = (p69.g) obj8;
                    final p69.g gVar5 = (p69.g) obj7;
                    final p69.b bVar2 = (p69.b) obj6;
                    final ck0 ck0Var2 = (ck0) obj14;
                    final p69.b bVar3 = (p69.b) obj5;
                    final k61.cc ccVar = (k61.cc) obj4;
                    final bf2 bf2Var2 = (bf2) bf2Var;
                    bn0Var.BG(new p69.b() { // from class: j84.c84
                        @Override // p69.b
                        public final Object invoke() {
                            final bf2 bf2Var3 = bf2Var2;
                            List listS = p52.v.S(bf2Var3.B);
                            final boolean z14 = z11;
                            final p69.g gVar6 = gVar3;
                            p69.g gVar7 = z14 ? gVar6 : gVar4;
                            final bn0 bn0Var2 = bn0Var;
                            final p69.b bVar4 = bVar2;
                            final ck0 ck0Var3 = ck0Var2;
                            final List list2 = listC0;
                            final int i24 = iH;
                            final int i39 = i;
                            final p69.b bVar5 = bVar3;
                            final k61.cc ccVar2 = ccVar;
                            p69.g gVar8 = new p69.g() { // from class: j84.c85
                                @Override // p69.g
                                public final Object invoke(Object obj16) {
                                    boolean zBooleanValue2 = ((Boolean) obj16).booleanValue();
                                    bn0 bn0Var3 = bn0Var2;
                                    bf2 bf2Var4 = bf2Var3;
                                    if (zBooleanValue2 && z14 && bn0Var3.BF()) {
                                        List listS2 = p52.v.S(bf2Var4.B);
                                        c26.b5 b5Var = new c26.b5((byte) 13);
                                        c61 c61Var = new c61(bn0Var3, i39, bVar5, (byte) 2);
                                        c26.b5 b5Var2 = new c26.b5((byte) 13);
                                        bn0Var3.P(listS2, gVar6, b5Var, bVar4, c61Var, new d37.db((byte) 26), b5Var2);
                                    }
                                    c71 c71Var = new c71(bn0Var3, bf2Var4, (byte) 6);
                                    if (!zBooleanValue2 || !ccVar2.BD()) {
                                        c71Var = null;
                                    }
                                    ck0Var3.G(list2, c71Var, Integer.valueOf(i24));
                                    return p51.b2.B;
                                }
                            };
                            p69.g gVar9 = gVar5;
                            return Boolean.valueOf(bn0.N(bn0Var2, null, listS, gVar7, null, z14, false, null, false, false, true, false, gVar9, null, null, false, null, null, gVar8, null, null, 0L, null, false, new i98.c7(z14, gVar9, bf2Var3, (byte) 23), 33289704));
                        }
                    });
                } else {
                    if (!bf2Var.equals(bf4Var)) {
                        o80.k.X();
                        return null;
                    }
                    int iH2 = ck0Var.H(listC0);
                    z6 z6Var = (z6) obj3;
                    p69.b bVar4 = (p69.b) obj2;
                    boolean z14 = bn0Var.B1;
                    bn0Var.B1 = true;
                    try {
                        z6Var.K((((Boolean) c6Var4.getValue()).booleanValue() && p70.q.H(bVar4.invoke(), "no card's sentence")) ? "no card's sentence" : null, "no card's button", z11, new h50.b2((Object) ck0Var, (Object) listC0, iH2, (byte) 15));
                        bn0Var.B1 = z14;
                    } catch (Throwable th) {
                        bn0Var.B1 = z14;
                        throw th;
                    }
                }
                c6Var5.setValue(null);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(h9.c6 c6Var, h59.g gVar, h59.d dVar, h9.c6 c6Var2, h9.c6 c6Var3, d44.fp fpVar, h9.c6 c6Var4, p70.b7 b7Var, p90.b8 b8Var, d44.p pVar, g20.b bVar, h9.c6 c6Var5, h9.c6 c6Var6, h9.c6 c6Var7, h9.c6 c6Var8, h9.c6 c6Var9, h9.cf cfVar) {
        super(2, null);
        this.CK = c6Var;
        this.K3 = gVar;
        this.K4 = dVar;
        this.CL = c6Var2;
        this.CM = c6Var3;
        this.K5 = fpVar;
        this.CN = c6Var4;
        this.K6 = b7Var;
        this.K7 = b8Var;
        this.K8 = pVar;
        this.K9 = bVar;
        this.JX = c6Var5;
        this.JZ = c6Var6;
        this.K0 = c6Var7;
        this.K1 = c6Var8;
        this.K2 = c6Var9;
        this.KB = cfVar;
    }
}
