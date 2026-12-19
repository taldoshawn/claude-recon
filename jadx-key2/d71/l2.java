package d71;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d98.sm;
import f36.b10;
import f36.bc3;
import f36.w8;
import f36.x5;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l2 implements p69.k {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ h9.c6 CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;

    public /* synthetic */ l2(h14.gw gwVar, boolean z, p69.j jVar, p69.k kVar, d68.c8 c8Var, boolean z8, h9.c6 c6Var, boolean z10, qg qgVar, d68.fc fcVar, p69.b bVar, h9.c6 c6Var2) {
        this.CM = gwVar;
        this.CG = z;
        this.CN = jVar;
        this.CP = kVar;
        this.JX = c8Var;
        this.CJ = z8;
        this.CK = c6Var;
        this.CL = z10;
        this.K0 = qgVar;
        this.K1 = fcVar;
        this.CH = bVar;
        this.JZ = c6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:141:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:152:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:154:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:160:0x0605  */
    /* JADX WARN: Code duplicated, block: B:201:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x03d6  */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        final j6.w wVarB;
        String strB;
        final i9.d dVarG;
        j6.w wVarZ;
        final boolean z8;
        final boolean z10;
        final boolean z11;
        g82.m mVar;
        final g82.m mVar2;
        boolean z12;
        final i9.d dVarG2;
        final i9.d dVarG3;
        Object objL;
        j6.w wVarC;
        byte b = this.CF;
        Object obj4 = h9.l.B;
        p51.b2 b2Var = p51.b2.B;
        Object obj5 = this.K1;
        Object obj6 = this.K0;
        Object obj7 = this.JZ;
        Object obj8 = this.JX;
        Object obj9 = this.CP;
        Object obj10 = this.CN;
        Object obj11 = this.CM;
        byte b44 = 0;
        switch (b) {
            case 0:
                h14.gw gwVar = (h14.gw) obj11;
                final p69.j jVar = (p69.j) obj10;
                p69.k kVar = (p69.k) obj9;
                d68.c8 c8Var = (d68.c8) obj8;
                final qg qgVar = (qg) obj6;
                final d68.fc fcVar = (d68.fc) obj5;
                final h9.c6 c6Var = (h9.c6) obj7;
                final n6 n6Var = (n6) obj;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                q qVar = n6Var.D;
                d68.c8 c8Var2 = n6Var.C;
                if (!g51.d.J6(mVar3, g51.d.H4(mVar3, n6Var, iIntValue, iIntValue))) {
                    ((h9.bf) mVar3).C4();
                    return b2Var;
                }
                final r5 r5VarBV = g3.BV(n6Var.BG, mVar3);
                h9.c6 c6Var2 = this.CK;
                k3.c1 c1Var = (k3.c1) c6Var2.getValue();
                final boolean z13 = this.CG;
                if (c1Var == null) {
                    c1Var = null;
                    if (gwVar == h14.gw.CF && !z13) {
                        c1Var = h14.g1.C;
                    }
                }
                if (r5VarBV == null) {
                    h9.bf bfVar = (h9.bf) mVar3;
                    bfVar.CD(1626460464);
                    bfVar.Z(false);
                    wVarB = null;
                } else {
                    h9.bf bfVar2 = (h9.bf) mVar3;
                    bfVar2.CD(-1610101519);
                    if (!z13) {
                        z = ((k3.c1) c6Var2.getValue()) != null;
                    }
                    wVarB = r5VarBV.B(c1Var, z, bfVar2, 0);
                    bfVar2.Z(false);
                }
                if (wVarB == null) {
                    wVarB = j6.s.CF;
                }
                h9.bf bfVar3 = (h9.bf) mVar3;
                final p69.b bVar = (p69.b) g51.r.C(bfVar3, bfVar3.L(r5VarBV), new lc(r5VarBV, (byte) 0));
                h9.cr crVar = d68.t.B;
                if (bfVar3.Q(crVar) == null) {
                    bfVar3.CD(1626874717);
                    bfVar3.Z(false);
                    bfVar3.CD(1627210014);
                    if (bfVar3.Q(d68.t.C) == null) {
                        bfVar3.CD(1627210013);
                        bfVar3.Z(false);
                        bfVar3.Z(false);
                        final p69.j jVarL = n6Var.L();
                        Set set = d68.f9.B;
                        if (c8Var2.equals(d68.c1.INSTANCE)) {
                            strB = n6Var.B.C.JZ.B();
                        } else if ((c8Var2 instanceof d68.c5) || (c8Var2 instanceof d68.c7) || (c8Var2 instanceof d68.c0) || c8Var2.equals(d68.c6.INSTANCE) || (c8Var2 instanceof d68.c2) || (c8Var2 instanceof d68.c4)) {
                            strB = null;
                        } else {
                            o80.k.X();
                        }
                        p69.j dVar = jVarL;
                        if (strB != null) {
                            dVar = jVarL == null ? new i9.d(1746159325, new d52.b6(strB, (byte) 5), true) : new i9.d(1922451005, new ll(b44, strB, dVar), true);
                        }
                        if (dVar == null) {
                            bfVar3.CD(1627471684);
                            bfVar3.Z(false);
                            dVarG = null;
                        } else {
                            bfVar3.CD(1627471685);
                            dVarG = i9.k.G(-586751284, new lh(r5VarBV, dVar, b44), bfVar3);
                            bfVar3.Z(false);
                        }
                        String strN = n6Var.N(bfVar3);
                        p69.g gVar = (p69.g) bfVar3.Q(d68.dp.B);
                        boolean zL = bfVar3.L(strN) | bfVar3.L(gVar);
                        Object objBV = bfVar3.BV();
                        if (zL || objBV == obj4) {
                            objBV = (String) gVar.invoke(strN);
                            bfVar3.CQ(objBV);
                        }
                        final String str = (String) objBV;
                        if (bfVar3.Q(crVar) == null) {
                            bfVar3.CD(1627919227);
                            bfVar3.Z(false);
                            bfVar3.CD(-1610043876);
                            bfVar3.CD(-1610050910);
                            bfVar3.CD(-1610053165);
                            j6.w wVarD = n6Var.D(bfVar3, 6);
                            bfVar3.Z(false);
                            j6.w wVarC2 = k56.h7.C(wVarD, null, bfVar3, 0, 1);
                            k51.d0 d0Var = (k51.d0) bfVar3.Q(hw.B);
                            if (d0Var == null) {
                                bfVar3.CD(545950561);
                                bfVar3.Z(false);
                                wVarZ = null;
                            } else {
                                bfVar3.CD(545950562);
                                bfVar3.CD(-1033174003);
                                j93.b4.B.getClass();
                                wVarZ = k51.l.Z(wVarC2, d0Var, k51.l.BS(j93.b3.F, bfVar3, 0), null, bfVar3, 0, 12);
                                bfVar3.Z(false);
                                bfVar3.Z(false);
                            }
                            if (wVarZ == null) {
                                wVarZ = wVarC2;
                            }
                            bfVar3.Z(false);
                            bfVar3.CD(-1076725750);
                            bfVar3.Z(false);
                            bfVar3.Z(false);
                            boolean z14 = false;
                            if (((Boolean) ((p69.b) bfVar3.Q(d68.f4.B)).invoke()).booleanValue() && n6Var.J()) {
                                bfVar3.CD(-1610031182);
                                qk qkVar = (qk) bfVar3.Q(qp.B);
                                z14 = (qkVar != null ? qkVar.B() : null) == null;
                                bfVar3.Z(false);
                            } else {
                                bfVar3.CD(1628642147);
                                bfVar3.Z(false);
                            }
                            final p69.k kVar2 = (p69.k) bfVar3.Q(hw.C);
                            if (q6.F(n6Var, bfVar3) && z13) {
                                z8 = dVar == null;
                            }
                            if (z8) {
                                z10 = ((d69.cz) qVar.F.KK.getValue()) == d69.cz.CH;
                            }
                            int iM = n6Var.M();
                            d69.n nVar = d69.n.CM;
                            boolean z15 = true;
                            byte b56 = 1;
                            if (iM != 1) {
                                d69.f0 f0Var = qVar.F;
                                d69.cr crVar2 = ((d69.p) f0Var.KD.getValue()).J;
                                if (f0Var.B(nVar) == null) {
                                    crVar2 = null;
                                }
                                if (n6Var.H()) {
                                    crVar2 = null;
                                }
                                if (crVar2 == null) {
                                    bfVar3.CD(1629012312);
                                    bfVar3.Z(false);
                                } else {
                                    bfVar3.CD(-1610018670);
                                    z15 = bfVar3.Q(crVar) != null;
                                    bfVar3.Z(false);
                                }
                            } else {
                                bfVar3.CD(-1610018670);
                                if (bfVar3.Q(crVar) != null) {
                                }
                                bfVar3.Z(false);
                            }
                            if (z15 && !z14) {
                                z11 = z10 ? false : true;
                            }
                            if (z11) {
                                bfVar3.CD(1578312388);
                                mVar = new g82.m(3, (Object) null, i9.k.G(-1573071419, new d65.b3(str, wVarZ, b56), bfVar3));
                                bfVar3.Z(false);
                            } else {
                                bfVar3.CD(1683166130);
                                bfVar3.Z(false);
                                mVar = null;
                            }
                            if (mVar == null) {
                                bfVar3.CD(1629174173);
                                bfVar3.Z(false);
                                mVar2 = null;
                            } else {
                                bfVar3.CD(1629174174);
                                mVar2 = new g82.m(3, (Object) null, i9.k.G(-1640167065, new b63.k(r5VarBV, mVar, (byte) 17), bfVar3));
                                bfVar3.Z(false);
                            }
                            boolean z16 = jVar != null;
                            d69.f0 f0Var2 = qVar.F;
                            d69.fh fhVar = new d69.fh(f0Var2.B(d69.n.CJ), f0Var2.B(d69.n.CK));
                            if (fhVar.B == null && fhVar.C == null) {
                                fhVar = null;
                            }
                            if (n6Var.H()) {
                                fhVar = null;
                            }
                            d69.f8 f8Var = n6Var.S;
                            if (f8Var == null || !((Boolean) f8Var.J.getValue()).booleanValue() || qVar.B.R() != d69.fs.CG) {
                                f8Var = null;
                            }
                            if (f8Var == null && !z16 && !d68.f9.M(c8Var2) && !qVar.C.contains(d68.bg.ViewerShare) && (qVar.F.B(nVar) == null || n6Var.H())) {
                                Boolean boolB = qVar.F.B(d69.n.CN);
                                if (n6Var.H()) {
                                    boolB = null;
                                }
                                z12 = boolB != null;
                            }
                            final h14.hn hnVar = (fhVar != null || z12) ? h14.hn.CG : h14.g1.W;
                            final i9.d dVarG4 = i9.k.G(-1416830828, new d37.jf((Object) r5VarBV, (Object) n6Var, (Object) jVar, (Object) jVarL, (byte) 13), bfVar3);
                            byte b78 = 10;
                            final d47.d6 d6Var = new d47.d6(r5VarBV, wVarZ, b78);
                            Object objBV2 = bfVar3.BV();
                            if (objBV2 == obj4) {
                                objBV2 = h9.j.BH(Boolean.FALSE);
                                bfVar3.CQ(objBV2);
                            }
                            final h9.c6 c6Var3 = (h9.c6) objBV2;
                            if (kVar == null) {
                                bfVar3.CD(1630595678);
                                bfVar3.Z(false);
                                dVarG2 = null;
                            } else {
                                bfVar3.CD(1630595679);
                                dVarG2 = i9.k.G(-1207559701, new c27.b2(r5VarBV, c6Var3, kVar, b78), bfVar3);
                                bfVar3.Z(false);
                            }
                            if (kVar == null) {
                                bfVar3.CD(1631080487);
                                bfVar3.Z(false);
                                dVarG3 = null;
                            } else {
                                bfVar3.CD(1631080488);
                                dVarG3 = i9.k.G(558097636, new d47.d6(r5VarBV, kVar, (byte) 9), bfVar3);
                                bfVar3.Z(false);
                            }
                            boolean zB = k67.b1.B(bfVar3) | ((Boolean) bfVar3.Q(k67.r.B)).booleanValue();
                            d68.hc hcVar = (d68.hc) bfVar3.Q(d68.hf.B);
                            d68.fd fdVarB = hcVar != null ? hcVar.B(c8Var) : null;
                            final boolean z17 = this.CJ;
                            i9.d dVarG5 = i9.k.G(-2020827759, new ld(fdVarB, gwVar, zB, c6Var2, z17, r5VarBV, z13, this.CL, n6Var), bfVar3);
                            j93.b3 b3Var = j93.b4.B;
                            final boolean z18 = j93.b4.B(bfVar3).C;
                            h14.g1 g1Var = h14.g1.B;
                            final long jL = h14.g1.L(bfVar3);
                            final long jF3 = j93.b4.B(bfVar3).B.F3();
                            int iOrdinal = gwVar.ordinal();
                            final p69.b bVar2 = this.CH;
                            if (iOrdinal != 0) {
                                bfVar3.CD(-1609697636);
                                final d68.fd fdVar = fdVarB;
                                final p69.j jVar2 = dVar;
                                m9.J(z17, n6Var.G(), dVarG5, i9.k.G(-1940280275, new p69.l() { // from class: d71.lg
                                    /* JADX WARN: Code duplicated, block: B:26:0x00ad  */
                                    @Override // p69.l
                                    public final Object invoke(Object obj12, Object obj13, Object obj14, Object obj15) {
                                        g82.m mVar4;
                                        i9.d dVarG6;
                                        h23.bl blVar;
                                        boolean z19;
                                        boolean zBooleanValue;
                                        h14.f7 f7Var = (h14.f7) obj12;
                                        p69.k kVar3 = (p69.k) obj13;
                                        h9.m mVar5 = (h9.m) obj14;
                                        int iIntValue2 = ((Integer) obj15).intValue();
                                        int iG7 = g51.d.G7(mVar5, kVar3, iIntValue2, g51.d.H4(mVar5, f7Var, iIntValue2, iIntValue2));
                                        if (g51.d.JF(mVar5, iG7)) {
                                            h9.bf bfVar4 = (h9.bf) mVar5;
                                            bfVar4.CD(-593532706);
                                            k3.b1 b1Var = new k3.b1(jL);
                                            j93.b3 b3Var2 = j93.b4.B;
                                            if (j93.b4.B(bfVar4).C == z18) {
                                                b1Var = null;
                                            }
                                            bfVar4.Z(false);
                                            k65.bh.B(b1Var != null ? b1Var.B : f7Var.B, f7Var.B, bfVar4, 0);
                                            qg qgVar2 = qgVar;
                                            n6 n6Var2 = n6Var;
                                            r5 r5Var = r5VarBV;
                                            String str2 = str;
                                            p69.b bVar3 = bVar2;
                                            j6.w wVar = wVarB;
                                            p69.k kVar4 = dVarG3;
                                            if (qgVar2 != null) {
                                                bfVar4.CD(-1219371714);
                                                d68.bm bmVar = fcVar.C;
                                                boolean z20 = jVarL != null;
                                                d68.fd fdVar2 = fdVar;
                                                e00.bw bwVar = fdVar2 != null ? fdVar2.D : null;
                                                if (bwVar == null) {
                                                    bfVar4.CD(-1218888084);
                                                    bfVar4.Z(false);
                                                    blVar = null;
                                                } else {
                                                    bfVar4.CD(-593508299);
                                                    blVar = (h23.bl) bwVar.invoke(bfVar4, 0);
                                                    bfVar4.Z(false);
                                                }
                                                h0.jh jhVarK = n6Var2.K();
                                                if (r5Var != null) {
                                                    z19 = r5Var.F();
                                                }
                                                if (n6Var2.D.C.contains(d68.bg.CommentDraftReveal)) {
                                                    bfVar4.CD(-593492460);
                                                    zBooleanValue = ((Boolean) bfVar4.Q(l07.j.F)).booleanValue();
                                                    bfVar4.Z(false);
                                                } else {
                                                    bfVar4.CD(-1218395839);
                                                    bfVar4.Z(false);
                                                    zBooleanValue = false;
                                                }
                                                g3.Z(str2, bmVar, z11, jVar2, new lm(n6Var2, (byte) 1), qgVar2, jVar, bVar3, jhVarK, wVar, d6Var, z19, blVar, kVar4, f7Var, b1Var, zBooleanValue, z20, i9.k.G(-1858009148, new lt(kVar3, (byte) 0), bfVar4), bfVar4, 0, 100663296 | ((iG7 << 12) & 57344));
                                                bfVar4.Z(false);
                                            } else {
                                                bfVar4.CD(-1218168976);
                                                p69.k kVar5 = kVar2;
                                                if (kVar5 == null) {
                                                    bfVar4.CD(-1217890008);
                                                    bfVar4.Z(false);
                                                    mVar4 = null;
                                                } else {
                                                    bfVar4.CD(-1217890007);
                                                    mVar4 = new g82.m(3, (Object) null, i9.k.G(647102230, new d37.fn(r5Var, kVar5, bVar3, (byte) 19), bfVar4));
                                                    bfVar4.Z(false);
                                                }
                                                g82.m mVar6 = new g82.m(3, (Object) null, dVarG4);
                                                h0.jh jhVarK2 = n6Var2.K();
                                                if (kVar4 == null) {
                                                    bfVar4.CD(-1217508398);
                                                    bfVar4.Z(false);
                                                    dVarG6 = null;
                                                } else {
                                                    bfVar4.CD(-1217508397);
                                                    dVarG6 = i9.k.G(-1794134564, new lv(kVar4, (byte) 0), bfVar4);
                                                    bfVar4.Z(false);
                                                }
                                                h14.b1.C(str2, wVar, hnVar, mVar2, dVarG, mVar4, mVar6, jhVarK2, dVarG6, null, f7Var, b1Var, i9.k.G(-1551998915, new lt(kVar3, (byte) 1), bfVar4), bfVar4, 1572864, (iG7 & 14) | 384, 512);
                                                bfVar4.Z(false);
                                            }
                                        } else {
                                            ((h9.bf) mVar5).C4();
                                        }
                                        return p51.b2.B;
                                    }
                                }, bfVar3), bfVar3, 3456);
                                bfVar3.Z(false);
                                return b2Var;
                            }
                            bfVar3.CD(-1609875809);
                            final d68.fd fdVar2 = fdVarB;
                            final g82.m mVar4 = mVar2;
                            final boolean z19 = z11;
                            final i9.d dVar2 = dVarG;
                            final p69.j jVar3 = dVar;
                            final j6.w wVar = wVarB;
                            final h14.hn hnVar2 = hnVar;
                            m9.J(z17, n6Var.G(), dVarG5, i9.k.G(1457701366, new p69.l() { // from class: d71.lf
                                /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
                                @Override // p69.l
                                public final Object invoke(Object obj12, Object obj13, Object obj14, Object obj15) {
                                    Boolean boolValueOf;
                                    boolean z20;
                                    g82.s sVar;
                                    h23.bl blVar;
                                    h14.f7 f7Var = (h14.f7) obj12;
                                    p69.k kVar3 = (p69.k) obj13;
                                    h9.m mVar5 = (h9.m) obj14;
                                    int iIntValue2 = ((Integer) obj15).intValue();
                                    if (g51.d.JF(mVar5, g51.d.G7(mVar5, kVar3, iIntValue2, g51.d.H4(mVar5, f7Var, iIntValue2, iIntValue2)))) {
                                        r5 r5Var = r5VarBV;
                                        n6 n6Var2 = n6Var;
                                        long jL2 = jL;
                                        boolean z21 = false;
                                        if (r5Var != null && r5Var.D()) {
                                            k3.b1 b1VarG = n6Var2.G();
                                            long j = jL2;
                                            if (b1VarG != null) {
                                                j = b1VarG.B;
                                            }
                                            if (h14.f8.B(k3.k.N(jF3, j))) {
                                                z21 = true;
                                            }
                                        }
                                        p69.k kVar4 = dVarG2;
                                        if (kVar4 == null || !((Boolean) c6Var3.getValue()).booleanValue()) {
                                            h9.bf bfVar4 = (h9.bf) mVar5;
                                            bfVar4.CD(-32542547);
                                            bfVar4.Z(false);
                                            k3.b1 b1VarG2 = n6Var2.G();
                                            if (b1VarG2 != null) {
                                                jL2 = b1VarG2.B;
                                            }
                                        } else {
                                            h9.bf bfVar5 = (h9.bf) mVar5;
                                            bfVar5.CD(691686244);
                                            h14.g1 g1Var2 = h14.g1.B;
                                            jL2 = h14.g1.L(bfVar5);
                                            bfVar5.Z(false);
                                        }
                                        boolean z22 = z13;
                                        if (z22) {
                                            boolValueOf = Boolean.TRUE;
                                            if (!z21) {
                                                boolValueOf = null;
                                            }
                                        } else {
                                            boolValueOf = Boolean.valueOf(z18);
                                        }
                                        boolean z23 = z17;
                                        if (!z23) {
                                            boolValueOf = null;
                                        }
                                        h9.bf bfVar6 = (h9.bf) mVar5;
                                        Object objBV3 = bfVar6.BV();
                                        h9.bs bsVar = h9.l.B;
                                        if (objBV3 == bsVar) {
                                            objBV3 = new m6();
                                            bfVar6.CQ(objBV3);
                                        }
                                        m6 m6Var = (m6) objBV3;
                                        boolean z24 = k3.k.Z(jL2) < (m6Var.B ? 0.42f : 0.39f);
                                        h9.j.R((p69.b) g51.r.C(bfVar6, bfVar6.N(m6Var) | bfVar6.M(z24), new b72.g(m6Var, z24, (byte) 12)), bfVar6);
                                        if (z24) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                            if (r5Var != null && r5Var.D()) {
                                                z20 = true;
                                            }
                                        }
                                        Boolean boolValueOf2 = Boolean.valueOf(z20);
                                        if (!z23 || !z22) {
                                            boolValueOf2 = null;
                                        }
                                        h14.f7 f7VarB = h14.f7.B(f7Var, 0L, 0L, boolValueOf, boolValueOf2, 319);
                                        Object objBV4 = bfVar6.BV();
                                        h9.c6 c6Var4 = c6Var;
                                        if (objBV4 == bsVar) {
                                            objBV4 = h9.dl.C(new gq(c6Var4, (byte) 8));
                                            bfVar6.CQ(objBV4);
                                        }
                                        h9.dq dqVar = (h9.dq) objBV4;
                                        h14.f7 f7VarB2 = f7VarB;
                                        if (z22) {
                                            Boolean bool = (Boolean) dqVar.getValue();
                                            if (bool == null) {
                                                bool = f7VarB.J;
                                            }
                                            f7VarB2 = h14.f7.B(f7VarB, 0L, 0L, bool, null, 447);
                                        }
                                        boolean z25 = z8;
                                        qg qgVar2 = qgVar;
                                        i9.d dVarG6 = i9.k.G(1705884790, new d52.s(f7VarB, z25, r5Var, qgVar2, c6Var4, kVar3, (byte) 1), bfVar6);
                                        j6.w wVar2 = wVar;
                                        String str2 = str;
                                        p69.b bVar3 = bVar2;
                                        p69.b bVar4 = bVar;
                                        if (qgVar2 != null) {
                                            bfVar6.CD(-30435508);
                                            d68.bm bmVar = fcVar.C;
                                            boolean z26 = jVarL != null;
                                            d68.fd fdVar3 = fdVar2;
                                            e00.bw bwVar = fdVar3 != null ? fdVar3.D : null;
                                            if (bwVar == null) {
                                                bfVar6.CD(-29901565);
                                                bfVar6.Z(false);
                                                blVar = null;
                                            } else {
                                                bfVar6.CD(691772094);
                                                blVar = (h23.bl) bwVar.invoke(bfVar6, 0);
                                                bfVar6.Z(false);
                                            }
                                            h0.jh jhVarK = n6Var2.K();
                                            boolean z27 = false;
                                            if (r5Var != null && r5Var.F()) {
                                                z27 = true;
                                            }
                                            g3.B0(str2, bmVar, z19, jVar3, new lm(n6Var2, (byte) 0), qgVar2, jVar, bVar3, jhVarK, bVar4, z22, j6.b.B(wVar2, new f53.k((byte) 29)), f7VarB2, d6Var, z27, blVar, kVar4, z26, dVarG6, bfVar6, 0, 805306368);
                                            bfVar6.Z(false);
                                        } else {
                                            bfVar6.CD(-29216278);
                                            h14.g6 g6VarC4 = f93.h.C4(h14.h9.CH, null, h14.f6.CK, true, null, false, null, bVar4, null, null, null, bVar3, bfVar6, 100666758, 0, 3634);
                                            if (bfVar6.Q(d68.t.C) != null) {
                                                o80.k.T();
                                                return null;
                                            }
                                            bfVar6.CD(-28771925);
                                            bfVar6.Z(false);
                                            j6.w wVarB2 = j6.b.B(wVar2, new f53.k((byte) 29));
                                            g82.m mVar6 = mVar4;
                                            if (mVar6 == null) {
                                                bfVar6.CD(-28043022);
                                                bfVar6.Z(false);
                                                sVar = null;
                                            } else {
                                                bfVar6.CD(-28043021);
                                                sVar = new g82.s(6, i9.k.G(-1309670654, new d48.f(mVar6, (byte) 6), bfVar6), (j6.w) null, str2);
                                                bfVar6.Z(false);
                                            }
                                            g82.l lVarD = g82.q.D(null, null, (p69.b) ((p70.m) g51.r.C(bfVar6, bfVar6.N(g6VarC4), new j1(0, g6VarC4, null, "", "18c303a0960c", 0, (byte) 17))), bfVar6, 3);
                                            boolean z28 = z10;
                                            h14.gk.C(g6VarC4, str2, wVarB2, f7VarB2, hnVar2, 0, sVar, dVar2, g82.q.F(lVarD, i9.k.G(-529875329, new ln(z28, r5Var, (byte) 0), bfVar6)), new m3(z28, dVarG4, (byte) 0), n6Var2.K(), null, kVar4, false, false, null, 0.0f, z22, null, dVarG6, bfVar6, 8, 805306368, 387104);
                                            bfVar6.Z(false);
                                        }
                                    } else {
                                        ((h9.bf) mVar5).C4();
                                    }
                                    return p51.b2.B;
                                }
                            }, bfVar3), bfVar3, 3456);
                            bfVar3.Z(false);
                            return b2Var;
                        }
                        o80.k.T();
                    } else {
                        o80.k.T();
                    }
                } else {
                    o80.k.T();
                }
                return null;
            default:
                String str2 = (String) obj11;
                k56.d dVar3 = (k56.d) obj10;
                String str3 = (String) obj9;
                k61.cc ccVar = (k61.cc) obj8;
                List list = (List) obj7;
                bc3 bc3Var = (bc3) obj6;
                k61.b8 b8Var = (k61.b8) obj5;
                d2.bh bhVar = (d2.bh) obj;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar5, g51.d.H4(mVar5, bhVar, iIntValue2, iIntValue2))) {
                    d3.d5 d5VarC = bhVar.C();
                    d3.dc dcVar = d3.h.M;
                    boolean zL2 = d5VarC.L();
                    d3.d8 d8Var = d5VarC.B;
                    if (zL2) {
                        objL = d2.fn.L((h9.bf) mVar5, 1666827533, false, d8Var);
                    } else {
                        h9.bf bfVar4 = (h9.bf) mVar5;
                        bfVar4.CD(1666573488);
                        boolean zL3 = bfVar4.L(d5VarC);
                        objL = bfVar4.BV();
                        if (zL3 || objL == obj4) {
                            j4.l lVarB = j4.k.B();
                            p69.g gVarG = lVarB != null ? lVarB.G() : null;
                            j4.l lVarC = j4.k.C(lVarB);
                            try {
                                objL = d8Var.D();
                                j4.k.F(lVarB, lVarC, gVarG);
                                bfVar4.CQ(objL);
                            } catch (Throwable th) {
                                j4.k.F(lVarB, lVarC, gVarG);
                                throw th;
                            }
                        }
                        bfVar4.Z(false);
                    }
                    d2.bx bxVar = (d2.bx) objL;
                    h9.bf bfVar5 = (h9.bf) mVar5;
                    bfVar5.CD(1670057915);
                    d2.bx bxVar2 = d2.bx.CG;
                    float f = bxVar != bxVar2 ? 0.0f : 1.0f;
                    bfVar5.Z(false);
                    Float fValueOf = Float.valueOf(f);
                    boolean zL4 = bfVar5.L(d5VarC);
                    Object objBV3 = bfVar5.BV();
                    if (zL4 || objBV3 == obj4) {
                        objBV3 = h9.dl.C(new sm(d5VarC, (byte) 12));
                        bfVar5.CQ(objBV3);
                    }
                    d2.bx bxVar3 = (d2.bx) ((h9.dq) objBV3).getValue();
                    bfVar5.CD(1670057915);
                    float f22 = bxVar3 != bxVar2 ? 0.0f : 1.0f;
                    bfVar5.Z(false);
                    Float fValueOf2 = Float.valueOf(f22);
                    boolean zL5 = bfVar5.L(d5VarC);
                    Object objBV4 = bfVar5.BV();
                    if (zL5 || objBV4 == obj4) {
                        objBV4 = h9.dl.C(new sm(d5VarC, (byte) 13));
                        bfVar5.CQ(objBV4);
                    }
                    bfVar5.CD(-346926835);
                    d3.ck ckVar = j93.cp.B;
                    bfVar5.Z(false);
                    d3.d2 d2VarW = d3.h.W(d5VarC, fValueOf, fValueOf2, ckVar, dcVar, bfVar5, 196608);
                    j6.s sVar = j6.s.CF;
                    j6.w wVarH = e4.dn.H(sVar, 1.0f);
                    boolean zL6 = bfVar5.L(d2VarW);
                    Object objBV5 = bfVar5.BV();
                    if (zL6 || objBV5 == obj4) {
                        objBV5 = k56.q.T(sVar, new f16.rh(d2VarW, (byte) 21));
                        bfVar5.CQ(objBV5);
                    }
                    j6.w wVarC3 = n1.x.C(wVarH.TS((j6.w) objBV5), false, (p69.g) g51.r.C(bfVar5, bfVar5.L(str2), new f36.rc(str2, (byte) 23)));
                    if (((Boolean) ((p69.b) bfVar5.Q(g87.l.B)).invoke()).booleanValue()) {
                        bfVar5.CD(1493891853);
                        j6.w wVarM = g99.h.M(sVar, f04.dp.BF(bfVar5), j93.b4.B(bfVar5).DH, 0L, bfVar5, 6, 4);
                        Object objBV6 = bfVar5.BV();
                        if (objBV6 == obj4) {
                            objBV6 = f36.fj.JX;
                            bfVar5.CQ(objBV6);
                        }
                        wVarC = l8.bd.C(wVarM, b2Var, (PointerInputEventHandler) objBV6);
                        bfVar5.Z(false);
                    } else {
                        bfVar5.CD(1493893063);
                        j93.b4.B.getClass();
                        wVarC = g87.h.C(sVar, j93.b3.N, null, null, null, bfVar5, 14);
                        bfVar5.Z(false);
                    }
                    g51.h.B(bfVar5, e4.q.B9(d5.t.B7(e4.dn.M(wVarC3.TS(wVarC), 0.0f, (o6.k.D(k67.bc_.BP(bfVar5)) * 0.6f) + 0.0f, 1), d5.t.B0(0, bfVar5, 0, 1), false, null, false, 14).TS(dVar3.D).TS(dVar3.F), 20.0f, 12.0f, 8.0f, 20.0f), e4.b5.B(e4.q.D, j6.c.K1, bfVar5, 0));
                    g51.h.B(bfVar5, sVar, e4.dc.B(e4.q.B, j6.c.JZ, bfVar5, 48));
                    j93.b3 b3Var2 = j93.b4.B;
                    h0.kt.C(str2, n1.x.C(new e4.cj(1.0f, true).TS(j77.b0.BX(this.CG, bfVar5, 0)), false, (p69.g) g51.r.C(bfVar5, false, new x5((byte) 18))), j93.b4.B(bfVar5).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar5).W.B.L, bfVar5, 0, 0, 131064);
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b28, bfVar5);
                    j6.w wVarC4 = n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar5, false, new x5((byte) 19)));
                    h9.c6 c6Var4 = this.CK;
                    j6.w wVarB9 = g90.d2.B9(sVar, false, (p69.g) g51.r.C(bfVar5, false, new w8(c6Var4, (byte) 11)));
                    boolean zN = bfVar5.N(dVar3);
                    p69.b bVar3 = this.CH;
                    p69.b bVar4 = (p69.b) g51.r.C(bfVar5, zN | bfVar5.L(bVar3), new b10(dVar3, bVar3, (byte) 15));
                    boolean z20 = this.CJ;
                    g86.cl.J(0, 32, bfVar5, wVarC4, wVarB9, strS, bVar4, z20, false);
                    bfVar5.Z(true);
                    if (str3 != null) {
                        bfVar5.CD(-2002367545);
                        h0.kt.C(str3, e4.q.BB(sVar, 0.0f, 0.0f, 12.0f, 0.0f, 11), j93.b4.B(bfVar5).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar5).W.B.N, bfVar5, 48, 0, 131064);
                    } else {
                        bfVar5.CD(-2002231083);
                    }
                    bfVar5.Z(false);
                    if (((Boolean) c6Var4.getValue()).booleanValue()) {
                        bfVar5.CD(489604907);
                        g90.d2.G(e4.q.BB(sVar, 0.0f, 8.0f, 12.0f, 0.0f, 9), 6, bfVar5, 0);
                    } else {
                        bfVar5.CD(-2002057483);
                    }
                    bfVar5.Z(false);
                    g86.cl.G(e4.q.BB(sVar, 0.0f, 20.0f, 12.0f, 0.0f, 9), 8.0f, true, false, 0, i9.k.G(1793336215, new d62.b8(this.CL, (Object) ccVar, (Object) list, (Object) bc3Var, (Object) dVar3, z20, (Object) b8Var, (Object) c6Var4, (byte) 10), bfVar5), bfVar5, 197046, 24);
                    bfVar5.Z(true);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ l2(String str, k56.d dVar, String str2, boolean z, p69.b bVar, boolean z8, h9.c6 c6Var, boolean z10, k61.h hVar, List list, bc3 bc3Var, k61.b8 b8Var) {
        this.CM = str;
        this.CN = dVar;
        this.CP = str2;
        this.CG = z;
        this.CH = bVar;
        this.CJ = z8;
        this.CK = c6Var;
        this.CL = z10;
        this.JX = hVar;
        this.JZ = list;
        this.K0 = bc3Var;
        this.K1 = b8Var;
    }
}
