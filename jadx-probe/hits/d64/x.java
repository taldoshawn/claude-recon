package d64;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d2.fs;
import d37.fh;
import d54.vb;
import d54.vz;
import d55.gp;
import d55.kn;
import d55.kv;
import d55.m6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k56.lh;
import k67.fj;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x {
    public static final float B;

    static {
        float f = k47.b0.B;
        float f22 = k47.b1.B;
        B = 52.0f;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ac  */
    public static final void B(final bm bmVar, final boolean z, final String str, final String str2, final String str3, final boolean z8, final boolean z10, final b3 b3Var, final p69.b bVar, final j6.w wVar, final k1.b2 b2Var, final float f, final boolean z11, final p69.j jVar, h9.m mVar, final int i, final int i24, final int i39) {
        int i100;
        boolean z12;
        boolean z13;
        boolean z14;
        j77.dl dlVar;
        h9.bs bsVar = h9.l.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(195946040);
        int iG3 = g51.d.G3(bfVar, wVar, i, i39, g51.d.GX(bfVar, bVar, i, g51.d.DS(bfVar, b3Var, i, g51.d.DC(bfVar, z10, i, g51.d.CV(bfVar, z8, i, g51.d.CB(bfVar, str3, i, g51.d.BT(bfVar, str2, i, g51.d.BB(bfVar, str, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, bmVar, i, i))))))))));
        int i101 = i39 & 1024;
        if (i101 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | (bfVar.L(b2Var) ? 4 : 2);
            }
        }
        int i102 = i39 & 2048;
        if (i102 != 0) {
            i100 |= 48;
        } else if ((i24 & 48) == 0) {
            i100 |= bfVar.H(f) ? 32 : 16;
        }
        int i103 = i39 & 4096;
        if (i103 != 0) {
            i100 |= 384;
        } else if ((i24 & 384) == 0) {
            i100 |= bfVar.M(z11) ? 256 : 128;
        }
        int i104 = i39 & 8192;
        if (i104 != 0) {
            i100 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i100 |= bfVar.N(jVar) ? 2048 : 1024;
        }
        if ((306783379 & iG3) == 306783378) {
            z12 = (i100 & 1171) != 1170;
        }
        if (bfVar.C1(z12, iG3 & 1)) {
            if (i101 != 0) {
                Object objBV = bfVar.BV();
                if (objBV == bsVar) {
                    objBV = e8.l.B0(bfVar);
                }
                b2Var = (k1.b2) objBV;
            }
            if (i102 != 0) {
                f = 0.0f;
            }
            if (i103 != 0) {
                z11 = false;
            }
            if (i104 != 0) {
                jVar = null;
            }
            g3.w wVar2 = bmVar.C;
            if (!z8) {
                z13 = p79.x.D1(wVar2.G().CH) ? false : true;
            }
            j77.c3 c3VarC = b3Var.C(wVar2);
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iG3, 131072) | bfVar.L(wVar2) | bfVar.N(c3VarC) | g51.r.D(iG3, 67108864), new d52.cn(z8, wVar2, c3VarC, bVar, (byte) 9));
            b2 b2VarB = b3Var.B();
            b1 b1Var = b2VarB instanceof b1 ? (b1) b2VarB : null;
            boolean zL = bfVar.L(b1Var);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = b1Var != null ? new j77.b7(b1Var.CF) : null;
                bfVar.CQ(objBV2);
            }
            j77.b7 b7Var = (j77.b7) objBV2;
            byte b = 0;
            g3.d dVar = (g3.d) g51.r.C(bfVar, g51.r.D(iG3, 8388608), new r(b3Var, (byte) 0));
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400d9, bfVar);
            f3.c cVar = ((k47.bs) bfVar.Q(k47.bt.B)).CG;
            n4.bs bsVar2 = j93.b4.D(bfVar).W.B.K;
            j93.b3 b3Var2 = j93.b4.B;
            Class cls = null;
            int i105 = 0;
            final n4.bh bhVar = new n4.bh(j93.b4.B(bfVar).B.BW(), 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65534);
            float fD = (((D(bfVar) - j93.d9.B(bsVar2, bfVar)) + 0.0f) / 2.0f) + 0.0f;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV3;
            h9.c6 c6VarBN = h47.d.BN(sVar, bfVar, 6);
            h9.j.P(bmVar, b3Var, (p69.j) g51.r.C(bfVar, g51.r.D(iG3, 4) | bfVar.L(c6VarBN) | g51.r.D(iG3, 8388608), new fh((Object) bmVar, (Object) b3Var, (Object) c6VarBN, (byte) 29)), bfVar);
            h9.c6 c6VarF = fj.F(bfVar);
            h9.c6 c6VarBS = h9.j.BS(bmVar, bfVar);
            h9.j.L(bfVar, c6VarF, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarF) | bfVar.L(c6VarBS), new t(c6VarF, c6VarBS, b)));
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = h9.j.BH(new o6.h(0.0f));
                bfVar.CQ(objBV4);
            }
            h9.c6 c6Var = (h9.c6) objBV4;
            o6.d dVar2 = (o6.d) bfVar.Q(m4.cm.H);
            j6.w wVarH = e4.dn.H(wVar, 1.0f);
            e4.j jVar2 = e4.q.D;
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarH, e4.b5.B(jVar2, kVar, bfVar, 0));
            boolean zD = g51.r.D(iG3, 8388608);
            Object objBV5 = bfVar.BV();
            if (zD || objBV5 == bsVar) {
                objBV5 = h9.dl.C(new m(b3Var, (byte) 2));
                bfVar.CQ(objBV5);
            }
            h9.dq dqVar = (h9.dq) objBV5;
            p69.g gVar = b3Var.G;
            j6.s sVar2 = j6.s.CF;
            float f22 = B;
            j6.w wVarP = m1.x.P(sVar2, new vz(f22, (byte) 1));
            float f59 = k47.b1.B;
            j77.c6.K(c3VarC, gVar, e4.q.BB(e4.q.B8(wVarP, 13.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8.0f, 7), bfVar, 8);
            if (b1Var != null && (dlVar = b1Var.CF) != null) {
                z14 = dlVar.PC();
            }
            j77.f0.F(dqVar, e4.q.B8(m1.x.P(sVar2, new vz(f22, (byte) 1)), 13.0f, 0.0f, 2), 0, false, 0L, z14, bfVar, 0, 28);
            g51.h.B(bfVar, k0.l.D(g87.h.C(m1.x.V(e4.dn.H(sVar2, 1.0f), (p69.g) g51.r.C(bfVar, bfVar.L(dVar2), new s(dVar2, c6Var, b))), cVar, null, null, null, bfVar, 14), cVar), e4.b5.B(jVar2, kVar, bfVar, 0));
            dz dzVar = bmVar.B;
            List list = dzVar != null ? (List) dzVar.G.getValue() : null;
            if (list == null) {
                list = p52.b9.CF;
            }
            float f83 = ((o6.h) c6Var.getValue()).CF;
            p69.g gVar2 = (p69.g) ((p70.m) g51.r.C(bfVar, g51.r.D(iG3, 4), new gp(1, bmVar, cls, "", "92c66fc40a1f", i105, (byte) 19)));
            p69.b bVar3 = (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iG3, 4), new d62.v(0, bmVar, cls, "", "713f28c6c5e9", i105, (byte) 4)));
            p69.g gVar3 = (p69.g) g51.r.C(bfVar, false, new m6((byte) 8));
            float f100 = 8.0f + f + 0.0f;
            i9.d dVar3 = l60.d.C;
            if (dVar3 == null) {
                dVar3 = new i9.d(-975628638, new d37.cr((byte) 13), false);
                l60.d.C = dVar3;
            }
            h03.cl.B(list, f83, gVar2, bVar3, null, gVar3, 280.0f, f100, null, null, null, dVar3, bfVar, 1769472, 384, 3856);
            if (jVar == null) {
                bfVar.CD(-1414942771);
                bfVar.Z(false);
            } else {
                bfVar.CD(-876927308);
                h0.ct.B1((i100 >> 9) & 14, jVar, bfVar, false);
            }
            j6.l lVar = j6.c.K0;
            j6.w wVarP2 = sVar2;
            if (b1Var != null) {
                wVarP2 = b1Var.CG.W() ? m1.x.P(sVar2, new f8(f22, 0.0f, (byte) 0)) : e4.dn.K(e4.dn.B5(k0.l.C(e4.dn.K(sVar2, 0.0f), 0.0f), j6.c.JX, true), f22);
            }
            g51.h.B(bfVar, wVarP2, e4.dc.B(e4.q.B, lVar, bfVar, 48));
            String strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120003, list.size(), new Object[]{Integer.valueOf(list.size())}, bfVar);
            e4.z.B(n1.x.C(e4.dn.W(sVar2, 1.0f), false, (p69.g) g51.r.C(bfVar, bfVar.N(list) | bfVar.L(strP), new d54.d4(list, strP, (byte) 2))), bfVar, 0);
            h19.q qVar = new h19.q(null, (p69.b) g51.r.C(bfVar, bfVar.N(b1Var) | bfVar.L(bVar2) | bfVar.L(b7Var), new vb(b1Var, bVar2, b7Var, (byte) 29)));
            n4.bs bsVarB = n4.bs.B(bsVar2, j93.b4.B(bfVar).B.DR(), 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214);
            f4.cd cdVar = new f4.cd(3, (Boolean) null, 0, 0, (Boolean) null, 126);
            g3.q qVar2 = new g3.q(0, z11 ? 3 : 8, 1);
            boolean zD2 = g51.r.D(iG3, 4) | bfVar.L(bhVar) | g51.r.D(iG3, 32);
            Object objBV6 = bfVar.BV();
            if (zD2 || objBV6 == bsVar) {
                objBV6 = new g3.j() { // from class: d64.k
                    @Override // g3.j
                    public final void B(g3.k kVar2) {
                        String string = kVar2.CH.toString();
                        bm bmVar2 = bmVar;
                        bmVar2.getClass();
                        p79.v vVar = cd.B;
                        List listG = cd.G((List) bmVar2.D.getValue(), string);
                        ArrayList arrayList = new ArrayList(p52.b3.B5(listG, 10));
                        Iterator it = listG.iterator();
                        while (it.hasNext()) {
                            arrayList.add((p76.n) ((p51.k) it.next()).CF);
                        }
                        ArrayList arrayListCZ = p52.b2.CZ(arrayList, z ? cd.B(string) : p52.b9.CF);
                        int size = arrayListCZ.size();
                        int i106 = 0;
                        while (i106 < size) {
                            Object obj = arrayListCZ.get(i106);
                            i106++;
                            p76.n nVar = (p76.n) obj;
                            kVar2.B(bhVar, nVar.CF, nVar.CG + 1);
                        }
                    }
                };
                bfVar.CQ(objBV6);
            }
            g3.j jVar3 = (g3.j) objBV6;
            v vVar = new v(fD, str, wVar2, bsVar2);
            j6.w wVarBD = k56.cr.BD(k1.d.H(new e4.cj(1.0f, true), b2Var), wVar2);
            boolean zD3 = g51.r.D(iG3, 4);
            Object objBV7 = bfVar.BV();
            if (zD3 || objBV7 == bsVar) {
                objBV7 = new fs(bmVar, false, (byte) 11);
                bfVar.CQ(objBV7);
            }
            h19.bm.B(wVar2, qVar, str2, k56.cr.BG(wVarBD, wVar2, (p69.g) objBV7), false, false, dVar, bsVarB, cdVar, null, qVar2, null, sVar, null, jVar3, vVar, null, false, null, bfVar, ((iG3 >> 3) & 896) | 100663296, 384, 469552);
            if (b1Var == null) {
                bfVar.CD(-453134501);
                lh.B(i9.k.G(-1582630521, new l(b3Var, z8, wVar2, z13, z10, bVar2, str3, strS), bfVar), bfVar, 6);
                bfVar.Z(false);
            } else {
                bfVar.CD(-452274406);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (b1Var != null) {
                bfVar.CD(-1410643938);
                j77.dl dlVar2 = b1Var.CF;
                boolean z15 = !z8;
                j6.w wVarH2 = e4.dn.H(sVar2, 1.0f);
                p51.b2 b2Var2 = p51.b2.B;
                Object objBV8 = bfVar.BV();
                if (objBV8 == bsVar) {
                    objBV8 = w.CF;
                    bfVar.CQ(objBV8);
                }
                j6.w wVarC = l8.bd.C(wVarH2, b2Var2, (PointerInputEventHandler) objBV8);
                float f101 = k47.b1.B;
                j77.d4.P((p69.g) g51.r.C(bfVar, bfVar.N(b1Var) | g51.r.D(iG3, 8388608) | bfVar.L(bVar2), new kv((Object) b1Var, (Object) b3Var, (Object) bVar2, (byte) 2)), (p69.j) g51.r.C(bfVar, g51.r.D(iG3, 8388608), new c67.bm(b3Var, (byte) 8)), dlVar2, z15, e4.q.B7(wVarC, 8.0f, 8.0f), null, null, b7Var, (p69.b) g51.r.C(bfVar, bfVar.L(wVar2), new p(wVar2, b)), null, null, null, null, null, null, false, bfVar, 512, 0, 65120);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1409592170);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d64.q
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    x.B(bmVar, z, str, str2, str3, z8, z10, b3Var, bVar, wVar, b2Var, f, z11, jVar, (h9.m) obj, iC2, iC3, i39);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void C(final b3 b3Var, g3.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1987320767);
        int iV = g51.d.V(bfVar, wVar, i, g51.d.F(bfVar, b3Var, i, i));
        if (g51.d.J6(bfVar, iV)) {
            final byte b = 0;
            final h9.c6 c6VarB0 = j77.f0.B0("artifact_comment", (p69.b) g51.r.C(bfVar, g51.r.D(iV, 36), new kn(b3Var, wVar, (byte) 15)), (p69.b) g51.r.C(bfVar, g51.r.D(iV, 4), new m(b3Var, (byte) 0)), null, bfVar, 6, 56);
            k47.b0.J(0, 24, bfVar, e4.q.BB(j6.s.CF, 0.0f, 0.0f, k47.b0.C, 0.0f, 11), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142404, bfVar), (p69.b) g51.r.C(bfVar, g51.r.D(iV, 4) | bfVar.L(c6VarB0), new p69.b() { // from class: d64.n
                @Override // p69.b
                public final Object invoke() {
                    byte b44 = b;
                    p51.b2 b2Var = p51.b2.B;
                    h9.c6 c6Var = c6VarB0;
                    b3 b3Var2 = b3Var;
                    switch (b44) {
                        case 0:
                            p69.b bVar = (p69.b) c6Var.getValue();
                            if (!((j73.f) b3Var2.C).D()) {
                                b3Var2.H.setValue(z.CH);
                            } else {
                                bVar.invoke();
                            }
                            break;
                        default:
                            ((j73.f) b3Var2.C).K(true);
                            b3Var2.H.setValue(b0.CH);
                            ((p69.b) c6Var.getValue()).invoke();
                            break;
                    }
                    return b2Var;
                }
            }), false, false);
            if (p70.q.H(b3Var.B(), z.CH)) {
                bfVar.CD(-1850511168);
                final byte b44 = 1;
                j77.f5.X((p69.b) g51.r.C(bfVar, g51.r.D(iV, 4) | bfVar.L(c6VarB0), new p69.b() { // from class: d64.n
                    @Override // p69.b
                    public final Object invoke() {
                        byte b410 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        h9.c6 c6Var = c6VarB0;
                        b3 b3Var2 = b3Var;
                        switch (b410) {
                            case 0:
                                p69.b bVar = (p69.b) c6Var.getValue();
                                if (!((j73.f) b3Var2.C).D()) {
                                    b3Var2.H.setValue(z.CH);
                                } else {
                                    bVar.invoke();
                                }
                                break;
                            default:
                                ((j73.f) b3Var2.C).K(true);
                                b3Var2.H.setValue(b0.CH);
                                ((p69.b) c6Var.getValue()).invoke();
                                break;
                        }
                        return b2Var;
                    }
                }), (p69.b) g51.r.C(bfVar, g51.r.D(iV, 4), new m(b3Var, (byte) 1)), false, bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1850262269);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq((Object) b3Var, (Object) wVar, i, (byte) 11);
        }
    }

    public static final float D(h9.m mVar) {
        float f = k47.b0.B;
        float fMax = Math.max(36.0f, j93.d9.B(j93.b4.D(mVar).W.B.K, mVar));
        float f22 = k47.b1.B;
        return fMax + 16.0f + 0.0f;
    }
}
