package e77;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import d54.fs;
import d54.sl;
import e52.f4;
import e54.dt;
import h0.kt;
import h14.gz;
import i99.gg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dk {
    public static final long B;
    public static final long C;
    public static final j03.bs D;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(25, p80.m.SECONDS);
        C = p80.l.W(4, p80.m.MINUTES);
        D = new j03.bs(new fs((byte) 2));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0139 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:6:0x0055  */
    public static final void B(final i93.l lVar, final i93.bl blVar, final j03.bs bsVar, final j01.c8 c8Var, final boolean z, final boolean z8, final i93.k kVar, final p69.j jVar, final p69.j jVar2, h9.m mVar, final int i, final int i24) {
        boolean z10;
        p69.j jVar3;
        h9.ct ctVarB5;
        bv bvVar = bv.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2012159552);
        int iG3 = g51.d.G3(bfVar, null, i, 0, g51.d.H0(bfVar, jVar, i, 0, g51.d.F4(bfVar, kVar, i, 0, g51.d.DN(bfVar, z8, i, 0, g51.d.CV(bfVar, z, i, g51.d.CB(bfVar, c8Var, i, g51.d.BT(bfVar, bsVar, i, g51.d.HB(bfVar, blVar, i, g51.d.V(bfVar, bvVar, i, g51.d.F(bfVar, lVar, i, i))))))))));
        int iG5 = g51.d.G5(bfVar, jVar2, i24, i24);
        if ((306783379 & iG3) == 306783378) {
            z10 = (iG5 & 3) != 2;
        }
        if (bfVar.C1(z10, iG3 & 1)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h0.ct.B0(bfVar);
            }
            m3.cf cfVar = (m3.cf) objBV;
            if (bsVar != null) {
                cfVar.B = bsVar;
            }
            j03.bs bsVar2 = (j03.bs) cfVar.B;
            if (bsVar2 == null) {
                bsVar2 = null;
                if (c8Var.L.C() != null) {
                    bsVar2 = D;
                }
            }
            i93.k kVarB = lVar.B();
            i93.p.Z(c8Var, kVarB, false, bfVar, (iG3 >> 12) & 14);
            i93.k kVarC = c8Var.C();
            if (kVarC == null) {
                kVarC = kVar;
                if (kVar == null) {
                    kVarC = kVarB;
                    if (kVarB == null) {
                        ctVarB5 = bfVar.B5();
                        if (ctVarB5 != null) {
                            return;
                        }
                        final byte b = 0;
                        jVar3 = new p69.j() { // from class: e77.d8
                            @Override // p69.j
                            public final Object invoke(Object obj, Object obj2) {
                                byte b44 = b;
                                p51.b2 b2Var = p51.b2.B;
                                int i39 = i24;
                                int i100 = i;
                                switch (b44) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iC2 = h9.j.C2(i100 | 1);
                                        int iC3 = h9.j.C2(i39);
                                        dk.B(lVar, blVar, bsVar, c8Var, z, z8, kVar, jVar, jVar2, (h9.m) obj, iC2, iC3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iC4 = h9.j.C2(i100 | 1);
                                        int iC5 = h9.j.C2(i39);
                                        dk.B(lVar, blVar, bsVar, c8Var, z, z8, kVar, jVar, jVar2, (h9.m) obj, iC4, iC5);
                                        break;
                                }
                                return b2Var;
                            }
                        };
                    }
                }
                h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iG5, 4) | bfVar.L(kVarC) | bfVar.L(kVarB), new dt(jVar2, kVarC, kVarB, (byte) 23)), bfVar);
                h9.j.C(j03.br.B.B(i93.b6.CH), i9.k.G(1468482304, new d62.b8((Object) c8Var, (g51.c) kVarC, (Object) blVar, (Object) lVar, (Object) bsVar2, z, z8, (Object) jVar, (byte) 1), bfVar), bfVar, 56);
            } else {
                if (c8Var.F() || kVarC.K0 != ((i93.k) i93.k.K8.getValue()).K0) {
                    i99.bt btVarC = c8Var.L.C();
                    if (p70.q.H(btVarC != null ? btVarC.B3() : null, new i99.bm(i99.l.CP))) {
                        kVarC = null;
                    }
                } else {
                    kVarC = null;
                }
                if (kVarC == null) {
                    kVarC = kVar;
                    if (kVar == null) {
                        kVarC = kVarB;
                        if (kVarB == null) {
                            ctVarB5 = bfVar.B5();
                            if (ctVarB5 != null) {
                                return;
                            }
                            final byte b44 = 0;
                            jVar3 = new p69.j() { // from class: e77.d8
                                @Override // p69.j
                                public final Object invoke(Object obj, Object obj2) {
                                    byte b410 = b44;
                                    p51.b2 b2Var = p51.b2.B;
                                    int i39 = i24;
                                    int i100 = i;
                                    switch (b410) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int iC2 = h9.j.C2(i100 | 1);
                                            int iC3 = h9.j.C2(i39);
                                            dk.B(lVar, blVar, bsVar, c8Var, z, z8, kVar, jVar, jVar2, (h9.m) obj, iC2, iC3);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int iC4 = h9.j.C2(i100 | 1);
                                            int iC5 = h9.j.C2(i39);
                                            dk.B(lVar, blVar, bsVar, c8Var, z, z8, kVar, jVar, jVar2, (h9.m) obj, iC4, iC5);
                                            break;
                                    }
                                    return b2Var;
                                }
                            };
                        }
                    }
                }
                h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iG5, 4) | bfVar.L(kVarC) | bfVar.L(kVarB), new dt(jVar2, kVarC, kVarB, (byte) 23)), bfVar);
                h9.j.C(j03.br.B.B(i93.b6.CH), i9.k.G(1468482304, new d62.b8((Object) c8Var, (g51.c) kVarC, (Object) blVar, (Object) lVar, (Object) bsVar2, z, z8, (Object) jVar, (byte) 1), bfVar), bfVar, 56);
            }
            ctVarB5.F = jVar3;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar3 = new p69.j() { // from class: e77.d8
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i24;
                    int i100 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            int iC3 = h9.j.C2(i39);
                            dk.B(lVar, blVar, bsVar, c8Var, z, z8, kVar, jVar, jVar2, (h9.m) obj, iC2, iC3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i100 | 1);
                            int iC5 = h9.j.C2(i39);
                            dk.B(lVar, blVar, bsVar, c8Var, z, z8, kVar, jVar, jVar2, (h9.m) obj, iC4, iC5);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x0192  */
    /* JADX WARN: Code duplicated, block: B:6:0x0068  */
    public static final void C(final i93.l lVar, final String str, final i93.bl blVar, final j03.bs bsVar, final j01.c8 c8Var, final boolean z, final ct ctVar, final List list, final p69.j jVar, final p69.k kVar, h9.m mVar, final int i, final int i24) {
        boolean z8;
        h9.ct ctVarB5;
        p69.j jVar2;
        boolean z10;
        boolean z11;
        bv bvVar = bv.B;
        i93.t tVar = lVar.R;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(408031725);
        int iH3 = g51.d.H3(bfVar, jVar, i, 1024, g51.d.HZ(bfVar, list, i, 1024, g51.d.DS(bfVar, ctVar, i, g51.d.DN(bfVar, z, i, 1024, g51.d.CT(bfVar, c8Var, i, g51.d.CB(bfVar, bsVar, i, g51.d.HF(bfVar, blVar, i, g51.d.BB(bfVar, bvVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, lVar, i, i))))))))));
        int iG7 = g51.d.G7(bfVar, kVar, i24, i24 | 6);
        if ((306783379 & iH3) == 306783378) {
            z8 = (iG7 & 19) != 18;
        }
        if (bfVar.C1(z8, iH3 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            bfVar.CD(1276504778);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j01.c8 c8Var2 = (j01.c8) it.next();
                bfVar.C8(1276505522, c8Var2);
                if (c8Var2 == c8Var) {
                    boolean zD = tVar.D();
                    z11 = true;
                    if (!zD) {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                J(c8Var2, z11, bfVar, 0);
                bfVar.Z(false);
            }
            bfVar.Z(false);
            if (tVar.D()) {
                h9.c6 c6VarBS = h9.j.BS(kVar, bfVar);
                Object objBV = bfVar.BV();
                h9.bs bsVar2 = h9.l.B;
                if (objBV == bsVar2) {
                    objBV = h0.ct.B0(bfVar);
                }
                m3.cf cfVar = (m3.cf) objBV;
                Object objBV2 = bfVar.BV();
                if (objBV2 == bsVar2) {
                    objBV2 = h0.ct.B0(bfVar);
                }
                m3.cf cfVar2 = (m3.cf) objBV2;
                boolean zD2 = g51.r.D(iH3, 4);
                Object objBV3 = bfVar.BV();
                if (zD2 || objBV3 == bsVar2) {
                    objBV3 = h0.ct.B0(bfVar);
                }
                m3.cf cfVar3 = (m3.cf) objBV3;
                h9.c6 c6VarBS2 = h9.j.BS((p69.b) g51.r.C(bfVar, g51.r.D(iH3, 8519680) | g51.r.D(iH3, 4) | bfVar.L(c6VarBS) | bfVar.N(cfVar) | bfVar.N(cfVar3) | bfVar.N(cfVar2), new sl((Object) ctVar, (Object) c8Var, (Object) lVar, (Object) cfVar, (Object) cfVar3, (Object) cfVar2, (Object) c6VarBS, (byte) 10)), bfVar);
                h9.j.J(p51.b2.B, (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS2), new e58.m(c6VarBS2, (byte) 7)), bfVar);
                h9.j.N(lVar, tVar.B(), tVar.C(), (p69.j) g51.r.C(bfVar, g51.r.D(iH3, 4), new bj(lVar, (byte) 1)), bfVar);
                k56.q.F(null, bfVar, 0, 1);
                bfVar.CD(918257409);
                bfVar.Z(false);
                bfVar.CD(1276548295);
                k56.q.C(0, 1, false, bfVar);
                bfVar.Z(false);
                if (!c8Var.F()) {
                    z10 = ctVar.D() ? false : true;
                }
                h07.f.B(str, (p69.b) g51.r.C(bfVar, bfVar.N(cfVar2) | g51.r.D(iH3, 4), new d2(cfVar2, lVar, (byte) 1)), null, null, null, null, null, null, null, gz.CF, null, (p69.b) g51.r.C(bfVar, g51.r.D(iH3, 8519680), new bb(c8Var, ctVar, (byte) 10)), z10, null, false, i9.k.G(-1920405789, new d64.ck(c8Var, bsVar, ctVar, lVar, cfVar2, blVar, z, jVar, cfVar, cfVar3), bfVar), bfVar, ((iH3 >> 3) & 14) | 805306368, 196608, 26108);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar2 = new p69.j() { // from class: e77.d7
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i24;
                        int i100 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i100 | 1);
                                int iC3 = h9.j.C2(i39);
                                dk.C(lVar, str, blVar, bsVar, c8Var, z, ctVar, list, jVar, kVar, (h9.m) obj, iC2, iC3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i100 | 1);
                                int iC5 = h9.j.C2(i39);
                                dk.C(lVar, str, blVar, bsVar, c8Var, z, ctVar, list, jVar, kVar, (h9.m) obj, iC4, iC5);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar2 = new p69.j() { // from class: e77.d7
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i24;
                    int i100 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            int iC3 = h9.j.C2(i39);
                            dk.C(lVar, str, blVar, bsVar, c8Var, z, ctVar, list, jVar, kVar, (h9.m) obj, iC2, iC3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i100 | 1);
                            int iC5 = h9.j.C2(i39);
                            dk.C(lVar, str, blVar, bsVar, c8Var, z, ctVar, list, jVar, kVar, (h9.m) obj, iC4, iC5);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    public static final void D(List list, String str, boolean z, bp bpVar, p69.b bVar, p69.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(860017276);
        int iGM = g51.d.GM(bfVar, gVar, i, g51.d.GJ(bfVar, bVar, i, g51.d.HF(bfVar, bpVar, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str, i, g51.d.H4(bfVar, list, i, i))))));
        if (g51.d.J5(bfVar, iGM)) {
            List listS = p52.v.S(new j03.bt("main", g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141cb6, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141cb7, bfVar), str.equals("main")));
            bfVar.CD(1842896433);
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bp bpVar2 = (bp) it.next();
                arrayList.add(new j03.bt(bpVar2.B, g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141cb4, new Object[]{Integer.valueOf(bpVar2.C)}, bfVar), g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141cb5, new Object[]{Integer.valueOf(bpVar2.C)}, bfVar), str.equals(bpVar2.B)));
            }
            bfVar.Z(false);
            String strT = null;
            i94.b.K(p52.b2.CZ(listS, arrayList), gVar, j03.z.C, j01.bj.M(e4.q.BB(j6.s.CF, 0.0f, 0.0f, 0.0f, 8.0f, 7), z), bfVar, (iGM >> 12) & 112);
            if (bpVar == null) {
                bfVar.CD(1295766965);
                bfVar.Z(false);
            } else {
                bfVar.CD(1295766966);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141cb5, new Object[]{Integer.valueOf(bpVar.C)}, bfVar);
                bfVar.Z(false);
            }
            k61.h hVarBJ = k26.h.BJ(bfVar);
            h9.j.L(bfVar, strT, (p69.j) g51.r.C(bfVar, bfVar.L(hVarBJ) | bfVar.L(strT) | g51.r.D(iGM, 16384), new e36.bf(hVarBJ, strT, bVar)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.f(list, str, z, bpVar, bVar, gVar, i);
        }
    }

    public static final void F(String str, o5.m mVar, h9.m mVar2, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(-1412439453);
        int iB5 = g51.d.B5(bfVar, mVar, i, i24, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            if ((i24 & 2) != 0) {
                mVar = null;
            }
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.S;
            o5.m mVar3 = mVar;
            kt.C(str, n1.x.C(j6.s.CF, false, (p69.g) g51.r.C(bfVar, false, new ch((byte) 2))), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, mVar3, 0L, 0, false, 0, 0, null, bsVar, bfVar, iB5 & 14, (iB5 >> 3) & 14, 130040);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b61.d((Object) str, (Object) mVar, i, i24, (byte) 10);
        }
    }

    public static final void G(p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(496911457);
        int iG7 = g51.d.G7(bfVar2, bVar2, i, g51.d.G5(bfVar2, bVar, i, i));
        if (g51.d.J6(bfVar2, iG7)) {
            int i24 = iG7 << 12;
            bfVar = bfVar2;
            g90.d2.R(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141c5e, bfVar2), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141c5d, bfVar2), bv.H(gg.CH, bfVar2), g86.bn.CH, bVar, bVar2, null, null, null, false, false, null, null, null, true, null, null, false, null, false, false, bfVar, (57344 & i24) | 3072 | (i24 & 458752), 196608, 0, 4161472);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.k(bVar, bVar2, i, (byte) 8);
        }
    }

    public static final void H(final j01.c8 c8Var, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        Window window;
        j01.bw bwVar = c8Var.L;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-93728139);
        int iF = g51.d.F(bfVar, c8Var, i, i);
        final byte b = 1;
        if (g51.d.J9(bfVar, iF)) {
            bfVar.CD(-730578079);
            ViewParent parent = ((View) bfVar.Q(m4.bf.H)).getParent();
            p0.z zVar = parent instanceof p0.z ? (p0.z) parent : null;
            final byte b44 = 0;
            if (zVar == null || (window = zVar.getWindow()) == null) {
                bfVar.Z(false);
                bfVar.CD(-526126236);
                if (bwVar.C() != null) {
                    bfVar.CD(121579248);
                    h9.j.R((p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iF, 4), new e54.dd(0, c8Var, null, "", "68b21e0fae81", 0, (byte) 28))), bfVar);
                } else {
                    bfVar.CD(-525984659);
                }
                bfVar.Z(false);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: e77.d6
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            j01.c8 c8Var2 = c8Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b56) {
                                case 0:
                                    dk.H(c8Var2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    dk.H(c8Var2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                i93.m.L(bwVar, bfVar, 0);
                h9.j.J(window, (p69.g) g51.r.C(bfVar, bfVar.N(window), new cw(window, (byte) 0)), bfVar);
                bfVar.Z(false);
                bfVar.CD(-525963827);
                bfVar.Z(false);
                h47.d.W(c8Var, null, (p69.g) g51.r.C(bfVar, g51.r.D(iF, 4), new d4(c8Var, (byte) 1)), bfVar, iF & 14, 2);
                i99.bt btVarC = bwVar.C();
                if (btVarC == null || !((Boolean) btVarC.F7.getValue()).booleanValue()) {
                    bfVar.CD(-525745587);
                } else {
                    bfVar.CD(121587363);
                    k61.w.D(bfVar, 0);
                }
                bfVar.Z(false);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            jVar = new p69.j() { // from class: e77.d6
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b56 = b;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    j01.c8 c8Var2 = c8Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b56) {
                        case 0:
                            dk.H(c8Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            dk.H(c8Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void J(final j01.c8 c8Var, final boolean z, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1552181391);
        int iW = g51.d.W(bfVar, z, i, g51.d.F(bfVar, c8Var, i, i));
        if (g51.d.J6(bfVar, iW)) {
            final byte b = 0;
            h9.j.J(c8Var, (p69.g) g51.r.C(bfVar, g51.r.D(iW, 4), new d4(c8Var, (byte) 0)), bfVar);
            i99.bt btVarC = c8Var.L.C();
            if (btVarC == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: e77.d5
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            boolean z8 = z;
                            j01.c8 c8Var2 = c8Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b44) {
                                case 0:
                                    dk.J(c8Var2, z8, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                case 1:
                                    dk.J(c8Var2, z8, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    dk.J(c8Var2, z8, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                h9.c6 c6VarBS = h9.j.BS(Boolean.valueOf(z), bfVar);
                p69.j jVar2 = (p69.j) g51.r.C(bfVar, g51.r.D(iW, 4) | bfVar.N(btVarC) | bfVar.L(c6VarBS), new e54.cr(c8Var, btVarC, c6VarBS, (byte) 15));
                p77.h[] hVarArr = i99.bt.GC;
                h9.j.L(bfVar, btVarC, jVar2);
                if (z) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 1;
                    jVar = new p69.j() { // from class: e77.d5
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            boolean z8 = z;
                            j01.c8 c8Var2 = c8Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b410) {
                                case 0:
                                    dk.J(c8Var2, z8, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                case 1:
                                    dk.J(c8Var2, z8, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    dk.J(c8Var2, z8, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    h9.j.L(bfVar, btVarC, (p69.j) g51.r.C(bfVar, bfVar.N(btVarC) | g51.r.D(iW, 4), new f4(btVarC, c8Var, (byte) 24)));
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 2;
            jVar = new p69.j() { // from class: e77.d5
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    boolean z8 = z;
                    j01.c8 c8Var2 = c8Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            dk.J(c8Var2, z8, mVar2, h9.j.C2(i24 | 1));
                            break;
                        case 1:
                            dk.J(c8Var2, z8, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            dk.J(c8Var2, z8, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final j03.bs K() {
        return D;
    }
}
