package d71;

import j83.sd;
import j84.c37;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h8 implements p69.l {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;

    public /* synthetic */ h8(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
        this.CM = obj5;
        this.CG = str;
        this.CN = obj6;
        this.CP = obj7;
        this.JX = obj8;
        this.JZ = obj9;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        d27.z zVar;
        String strQ;
        Object n0Var;
        p69.b bVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj5 = this.JZ;
        Object obj6 = this.JX;
        Object obj7 = this.CP;
        Object obj8 = this.CN;
        Object obj9 = this.CM;
        Object obj10 = this.CL;
        Object obj11 = this.CK;
        Object obj12 = this.CJ;
        Object obj13 = this.CH;
        byte b44 = 4;
        switch (b) {
            case 0:
                d69.g9 g9Var = (d69.g9) obj13;
                c79.cw cwVar = (c79.cw) obj12;
                h32.s sVar = (h32.s) obj11;
                g3.w wVar = (g3.w) obj10;
                g3.w wVar2 = (g3.w) obj9;
                String str = (String) obj8;
                h14.bc_ bc_Var = (h14.bc_) obj7;
                h14.g6 g6Var = (h14.g6) obj6;
                h9.cf cfVar = (h9.cf) obj5;
                e4.cz czVar = (e4.cz) obj2;
                h9.m mVar = (h9.m) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                int iV = g51.d.V(mVar, czVar, iIntValue, iIntValue);
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iV & 145) != 144, iV & 1)) {
                    j6.w wVarB5 = e4.q.B5(j6.s.CF, czVar);
                    d27.d dVar = (d27.d) g9Var.H.getValue();
                    if (cwVar != null) {
                        bfVar.CD(-1310881424);
                        hb.B(cwVar, sVar, wVar, wVar2, wVarB5, bfVar, 0);
                        bfVar.Z(false);
                    } else if (dVar != null) {
                        bfVar.CD(-1310878475);
                        if (d27.n.Q(dVar)) {
                            zVar = d27.z.CG;
                        } else {
                            zVar = d27.n.J(dVar) ? d27.z.CF : d27.z.CH;
                        }
                        if (zVar.B()) {
                            bfVar.CD(1391218555);
                            strQ = f07.b3.X(bfVar);
                            bfVar.Z(false);
                        } else {
                            strQ = d37.b5.Q(bfVar, 1391219552, R.string._0_resource_name_obfuscated_res_0x7f1402ae, bfVar, false);
                        }
                        boolean zL = bfVar.L(dVar);
                        Object objBV = bfVar.BV();
                        if (zL || objBV == h9.l.B) {
                            bfVar.CQ(strQ);
                            objBV = strQ;
                        }
                        hb.G((String) objBV, this.CG, str, (p69.b) g51.r.C(bfVar, false, new d37.jz(cfVar, b44)), wVarB5, bfVar, 3072);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-1310874742);
                        g51.h.B(bfVar, e4.q.B6(e4.dn.H(wVarB5, 1.0f), 24.0f), e4.z.D(j6.c.CK, false));
                        h02.m.B(null, null, 0L, false, false, bfVar, 0, 31);
                        bfVar.Z(true);
                        bfVar.Z(false);
                    }
                    bc_Var.B(g6Var, null, null, bfVar, 3080, 6);
                } else {
                    bfVar.C4();
                }
                return b2Var;
            case 1:
                j78.m3 m3Var = (j78.m3) obj13;
                p69.b bVar2 = (p69.b) obj11;
                p69.g gVar = (p69.g) obj10;
                k61.h hVar = (k61.h) obj9;
                sd sdVar = (sd) obj8;
                m4.dt dtVar = (m4.dt) obj7;
                p69.b bVar3 = (p69.b) obj6;
                p69.j jVar = (p69.j) obj5;
                int iIntValue2 = ((Integer) obj).intValue();
                d09.f9 f9Var = (d09.f9) obj2;
                j78.fc fcVar = (j78.fc) obj3;
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                k32.bp bpVar = (k32.bp) ((p69.b) obj12).invoke();
                String str2 = bpVar != null ? bpVar.B : null;
                c37 c37Var = new c37(gVar, iIntValue2, m3Var, hVar, this.CG, sdVar, f9Var, dtVar, bVar3, jVar, zBooleanValue);
                f80.m mVar2 = m3Var.R3;
                boolean zZB = m3Var.ZB(m3Var.QS());
                String strConcat = "From my Personal Finance page:\n".concat(fcVar.B);
                if (fcVar.C) {
                    n0Var = null;
                    if (zZB) {
                        n0Var = new j78.n0(strConcat);
                    }
                } else {
                    n0Var = new j78.n1(strConcat);
                }
                boolean z = true;
                if (n0Var != null) {
                    m3Var.V2();
                    if (!m3Var.WC(f9Var)) {
                        z = false;
                    } else if (((Boolean) bVar2.invoke()).booleanValue() && m3Var.RP() && !mVar2.S(str2)) {
                        m3Var.P0();
                        j81.lg lgVar = m3Var.V9.H;
                        if (lgVar != null) {
                            lgVar.K = true;
                        }
                        k32.bp bpVar2 = (k32.bp) c37Var.invoke(n0Var);
                        String str3 = bpVar2 != null ? bpVar2.B : null;
                        if (str3 != null) {
                            mVar2.W(str3);
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                List list = (List) obj13;
                k07.x xVar = (k07.x) obj12;
                p69.g gVar2 = (p69.g) obj11;
                p69.j jVar2 = (p69.j) obj10;
                i57.k kVar = (i57.k) obj9;
                p69.j jVar3 = (p69.j) obj8;
                p69.g gVar3 = (p69.g) obj7;
                p69.g gVar4 = (p69.g) obj6;
                i57.c cVar = (i57.c) obj5;
                Integer num = (Integer) obj;
                int iIntValue3 = num.intValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                h9.m mVar3 = (h9.m) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                int iW = g51.d.W(mVar3, zBooleanValue2, iIntValue4, g51.d.C(mVar3, iIntValue3, iIntValue4, iIntValue4));
                if (g51.d.JF(mVar3, iW)) {
                    k16.bb bbVar = (k16.bb) list.get(iIntValue3);
                    h9.bf bfVar2 = (h9.bf) mVar3;
                    p69.g gVar5 = (p69.g) g51.r.C(bfVar2, bfVar2.N(xVar) | bfVar2.L(gVar2) | g51.r.D(iW, 4), new h50.b2(xVar, gVar2, iIntValue3, (byte) 18));
                    xVar.getClass();
                    p69.g gVar6 = (p69.g) g51.r.C(bfVar2, bfVar2.L(jVar2) | g51.r.D(iW, 4), new h10.v(jVar2, iIntValue3, (byte) 2));
                    i9.d dVarG = i9.k.G(-1878998596, new j46.c(bbVar, iIntValue3, zBooleanValue2, gVar4, gVar5, gVar6), bfVar2);
                    String strCL = j77.cc.CL(bbVar);
                    if (kVar == null || strCL == null) {
                        bfVar2.CD(212728507);
                        if (cVar == null || strCL == null) {
                            bfVar2.CD(212893861);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(212786229);
                            h9.j.L(bfVar2, num, (p69.j) g51.r.C(bfVar2, bfVar2.L(jVar3) | g51.r.D(iW, 4) | bfVar2.J(cVar.ordinal()), new d54.jl(jVar3, iIntValue3, cVar, (byte) 7)));
                            bfVar2.Z(false);
                        }
                        d98.fq.W(6, dVarG, bfVar2, false);
                    } else {
                        bfVar2.CD(212143537);
                        i57.g gVar7 = new i57.g(this.CG, iIntValue3);
                        p69.g gVar8 = (p69.g) g51.r.C(bfVar2, bfVar2.L(jVar3) | g51.r.D(iW, 4), new h10.v(jVar3, iIntValue3, (byte) 3));
                        p69.b bVar4 = (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar3) | g51.r.D(iW, 4), new k07.cn(gVar3, iIntValue3, (byte) 2));
                        p69.b bVar5 = (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar4) | g51.r.D(iW, 4), new k07.cn(gVar4, iIntValue3, (byte) 3));
                        p69.b bVar6 = null;
                        if (gVar5 == null) {
                            bfVar2.CD(212515009);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(212515010);
                            String str4 = bbVar.Q;
                            if (str4 == null) {
                                bfVar2.CD(-685677161);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(-685677160);
                                bVar6 = (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar5) | bfVar2.L(str4), new j39.l(gVar5, str4, (byte) 12));
                                bfVar2.Z(false);
                            }
                            bfVar2.Z(false);
                        }
                        String str5 = bbVar.R;
                        if (str5 == null) {
                            bfVar2.CD(212625121);
                            bfVar2.Z(false);
                            bVar = null;
                        } else {
                            bfVar2.CD(212625122);
                            bVar = (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar6) | bfVar2.L(str5), new j39.l(gVar6, str5, (byte) 13));
                            bfVar2.Z(false);
                        }
                        j77.b0.F(kVar, strCL, gVar7, gVar8, bVar4, bbVar, bVar5, bVar6, bVar, dVarG, bfVar2, 805306368);
                        bfVar2.Z(false);
                    }
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
        }
    }
}
