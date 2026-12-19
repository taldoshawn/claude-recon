package j77;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.icu.text.BreakIterator;
import android.icu.util.ULocale;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import com.anthropic.voice.internal.parts.HostCallOutstayed;
import com.anthropic.voice.internal.support.SilentException;
import d09.g6;
import d09.h9;
import d09.ms;
import d2.fn;
import d54.p5;
import d54.ss;
import d55.fc;
import d98.cg5;
import d98.v0;
import d98.x7;
import e00.f0;
import e4.cj;
import e4.dc;
import e4.dn;
import f36.xd;
import g86.cb;
import g86.cl;
import h0.kt;
import h03.bn;
import h03.bw;
import h03.c1;
import h14.fw;
import h14.g1;
import h9.c6;
import h9.j;
import h9.m;
import h95.bp;
import j49.d8;
import j49.h2;
import j77.cc;
import j77.ck;
import j77.f5;
import j78.gm;
import j78.h7;
import j78.h8;
import j78.md;
import j78.mf;
import j78.mg;
import j78.mh;
import j81.nv;
import j83.np;
import j83.nq;
import j84.bb2;
import j84.bj3;
import j84.bm4;
import j84.c40;
import j84.c70;
import j84.c99;
import j84.cw3;
import j84.cx2;
import j84.h6;
import j84.ph;
import j84.v2;
import j84.wt;
import j85.gl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import k07.dp;
import k09.f9;
import k09.jm;
import k09.jr;
import k09.js;
import k09.lp;
import k09.lq;
import k09.n1;
import k09.n5;
import k09.pb;
import k32.fm;
import k51.jj;
import k73.fz;
import l04.fk;
import l04.fr;
import l04.fs;
import l04.ft;
import l04.g2;
import l09.kw;
import m4.cg;
import m90.jk;
import m90.kb;
import n4.bs;
import org.chromium.net.R;
import p51.b2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f5 {
    public static volatile i9.d B;
    public static volatile i9.d C;

    public static final void B(j6.w wVar, int i, String str, String str2, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1927021720);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, wVar, i, i24, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))) {
            if ((i24 & 4) != 0) {
                wVar = j6.s.CF;
            }
            g51.h.B(bfVar, e4.dn.H(wVar, 1.0f), e4.dc.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.JX, bfVar, 6));
            bfVar.CD(-657110666);
            for (p51.k kVar : p52.v.T(new p51.k(str, new o5.m(5)), new p51.k(str2, new o5.m(6)))) {
                String str3 = (String) kVar.CF;
                o5.m mVar2 = (o5.m) kVar.CG;
                int i39 = mVar2.B;
                j93.b3 b3Var = j93.b4.B;
                n4.bs bsVar = j93.b4.D(bfVar).W.B.V;
                kt.C(str3, new e4.cj(1.0f, true), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, mVar2, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 130040);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e18.d(str, str2, wVar, i, i24, (byte) 4);
        }
    }

    public static final void B0(g98.d dVar, String str, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-880225685);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.V(bfVar, str, i, g51.d.F(bfVar, dVar, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            g51.h.B(bfVar, wVar, e4.dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            j93.b3 b3Var = j93.b4.B;
            long jBQ = j93.b4.B(bfVar).B.BQ();
            g98.j.D(dVar, null, e4.q.B8(j6.s.CF, 12.0f, 0.0f, 2), g98.l.CM, jBQ, bfVar, (iBN & 14) | 3504, 0);
            kt.C(str, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.L, bfVar, (iBN >> 3) & 14, 0, 131066);
            bfVar = bfVar;
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new xd(dVar, str, wVar, i, (byte) 1);
        }
    }

    public static final void B1(g98.d dVar, i9.d dVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(578011064);
        int iG7 = g51.d.G7(bfVar, dVar2, i, g51.d.F(bfVar, dVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            ck.F(null, i9.k.G(1544150102, new d52.bc_(dVar, (byte) 23), bfVar), null, null, null, dVar2, bfVar, ((iG7 << 12) & 458752) | 54, 28);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bb2(dVar, dVar2, i, (byte) 19);
        }
    }

    public static final void B2(final float f, final List list, final int i, final String str, p69.j jVar, final i9.d dVar, h9.m mVar, final int i24, final int i39) {
        final p69.j jVar2;
        j6.s sVar = j6.s.CF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-157807731);
        int iGM = g51.d.GM(bfVar, dVar, i24, g51.d.GL(bfVar, jVar, i24, i39, g51.d.BT(bfVar, str, i24, g51.d.B8(bfVar, i, i24, g51.d.H7(bfVar, list, i24, g51.d.B(bfVar, f, i24, i24))))));
        if (g51.d.J5(bfVar, iGM)) {
            p69.j jVar3 = jVar;
            if ((i39 & 16) != 0) {
                i9.d dVar2 = b0.C;
                jVar3 = dVar2;
                if (dVar2 == null) {
                    i9.d dVar3 = new i9.d(1520670773, new wt((byte) 23), false);
                    b0.C = dVar3;
                    jVar3 = dVar3;
                }
            }
            final h9.c6 c6Var = (h9.c6) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, false, new gl((byte) 27)), bfVar, 48);
            final p69.j jVar4 = jVar3;
            i9.d dVarG = i9.k.G(-344128866, new p69.k() { // from class: k00.d1
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    String strP;
                    j6.w wVar = (j6.w) obj;
                    h9.m mVar2 = (h9.m) obj2;
                    if (d54.dz.G((Integer) obj3, mVar2, wVar, mVar2)) {
                        final byte b = 0;
                        g51.h.B(mVar2, e4.q.BB(wVar, 0.0f, j77.ck.CL(4.0f, mVar2, 0), 0.0f, 0.0f, 13), e4.b5.B(e4.q.D, j6.c.K1, mVar2, 0));
                        final List list2 = list;
                        int size = list2.size();
                        final byte b44 = i;
                        int i100 = size - b44;
                        h9.c6 c6Var2 = c6Var;
                        if (i100 <= 0) {
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            bfVar2.CD(-352291127);
                            bfVar2.Z(false);
                            strP = null;
                        } else if (((Boolean) c6Var2.getValue()).booleanValue()) {
                            strP = fc.K((h9.bf) mVar2, 2066846852, R.string._0_resource_name_obfuscated_res_0x7f1410af, mVar2, false);
                        } else {
                            h9.bf bfVar3 = (h9.bf) mVar2;
                            bfVar3.CD(2066849335);
                            strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120108, i100, new Object[]{Integer.valueOf(i100)}, mVar2);
                            bfVar3.Z(false);
                        }
                        h9.bf bfVar4 = (h9.bf) mVar2;
                        final byte b56 = 1;
                        j77.ck.M(strP, ((Boolean) c6Var2.getValue()).booleanValue(), str, (p69.b) g51.r.C(mVar2, bfVar4.L(c6Var2), new cx2(c6Var2, (byte) 16)), i9.k.G(-1632115041, new p69.j() { // from class: k00.d3
                            @Override // p69.j
                            public final Object invoke(Object obj4, Object obj5) {
                                byte b78 = b;
                                p51.b2 b2Var = p51.b2.B;
                                byte b88 = b44;
                                List list3 = list2;
                                h9.m mVar3 = (h9.m) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                switch (b78) {
                                    case 0:
                                        if (!g51.d.J9(mVar3, iIntValue)) {
                                            ((h9.bf) mVar3).C4();
                                        } else {
                                            Iterator it = p52.b2.DJ(list3, b88).iterator();
                                            while (it.hasNext()) {
                                                ((p69.j) it.next()).invoke(mVar3, 0);
                                            }
                                        }
                                        break;
                                    default:
                                        if (!g51.d.J9(mVar3, iIntValue)) {
                                            ((h9.bf) mVar3).C4();
                                        } else {
                                            Iterator it2 = p52.b2.BT(list3, b88).iterator();
                                            while (it2.hasNext()) {
                                                ((p69.j) it2.next()).invoke(mVar3, 0);
                                            }
                                        }
                                        break;
                                }
                                return b2Var;
                            }
                        }, mVar2), i9.k.G(-859073090, new p69.j() { // from class: k00.d3
                            @Override // p69.j
                            public final Object invoke(Object obj4, Object obj5) {
                                byte b78 = b56;
                                p51.b2 b2Var = p51.b2.B;
                                byte b88 = b44;
                                List list3 = list2;
                                h9.m mVar3 = (h9.m) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                switch (b78) {
                                    case 0:
                                        if (!g51.d.J9(mVar3, iIntValue)) {
                                            ((h9.bf) mVar3).C4();
                                        } else {
                                            Iterator it = p52.b2.DJ(list3, b88).iterator();
                                            while (it.hasNext()) {
                                                ((p69.j) it.next()).invoke(mVar3, 0);
                                            }
                                        }
                                        break;
                                    default:
                                        if (!g51.d.J9(mVar3, iIntValue)) {
                                            ((h9.bf) mVar3).C4();
                                        } else {
                                            Iterator it2 = p52.b2.BT(list3, b88).iterator();
                                            while (it2.hasNext()) {
                                                ((p69.j) it2.next()).invoke(mVar3, 0);
                                            }
                                        }
                                        break;
                                }
                                return b2Var;
                            }
                        }, mVar2), jVar4, mVar2, 221184, 0);
                        bfVar4.Z(true);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar);
            if (o6.h.D(f, k67.bc_.J(560, bfVar)) >= 0) {
                bfVar.CD(1740123290);
                g51.h.B(bfVar, sVar, e4.dc.B(e4.q.B, j6.c.JX, bfVar, 0));
                if (1.0f <= 0.0d) {
                    e5.b.B("invalid weight; must be greater than zero");
                }
                ck.G((iGM >> 12) & 112, 0, bfVar, dVar, new e4.cj(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
                if (1.0f <= 0.0d) {
                    e5.b.B("invalid weight; must be greater than zero");
                }
                dVarG.invoke(new e4.cj(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), bfVar, 48);
                bfVar.Z(true);
                bfVar.Z(false);
                jVar2 = jVar3;
            } else {
                bfVar.CD(1740250297);
                ck.G((iGM >> 12) & 112, 1, bfVar, dVar, null);
                ck.S(bfVar, 0);
                dVarG.invoke(sVar, bfVar, 54);
                bfVar.Z(false);
                jVar2 = jVar3;
            }
        } else {
            bfVar.C4();
            jVar2 = jVar;
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: k00.d2
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    j77.f5.B2(f, list, i, str, jVar2, dVar, (h9.m) obj, iC2, i39);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void B3(lq lqVar, p69.b bVar, p69.b bVar2, p69.b bVar3, j6.w wVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1823054178);
        int iCN = g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, bVar3, i, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, lqVar, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(16.0f, true, new f62.bs((byte) 9)), j6.c.K2, bfVar, 54));
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.P;
            e4.d3 d3VarC = e4.q.C(0.0f, 6.0f, 1);
            j6.s sVar = j6.s.CF;
            c6.L(lqVar, e4.dn.H(sVar, 1.0f), 0.0f, 0L, bsVar, 2, null, null, 5, d3VarC, bfVar, (iCN & 14) | 906166320, 204);
            g86.bp bpVar = g86.bp.CH;
            g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14103e, bfVar), e4.dn.H(sVar, 1.0f), false, null, bpVar, null, null, null, null, 0, null, null, null, bVar, bfVar, 24624, (iCN << 6) & 7168, 8172);
            String str = lqVar.B;
            if (str == null || str.length() == 0) {
                bfVar.CD(-267317781);
                bfVar.Z(false);
                z = false;
            } else {
                bfVar.CD(129924138);
                z = !((Boolean) bfVar.Q(k67.cm.B)).booleanValue();
                bfVar.Z(false);
            }
            if (z) {
                bfVar.CD(-267263495);
                g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412fb, bfVar), e4.dn.H(sVar, 1.0f), false, null, bpVar, null, null, null, null, 0, null, null, null, bVar2, bfVar, 24624, (iCN << 3) & 7168, 8172);
                bfVar.Z(false);
            } else {
                bfVar.CD(-267037350);
                bfVar.Z(false);
            }
            g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14281b, bfVar), e4.dn.H(sVar, 1.0f), false, null, null, null, null, null, null, 0, null, null, null, bVar3, bfVar, 48, iCN & 7168, 8188);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h2(lqVar, bVar, bVar2, (Object) bVar3, wVar, i, (byte) 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0257  */
    /* JADX WARN: Code duplicated, block: B:49:0x0110  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:93:0x0246  */
    public static final void B4(final d32.f fVar, final p69.b bVar, final boolean z, final p69.j jVar, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final g67.bv bvVar, h9.m mVar, final int i, final int i24) {
        h9.ct ctVarB5;
        p69.j jVar2;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        g67.bv bvVar2 = bvVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(869916281);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.J(fVar != null ? fVar.ordinal() : -1) ? 4 : 2) | i;
        }
        int iHV = g51.d.HV(bfVar, bvVar2, i, i24, g51.d.GQ(bfVar, bVar4, i, g51.d.GP(bfVar, bVar3, i, i24, g51.d.GK(bfVar, bVar2, i, i24, g51.d.GH(bfVar, jVar, i, i24, g51.d.BP(bfVar, z, i, i24, g51.d.G7(bfVar, bVar, i, i39)))))));
        if (g51.d.JB(bfVar, iHV)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 128) != 0) {
                    bvVar2 = (g67.bv) g17.b.C(g67.bv.class, bfVar);
                    iHV &= -29360129;
                }
                ctVarB5.F = jVar2;
            }
            bfVar.C4();
            if ((i24 & 128) != 0) {
                iHV &= -29360129;
            }
            bfVar.B0();
            bvVar = bvVar2;
            if (fVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 1;
                jVar2 = new p69.j() { // from class: k25.b
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        b2 b2Var = b2.B;
                        int i100 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = j.C2(i100 | 1);
                                f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC2, i24);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = j.C2(i100 | 1);
                                f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC3, i24);
                                break;
                            case 2:
                                ((Integer) obj2).getClass();
                                int iC4 = j.C2(i100 | 1);
                                f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC4, i24);
                                break;
                            case 3:
                                ((Integer) obj2).getClass();
                                int iC5 = j.C2(i100 | 1);
                                f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC5, i24);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC6 = j.C2(i100 | 1);
                                f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC6, i24);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                int iOrdinal = fVar.ordinal();
                boolean z15 = true;
                int i100 = R.string._0_resource_name_obfuscated_res_0x7f1426fe;
                if (iOrdinal != 0) {
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f1426fb;
                    if (iOrdinal == 1) {
                        i100 = R.string._0_resource_name_obfuscated_res_0x7f1426fd;
                        if (z) {
                            i100 = R.string._0_resource_name_obfuscated_res_0x7f1426fc;
                        }
                    }
                }
                h9.c6 c6VarV = h9.j.V(bvVar2.D, bfVar, 0, 3);
                if (((Boolean) c6VarV.getValue()).booleanValue()) {
                    bfVar.CD(-1529043435);
                    z8 = !((Boolean) bfVar.Q(l01.n.B)).booleanValue();
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-155704992);
                    bfVar.Z(false);
                    z8 = false;
                }
                if (z8) {
                    bfVar.CD(-155669678);
                    g35.h hVar = new g35.h(i100);
                    if (((iHV & 29360128) ^ 12582912) <= 8388608 || !bfVar.N(bvVar2)) {
                        z14 = (iHV & 12582912) == 8388608;
                    }
                    if ((((iHV & 57344) ^ 24576) <= 16384 || !bfVar.L(bVar2)) && (iHV & 24576) != 16384) {
                        z15 = false;
                    }
                    h47.d.W(hVar, null, (p69.g) g51.r.C(bfVar, z15 | z14 | g51.r.D(iHV, 133120), new c70((Object) bvVar2, (Object) bVar2, (Object) jVar, (Object) bVar3, (byte) 21)), bfVar, 0, 2);
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 2;
                    jVar2 = new p69.j() { // from class: k25.b
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b44;
                            b2 b2Var = b2.B;
                            int i101 = i;
                            switch (b410) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = j.C2(i101 | 1);
                                    f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC2, i24);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC3 = j.C2(i101 | 1);
                                    f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC3, i24);
                                    break;
                                case 2:
                                    ((Integer) obj2).getClass();
                                    int iC4 = j.C2(i101 | 1);
                                    f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC4, i24);
                                    break;
                                case 3:
                                    ((Integer) obj2).getClass();
                                    int iC5 = j.C2(i101 | 1);
                                    f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC5, i24);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC6 = j.C2(i101 | 1);
                                    f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC6, i24);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    Object objM = e8.l.M(-155432311, false, bfVar);
                    if (objM == h9.l.B) {
                        objM = d37.b5.G(!((Boolean) bVar4.invoke()).booleanValue(), bfVar);
                    }
                    h9.c6 c6Var = (h9.c6) objM;
                    if (((Boolean) c6Var.getValue()).booleanValue()) {
                        p69.b bVar5 = (p69.b) g51.r.C(bfVar, g86.d2.L(bfVar, -154915479, iHV, false, 2080), new e05.q((byte) 2, bVar, jVar));
                        if (((iHV & 57344) ^ 24576) <= 16384 || !bfVar.L(bVar2)) {
                            z10 = (iHV & 24576) == 16384;
                        }
                        if (((iHV & 29360128) ^ 12582912) <= 8388608 || !bfVar.N(bvVar2)) {
                            z11 = (iHV & 12582912) == 8388608;
                        }
                        V(bVar5, (p69.b) g51.r.C(bfVar, z11 | z10 | g51.r.D(iHV, 133120), new c99((Object) bVar2, (Object) bvVar2, (Object) jVar, (Object) bVar3, (byte) 28)), bfVar, i100, 0);
                    } else {
                        bfVar.CD(-155328709);
                        if (g90.d2.BR(false, bfVar, 1)) {
                            d83.g gVar = (d83.g) g17.b.C(d83.g.class, bfVar);
                            Boolean bool = (Boolean) c6VarV.getValue();
                            bool.getClass();
                            g35.h hVar2 = new g35.h(i100);
                            boolean zN = bfVar.N(gVar) | g51.r.D(iHV, 1048576);
                            if (((57344 & iHV) ^ 24576) <= 16384 || !bfVar.L(bVar2)) {
                                z12 = (iHV & 24576) == 16384;
                            }
                            boolean z16 = zN | z12;
                            if (((iHV & 29360128) ^ 12582912) <= 8388608 || !bfVar.N(bvVar2)) {
                                z13 = (iHV & 12582912) == 8388608;
                            }
                            h47.d.V(bool, hVar2, null, (p69.g) g51.r.C(bfVar, g51.r.D(iHV, 133120) | z16 | z13 | bfVar.J(i100), new f44.c4(gVar, bVar4, i100, bVar2, bvVar2, jVar, bVar3, c6Var)), bfVar, 0);
                            bfVar.Z(false);
                            ctVarB5 = bfVar.B5();
                            if (ctVarB5 == null) {
                                return;
                            }
                            final byte b56 = 4;
                            jVar2 = new p69.j() { // from class: k25.b
                                @Override // p69.j
                                public final Object invoke(Object obj, Object obj2) {
                                    byte b410 = b56;
                                    b2 b2Var = b2.B;
                                    int i101 = i;
                                    switch (b410) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int iC2 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC2, i24);
                                            break;
                                        case 1:
                                            ((Integer) obj2).getClass();
                                            int iC3 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC3, i24);
                                            break;
                                        case 2:
                                            ((Integer) obj2).getClass();
                                            int iC4 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC4, i24);
                                            break;
                                        case 3:
                                            ((Integer) obj2).getClass();
                                            int iC5 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC5, i24);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int iC6 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC6, i24);
                                            break;
                                    }
                                    return b2Var;
                                }
                            };
                        } else {
                            bfVar.Z(false);
                            ctVarB5 = bfVar.B5();
                            if (ctVarB5 == null) {
                                return;
                            }
                            final byte b78 = 3;
                            jVar2 = new p69.j() { // from class: k25.b
                                @Override // p69.j
                                public final Object invoke(Object obj, Object obj2) {
                                    byte b410 = b78;
                                    b2 b2Var = b2.B;
                                    int i101 = i;
                                    switch (b410) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int iC2 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC2, i24);
                                            break;
                                        case 1:
                                            ((Integer) obj2).getClass();
                                            int iC3 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC3, i24);
                                            break;
                                        case 2:
                                            ((Integer) obj2).getClass();
                                            int iC4 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC4, i24);
                                            break;
                                        case 3:
                                            ((Integer) obj2).getClass();
                                            int iC5 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC5, i24);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int iC6 = j.C2(i101 | 1);
                                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC6, i24);
                                            break;
                                    }
                                    return b2Var;
                                }
                            };
                        }
                    }
                }
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b88 = 0;
            jVar2 = new p69.j() { // from class: k25.b
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b88;
                    b2 b2Var = b2.B;
                    int i101 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = j.C2(i101 | 1);
                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC2, i24);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC3 = j.C2(i101 | 1);
                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC3, i24);
                            break;
                        case 2:
                            ((Integer) obj2).getClass();
                            int iC4 = j.C2(i101 | 1);
                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC4, i24);
                            break;
                        case 3:
                            ((Integer) obj2).getClass();
                            int iC5 = j.C2(i101 | 1);
                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC5, i24);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC6 = j.C2(i101 | 1);
                            f5.B4(fVar, bVar, z, jVar, bVar2, bVar3, bVar4, bvVar, (m) obj, iC6, i24);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    public static final void B5(List list, int i, p69.j jVar, p69.g gVar, p69.g gVar2, p69.j jVar2, j6.w wVar, h9.m mVar, int i24) {
        boolean z;
        Object next;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1816805870);
        int iH4 = g51.d.H4(bfVar, list, i24, i24);
        if ((i24 & 48) == 0) {
            iH4 |= bfVar.J(fn.X(i)) ? 32 : 16;
        }
        int iDM = g51.d.DM(bfVar, wVar, i24, 0, g51.d.GM(bfVar, jVar2, i24, g51.d.GJ(bfVar, gVar2, i24, g51.d.GF(bfVar, gVar, i24, g51.d.GB(bfVar, jVar, i24, iH4)))));
        if (g51.d.JD(bfVar, iDM)) {
            k76.d dVar = (k76.d) j3.b.G(new Object[0], k76.d.D, (p69.b) g51.r.C(bfVar, false, new k63.c8((byte) 29)), bfVar, 384);
            if ((iDM & 14) != 4) {
                z = false;
                if ((iDM & 8) != 0 && bfVar.N(list)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h9.j.L(bfVar, list, (p69.j) g51.r.C(bfVar, bfVar.L(dVar) | z, new n(list, dVar, (byte) 27)));
            List list2 = list;
            if (list == null) {
                list2 = k76.n.B;
            }
            jj jjVarBJ = k51.b4.BJ(bfVar);
            h05.b.G(wVar, (p69.g) g51.r.C(bfVar, g51.r.D(iDM, 16384) | bfVar.N(list2) | g51.r.D(iDM, 131104) | bfVar.L(dVar) | bfVar.L(jjVarBJ) | g51.r.D(iDM, 2304), new f44.c4(gVar2, list2, jVar2, i, dVar, jjVarBJ, jVar, gVar)), bfVar, (iDM >> 18) & 14, 0);
            byte b = 1;
            if (i == 1) {
                bfVar.CD(-2101205735);
                p78.m mVar2 = new p78.m(p78.t.BX(p78.t.BR(new p52.b0(list2, b), k76.p.CF), new k69.h((byte) 16)));
                do {
                    next = null;
                    if (!mVar2.hasNext()) {
                        break;
                    } else {
                        next = mVar2.next();
                    }
                } while (!dVar.B().contains((k76.q) ((p51.k) next).CF));
                p51.k kVar = (p51.k) next;
                if (kVar == null) {
                    bfVar.CD(-712868344);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-712868343);
                    k76.q qVar = (k76.q) kVar.CF;
                    k76.g gVar3 = (k76.g) kVar.CG;
                    bfVar.C8(-1293850901, qVar);
                    f7.X(gVar3, (p69.b) g51.r.C(bfVar, bfVar.L(dVar) | bfVar.L(qVar), new k59.bg(dVar, qVar, (byte) 19)), bfVar, 0);
                    bfVar.Z(false);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-712421292);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.cj(list, i, jVar, gVar, gVar2, jVar2, wVar, i24);
        }
    }

    public static final g06.j B6(int i) {
        int iX = fn.X(i);
        if (iX != 0) {
            return iX != 1 ? new g06.j(g06.p.CK, null, 150, 10) : new g06.j(g06.p.CH, null, 300, 10);
        }
        return new g06.j(g06.p.CP, null, 0, 14);
    }

    public static final q02.z B7(String str) {
        if (str == null) {
            return null;
        }
        try {
            return q02.w.B(q02.z.Companion, str);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Enum B8(b6.s sVar, String str, String str2, boolean z, g73.b bVar, bj3 bj3Var) {
        c0.j jVarD;
        d59.bg bgVar;
        Object lVar;
        Object objV = bj3Var.CG;
        boolean z8 = bj3Var.CH;
        d59.bg bgVar2 = d59.bg.CF;
        try {
            if (!z8) {
                p51.j.F(objV);
                KeyguardManager keyguardManager = (KeyguardManager) sVar.getSystemService(KeyguardManager.class);
                bgVar = d59.bg.CH;
                if (keyguardManager != null) {
                    Intent intentCreateConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(str, str2);
                    if (intentCreateConfirmDeviceCredentialIntent != null) {
                        p90.b0 b0VarC = p90.b9.C();
                        jVarD = sVar.getActivityResultRegistry().D(bVar.B().D(), new c1.n(), new io.sentry.android.core.ch(b0VarC, (byte) 1));
                        try {
                            jVarD.B(intentCreateConfirmDeviceCredentialIntent, null);
                            lVar = p51.b2.B;
                        } catch (Throwable th) {
                            lVar = new p51.l(th);
                        }
                        if (!(lVar instanceof p51.l)) {
                            bj3Var.CJ = jVarD;
                            bj3Var.CH = true;
                            objV = b0VarC.V(bj3Var);
                            p59.b bVar2 = p59.b.CF;
                            if (objV == bVar2) {
                                return bVar2;
                            }
                        }
                        jVarD.C();
                        return bgVar;
                    }
                    if (!z) {
                        return bgVar2;
                    }
                }
                return bgVar;
            }
            jVarD = (c0.j) bj3Var.CJ;
            p51.j.F(objV);
            int iIntValue = ((Number) objV).intValue();
            bgVar = bgVar2;
            if (iIntValue != -1) {
                bgVar = d59.bg.CG;
            }
            jVarD.C();
            return bgVar;
        } catch (Throwable th2) {
            jVarD.C();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x011b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00f0 -> B:35:0x00f3). Please report as a decompilation issue!!! */
    public static Object B9(k50.c cVar, m1.bh bhVar, float f, float f22, k50.f fVar) {
        Iterator itS;
        int i;
        Object objJ;
        p69.j jVar;
        long jFloatToRawIntBits;
        long j;
        p59.b bVar;
        Object objInvoke = fVar.CM;
        p51.j.F(objInvoke);
        if (fVar.CN) {
            i = fVar.CL;
            f22 = fVar.CK;
            f = fVar.CJ;
            itS = fVar.CH;
            bhVar = fVar.CG;
            cVar = fVar.CF;
        } else {
            itS = c68.p.S(cVar.G);
            i = 0;
            while (true) {
                if (itS.hasNext()) {
                    return Boolean.valueOf(i != 0);
                }
                n1.b0 b0Var = (n1.b0) itS.next();
                d0.bt btVar = b0Var.P().CF;
                m3.b9 b9Var = b0Var.D;
                objJ = btVar.J(n1.t.G);
                if (objJ == null) {
                    objJ = null;
                }
                jVar = (p69.j) objJ;
                if (jVar == null && ((m3.v) b9Var.KN.G).LH.K2 && bhVar.H()) {
                    k2.f fVarBV = bhVar.BV((m3.v) b9Var.KN.G, true);
                    if (btVar.D(n1.b4.B3)) {
                        k2.f fVar2 = cVar.H;
                        if (fVar2.C < f || fVar2.F > f22) {
                            float fBH = BH(b0Var, Float.intBitsToFloat((int) (fVar2.H() & 4294967295L)) - ((f + f22) / 2.0f));
                            long jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                            jFloatToRawIntBits = Float.floatToRawIntBits(fBH);
                            j = jFloatToRawIntBits2 << 32;
                            k2.d dVar = new k2.d(j | (jFloatToRawIntBits & 4294967295L));
                            fVar.CF = cVar;
                            fVar.CG = bhVar;
                            fVar.CH = itS;
                            fVar.CJ = f;
                            fVar.CK = f22;
                            fVar.CL = i;
                            fVar.CN = true;
                            objInvoke = jVar.invoke(dVar, fVar);
                            bVar = p59.b.CF;
                            if (objInvoke == bVar) {
                                return bVar;
                            }
                        }
                    } else if (fVarBV.R()) {
                        continue;
                    } else {
                        k2.f fVar3 = cVar.H;
                        if (fVar3.B < fVarBV.B || fVar3.D > fVarBV.D) {
                            long jFloatToRawIntBits3 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar3.H() >> 32)) - Float.intBitsToFloat((int) (fVarBV.H() >> 32)));
                            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                            j = jFloatToRawIntBits3 << 32;
                            k2.d dVar2 = new k2.d(j | (jFloatToRawIntBits & 4294967295L));
                            fVar.CF = cVar;
                            fVar.CG = bhVar;
                            fVar.CH = itS;
                            fVar.CJ = f;
                            fVar.CK = f22;
                            fVar.CL = i;
                            fVar.CN = true;
                            objInvoke = jVar.invoke(dVar2, fVar);
                            bVar = p59.b.CF;
                            if (objInvoke == bVar) {
                                return bVar;
                            }
                        }
                    }
                }
            }
        }
        long j30 = ((k2.d) objInvoke).B;
        if (Math.abs(Float.intBitsToFloat((int) (j30 & 4294967295L))) + Math.abs(Float.intBitsToFloat((int) (j30 >> 32))) >= 1.0f) {
            i = 1;
        }
        while (true) {
            if (itS.hasNext()) {
                return Boolean.valueOf(i != 0);
            }
            n1.b0 b0Var2 = (n1.b0) itS.next();
            d0.bt btVar2 = b0Var2.P().CF;
            m3.b9 b9Var2 = b0Var2.D;
            objJ = btVar2.J(n1.t.G);
            if (objJ == null) {
                objJ = null;
            }
            jVar = (p69.j) objJ;
            if (jVar == null) {
            }
        }
    }

    public static final k3.l BB(k3.l lVar) {
        k3.l lVarB = k3.p.B();
        lVarB.C(lVar, 0L);
        return lVarB;
    }

    public static final String BC(Integer num, h9.m mVar) {
        long jF;
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue > 900) {
            jF = p72.c.F((((double) iIntValue) * 1.0E9d) / 1024.0d);
            if (jF < 900000001) {
                jF = 900000001;
            }
        } else {
            jF = ((long) iIntValue) * 1000000;
        }
        return j78.cf.C9(jF, mVar);
    }

    public static final String BD(q02.s sVar, q02.s sVar2, k55.b3 b3Var, h9.m mVar, int i, int i24) {
        if ((i24 & 4) != 0) {
            b3Var = k55.b3.CF;
        }
        boolean z = (i24 & 8) == 0;
        boolean z8 = b3Var == k55.b3.CH;
        if (q02.t.B(sVar, sVar2) < 7) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1467700353);
            String strC0 = f7.C0(sVar.D(), z, !z8, bfVar, (i >> 6) & 112, 0);
            bfVar.Z(false);
            return strC0;
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(1467702701);
        String strBS = BS(sVar, z8 ? 5 : 4, bfVar2, 0);
        bfVar2.Z(false);
        return strBS;
    }

    public static final l04.c3 BF(k57.b bVar, l04.f2 f2Var) {
        l04.c3 c3Var = (l04.c3) bVar.CH;
        l04.dt dtVar = f2Var.D;
        if (p70.q.H(dtVar != null ? dtVar.JX : null, (l04.fd) bVar.CG)) {
            if (c3Var instanceof l04.c0) {
                int iBS = j78.k.BS(((l04.c0) c3Var).B);
                l04.dt dtVar2 = f2Var.D;
                if (dtVar2 != null) {
                    f2Var.C(new l04.dx(dtVar2, iBS));
                    return c3Var;
                }
            } else {
                if (c3Var instanceof l04.c2) {
                    f2Var.D(((l04.c2) c3Var).JX);
                    return c3Var;
                }
                l04.dt dtVar3 = f2Var.D;
                if (dtVar3 != null) {
                    f2Var.D = null;
                    f2Var.C(new l04.dv(dtVar3));
                }
            }
        }
        return c3Var;
    }

    public static final j78.c1 BG(Integer num, Integer num2, boolean z, boolean z8, boolean z10, Integer num3, boolean z11, List list) {
        mh mgVar;
        if (num == null || num2 == null) {
            return null;
        }
        if (z11) {
            mgVar = md.CH;
        } else {
            mgVar = z ? mf.CH : new mg(num3, z8, z10);
        }
        return new j78.c1(num.intValue(), list != null ? new j78.c3(list) : new j78.c2(num2.intValue()), mgVar);
    }

    public static final float BH(n1.b0 b0Var, float f) {
        return ((n1.s) b0Var.P().D(n1.b4.B3)).D ? -f : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    public static final k57.b BJ(l04.fd fdVar, g2 g2Var, d37.bb bbVar) {
        String str;
        ft fsVar;
        k32.dg dgVar;
        String str2;
        Object c1Var;
        String str3 = fdVar.G;
        if (str3 != null) {
            k32.c cVar = new k32.c(str3);
            if (p70.q.H(cVar.B, g2Var.CF)) {
                cVar = null;
            }
            String str4 = cVar != null ? cVar.B : null;
            if (str4 != null) {
                fsVar = new fr(str4);
            } else {
                str = fdVar.F;
                fsVar = null;
                if (str != null) {
                    dgVar = new k32.dg(str);
                    if (p70.q.H(dgVar.B, g2Var.CG)) {
                        dgVar = null;
                    }
                    str2 = dgVar != null ? dgVar.B : null;
                    if (str2 != null) {
                        fsVar = new fs(str2);
                    }
                }
            }
        } else {
            str = fdVar.F;
            fsVar = null;
            if (str != null) {
                dgVar = new k32.dg(str);
                if (p70.q.H(dgVar.B, g2Var.CG)) {
                    dgVar = null;
                }
                if (dgVar != null) {
                }
                if (str2 != null) {
                    fsVar = new fs(str2);
                }
            }
        }
        if (fsVar != null) {
            c1Var = new l04.c0(fsVar);
        } else if (((Boolean) bbVar.invoke(new fk(fdVar.B))).booleanValue()) {
            l04.fd fdVarN = fdVar.N(g2Var);
            c1Var = fdVarN != null ? new l04.c1(fdVarN) : new l04.c2(l04.fc.CF);
        } else {
            c1Var = new l04.c2(l04.fc.CG);
        }
        return new k57.b(fdVar, c1Var, false, (byte) 6);
    }

    public static final int BK(d09.cz czVar) {
        if (!czVar.F) {
            return 1;
        }
        List list = czVar.C;
        if (list != null && list.isEmpty()) {
            return 3;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((d09.fd) it.next()).B != ms.CF) {
                return 2;
            }
        }
        return 3;
    }

    public static final int BL(n1 n1Var) {
        Integer num = n1Var.B;
        if (num == null) {
            return 4;
        }
        if (num.intValue() <= 0) {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return 4;
    }

    public static final boolean BM(d09.ct ctVar) {
        if (ctVar.Q) {
            return true;
        }
        return !ctVar.B40() && ctVar.F.isEmpty() && ctVar.M == null;
    }

    public static final k00.bq BN(int i, pb pbVar, k00.dh dhVar, final int i24, k09.d4 d4Var, boolean z, k00.v vVar, i9.d dVar) {
        k09.dh dhVar2 = d4Var.N;
        final g35.h hVar = null;
        if (dhVar2 != null) {
            int iOrdinal = dhVar2.ordinal();
            if (iOrdinal == 1) {
                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1410aa);
            } else if (iOrdinal == 2) {
                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1410ab);
            } else if (iOrdinal == 3) {
                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f141076);
            } else if (iOrdinal == 4) {
                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1410e1);
            } else {
                if (iOrdinal != 5) {
                    return null;
                }
                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1410e6);
            }
        }
        if (hVar != null && hVar.B == R.string._0_resource_name_obfuscated_res_0x7f1410aa) {
            if (dhVar == k00.dh.DATA_USAGE) {
                dhVar = null;
            }
            return new k00.bq(i, pbVar, dhVar, null, null, new i9.d(494756003, new p69.l() { // from class: k00.cx
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    h9.m mVar = (h9.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    h9.bf bfVar = (h9.bf) mVar;
                    if (bfVar.C1((iIntValue & 129) != 128, iIntValue & 1)) {
                        j77.ck.B0(0, 2, bfVar, g35.f.T(hVar.B, new Object[]{Integer.valueOf(i24)}, bfVar), null);
                    } else {
                        bfVar.C4();
                    }
                    return p51.b2.B;
                }
            }, true), 24);
        }
        if (hVar != null) {
            return new k00.bq(i, pbVar, dhVar, null, null, new i9.d(895400602, new f31.bw((Object) hVar, (byte) 19), true), 24);
        }
        k09.dk dkVar = d4Var.P;
        if (dkVar == k09.dk.CG) {
            return new k00.bq(i, pbVar, dhVar, null, new g00.cd(R.string._0_resource_name_obfuscated_res_0x7f141097, z, vVar), null, 40);
        }
        if (dkVar == k09.dk.CF) {
            return new k00.bq(i, pbVar, dhVar, null, null, dVar, 24);
        }
        return null;
    }

    public static final boolean BP(nq nqVar, nq nqVar2) {
        String string;
        String str;
        String string2;
        String str2 = nqVar.M;
        String str3 = nqVar2.M;
        if (str2 != null && str3 != null) {
            return str2.equals(str3);
        }
        String str4 = nqVar.C;
        if (str4 == null || (string = p79.x.FG(str4).toString()) == null) {
            return false;
        }
        if (string.length() == 0) {
            string = null;
        }
        if (string == null || (str = nqVar2.C) == null || (string2 = p79.x.FG(str).toString()) == null) {
            return false;
        }
        if (string2.length() == 0) {
            string2 = null;
        }
        if (string2 != null) {
            return string.equalsIgnoreCase(string2);
        }
        return false;
    }

    public static final p53.d BQ(String str, String str2) {
        p53.d dVarP = p52.v.P();
        BreakIterator lineInstance = BreakIterator.getLineInstance(ULocale.forLanguageTag(str2));
        lineInstance.setText(str);
        lineInstance.first();
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            dVarP.add(Integer.valueOf(next));
        }
        return p52.v.J(dVarP);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    public static final String BR(k09.dc dcVar, List list, Integer num, Integer num2, h9.m mVar) {
        q02.s sVarB1 = f6.B1(dcVar.G);
        if (sVarB1 == null || list.size() <= 2) {
            sVarB1 = null;
        } else {
            if ((num != null ? num.intValue() : 0) * 2 <= (num2 != null ? num2.intValue() : 0)) {
                sVarB1 = null;
            }
        }
        h9.bf bfVar = (h9.bf) mVar;
        if (sVarB1 == null) {
            bfVar.CD(1386087231);
            bfVar.Z(false);
            return null;
        }
        bfVar.CD(1386087232);
        String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1410c7, new Object[]{BC(num, bfVar), BS(sVarB1, 0, bfVar, 2)}, bfVar);
        bfVar.Z(false);
        return strT;
    }

    public static final String BS(q02.s sVar, int i, h9.m mVar, int i24) {
        if ((i24 & 2) != 0) {
            i = 4;
        }
        k55.j jVarBV = j78.k.BV(mVar, 0, 1);
        q02.p pVar = q02.b3.C;
        return p79.b5.C2(jVarBV.B.H(kb.F(sVar, pVar), i, jVarBV.C, pVar), ' ', (char) 160);
    }

    public static final j6.w BT(boolean z, h9.bf bfVar) {
        j6.w wVarK;
        j6.s sVar = j6.s.CF;
        j6.w wVarH = e4.dn.H(sVar, 1.0f);
        if (z) {
            bfVar.CD(809700755);
            wVarK = g99.h.H(sVar, null, bfVar, 1);
        } else {
            bfVar.CD(809701982);
            j93.b3 b3Var = j93.b4.B;
            long j = j93.b4.B(bfVar).M;
            j93.b4.B.getClass();
            wVarK = d5.t.K(sVar, j, j93.b3.G);
        }
        bfVar.Z(false);
        return e4.q.B6(wVarH.TS(wVarK), 16.0f);
    }

    public static final float BV(h9.m mVar) {
        float fBD;
        h9.bf bfVar = (h9.bf) mVar;
        if (((Boolean) ((p69.b) bfVar.Q(g87.l.B)).invoke()).booleanValue()) {
            bfVar.CD(1963640545);
            fBD = f04.dp.BD(bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(1963639353);
            bfVar.Z(false);
            fBD = 24.0f;
        }
        return (fBD - 6.0f) + 0.0f;
    }

    public static final String BW(k09.d6 d6Var, k55.b3 b3Var, h9.m mVar) {
        if (f6.BP(d6Var)) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-2009617038);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1410e4, new Object[]{CH(d6Var.C, b3Var, bfVar, 0)}, bfVar);
            bfVar.Z(false);
            return strT;
        }
        Integer num = d6Var.Z;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = d6Var.V;
        if (iIntValue > (num2 != null ? num2.intValue() : 0)) {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(-2009612319);
            String strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1410e8, new Object[]{BC(d6Var.Z, bfVar2)}, bfVar2);
            bfVar2.Z(false);
            return strT2;
        }
        h9.bf bfVar3 = (h9.bf) mVar;
        bfVar3.CD(-2009609367);
        String strT3 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1410e5, new Object[]{BC(d6Var.V, bfVar3)}, bfVar3);
        bfVar3.Z(false);
        return strT3;
    }

    public static final int BX(q02.z zVar, q02.z zVar2) {
        q02.p pVar = q02.b3.C;
        return (int) p80.j.B6(kb.BB(zVar2, pVar).F(kb.BB(zVar, pVar)), p80.m.MINUTES);
    }

    public static final String BZ(k55.b2 b2Var, q02.z zVar) {
        return b2Var.B(zVar.CF.getHour(), zVar.CF.getMinute());
    }

    public static final void C(k09.d6 d6Var, q02.s sVar, k00.v vVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-470445297);
        int iHB = g51.d.HB(bfVar, vVar, i, g51.d.G7(bfVar, sVar, i, g51.d.F(bfVar, d6Var, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            boolean z = f6.BQ(d6Var) > f6.BK(d6Var);
            Integer num = z ? d6Var.X : d6Var.D;
            ck.C(d6Var, vVar, null, i9.k.G(1906348655, new h10.b4(d6Var, f6.B1(d6Var.K), sVar, f6.B1(d6Var.B2), z, num != null ? num.intValue() : 0, (byte) 1), bfVar), bfVar, (iHB & 14) | 3136 | ((iHB >> 3) & 112), 4);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new v2(d6Var, sVar, vVar, i, (byte) 22);
        }
    }

    public static final String C0(np npVar) {
        String strV;
        String str = npVar.K2;
        if (str != null && (strV = k33.t.V(str)) != null) {
            if (k33.t.H(strV)) {
                strV = null;
            }
            if (strV != null) {
                if (k33.b1.L(strV) <= 1000) {
                    return strV;
                }
                int iB6 = k33.b1.B6(strV, 0, 1000);
                if (!((Boolean) k26.b0.C3(strV).invoke(Integer.valueOf(iB6))).booleanValue()) {
                    Object objInvoke = k26.b0.C1(strV).invoke(Integer.valueOf(iB6));
                    if (((Number) objInvoke).intValue() <= 0) {
                        objInvoke = null;
                    }
                    Integer num = (Integer) objInvoke;
                    if (num != null) {
                        iB6 = num.intValue();
                    }
                }
                String string = p79.x.FJ(strV.substring(0, iB6)).toString();
                if (!k33.t.H(string)) {
                    return string;
                }
            }
        }
        return null;
    }

    public static Object C1(kw kwVar, bj3 bj3Var) throws Throwable {
        AudioTrack audioTrackBuild;
        Object objC2 = bj3Var.CG;
        if (bj3Var.CH) {
            audioTrackBuild = (AudioTrack) bj3Var.CJ;
            try {
                p51.j.F(objC2);
            } catch (Throwable th) {
                th = th;
                audioTrackBuild.release();
                throw th;
            }
        } else {
            p51.j.F(objC2);
            byte[] bArr = kwVar.CF;
            Iterator it = new p76.n(0, 3, 1).iterator();
            int i = 0;
            while (((p76.m) it).CH) {
                int iNextInt = ((p52.bh) it).nextInt();
                i += (bArr[iNextInt + 20] & 255) << (iNextInt * 8);
            }
            p76.n nVarX = p76.v.X((i * 12) + 24, bArr.length - 4);
            AudioTrack.Builder builder = new AudioTrack.Builder();
            AudioAttributes.Builder contentType = new AudioAttributes.Builder().setUsage(1).setContentType(1);
            if (Build.VERSION.SDK_INT >= 29) {
                contentType.setAllowedCapturePolicy(3);
            }
            audioTrackBuild = builder.setAudioAttributes(contentType.build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(16000).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(6400).build();
            audioTrackBuild.getClass();
            try {
                audioTrackBuild.play();
                p70.b7 b7Var = new p70.b7();
                int i24 = nVarX.CF;
                int i39 = nVarX.CG;
                int iBW = jk.BW(i24, i39, 3200);
                if (i24 <= iBW) {
                    while (true) {
                        p90.b9.X(bj3Var.getContext());
                        C2(b7Var, audioTrackBuild);
                        if (audioTrackBuild.write(kwVar.CF, i24, Math.min(3200, (i39 + 1) - i24)) < 0) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (i24 == iBW) {
                            break;
                        }
                        i24 += 3200;
                    }
                }
                p80.h hVar = p80.j.CG;
                long jW = p80.l.W(1, p80.m.SECONDS);
                bm4 bm4Var = new bm4((Object) audioTrackBuild, (Object) nVarX, (Object) b7Var, (byte) 15);
                bj3Var.CJ = audioTrackBuild;
                bj3Var.CH = true;
                objC2 = p90.b9.C2(jW, bm4Var, bj3Var);
                p59.b bVar = p59.b.CF;
                if (objC2 == bVar) {
                    return bVar;
                }
            } catch (Throwable th2) {
                th = th2;
                audioTrackBuild.release();
                throw th;
            }
        }
        audioTrackBuild.release();
        return p51.b2.B;
    }

    public static final void C2(p70.b7 b7Var, AudioTrack audioTrack) {
        AudioDeviceInfo routedDevice = audioTrack.getRoutedDevice();
        Integer numValueOf = routedDevice != null ? Integer.valueOf(routedDevice.getId()) : null;
        Object obj = b7Var.CF;
        if (obj == null || p70.q.H(numValueOf, obj)) {
            b7Var.CF = numValueOf;
        } else {
            p99.d.Q("Check failed.");
        }
    }

    public static Object C3(String str, p69.g gVar, e82.b bVar) {
        Object obj = bVar.CH;
        try {
            if (bVar.CJ) {
                str = bVar.CG;
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                bVar.CG = str;
                bVar.CJ = true;
                Object objInvoke = gVar.invoke(bVar);
                p59.b bVar2 = p59.b.CF;
                if (objInvoke == bVar2) {
                    return bVar2;
                }
            }
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                p90.b9.X(bVar.getContext());
            }
            C5(th, str, 0, null, null, 124);
        }
        return p51.b2.B;
    }

    public static final k55.t C4(h9.bf bfVar) {
        k55.c cVarC = k55.r.C(true, bfVar, 0);
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141057, bfVar);
        boolean zL = bfVar.L(cVarC) | bfVar.L(strS);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new k55.t(cVarC, strS);
            bfVar.CQ(objBV);
        }
        return (k55.t) objBV;
    }

    public static void C5(Throwable th, String str, int i, Map map, List list, int i24) {
        if ((i24 & 2) != 0) {
            str = null;
        }
        if ((i24 & 4) != 0) {
            i = 3;
        }
        if ((i24 & 8) != 0) {
            map = p52.bb.CF;
        }
        boolean z = (i24 & 16) != 0;
        boolean z8 = (i24 & 32) == 0;
        if ((i24 & 64) != 0) {
            list = null;
        }
        if (z8) {
            Set set = l28.x.B;
            for (Throwable th2 : p78.t.C8(p78.t.BZ(th, new l28.j((byte) 4)), 100)) {
                if (l28.x.B(th2)) {
                    return;
                }
                boolean z10 = th2 instanceof IOException;
                if (z10 && p52.b2.BQ(l28.x.C, th2.getMessage())) {
                    return;
                }
                if (z10) {
                    String message = th2.getMessage();
                    List list2 = l28.x.D;
                    if (message != null && (list2 == null || !list2.isEmpty())) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (p79.x.CF(message, (String) it.next(), false)) {
                                return;
                            }
                        }
                    }
                }
                if (p52.b2.BQ(l28.x.B, cm.BC(th2))) {
                    return;
                }
            }
        }
        String strB0 = z.B0(th);
        String strN = strB0;
        if (th instanceof HostCallOutstayed) {
            strN = ss.N(strB0, ": ", th.getMessage());
        }
        SilentException silentException = new SilentException(strN);
        if (z) {
            silentException.setStackTrace(th.getStackTrace());
        } else {
            silentException.setStackTrace(new StackTraceElement[0]);
        }
        l28.bf bfVar = l28.bc_.B;
        l28.bc_.F(silentException, str, i, d37.b5.T("throwable_classes", strB0, map), list);
    }

    public static gm C6(j78.f6 f6Var, String str, h8 h8Var, g6 g6Var, j78.c1 c1Var, Integer num, boolean z, String str2, boolean z8, boolean z10, j78.c7 c7Var, String str3, String str4, String str5, int i) {
        j78.b1 zVar;
        if ((i & 128) != 0) {
            str2 = null;
        }
        if ((i & 256) != 0) {
            z8 = false;
        }
        if ((i & 1024) != 0) {
            c7Var = null;
        }
        if ((i & 2048) != 0) {
            str3 = null;
        }
        if ((i & 4096) != 0) {
            str4 = null;
        }
        if ((i & 8192) != 0) {
            str5 = null;
        }
        if (f6Var == null || str == null || g6Var == null) {
            return null;
        }
        if (p70.q.H(str2, "transaction")) {
            zVar = C8(c1Var, z8, false);
        } else if (p70.q.H(str2, "dated_transaction")) {
            zVar = C8(c1Var, z8, true);
        } else if (c1Var != null) {
            zVar = new j78.w(g6Var, c1Var, !z);
        } else {
            zVar = null;
            if (num != null) {
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num != null) {
                    zVar = new j78.z(num.intValue(), !z, z10);
                }
            }
            if (zVar == null || g6Var != g6.CF) {
                zVar = null;
            }
        }
        String str6 = f6Var.B;
        String str7 = f6Var.C;
        if (zVar == null) {
            zVar = new j78.x(g6Var, !z);
        }
        return new gm(str6, str7, str, h8Var, g6Var, zVar, c7Var, str3, str4, str5);
    }

    public static gm C7(j78.f6 f6Var, String str, String str2, List list, g6 g6Var, j78.c1 c1Var, Integer num, boolean z, j78.c7 c7Var, String str3, int i) {
        if ((i & 1024) != 0) {
            c7Var = null;
        }
        if ((i & 4096) != 0) {
            str3 = null;
        }
        return C6(f6Var, str, new h7(str2, list), g6Var, c1Var, num, z, null, false, false, c7Var, null, str3, null, 8192);
    }

    public static final j78.b0 C8(j78.c1 c1Var, boolean z, boolean z8) {
        mh mhVar = c1Var != null ? c1Var.D : null;
        md mdVar = md.CH;
        if (p70.q.H(mhVar, mdVar)) {
            return new j78.b0(z, z8, mdVar);
        }
        if (mhVar instanceof mg) {
            return new j78.b0(z, z8, new mg(((mg) mhVar).D, true, true));
        }
        if (p70.q.H(mhVar, mf.CH) || mhVar == null) {
            return new j78.b0(z, z8, new mg(4));
        }
        o80.k.X();
        return null;
    }

    public static Object C9(n1.b0 b0Var, float f, k07.dh dhVar) {
        n1.b0 b0Var2;
        float fIntBitsToFloat;
        Object objInvoke = dhVar.CG;
        p51.j.F(objInvoke);
        if (!dhVar.CH) {
            p52.s sVar = new p52.s(p52.v.S(b0Var));
            while (true) {
                b0Var2 = null;
                if (!sVar.isEmpty()) {
                    b0Var2 = (n1.b0) sVar.removeFirst();
                    n1.v vVarP = b0Var2.P();
                    if (vVarP.CF.D(n1.b4.B3)) {
                        break;
                    }
                    sVar.addAll(b0Var2.L());
                } else {
                    break;
                }
            }
            if (b0Var2 == null) {
                return new Float(0.0f);
            }
            n1.v vVarP2 = b0Var2.P();
            Object objJ = vVarP2.CF.J(n1.t.G);
            if (objJ == null) {
                objJ = null;
            }
            p69.j jVar = (p69.j) objJ;
            fIntBitsToFloat = 0.0f;
            if (jVar != null) {
                float fBH = BH(b0Var2, f);
                k2.d dVar = new k2.d((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fBH)) & 4294967295L));
                dhVar.CJ = b0Var2;
                dhVar.CH = true;
                objInvoke = jVar.invoke(dVar, dhVar);
                p59.b bVar = p59.b.CF;
                if (objInvoke == bVar) {
                    return bVar;
                }
            }
            return new Float(BH(b0Var2, fIntBitsToFloat));
        }
        b0Var2 = (n1.b0) dhVar.CJ;
        fIntBitsToFloat = Float.intBitsToFloat((int) (((k2.d) objInvoke).B & 4294967295L));
        return new Float(BH(b0Var2, fIntBitsToFloat));
    }

    public static g51.n CB() {
        return g51.p.B(j82.bw.class);
    }

    public static g51.n CC() {
        return g51.p.B(k87.h.class);
    }

    public static final void CD(RuntimeShader runtimeShader, float f, long j, Shader shader, boolean z) {
        runtimeShader.setFloatUniform("blurRadius", Math.min(f, 150.0f));
        runtimeShader.setFloatUniform("crop", 0.0f, 0.0f, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        runtimeShader.setFloatUniform("unbounded", z ? 1.0f : 0.0f);
        runtimeShader.setInputShader("mask", shader);
    }

    public static Object CF(Context context, g25.m mVar, g12.j jVar, k38.x xVar, Bitmap bitmap, String str, j97.b3 b3Var, p69.j jVar2, p58.f fVar, int i) {
        String str2 = (i & 64) != 0 ? "chart" : "tool_result_images";
        String str3 = (i & 128) != 0 ? "chart_" : "tool_result_";
        if ((i & 256) != 0) {
            b3Var = null;
        }
        if ((i & 512) != 0) {
            jVar2 = null;
        }
        return CM(jVar, new d25.q((byte) 12, (Object) context, (Object) mVar, (Object) bitmap, (Object) str3, (Object) b3Var, (Object) jVar2, str2), new nv(xVar, context, str, (byte) 14), new h91.cl(fVar, (byte) 22));
    }

    public static final String CG(q14.n nVar) {
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D()) {
            b9Var = null;
        }
        if (b9Var != null) {
            return b9Var.B();
        }
        return null;
    }

    public static final String CH(Integer num, k55.b3 b3Var, h9.m mVar, int i) {
        if ((i & 2) != 0) {
            b3Var = k55.b3.CF;
        }
        k55.l lVarC0 = j78.c0.C0(mVar, 0, 1);
        if ((num != null ? num.intValue() : 0) <= 0) {
            return k55.l.D(lVarC0, null, null, 0, null, b3Var, 11);
        }
        p80.h hVar = p80.j.CG;
        return lVarC0.B(p80.l.W(num != null ? num.intValue() : 0, p80.m.MINUTES), b3Var);
    }

    public static final long CJ(long j, o6.d dVar) {
        k3.bx bxVar = (k3.bx) dVar;
        float fB = o6.j.B(j) * bxVar.B();
        return (((long) Float.floatToRawIntBits(o6.j.C(j) * bxVar.B())) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32);
    }

    public static final gm CK(d09.dz dzVar, j78.f6 f6Var, j78.c7 c7Var) {
        String str = dzVar.L;
        p51.k kVar = str != null ? new p51.k(str, dzVar.V) : new p51.k(dzVar.B, dzVar.T);
        return C7(f6Var, dzVar.J, (String) kVar.CF, (List) kVar.CG, dzVar.K, null, dzVar.M, dzVar.N, c7Var, dzVar.R, 2816);
    }

    public static final gm CL(h9 h9Var, j78.f6 f6Var, String str) {
        if (h9Var.BH) {
            return null;
        }
        return C6(f6Var, h9Var.B0, new h7(h9Var.B, h9Var.BP), h9Var.B1, BG(h9Var.B6, h9Var.B7, h9Var.B9, h9Var.BB, h9Var.BC, h9Var.BD, h9Var.BF, h9Var.B8), h9Var.B2, h9Var.B3, h9Var.B5, h9Var.BG, false, null, str, null, h9Var.B4, 5120);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ca A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #0 {all -> 0x003e, blocks: (B:12:0x0039, B:39:0x00c2, B:41:0x00ca, B:19:0x005d), top: B:55:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f0 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        if (r3 != r5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0111, code lost:
    
        if (r3 == r5) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v9, types: [p70.b7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object CM(g12.j r10, p69.j r11, p69.j r12, h91.cl r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j77.f5.CM(g12.j, p69.j, p69.j, h91.cl):java.lang.Object");
    }

    public static final jm CN(jm jmVar) {
        if (jmVar == null) {
            o80.k.X();
            return null;
        }
        if (!(jmVar instanceof jr)) {
            return jmVar;
        }
        List list = ((jr) jmVar).B;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(js.B38((js) it.next(), 79));
        }
        return new jr(arrayList);
    }

    public static final float CP(int i, h9.m mVar) {
        float f = i;
        float fD7 = ((o6.d) ((h9.bf) mVar).Q(m4.cm.H)).D7();
        if (fD7 < 1.0f) {
            fD7 = 1.0f;
        }
        return (f / fD7) + 0.0f;
    }

    public static final String D(q02.s sVar, int i, q02.s sVar2, q02.s sVar3, k55.b3 b3Var, h9.m mVar) {
        if (sVar != null && i == 0) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(875690844);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1410b0, new Object[]{BD(sVar, sVar2, b3Var, bfVar, 384, 8)}, bfVar);
            bfVar.Z(false);
            return strT;
        }
        if (sVar3 != null) {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(875694517);
            String strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1410b5, new Object[]{BD(sVar3, sVar2, b3Var, bfVar2, 384, 8), CH(Integer.valueOf(i), b3Var, bfVar2, 0)}, bfVar2);
            bfVar2.Z(false);
            return strT2;
        }
        h9.bf bfVar3 = (h9.bf) mVar;
        bfVar3.CD(875698572);
        String strT3 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1410b6, new Object[]{CH(Integer.valueOf(i), b3Var, bfVar3, 0)}, bfVar3);
        bfVar3.Z(false);
        return strT3;
    }

    public static final String F(boolean z, k09.d6 d6Var, k55.b3 b3Var, h9.m mVar) {
        String strCH;
        h9.bf bfVar = (h9.bf) mVar;
        if (z) {
            bfVar.CD(-1857141022);
            strCH = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f14107c, new Object[]{CH(d6Var.W, b3Var, bfVar, 0)}, bfVar);
        } else {
            bfVar.CD(-1857137722);
            strCH = CH(d6Var.C, b3Var, bfVar, 0);
        }
        bfVar.Z(false);
        return strCH;
    }

    public static final void G(n1 n1Var, k11.bl blVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(971956533);
        int iV = g51.d.V(bfVar, blVar, i, g51.d.F(bfVar, n1Var, i, i));
        if (g51.d.J6(bfVar, iV)) {
            byte b = 1;
            z.N(n1Var, blVar.P1() / BL(n1Var), blVar.P0(), (p69.g) g51.r.C(bfVar, g51.r.D(iV, 32), new k11.bc_(blVar, b)), (p69.b) g51.r.C(bfVar, g51.r.D(iV, 32), new k11.bh(blVar, b)), blVar.CJ, null, bfVar, iV & 14);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bb2(n1Var, blVar, i, (byte) 26);
        }
    }

    public static final void H(k73.bh bhVar, fw fwVar, p92.p pVar, p69.g gVar, p69.b bVar, d5.dl dlVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1850865529);
        int iD0 = g51.d.D0(bfVar, dlVar, i, i24, g51.d.GJ(bfVar, bVar, i, g51.d.GF(bfVar, gVar, i, g51.d.HB(bfVar, pVar, i, g51.d.V(bfVar, fwVar, i, g51.d.F(bfVar, bhVar, i, i))))));
        if (g51.d.J5(bfVar, iD0)) {
            bfVar.C6();
            p58.f fVar = null;
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
                if ((i24 & 32) != 0) {
                    iD0 &= -458753;
                }
            } else if ((i24 & 32) != 0) {
                dlVar = d5.t.B0(0, bfVar, 0, 1);
                iD0 &= -458753;
            }
            bfVar.B0();
            fz fzVar = bhVar.B;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(null);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var2 = (h9.c6) objBV2;
            i3.b.K(pVar, (p69.j) g51.r.C(bfVar, false, new f16.d4(c6Var2, (byte) 7)), bfVar, (iD0 >> 6) & 14);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV3);
            }
            h9.c6 c6Var3 = (h9.c6) objBV3;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142797, bfVar);
            h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = h9.j.B0(bfVar);
                bfVar.CQ(objBV4);
            }
            p90.b8 b8Var = (p90.b8) objBV4;
            k73.b9 b9Var = (k73.b9) fzVar.KH.getValue();
            int i39 = iD0 >> 12;
            h9.c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
            if ((((k73.f9) fzVar.KF.getValue()) instanceof k73.f3) && ((d33.d) fzVar.KG.getValue()) == null) {
                bfVar.CD(-565280431);
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS2), new cg5(c6VarBS2, fVar, (byte) 2)));
            } else {
                bfVar.CD(-343783813);
            }
            bfVar.Z(false);
            h14.dv.G(e4.dn.H(j6.s.CF, 1.0f), dlVar, fwVar.C + 16.0f + 0.0f, false, 0.0f, false, i9.k.G(1761312788, new x7(fwVar, b9Var, c6Var2, c6Var3, fzVar, b8Var, c6VarBS, strS, bVar, c6Var, (byte) 11), bfVar), bfVar, (i39 & 112) | 1572870, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h01.v(bhVar, fwVar, pVar, gVar, bVar, dlVar, i, i24);
        }
    }

    public static final void J(k73.b9 b9Var, j6.w wVar, h9.m mVar, int i) {
        j6.w wVar2 = wVar;
        d33.d dVar = b9Var.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1523258743);
        byte b = 2;
        if (g51.d.J6(bfVar, g51.d.B5(bfVar, wVar2, i, 2, g51.d.F(bfVar, b9Var, i, i)))) {
            bfVar.CD(-732192188);
            Map map = b9Var.C;
            LinkedHashMap linkedHashMap = new LinkedHashMap(p52.bl.B7(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), k73.dr.J((k73.g) entry.getValue(), bfVar));
            }
            bfVar.Z(false);
            String strJ = k73.dr.J(k73.d.CH, bfVar);
            p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.N(linkedHashMap) | bfVar.L(strJ), new h83.l(linkedHashMap, strJ, b));
            j6.k kVar = j6.c.K2;
            byte b44 = 9;
            e4.b6 b6VarB = e4.b5.B(new e4.m(24.0f, true, new f62.bs(b44)), kVar, bfVar, 54);
            wVar2 = j6.s.CF;
            g51.h.B(bfVar, wVar2, b6VarB);
            g51.h.B(bfVar, wVar2, e4.b5.B(new e4.m(12.0f, true, new f62.bs(b44)), kVar, bfVar, 54));
            if (p70.q.H(dVar.B, "HandCoin")) {
                bfVar.CD(-1873324246);
                l88.cr crVar = h06.p.B;
                g1 g1Var = g1.B;
                h01.bb.D(crVar, g1.L(bfVar), null, 0, 0, bfVar, 384, 56);
            } else {
                bfVar.CD(2056589503);
            }
            bfVar.Z(false);
            String str = (String) gVar.invoke(dVar.C);
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.D;
            kt.C(str, n1.x.C(wVar2, false, (p69.g) g51.r.C(bfVar, false, new k69.h(b))), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 130040);
            bfVar.Z(true);
            g51.h.B(bfVar, e4.dn.H(wVar2, 1.0f), e4.b5.B(new e4.m(12.0f, true, new f62.bs(b44)), j6.c.K1, bfVar, 6));
            bfVar.CD(-308322982);
            Iterator it = dVar.D.iterator();
            while (it.hasNext()) {
                N((d33.f) it.next(), gVar, bfVar, 0);
            }
            h0.ct.B5(bfVar, false, true, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.c(b9Var, wVar2, i, (byte) 24);
        }
    }

    public static final void K(List list, int i, p69.g gVar, h9.m mVar, int i24) {
        int iIntValue;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-615939472);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, gVar, i24, g51.d.S(bfVar, i, i24, g51.d.H4(bfVar, list, i24, i24))))) {
            Integer num = (Integer) p52.b2.CG(list);
            if (num == null || (iIntValue = num.intValue()) < 1) {
                iIntValue = 1;
            }
            j93.b3 b3Var = j93.b4.B;
            long jP = j93.b4.B(bfVar).B.P();
            j6.l lVar = j6.c.K0;
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.dn.K(sVar, 48.0f), e4.dc.B(e4.q.B, lVar, bfVar, 48));
            bfVar.CD(513136382);
            for (int i39 = 0; i39 < i; i39++) {
                Integer num2 = (Integer) p52.b2.C4(list, i39);
                g51.h.B(bfVar, new e4.cj(1.0f, true), e4.z.D(j6.c.CK, false));
                j6.w wVarK = e4.dn.K(e4.dn.H(sVar, 0.62f), ((o6.h) h0.ct.N(((((num2 != null ? num2.intValue() : 0) * 48.0f) + 0.0f) / iIntValue) + 0.0f, new o6.h(3.0f))).CF);
                long j = jP;
                if (num2 != null) {
                    j = ((k3.b1) gVar.invoke(Integer.valueOf(i39))).B;
                }
                e4.z.B(d5.t.K(wVarK, j, f3.n.C(3.0f)), bfVar, 0);
                bfVar.Z(true);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e45.g(list, i, gVar, i24, (byte) 1);
        }
    }

    public static final void L(ArrayList arrayList, int i, h9.m mVar, int i24) {
        e4.dh dhVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1979100777);
        if (g51.d.J6(bfVar, g51.d.S(bfVar, i, i24, g51.d.H4(bfVar, arrayList, i24, i24)))) {
            j6.s sVar = j6.s.CF;
            j6.w wVarK = e4.dn.K(e4.dn.H(sVar, 1.0f), 4.0f);
            j93.b3 b3Var = j93.b4.B;
            g51.h.B(bfVar, d5.t.K(wVarK, j93.b4.B(bfVar).B.P(), f3.n.B), e4.dc.B(e4.q.B, j6.c.JX, bfVar, 0));
            bfVar.CD(273653166);
            int size = arrayList.size();
            int i39 = 0;
            int i100 = 0;
            while (true) {
                dhVar = e4.dh.B;
                if (i100 >= size) {
                    break;
                }
                Object obj = arrayList.get(i100);
                i100++;
                p76.n nVar = (p76.n) obj;
                int i101 = nVar.CF;
                int i102 = nVar.CG;
                if (i101 > i39) {
                    bfVar.CD(-47991510);
                    e4.q.F(dhVar.C(sVar, i101 - i39, true), bfVar);
                } else {
                    bfVar.CD(-1487688758);
                }
                bfVar.Z(false);
                j6.w wVarD = e4.dn.D(dhVar.C(sVar, i102 - i101, true), 1.0f);
                j93.b3 b3Var2 = j93.b4.B;
                e4.z.B(d5.t.K(wVarD, w.R(j93.b4.B(bfVar), 6), f3.n.B), bfVar, 0);
                i39 = i102;
            }
            bfVar.Z(false);
            if (i > i39) {
                bfVar.CD(273662261);
                e4.q.F(dhVar.C(sVar, i - i39, true), bfVar);
            } else {
                bfVar.CD(-106358371);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p5((Object) arrayList, i, i24, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02da  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x015f  */
    public static final void M(final String str, final String str2, final String str3, final pb pbVar, final boolean z, final boolean z8, final boolean z10, final List list, final lp lpVar, final int i, final p69.j jVar, final k15.p pVar, final j6.w wVar, final boolean z11, h9.m mVar, final int i24, final int i39, final int i100) {
        boolean z12;
        k16.c0 c0Var;
        int iIntValue;
        boolean z13;
        boolean z14;
        boolean z15;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1819263495);
        int iBB = g51.d.BB(bfVar, str3, i24, g51.d.V(bfVar, str2, i24, g51.d.F(bfVar, str, i24, i24)));
        if ((i24 & 3072) == 0) {
            iBB |= bfVar.J(pbVar.ordinal()) ? 2048 : 1024;
        }
        int iGX = g51.d.GX(bfVar, lpVar, i24, g51.d.HT(bfVar, list, i24, g51.d.DC(bfVar, z10, i24, g51.d.CV(bfVar, z8, i24, g51.d.CC(bfVar, z, i24, iBB)))));
        if ((805306368 & i24) == 0) {
            iGX |= bfVar.J(i != 0 ? fn.X(i) : -1) ? 536870912 : 268435456;
        }
        int iH7 = g51.d.H7(bfVar, pVar, i39, g51.d.G5(bfVar, jVar, i39, i39));
        if ((i39 & 384) == 0) {
            iH7 |= bfVar.L(wVar) ? 256 : 128;
        }
        int i101 = i100 & 8192;
        if (i101 != 0) {
            iH7 |= 3072;
        } else if ((i39 & 3072) == 0) {
            iH7 |= bfVar.M(z11) ? 2048 : 1024;
        }
        if ((iGX & 306783379) == 306783378) {
            z12 = (iH7 & 1171) != 1170;
        }
        if (bfVar.C1(z12, iGX & 1)) {
            if (i101 != 0) {
                z11 = false;
            }
            p69.g gVar = (p69.g) g51.r.C(bfVar, false, new k04.c1((byte) 10));
            boolean zIsEmpty = list.isEmpty();
            h9.bs bsVar = h9.l.B;
            if (zIsEmpty || i == 0) {
                bfVar.CD(-512274200);
                boolean zD = g51.r.D(iGX, 147456) | g51.r.D(iH7, 2048);
                Object objBV = bfVar.BV();
                if (zD || objBV == bsVar) {
                    byte b = 29;
                    objBV = new k16.c0(new k16.bx(!z, z8, z11), new k04.c1((byte) 11), new k04.c1((byte) 12), new wt(b), new wt(b), new b76.bg((byte) 5));
                    bfVar.CQ(objBV);
                }
                c0Var = (k16.c0) objBV;
                bfVar.Z(false);
                iIntValue = 0;
            } else {
                bfVar.CD(-512902663);
                int i102 = ((iGX >> 24) & 14) | (iGX & 112) | 512 | ((iH7 << 3) & 896);
                String str4 = pVar.B;
                p51.k kVar = new p51.k(new k32.bp(str4), new fm(str2));
                boolean zN = bfVar.N(lpVar) | bfVar.L(str4);
                int i103 = (i102 & 112) ^ 48;
                if (i103 <= 32 || !bfVar.L(str2)) {
                    z14 = (i102 & 48) == 32;
                }
                final byte b44 = 0;
                final k05.bk bkVar = (k05.bk) l01.b.Q(p70.b8.B(k05.bk.class), g04.b.BP(l01.b.L(p70.b8.B(k05.bk.class)), kVar), null, (p69.g) g51.r.C(bfVar, z14 | zN, new j80.bm((Object) lpVar, (Object) str4, (Object) str2, (byte) 23)), bfVar, 4);
                k09.f9 f9VarB = bkVar.B();
                if (!p70.q.H(f9VarB, new k09.f9())) {
                    z15 = ((Boolean) pVar.Q.invoke()).booleanValue();
                }
                boolean zL = bfVar.L(str4) | bfVar.M(z15) | bfVar.N(lpVar);
                boolean z16 = true;
                if ((i103 <= 32 || !bfVar.L(str2)) && (i102 & 48) != 32) {
                    z16 = false;
                }
                boolean zL2 = bfVar.L(bkVar) | bfVar.N(f9VarB) | z16 | zL;
                boolean z17 = true;
                if ((((i102 & 896) ^ 384) <= 256 || !bfVar.N(pVar)) && (i102 & 384) != 256) {
                    z17 = false;
                }
                h9.j.R((p69.b) g51.r.C(bfVar, z17 | zL2, new d40.b(z15, (Object) lpVar, (Object) str4, (Object) str2, (Object) f9VarB, (Object) bkVar, (Object) pVar, (byte) 20)), bfVar);
                k16.bz bvVar = z10 ? new k16.bv(i, list, z8) : new k16.bw(list, i, !z, z8);
                h9.c6 c6VarBS = h9.j.BS(jVar, bfVar);
                boolean zL3 = bfVar.L(bvVar) | bfVar.L(bkVar);
                Object objBV2 = bfVar.BV();
                if (zL3 || objBV2 == bsVar) {
                    final byte b56 = 1;
                    objBV2 = new k16.c0(bvVar, new p69.g() { // from class: k05.bm
                        @Override // p69.g
                        public final Object invoke(Object obj) {
                            byte b78 = b44;
                            List list2 = list;
                            bk bkVar2 = bkVar;
                            Integer num = (Integer) obj;
                            switch (b78) {
                                case 0:
                                    int iIntValue2 = num.intValue();
                                    String str5 = (String) ((f9) bkVar2.CF.invoke()).B38(bkVar2.B()).C.get(num);
                                    return str5 == null ? ((k16.bg) list2.get(iIntValue2)).C : str5;
                                default:
                                    int iIntValue3 = num.intValue();
                                    String str6 = (String) ((f9) bkVar2.CF.invoke()).B38(bkVar2.B()).D.get(num);
                                    return str6 == null ? ((k16.bg) list2.get(iIntValue3)).D : str6;
                            }
                        }
                    }, new p69.g() { // from class: k05.bm
                        @Override // p69.g
                        public final Object invoke(Object obj) {
                            byte b78 = b56;
                            List list2 = list;
                            bk bkVar2 = bkVar;
                            Integer num = (Integer) obj;
                            switch (b78) {
                                case 0:
                                    int iIntValue2 = num.intValue();
                                    String str5 = (String) ((f9) bkVar2.CF.invoke()).B38(bkVar2.B()).C.get(num);
                                    return str5 == null ? ((k16.bg) list2.get(iIntValue2)).C : str5;
                                default:
                                    int iIntValue3 = num.intValue();
                                    String str6 = (String) ((f9) bkVar2.CF.invoke()).B38(bkVar2.B()).D.get(num);
                                    return str6 == null ? ((k16.bg) list2.get(iIntValue3)).D : str6;
                            }
                        }
                    }, new c40(2, bkVar, null, "", "6b508822bd18", b44, (byte) 12), new c40(2, bkVar, null, "", "a4601e9c1633", 0, (byte) 13), new v0(c6VarBS, (byte) 18));
                    bfVar.CQ(objBV2);
                }
                c0Var = (k16.c0) objBV2;
                Integer num = ((k09.f9) bkVar.CF.invoke()).B38(bkVar.B()).B;
                iIntValue = num != null ? num.intValue() : 0;
                h9.c6 c6VarBS2 = h9.j.BS(pVar.V, bfVar);
                boolean zL4 = bfVar.L(bkVar);
                Object objBV3 = bfVar.BV();
                if (zL4 || objBV3 == bsVar) {
                    objBV3 = new j96.bf(bkVar, c6VarBS2, (byte) 9);
                    bfVar.CQ(objBV3);
                }
                gVar = (p69.g) objBV3;
                bfVar.Z(false);
            }
            if ((iH7 & 112) != 32) {
                z13 = false;
                if ((iH7 & 64) != 0 && bfVar.N(pVar)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            k16.bt.P(str, pbVar, c0Var, iIntValue, gVar, (p69.b) g51.r.C(bfVar, g51.r.D(iGX, 256) | z13, new k00.c5(pVar, str3, (byte) 1)), wVar, null, null, bfVar, (iGX & 14) | ((iGX >> 6) & 112) | ((iH7 << 12) & 3670016), 384);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: k05.bl
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    f5.M(str, str2, str3, pbVar, z, z8, z10, list, lpVar, i, jVar, pVar, wVar, z11, (h9.m) obj, iC2, iC3, i100);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void N(d33.f fVar, p69.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2071570957);
        if (g51.d.J6(bfVar, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, fVar, i, i)))) {
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.N;
            e4.df dfVarB = e4.dc.B(new e4.m(12.0f, true, new f62.bs((byte) 9)), j6.c.JX, bfVar, 6);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, sVar, dfVarB);
            g98.d dVarB = g98.d.F.B(fVar.B);
            if (dVarB == null) {
                bfVar.CD(707564304);
                bfVar.Z(false);
            } else {
                bfVar.CD(707564305);
                g51.h.B(bfVar, e4.dn.M(sVar, j93.d9.B(bsVar, bfVar), 0.0f, 2), e4.z.D(j6.c.CK, false));
                g98.j.C(dVarB, null, g98.l.CJ, bsVar, null, j93.b4.B(bfVar).B.BQ(), bfVar, 432, 16);
                bfVar.Z(true);
                bfVar.Z(false);
            }
            String str = fVar.C;
            String str2 = str != null ? (String) gVar.invoke(str) : null;
            String str3 = (String) gVar.invoke(fVar.D);
            n4.h hVar = new n4.h();
            if (str2 != null) {
                int iS = hVar.S(new n4.bh(0L, 0L, n8.b2.CN, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65531));
                try {
                    hVar.K(str2);
                    hVar.P(iS);
                    hVar.K(" ");
                } catch (Throwable th) {
                    hVar.P(iS);
                    throw th;
                }
            }
            hVar.K(str3);
            kt.D(hVar.T(), new e4.cj(1.0f, true), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bsVar, bfVar, 0, 0, 262136);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.c(fVar, gVar, i, (byte) 23);
        }
    }

    public static final void P(int i, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-690003413);
        if (g51.d.J9(bfVar, g51.d.C(bfVar, i, i24, i24))) {
            B1(g98.d.F.FQ, i9.k.G(814971376, new d64.br(i, (byte) 12), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e29.r(i, i24, (byte) 13);
        }
    }

    public static final void Q(final List list, final String str, final k02.f fVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1939154727);
        int iHB = g51.d.HB(bfVar, fVar, i, g51.d.V(bfVar, str, i, g51.d.H4(bfVar, list, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            if (list.isEmpty()) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: k11.bj
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        k02.f fVar2 = fVar;
                        String str2 = str;
                        List list2 = list;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                f5.Q(list2, str2, fVar2, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                f5.Q(list2, str2, fVar2, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                j78.c0.L(list, str, true, null, 1, null, e4.q.BB(j6.s.CF, 6.0f, 6.0f, 6.0f, 0.0f, 8), BV(bfVar), fVar, bfVar, (iHB & 14) | 1797504 | (iHB & 112) | 134217728 | ((iHB << 18) & 234881024), 0);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: k11.bj
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    k02.f fVar2 = fVar;
                    String str2 = str;
                    List list2 = list;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            f5.Q(list2, str2, fVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            f5.Q(list2, str2, fVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void R(boolean z, i9.d dVar, h9.m mVar, int i) {
        f3.l lVarBH;
        long jBK;
        long jDR;
        int i24;
        d5.b5 b5VarB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(631725772);
        int iG7 = g51.d.G7(bfVar, dVar, i, g51.d.G(bfVar, z, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            if (z) {
                bfVar.CD(1498083025);
                lVarBH = f04.dp.BH(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1498083989);
                bfVar.Z(false);
                j93.b4.B.getClass();
                lVarBH = j93.b3.N;
            }
            if (z) {
                bfVar.CD(1498085907);
                jBK = f04.dp.B9(bfVar);
                j93.b3 b3Var = j93.b4.B;
                jDR = j93.b4.B(bfVar).B.DR();
                i24 = 12;
            } else {
                bfVar.CD(1498088755);
                j93.b3 b3Var2 = j93.b4.B;
                jBK = j93.b4.B(bfVar).B.BK();
                jDR = 0;
                i24 = 14;
            }
            h0.b8 b8VarB6 = h0.bt.B6(jBK, jDR, 0L, 0L, bfVar, 24576, i24);
            bfVar.Z(false);
            if (z) {
                bfVar.CD(1498091194);
                b5VarB = d5.t.B(1.0f, f04.dp.BB(bfVar));
            } else {
                bfVar.CD(1498093859);
                b5VarB = d5.t.B(0.0f, j93.b4.B(bfVar).DC);
            }
            bfVar.Z(false);
            h0.bt.C(e4.dn.H(j6.s.CF, 1.0f), lVarBH, b8VarB6, h0.bt.B7(z ? 0.0f : 2.0f, 62), b5VarB, dVar, bfVar, ((iG7 << 12) & 458752) | 6, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d54.fz(z, dVar, i, (byte) 19);
        }
    }

    public static final void S(final n1 n1Var, final String str, String str2, j6.w wVar, final List list, final k02.f fVar, k11.bl blVar, h9.m mVar, int i) {
        int i24;
        k11.bl blVar2 = blVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(66844203);
        int iDH = g51.d.DH(bfVar, blVar2, i, 64, g51.d.HP(bfVar, fVar, i, 64, g51.d.HL(bfVar, list, i, 64, g51.d.C5(bfVar, wVar, i, 64, g51.d.BB(bfVar, str2, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, n1Var, i, i)))))));
        if (g51.d.JD(bfVar, iDH)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                int iBL = BL(n1Var);
                int i39 = iDH >> 3;
                g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
                l01.bd bdVar = (l01.bd) bfVar.Q(l01.bf.B);
                p69.b bVar = (p69.b) bfVar.Q(l01.bj.B);
                if (bVar == null) {
                    bfVar.CD(1522784362);
                    bVar = (p69.b) g51.r.C(bfVar, false, new d37.db((byte) 26));
                } else {
                    bfVar.CD(-89426434);
                }
                bfVar.Z(false);
                fm fmVar = new fm(str);
                boolean zL = bfVar.L(bVar) | bfVar.N(b2Var);
                int i100 = (i39 & 14) ^ 6;
                boolean z = true;
                if ((i100 <= 4 || !bfVar.L(str)) && (i39 & 6) != 4) {
                    z = false;
                }
                blVar2 = (k11.bl) l01.b.Q(p70.b8.B(k11.bl.class), fmVar, null, (p69.g) g51.r.C(bfVar, zL | z | bfVar.J(iBL), new h6((Object) bVar, (Object) b2Var, (Object) str, iBL, (byte) 8)), bfVar, 4);
                l58.n nVarD = bdVar.B.D();
                boolean zL2 = bfVar.L(bVar) | bfVar.L(blVar2) | bfVar.N(bdVar);
                boolean z8 = true;
                if ((i100 <= 4 || !bfVar.L(str)) && (i39 & 6) != 4) {
                    z8 = false;
                }
                h9.j.H(blVar2, nVarD, (p69.g) g51.r.C(bfVar, z8 | zL2, new c70((Object) blVar2, (Object) bdVar, (Object) bVar, (Object) str, (byte) 19)), bfVar);
                i24 = iDH & (-3670017);
            } else {
                bfVar.C4();
                i24 = iDH & (-3670017);
            }
            bfVar.B0();
            g51.h.B(bfVar, e4.dn.H(wVar, 1.0f), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            final float fP1 = blVar2.P1() / BL(n1Var);
            final g30.d dVarB8 = f07.b5.B8(bfVar);
            final k55.l lVarC0 = j78.c0.C0(bfVar, 0, 1);
            final char cBH = cm.BH(bfVar);
            final p92.p pVar = (p92.p) bfVar.Q(k43.b.B);
            final p69.g gVarBK = k26.b0.BK(pVar, bfVar);
            final m4.cg cgVar = (m4.cg) bfVar.Q(m4.cm.F);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            final p90.b8 b8Var = (p90.b8) objBV;
            final k11.t tVar = new k11.t(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b69, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b77, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b6d, bfVar));
            final String strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120170, blVar2.P1(), new Object[]{Integer.valueOf(blVar2.P1())}, bfVar);
            final String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1426f2, bfVar);
            final boolean zBooleanValue = ((Boolean) ((p69.b) bfVar.Q(g87.l.B)).invoke()).booleanValue();
            final k11.bl blVar3 = blVar2;
            R(zBooleanValue, i9.k.G(581317892, new p69.k() { // from class: k11.b9
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    bs bsVar;
                    long jBQ;
                    bs bsVar2;
                    long jBQ2;
                    j93.b3 b3Var = j93.b4.B;
                    h9.m mVar2 = (h9.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                        f5.Q(list, str, fVar, bfVar2, 512);
                        j6.s sVar = j6.s.CF;
                        j6.w wVarB6 = e4.q.B6(sVar, 20.0f);
                        boolean z10 = zBooleanValue;
                        e4.m mVarBJ = e4.q.BJ(z10 ? 24.0f : 16.0f);
                        j6.k kVar = j6.c.K1;
                        g51.h.B(bfVar2, wVarB6, e4.b5.B(mVarBJ, kVar, bfVar2, 0));
                        g51.h.B(bfVar2, sVar, e4.b5.B(e4.q.BJ(16.0f), kVar, bfVar2, 6));
                        g51.h.B(bfVar2, sVar, e4.b5.B(e4.q.BJ(8.0f), kVar, bfVar2, 6));
                        final n1 n1Var2 = n1Var;
                        String str3 = n1Var2.H;
                        if (z10) {
                            bfVar2.CD(-2111593589);
                            bsVar = j93.b4.D(bfVar2).W.B.H;
                        } else {
                            bfVar2.CD(-2111592249);
                            bsVar = j93.b4.D(bfVar2).W.B.D;
                        }
                        bfVar2.Z(false);
                        j93.bh.B(str3, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar2, false, new dp((byte) 28))), j93.b4.B(bfVar2).B.DR(), null, 0, 0, null, bsVar, bfVar2, 0, 120);
                        String str4 = n1Var2.C;
                        if (str4 == null) {
                            bfVar2.CD(-1034641214);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-1034641213);
                            kt.C(str4, null, j93.b4.B(bfVar2).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar2).W.B.N, bfVar2, 0, 0, 131066);
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(true);
                        g51.h.B(bfVar2, sVar, e4.b5.B(e4.q.BJ(12.0f), kVar, bfVar2, 6));
                        g51.h.B(bfVar2, dn.H(sVar, 1.0f), dc.B(e4.q.BJ(8.0f), j6.c.JX, bfVar2, 54));
                        final bl blVar4 = blVar3;
                        cc.B6(blVar4.P1(), f5.BL(n1Var2), 0, bfVar2, new cj(1.0f, true), (p69.g) g51.r.C(bfVar2, bfVar2.L(blVar4), new bc_(blVar4, (byte) 2)));
                        Object objBV2 = bfVar2.BV();
                        h9.bs bsVar3 = h9.l.B;
                        if (objBV2 == bsVar3) {
                            objBV2 = h9.j.BH(Boolean.FALSE);
                            bfVar2.CQ(objBV2);
                        }
                        final c6 c6Var = (c6) objBV2;
                        g51.h.B(bfVar2, sVar, e4.z.D(j6.c.CF, false));
                        g98.d dVar = g98.d.F.DL;
                        String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b6b, bfVar2);
                        if (z10) {
                            bfVar2.CD(1246750990);
                            jBQ = j93.b4.B(bfVar2).B.BQ();
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(1246752200);
                            jBQ = j93.b4.B(bfVar2).Z;
                            bfVar2.Z(false);
                        }
                        cb.B(dVar, strS2, null, false, false, null, new g86.bf(new k3.b1(jBQ), null, 2), null, null, null, null, null, false, null, (p69.b) g51.r.C(bfVar2, false, new cx2(c6Var, (byte) 26)), bfVar2, 0, 24576, 16316);
                        boolean zBooleanValue2 = ((Boolean) c6Var.getValue()).booleanValue();
                        p69.b bVar2 = (p69.b) g51.r.C(bfVar2, false, new cx2(c6Var, (byte) 27));
                        final p90.b8 b8Var2 = b8Var;
                        final cg cgVar2 = cgVar;
                        final p92.p pVar2 = pVar;
                        final t tVar2 = tVar;
                        final g30.d dVar2 = dVarB8;
                        final float f = fP1;
                        final char c = cBH;
                        final k55.l lVar = lVarC0;
                        final String str5 = strP;
                        final p69.g gVar = gVarBK;
                        final String str6 = strS;
                        bw.B(zBooleanValue2, bVar2, new p69.j() { // from class: k11.bb
                            @Override // p69.j
                            public final Object invoke(Object obj4, Object obj5) {
                                final bl blVar5;
                                h03.bg bgVar;
                                h03.bg bgVar2;
                                ((Integer) obj5).getClass();
                                h9.bf bfVar3 = (h9.bf) ((h9.m) obj4);
                                bfVar3.CD(1073220646);
                                bfVar3.CD(572892577);
                                p61.c cVar = f.CJ;
                                ArrayList arrayList = new ArrayList(p52.b3.B5(cVar, 10));
                                Iterator it = cVar.iterator();
                                while (true) {
                                    boolean zHasNext = it.hasNext();
                                    blVar5 = blVar4;
                                    if (!zHasNext) {
                                        break;
                                    }
                                    f fVar2 = (f) it.next();
                                    int iOrdinal = fVar2.ordinal();
                                    int i101 = R.string._0_resource_name_obfuscated_res_0x7f141b7d;
                                    if (iOrdinal != 0) {
                                        i101 = R.string._0_resource_name_obfuscated_res_0x7f141b6a;
                                    }
                                    String strS3 = g35.f.S(i101, bfVar3);
                                    boolean z11 = false;
                                    if (blVar5.P0() == fVar2) {
                                        z11 = true;
                                    }
                                    arrayList.add(new h03.bg(strS3, null, false, Boolean.valueOf(z11), false, null, null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar3, bfVar3.L(blVar5) | bfVar3.J(fVar2.ordinal()), new k02.h(blVar5, fVar2, (byte) 15)), 4161526));
                                }
                                bfVar3.Z(false);
                                final n1 n1Var3 = n1Var2;
                                List list2 = n1Var3.D;
                                List list3 = list2;
                                if (list2 == null) {
                                    list3 = p52.b9.CF;
                                }
                                Context context = (Context) bfVar3.Q(m4.bf.C);
                                k84.h6 h6Var = (k84.h6) g17.b.C(k84.h6.class, bfVar3);
                                g66.bg bgVar3 = (g66.bg) g17.b.C(g66.bg.class, bfVar3);
                                g33.n nVar = (g33.n) g17.b.C(g33.n.class, bfVar3);
                                p69.j jVar = (p69.j) g51.r.C(bfVar3, bfVar3.L(context) | bfVar3.L(h6Var) | bfVar3.L(bgVar3) | bfVar3.L(nVar), new cw3(context, h6Var, nVar, bgVar3, (byte) 12));
                                c6 c6Var2 = c6Var;
                                ArrayList arrayListQ = c1.Q(arrayList, (p69.b) g51.r.C(bfVar3, false, new cx2(c6Var2, (byte) 28)));
                                String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412cb, bfVar3);
                                g98.c cVar2 = g98.d.F;
                                g98.d dVar3 = cVar2.D6;
                                final p90.b8 b8Var3 = b8Var2;
                                boolean zN = bfVar3.N(b8Var3);
                                final cg cgVar3 = cgVar2;
                                boolean zN2 = zN | bfVar3.N(cgVar3);
                                final p92.p pVar3 = pVar2;
                                boolean zN3 = zN2 | bfVar3.N(pVar3);
                                final t tVar3 = tVar2;
                                boolean zL3 = bfVar3.L(tVar3) | zN3;
                                final g30.d dVar4 = dVar2;
                                boolean zN4 = zL3 | bfVar3.N(dVar4) | bfVar3.L(n1Var3);
                                final float f22 = f;
                                boolean zH = zN4 | bfVar3.H(f22) | bfVar3.L(blVar5);
                                final char c3 = c;
                                boolean zF = zH | bfVar3.F(c3);
                                final k55.l lVar2 = lVar;
                                boolean zL4 = zF | bfVar3.L(lVar2);
                                final String str7 = str5;
                                h03.bg bgVar4 = new h03.bg(strS4, dVar3, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar3, zL4 | bfVar3.L(str7), new p69.b() { // from class: k11.bd
                                    @Override // p69.b
                                    public final Object invoke() {
                                        p90.b9.BF(b8Var3, null, 0, new f0(cgVar3, p79.x.FJ(f5.T(tVar3, dVar4, n1Var3, f22, blVar5, c3, lVar2, str7)).toString(), pVar3, (byte) 9), 3);
                                        return p51.b2.B;
                                    }
                                }), 4194300);
                                final List list4 = list3;
                                h03.bg bgVar5 = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b64, bfVar3), cVar2.D6, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar3, bfVar3.N(b8Var3) | bfVar3.N(cgVar3) | bfVar3.N(pVar3) | bfVar3.N(list3) | bfVar3.H(f22) | bfVar3.L(blVar5) | bfVar3.F(c3), new p69.b() { // from class: k11.bf
                                    @Override // p69.b
                                    public final Object invoke() {
                                        p90.b9.BF(b8Var3, null, 0, new f0(cgVar3, p52.b2.C9(list4, "\n", null, null, new bk(f22, blVar5.P0(), c3), 30), pVar3, (byte) 9), 3);
                                        return p51.b2.B;
                                    }
                                }), 4194300);
                                if (list3.isEmpty()) {
                                    bgVar5 = null;
                                }
                                p69.g gVar2 = gVar;
                                boolean z12 = false;
                                if (gVar2 == null) {
                                    bfVar3.CD(581285945);
                                    bfVar3.Z(false);
                                    bgVar = null;
                                } else {
                                    bfVar3.CD(581285946);
                                    bgVar = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b71, bfVar3), cVar2.JK, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar3, bfVar3.L(gVar2) | bfVar3.L(tVar3) | bfVar3.N(dVar4) | bfVar3.L(n1Var3) | bfVar3.H(f22) | bfVar3.L(blVar5) | bfVar3.F(c3) | bfVar3.L(lVar2) | bfVar3.L(str7), new bg(gVar2, tVar3, dVar4, n1Var3, f22, blVar5, c3, lVar2, str7)), 4194300);
                                    bfVar3.Z(false);
                                }
                                if (jVar == null) {
                                    bfVar3.CD(581446463);
                                    bfVar3.Z(false);
                                    bgVar2 = null;
                                } else {
                                    bfVar3.CD(581446464);
                                    String strS5 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b6f, bfVar3);
                                    g98.d dVar5 = cVar2.Q8;
                                    boolean zL5 = bfVar3.L(n1Var3);
                                    String str8 = str6;
                                    p69.b bVar3 = (p69.b) g51.r.C(bfVar3, zL5 | bfVar3.L(str8) | bfVar3.L(jVar) | bfVar3.H(f22) | bfVar3.L(blVar5) | bfVar3.F(c3) | bfVar3.L(lVar2) | bfVar3.L(tVar3) | bfVar3.L(str7), new bg(n1Var3, jVar, f22, blVar5, c3, lVar2, tVar3, str7, str8));
                                    z12 = false;
                                    bgVar2 = new h03.bg(strS5, dVar5, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, bVar3, 4194300);
                                    bfVar3.Z(false);
                                }
                                ArrayList arrayListCZ = p52.b2.CZ(arrayListQ, c1.Q(p52.t.C0(new bn[]{h03.bj.CH, bgVar4, bgVar5, bgVar, bgVar2}), (p69.b) g51.r.C(bfVar3, z12, new cx2(c6Var2, (byte) 29))));
                                bfVar3.Z(z12);
                                return arrayListCZ;
                            }
                        }, null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, bfVar2, 48, 0, 131064);
                        bfVar2.Z(true);
                        bfVar2.Z(true);
                        if (n1Var2.G.isEmpty()) {
                            bfVar2.CD(-1357239913);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-1357777112);
                            cl.F(dn.H(sVar, 1.0f), 0.0f, false, false, kVar, 0, 0.0f, false, null, i9.k.G(-1523330018, new ph(blVar4, (byte) 23), bfVar2), bfVar2, 24582, 6, 1006);
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(true);
                        bfVar2.Z(true);
                        List list2 = n1Var2.D;
                        if (list2 == null) {
                            bfVar2.CD(1146524559);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(1146524560);
                            if (list2.isEmpty()) {
                                bfVar2.CD(-171966461);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(-172199984);
                                j77.b8.P(list2, f, blVar4.P0(), null, bfVar2, 0);
                                bfVar2.Z(false);
                            }
                            bfVar2.Z(false);
                        }
                        if (n1Var2.G.isEmpty()) {
                            bfVar2.CD(1147664244);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(1146924274);
                            List list3 = n1Var2.G;
                            List list4 = n1Var2.D;
                            List list5 = list4;
                            if (list4 == null) {
                                list5 = p52.b9.CF;
                            }
                            ck.B3(list3, list5, f, blVar4.P0(), blVar4.NZ(), (p69.g) g51.r.C(bfVar2, bfVar2.L(blVar4), new bc_(blVar4, (byte) 0)), n1Var2.H, blVar4.CJ, null, bfVar2, 0);
                            bfVar2.Z(false);
                        }
                        String str7 = n1Var2.F;
                        if (str7 == null) {
                            bfVar2.CD(1147756933);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(1147756934);
                            if (str7.length() > 0) {
                                bfVar2.CD(868009964);
                                g51.h.B(bfVar2, f5.BT(z10, bfVar2), e4.b5.B(e4.q.BJ(z10 ? 4.0f : 8.0f), kVar, bfVar2, 0));
                                String strM = tVar2.D;
                                if (!z10) {
                                    strM = g30.g.M(strM, dVar2);
                                }
                                if (z10) {
                                    bfVar2.CD(-669634610);
                                    bsVar2 = j93.b4.D(bfVar2).W.B.P;
                                } else {
                                    bfVar2.CD(-669633297);
                                    bsVar2 = j93.b4.D(bfVar2).W.B.R;
                                }
                                bfVar2.Z(false);
                                if (z10) {
                                    bfVar2.CD(-669630639);
                                    jBQ2 = j93.b4.B(bfVar2).B.DR();
                                } else {
                                    bfVar2.CD(-669629485);
                                    jBQ2 = j93.b4.B(bfVar2).B.BQ();
                                }
                                bfVar2.Z(false);
                                kt.C(strM, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar2, false, new dp((byte) 27))), jBQ2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar2, bfVar2, 0, 0, 131064);
                                p17.p pVar3 = (p17.p) g17.b.C(p17.p.class, bfVar2);
                                boolean zL3 = bfVar2.L(str7);
                                Object objBV3 = bfVar2.BV();
                                if (zL3 || objBV3 == bsVar3) {
                                    objBV3 = pVar3.parse(str7);
                                    bfVar2.CQ(objBV3);
                                }
                                h9.j.C(bp.D.B(Boolean.valueOf(z10)), i9.k.G(1269187270, new d8((p24.b0) objBV3, z10, (byte) 5), bfVar2), bfVar2, 56);
                                bfVar2.Z(true);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(869320365);
                                bfVar2.Z(false);
                            }
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(true);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 48);
            if (list.isEmpty()) {
                bfVar.CD(-333126367);
                bfVar.Z(false);
            } else {
                bfVar.CD(-333236882);
                j78.c0.N(e4.q.BB(new e4.c2(j6.c.K3), 0.0f, 4.0f, 8.0f, 0.0f, 9), str2, bfVar, (i24 >> 6) & 14);
                bfVar.Z(false);
            }
            if (((Boolean) blVar2.CL.getValue()).booleanValue()) {
                bfVar.CD(959086362);
                G(n1Var, blVar2, bfVar, i24 & 14);
            } else {
                bfVar.CD(-333069823);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i02.f((byte) 19, i, wVar, (Object) n1Var, (Object) str, (Object) str2, (Object) list, (Object) fVar, (Object) blVar2);
        }
    }

    public static final String T(k11.t tVar, g30.d dVar, n1 n1Var, float f, k11.bl blVar, char c, k55.l lVar, String str) {
        int iIntValue;
        String strM = g30.g.M(tVar.B, dVar);
        String strM2 = g30.g.M(tVar.C, dVar);
        String strM3 = g30.g.M(tVar.D, dVar);
        k11.f fVarP0 = blVar.P0();
        StringBuilder sb = new StringBuilder();
        fn.T(sb, n1Var.H, "\n\n", str, "\n\n");
        String str2 = n1Var.C;
        if (str2 != null) {
            sb.append(str2);
            sb.append("\n\n");
        }
        List list = n1Var.D;
        if (list != null && !list.isEmpty()) {
            sb.append(strM);
            sb.append('\n');
            sb.append(p52.b2.C9(list, "\n", null, null, new k11.bk(f, fVarP0, c), 30));
            sb.append("\n\n");
        }
        if (!n1Var.G.isEmpty()) {
            sb.append(strM2);
            sb.append('\n');
            int i = 0;
            for (Object obj : n1Var.G) {
                int i24 = i + 1;
                if (i < 0) {
                    p52.v.B3();
                    throw null;
                }
                n5 n5Var = (n5) obj;
                String str3 = n5Var.B;
                List list2 = n1Var.D;
                if (list2 == null) {
                    list2 = p52.b9.CF;
                }
                String strZ = cm.Z(str3, list2, f, fVarP0, c);
                sb.append(i24 + ". ");
                String str4 = n5Var.F;
                if (str4 != null) {
                    if (p79.x.D1(str4)) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        sb.append(str4);
                        sb.append("\n    ");
                    }
                }
                sb.append(strZ);
                Integer num = n5Var.D;
                if (num != null && (iIntValue = num.intValue()) > 0) {
                    p80.h hVar = p80.j.CG;
                    sb.append(" ⏱ ".concat(lVar.B(p80.l.W(iIntValue, p80.m.SECONDS), k55.b3.CF)));
                }
                sb.append('\n');
                i = i24;
            }
            sb.append('\n');
        }
        String str5 = n1Var.F;
        if (str5 != null) {
            sb.append(strM3);
            sb.append('\n');
            sb.append(str5);
            sb.append('\n');
        }
        return sb.toString();
    }

    public static final void V(p69.b bVar, p69.b bVar2, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(756497419);
        int iGB = g51.d.GB(bfVar, bVar2, i24, g51.d.G7(bfVar, bVar, i24, g51.d.C(bfVar, i, i24, i24)));
        if (g51.d.JF(bfVar, iGB)) {
            g90.d2.D(bVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1426ff, bfVar), p52.v.T(new g90.r(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142704, bfVar), null, false, false, bVar2, 14), new g90.r(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142700, bfVar), g90.q.CK, false, false, bVar, 12)), null, g35.f.S(i, bfVar), 0, false, null, bfVar, (iGB >> 3) & 14, 232);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d89.cr(i, bVar, bVar2, i24, (byte) 2);
        }
    }

    public static final void W(int i, int i24, boolean z, h9.m mVar) {
        long jBK;
        long jDR;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1337856383);
        if (g51.d.J6(bfVar, g51.d.W(bfVar, z, i24, g51.d.C(bfVar, i, i24, i24)))) {
            if (z) {
                bfVar.CD(-1484758644);
                j93.b3 b3Var = j93.b4.B;
                jBK = j93.b4.B(bfVar).B.BJ();
            } else {
                bfVar.CD(-1484757495);
                j93.b3 b3Var2 = j93.b4.B;
                jBK = j93.b4.B(bfVar).B.BK();
            }
            bfVar.Z(false);
            if (z) {
                bfVar.CD(-1484755446);
                jDR = j93.b4.B(bfVar).B.BL();
            } else {
                bfVar.CD(-1484754356);
                jDR = j93.b4.B(bfVar).B.DR();
            }
            bfVar.Z(false);
            k55.n nVarBS = b0.BS(bfVar);
            j6.m mVar2 = j6.c.CK;
            j6.w wVarW = e4.dn.W(j6.s.CF, ((o6.h) h0.ct.BB(32.0f, new o6.h(k67.bc_.J(32, bfVar)))).CF);
            f3.l lVar = f3.n.B;
            g51.h.B(bfVar, d5.t.M(d5.t.K(k0.l.M(wVarW, 4.0f, lVar, 0L, 0L, 28), jBK, lVar), 0.0f, jDR, lVar), e4.z.D(mVar2, false));
            kt.C(nVarBS.F(i, 1), null, jDR, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 131066);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i50.bl(i, z, i24, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ad  */
    public static final void X(p69.b bVar, p69.b bVar2, boolean z, h9.m mVar, int i) {
        boolean zBooleanValue;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1593454610);
        int iBP = g51.d.BP(bfVar, z, i, 4, g51.d.G7(bfVar, bVar2, i, g51.d.G5(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iBP)) {
            j73.b9 b9Var = (j73.b9) g17.b.C(j73.b9.class, bfVar);
            j73.bg bgVar = (j73.bg) g17.b.C(j73.bg.class, bfVar);
            c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
            j73.b5 b5Var = (j73.b5) g17.b.C(j73.b5.class, bfVar);
            p69.b bVar3 = (p69.b) g51.r.C(bfVar, bfVar.N(b5Var) | bfVar.N(b9Var), new j62.s(b5Var, b9Var, (byte) 11));
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = i3.b.J();
                bfVar.CQ(objBV2);
            }
            p92.p pVar = (p92.p) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                j73.k kVarT = b5Var.T();
                objBV3 = null;
                if (kVarT != null) {
                    if (kVarT.C.H()) {
                        kVarT = null;
                    } else {
                        g21.k kVar = kVarT.B.B;
                        j73.bh.C.getClass();
                        if (!g21.p.C(kVar, j73.bh.N()) || kVarT.B().isEmpty()) {
                            kVarT = null;
                        }
                    }
                    if (kVarT != null) {
                        objBV3 = new x(kVarT, b1Var, b8Var, "dictation_education_prompt", pVar);
                    }
                }
                bfVar.CQ(objBV3);
            }
            x xVar = (x) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                Long l = (Long) b9Var.M.getValue();
                objBV4 = l != null ? Long.valueOf(l.longValue() / 60) : null;
                bfVar.CQ(objBV4);
            }
            Long l52 = (Long) objBV4;
            if (xVar == null) {
                bfVar.CD(1668312520);
                bfVar.Z(false);
                zBooleanValue = true;
            } else {
                bfVar.CD(1993480077);
                float fD7 = ((o6.d) bfVar.Q(m4.cm.H)).D7();
                if (fD7 < 1.0f) {
                    fD7 = 1.0f;
                }
                zBooleanValue = ((Boolean) k67.bc_.X((m4.dt) bfVar.Q(m4.cm.X), (p69.g) g51.r.C(bfVar, bfVar.H(fD7), new d71.gl(fD7, (byte) 16)))).booleanValue();
                bfVar.Z(false);
            }
            h14.dv.B(f93.h.C4(h14.h9.CH, null, null, false, null, false, null, null, null, null, null, (p69.b) g51.r.C(bfVar, bfVar.N(b1Var) | bfVar.L(bVar3) | bfVar.N(bgVar) | g51.r.D(iBP, 32), new j24.bp((Object) b1Var, (Object) bVar3, (Object) bgVar, (Object) bVar2, (byte) 18)), bfVar, 196614, 0, 4062), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1423e7, bfVar), null, null, false, null, null, 0, null, null, null, null, i9.k.G(79828874, new j23.r(b1Var, bVar3, bVar, xVar), bfVar), null, null, null, false, false, false, false, 0.0f, i9.k.G(117152428, new e30.b2(l52, zBooleanValue, xVar, pVar, b1Var), bfVar), bfVar, 100663304, 384, 48, 2092796);
            z = true;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e04.v(bVar, bVar2, z, i);
        }
    }

    public static final void Z(e4.b7 b7Var, Long l, boolean z, h9.m mVar, int i) {
        l1.h hVar;
        j6.s sVar = j6.s.CF;
        j6.k kVar = j6.c.K2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1713694086);
        if (g51.d.JF(bfVar, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, l, i, g51.d.F(bfVar, b7Var, i, i))))) {
            byte b = 2;
            if (k67.bc_.R(bfVar) || !z) {
                bfVar.CD(1616269192);
                bfVar.Z(false);
            } else {
                bfVar.CD(1615971282);
                h9.bs bsVar = h9.l.B;
                bfVar.CD(1784835859);
                if (f93.h.B) {
                    bfVar.CD(350023686);
                    j93.b3 b3Var = j93.b4.B;
                    long jBQ = j93.b4.B(bfVar).B.BQ();
                    boolean zK = bfVar.K(jBQ);
                    Object objBV = bfVar.BV();
                    if (zK || objBV == bsVar) {
                        objBV = f08.b.C4("1)*(26F@((4@F*D(4@F*D)((((()(((((/<,8,05)4/<70)07(C/<70+09F;/=A009A?/=B/0<0B/?;C*0>6-/@GA0@?5/B;9+0D)C/D7+0BE?/D2/0E-(/F.A*0E;=/F1>0F7(0(F=)0FF<0**A*0G7/0-(91(1;00)/*1)*(01G?1(@003=6+1(<306621(*@07(C0G?)09@@*0G/50:GB0G*90<;:+0G):0=E:0F*20><)0EE50?92+0DE.0@,C0DG-0@7;0CD(0A(.)0AD80B/0)0?830C90+0=F90CC(0=:B0D690<*(0E**+0:(:0EG40:@(0F7(08/E0F7(+06@*0G(:04==0F5)02E)0F>B)0/G10F<C+0.480F7(0.1:0FD=0-8-0F7(+0,*10F+10,1+0F)20*C/0E;=+0)-80D;6/G3D0D?3/FC10D+B*/F2>0C71/E360BC@)/C+-0A,+)/@030?+=+/=>20=/+/>D50=8D/>,G0;>1)/=<3093*+/=7708.F/=)B09+0/=,?07.?+/<EE06;./=/=0643/=*A05;F*/=+@04++/<=+03<7)/<?*03-B*/<4201<(/<>+00<@)/=@00-*8)/=F,0,=B+/>5@0*)B/?+/0)@*/@21/G/G*/@DC/E73/AF*/D/1+/E=./>?8/D<(/@210*59/>4A*0+:=/>(*0,;C/=E-+0-03/=590-(9/=?10-?G/==3+00G8/<EE016-/<EE04></<=+*04C9/<=+04F6/<:.(-((8(((((8(((()((((()(((((/<,8,/<@)1*D;)/<B(1*D;+/=/=1)3A/=@01)G2/?1+1)C5+/A@.1)?8/BA51*)0/E081)C5+/F:81)=9/G),1*=@/FD01)))+/FF/0E8?/F<60B3-/FG.0>G@*/G/(0=.,/G1F0;-=+/GE708?9/G><08**0(=D05;F*0(AA04G60)06047B*0)FD03/@0*F,0292+0+>:01<G0+C601EA0,6(01<G+0-:,00?>0,G:019*0.8500=?+0/8<00B<00+.0/G101.3001)+01=G0/?7019*00+.02;000+.*05?C00,-06A)009B*09..00@=0:0402)>)0;6702E)*0==@04F60=@>05=D*0>0206FE0>5.08/E*0>F@0:=*0>?F0<D3+0>?F0>G@0>200@<70>-40B:G)0>.30ED6+0>9+0G,70>7,0GGB0><)1)/D+0>5.1)>80@=61)-E0A;?1)4@)0C441).D+0D0>1)/D0D/?1)8=0D>31)0C)0DD/1)0C+0F,01)D40G7/1(G*1(1;1*4(*1(:41+CC0FE=1+FA+0E:>1+>(0E;=1,*>0E(,1,(?)0E)+1..*+0E-(10?,0D;612D70DC015.>+0E)+16A70D@2174(0DA119(@+0D5:1;2(0DG-1<:)0D/?1>@3*0D,A1?A90C>,1@0.+0C;.1A050C(=1A700B:G1BA0)0B)51CA7+0?;11G@60?182(3G0;1:2*:1)0:412*E()081D2+2>+071=2+/@07E.2,2E056*2,/G*04==2,,*04><2,@;*04B92/G,04?<23*?)04A:23/<)051.23/<+07B023>008-G231:0:412394)0:@(2385+0=3(22CE0=3(23<20?D*23-=*0A8A23290C.823(A+0CD(22FB0E9>23:30E-G24:;*0E1D25D:0D1=25F9)0C?+2601*0B;F26(70@7;26=G+0>2026F@0>02268+0<5?26>F*0<+F265.0::,26:*+08=;262008<<26?E06C(26/2*05<E26/204@;26,4+03+C269+01@D26)700:B265.*0/()26-40-4026/2+0+5@25G80,7F265.0*A02601+0)6126200)6126:*0(//2620)/DG?265.*/B/B264./A7524E2*/A;22357/C2(2366*/C9B2329/D3.2357)/F3=2376+0(4+23B-0(0.23/<0*/>2357+0+G323:30+;<23/<0-132385)0/0B2385+00D:23=10110234802642376*02/9219E02452/78)02362.*:+02272,4D03.A2,E700G82,,*+0/0B2+)E00+.2+F/0.+>2+/@*0,G:2+*D0*B/2*.:+0(G<2(<@0(@B2)*5/G-)1G6=*/D9*1E03/CF81C6?+/C8C1B/=/BG01B0=/BE21@G<)/B?61@@A*/B,D1@7)/A471=:0)/A561=)=*/A+>1:1@/A+>17B=)/@GA15->)/@FB11<5+/@BE1/CA/A*?1.B:/@GA1-*E)/A+>1,.;)/A*?1,,<+/?3)1,65/?+/1+CC/>0D1,+=*/=491,.;/<A(1+5.(,05-11C(+*06801B<407*B1B>2+08F41A:.08E51@<D0:,71>=5+0<+F1:F10:DD1<4-0;,>1947*0;)@18030;/<17+/)0;=113A@+0<-E11<50;C-11>40</C1/F?)0<0B1/:(+0;B.1-4>0<-E1->60<)(1+;*)0<)(1*3)*0;B.1(A/0;B.0FF<*0;=10E**0;=10C53*0;760BD@0;<20A5D+0;940?B+0;E+0=5F0;D,0;D,+0;85091,0<-E091,0;(A0625*0:=*05.009/-041F*078702</04@;02E)+02(>02FG015-02F(0.>003;7+0,(204<>0,/-05,20*G,07/>)0*87080E+0)430;F+0)800:BF0)9/0>;)+0)060?830)>+0?550)<-0@A3*0);-0B/00)>+0C=-)0)EE1,/:*0)CG1.(/0)GD1/<F+0);-10B*0*/>10?,0)BG12/F)0)BG12<=+0*.>139F0)70153:0)7016;;*0);-1:2@0*A01<;(+0+7?1>(E0+>:1?),0,E<1?E6*0-6/1@?B0/?71AFD*01101C,G03B21BG+(,0B1/1,E*+0B0/1+EB0B4,1+FA0A5D1,)?+0@A31+<)0?741,-<0>F@1,,<*0>201+AE0>9+1-+D+0>*61/)50>6-1/2.0>5.114;*0>:*13F<0>.316:<*0>2018EB0==@1;4E+0=A=1=720=--1<=F0=3G1>-A*0=4G1><60<?71??;+0;A.1@;E0<?71@.00;<21A>++0;)@1BF,098F1BF,08E51CD5*072<1E1204?<1E6/)03<71E<*+01@D1ECD0.,>1D5G0,=B1C0D*0,*11C,G0*;51A?**0)DF1A240)=,1@8G*0(>C1>E/0(6*1=08*/GB91<2//GD71;/*+/G/G1:5=/GD719+>/G1F18<*+/F;716;;/G),15F,/F@313E=*/F@3115;/FF/1.C:)/FE/1,65+/G(-1,37/EGF1,+=/E?-1,19)/D=F1,19*/CF81+EB/CF81,83)/CF81.<?)/CB;1053)/CE910A*+/C=?11?3/CF81198/C=?12B8)/C>>1451*/C:A15F,/C=?17+/+/C3F190:/C9B1947/C;@1;7C)/D(71?),+/DE@1@8G/D;(1A+9/EEG1B<4)/F981C;<)0(B@1E?G)0)EE1F75*0+>:2(.+0.292(>>)0/()2(D:*0/G12)1003+C2)10)04==2)*5*06GD2)+50:;,1GG0+0;851GD30;-=1G7<0<8<1FC,*0<F21F940=?>1E:,*0?B+1C9=0@B31?:?+0A5D1>/@0A5D1<CA0AG61;5E*0B;F19D+0B2.18@F)0B2.13A@*0B4,13)30B3-11D/+0C)<1/G>0B7*10-90B3-1.2F(-", false, p52.v.S(new k3.b1(jBQ)), 2);
                        bfVar.CQ(objBV);
                    }
                    hVar = (l1.h) objBV;
                    bfVar.Z(false);
                } else {
                    bfVar.CD(350063087);
                    bfVar.Z(false);
                    j93.b3 b3Var2 = j93.b4.B;
                    j93.x xVarB = j93.b4.B(bfVar);
                    boolean zL = bfVar.L(xVarB);
                    Object objBV2 = bfVar.BV();
                    if (zL || objBV2 == bsVar) {
                        l1.g gVar = new l1.g("DictationDrawing", 92.0f, 186.0f, 92.0f, 186.0f, 0L, 0, false, 224);
                        List listB = l1.c.B("M51.02,0.69H55.06C56.03,1.24 57.13,1.51 58.1,2.09C59.07,2.67 60.15,3.06 61.08,3.69C62.86,4.89 64.5,6.29 66.31,7.44C68.36,8.74 70.4,10.07 72.39,11.48C73.22,12.07 74.06,12.69 74.92,13.22C76.83,14.41 78.88,15.37 80.45,17.05C81.59,18.28 82.6,19.64 84.02,20.6C84.39,20.86 84.71,21.23 84.96,21.73C85.77,23.34 86.25,25.07 86.86,26.76C87.09,27.39 87.54,27.92 87.67,28.56C88.11,30.76 88.45,32.98 89.04,35.15C89.59,37.2 89.89,39.3 90.64,41.31C91.38,43.33 91.72,45.46 91.47,47.59C91.22,49.69 91.18,51.8 90.64,53.9C90.14,55.84 89.64,57.81 89.4,59.82C89.24,61.16 88.51,62.37 88.32,63.74C88.17,64.79 87.98,65.82 87.91,66.88C87.78,68.71 86.55,70.12 85.76,71.7C85.61,72.02 85.73,72.46 85.38,72.64C84.12,73.27 83.35,74.5 82.07,75.14C81.13,75.61 80.19,76.16 79.33,76.75C77.52,77.98 75.58,78.94 73.67,79.97C73.17,80.24 72.69,80.7 72.17,80.78C69.93,81.07 68.24,82.56 66.27,83.42C64.97,83.99 63.58,84.62 62.49,85.5C61.32,86.45 60.12,86.63 58.76,86.66C58.18,86.67 57.56,86.65 57.01,86.83C54.98,87.5 52.94,87.05 50.89,87.06C49.62,87.07 48.29,86.92 47.11,87.12C45.61,87.37 44.19,87.02 42.73,87.11C40.97,87.21 39.19,86.77 37.4,87.06C36.92,87.14 36.32,87.08 35.92,86.85C34.98,86.31 33.88,86.4 32.91,85.89C31.94,85.38 30.74,85.28 29.78,84.75C28.09,83.82 26.28,83.36 24.44,82.92C23.56,82.71 22.45,82.51 21.95,81.89C21.2,80.97 20.24,80.22 19.37,79.64C17.58,78.45 15.99,77 14.26,75.75C11.75,73.93 9.14,72.24 6.72,70.31C5.92,69.65 4.98,68.87 4.77,67.58C4.67,66.89 4.69,66.17 4.44,65.53C3.93,64.18 3.81,62.74 3.4,61.37C3.09,60.38 3.15,59.12 2.55,58.41C1.63,57.31 2.3,56.13 1.95,55.03C1.76,54.42 2.13,53.45 2.01,52.69C1.77,51.21 2.19,49.57 1.14,48.24C1.06,48.13 1.04,47.91 1.09,47.77C1.31,47.17 1.05,46.61 0.97,46.04C0.79,44.69 0.72,43.34 1.12,42C1.83,39.67 2.52,37.33 3.21,34.99C3.36,34.51 3.67,34.11 3.77,33.59C3.97,32.48 4.23,31.36 4.61,30.3C5.29,28.36 6.55,26.7 7.45,24.85C7.91,23.91 8.52,23.02 8.84,22.04C9.43,20.23 10.34,18.57 11.46,17.11C13.16,14.91 14.48,12.44 16.28,10.32C17.24,9.2 18.25,8.05 19.62,7.52C21.95,6.61 24.43,6.14 26.82,5.41C29.05,4.73 31.23,3.82 33.59,3.65C33.8,3.64 33.96,3.55 34.09,3.4C34.4,3.03 34.84,2.99 35.23,3.1C35.73,3.23 36.16,3.09 36.62,3C38.73,2.58 40.82,2.06 42.95,1.75C45.14,1.44 47.37,1.38 49.57,1.11C50.04,1.05 50.66,1.2 51.02,0.69H51.02Z");
                        j93.d dVar = j93.d.B;
                        l1.g.C(gVar, listB, 0, new k3.c3(-14504362256629760L), null, 0.0f, 0, 0, 16374);
                        l1.g.C(gVar, l1.c.B("M1.28,95.78C1.42,95.75 1.43,95.64 1.47,95.52C1.81,94.13 2.36,93.42 3.94,93.59C4.89,93.69 5.86,93.63 6.82,93.6C9.02,93.55 11.23,93.54 13.42,93.71C14.92,93.82 16.39,93.72 17.88,93.65C18.96,93.61 20.07,93.47 21.14,93.86C21.74,94.07 22.12,93.68 22.07,93.17C21.87,91.09 22.06,89.02 22.01,86.94C21.97,85.13 21.92,83.32 21.89,81.51C21.83,78.99 21.83,76.46 21.98,73.94C22.11,71.57 22.5,69.22 22.68,66.86C22.79,65.46 22.72,64.04 23.07,62.67C23.71,60.21 23.89,57.67 24.61,55.21C25,53.89 25.63,52.66 25.93,51.32C26.1,50.58 26.76,50.22 27.08,49.59C27.82,48.14 28.94,46.96 30.21,45.93C30.26,45.9 30.34,45.9 30.37,45.85C30.98,45.03 31.66,44.46 32.78,44.29C33.65,44.16 34.2,43.09 35.19,43.01C36.01,42.95 36.68,42.55 37.38,42.2C37.48,42.15 37.6,42.06 37.7,42.07C39.53,42.36 41.04,40.68 42.91,41.21C43.04,41.24 43.25,41.26 43.36,41.04C43.6,40.56 44.06,40.62 44.46,40.71C46.01,41.07 47.58,40.81 49.15,40.97C50.88,41.15 52.64,41.08 54.32,41.73C54.85,41.94 55.49,41.83 56.06,41.97C57.94,42.44 59.82,42.92 61.24,44.41C61.77,44.96 62.39,45.46 63.04,45.85C64.06,46.46 64.88,47.28 65.69,48.12C66.59,49.06 67.57,49.93 68.28,51.06C68.43,51.31 68.71,51.57 68.78,51.84C69.13,53.2 69.68,54.48 69.92,55.91C70.2,57.55 70.52,59.2 70.77,60.86C71.01,62.42 70.98,64.01 70.98,65.58C70.98,66.45 70.73,67.31 70.86,68.18C70.94,68.71 70.73,69.23 70.72,69.75C70.67,71.68 70.28,73.57 70.06,75.48C69.9,76.88 69.56,78.28 69.68,79.7C69.8,81.05 69.63,82.4 69.76,83.76C69.83,84.44 69.63,85.14 69.82,85.83C70.43,87.98 70.34,90.21 70.61,92.4C70.68,92.89 70.98,92.76 71.25,92.77C72.94,92.8 74.61,92.44 76.33,92.63C77.41,92.75 78.54,92.48 79.65,92.38C80.37,92.32 81.1,92.31 81.79,92.51C82.17,92.62 82.48,92.74 82.87,92.53C83.16,92.36 83.53,92.42 83.82,92.56C85.03,93.14 86.32,92.83 87.57,92.96C88.76,93.08 89.83,93.49 90.41,94.68C90.68,95.21 90.42,96.84 89.94,97.17C89.11,97.73 88.24,98.07 87.15,97.85C86.25,97.67 85.28,97.71 84.39,98.03C84.07,98.15 83.84,98.1 83.69,98.05C83.72,100.37 83.8,102.73 83.77,105.08C83.73,108.51 83.12,111.93 83.26,115.37C83.33,117.05 83.66,118.73 83.46,120.42C83.21,122.44 83.36,124.49 83.04,126.51C82.86,127.68 82.98,128.92 82.97,130.12C82.96,131.9 82.93,133.71 82.41,135.46C82.21,136.12 82.05,136.81 81.95,137.49C81.85,138.18 81.66,138.72 81.16,139.27C80.82,139.64 81,140.41 80.65,140.97C80.26,141.61 79.92,142.27 79.51,142.9C79.17,143.43 79.03,144.11 78.74,144.7C78.1,145.96 77.35,147.14 76.63,148.35C75.39,150.42 74.11,152.48 72.57,154.31C71.65,155.41 70.55,156.42 69.32,157.29C67.82,158.35 66.24,159.24 64.67,160.16C63.39,160.9 61.93,161.39 60.44,161.6C59.38,161.75 58.38,162.18 57.3,162.19C57,162.19 56.63,162.37 56.44,162.59C55.18,164.03 53.51,164.14 51.8,164.04C50.48,163.98 50.26,164.17 50.34,165.62C50.48,168.22 50.35,170.83 50.47,173.42C50.53,174.99 50.31,176.54 50.4,178.09C50.41,178.26 50.45,178.4 50.64,178.39C51.79,178.26 52.88,178.63 54,178.74C56.52,179 59.05,178.66 61.57,178.96C62.59,179.09 63.57,178.65 64.59,178.55C65.64,178.44 66.65,178.3 67.73,178.43C69.31,178.61 70.93,178.65 72.52,178.33C73.27,178.19 74.04,178.32 74.77,178.35C76.55,178.44 78.26,178.2 80.01,177.96C80.76,177.86 81.66,178.11 82.36,178.48C82.97,178.79 83.63,179.09 84.03,179.89C84.34,180.52 84,180.88 84.04,181.36C84.18,182.73 83.88,183.74 82.23,183.95C81.78,184.01 81.36,184.68 80.8,184.53C79.55,184.17 78.35,184.6 77.14,184.73C75.91,184.86 74.73,185.51 73.51,185.55C72.37,185.58 71.21,185.71 70.04,185.53C68.87,185.34 67.67,185.34 66.48,185.47C66.36,185.48 66.22,185.54 66.14,185.49C64.92,184.76 63.62,185.19 62.34,185.18C61.85,185.18 61.36,185.09 60.86,185.04C59.15,184.9 57.35,185.31 55.74,184.75C54.16,184.21 52.58,184.68 51.03,184.34C50.45,184.22 49.75,184.47 49.11,184.55C47.73,184.73 46.38,184.62 45.01,184.6C44.08,184.6 43.05,184.47 42.14,184.83C41.73,184.98 41.36,184.82 41.05,184.77C39.29,184.5 37.51,184.44 35.75,184.49C34.59,184.52 33.44,184.1 32.29,184.51C31.71,184.71 31.06,184.63 30.5,184.59C29.19,184.49 27.95,184.82 26.67,184.91C25.93,184.96 25.18,184.68 24.43,184.69C22.5,184.71 20.56,184.84 18.62,184.85C17.12,184.85 15.56,184.85 14.15,184.32C13,183.88 11.86,183.29 11.11,182.19C10.94,181.93 10.9,181.69 10.95,181.44C11.26,179.81 12.43,178.84 14.11,178.86C14.69,178.87 15.22,178.58 15.77,178.66C17.48,178.89 19.2,178.73 20.92,178.88C21.91,178.97 22.9,179.21 23.91,179.08C24.93,178.95 25.92,178.72 26.96,178.68C28.24,178.62 29.5,178.86 30.77,178.85C31.83,178.84 32.89,178.55 33.94,178.78C35.86,179.19 37.81,178.77 39.76,178.97C41.18,179.12 42.7,179 44.17,178.84C44.67,178.78 45.19,178.86 45.7,178.87C45.53,178.39 45.61,177.88 45.56,177.38C45.39,175.33 45.39,173.27 45.54,171.23C45.68,169.35 45.24,167.46 45.76,165.6C45.89,165.16 45.66,164.86 45.17,164.68C43.93,164.21 42.62,163.95 41.51,163.11C41.02,162.74 40.23,162.6 39.58,162.63C38.45,162.68 37.49,162.1 36.42,161.94C34.38,161.64 32.51,160.75 30.57,160.08C30.04,159.9 29.63,159.53 29.27,159.24C28.21,158.36 27.05,157.59 25.89,156.95C24.27,156.04 23.11,154.66 21.73,153.53C20.73,152.71 19.82,151.67 18.89,150.73C17.39,149.21 16.46,147.38 15.78,145.53C15.25,144.08 13.84,143.05 13.94,141.32C13.97,140.67 13.09,140.45 12.81,139.84C12.3,138.75 11.77,137.66 11.47,136.49C11.3,135.82 11.14,135.14 10.86,134.5C10.63,133.98 10.82,133.45 10.8,132.93C10.73,131.11 10.35,129.32 10.37,127.5C10.38,126.43 10.14,125.35 10.18,124.27C10.28,121.56 9.97,118.86 9.92,116.14C9.87,113.51 9.96,110.88 9.83,108.26C9.71,105.84 10.1,103.43 9.96,101.01C9.92,100.29 9.97,99.52 10.16,98.82C10.29,98.32 10.11,98.28 9.78,98.35C8.34,98.67 6.93,98.45 5.53,98.13C4.94,97.99 4.41,98.37 3.77,98.28C2.71,98.12 1.93,97.65 1.3,96.84L1.29,95.76L1.28,95.78ZM51.28,145.13C52.45,144.85 53.77,144.4 55.18,144.51C55.27,144.51 55.37,144.39 55.47,144.33C57.01,143.35 58.28,142.17 59.12,140.48C60.23,138.24 61.6,136.12 62.67,133.85C63.34,132.43 64.08,130.91 63.68,129.39C63.27,127.88 63.52,126.4 63.46,124.94C63.4,123.41 63.5,121.8 63.75,120.21C64.18,117.47 64.31,114.69 64.98,111.98C65.33,110.6 65.22,109.18 65.41,107.78C65.55,106.83 65.95,105.86 65.75,104.91C65.49,103.65 65.24,102.43 65.33,101.12C65.43,99.81 65.41,98.48 65.3,97.17C65.22,96.18 65.43,95.19 65.27,94.22C64.89,91.84 64.93,89.45 64.83,87.06C64.73,84.93 64.48,82.82 64.59,80.68C64.6,80.59 64.6,80.49 64.58,80.42C64.06,78.92 64.56,77.39 64.49,75.88C64.39,73.65 64.71,71.41 64.8,69.17C64.86,67.59 65.2,66.06 64.92,64.43C64.53,62.12 65,59.75 64.46,57.39C64.16,56.09 63.7,54.86 63.28,53.63C63,52.82 62.49,52.03 61.86,51.32C60.97,50.31 59.75,49.75 58.85,48.86C57.96,47.98 56.92,47.62 55.85,47.2C54.26,46.58 52.64,46.44 50.92,46.59C49.7,46.7 48.43,46.65 47.22,46.69C45.48,46.75 43.7,46.87 41.95,47.18C40.75,47.4 39.58,47.74 38.38,47.95C37.44,48.12 36.72,48.67 35.88,48.99C34.57,49.48 33.6,50.37 32.72,51.43C32.01,52.31 31.65,53.37 31.07,54.32C30.36,55.49 29.71,56.7 29.31,58.05C28.92,59.38 28.44,60.68 28.05,62.01C27.69,63.23 27.36,64.43 27.4,65.72C27.44,67.09 27.37,68.48 27.46,69.85C27.51,70.66 27.08,71.45 27.31,72.21C27.69,73.45 27.66,74.75 27.62,75.97C27.55,78.26 27.76,80.53 27.82,82.8C27.87,85.08 27.84,87.37 28.01,89.65C28.13,91.42 28.01,93.2 28.14,94.96C28.37,98.03 28.12,101.1 28.29,104.16C28.32,104.69 28.49,105.3 28.31,105.76C28.02,106.48 28.09,107.11 28.21,107.82C28.28,108.25 28.37,108.69 28.34,109.17C28.28,110.13 27.85,111.1 28.15,112.03C28.48,113.06 28.18,114.02 28.03,114.98C27.72,116.98 27.11,118.95 27.36,120.99C27.56,122.62 27.53,124.27 27.97,125.88C28.36,127.34 28.55,128.85 29.18,130.28C29.77,131.59 30.42,132.87 31.01,134.18C31.56,135.4 32.12,136.61 33.04,137.65C33.53,138.2 34.21,138.55 34.59,139.1C35.21,140.01 36.13,140.51 36.95,141.1C38.23,142.03 39.69,142.71 41.01,143.57C42.51,144.54 44.26,144.94 45.89,145.06C47.59,145.19 49.36,144.99 51.28,145.14L51.28,145.13ZM78.12,99.9C78.07,99.57 78.11,99.25 78.11,98.93C78.1,98.44 78.09,97.94 77.28,98.03C76.94,98.07 76.51,98.22 76.19,98.04C75.39,97.6 74.59,97.92 73.79,97.9C72.83,97.88 71.97,98.63 70.95,98.19C70.69,98.07 70.36,98.36 70.33,98.84C70.28,99.44 70.52,99.97 70.37,100.63C70.04,102 69.84,103.5 70,104.85C70.23,106.86 70.11,108.85 70.26,110.85C70.32,111.66 70.26,112.47 70.26,113.27C70.26,114.41 70.16,115.53 70.08,116.65C69.98,118.18 69.65,119.72 69.78,121.22C69.93,123.15 69.5,124.97 69.31,126.84C69.18,128.07 68.53,129.26 68.69,130.51C68.82,131.51 68.53,132.37 68.15,133.21C67.94,133.68 67.92,134.06 68,134.54C68.12,135.23 68.11,136.01 67.75,136.56C67.31,137.25 67.22,138.13 66.48,138.69C66.14,138.96 65.74,139.55 65.72,139.96C65.67,141.15 64.74,141.84 64.29,142.79C63.9,143.63 63.05,144.13 62.24,144.65C61.26,145.27 60.07,145.57 59.29,146.52C58.2,147.85 56.67,148.54 55.14,149.18C53.03,150.06 50.73,149.99 48.53,150.42C47.63,150.6 46.63,150.58 45.77,150.45C44.05,150.19 42.34,149.83 40.68,149.16C38.54,148.31 36.38,147.53 34.51,146.13C34.3,145.97 34.09,145.8 33.85,145.71C32.37,145.15 31.27,144.03 30.18,142.99C29.45,142.3 28.45,141.87 28.02,140.88C27.79,140.35 27.61,139.78 27.3,139.31C26.41,137.96 26.04,136.43 25.49,134.94C25.27,134.32 25.39,133.6 25.05,133.09C24.32,131.99 24.07,130.8 24.06,129.52C24.06,129.32 24.09,129.11 23.93,128.93C23.29,128.2 23.53,127.28 23.41,126.44C23.29,125.63 23.69,124.72 22.95,124.01C22.81,123.88 22.79,123.64 22.73,123.44C22.28,122.04 22.02,120.59 21.99,119.13C21.97,117.82 22.03,116.46 21.84,115.2C21.63,113.74 21.79,112.31 21.79,110.9C21.8,108.35 22.05,105.78 22.12,103.22C22.15,102.31 22.05,101.4 22.06,100.48C22.08,98.41 22.48,98.88 20.46,98.47C20.13,98.4 19.93,98.62 19.62,98.6C18.8,98.53 18.02,98.84 17.14,98.49C16.19,98.11 15.97,98.42 15.98,99.45C16.03,101.89 16.06,104.33 15.74,106.76C15.67,107.23 16.07,107.63 15.9,108.05C15.48,109.04 15.88,110.1 15.6,111.1C15.21,112.46 15.6,113.86 15.5,115.24C15.42,116.47 15.38,117.7 15.36,118.93C15.35,119.79 15.48,120.66 15.35,121.51C15.11,123.06 14.98,124.65 15.13,126.18C15.3,127.88 15.21,129.58 15.47,131.28C15.74,133.08 15.89,134.9 16.09,136.71C16.11,136.85 16.13,137.01 16.2,137.13C17.53,139.16 17.74,141.73 19.47,143.62C20.42,144.65 20.87,146.1 22.01,147.06C23.27,148.14 24.44,149.34 25.69,150.45C26.68,151.34 27.94,151.85 28.9,152.83C29.58,153.52 30.47,154.08 31.3,154.57C32.99,155.56 34.81,156.34 36.79,156.7C38.19,156.96 39.51,157.62 40.95,157.74C42.62,157.88 44.3,157.95 45.98,158C46.7,158.03 47.44,158.03 48.12,157.88C49.71,157.52 51.32,157.57 52.91,157.45C54.31,157.34 55.67,157.04 56.99,156.74C58.58,156.37 60.21,156.02 61.75,155.48C62.45,155.24 63.29,155.33 63.86,154.73C64.43,154.12 65.17,153.57 65.83,153.25C67.35,152.5 68.07,151.07 69.16,149.99C71.95,147.22 73.4,143.62 74.65,139.95C74.8,139.5 74.81,139.04 74.98,138.6C75.44,137.42 75.88,136.21 76.14,134.98C76.35,133.95 76.59,132.92 76.81,131.89C77.01,130.96 77.35,130.12 77.65,129.23C78.08,127.96 78.54,126.65 78.35,125.22C78.29,124.71 78.19,124.18 78.19,123.65C78.22,121.38 78.12,119.12 78.19,116.85C78.24,115.6 78.09,114.3 78.26,113.07C78.43,111.79 77.96,110.48 78.5,109.27C79.03,108.09 79.05,106.77 78.74,105.71C78.16,103.77 78.21,101.84 78.12,99.89L78.12,99.9Z"), 0, new k3.c3(xVarB.B.BQ()), null, 0.0f, 0, 0, 16374);
                        objBV2 = gVar.D();
                        bfVar.CQ(objBV2);
                    }
                    hVar = (l1.h) objBV2;
                }
                bfVar.Z(false);
                d5.t.F(l1.c.G(hVar, bfVar), null, b7Var.B(e4.dn.B2(sVar, 90.0f), kVar), null, null, 0.0f, null, bfVar, 56, 120);
                e4.q.F(e4.dn.K(sVar, CP(28, bfVar)), bfVar);
                bfVar.Z(false);
            }
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1423e7, bfVar);
            j93.b3 b3Var3 = j93.b4.B;
            n4.bs bsVar2 = j93.b4.D(bfVar).W.B.D;
            kt.C(strS, n1.x.C(b7Var.B(e4.q.B8(sVar, 16.0f, 0.0f, 2), kVar), false, (p69.g) g51.r.C(bfVar, false, new d2(b))), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, bsVar2, bfVar, 0, 0, 130040);
            e4.q.F(e4.dn.K(sVar, CP(32, bfVar)), bfVar);
            g98.c cVar = g98.d.F;
            B0(cVar.FN, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1423e6, bfVar), e4.q.B8(sVar, 28.0f, 0.0f, 2), bfVar, 384);
            if (l != null) {
                bfVar.CD(1616922238);
                e4.q.F(e4.dn.K(sVar, CP(20, bfVar)), bfVar);
                B0(cVar.KQ, g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120192, (int) l.longValue(), new Object[]{l}, bfVar), e4.q.B8(sVar, 28.0f, 0.0f, 2), bfVar, 384);
                bfVar.Z(false);
            } else {
                bfVar.CD(1617270120);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h98.r((Object) b7Var, (Object) l, z, i, (byte) 17);
        }
    }
}
