package h29;

import android.content.Context;
import c70.pt;
import c70.sk;
import d2.fn;
import d54.dz;
import d54.wh;
import d55.fc;
import d98.cp7;
import e4.cl;
import e4.cz;
import e4.dn;
import f16.bz5;
import f16.cx9;
import f16.vc;
import f33.b17;
import f34.kq;
import f4.cd;
import g86.ds;
import g86.f3;
import g90.d2;
import g90.d4;
import h14.dv;
import h14.fw;
import h14.g1;
import h14.h3;
import h34.hl;
import h35.d6;
import h40.cc;
import h48.c9;
import h48.cp;
import h48.dj;
import h48.fv;
import h75.gw;
import h75.h1;
import h75.hb;
import h75.hf;
import h75.j2;
import h75.j5;
import h82.ch;
import h82.ck;
import h88.d9;
import h88.dc;
import h9.cj;
import h9.dq;
import i54.f1;
import i54.f2;
import i62.cm;
import i79.cr;
import i79.ct;
import j77.fg;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import k51.jh;
import k67.d0;
import k67.d1;
import k67.d3;
import k84.h6;
import m90.jk;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bl implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ bl(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }

    private final Object B(Object obj, Object obj2, Object obj3) {
        i63.w wVar = (i63.w) this.CG;
        i64.g gVar = (i64.g) this.CH;
        i64.l lVar = (i64.l) this.CJ;
        fw fwVar = (fw) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        int iF = g51.d.F(mVar, fwVar, iIntValue, iIntValue);
        if (g51.d.J6(mVar, iF)) {
            g1 g1Var = g1.B;
            dv.D(fwVar, d5.t.K(j6.s.CF, g1.L(mVar), k3.k.C), 0.0f, 0.0f, i9.k.G(-104134041, new cm(wVar, gVar, lVar, (byte) 1), mVar), mVar, (iF & 14) | 24576, 12);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object C(Object obj, Object obj2, Object obj3) {
        i70.c2 c2Var = (i70.c2) this.CG;
        p69.b bVar = (p69.b) this.CH;
        p69.g gVar = (p69.g) this.CJ;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            bfVar.CD(1907232489);
            Iterator it = c2Var.C.iterator();
            int i = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                j6.s sVar = j6.s.CF;
                g86.bt btVar = g86.bp.CH;
                if (!zHasNext) {
                    bfVar.Z(false);
                    g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b1a, bfVar), dn.H(sVar, 1.0f), false, null, btVar, g86.b9.C(g86.b4.H, bfVar), null, null, null, 0, null, null, null, bVar, bfVar, 24624, 0, 8140);
                    break;
                }
                Object next = it.next();
                int i24 = i + 1;
                if (i < 0) {
                    p52.v.B3();
                    throw null;
                }
                i70.c0 c0Var = (i70.c0) next;
                boolean zH = p70.q.H(c0Var, i70.bx.CH);
                int i39 = R.string._0_resource_name_obfuscated_res_0x7f1412b9;
                if (!zH) {
                    boolean zH2 = p70.q.H(c0Var, i70.bz.CH);
                    i39 = R.string._0_resource_name_obfuscated_res_0x7f141301;
                    if (!zH2) {
                        if (!(c0Var instanceof i70.bw)) {
                            o80.k.X();
                            return null;
                        }
                        int iX = fn.X(((i70.bw) c0Var).JX);
                        i39 = R.string._0_resource_name_obfuscated_res_0x7f141b1d;
                        if (iX != 0 && iX != 1) {
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f141b1b;
                        }
                    }
                }
                String strS = g35.f.S(i39, bfVar);
                if (i == 0) {
                    btVar = g86.bn.CH;
                }
                g86.w.C(strS, dn.H(sVar, 1.0f), false, null, btVar, g86.b9.C(g86.b4.H, bfVar), null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar, bfVar.L(gVar) | bfVar.N(c0Var), new i54.bl(gVar, c0Var, (byte) 17)), bfVar, 48, 0, 8140);
                i = i24;
            }
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object D(Object obj, Object obj2, Object obj3) {
        g3.w wVar = (g3.w) this.CG;
        String str = (String) this.CH;
        d4 d4Var = (d4) this.CJ;
        g3.q qVar = (g3.q) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        int iF = g51.d.F(mVar, qVar, iIntValue, iIntValue);
        if (g51.d.J6(mVar, iF)) {
            p76.n nVar = new p76.n(3, 6, 1);
            cd cdVar = new cd(3, (Boolean) null, 0, 0, (Boolean) null, 126);
            j6.w wVarH = dn.H(j6.s.CF, 1.0f);
            i9.d dVar = h02.b7.M;
            if (dVar == null) {
                dVar = new i9.d(350707616, new i00.b7((byte) 21), false);
                h02.b7.M = dVar;
            }
            d2.M(wVar, str, d4Var, qVar, nVar, wVarH, false, false, null, null, dVar, null, cdVar, null, mVar, ((iF << 9) & 7168) | 196608, 390, 11200);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object F(Object obj, Object obj2, Object obj3) {
        i79.b0 b0Var = (i79.b0) this.CG;
        String str = (String) this.CH;
        String str2 = (String) this.CJ;
        pt ptVar = (pt) obj;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) ((h9.m) obj2);
        bfVar.CD(-1105384794);
        Object[] objArr = {str != null ? new k26.b8(str) : null, str2, ptVar};
        boolean zL = bfVar.L(b0Var) | bfVar.L(str != null ? new k26.b8(str) : null) | bfVar.L(str2);
        boolean z = true;
        if ((((iIntValue & 14) ^ 6) <= 4 || !bfVar.J(ptVar.ordinal())) && (iIntValue & 6) != 4) {
            z = false;
        }
        h35.c2 c2VarBW = h02.bn.BW(b0Var, objArr, (p69.j) g51.r.C(bfVar, z | zL, new i55.f((Object) b0Var, (Object) str, (Object) str2, (Object) ptVar, (byte) 8)), bfVar, 0);
        bfVar.Z(false);
        return c2VarBW;
    }

    private final Object G(Object obj, Object obj2, Object obj3) {
        cr crVar = (cr) this.CG;
        ct ctVar = (ct) this.CH;
        j6.w wVar = (j6.w) this.CJ;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            h01.bb.T(crVar, ctVar.H, wVar, bfVar, 0);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object H(Object obj, Object obj2, Object obj3) {
        i79.c7 c7Var = (i79.c7) this.CG;
        jh jhVar = (jh) this.CH;
        h3 h3Var = (h3) this.CJ;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            i80.c.B(0, bfVar, h11.b1.N(j6.s.CF, bfVar).TS(jhVar.B()), (p69.b) g51.r.C(bfVar, bfVar.N(h3Var), new f19.br(h3Var, (byte) 13)), c7Var.K1.C0(), c7Var.P2() == i79.x.CG);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object J(Object obj, Object obj2, Object obj3) {
        h03.bg bgVar;
        e32.t tVar = (e32.t) this.CG;
        i79.c7 c7Var = (i79.c7) this.CH;
        p69.b bVar = (p69.b) this.CJ;
        ((Integer) obj3).getClass();
        h9.bf bfVar = (h9.bf) ((h9.m) obj2);
        bfVar.CD(502416831);
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141ae3, bfVar);
        g98.c cVar = g98.d.F;
        h03.bg bgVar2 = new h03.bg(strS, cVar.F0, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, tVar.B, 4194300);
        if (c7Var.CK.B()) {
            bfVar.CD(1786246512);
            bgVar = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141aae, bfVar), cVar.G0, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, tVar.C, 4194300);
            bfVar.Z(false);
        } else {
            bfVar.CD(-460818306);
            bfVar.Z(false);
            bgVar = null;
        }
        List listC0 = p52.t.C0(new h03.bg[]{bgVar2, bgVar, new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141aaf, bfVar), cVar.J4, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, bVar, 4194300)});
        bfVar.Z(false);
        return listC0;
    }

    private final Object K(Object obj, Object obj2, Object obj3) {
        p69.l lVar = (p69.l) this.CG;
        j6.w wVar = (j6.w) this.CH;
        j6.w wVar2 = (j6.w) this.CJ;
        e6.d dVar = (e6.d) obj;
        h9.m mVar = (h9.m) obj2;
        if (fc.T((Integer) obj3, mVar, dVar, mVar)) {
            lVar.invoke(dVar.F().TS(wVar), wVar2, mVar, 0);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:262:0x0989  */
    /* JADX WARN: Code duplicated, block: B:269:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:279:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:284:0x0a78  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e6  */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        j6.w wVarX;
        boolean z12 = false;
        int i = 0;
        e81.bf bfVar = null;
        final byte b = 0;
        n4.l lVarBB = null;
        switch (this.CF) {
            case 0:
                d00.h hVar = (d00.h) this.CG;
                d00.bq bqVar = (d00.bq) this.CH;
                p69.g gVar = (p69.g) this.CJ;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) mVar;
                if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    for (d00.bq bqVar2 : hVar.F) {
                        ds.B(bqVar2.C, bqVar2.equals(bqVar), null, false, null, h02.g.C4(bqVar2.B), g86.b7.H, null, null, null, 0, null, null, false, (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar) | bfVar2.L(bqVar2), new cp7(gVar, bqVar2, (byte) 3)), bfVar2, 1572864, 0, 32668);
                    }
                } else {
                    bfVar2.C4();
                }
                return p51.b2.B;
            case 1:
                h32.s sVar = (h32.s) this.CG;
                String str = (String) this.CH;
                g3.d dVar = (g3.d) this.CJ;
                j6.w wVar = (j6.w) obj;
                h9.m mVar2 = (h9.m) obj2;
                if (dz.G((Integer) obj3, mVar2, wVar, mVar2)) {
                    g3.w wVar2 = sVar.C;
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14126a, mVar2);
                    j93.b3 b3Var = j93.b4.B;
                    long jBC = j93.b4.B(mVar2).B.BC();
                    cd cdVar = new cd(3, (Boolean) null, 0, 0, (Boolean) null, 126);
                    g1 g1Var = g1.B;
                    h02.r.B(wVar2, strS, dn.H(wVar, 1.0f), false, false, str, jBC, dVar, cdVar, null, g1.H(3, 5, mVar2, 0), null, null, mVar2, 100663296, 0, 6680);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            case 2:
                h35.c1 c1Var = (h35.c1) this.CG;
                g92.t tVar = (g92.t) this.CH;
                h35.c2 c2Var = (h35.c2) this.CJ;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar3;
                if (bfVar3.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (c1Var != null) {
                        bfVar3.CD(306586022);
                        h36.b.D((p69.b) g51.r.C(bfVar3, bfVar3.L(c1Var), new h36.br(c1Var, (byte) 1)), null, h35.b7.BR(c1Var, bfVar3), tVar, bfVar3, 0, 2);
                    } else {
                        bfVar3.CD(914338763);
                    }
                    bfVar3.Z(false);
                    if (c2Var != null) {
                        bfVar3.CD(306590637);
                        h36.b.B0(c2Var, null, null, bfVar3, 0, 6);
                    } else {
                        bfVar3.CD(914396299);
                    }
                    bfVar3.Z(false);
                } else {
                    bfVar3.C4();
                }
                return p51.b2.B;
            case 3:
                h39.h hVar2 = (h39.h) this.CG;
                final hl hlVar = (hl) this.CH;
                q20.k kVar = (q20.k) this.CJ;
                final h39.br brVar = (h39.br) obj;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h39.bh bhVar = brVar.K;
                int iH4 = g51.d.H4(mVar4, brVar, iIntValue3, iIntValue3);
                if (g51.d.J6(mVar4, iH4)) {
                    final c62.b bVar = new c62.b((g21.k) g17.b.C(g21.k.class, mVar4));
                    Object[] objArr = {hVar2.getKey()};
                    int i24 = iH4 & 14;
                    if (i24 == 4 || ((iH4 & 8) != 0 && ((h9.bf) mVar4).N(brVar))) {
                        z12 = true;
                    }
                    h9.bf bfVar4 = (h9.bf) mVar4;
                    boolean zBooleanValue = ((Boolean) j3.b.H(objArr, (p69.b) g51.r.C(bfVar4, bfVar4.J(hlVar.ordinal()) | z12 | bfVar4.N(bVar), new p69.b() { // from class: h39.bv
                        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:43:0x008e  */
                        @Override // p69.b
                        public final Object invoke() {
                            p69.g gVarG;
                            byte b44 = b;
                            boolean zBooleanValue2 = true;
                            c62.b bVar2 = bVar;
                            hl hlVar2 = hlVar;
                            br brVar2 = brVar;
                            switch (b44) {
                                case 0:
                                    Boolean bool = brVar2.K.B0;
                                    if (bool != null) {
                                        zBooleanValue2 = bool.booleanValue();
                                    } else if (hlVar2 != hl.DOCX) {
                                        zBooleanValue2 = false;
                                    } else {
                                        j4.l lVarB = j4.k.B();
                                        gVarG = lVarB != null ? lVarB.G() : null;
                                        j4.l lVarC = j4.k.C(lVarB);
                                        try {
                                            g21.k kVar2 = bVar2.B;
                                            g25.w.C.getClass();
                                            boolean zN = g21.p.N(kVar2, g25.w.M());
                                            j4.k.F(lVarB, lVarC, gVarG);
                                            if (!zN || !h01.bq.C2()) {
                                                zBooleanValue2 = false;
                                            }
                                        } catch (Throwable th) {
                                            j4.k.F(lVarB, lVarC, gVarG);
                                            throw th;
                                        }
                                    }
                                    return Boolean.valueOf(zBooleanValue2);
                                default:
                                    Boolean bool2 = brVar2.K.B1;
                                    if (bool2 != null) {
                                        zBooleanValue2 = bool2.booleanValue();
                                    } else if (hlVar2 != hl.XLSX) {
                                        zBooleanValue2 = false;
                                    } else {
                                        j4.l lVarB2 = j4.k.B();
                                        gVarG = lVarB2 != null ? lVarB2.G() : null;
                                        j4.l lVarC2 = j4.k.C(lVarB2);
                                        try {
                                            g21.k kVar3 = bVar2.B;
                                            g25.w.C.getClass();
                                            boolean zN2 = g21.p.N(kVar3, g25.w.K());
                                            j4.k.F(lVarB2, lVarC2, gVarG);
                                            if (!zN2 || !h01.bq.C2()) {
                                                zBooleanValue2 = false;
                                            }
                                        } catch (Throwable th2) {
                                            j4.k.F(lVarB2, lVarC2, gVarG);
                                            throw th2;
                                        }
                                    }
                                    return Boolean.valueOf(zBooleanValue2);
                            }
                        }
                    }), bfVar4, 0)).booleanValue();
                    Object[] objArr2 = {hVar2.getKey()};
                    if (i24 != 4) {
                        z = false;
                        if ((iH4 & 8) != 0 && bfVar4.N(brVar)) {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                    final byte b44 = 1;
                    boolean zBooleanValue2 = ((Boolean) j3.b.H(objArr2, (p69.b) g51.r.C(bfVar4, bfVar4.J(hlVar.ordinal()) | z | bfVar4.N(bVar), new p69.b() { // from class: h39.bv
                        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
                        /* JADX WARN: Code duplicated, block: B:43:0x008e  */
                        @Override // p69.b
                        public final Object invoke() {
                            p69.g gVarG;
                            byte b410 = b44;
                            boolean zBooleanValue3 = true;
                            c62.b bVar2 = bVar;
                            hl hlVar2 = hlVar;
                            br brVar2 = brVar;
                            switch (b410) {
                                case 0:
                                    Boolean bool = brVar2.K.B0;
                                    if (bool != null) {
                                        zBooleanValue3 = bool.booleanValue();
                                    } else if (hlVar2 != hl.DOCX) {
                                        zBooleanValue3 = false;
                                    } else {
                                        j4.l lVarB = j4.k.B();
                                        gVarG = lVarB != null ? lVarB.G() : null;
                                        j4.l lVarC = j4.k.C(lVarB);
                                        try {
                                            g21.k kVar2 = bVar2.B;
                                            g25.w.C.getClass();
                                            boolean zN = g21.p.N(kVar2, g25.w.M());
                                            j4.k.F(lVarB, lVarC, gVarG);
                                            if (!zN || !h01.bq.C2()) {
                                                zBooleanValue3 = false;
                                            }
                                        } catch (Throwable th) {
                                            j4.k.F(lVarB, lVarC, gVarG);
                                            throw th;
                                        }
                                    }
                                    return Boolean.valueOf(zBooleanValue3);
                                default:
                                    Boolean bool2 = brVar2.K.B1;
                                    if (bool2 != null) {
                                        zBooleanValue3 = bool2.booleanValue();
                                    } else if (hlVar2 != hl.XLSX) {
                                        zBooleanValue3 = false;
                                    } else {
                                        j4.l lVarB2 = j4.k.B();
                                        gVarG = lVarB2 != null ? lVarB2.G() : null;
                                        j4.l lVarC2 = j4.k.C(lVarB2);
                                        try {
                                            g21.k kVar3 = bVar2.B;
                                            g25.w.C.getClass();
                                            boolean zN2 = g21.p.N(kVar3, g25.w.K());
                                            j4.k.F(lVarB2, lVarC2, gVarG);
                                            if (!zN2 || !h01.bq.C2()) {
                                                zBooleanValue3 = false;
                                            }
                                        } catch (Throwable th2) {
                                            j4.k.F(lVarB2, lVarC2, gVarG);
                                            throw th2;
                                        }
                                    }
                                    return Boolean.valueOf(zBooleanValue3);
                            }
                        }
                    }), bfVar4, 0)).booleanValue();
                    if (i24 != 4) {
                        z8 = false;
                        if ((iH4 & 8) != 0 && bfVar4.N(brVar)) {
                            z8 = true;
                        }
                    } else {
                        z8 = true;
                    }
                    h9.j.R((p69.b) g51.r.C(bfVar4, bfVar4.M(zBooleanValue) | z8 | bfVar4.M(zBooleanValue2), new wh((Object) brVar, zBooleanValue, zBooleanValue2, (byte) 9)), bfVar4);
                    boolean zBooleanValue3 = ((Boolean) bhVar.B3.getValue()).booleanValue();
                    bfVar4.C8(-1147429723, Boolean.valueOf(!zBooleanValue3));
                    Executor executorK = p90.b9.K(((g12.j) g17.b.C(g12.j.class, bfVar4)).C());
                    h6 h6Var = (h6) g17.b.C(h6.class, bfVar4);
                    bfVar4.CD(-1906978599);
                    g16.b2 b2VarB = g17.b.B(bfVar4);
                    boolean zL = bfVar4.L(b2VarB);
                    Object objBV = bfVar4.BV();
                    if (zL || objBV == h9.l.B) {
                        objBV = (k84.b1) b2VarB.J(k84.b1.class, null);
                        bfVar4.CQ(objBV);
                    }
                    k84.b1 b1Var = (k84.b1) objBV;
                    bfVar4.Z(false);
                    boolean zBooleanValue4 = ((Boolean) bfVar4.Q(h39.bw.B)).booleanValue();
                    p69.j jVar = (p69.j) g51.r.C(bfVar4, bfVar4.N(kVar) | bfVar4.N(b1Var) | bfVar4.N(h6Var) | bfVar4.M(zBooleanValue4) | bfVar4.N(executorK), new h13.v((Object) kVar, (Object) b1Var, (Object) h6Var, zBooleanValue4, (Object) executorK, (byte) 4));
                    if (zBooleanValue) {
                        z10 = zBooleanValue3 ? false : true;
                    }
                    if (zBooleanValue2 && !zBooleanValue3) {
                        z11 = ((Boolean) bhVar.B2.getValue()).booleanValue() ? false : true;
                    }
                    h04.h.T(hVar2, brVar, jVar, z10, z11, bfVar4, ((iH4 << 3) & 112) | 64);
                    bfVar4.Z(false);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return p51.b2.B;
            case 4:
                f86.d dVar2 = (f86.d) this.CG;
                p69.g gVar2 = (p69.g) this.CJ;
                j6.w wVar3 = (j6.w) this.CH;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                h9.bf bfVar5 = (h9.bf) mVar5;
                if (bfVar5.C1((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    h01.bk.M(dVar2, (p69.b) g51.r.C(bfVar5, bfVar5.L(gVar2) | bfVar5.L(dVar2), new cc(gVar2, dVar2, (byte) 13)), wVar3, bfVar5, 0);
                } else {
                    bfVar5.C4();
                }
                return p51.b2.B;
            case 5:
                h48.c8 c8Var = (h48.c8) this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                h9.c6 c6Var2 = (h9.c6) this.CJ;
                String str2 = (String) obj2;
                sk skVar = (sk) obj3;
                p51.b2 b2Var = p51.b2.B;
                e81.bf bfVar6 = (e81.bf) ((Map) c6Var.getValue()).get((String) obj);
                if (bfVar6 != null && (str2 == null || (bfVar = (e81.bf) ((Map) c6Var.getValue()).get(str2)) != null)) {
                    k57.b bVar2 = ((dj) c6Var2.getValue()).D.C;
                    bVar2.CG = null;
                    bVar2.CH = null;
                    Collection collectionValues = ((Map) c6Var.getValue()).values();
                    h35.b9 b9Var = new h35.b9(c6Var2, (byte) 25);
                    c9 c9Var = c8Var.B;
                    kq kqVar = c9Var.CP;
                    String strB = h48.c1.B(bfVar6);
                    String strB2 = bfVar != null ? h48.c1.B(bfVar) : null;
                    Collection collection = collectionValues;
                    ArrayList arrayList = new ArrayList(p52.b3.B5(collection, 10));
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        arrayList.add(h48.c1.B((e81.bf) it.next()));
                    }
                    Set setDZ = p52.b2.DZ(arrayList);
                    f94.v vVar = new f94.v(c9Var, b9Var, bfVar6, skVar, (byte) 27);
                    kqVar.getClass();
                    b17 b17Var = new b17(setDZ, strB, strB2, (byte) 11);
                    bz5 bz5Var = new bz5(kqVar, strB, strB2, setDZ, (byte) 8);
                    b17 b17Var2 = new b17(kqVar, setDZ, vVar, (byte) 12);
                    cj cjVar = kqVar.X;
                    List listF = (List) cjVar.getValue();
                    if (listF == null) {
                        listF = kqVar.F();
                    }
                    cjVar.setValue((List) b17Var.invoke(listF));
                    vc vcVar = new vc(kqVar, b17Var, (byte) 29);
                    kqVar.B0++;
                    p90.b9.BF(kqVar.F, null, 0, new d48.b9(kqVar, b17Var2, vcVar, bz5Var, null), 3);
                }
                return b2Var;
            case 6:
                cp cpVar = (cp) this.CG;
                cl clVar = (cl) this.CH;
                p69.b bVar3 = (p69.b) this.CJ;
                m1.cc ccVar = (m1.cc) obj;
                o6.b bVar4 = (o6.b) obj3;
                int iK = p76.v.K((cpVar.G.N() - clVar.F(ccVar, ccVar.getLayoutDirection())) - clVar.C(ccVar, ccVar.getLayoutDirection()), 0, o6.b.M(bVar4.B));
                long j = bVar4.B;
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(o6.b.C(j, 0, jk.C5(iK, o6.b.M(j), ((Number) bVar3.invoke()).floatValue()), 0, 0, 12));
                return ccVar.C7(o6.b.M(bVar4.B), d2VarBM.CG, p52.bb.CF, new h11.b0(d2VarBM, (byte) 18));
            case 7:
                List list = (List) this.CG;
                p69.g gVar3 = (p69.g) this.CJ;
                p69.g gVar4 = (p69.g) this.CH;
                fw fwVar = (fw) obj;
                h9.m mVar6 = (h9.m) obj2;
                if (fc.V((Integer) obj3, mVar6, fwVar, mVar6)) {
                    cz czVar = fwVar.B;
                    h9.bf bfVar7 = (h9.bf) mVar6;
                    dv.F(null, null, e4.q.D(0.0f, fwVar.D, 0.0f, fwVar.C, 5), null, null, 0, 0, (p69.g) g51.r.C(bfVar7, bfVar7.N(list) | bfVar7.L(gVar3) | bfVar7.L(gVar4) | bfVar7.L(czVar), new h50.bj((Object) list, gVar3, (Object) gVar4, (Object) czVar, (byte) 4)), bfVar7, 0, 123);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return p51.b2.B;
            case 8:
                j2 j2Var = (j2) this.CG;
                h1 h1Var = (h1) this.CH;
                h75.d4 d4Var = (h75.d4) this.CJ;
                d2.bh bhVar2 = (d2.bh) obj;
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                int iH5 = g51.d.H4(mVar7, bhVar2, iIntValue5, iIntValue5);
                if (g51.d.J6(mVar7, iH5)) {
                    if (j2Var != null) {
                        h9.bf bfVar8 = (h9.bf) mVar7;
                        bfVar8.CD(-58702316);
                        p69.b bVar5 = (p69.b) g51.r.C(bfVar8, bfVar8.L(h1Var), new gw(h1Var, (byte) 6));
                        j5 j5Var = h1Var.KC;
                        h01.bv.B4(j2Var, bVar5, (p69.g) ((p70.m) g51.r.C(bfVar8, bfVar8.L(j5Var), new d6(1, j5Var, null, "", "111138d31271", 0, (byte) 28))), null, bfVar8, 0, 8);
                        bfVar8.Z(false);
                    } else {
                        h9.bf bfVar9 = (h9.bf) mVar7;
                        bfVar9.CD(-58455339);
                        bfVar9.Z(false);
                    }
                    h9.bf bfVar10 = (h9.bf) mVar7;
                    h75.bm.C(bhVar2, (p69.g) ((p70.m) g51.r.C(bfVar10, bfVar10.L(d4Var), new d6(1, d4Var, null, "", "e54d3811ab3e", 0, (byte) 29))), bfVar10, iH5 & 14);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return p51.b2.B;
            case 9:
                j2 j2Var2 = (j2) this.CG;
                h1 h1Var2 = (h1) this.CH;
                p69.b bVar6 = (p69.b) this.CJ;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                h9.bf bfVar11 = (h9.bf) mVar8;
                if (bfVar11.C1((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    j5 j5Var2 = h1Var2.KC;
                    h01.bv.B6(j2Var2, (p69.g) ((p70.m) g51.r.C(bfVar11, bfVar11.L(j5Var2), new hb(1, j5Var2, null, "", "111138d31271", 0, (byte) 0))), bVar6, e4.q.BB(j6.s.CF, 0.0f, 4.0f, 0.0f, 0.0f, 13), bfVar11, 3072);
                } else {
                    bfVar11.C4();
                }
                return p51.b2.B;
            case 10:
                j2 j2Var3 = (j2) this.CG;
                hf hfVar = (hf) this.CH;
                p69.b bVar7 = (p69.b) this.CJ;
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                h9.bf bfVar12 = (h9.bf) mVar9;
                if (bfVar12.C1((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    j5 j5Var3 = hfVar.K5;
                    h01.bv.B6(j2Var3, (p69.g) ((p70.m) g51.r.C(bfVar12, bfVar12.L(j5Var3), new hb(1, j5Var3, null, "", "111138d31271", 0, (byte) 2))), bVar7, e4.q.BB(j6.s.CF, 0.0f, 16.0f, 0.0f, 0.0f, 13), bfVar12, 3072);
                } else {
                    bfVar12.C4();
                }
                return p51.b2.B;
            case 11:
                j6.w wVarB = j6.s.CF;
                k42.t tVar2 = (k42.t) this.CG;
                k42.t tVar3 = (k42.t) this.CH;
                h75.d4 d4Var2 = (h75.d4) this.CJ;
                d2.bh bhVar3 = (d2.bh) obj;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                int iH6 = g51.d.H4(mVar10, bhVar3, iIntValue8, iIntValue8);
                if (g51.d.J6(mVar10, iH6)) {
                    if (tVar2 != null) {
                        h9.bf bfVar13 = (h9.bf) mVar10;
                        bfVar13.CD(-1106071113);
                        if (tVar3 == null) {
                            bfVar13.CD(379965350);
                            wVarB = n1.x.B(k0.l.C(wVarB, 0.0f), (p69.g) g51.r.C(bfVar13, false, new d50.v((byte) 19)));
                        } else {
                            bfVar13.CD(379966263);
                        }
                        bfVar13.Z(false);
                        g94.r.D(tVar2, wVarB, null, null, null, false, null, bfVar13, 0, 124);
                        bfVar13.Z(false);
                    } else {
                        h9.bf bfVar14 = (h9.bf) mVar10;
                        bfVar14.CD(-1105921197);
                        bfVar14.Z(false);
                    }
                    h9.bf bfVar15 = (h9.bf) mVar10;
                    h75.bm.C(bhVar3, (p69.g) ((p70.m) g51.r.C(bfVar15, bfVar15.L(d4Var2), new hb(1, d4Var2, null, "", "e54d3811ab3e", 0, (byte) 4))), bfVar15, iH6 & 14);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return p51.b2.B;
            case 12:
                p69.k kVar2 = (p69.k) this.CG;
                h93.b0 b0Var = (h93.b0) this.CH;
                dc dcVar = (dc) this.CJ;
                e4.b7 b7Var = (e4.b7) obj;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar11, b7Var, iIntValue9, iIntValue9);
                if (g51.d.J6(mVar11, iF)) {
                    kVar2.invoke(b7Var, mVar11, Integer.valueOf(iF & 14));
                    ck ckVar = (ck) b0Var.R.getValue();
                    if (ckVar == null || !(dcVar instanceof d9) || ((d9) dcVar).C != null) {
                        ckVar = null;
                    }
                    h9.bf bfVar16 = (h9.bf) mVar11;
                    if (ckVar == null) {
                        bfVar16.CD(1494454306);
                        bfVar16.Z(false);
                    } else {
                        bfVar16.CD(1494454307);
                        if (ckVar.equals(ch.INSTANCE)) {
                            bfVar16.CD(180634701);
                            h01.bk.BF(b0Var, null, bfVar16, 0, 2);
                            bfVar16.Z(false);
                        } else {
                            bfVar16.CD(180667375);
                            bfVar16.Z(false);
                            h82.c9 c9Var2 = ckVar instanceof h82.c9 ? (h82.c9) ckVar : null;
                            int i39 = R.string._0_resource_name_obfuscated_res_0x7f1415bb;
                            if (c9Var2 != null && c9Var2.C) {
                                i39 = R.string._0_resource_name_obfuscated_res_0x7f1415b1;
                            }
                            h01.bk.Q(i39, 0, 0, (p69.b) g51.r.C(bfVar16, bfVar16.L(b0Var) | bfVar16.N(ckVar), new h93.c0(b0Var, ckVar, (byte) 3)), bfVar16);
                        }
                        bfVar16.Z(false);
                    }
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return p51.b2.B;
            case 13:
                ArrayList arrayList2 = (ArrayList) this.CG;
                String str3 = (String) this.CH;
                p69.g gVar5 = (p69.g) this.CJ;
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                h9.bf bfVar17 = (h9.bf) mVar12;
                if (bfVar17.C1((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        p51.q qVar = (p51.q) obj4;
                        String str4 = ((k32.c2) qVar.CF).B;
                        String str5 = (String) qVar.CG;
                        String str6 = (String) qVar.CH;
                        bfVar17.C8(-1881841265, str4);
                        String strC = h93.bb.C(str5);
                        if (str6.length() == 0) {
                            str6 = null;
                        }
                        i9.d dVar3 = null;
                        if ((str3 != null ? p70.q.H(str4, str3) : false) && (dVar3 = h04.d.B) == null) {
                            dVar3 = new i9.d(-843600734, new fv((byte) 22), false);
                            h04.d.B = dVar3;
                        }
                        h12.r.L(null, strC, (p69.b) g51.r.C(bfVar17, bfVar17.L(gVar5) | bfVar17.L(str4), new cx9(gVar5, str4, (byte) 19)), null, false, false, null, str6, 2, null, null, 0, null, null, 0L, dVar3, null, false, null, null, null, null, null, null, null, false, null, bfVar17, 100663302, 0, 0, 134184568);
                        bfVar17.Z(false);
                    }
                } else {
                    bfVar17.C4();
                }
                return p51.b2.B;
            case 14:
                i33.k kVar3 = (i33.k) this.CG;
                i33.bx bxVar = kVar3.CJ;
                dq dqVar = (dq) this.CH;
                dq dqVar2 = (dq) this.CJ;
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                h9.bf bfVar18 = (h9.bf) mVar13;
                if (bfVar18.C1((iIntValue11 & 17) != 16, iIntValue11 & 1)) {
                    i12.x xVarP1 = kVar3.P1();
                    if (xVarP1 == null) {
                        bfVar18.CD(2010621478);
                        bfVar18.Z(false);
                    } else {
                        bfVar18.CD(2010621479);
                        boolean zP4 = kVar3.P4();
                        boolean zR = bxVar.R();
                        String str7 = (String) bxVar.R.getValue();
                        boolean zM8 = kVar3.M8();
                        boolean z13 = true;
                        if (!kVar3.M8() && !bxVar.N.J() && ((!((Boolean) dqVar.getValue()).booleanValue() && !((Boolean) dqVar2.getValue()).booleanValue()) || !kVar3.P4())) {
                            z13 = false;
                        }
                        k42.t tVar4 = (k42.t) kVar3.K0.getValue();
                        if (tVar4 == null) {
                            bfVar18.CD(310569437);
                        } else {
                            bfVar18.CD(-959812956);
                            lVarBB = fg.BB(tVar4, bfVar18, 0);
                        }
                        bfVar18.Z(false);
                        i33.q.B(xVarP1, zP4, zR, str7, zM8, z13, lVarBB, (p69.g) g51.r.C(bfVar18, bfVar18.L(kVar3), new i33.g(kVar3, (byte) 2)), (p69.b) ((p70.m) g51.r.C(bfVar18, bfVar18.L(kVar3), new i04.b(0, kVar3, null, "", "9b41d24856fc", 0, (byte) 10))), bfVar18, 0);
                        bfVar18.Z(false);
                    }
                } else {
                    bfVar18.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j6.s sVar2 = j6.s.CF;
                String str8 = (String) this.CG;
                p69.g gVar6 = (p69.g) this.CJ;
                p69.b bVar8 = (p69.b) this.CH;
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                h9.bf bfVar19 = (h9.bf) mVar14;
                if (bfVar19.C1((iIntValue12 & 17) != 16, iIntValue12 & 1)) {
                    if (str8 != null) {
                        bfVar19.CD(446942096);
                        h12.r.L(g98.w.B(g98.d.F.JK, bfVar19, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14190d, bfVar19), (p69.b) g51.r.C(bfVar19, bfVar19.L(gVar6) | bfVar19.L(str8), new cx9(gVar6, str8, (byte) 22)), dn.H(sVar2, 1.0f), false, false, null, null, 0, null, null, 0, null, null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar19, 3080, 0, 0, 134217712);
                    } else {
                        bfVar19.CD(970453006);
                    }
                    bfVar19.Z(false);
                    if (bVar8 != null) {
                        bfVar19.CD(446948008);
                        h12.r.L(g98.w.B(g98.d.F.F3, bfVar19, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14190c, bfVar19), bVar8, dn.H(sVar2, 1.0f), false, false, null, null, 0, null, null, 0, null, null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar19, 3080, 0, 0, 134217712);
                    } else {
                        bfVar19.CD(970628590);
                    }
                    bfVar19.Z(false);
                } else {
                    bfVar19.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                i53.z zVar = (i53.z) this.CG;
                f1 f1Var = (f1) this.CH;
                p69.g gVar7 = (p69.g) this.CJ;
                cz czVar2 = (cz) obj;
                h9.m mVar15 = (h9.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar15, czVar2, iIntValue13, iIntValue13);
                if (g51.d.J6(mVar15, iF2)) {
                    i54.bv.B(zVar, f1Var, gVar7, czVar2, false, null, mVar15, ((iF2 << 9) & 7168) | 24576, 32);
                } else {
                    ((h9.bf) mVar15).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                j6.s sVar3 = j6.s.CF;
                k51.fc fcVar = (k51.fc) this.CG;
                l79.k kVar4 = (l79.k) this.CH;
                i9.d dVar4 = (i9.d) this.CJ;
                cz czVar3 = (cz) obj;
                h9.m mVar16 = (h9.m) obj2;
                if (d26.g.G((Integer) obj3, mVar16, czVar3, mVar16)) {
                    if (fcVar != null) {
                        wVarX = sVar3;
                        if (kVar4 == null) {
                            wVarX = e4.q.X(sVar3);
                        }
                    } else {
                        wVarX = e4.q.X(sVar3);
                    }
                    g51.h.B(mVar16, e4.q.B5(d3.C(sVar3, mVar16), k67.bc_.B0(czVar3)).TS(wVarX), e4.z.D(j6.c.CF, false));
                    dVar4.invoke(new d0(new d1(czVar3), d3.D(0.0f, mVar16, 1)), Boolean.valueOf(fcVar != null), mVar16, 0);
                    ((h9.bf) mVar16).Z(true);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                i53.z zVar2 = (i53.z) this.CG;
                f2 f2Var = (f2) this.CH;
                p69.g gVar8 = (p69.g) this.CJ;
                f3 f3Var = (f3) obj;
                h9.m mVar17 = (h9.m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                int iF3 = g51.d.F(mVar17, f3Var, iIntValue14, iIntValue14);
                if (g51.d.J6(mVar17, iF3)) {
                    p52.d dVar5 = new p52.d(f2.CJ, (byte) 0);
                    while (dVar5.hasNext()) {
                        f2 f2Var2 = (f2) dVar5.next();
                        String strB3 = f2Var2.ordinal() != 0 ? zVar2.B("b5") : zVar2.B("b4");
                        boolean z14 = true;
                        if (f2Var2 != f2Var) {
                            z14 = false;
                        }
                        h9.bf bfVar20 = (h9.bf) mVar17;
                        g86.cl.Z(f3Var, z14, (p69.b) g51.r.C(bfVar20, bfVar20.L(gVar8) | bfVar20.J(f2Var2.ordinal()), new i54.bl(gVar8, f2Var2, (byte) 8)), null, null, null, i9.k.G(-1461908076, new h88.b8(strB3, (byte) 6), bfVar20), bfVar20, (iF3 & 14) | 1572864, 28);
                    }
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                i63.x xVar = (i63.x) this.CG;
                p69.b bVar9 = (p69.b) this.CH;
                j6.w wVar4 = (j6.w) this.CJ;
                p69.b bVar10 = (p69.b) obj;
                h9.m mVar18 = (h9.m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar18, bVar10, iIntValue15, iIntValue15);
                if (g51.d.J6(mVar18, iG5)) {
                    i63.b3.R(((i63.p) xVar).C, bVar10, bVar9, wVar4, mVar18, (iG5 << 3) & 112);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                i63.q qVar2 = (i63.q) this.CG;
                i63.b0 b0Var2 = (i63.b0) this.CH;
                Context context = (Context) this.CJ;
                fw fwVar2 = (fw) obj;
                h9.m mVar19 = (h9.m) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                int iF4 = g51.d.F(mVar19, fwVar2, iIntValue16, iIntValue16);
                if (g51.d.J6(mVar19, iF4)) {
                    h9.bf bfVar21 = (h9.bf) mVar19;
                    h01.bk.G(qVar2, (p69.b) g51.r.C(bfVar21, bfVar21.L(b0Var2) | bfVar21.N(context), new i62.cl(b0Var2, context, (byte) 2)), fwVar2, null, bfVar21, (iF4 << 6) & 896, 8);
                } else {
                    ((h9.bf) mVar19).C4();
                }
                return p51.b2.B;
            case 21:
                return B(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return C(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return D(obj, obj2, obj3);
            case 24:
                return F(obj, obj2, obj3);
            case 25:
                return G(obj, obj2, obj3);
            case 26:
                return H(obj, obj2, obj3);
            case 27:
                return J(obj, obj2, obj3);
            case 28:
                return K(obj, obj2, obj3);
            default:
                String str9 = (String) this.CG;
                j6.w wVar5 = (j6.w) this.CH;
                h9.c6 c6Var3 = (h9.c6) this.CJ;
                h9.m mVar20 = (h9.m) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                h9.bf bfVar22 = (h9.bf) mVar20;
                if (bfVar22.C1((iIntValue17 & 17) != 16, iIntValue17 & 1)) {
                    g51.h.B(bfVar22, dn.H(j6.s.CF, 1.0f), e4.b5.B(e4.q.D, j6.c.K2, bfVar22, 48));
                    g94.b1.D(str9, e4.q.B6(wVar5, 16.0f), null, null, 0L, c6Var3, bfVar22, 0, 28);
                    bfVar22.Z(true);
                } else {
                    bfVar22.C4();
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ bl(Object obj, Object obj2, p69.g gVar, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CJ = gVar;
        this.CH = obj2;
    }
}
