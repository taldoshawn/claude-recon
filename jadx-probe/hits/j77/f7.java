package j77;

import android.content.Context;
import android.icu.text.DisplayContext;
import android.icu.text.SimpleDateFormat;
import android.icu.text.TimeZoneFormat;
import android.icu.util.TimeZone;
import android.icu.util.ULocale;
import android.os.Build;
import com.anthropic.router.model.Destination;
import com.anthropic.voice.internal.support.SilentException;
import com.google.android.gms.maps.model.LatLng;
import d54.vs;
import d55.gn;
import f36.t3;
import h0.k0;
import h0.kt;
import h14.g1;
import h14.g6;
import h14.gz;
import j49.gk;
import j49.gm;
import j77.f7;
import j78.h9;
import j78.hb;
import j78.hc;
import j78.hd;
import j78.hf;
import j78.hg;
import j78.hk;
import j78.hl;
import j78.hm;
import j78.hn;
import j78.hp;
import j78.hr;
import j78.jk;
import j82.fh;
import j82.fl;
import j83.nq;
import j84.b85;
import j84.bg3;
import j84.c05;
import j84.c70;
import j84.cr4;
import j84.cs7;
import j84.cx0;
import j84.k9;
import j84.xx;
import j85.gf;
import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Pattern;
import k07.fk;
import k07.fs;
import k07.fw;
import k09.nc;
import k09.nd;
import k09.nf;
import k09.pb;
import k09.px;
import k56.h6;
import k56.pd;
import k56.pz;
import k59.hv;
import k67.fq;
import k67.fr;
import k67.g2;
import k67.g5;
import k67.gq;
import l09.k1;
import m90.kb;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f7 {
    public static volatile i9.d B;
    public static volatile i9.d C;

    public static final void B(c70 c70Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1868881040);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, c70Var, i, i))) {
            ck.BL(g98.d.F.GD, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14109d, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14109e, bfVar), false, null, null, new gf((Object) c70Var, (Object) k00.dh.BATTERY_SAVER, (byte) 27), bfVar, 0, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j86.b9(c70Var, i, (byte) 3);
        }
    }

    public static final void B0(final double d, final double d42, final j6.w wVar, h9.m mVar, final int i) {
        int i24;
        h9.bf bfVar;
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(2098691104);
        if ((i & 6) == 0) {
            i24 = (bfVar2.G(d) ? 4 : 2) | i;
        } else {
            i24 = i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar2.G(d42) ? 32 : 16;
        }
        byte b = 0;
        int iBN = g51.d.BN(bfVar2, wVar, i, 0, i24);
        if (g51.d.JF(bfVar2, iBN)) {
            if (((Boolean) bfVar2.Q(m4.cz.B)).booleanValue()) {
                bfVar2.CD(267872697);
                j78.bj.P(wVar, bfVar2, (iBN >> 6) & 14);
                bfVar2.Z(false);
                ctVarB5 = bfVar2.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar = new p69.j() { // from class: k07.fr
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                j77.f7.B0(d, d42, wVar, (h9.m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                j77.f7.B0(d, d42, wVar, (h9.m) obj, iC3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i39 | 1);
                                j77.f7.B0(d, d42, wVar, (h9.m) obj, iC4);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar2.CD(267942850);
                bfVar2.Z(false);
                if (k16.bf.B(false, bfVar2)) {
                    bfVar2.CD(268049986);
                    bfVar2.Z(false);
                    fs fsVar = new fs(d, d42);
                    bfVar2.CD(-1911106014);
                    bfVar = bfVar2;
                    final p05.c cVar = (p05.c) j3.b.F(new Object[0], p05.c.H, null, new fw(fsVar, b), bfVar2, 0, 0);
                    bfVar.Z(false);
                    cm.H(i9.k.G(66326109, new p69.j() { // from class: k07.ft
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            h9.m mVar2 = (h9.m) obj;
                            if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                                p05.bm bmVar = dg.B;
                                p69.b bVar = (p69.b) g51.r.C(mVar2, false, new k02.k((byte) 10));
                                p69.g gVar = (p69.g) g51.r.C(mVar2, false, new dp((byte) 16));
                                final double d80 = d;
                                final double d86 = d42;
                                l43.z.F(wVar, cVar, bVar, null, bmVar, null, gVar, null, i9.k.G(-2270589, new p69.j() { // from class: k07.fv
                                    @Override // p69.j
                                    public final Object invoke(Object obj3, Object obj4) {
                                        h9.m mVar3 = (h9.m) obj3;
                                        if (g51.d.J9(mVar3, ((Integer) obj4).intValue())) {
                                            l45.v.C(l45.v.BC(new LatLng(d80, d86), mVar3), null, 0.0f, 0L, null, 0L, null, false, 0.0f, (p69.g) g51.r.C(mVar3, false, new dp((byte) 17)), null, null, null, mVar3, 0, 24576, 245758);
                                        } else {
                                            ((h9.bf) mVar3).C4();
                                        }
                                        return p51.b2.B;
                                    }
                                }, mVar2), mVar2, 805330944, 12582912, 130410);
                            } else {
                                ((h9.bf) mVar2).C4();
                            }
                            return p51.b2.B;
                        }
                    }, bfVar), bfVar, 6);
                } else {
                    bfVar2.CD(267997131);
                    e4.z.B(wVar, bfVar2, (iBN >> 6) & 14);
                    bfVar2.Z(false);
                    ctVarB5 = bfVar2.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b56 = 1;
                    jVar = new p69.j() { // from class: k07.fr
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b510 = b56;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            switch (b510) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i39 | 1);
                                    j77.f7.B0(d, d42, wVar, (h9.m) obj, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i39 | 1);
                                    j77.f7.B0(d, d42, wVar, (h9.m) obj, iC3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i39 | 1);
                                    j77.f7.B0(d, d42, wVar, (h9.m) obj, iC4);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar = bfVar2;
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 2;
            jVar = new p69.j() { // from class: k07.fr
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            j77.f7.B0(d, d42, wVar, (h9.m) obj, iC2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            j77.f7.B0(d, d42, wVar, (h9.m) obj, iC3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i39 | 1);
                            j77.f7.B0(d, d42, wVar, (h9.m) obj, iC4);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void B1(k50.b4 b4Var, p69.b bVar, j6.w wVar, String str, boolean z, i9.d dVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1362305338);
        int iGM = g51.d.GM(bfVar, dVar, i, g51.d.CP(bfVar, z, i, i24, g51.d.C0(bfVar, str, i, i24, g51.d.BB(bfVar, wVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, b4Var, i, i))))));
        if (g51.d.J5(bfVar, iGM)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 8) != 0) {
                    str = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141298, bfVar);
                    iGM &= -7169;
                }
                if ((i24 & 16) != 0) {
                    z = false;
                }
            } else {
                bfVar.C4();
                if ((i24 & 8) != 0) {
                    iGM &= -7169;
                }
            }
            bfVar.B0();
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var = (h9.c6) objBV2;
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iGM, 36), new k44.j(b4Var, bVar, (byte) 3));
            k51.c5 c5Var = (k51.c5) bfVar.Q(k51.c6.B);
            String str2 = str;
            byte b = 4;
            if (((Boolean) c6Var.getValue()).booleanValue() || (c5Var != null && c5Var.B())) {
                bfVar.CD(1292823747);
                pz.B(new pd(146028888064L, 14, false), str2, null, null, true, null, (p69.b) g51.r.C(bfVar, g51.r.D(iGM, 4), new k50.p(b4Var, (byte) 2)), bfVar, ((iGM >> 6) & 112) | 24576, 44);
                bfVar.Z(false);
            } else {
                bfVar.CD(1292951560);
                bfVar.Z(false);
            }
            bfVar.CD(-789575442);
            ArrayList arrayList = k50.b5.B;
            int size = arrayList.size();
            int i39 = 0;
            while (i39 < size) {
                Object obj = arrayList.get(i39);
                i39++;
                pd pdVar = (pd) obj;
                pz.B(pdVar, str2, (p69.b) g51.r.C(bfVar, false, new d37.db((byte) 26)), null, true, (p69.b) g51.r.C(bfVar, bfVar.L(c5Var), new k44.j(c5Var, c6Var, b)), (p69.b) g51.r.C(bfVar, g51.r.D(iGM, 4) | bfVar.N(pdVar), new k44.j(b4Var, pdVar, (byte) 5)), bfVar, ((iGM >> 6) & 112) | 24960, 8);
            }
            bfVar.Z(false);
            int i100 = iGM & 14;
            boolean zF = k50.r.F(b4Var, (g2) bfVar.Q(g5.B), bfVar, i100);
            k51.l.D(b4Var.isOpen(), bfVar, 0);
            boolean zD = g51.r.D(iGM, 4) | bfVar.L(bVar2) | bfVar.M(true);
            Object objBV3 = bfVar.BV();
            if (zD || objBV3 == bsVar) {
                objBV3 = new k50.q(b4Var, bVar2);
                bfVar.CQ(objBV3);
            }
            p69.g gVar = (p69.g) objBV3;
            j6.w wVarC = l6.j.C(k1.d.N(wVar, (p69.g) g51.r.C(bfVar, false, new k05.bs(c6Var, (byte) 21))), gVar);
            j6.m mVar2 = j6.c.CF;
            g51.h.B(bfVar, wVarC, e4.z.D(mVar2, true));
            float fD1 = ((o6.d) bfVar.Q(m4.cm.H)).D1(b4Var.isOpen() ? cfVar.N() : 0);
            j6.s sVar = j6.s.CF;
            j6.w wVarBB = e4.q.BB(sVar, 0.0f, fD1, 0.0f, 0.0f, 13);
            boolean zD2 = g51.r.D(iGM, 16384) | bfVar.L(gVar);
            Object objBV4 = bfVar.BV();
            if (zD2 || objBV4 == bsVar) {
                objBV4 = new e81.dl(z, gVar, b);
                bfVar.CQ(objBV4);
            }
            g51.h.B(bfVar, l6.j.F(wVarBB, (p69.g) objBV4), e4.z.D(mVar2, true));
            dVar.invoke(bfVar, Integer.valueOf((iGM >> 15) & 14));
            bfVar.Z(true);
            if (b4Var.isOpen()) {
                bfVar.CD(-148308841);
                j6.m mVar3 = j6.c.CH;
                g51.h.B(bfVar, d5.t.R(e4.b3.B.B(sVar, mVar3)), e4.z.D(mVar3, false));
                k50.r.B(b4Var, str, bVar2, e4.q.B6(m1.x.V(sVar, (p69.g) g51.r.C(bfVar, false, new j56.t(cfVar, (byte) 27))), zF ? 0.0f : 8.0f), zF, bfVar, ((iGM >> 6) & 112) | i100);
                bfVar.Z(true);
                bfVar.Z(false);
            } else {
                bfVar.CD(-147825458);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cr4(b4Var, bVar, wVar, str, z, dVar, i, i24);
        }
    }

    public static final Object B3(hv hvVar) {
        l04.bb bbVar;
        k59.bb bbVar2 = hvVar instanceof k59.bb ? (k59.bb) hvVar : null;
        Destination destination = (bbVar2 == null || (bbVar = bbVar2.CG) == null) ? null : bbVar.C;
        k58.bm bmVar = destination instanceof k58.bm ? (k58.bm) destination : null;
        if (bmVar != null) {
            return bmVar.Q8();
        }
        return null;
    }

    public static p90.c0 B4(final String str) {
        final l13.s sVar = l13.s.CF;
        return new p90.c0(new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: l13.r
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                p69.b bVar = sVar;
                String str2 = str;
                return new Thread(new fr(bVar, runnable, str2), str2);
            }
        }));
    }

    public static final void B5(e6.b1 b1Var, j96.z zVar) {
        boolean zBooleanValue = ((Boolean) zVar.CP.getValue()).booleanValue();
        Map mapNZ = zVar.NZ();
        cs7 cs7Var = new cs7(1, zVar, null, "", "9d5d52f1338a", 0, (byte) 16);
        if (zBooleanValue) {
            i9.d dVar = j78.bj.B;
            if (dVar == null) {
                dVar = new i9.d(-48582674, new cx0((byte) 2), false);
                j78.bj.B = dVar;
            }
            e6.b1.D(b1Var, null, null, dVar, 3);
            return;
        }
        int i = 0;
        for (Object obj : p52.b2.DD(mapNZ.keySet(), new b18.x(p55.d.CF, (byte) 4))) {
            int i24 = i + 1;
            if (i < 0) {
                p52.v.B3();
                throw null;
            }
            b1Var.C(z7.d.R("account:", i), "account", new i9.d(-757444513, new j96.x((String) obj, mapNZ, cs7Var), true));
            i = i24;
        }
    }

    public static final n4.l B6(String str, nf nfVar, h9.m mVar) {
        String strB4;
        String strT;
        n4.l lVarT;
        String strB5;
        n4.l lVar = new n4.l(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1426ba, mVar));
        if (nfVar instanceof nd) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(682435229);
            bfVar.Z(false);
            return lVar;
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(-319287804);
        String str2 = ((nc) nfVar).B;
        if (str2 != null) {
            strB4 = k21.cf.B4(str2);
        } else {
            float f = k21.cf.B;
            strB4 = null;
        }
        if (strB4 == null) {
            bfVar2.CD(-319264121);
            lVarT = null;
        } else {
            bfVar2.CD(-319264120);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1426bb, bfVar2);
            String strB6 = k21.cf.B4(strB4);
            if (strB6 == null) {
                strB6 = "";
            }
            String strC = k33.b1.C(strB6);
            String strC2 = null;
            if (str != null && (strB5 = k21.cf.B4(str)) != null) {
                strC2 = k33.b1.C(strB5);
            }
            if (strC2 != null) {
                bfVar2.CD(1871101144);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1426bd, new Object[]{strC2, strC}, bfVar2);
                bfVar2.Z(false);
            } else {
                bfVar2.CD(1871213705);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1426b9, new Object[]{strC}, bfVar2);
                bfVar2.Z(false);
            }
            j93.b3 b3Var = j93.b4.B;
            n4.bh bhVar = new n4.bh(j93.b4.B(bfVar2).B.BQ(), 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65534);
            n4.bh bhVar2 = new n4.bh(j93.b4.B(bfVar2).B.DR(), 0L, j93.b4.D(bfVar2).C(), (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65530);
            n4.h hVar = new n4.h();
            hVar.K(strS);
            hVar.G('\n');
            StringBuilder sb = hVar.CF;
            int length = sb.length();
            hVar.K(strT);
            hVar.F(bhVar, 0, sb.length());
            if (strC2 != null) {
                int iCX = p79.x.CX(strT, strC2, 0, false, 6);
                Integer numValueOf = Integer.valueOf(iCX);
                if (iCX < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue() + length;
                    hVar.F(bhVar2, iIntValue, strC2.length() + iIntValue);
                }
            }
            int iD4 = p79.x.D4(strT, strC, 0, 6);
            Integer numValueOf2 = Integer.valueOf(iD4);
            if (iD4 < 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                int iIntValue2 = numValueOf2.intValue() + length;
                hVar.F(bhVar2, iIntValue2, strC.length() + iIntValue2);
            }
            lVarT = hVar.T();
        }
        bfVar2.Z(false);
        if (lVarT != null) {
            lVar = lVarT;
        }
        bfVar2.Z(false);
        return lVar;
    }

    public static final String B7(l04.d0 d0Var) {
        String strD = p70.b8.B(d0Var.getClass()).D();
        if (strD == null) {
            strD = "?";
        }
        return "hint ".concat(strD);
    }

    public static final String B8(l25.v vVar) {
        if (!(vVar instanceof l25.t)) {
            return "read-aloud: the Opus decoder gave no audio for several seconds, and the end of the stream had already been sent to it";
        }
        l25.t tVar = (l25.t) vVar;
        return "read-aloud: the Opus decoder gave no audio for several seconds although, by the packets' headers, it still held audio it had been given: either it has hung or the headers overstate. It had already been given " + tVar.B + " extra look-aheads (" + tVar.C + " samples by the headers' count)";
    }

    public static final b08.d B9(Throwable th, String str, int i, Map map, Map map2, List list) {
        int iB6 = c6.B6(i);
        Object obj = map.get("throwable_classes");
        String str2 = obj instanceof String ? (String) obj : null;
        List listDR = str2 != null ? p79.x.DR(str2, new String[]{" <- "}, 0, 6) : null;
        if (listDR == null) {
            listDR = p52.b9.CF;
        }
        return new b08.d(th, str, iB6, listDR, map2, list);
    }

    public static int BB(float f) {
        double dH = p76.v.H(f, 1.0E-6d, 0.999999d);
        return p72.c.C(Math.log(dH / (1.0d - dH)) * 100.0d);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    public static final void BC(k65.w wVar, l54.f fVar) {
        float f;
        float f22 = fVar.B;
        float f59 = fVar.F;
        l54.d dVar = fVar.C;
        Boolean boolValueOf = Boolean.valueOf(dVar == l54.d.CH);
        l54.d dVar2 = l54.d.CF;
        if (dVar == dVar2 && f59 > 0.0f) {
            boolValueOf = null;
        }
        if (dVar == dVar2) {
            f = Float.NaN;
            if (dVar == dVar2 && f59 > 0.0f) {
                f = fVar.D;
            }
        } else {
            f = fVar.D;
        }
        wVar.D(f22, boolValueOf, f59, f);
    }

    public static final String BD(g30.d dVar, String str, Number number) {
        return String.format(dVar.B, str, Arrays.copyOf(new Object[]{number}, 1));
    }

    public static final k09.dn BF(k09.dm dmVar) {
        k09.dn dnVar;
        q02.b1 b1VarBK = dmVar != null ? BK(dmVar) : null;
        k09.dn dnVar2 = k09.dn.CG;
        if (b1VarBK != null) {
            return dnVar2;
        }
        if (dmVar != null && (dnVar = dmVar.B) != null) {
            return dnVar;
        }
        String str = dmVar != null ? dmVar.C : null;
        return (str == null || p79.x.D1(str)) ? k09.dn.CF : dnVar2;
    }

    public static final k00.ct BG(k09.dq dqVar) {
        k09.f5 f5Var = dqVar.G;
        k09.f6 f6Var = f5Var != null ? f5Var.C : null;
        if (f6Var == null) {
            return null;
        }
        switch (f6Var.ordinal()) {
            case 0:
                return k00.ct.NORMAL;
            case 1:
            case 2:
                return k00.ct.WARM;
            case 3:
                return k00.ct.HOT;
            case 4:
            case 5:
            case 6:
                return k00.ct.TOO_HOT;
            default:
                return null;
        }
    }

    public static char BH(k1 k1Var) {
        int iOrdinal = k1Var.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? 'u' : 'o';
        }
        return 'y';
    }

    public static final p51.k BJ(k09.dr drVar) {
        Integer num = drVar.L;
        if (num != null) {
            return new p51.k(Long.valueOf(num.intValue()), new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1410d6));
        }
        Double d = drVar.K;
        if (d != null) {
            return new p51.k(Long.valueOf(p72.c.F(d.doubleValue())), new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1410d5));
        }
        return null;
    }

    public static final q02.b1 BK(k09.dm dmVar) {
        Object lVar;
        String str = dmVar.C;
        if (str == null) {
            return null;
        }
        try {
            q02.b0 b0Var = q02.b1.Companion;
            String strDB = p79.x.DB(p79.x.FG(str).toString(), 5, '0');
            Pattern patternCompile = Pattern.compile("^24:00");
            patternCompile.getClass();
            String strReplaceFirst = patternCompile.matcher(strDB).replaceFirst("00:00");
            strReplaceFirst.getClass();
            lVar = q02.b0.B(b0Var, strReplaceFirst);
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        if (lVar instanceof p51.l) {
            lVar = null;
        }
        return (q02.b1) lVar;
    }

    public static final String BL(k16.bb bbVar) {
        return "https://www.google.com/maps/search/?api=1&query=".concat(BR(bbVar));
    }

    public static final boolean BM(nq nqVar, ArrayList arrayList) {
        String str;
        Object obj;
        if (nqVar.B == null || nqVar.C == null) {
            return false;
        }
        j83.c6 c6Var = nqVar.D;
        j83.bt btVar = j83.bt.CH;
        if (!p70.q.H(c6Var, btVar) || (str = nqVar.J) == null || str.equals(nqVar.B)) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!p70.q.H(((nq) obj).B, nqVar.J));
        nq nqVar2 = (nq) obj;
        if (nqVar2 == null || !p70.q.H(nqVar2.D, btVar)) {
            return false;
        }
        return nqVar.K;
    }

    public static String BN(List list, String str) {
        return p52.b2.C9(list, str, null, null, new j86.c3((byte) 2), 30);
    }

    public static List BP(String str) {
        List listDQ = p79.x.DQ(p79.x.F2(str, '-', str), new char[]{'.'}, 0, 6);
        ArrayList arrayList = new ArrayList(p52.b3.B5(listDQ, 10));
        Iterator it = listDQ.iterator();
        while (it.hasNext()) {
            Integer numC7 = p79.b5.C7((String) it.next(), 10);
            if (numC7 == null) {
                return null;
            }
            arrayList.add(numC7);
        }
        int[] iArrDS = p52.b2.DS(arrayList);
        return k26.t.F(Arrays.copyOf(iArrDS, iArrDS.length));
    }

    public static final String BQ(int i, h9.m mVar) {
        return b0.BS(mVar).D(((double) i) / 100.0d);
    }

    public static final String BR(k16.bb bbVar) {
        return e8.l.X(k09.cc.B1(bbVar.C), ",", k09.cc.B1(bbVar.D));
    }

    public static final k00.bq BS(k09.dq dqVar, k09.dr drVar, int i, int i24, g35.h hVar) {
        return new k00.bq(i24, pb.CH, k00.dh.BATTERY, null, null, new i9.d(-1402464925, new e29.c3(drVar, dqVar, i, hVar), true), 24);
    }

    public static final j96.z BT(h9.m mVar) {
        g16.b2 b2VarB = g17.b.B(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.N(b2VarB), new j37.g(b2VarB, (byte) 16));
        return (j96.z) l01.b.Q(p70.b8.B(j96.z.class), l01.b.L(p70.b8.B(j96.z.class)), null, gVar, bfVar, 4);
    }

    public static final q02.n BV(h9.m mVar) {
        k55.c cVarC = k55.r.C(false, mVar, 1);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(cVarC);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            DayOfWeek firstDayOfWeek = WeekFields.of(cVarC.B).getFirstDayOfWeek();
            firstDayOfWeek.getClass();
            objBV = (q02.n) q02.n.CH.get(firstDayOfWeek.getValue() - 1);
            bfVar.CQ(objBV);
        }
        return (q02.n) objBV;
    }

    public static final boolean BW(h9.m mVar) {
        n33.j jVarBL = k26.b4.BL("android.permission.ACCESS_FINE_LOCATION", new n33.k(false), null, mVar, 6, 4);
        n33.j jVarBL2 = k26.b4.BL("android.permission.ACCESS_COARSE_LOCATION", new n33.k(false), null, mVar, 6, 4);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.dl.C(new k02.h(jVarBL, jVarBL2, (byte) 12));
            bfVar.CQ(objBV);
        }
        return !((Boolean) ((h9.dq) objBV).getValue()).booleanValue();
    }

    public static final String BX(q02.b3 b3Var, h9.m mVar) {
        k55.c cVarC = k55.r.C(false, mVar, 1);
        if (b3Var == null) {
            b3Var = cVarC.B();
        }
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(cVarC) | bfVar.L(b3Var);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            cVarC.getClass();
            objBV = cVarC.C(b3Var, TimeZoneFormat.Style.GENERIC_LONG);
            bfVar.CQ(objBV);
        }
        return (String) objBV;
    }

    public static final String BZ(q02.n nVar, h9.bf bfVar) {
        k55.c cVarC = k55.r.C(false, bfVar, 1);
        boolean zL = bfVar.L(cVarC) | bfVar.J(nVar.ordinal());
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            cVarC.getClass();
            DayOfWeek dayOfWeekOf = DayOfWeek.of(l45.b.T(nVar));
            dayOfWeekOf.getClass();
            objBV = dayOfWeekOf.getDisplayName(TextStyle.NARROW_STANDALONE, cVarC.B);
            objBV.getClass();
            bfVar.CQ(objBV);
        }
        return (String) objBV;
    }

    public static final k3.w C(float f, float f22, int i) {
        return new k3.w(f, f22, i);
    }

    public static final String C0(q02.n nVar, boolean z, boolean z8, h9.m mVar, int i, int i24) {
        if ((i24 & 2) != 0) {
            z = false;
        }
        if ((i24 & 4) != 0) {
            z8 = false;
        }
        boolean z10 = true;
        k55.c cVarC = k55.r.C(false, mVar, 1);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(cVarC);
        if ((((i & 14) ^ 6) <= 4 || !bfVar.J(nVar.ordinal())) && (i & 6) != 4) {
            z10 = false;
        }
        boolean z11 = zL | z10;
        boolean z12 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.M(z)) && (i & 48) != 32) {
            z12 = false;
        }
        boolean z13 = z11 | z12;
        boolean z14 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.M(z8)) && (i & 384) != 256) {
            z14 = false;
        }
        boolean z15 = z14 | z13;
        Object objBV = bfVar.BV();
        if (z15 || objBV == h9.l.B) {
            cVarC.getClass();
            TextStyle textStyleAsStandalone = z8 ? TextStyle.SHORT : TextStyle.FULL;
            DayOfWeek dayOfWeekOf = DayOfWeek.of(l45.b.T(nVar));
            dayOfWeekOf.getClass();
            if (z) {
                textStyleAsStandalone = textStyleAsStandalone.asStandalone();
            }
            objBV = dayOfWeekOf.getDisplayName(textStyleAsStandalone, cVarC.B);
            objBV.getClass();
            bfVar.CQ(objBV);
        }
        return (String) objBV;
    }

    public static final String C1(q02.n nVar, h9.m mVar, int i) {
        boolean z = true;
        k55.c cVarC = k55.r.C(false, mVar, 1);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(cVarC);
        if ((((i & 14) ^ 6) <= 4 || !bfVar.J(nVar.ordinal())) && (i & 6) != 4) {
            z = false;
        }
        boolean z8 = z | zL;
        Object objBV = bfVar.BV();
        if (z8 || objBV == h9.l.B) {
            cVarC.getClass();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("cccc", ULocale.forLocale(cVarC.B).setKeywordValue("calendar", "gregorian"));
            simpleDateFormat.setTimeZone(TimeZone.GMT_ZONE);
            simpleDateFormat.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            p80.h hVar = p80.j.CG;
            objBV = simpleDateFormat.format(Long.valueOf(p80.j.P(p80.l.W(l45.v.S(nVar) + 3, p80.m.DAYS))));
            objBV.getClass();
            bfVar.CQ(objBV);
        }
        return (String) objBV;
    }

    public static final String C2(int i, k55.b3 b3Var, h9.m mVar) {
        k55.l lVarC0 = j78.c0.C0(mVar, 0, 1);
        int iC = p72.c.C(((double) i) / 5.0d) * 5;
        if (iC < 5) {
            iC = 5;
        }
        int i24 = iC / 60;
        if (i24 < 24) {
            p80.h hVar = p80.j.CG;
            return lVarC0.B(p80.l.W(iC, p80.m.MINUTES), b3Var);
        }
        Integer numValueOf = Integer.valueOf(i24 / 24);
        int i39 = i24 % 24;
        Integer numValueOf2 = Integer.valueOf(i39);
        if (i39 <= 0) {
            numValueOf2 = null;
        }
        return k55.l.D(lVarC0, numValueOf, numValueOf2, null, null, b3Var, 12);
    }

    public static j81.d3 C3(d09.bj bjVar) {
        return new j81.d3(bjVar, false);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01dc  */
    public static final k21.bv C4(k09.p pVar, nf nfVar, int i, String str, p69.g gVar, h9.m mVar, int i24) {
        String strB3;
        n4.l lVar;
        String strP;
        boolean z;
        boolean z8 = i > 1;
        if (str == null || (strB3 = k21.cf.B3(k33.t.B5(str))) == null || !z8 || !k33.t.K(strB3)) {
            strB3 = null;
        }
        int i39 = 0;
        if (strB3 == null) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-364109818);
            bfVar.Z(false);
            lVar = null;
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(-364109817);
            String strC = k33.b1.C(strB3);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1426b8, new Object[]{strC}, bfVar2);
            bfVar2.CD(-862101921);
            StringBuilder sb = new StringBuilder(16);
            ArrayList arrayListX = z7.d.X();
            new ArrayList();
            sb.append(strT);
            int iCX = p79.x.CX(strT, strC, 0, false, 6);
            Integer numValueOf = Integer.valueOf(iCX);
            if (iCX < 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                bfVar2.CD(-988594662);
            } else {
                bfVar2.CD(1492130503);
                int iIntValue = numValueOf.intValue();
                j93.b3 b3Var = j93.b4.B;
                arrayListX.add(new n4.g(iIntValue, strC.length() + iIntValue, 8, new n4.bh(0L, 0L, j93.b4.D(bfVar2).C(), (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65531), null));
            }
            bfVar2.Z(false);
            String string = sb.toString();
            ArrayList arrayList = new ArrayList(arrayListX.size());
            int size = arrayListX.size();
            for (int i100 = 0; i100 < size; i100++) {
                arrayList.add(((n4.g) arrayListX.get(i100)).B(sb.length()));
            }
            lVar = new n4.l(string, arrayList);
            bfVar2.Z(false);
            bfVar2.Z(false);
        }
        if (lVar == null) {
            h9.bf bfVar3 = (h9.bf) mVar;
            bfVar3.CD(-363995179);
            String strB4 = k21.cf.B3(pVar.getText());
            if (!k33.t.K(strB4)) {
                strB4 = null;
            }
            if (strB4 == null) {
                bfVar3.CD(-363995180);
                bfVar3.Z(false);
                lVar = null;
            } else {
                bfVar3.CD(-363995179);
                if (pVar instanceof k09.m) {
                    bfVar3.CD(-1395359558);
                    List list = ((k09.m) pVar).B;
                    int i101 = i24 >> 9;
                    j93.b3 b3Var2 = j93.b4.B;
                    n4.bh bhVar = new n4.bh(j93.b4.B(bfVar3).B.BQ(), 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65534);
                    n4.bh bhVar2 = new n4.bh(j93.b4.B(bfVar3).B.DR(), 0L, j93.b4.D(bfVar3).C(), (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65530);
                    bfVar3.CD(-1304733535);
                    n4.h hVar = new n4.h();
                    bfVar3.CD(-1304732394);
                    int i102 = 0;
                    for (Object obj : list) {
                        i39++;
                        if (i102 < 0) {
                            p52.v.B3();
                            throw null;
                        }
                        k09.q qVar = (k09.q) obj;
                        StringBuilder sb2 = hVar.CF;
                        int length = sb2.length();
                        n4.bh bhVar3 = bhVar2;
                        if (!qVar.C) {
                            bhVar3 = bhVar;
                        }
                        int iS = hVar.S(bhVar3);
                        try {
                            boolean z10 = qVar.C;
                            String strB = qVar.B;
                            if (z10) {
                                strB = k33.b0.B(strB);
                            }
                            hVar.K(strB);
                            hVar.P(iS);
                            if (gVar == null || qVar.D == null) {
                                bfVar3.CD(-1326252460);
                            } else {
                                bfVar3.CD(-596975045);
                                n4.bp bpVar = gq.B;
                                if (((i101 & 112) ^ 48) <= 32 || !bfVar3.L(gVar)) {
                                    z = (i101 & 48) == 32;
                                }
                                hVar.B(new n4.r("tooltip", bpVar, (n4.v) g51.r.C(bfVar3, bfVar3.J(i102) | z, new e36.cv(i102, gVar))), length, sb2.length());
                            }
                            bfVar3.Z(false);
                            i102 = i39;
                        } catch (Throwable th) {
                            hVar.P(iS);
                            throw th;
                        }
                    }
                    bfVar3.Z(false);
                    lVar = hVar.T();
                    bfVar3.Z(false);
                    bfVar3.Z(false);
                } else {
                    bfVar3.CD(-1395358229);
                    bfVar3.Z(false);
                    lVar = new n4.l(strB4);
                }
                bfVar3.Z(false);
            }
            bfVar3.Z(false);
        } else {
            h9.bf bfVar4 = (h9.bf) mVar;
            bfVar4.CD(1096634893);
            bfVar4.Z(false);
        }
        k09.l lVar2 = pVar instanceof k09.l ? (k09.l) pVar : null;
        String str2 = lVar2 != null ? lVar2.B : null;
        String strB5 = null;
        if (lVar == null && (nfVar instanceof nd) && str2 != null) {
            strB5 = k21.cf.B4(str2);
        }
        if (z8) {
            h9.bf bfVar5 = (h9.bf) mVar;
            bfVar5.CD(1096646389);
            strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f1201ae, i, new Object[]{Integer.valueOf(i)}, bfVar5);
            bfVar5.Z(false);
        } else {
            h9.bf bfVar6 = (h9.bf) mVar;
            bfVar6.CD(-363608703);
            bfVar6.Z(false);
            strP = null;
        }
        String strC9 = p52.b2.C9(p52.t.C0(new String[]{strB5, strP}), "\n", null, null, null, 62);
        if (strC9.length() <= 0) {
            strC9 = null;
        }
        if (lVar == null) {
            h9.bf bfVar7 = (h9.bf) mVar;
            bfVar7.CD(1096653796);
            lVar = B6(str2, nfVar, bfVar7);
            bfVar7.Z(false);
        } else {
            h9.bf bfVar8 = (h9.bf) mVar;
            bfVar8.CD(1096653486);
            bfVar8.Z(false);
        }
        return new k21.bv(lVar, strC9);
    }

    public static final hr C5(d09.fw fwVar) {
        List list;
        hf hdVar;
        List list2;
        int iOrdinal = fwVar.B.ordinal();
        hk h9Var = null;
        if (iOrdinal == 0) {
            List list3 = fwVar.J;
            if (list3 != null) {
                if (list3.isEmpty()) {
                    list3 = null;
                }
                if (list3 != null) {
                    h9Var = new hl((String) p52.b2.C1(list3), p52.b2.BT(list3, 1));
                }
            }
            if (h9Var == null) {
                h9Var = new h9(R.string._0_resource_name_obfuscated_res_0x7f142575);
            }
        } else if (iOrdinal != 1) {
            String str = fwVar.D;
            if (str == null) {
                str = fwVar.C;
            }
            h9Var = new hb(str);
        } else {
            if (fwVar.G.ordinal() == 0 && (list2 = fwVar.J) != null) {
                if (list2.isEmpty()) {
                    list2 = null;
                }
                if (list2 != null) {
                    h9Var = new hn((String) p52.b2.C1(list2), p52.b2.BT(list2, 1));
                }
            }
            if (h9Var == null) {
                List list4 = fwVar.J;
                h9Var = null;
                if (list4 != null) {
                    if (list4.isEmpty()) {
                        list4 = null;
                    }
                    if (list4 != null && (list = fwVar.K) != null) {
                        if (list.isEmpty()) {
                            hdVar = hc.CG;
                        } else {
                            hdVar = list.equals(list4) ? hc.CF : new hd(list);
                        }
                        h9Var = new hg(list4, hdVar, fwVar.H.ordinal() == 0);
                    }
                }
                if (h9Var == null) {
                    h9Var = new h9(R.string._0_resource_name_obfuscated_res_0x7f142571);
                }
            }
        }
        if (fwVar.F.ordinal() != 0) {
            return (fwVar.G.ordinal() == 1 && fwVar.B.ordinal() == 1) ? new hm(h9Var) : h9Var;
        }
        return new hp(h9Var);
    }

    public static final String C6(p51.k kVar, h9.m mVar) {
        return g35.f.T(((g35.h) kVar.CG).B, new Object[]{b0.BS(mVar).C(((Number) kVar.CF).longValue())}, mVar);
    }

    public static final b08.d C7(b08.d dVar, l09.dt dtVar) {
        String strD;
        Throwable th = (Throwable) dVar.CG;
        String message = th.getMessage();
        Throwable silentException = th;
        if (message != null && (strD = dtVar.D(message)) != null) {
            if (strD.equals(message)) {
                strD = null;
            }
            if (strD != null) {
                silentException = new SilentException(strD);
                silentException.setStackTrace(th.getStackTrace());
            }
        }
        String str = (String) dVar.CH;
        return new b08.d(silentException, str != null ? dtVar.D(str) : null, dVar.CF, (List) dVar.CJ, (Map) dVar.CK, (List) dVar.CL);
    }

    public static final int C8(j99.g gVar) {
        int iOrdinal = gVar.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 2 ? 3 : 4;
        }
        return 2;
    }

    public static List C9(String str) {
        return p79.x.DQ(p79.x.F2(str, '|', str), new char[]{' '}, 0, 6);
    }

    public static Integer CB(Float f) {
        if (f != null) {
            return Integer.valueOf(p72.c.D(f.floatValue() * 100.0f));
        }
        return null;
    }

    public static final void D(h9.m mVar, int i) {
        h9.ct ctVarB5;
        c05 c05Var;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-182588767);
        g64.f fVar = g64.f.CH;
        int iG5 = g51.d.G5(bfVar, fVar, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            k42.b5 b5Var = (k42.b5) ((g16.b2) bfVar.Q(g17.b.B)).J(k42.b5.class, null);
            if (b5Var == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    c05Var = new c05(i, (byte) 15);
                }
            } else {
                h47.d.V(b5Var, fVar, null, (p69.g) g51.r.C(bfVar, bfVar.N(b5Var) | bfVar.N(fVar), new k05.d(b5Var, (byte) 14)), bfVar, ((iG5 << 3) & 112) | 8);
            }
            ctVarB5.F = c05Var;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            c05Var = new c05(i, (byte) 16);
            ctVarB5.F = c05Var;
        }
    }

    public static final void F(int i, String str, int i24, h9.m mVar, int i39) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1881838969);
        int iBB = g51.d.BB(bfVar, str, i39, g51.d.S(bfVar, i24, i39, g51.d.C(bfVar, i, i39, i39)));
        if (g51.d.JF(bfVar, iBB)) {
            ck.P(g35.f.T(i, new Object[]{C2(i24, k55.b3.CF, bfVar)}, bfVar), null, str, g35.f.T(i, new Object[]{C2(i24, k55.b3.CH, bfVar)}, bfVar), null, null, bfVar, iBB & 896, 50);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h95.b7(i, i24, str, i39);
        }
    }

    public static final void G(final g98.d dVar, final int i, final double d, final g35.h hVar, final p69.b bVar, h9.m mVar, final int i24, final int i39) {
        String strCC;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-188077441);
        int iS = g51.d.S(bfVar, i, i24, g51.d.F(bfVar, dVar, i24, i24));
        if ((i24 & 384) == 0) {
            iS |= bfVar.G(d) ? 256 : 128;
        }
        int iGL = g51.d.GL(bfVar, bVar, i24, i39, g51.d.BT(bfVar, hVar, i24, iS));
        if (g51.d.J8(bfVar, iGL)) {
            if ((i39 & 16) != 0) {
                bVar = null;
            }
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1410a6, new Object[]{j78.cf.C9(ck.BV(d), bfVar)}, bfVar);
            if (hVar == null) {
                bfVar.CD(1917526434);
                strCC = null;
            } else {
                bfVar.CD(1917526435);
                strCC = ck.CC(p52.v.T(strT, g35.f.S(hVar.B, bfVar)), bfVar, 0);
            }
            bfVar.Z(false);
            ck.BL(dVar, g35.f.S(i, bfVar), strT, hVar != null, strCC, null, bVar, bfVar, (iGL & 14) | ((iGL << 6) & 3670016), 32);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: k00.dp
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    f7.G(dVar, i, d, hVar, bVar, (h9.m) obj, iC2, i39);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void H(final k09.dq dqVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        String strC6;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1237168118);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, dqVar, i, i))) {
            k00.ct ctVarBG = BG(dqVar);
            final byte b = 0;
            if (ctVarBG == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: k00.dl
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            k09.dq dqVar2 = dqVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    f7.H(dqVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    f7.H(dqVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                boolean z = ctVarBG == k00.ct.NORMAL;
                String strS = g35.f.S(z ? ctVarBG.CG : ctVarBG.CF, bfVar);
                k09.dr drVar = dqVar.B;
                p51.k kVarBJ = drVar != null ? BJ(drVar) : null;
                if (kVarBJ == null) {
                    bfVar.CD(1361278256);
                    strC6 = null;
                } else {
                    bfVar.CD(1361278257);
                    strC6 = C6(kVarBJ, bfVar);
                }
                bfVar.Z(false);
                List listC0 = p52.t.C0(new String[]{strS, strC6});
                if (z) {
                    bfVar.CD(-787370363);
                    ck.L(listC0, bfVar, 0);
                } else {
                    bfVar.CD(-787369563);
                    ck.BL(g98.d.F.KD, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1410dc, bfVar), ck.CC(listC0, bfVar, 2), true, ck.CC(listC0, bfVar, 0), null, null, bfVar, 3072, 96);
                }
                bfVar.Z(false);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: k00.dl
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    k09.dq dqVar2 = dqVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            f7.H(dqVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            f7.H(dqVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void J(k00.ct ctVar, float f, h9.m mVar, int i) {
        j6.l lVar = j6.c.JX;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1416000920);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(ctVar.ordinal()) ? 4 : 2) | i;
        }
        if (g51.d.J6(bfVar, g51.d.R(bfVar, f, i, i24))) {
            j93.b3 b3Var = j93.b4.B;
            j93.b7 b7Var = j93.b4.D(bfVar).W.B;
            j93.x xVarB = j93.b4.B(bfVar);
            int iOrdinal = ctVar.ordinal();
            p51.k kVar = iOrdinal != 0 ? (iOrdinal == 1 || iOrdinal == 2) ? new p51.k(new k3.b1(xVarB.B.F()), new k3.b1(xVarB.B.CG())) : new p51.k(new k3.b1(xVarB.D6), new k3.b1(xVarB.B.M())) : new p51.k(new k3.b1(xVarB.D9), new k3.b1(xVarB.B.X()));
            long j = ((k3.b1) kVar.CF).B;
            long j30 = ((k3.b1) kVar.CG).B;
            bfVar.CD(727762954);
            p61.c cVar = k00.ct.CN;
            byte b = 0;
            boolean z = true;
            if (!cVar.isEmpty()) {
                p52.d dVar = new p52.d(cVar, b);
                while (dVar.hasNext()) {
                    if (o6.h.D(ck.DC(g35.f.S(((k00.ct) dVar.next()).CF, bfVar), b7Var.S, bfVar) + 4.0f + 0.0f, (f / cVar.B()) + 0.0f) > 0) {
                        z = false;
                        break;
                    }
                }
            }
            bfVar.Z(false);
            byte b44 = 9;
            e4.m mVar2 = new e4.m(6.0f, true, new f62.bs(b44));
            String strS = g35.f.S(ctVar.CF, bfVar);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, ck.CS(sVar, strS), e4.b5.B(mVar2, j6.c.K1, bfVar, 6));
            g51.h.B(bfVar, sVar, e4.dc.B(new e4.m(4.0f, true, new f62.bs(b44)), lVar, bfVar, 6));
            bfVar.CD(-1672066628);
            p52.d dVar2 = new p52.d(cVar, b);
            while (dVar2.hasNext()) {
                k00.ct ctVar2 = (k00.ct) dVar2.next();
                j6.w wVarK = e4.dn.K(new e4.cj(1.0f, true), 8.0f);
                long jP = j;
                if (ctVar2.compareTo(ctVar) > 0) {
                    jP = xVarB.B.P();
                }
                e4.z.B(d5.t.K(wVarK, jP, f3.n.B), bfVar, 0);
            }
            bfVar.Z(false);
            bfVar.Z(true);
            g51.h.B(bfVar, sVar, e4.dc.B(new e4.m(4.0f, true, new f62.bs(b44)), lVar, bfVar, 6));
            bfVar.CD(-1740553729);
            List<k00.ct> listS = cVar;
            if (!z) {
                listS = p52.v.S(ctVar);
            }
            for (k00.ct ctVar3 : listS) {
                String strS2 = g35.f.S(ctVar3.CF, bfVar);
                n4.bs bsVar = ctVar3 == ctVar ? b7Var.S : b7Var.R;
                long jBQ = j30;
                if (ctVar3 != ctVar) {
                    jBQ = xVarB.B.BQ();
                }
                kt.C(strS2, new e4.cj(1.0f, true), jBQ, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
            }
            h0.ct.B5(bfVar, false, true, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d64.cj((byte) 4, f, i, ctVar);
        }
    }

    public static final void K(String str, nf nfVar, c91.c1 c1Var, boolean z, boolean z8, List list, p69.g gVar, p69.b bVar, gz gzVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-454476346);
        int iGT = g51.d.GT(bfVar, bVar, i, g51.d.GQ(bfVar, gVar, i, g51.d.HM(bfVar, list, i, g51.d.CC(bfVar, z8, i, g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, c1Var, i, g51.d.V(bfVar, nfVar, i, g51.d.F(bfVar, str, i, i))))))));
        int i39 = i24 & 256;
        int i100 = 100663296;
        if (i39 != 0) {
            iGT |= i100;
        } else if ((100663296 & i) == 0) {
            i100 = 33554432;
            if (bfVar.J(gzVar != null ? gzVar.ordinal() : -1)) {
                i100 = 67108864;
            }
            iGT |= i100;
        }
        if (g51.d.J7(bfVar, iGT)) {
            if (i39 != 0) {
                gzVar = gz.CG;
            }
            bfVar.CD(2112698779);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (z) {
                bfVar.CD(-270557436);
                d08.c9 c9Var = d08.c9.CG;
                linkedHashMap.put(new k21.bt(c9Var, w.BX(c9Var, bfVar), false, null, false, null, false, false, 2044), px.CJ);
            } else {
                bfVar.CD(202779969);
            }
            bfVar.Z(false);
            d08.c9 c9Var2 = d08.c9.CF;
            if (z8) {
                bfVar.CD(-270550059);
                linkedHashMap.put(new k21.bt(c9Var2, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1426a4, bfVar), false, null, false, null, true, false, 1852), px.CG);
            } else {
                bfVar.CD(203055745);
            }
            bfVar.Z(false);
            linkedHashMap.put(new k21.bt(c9Var2, w.BX(c9Var2, bfVar), true, null, false, null, false, false, 2040), px.CF);
            linkedHashMap.put(new k21.bt(null, w.BX(null, bfVar), false, null, false, null, false, false, 2044), null);
            Map mapB5 = p52.bl.B5(linkedHashMap);
            bfVar.Z(false);
            boolean zC5 = fq.C5(false, bfVar, 1);
            n4.l lVarB6 = B6(null, nfVar, bfVar);
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new k09.k((String) it.next(), false, true, false));
            }
            j78.bx.Q(str, lVarB6, nfVar, null, arrayList, c1Var, false, p52.b2.DT(mapB5.keySet()), false, (p69.g) g51.r.C(bfVar, g51.r.D(iGT, 1048576) | bfVar.N(mapB5), new j96.bf(gVar, mapB5, (byte) 20)), bVar, zC5, false, gzVar, null, null, null, false, null, null, null, null, false, null, bfVar, ((iGT << 3) & 896) | 1575936 | ((iGT << 9) & 458752), ((iGT >> 21) & 14) | 24576 | ((iGT >> 15) & 7168), 0, 16748800);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.dh(str, nfVar, c1Var, z, z8, list, gVar, bVar, gzVar, i, i24);
        }
    }

    public static final k73.bl L(g30.h hVar) {
        return new k73.bl(new fk(hVar));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:24:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    public static final void M(fh fhVar, fl flVar, h43.bv bvVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(41182922);
        int iHB = g51.d.HB(bfVar, bvVar, i, g51.d.H7(bfVar, flVar, i, g51.d.H4(bfVar, fhVar, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            int i24 = iHB & 14;
            if (i24 != 4) {
                z = false;
                if ((iHB & 8) != 0 && bfVar.N(fhVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            int i39 = 2;
            Class cls = null;
            int i100 = 0;
            p69.j jVar = (p69.j) ((p70.m) g51.r.C(bfVar, z, new j29.bf(i39, fhVar, cls, "", "6c173f7de6d2", i100, (byte) 19)));
            if (i24 != 4) {
                z8 = false;
                if ((iHB & 8) != 0 && bfVar.N(fhVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            p69.j jVar2 = (p69.j) ((p70.m) g51.r.C(bfVar, z8, new j29.bf(i39, fhVar, cls, "", "09079c959ff3", i100, (byte) 20)));
            if (i24 != 4) {
                z10 = false;
                if ((iHB & 8) != 0 && bfVar.N(fhVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            p69.l lVarB = flVar.B(jVar, jVar2, (p69.j) ((p70.m) g51.r.C(bfVar, z10, new j29.bf(i39, fhVar, cls, "", "00bd193ae41a", i100, (byte) 21))), bfVar, (iHB << 6) & 7168);
            if (fhVar.B8() != null) {
                z11 = ((Boolean) fhVar.BB.getValue()).booleanValue();
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            boolean zM = bfVar.M(z11);
            if (i24 != 4) {
                z12 = false;
                if ((iHB & 8) != 0 && bfVar.N(fhVar)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            byte b = 1;
            p69.j jVar3 = (p69.j) g51.r.C(bfVar, bfVar.L(lVarB) | z12 | zM, new j78.fb(z11, fhVar, lVarB, b));
            int i101 = fh.C9;
            int i102 = i24 | 8;
            h9.j.P(fhVar, boolValueOf, jVar3, bfVar);
            if (i24 != 4) {
                z13 = false;
                if ((iHB & 8) != 0 && bfVar.N(fhVar)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            byte b44 = 2;
            h47.d.Q(fhVar, null, (p69.g) g51.r.C(bfVar, z13, new jk(fhVar, b)), bfVar, i102, 2);
            p69.b bVarBF = k67.bc_.BF(bfVar);
            if (i24 != 4) {
                z14 = false;
                if ((iHB & 8) != 0 && bfVar.N(fhVar)) {
                    z14 = true;
                }
            } else {
                z14 = true;
            }
            h9.j.J(fhVar, (p69.g) g51.r.C(bfVar, bfVar.L(bVarBF) | z14, new j82.d7(fhVar, bVarBF, b44)), bfVar);
            bvVar.B(bfVar, (iHB >> 6) & 14);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new gm(fhVar, flVar, bvVar, i, (byte) 12);
        }
    }

    public static final void N(j6.w wVar, c68.b1 b1Var, d57.b3 b3Var, g64.z zVar, h9.m mVar, int i) {
        c68.b1 b1Var2;
        d57.b3 b3Var2;
        g64.z zVar2;
        c68.b1 b1Var3;
        d57.b3 b3Var3;
        g64.z zVar3;
        int i24;
        boolean zH;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1142387995);
        int iHG = g51.d.HG(bfVar, zVar, i, 14, g51.d.HC(bfVar, b3Var, i, 14, g51.d.H8(bfVar, b1Var, i, 14, g51.d.P(bfVar, wVar, i, 14, i))));
        if (g51.d.JC(bfVar, iHG)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b1Var3 = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                b3Var3 = (d57.b3) g17.b.C(d57.b3.class, bfVar);
                zVar3 = (g64.z) g17.b.C(g64.z.class, bfVar);
                i24 = iHG & (-8177);
            } else {
                bfVar.C4();
                i24 = iHG & (-8177);
                b1Var3 = b1Var;
                b3Var3 = b3Var;
                zVar3 = zVar;
            }
            bfVar.B0();
            h9.b0 b0Var = m4.bf.C;
            Context context = (Context) bfVar.Q(b0Var);
            ((d57.b3) g17.b.C(d57.b3.class, bfVar)).getClass();
            g64.w wVar2 = (g64.w) g17.b.C(g64.w.class, bfVar);
            c68.b1 b1Var4 = (c68.b1) g17.b.C(c68.b1.class, bfVar);
            b7.x xVarBK = k26.b4.BK(new c1.p(), (p69.g) g51.r.C(bfVar, bfVar.N(b1Var4) | bfVar.N(wVar2), new h6((Object) b1Var4, (Object) wVar2, (byte) 27)), bfVar, 0);
            p69.b bVar = (p69.b) g51.r.C(bfVar, bfVar.N(wVar2) | bfVar.N(xVarBK) | bfVar.N(context) | bfVar.L("com.anthropic.claude"), new k17.p(wVar2, xVarBK, context, (byte) 29));
            b3Var3.getClass();
            bfVar.CD(-439728410);
            bfVar.Z(false);
            p69.b bVar2 = null;
            if (bVar == null) {
                bVar = null;
            }
            Context context2 = (Context) bfVar.Q(b0Var);
            ((d57.b3) g17.b.C(d57.b3.class, bfVar)).getClass();
            boolean zL = bfVar.L("com.anthropic.claude");
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                try {
                    zH = p70.q.H(Build.VERSION.SDK_INT >= 30 ? context2.getPackageManager().getInstallSourceInfo("com.anthropic.claude").getInstallingPackageName() : context2.getPackageManager().getInstallerPackageName("com.anthropic.claude"), "com.android.vending");
                } catch (Exception unused) {
                    zH = false;
                }
                objBV = Boolean.valueOf(zH);
                bfVar.CQ(objBV);
            }
            boolean zBooleanValue = ((Boolean) objBV).booleanValue();
            g45.b8.C(bfVar, 6);
            boolean z = false;
            l01.b.D((p69.g) g51.r.C(bfVar, bfVar.N(b1Var3) | bfVar.M(zBooleanValue) | bfVar.N(zVar3) | bfVar.L(bVar), new j25.ck(b1Var3, zBooleanValue, zVar3, bVar)), bfVar, 0);
            String str = (String) h9.j.V(((g64.w) zVar3).W, bfVar, 0, 3).getValue();
            if (bVar == null) {
                bfVar.CD(-438925324);
            } else {
                bfVar.CD(-438925323);
                bVar2 = (p69.b) g51.r.C(bfVar, bfVar.N(b1Var3) | bfVar.L(bVar), new vs(b1Var3, bVar, (byte) 11));
                z = false;
            }
            bfVar.Z(z);
            P((i24 << 6) & 896, bfVar, wVar, str, bVar2);
            b1Var2 = b1Var3;
            b3Var2 = b3Var3;
            zVar2 = zVar3;
        } else {
            bfVar.C4();
            b1Var2 = b1Var;
            b3Var2 = b3Var;
            zVar2 = zVar;
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new xx((Object) wVar, (Object) b1Var2, (Object) b3Var2, (Object) zVar2, i, (byte) 27);
        }
    }

    public static final void P(int i, h9.m mVar, j6.w wVar, String str, p69.b bVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-146227793);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))) {
            j93.b3 b3Var = j93.b4.B;
            k0.B(e4.dn.F(wVar, 1.0f), null, j93.b4.B(bfVar).D3, 0L, 0.0f, null, i9.k.G(873103370, new d72.f1(str, bVar, (byte) 18), bfVar), bfVar, 12582912, 122);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k47.n(str, bVar, wVar, i, (byte) 1);
        }
    }

    public static final void Q(String str, boolean z, p69.g gVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-743630219);
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, gVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141cf9, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141cfa, bfVar);
            boolean zBooleanValue = ((Boolean) ((p69.b) bfVar.Q(g87.l.B)).invoke()).booleanValue();
            f6.J(((iC5 >> 3) & 896) | 3072, bfVar, i9.k.G(-962075121, new t3((Object) str, (Object) strS, z, (Object) gVar, (byte) 22), bfVar), wVar, strS2, zBooleanValue);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b85((byte) 5, i, (Object) str, (Object) wVar, (p51.d) gVar, z);
        }
    }

    public static final void R(final k09.dq dqVar, final c70 c70Var, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        Double d;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1302250246);
        if (g51.d.J6(bfVar, g51.d.G7(bfVar, c70Var, i, g51.d.F(bfVar, dqVar, i, i)))) {
            k09.f4 f4Var = dqVar.F;
            if (f4Var == null || (d = f4Var.B) == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: k00.dq
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        c70 c70Var2 = c70Var;
                        k09.dq dqVar2 = dqVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                f7.R(dqVar2, c70Var2, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                f7.R(dqVar2, c70Var2, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                double dDoubleValue = d.doubleValue();
                g35.h hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14112f);
                k09.f4 f4Var2 = dqVar.F;
                Double d42 = f4Var2 != null ? f4Var2.D : null;
                if (d42 == null || d.doubleValue() >= d42.doubleValue() / 10.0d) {
                    hVar = null;
                }
                G(g98.d.F.DD, R.string._0_resource_name_obfuscated_res_0x7f14113a, dDoubleValue, hVar, new gf((Object) c70Var, (Object) k00.dh.STORAGE, (byte) 27), bfVar, 0, 0);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: k00.dq
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    c70 c70Var2 = c70Var;
                    k09.dq dqVar2 = dqVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            f7.R(dqVar2, c70Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            f7.R(dqVar2, c70Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void S(int i, h9.m mVar, j6.w wVar, String str, p69.g gVar) {
        h9.bf bfVar;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(-1389969629);
        int iBN = g51.d.BN(bfVar2, wVar, i, 0, g51.d.G7(bfVar2, gVar, i, g51.d.F(bfVar2, str, i, i)));
        if (g51.d.JF(bfVar2, iBN)) {
            Object objBV = bfVar2.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar2.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            j73.bg bgVar = (j73.bg) g17.b.C(j73.bg.class, bfVar2);
            j73.b9 b9Var = (j73.b9) g17.b.C(j73.b9.class, bfVar2);
            j73.bf bfVar3 = (j73.bf) g17.b.C(j73.bf.class, bfVar2);
            List list = (List) b9Var.N.getValue();
            Object objBV2 = bfVar2.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(b9Var.F(((j73.f) bgVar).C()));
                bfVar2.CQ(objBV2);
            }
            h9.c6 c6Var2 = (h9.c6) objBV2;
            h9.j.L(bfVar2, p51.b2.B, (p69.j) g51.r.C(bfVar2, bfVar2.N(bgVar), new n(bgVar, c6Var2, (byte) 1)));
            bfVar = bfVar2;
            h03.c1.J(((i12.bm) c6Var2.getValue()).C, "", ((Boolean) c6Var.getValue()).booleanValue(), (p69.g) g51.r.C(bfVar2, false, new gk(c6Var, (byte) 14)), str, wVar, true, null, false, null, null, 320.0f, null, new gn((Object) list, (Object) bgVar, (Object) bfVar3, (Object) b9Var, gVar, (Object) c6Var2, (Object) c6Var, (byte) 26), bfVar, ((iBN << 12) & 57344) | 1575984 | ((iBN << 9) & 458752), 0, 6016);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d5.b6(str, gVar, wVar, i, (byte) 2);
        }
    }

    public static final void T(final k09.dr drVar, final int i, final q02.b1 b1Var, final p80.n nVar, h9.m mVar, final int i24) {
        h9.ct ctVarB5;
        p69.j jVar;
        String strT;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1927775395);
        if (g51.d.JC(bfVar, g51.d.GF(bfVar, nVar, i24, g51.d.GB(bfVar, b1Var, i24, g51.d.S(bfVar, i, i24, g51.d.F(bfVar, drVar, i24, i24)))))) {
            Integer num = drVar.M;
            String strBQ = BQ(i, bfVar);
            if (num == null) {
                bfVar.CD(1946102236);
                ck.P(strBQ, null, null, null, null, null, bfVar, 0, 62);
                h04.d.F(Float.valueOf(i / 100.0f), null, 0, 0, 0L, 0L, bfVar, 48, 124);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: k00.dm
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i24;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).intValue();
                                int iC2 = h9.j.C2(i39 | 1);
                                f7.T(drVar, i, b1Var, nVar, (h9.m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).intValue();
                                int iC3 = h9.j.C2(i39 | 1);
                                f7.T(drVar, i, b1Var, nVar, (h9.m) obj, iC3);
                                break;
                            default:
                                ((Integer) obj2).intValue();
                                int iC4 = h9.j.C2(i39 | 1);
                                f7.T(drVar, i, b1Var, nVar, (h9.m) obj, iC4);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(1946203141);
                bfVar.Z(false);
                k55.j jVarBV = j78.k.BV(bfVar, 0, 1);
                boolean z = drVar.N == k09.f0.CH;
                p80.m mVar2 = p80.m.MINUTES;
                if (nVar == null) {
                    bfVar.CD(1946542807);
                    bfVar.Z(false);
                    strT = null;
                } else {
                    bfVar.CD(1946542808);
                    p80.n nVar2 = p80.n.CH;
                    p80.h hVar = p80.j.CG;
                    p80.n nVarC = p80.h.C(((nVar.J(p80.l.W(num.intValue(), mVar2)).CF + 150) / 300) * 300, 0L);
                    int i39 = R.string._0_resource_name_obfuscated_res_0x7f1410a2;
                    if (z) {
                        i39 = R.string._0_resource_name_obfuscated_res_0x7f1410a3;
                    }
                    strT = g35.f.T(i39, new Object[]{strBQ, V(jVarBV, nVar, nVarC)}, bfVar);
                    bfVar.Z(false);
                }
                if (strT != null) {
                    strBQ = strT;
                }
                if (b1Var == null || nVar == null) {
                    bfVar.CD(1946888334);
                    F(R.string._0_resource_name_obfuscated_res_0x7f14109b, strBQ, num.intValue(), bfVar, 0);
                    h04.d.F(Float.valueOf(i / 100.0f), null, 0, 0, 0L, 0L, bfVar, 48, 124);
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 1;
                    jVar = new p69.j() { // from class: k00.dm
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i310 = i24;
                            switch (b410) {
                                case 0:
                                    ((Integer) obj2).intValue();
                                    int iC2 = h9.j.C2(i310 | 1);
                                    f7.T(drVar, i, b1Var, nVar, (h9.m) obj, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj2).intValue();
                                    int iC3 = h9.j.C2(i310 | 1);
                                    f7.T(drVar, i, b1Var, nVar, (h9.m) obj, iC3);
                                    break;
                                default:
                                    ((Integer) obj2).intValue();
                                    int iC4 = h9.j.C2(i310 | 1);
                                    f7.T(drVar, i, b1Var, nVar, (h9.m) obj, iC4);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    bfVar.CD(1947033445);
                    bfVar.Z(false);
                    q02.b3 b3VarF = jVarBV.F();
                    q02.s sVarB = kb.BD(nVar, b3VarF).B();
                    p80.n nVarBB = kb.BB(new q02.z(sVarB, b1Var), b3VarF);
                    if (nVarBB.compareTo(nVar) <= 0) {
                        nVarBB = null;
                    }
                    if (nVarBB == null) {
                        q02.m.Companion.getClass();
                        nVarBB = kb.BB(new q02.z(q02.t.D(sVarB, 1L, q02.m.B), b1Var), b3VarF);
                    }
                    int iCeil = (int) Math.ceil(p80.j.B5(nVarBB.F(nVar), mVar2));
                    boolean z8 = num.intValue() < iCeil;
                    int i100 = R.string._0_resource_name_obfuscated_res_0x7f1410a1;
                    if (z8) {
                        i100 = R.string._0_resource_name_obfuscated_res_0x7f14109f;
                    }
                    F(i100, strBQ, Math.abs(num.intValue() - iCeil), bfVar, 0);
                    e4.b6 b6VarB = e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0);
                    j6.s sVar = j6.s.CF;
                    g51.h.B(bfVar, sVar, b6VarB);
                    g51.h.B(bfVar, sVar, e4.dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
                    float fIntValue = num.intValue() / iCeil;
                    int i101 = z8 ? 2 : 1;
                    e4.dh dhVar = e4.dh.B;
                    h04.d.F(Float.valueOf(fIntValue), dhVar.C(sVar, 1.0f, true), i101, 0, 0L, 0L, bfVar, 48, 112);
                    j6.w wVarZ = e4.dn.Z(e4.q.BB(sVar, 2.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f, 20.0f);
                    j93.b3 b3Var = j93.b4.B;
                    e4.z.B(d5.t.K(wVarZ, j93.b4.B(bfVar).B.DR(), f3.n.B), bfVar, 0);
                    bfVar.Z(true);
                    g51.h.B(bfVar, e4.dn.H(sVar, 1.0f), e4.dc.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.JX, bfVar, 6));
                    j93.b7 b7Var = j93.b4.D(bfVar).W.B;
                    String strV = V(jVarBV, nVar, nVar.J(p80.l.W(iCeil, mVar2)));
                    kt.C(V(jVarBV, nVar, nVar), n1.x.B(dhVar.C(sVar, 1.0f, true), (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19))), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, b7Var.R, bfVar, 0, 0, 131064);
                    kt.C(strV, ck.CS(dhVar.C(sVar, 1.0f, true), g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f14109c, new Object[]{strV}, bfVar)), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, new o5.m(6), 0L, 0, false, 0, 0, null, b7Var.S, bfVar, 0, 0, 130040);
                    bfVar.Z(true);
                    bfVar.Z(true);
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 2;
            jVar = new p69.j() { // from class: k00.dm
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i310 = i24;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).intValue();
                            int iC2 = h9.j.C2(i310 | 1);
                            f7.T(drVar, i, b1Var, nVar, (h9.m) obj, iC2);
                            break;
                        case 1:
                            ((Integer) obj2).intValue();
                            int iC3 = h9.j.C2(i310 | 1);
                            f7.T(drVar, i, b1Var, nVar, (h9.m) obj, iC3);
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            int iC4 = h9.j.C2(i310 | 1);
                            f7.T(drVar, i, b1Var, nVar, (h9.m) obj, iC4);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final String V(k55.j jVar, p80.n nVar, p80.n nVar2) {
        int i = 2;
        if (nVar != null) {
            q02.b3 b3VarF = jVar.F();
            if (kb.BD(nVar, b3VarF).B().equals(kb.BD(nVar2, b3VarF).B())) {
                i = 1;
            }
        }
        return jVar.B(nVar2, i);
    }

    public static final void W(int i, int i24, h9.m mVar, j6.w wVar, String str) {
        h9.bf bfVar;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(1077706428);
        j6.w wVar2 = wVar;
        int iB5 = g51.d.B5(bfVar2, wVar2, i, i24, g51.d.F(bfVar2, str, i, i));
        if (g51.d.J6(bfVar2, iB5)) {
            if ((i24 & 2) != 0) {
                wVar2 = j6.s.CF;
            }
            bfVar = bfVar2;
            k63.d0.F(wVar2, null, null, null, null, false, null, false, false, null, false, null, null, false, i9.k.G(943431129, new k9(str, (byte) 20), bfVar2), bfVar, (iB5 >> 3) & 14, 24576, 16382);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        j6.w wVar3 = wVar2;
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg3(str, wVar3, i, i24, (byte) 3);
        }
    }

    public static final void X(k76.g gVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-341887178);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, gVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            g6 g6VarC4 = f93.h.C4(null, null, null, false, null, false, null, null, null, null, null, bVar, bfVar, 0, (iG7 << 3) & 896, 4095);
            String str = gVar.D;
            g1 g1Var = g1.B;
            h14.dv.B(g6VarC4, str, null, g1.B0(bfVar), false, null, null, 0, null, null, null, null, null, null, null, null, false, false, false, false, 0.0f, i9.k.G(-1124538824, new f31.bw((Object) gVar, (byte) 22), bfVar), bfVar, 8, 0, 48, 2097140);
            bfVar = bfVar;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.c(gVar, bVar, i, (byte) 29);
        }
    }

    public static final void Z(k76.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-121587461);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, gVar, i, i))) {
            g51.h.B(bfVar, e4.q.BB(e4.dn.H(j6.s.CF, 1.0f), 0.0f, h12.c.H, 0.0f, 16.0f, 5), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            h12.r.C(384, 3, bfVar, i9.k.G(-658785261, new k58.dz(gVar, (byte) 7), bfVar), null, false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j86.b9(gVar, i, (byte) 12);
        }
    }
}
