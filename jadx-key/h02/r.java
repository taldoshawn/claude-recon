package h02;

import android.content.Context;
import b05.cc;
import com.anthropic.claude.api.errors.ClaudeApiError$CloudflareChallengeError;
import com.anthropic.claude.api.errors.ClaudeApiError$CloudflareWaitingRoomError;
import com.anthropic.claude.api.errors.ClaudeApiError$UnknownPermissionError;
import com.anthropic.claude.core.telemetry.ClaudeRegionUnavailableException;
import com.bumptech.glide.GeneratedAppGlideModule;
import com.google.android.play.core.integrity.IntegrityServiceException;
import com.google.android.play.core.integrity.StandardIntegrityException;
import d00.bx;
import d00.bz;
import d00.c3;
import d00.c4;
import d37.g7;
import d5.dl;
import d54.bc7;
import d54.fz;
import d54.ss;
import d54.v7;
import d72.lg;
import e4.cz;
import e4.d3;
import e4.dn;
import f19.jg;
import f19.kt;
import f33.qd;
import f36.mw;
import f4.cd;
import g86.ds;
import h0.jh;
import h01.bv;
import h07.ch;
import h14.dv;
import h14.g6;
import h14.h9;
import h14.j3;
import h19.d2;
import h48.dd;
import h48.fq;
import h48.fr;
import h48.fv;
import h50.c7;
import h75.bt;
import h75.fc;
import h75.g0;
import h75.jr;
import h75.js;
import h75.k9;
import h75.m3;
import h85.d6;
import h85.d7;
import h88.cr;
import h88.d8;
import h9.c5;
import h9.c6;
import h9.cj;
import h9.ct;
import h9.dq;
import h93.ck;
import i36.dw;
import j77.fg;
import j93.d9;
import java.io.File;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.time.format.DecimalStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import k3.c1;
import k56.c8;
import k56.h5;
import k56.h7;
import k56.hz;
import k56.jf;
import k56.l7;
import m3.cf;
import m4.cm;
import m4.dm;
import m4.dt;
import n4.bs;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;
    public static volatile i9.d G;
    public static volatile i9.d H;
    public static volatile i9.d J;
    public static volatile i9.d K;
    public static volatile i9.d L;

    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0206  */
    public static final void B(final g3.w wVar, final String str, final j6.w wVar2, final boolean z, final boolean z8, final String str2, final long j, final g3.d dVar, final cd cdVar, final g3.f fVar, final g3.s sVar, final Integer num, final cz czVar, h9.m mVar, final int i, final int i24, final int i39) {
        boolean z10;
        final long jD1;
        final long jD2;
        boolean z11;
        int i100;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1895857884);
        int iG3 = g51.d.G3(bfVar, fVar, i, i39, g51.d.FM(bfVar, cdVar, i, i39, g51.d.F4(bfVar, dVar, i, i39, g51.d.DG(bfVar, j, i, i39, g51.d.D5(bfVar, str2, i, i39, g51.d.CP(bfVar, z8, i, i39, g51.d.C6(bfVar, z, i, i39, g51.d.BN(bfVar, wVar2, i, i39, g51.d.V(bfVar, str, i, g51.d.F(bfVar, wVar, i, i))))))))));
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = (bfVar.L(sVar) ? 4 : 2) | i24;
        }
        int i102 = i39 & 2048;
        if (i102 != 0) {
            i101 |= 48;
        } else if ((i24 & 48) == 0) {
            i101 |= bfVar.L(num) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            if ((i39 & 4096) == 0) {
                i100 = bfVar.L(czVar) ? 256 : 128;
            }
            i101 |= i100;
        }
        if ((306783379 & iG3) == 306783378) {
            z10 = (i101 & 147) != 146;
        }
        if (bfVar.C1(z10, iG3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i39 & 8) != 0) {
                    z = true;
                }
                if ((i39 & 16) != 0) {
                    z8 = false;
                }
                if ((i39 & 32) != 0) {
                    str2 = null;
                }
                if ((i39 & 64) != 0) {
                    j93.b3 b3Var = j93.b4.B;
                    j = j93.b4.B(bfVar).B.BK();
                    iG3 &= -3670017;
                }
                if ((i39 & 128) != 0) {
                    dVar = null;
                }
                if ((i39 & 256) != 0) {
                    cdVar = cd.J;
                }
                if ((i39 & 512) != 0) {
                    fVar = null;
                }
                if (i102 != 0) {
                    num = null;
                }
                if ((i39 & 4096) != 0) {
                    czVar = new d3(12.0f, 8.0f, 12.0f, 8.0f);
                    i101 &= -897;
                }
            } else {
                bfVar.C4();
                if ((i39 & 64) != 0) {
                    iG3 &= -3670017;
                }
                if ((i39 & 4096) != 0) {
                    i101 &= -897;
                }
            }
            bfVar.B0();
            j93.b3 b3Var2 = j93.b4.B;
            final bs bsVar = j93.b4.D(bfVar).W.B.N;
            if (z) {
                bfVar.CD(-853269745);
                jD1 = j93.b4.B(bfVar).B.DR();
            } else {
                bfVar.CD(-853268592);
                jD1 = j93.b4.B(bfVar).B.D1();
            }
            bfVar.Z(false);
            if (z) {
                bfVar.CD(-681468603);
                p51.f fVar2 = j93.bm.B;
                bfVar.CD(-853265301);
                jD2 = j93.b4.B(bfVar).Z;
                bfVar.Z(false);
            } else {
                bfVar.CD(-853264272);
                jD2 = j93.b4.B(bfVar).B.D1();
            }
            bfVar.Z(false);
            j93.bh.B2(bfVar);
            j93.b4.B.getClass();
            final f3.l lVar = j93.b3.J;
            bfVar.CD(-681200241);
            bfVar.Z(false);
            bfVar.CD(-853255758);
            final long j30 = j93.b4.B(bfVar).DJ;
            bfVar.Z(false);
            final g3.q qVar = sVar instanceof g3.q ? (g3.q) sVar : null;
            int i103 = qVar != null ? qVar.C : 1;
            final o6.h hVarB4 = g04.b.B4(num, qVar == null, i103, bsVar, e4.q.C(0.0f, 0.0f, 3), bfVar, ((i101 >> 3) & 14) | 221184);
            int iIntValue = Integer.MAX_VALUE;
            if (qVar != null) {
                Integer numValueOf = Integer.valueOf(qVar.D);
                if (hVarB4 != null) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
            }
            final int iMin = Math.min(iIntValue, 300);
            final dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            d2.B(cdVar, sVar);
            int i104 = iG3 & 14;
            bfVar.CD(-449660711);
            bfVar.CD(160989060);
            bfVar.Z(false);
            bfVar.Z(false);
            if (num != null) {
                z11 = wVar.G().CH.length() == 0;
            }
            boolean z12 = qVar != null;
            boolean z13 = fVar != null;
            final int i105 = i103;
            final long j60 = j;
            final boolean z14 = z;
            final boolean z15 = z8;
            final cd cdVar2 = cdVar;
            final g3.f fVar3 = fVar;
            final cz czVar2 = czVar;
            final String str3 = str2;
            final Integer num2 = num;
            final k3.b1 b1Var = null;
            i9.d dVarG = i9.k.G(821123193, new p69.l() { // from class: h19.b8
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    g3.d dVar2 = (g3.d) obj;
                    j6.w wVar3 = (j6.w) obj2;
                    h9.m mVar2 = (h9.m) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    int iV = g51.d.V(mVar2, wVar3, iIntValue2, g51.d.F(mVar2, dVar2, iIntValue2, iIntValue2));
                    if (g51.d.JF(mVar2, iV)) {
                        n4.bs bsVar2 = bsVar;
                        long j68 = jD1;
                        n4.bs bsVarJ = n4.bs.J(bsVar2, j68, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                        g3.q qVar2 = qVar;
                        g3.s qVar3 = qVar2 != null ? new g3.q(i105, iMin) : sVar;
                        k3.c3 c3Var = new k3.c3(j68);
                        e4.cz czVar3 = czVar2;
                        o6.h hVar = hVarB4;
                        g3.w wVar4 = wVar;
                        bb bbVar = new bb(czVar3, hVar, wVar4, str3, bsVar2, jD2, num2, qVar2);
                        k3.b1 b1Var2 = b1Var;
                        long j90 = b1Var2 != null ? b1Var2.B : j60;
                        k3.c1 c1Var = lVar;
                        bm.B(wVar4, p.CH, str, d5.t.M(d5.t.K(wVar3, j90, c1Var), 0.0f, j30, c1Var), z14, z15, dVar2, bsVarJ, cdVar2, fVar3, qVar3, null, null, c3Var, null, bbVar, dlVarB0, false, null, mVar2, ((iV << 18) & 3670016) | 48, 0, 415744);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar);
            int i106 = iG3 >> 6;
            h19.cd.B(wVar, z14, z15, dVar, dlVarB0, wVar2, z11, z12, 0, z13, false, dVarG, bfVar, (i106 & 896) | (i106 & 112) | i104 | ((iG3 << 9) & 458752), 48, 1280);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h19.b9
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    h02.r.B(wVar, str, wVar2, z, z8, str2, j, dVar, cdVar, fVar, sVar, num, czVar, (h9.m) obj, iC2, iC3, i39);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final int B0(d27.d dVar) {
        if (!(dVar instanceof d27.c) || X(dVar) != 2) {
            return 0;
        }
        int iOrdinal = g59.r.H(((d27.c) dVar).B).ordinal();
        if (iOrdinal == 0) {
            return 2;
        }
        if (iOrdinal == 1) {
            return 3;
        }
        if (iOrdinal == 2) {
            return 4;
        }
        if (iOrdinal == 3) {
            return 5;
        }
        if (iOrdinal != 4) {
            return iOrdinal != 5 ? 8 : 7;
        }
        return 6;
    }

    public static final boolean B1(i42.b1 b1Var) {
        return ((List) b1Var.K).size() >= 64;
    }

    public static final String B2(d27.d dVar) {
        com.anthropic.claude.api.errors.b bVar;
        String strD;
        d27.b bVar2 = dVar instanceof d27.b ? (d27.b) dVar : null;
        if (bVar2 != null && (bVar = bVar2.CG) != null && (strD = bVar.D()) != null) {
            return strD;
        }
        d27.c cVar = dVar instanceof d27.c ? (d27.c) dVar : null;
        Throwable th = cVar != null ? cVar.B : null;
        ClaudeRegionUnavailableException claudeRegionUnavailableException = th instanceof ClaudeRegionUnavailableException ? (ClaudeRegionUnavailableException) th : null;
        if (claudeRegionUnavailableException != null) {
            return c72.b.G(claudeRegionUnavailableException);
        }
        return null;
    }

    public static final String B3(k42.t tVar) {
        com.anthropic.claude.api.errors.b bVar;
        k42.c cVar = tVar instanceof k42.c ? (k42.c) tVar : null;
        if (cVar == null || (bVar = cVar.JX) == null) {
            return null;
        }
        return bVar.D();
    }

    public static final String B4(d27.d dVar) {
        com.anthropic.claude.api.errors.b bVar;
        d27.b bVar2 = dVar instanceof d27.b ? (d27.b) dVar : null;
        if (bVar2 == null || (bVar = bVar2.CG) == null) {
            return null;
        }
        return bVar.B1();
    }

    public static final boolean B5(String str) {
        String strF2 = p79.x.F2(str, '.', str);
        return strF2.equals("start") || strF2.equals("abnormal");
    }

    public static final boolean B6(h46.bd bdVar) {
        if (bdVar == null) {
            o80.k.X();
            return false;
        }
        if (bdVar instanceof h46.b8) {
            return ((h46.b8) bdVar).B.D;
        }
        if (bdVar instanceof h46.bb) {
            return ((h46.bb) bdVar).B.F;
        }
        return false;
    }

    public static boolean B7(String str) {
        if (str.equals("google.com")) {
            return true;
        }
        List<String> list = cr.JZ;
        if (list == null || !list.isEmpty()) {
            for (String str2 : list) {
                if (str.equals(str2)) {
                    return true;
                }
                if (p79.b5.BW(str, "." + str2, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final HashSet B8(List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = ((e81.bj) it.next()).D;
            ArrayList arrayList = new ArrayList(p52.b3.B5(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((e81.bf) it2.next()).getKey());
            }
            p52.b7.BB(hashSet, arrayList);
        }
        return hashSet;
    }

    public static final List B9(p69.b bVar, p69.b bVar2, h9.bf bfVar) {
        h03.bg bgVar;
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141848, bfVar);
        g98.c cVar = g98.d.F;
        h03.bg bgVar2 = new h03.bg(strS, cVar.B1, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, bVar, 4194300);
        if (bVar2 == null) {
            bfVar.CD(-1819498580);
            bfVar.Z(false);
            bgVar = null;
        } else {
            bfVar.CD(-1819498579);
            bgVar = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14103e, bfVar), cVar.GF, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, bVar2, 4194300);
            bfVar.Z(false);
        }
        return p52.t.C0(new h03.bg[]{bgVar2, bgVar});
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    public static final List BB(h9.bf bfVar) {
        bfVar.CD(-777386530);
        h5 h5Var = (h5) bfVar.Q(h7.F);
        p69.b bVar = (p69.b) bfVar.Q(jf.B);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            if (h5Var != null) {
                p51.k kVar = h5Var.N;
                objBV = null;
                if (kVar != null) {
                    if (p80.j.J(((p80.t) kVar.CG).B(), h7.D) >= 0) {
                        kVar = null;
                    }
                    if (kVar != null) {
                        objBV = (hz) kVar.CF;
                    }
                }
                if (objBV == null || !((Boolean) bVar.invoke()).booleanValue()) {
                    objBV = null;
                }
            } else {
                objBV = null;
            }
            bfVar.CQ(objBV);
        }
        hz hzVar = (hz) objBV;
        if (hzVar == null) {
            bfVar.Z(false);
            return p52.b9.CF;
        }
        List listBS = BS(hzVar, bfVar);
        bfVar.Z(false);
        return listBS;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00cf  */
    public static final d6 BC(final v7 v7Var, final d8 d8Var, final List list, final d7 d7Var, final h85.bg bgVar, final h84.l lVar) {
        Object next;
        Float f;
        float fFloatValue;
        float fFloatValue2;
        final q14.b4 b4Var = d8Var.C;
        final boolean z = bgVar.F;
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            q14.f fVarBT = bv.BT((q14.n) b4Var.get("contentPadding"));
            Float fC2 = bv.C2(fVarBT != null ? (q14.n) p52.b2.C4(fVarBT, i) : null);
            if (fC2 == null) {
                fFloatValue2 = 0.0f;
            } else {
                fFloatValue2 = fC2.floatValue();
                if (fFloatValue2 < 0.0f) {
                    fFloatValue2 = 0.0f;
                }
            }
            arrayList.add(Float.valueOf(fFloatValue2));
        }
        float fFloatValue3 = ((Number) arrayList.get(0)).floatValue();
        final float fFloatValue4 = ((Number) arrayList.get(1)).floatValue();
        float fFloatValue5 = ((Number) arrayList.get(2)).floatValue();
        final float fFloatValue6 = ((Number) arrayList.get(3)).floatValue();
        p51.k kVar = z ? new p51.k(Float.valueOf(fFloatValue5), Float.valueOf(fFloatValue3)) : new p51.k(Float.valueOf(fFloatValue3), Float.valueOf(fFloatValue5));
        final float fFloatValue7 = ((Number) kVar.CF).floatValue();
        final float fFloatValue8 = ((Number) kVar.CG).floatValue();
        List listT = p52.v.T("spacing", "columnSpacing");
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(listT, 10));
        Iterator it = listT.iterator();
        while (it.hasNext()) {
            Float fC9 = bv.C9(b4Var, (String) it.next());
            if (fC9 != null) {
                fFloatValue = fC9.floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
            } else {
                fFloatValue = 0.0f;
            }
            arrayList2.add(Float.valueOf(fFloatValue));
        }
        final float fFloatValue9 = ((Number) arrayList2.get(0)).floatValue();
        final float fFloatValue10 = ((Number) arrayList2.get(1)).floatValue();
        final q14.f fVarBT2 = bv.BT((q14.n) b4Var.get("columns"));
        h87.b bVar = h87.b.JX;
        h87.b bVarC9 = h01.bk.C9((q14.n) b4Var.get("horizontalAlignment"));
        float fFloatValue11 = 0.0f;
        if (bVarC9 != null && (f = bVarC9.B) != null) {
            fFloatValue11 = f.floatValue();
        }
        final float fB6 = bk.B6(fFloatValue11, z);
        h88.ct ctVar = lVar.JX;
        Float fValueOf = Float.valueOf((float) ((ctVar.B * 2.0d) / ctVar.B43()));
        Float fValueOf2 = Float.valueOf((float) ((ctVar.C * 2.0d) / ctVar.B43()));
        final float fFloatValue12 = fValueOf.floatValue();
        final float fFloatValue13 = fValueOf2.floatValue();
        HashSet hashSet = new HashSet();
        p76.n nVarQ = p52.v.Q(list);
        final ArrayList arrayList3 = new ArrayList(p52.b3.B5(nVarQ, 10));
        Iterator it2 = nVarQ.iterator();
        while (((p76.m) it2).CH) {
            int iNextInt = ((p52.bh) it2).nextInt();
            String strB48 = ((d8) d8Var.F.get(iNextInt)).B48("key");
            long jCharAt = -3750763034362895579L;
            if (strB48 != null) {
                for (int i24 = 0; i24 < strB48.length(); i24++) {
                    jCharAt = (jCharAt ^ ((long) strB48.charAt(i24))) * 1099511628211L;
                }
            } else {
                jCharAt = iNextInt;
            }
            Iterator it3 = p78.t.BZ(Long.valueOf(jCharAt), new h83.b7((byte) 11)).iterator();
            do {
                if (!it3.hasNext()) {
                    o80.k.B0("Sequence contains no element matching the predicate.");
                    return null;
                }
                next = it3.next();
            } while (!hashSet.add((Long) next));
            arrayList3.add(Long.valueOf(((Number) next).longValue()));
        }
        return new d6((cc) v7Var.CN, new p69.g() { // from class: h85.bj
            /* JADX WARN: Type inference failed for: r3v5 */
            /* JADX WARN: Type inference failed for: r3v6, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r3v7 */
            @Override // p69.g
            public final Object invoke(Object obj) {
                bn bnVar;
                final l lVar2 = (l) obj;
                float f22 = lVar2.C;
                final float f59 = fFloatValue12;
                float fMin = Math.min(f22, f59);
                float f83 = fFloatValue7;
                float f100 = fFloatValue8;
                float fMax = Math.max((fMin - f83) - f100, 0.0f);
                d7 d7Var2 = d7Var;
                d7Var2.C = fMax;
                float f101 = lVar2.F;
                final float f102 = fFloatValue4;
                float f103 = f101 - f102;
                final float f104 = fFloatValue6;
                d7Var2.D = Math.max(f103 - f104, 0.0f);
                List list2 = fVarBT2;
                String strC5 = h01.bv.C5(list2 != null ? (q14.n) p52.b2.C3(list2) : null);
                float f105 = fFloatValue10;
                int iIntValue = 1;
                if (strC5 != null) {
                    if (strC5.equals("adaptive")) {
                        float f106 = fMax + f105;
                        Float fC3 = h01.bv.C2(list2 != null ? (q14.n) p52.b2.C4(list2, 1) : null);
                        iIntValue = (int) (f106 / Math.max((fC3 != null ? fC3.floatValue() : 0.0f) + f105, 1.0f));
                    } else {
                        Integer numC1 = h01.bv.C1(list2 != null ? (q14.n) p52.b2.C4(list2, 1) : null);
                        if (numC1 != null) {
                            iIntValue = numC1.intValue();
                        }
                    }
                }
                int iK = p76.v.K(iIntValue, 1, 24);
                float fMax2 = Math.max((fMax - ((iK - 1) * f105)) / iK, 0.0f);
                final ArrayList arrayList4 = new ArrayList();
                int i39 = iK;
                int i100 = 0;
                for (Object obj2 : list) {
                    int i101 = i100 + 1;
                    if (i100 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    c5 c5Var = (c5) obj2;
                    q14.n nVar = (q14.n) ((h88.d8) d8Var.F.get(i100)).C.get("span");
                    int iIntValue2 = iK;
                    if (!p70.q.H(h01.bv.C5(nVar), "max")) {
                        Integer numC2 = h01.bv.C1(nVar);
                        iIntValue2 = 1;
                        if (numC2 != null) {
                            iIntValue2 = numC2.intValue();
                        }
                    }
                    int iK2 = p76.v.K(iIntValue2, 1, iK);
                    if (i39 + iK2 > iK) {
                        arrayList4.add(new ArrayList());
                        i39 = 0;
                    }
                    float f107 = ((iK2 - 1) * f105) + (iK2 * fMax2);
                    d6 d6Var = c5Var.B;
                    float f108 = f107;
                    if (list2 == null) {
                        f108 = 0.0f;
                    }
                    bn bnVarD = d6Var.D(new l(f108, f107, 0.0f, false, 28));
                    Collection collection = (Collection) p52.b2.CC(arrayList4);
                    Integer numValueOf = Integer.valueOf(i100);
                    float f109 = i39 * (fMax2 + f105);
                    if (z) {
                        f109 = (fMax - f109) - f107;
                    }
                    collection.add(new p51.k(numValueOf, new c7(bnVarD, f109, 0.0f)));
                    i39 += iK2;
                    i100 = i101;
                }
                float f110 = f83 + f100;
                if (list2 == null) {
                    Iterator it4 = arrayList4.iterator();
                    Float fValueOf3 = null;
                    if (it4.hasNext()) {
                        float fMax3 = ((c7) ((p51.k) ((List) it4.next()).get(0)).CG).B.B;
                        while (it4.hasNext()) {
                            fMax3 = Math.max(fMax3, ((c7) ((p51.k) ((List) it4.next()).get(0)).CG).B.B);
                        }
                        fValueOf3 = Float.valueOf(fMax3);
                    }
                    fMax = 0.0f;
                    if (fValueOf3 != null) {
                        fMax = fValueOf3.floatValue();
                    }
                }
                final float fB43 = lVar2.B43(f110 + fMax);
                final ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayList4, 10));
                int size = arrayList4.size();
                int i102 = 0;
                while (true) {
                    final float f111 = fFloatValue13;
                    if (i102 >= size) {
                        float f112 = f102 + f104;
                        ArrayList arrayList6 = new ArrayList(p52.b3.B5(arrayList5, 10));
                        int size2 = arrayList5.size();
                        int i103 = 0;
                        while (i103 < size2) {
                            Object obj3 = arrayList5.get(i103);
                            i103++;
                            arrayList6.add(Float.valueOf(((bn) ((p51.q) obj3).CH).C));
                        }
                        float fDF = f112 + p52.b2.DF(arrayList6);
                        float fMax4 = Math.max(arrayList5.size() - 1, 0);
                        final float f113 = fFloatValue9;
                        final float f114 = (fMax4 * f113) + fDF;
                        final float fB41 = lVar2.B41(Math.min(f114, f111));
                        float f115 = 2.0f + fB41;
                        p51.q qVar = (p51.q) p52.b2.C3(arrayList5);
                        float f116 = 0.0f;
                        if (qVar != null && (bnVar = (bn) qVar.CH) != null) {
                            f116 = bnVar.C;
                        }
                        final ?? r6 = f115 >= Math.min(f114, Math.min(f116, 48.0f) + f102) ? 0 : 1;
                        final h84.l lVar3 = lVar;
                        final q14.b4 b4Var2 = b4Var;
                        final v7 v7Var2 = v7Var;
                        final bg bgVar2 = bgVar;
                        return new bn(fB43, fB41, (int) r6, new p69.k() { // from class: h85.bk
                            @Override // p69.k
                            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                c3 c3Var;
                                boolean z8;
                                bn bnVar2;
                                h84.g gVar = lVar3.K6;
                                b3 b3Var = (b3) obj4;
                                float fFloatValue14 = ((Float) obj5).floatValue();
                                float fFloatValue15 = ((Float) obj6).floatValue();
                                h84.c cVar = b3Var.B;
                                Float f117 = b3Var.C;
                                ArrayList arrayList7 = b3Var.B3;
                                ArrayList arrayList8 = b3Var.B4;
                                float f118 = fB43;
                                float f119 = fB41;
                                h84.c cVarB0 = h02.c.B0(fFloatValue14, fFloatValue15, f118, f119);
                                if (r6) {
                                    b3Var.B0(cVarB0, "the list");
                                }
                                ArrayList arrayList9 = arrayList5;
                                p51.q qVar2 = (p51.q) p52.b2.C3(arrayList9);
                                float f120 = 0.0f;
                                if (qVar2 != null && (bnVar2 = (bn) qVar2.CH) != null) {
                                    f120 = bnVar2.C;
                                }
                                float f121 = f102;
                                float f122 = f119 + 1.0f;
                                if (f121 + f120 > f122) {
                                    arrayList7.add("the list shows no whole row");
                                }
                                if (lVar2.F == Float.POSITIVE_INFINITY) {
                                    arrayList8.add(new h88.bk("the list has no limit to its height. Give it weight(1), fillMaxSize() or a height", null));
                                }
                                ArrayList arrayList10 = arrayList4;
                                if (!arrayList10.isEmpty()) {
                                    int size3 = arrayList10.size();
                                    int i104 = 0;
                                    loop0: while (i104 < size3) {
                                        Object obj7 = arrayList10.get(i104);
                                        i104++;
                                        List list3 = (List) obj7;
                                        if (list3 == null || !list3.isEmpty()) {
                                            Iterator it5 = list3.iterator();
                                            while (it5.hasNext()) {
                                                if (((c7) ((p51.k) it5.next()).CG).B.C > f111) {
                                                    arrayList8.add(new h88.bk("a row of the list is over twice as high as the widget", null));
                                                    break loop0;
                                                }
                                            }
                                        }
                                    }
                                }
                                float f123 = f113;
                                p51.b2 b2Var = p51.b2.B;
                                h84.g gVar2 = h84.g.CF;
                                if (gVar == gVar2 && f117 != null && b3Var.B7 == null && !b3Var.W && !b3Var.BL && b3Var.BJ == 1.0f && b3Var.BF.B40()) {
                                    b bVar2 = b3Var.BF;
                                    float f124 = bVar2.B;
                                    if (f124 == bVar2.F && f124 <= b3Var.J && f118 <= f59) {
                                        Integer numC3 = h01.bv.C1((q14.n) b4Var2.get("dropped"));
                                        int iIntValue3 = 0;
                                        if (numC3 != null && (iIntValue3 = numC3.intValue()) < 0) {
                                            iIntValue3 = 0;
                                        }
                                        bc7 bc7Var = new bc7(v7Var2, bgVar2, f118, (byte) 11);
                                        h84.c cVarCB = h02.c.CB(b3Var.BF.B41(cVarB0), cVar);
                                        if (h02.c.BG(cVarCB)) {
                                            cVarCB = null;
                                        }
                                        if (cVarCB == null) {
                                            return b2Var;
                                        }
                                        int i105 = 0;
                                        h87.d dVarF = b3.F(b3Var, cVarCB, 0, null, null, null, 62);
                                        float fB39 = b3Var.BF.B39();
                                        ArrayList arrayList11 = new ArrayList(p52.b3.B5(arrayList9, 10));
                                        int size4 = arrayList9.size();
                                        while (i105 < size4) {
                                            Object obj8 = arrayList9.get(i105);
                                            i105++;
                                            p51.q qVar3 = (p51.q) obj8;
                                            long jLongValue = ((Number) qVar3.CF).longValue();
                                            int iIntValue4 = ((Number) qVar3.CG).intValue();
                                            b3 b3VarBD = b3.BD(b3Var, cVarB0, fB39, dVarF, (bn) qVar3.CH);
                                            cb cbVar = new cb(jLongValue, iIntValue4, b3VarBD);
                                            p52.b7.BB(arrayList7, b3VarBD.B3);
                                            p52.b7.BB(arrayList8, b3VarBD.B4);
                                            b3Var.B5.putAll(b3VarBD.B5);
                                            p52.b7.BB(b3Var.T, b3VarBD.T);
                                            b3Var.B0 += b3VarBD.B1.size();
                                            Long l = b3VarBD.BB;
                                            if (l != null) {
                                                b3Var.B9(l.longValue());
                                            }
                                            arrayList11.add(cbVar);
                                        }
                                        List list4 = b3Var.BH;
                                        ArrayList arrayList12 = new ArrayList();
                                        for (Object obj9 : list4) {
                                            b4 b4Var3 = (b4) obj9;
                                            c4 c4Var = b4Var3.B;
                                            c3 c3Var2 = c4Var instanceof c3 ? (c3) c4Var : null;
                                            if (c3Var2 == null || !h02.c.BJ(cVar, h02.c.BC(b4Var3.C.B38().B41(c3Var2.B), 1.0f)) || c3Var2.C * fB39 > f117.floatValue() + 2.0f) {
                                                arrayList12.add(obj9);
                                            }
                                        }
                                        ArrayList arrayList13 = new ArrayList();
                                        ArrayList arrayList14 = new ArrayList();
                                        int size5 = arrayList12.size();
                                        int i106 = 0;
                                        while (i106 < size5) {
                                            Object obj10 = arrayList12.get(i106);
                                            i106++;
                                            b4 b4Var4 = (b4) obj10;
                                            if (b4Var4 == p52.b2.CC(arrayList12)) {
                                                c4 c4Var2 = b4Var4.B;
                                                boolean z10 = c4Var2 instanceof c3;
                                                c3 c3Var3 = z10 ? (c3) c4Var2 : null;
                                                if ((c3Var3 != null ? c3Var3.D : null) == null && z10) {
                                                    arrayList13.add(obj10);
                                                }
                                            }
                                            arrayList14.add(obj10);
                                        }
                                        b4 b4Var5 = (b4) p52.b2.D9(arrayList13);
                                        if (b4Var5 != null) {
                                            c4 c4Var3 = b4Var5.B;
                                            c4Var3.getClass();
                                            c3 c3Var4 = (c3) c4Var3;
                                            b bVarB38 = b4Var5.C.B38();
                                            c3Var = new c3(h02.c.CB(bVarB38.B41(c3Var4.B), h02.c.BC(cVar, c3Var4.C * bVarB38.B39())), c3Var4.C * bVarB38.B39(), 4);
                                        } else {
                                            c3Var = new c3(cVar, 0.0f, 6);
                                        }
                                        h84.c cVarBC = h02.c.BC(cVarCB, -2.0f);
                                        float f125 = cVarBC.B;
                                        float f126 = cVarBC.C;
                                        c8 c8Var = new c8(f125, f126);
                                        float f127 = cVarBC.D;
                                        c8 c8Var2 = new c8(f127, f126);
                                        float f128 = cVarBC.F;
                                        List listT2 = p52.v.T(c8Var, c8Var2, new c8(f125, f128), new c8(f127, f128));
                                        float f129 = f123 * fB39;
                                        float f130 = f121 * fB39;
                                        float f131 = f104 * fB39;
                                        e32.p pVar = new e32.p(bc7Var, b3Var, cVarB0, fB39, dVarF, (byte) 4);
                                        if (h02.c.BJ(b3Var.BF.B41(cVarB0), h02.c.BC(b3Var.BG, 2.0f))) {
                                            if (!arrayList14.isEmpty()) {
                                                int size6 = arrayList14.size();
                                                int i107 = 0;
                                                while (true) {
                                                    if (i107 < size6) {
                                                        Object obj11 = arrayList14.get(i107);
                                                        i107++;
                                                        b4 b4Var6 = (b4) obj11;
                                                        if (!listT2.isEmpty()) {
                                                            Iterator it6 = listT2.iterator();
                                                            while (true) {
                                                                if (!it6.hasNext()) {
                                                                    continue;
                                                                } else if (!b3.Q(b4Var6, (c8) it6.next(), b3Var.D)) {
                                                                    z8 = true;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z8 = false;
                                        } else {
                                            z8 = true;
                                        }
                                        b3Var.B7 = new cd(cVarCB, c3Var, f129, f130, f131, arrayList11, iIntValue3, pVar, z8);
                                        return b2Var;
                                    }
                                }
                                if (gVar == gVar2 && b3Var.BH(cVarB0, false)) {
                                    arrayList8.add(new h88.bk("the list can't scroll. Use one list, whole inside the widget, not in a control, alpha, rotate, scale, blur or an uneven clip, with nothing under or over it", null));
                                }
                                if (f114 > f122) {
                                    arrayList7.add("a list that can't scroll hides rows");
                                }
                                p70.b4 b4Var7 = new p70.b4();
                                b4Var7.CF = fFloatValue15 + f121;
                                b3Var.J(new c3(cVarB0, 0.0f, 6), new bl(b3Var, arrayList9, b4Var7, cVarB0, fFloatValue14, f123));
                                return b2Var;
                            }
                        }, 4);
                    }
                    Object obj4 = arrayList4.get(i102);
                    i102++;
                    List list3 = (List) obj4;
                    ArrayList arrayList7 = new ArrayList(p52.b3.B5(list3, 10));
                    Iterator it5 = list3.iterator();
                    while (it5.hasNext()) {
                        c7 c7Var = (c7) ((p51.k) it5.next()).CG;
                        bn bnVar2 = c7Var.B;
                        arrayList7.add(new c7(bnVar2, (list2 == null ? (((fB43 - f83) - f100) - bnVar2.B) * fB6 : c7Var.C) + f83, 0.0f));
                    }
                    Object obj5 = arrayList3.get(((Number) ((p51.k) list3.get(0)).CF).intValue());
                    Integer numValueOf2 = Integer.valueOf(list3.size());
                    Iterator it6 = list3.iterator();
                    if (!it6.hasNext()) {
                        o80.k.B1();
                        return null;
                    }
                    float fMax5 = ((c7) ((p51.k) it6.next()).CG).B.C;
                    while (it6.hasNext()) {
                        fMax5 = Math.max(fMax5, ((c7) ((p51.k) it6.next()).CG).B.C);
                    }
                    arrayList5.add(new p51.q(obj5, numValueOf2, h04.h.BT(fB43, Math.min(fMax5, f111), arrayList7)));
                }
            }
        });
    }

    public static final List BD(File file) {
        String[] list = file.list();
        if (list != null) {
            return p52.t.D7(list);
        }
        if (file.exists()) {
            return null;
        }
        return p52.b9.CF;
    }

    public static final void BF(Context context) {
        qd qdVar = new qd();
        qdVar.P = new l32.p(new l82.g().Q(l73.n.D, i56.b1.G), (byte) 2);
        GeneratedAppGlideModule generatedAppGlideModuleC = com.bumptech.glide.b.C(context);
        synchronized (com.bumptech.glide.b.class) {
            try {
                if (com.bumptech.glide.b.CP != null) {
                    com.bumptech.glide.b.F();
                }
                com.bumptech.glide.b.D(context, qdVar, generatedAppGlideModuleC);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final h52.l BG(Throwable th) {
        if (th instanceof IntegrityServiceException) {
            IntegrityServiceException integrityServiceException = (IntegrityServiceException) th;
            return new h52.j(integrityServiceException.D(), integrityServiceException.F());
        }
        if (!(th instanceof StandardIntegrityException)) {
            return new h52.k(i3.b.BK(p70.b8.B(th.getClass())));
        }
        StandardIntegrityException standardIntegrityException = (StandardIntegrityException) th;
        return new h52.j(standardIntegrityException.D(), standardIntegrityException.F());
    }

    public static final h99.k BH(p25.bd bdVar, p25.bd bdVar2) {
        h99.k kVar = bdVar instanceof h99.k ? (h99.k) bdVar : null;
        Collection collectionS = kVar != null ? kVar.B : p52.v.S(bdVar);
        h99.k kVar2 = bdVar2 instanceof h99.k ? (h99.k) bdVar2 : null;
        return new h99.k(p52.b2.CZ(collectionS, kVar2 != null ? kVar2.B : p52.v.S(bdVar2)));
    }

    public static final String BJ(g7 g7Var) {
        return (String) (p79.x.D1("") ? g7Var.invoke() : "");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    public static final p90.bd BK(c26.v vVar, Context context, d00.bc_ bc_Var, boolean z, float f, boolean z8) {
        if (bc_Var.D != null) {
            int i = i04.g.C;
            if (f93.h.B) {
                return null;
            }
        }
        c4 c4VarM = b4.b.M(bc_Var);
        if (c4VarM == null) {
            return null;
        }
        boolean z10 = false;
        if (z && (!(c4VarM instanceof c3) || ((c3) c4VarM).B.C != null)) {
            z10 = true;
        }
        String strBT = BT(c4VarM.F5(), z10, f);
        if (strBT == null) {
            return null;
        }
        c42.g gVar = new c42.g(context);
        gVar.D = strBT;
        if (!z8) {
            k40.b5.X(gVar);
        }
        p90.bd bdVarF1 = vVar.G(gVar.B()).F1();
        c3 c3Var = c4VarM instanceof c3 ? (c3) c4VarM : null;
        if (c3Var != null) {
            d00.bm bmVar = c3Var.B;
            d00.bl blVar = bmVar.C;
            if (blVar == null) {
                blVar = bmVar.B;
            } else {
                if (!z10) {
                    blVar = null;
                }
                if (blVar == null) {
                    blVar = bmVar.B;
                }
            }
            if (blVar != null) {
                String str = blVar.C;
                if (str == null || !g65.b.B(str)) {
                    str = null;
                }
                if (str != null) {
                    c42.g gVar2 = new c42.g(context);
                    gVar2.D = str;
                    if (!z8) {
                        k40.b5.X(gVar2);
                    }
                    p90.bd bdVarF2 = vVar.G(gVar2.B()).F1();
                    p90.b0 b0VarC = p90.b9.C();
                    b0VarC.BM(new ch(bdVarF1, bdVarF2, (byte) 28));
                    bdVarF1.BM(new j3(bdVarF1, b0VarC, bdVarF2, (byte) 2));
                    return b0VarC;
                }
            }
        }
        return bdVarF1;
    }

    public static final void BM(i42.b1 b1Var, Throwable th, long j, i42.p pVar) {
        BN(b1Var, th, 1, j, pVar);
        String name = ((Throwable) p78.t.C2(p78.t.C8(p78.t.BZ(th, new dw((byte) 6)), 8))).getClass().getName();
        b1Var.J = "crash.".concat(p79.x.F0(name, '.', name));
    }

    public static final void BN(i42.b1 b1Var, Throwable th, int i, long j, i42.p pVar) {
        ArrayList arrayList = new ArrayList();
        BP(new ArrayList(), j, pVar, arrayList, th, i, null);
        b1Var.K = arrayList;
        if (B1(b1Var)) {
            Iterator it = arrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                ((i42.r) next).H = null;
            }
        }
    }

    public static final void BP(ArrayList arrayList, long j, i42.p pVar, ArrayList arrayList2, Throwable th, int i, Integer num) {
        String message;
        Throwable cause = th;
        while (arrayList.size() < 64 && cause != null) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj = arrayList.get(i24);
                    i24++;
                    if (((Throwable) obj) == cause) {
                        cause = null;
                        break;
                    }
                }
            }
            if (cause == null) {
                return;
            }
            int i39 = cause == th ? i : 2;
            String name = cause.getClass().getName();
            ArrayList arrayListG = ((i38.c) pVar).G(cause);
            i42.bb bbVar = arrayListG.isEmpty() ? null : new i42.bb(arrayListG, false);
            String strF0 = p79.x.F0(name, '.', name);
            String strF5 = p79.x.F5(name, '.', "");
            if (strF5.length() == 0) {
                strF5 = null;
            }
            i42.r rVar = new i42.r(strF0, strF5, i39, Long.valueOf(j), bbVar);
            try {
                message = cause.getMessage();
            } catch (Throwable unused) {
                message = null;
            }
            rVar.H = message;
            rVar.K = Integer.valueOf(arrayList.size());
            rVar.L = num;
            arrayList.add(cause);
            arrayList2.add(rVar);
            Iterator it = l58.b.B1(cause).iterator();
            while (it.hasNext()) {
                BP(arrayList, j, pVar, arrayList2, (Throwable) it.next(), 3, Integer.valueOf(p52.v.R(arrayList)));
            }
            num = rVar.K;
            try {
                cause = cause.getCause();
            } catch (Throwable unused2) {
                cause = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0224  */
    public static final List BQ(final List list, h48.d6 d6Var, int i, int i24, final int i39, final boolean z, e6.b8 b8Var, p69.b bVar, p69.b bVar2, p69.b bVar3, boolean z8, p69.g gVar, h9.m mVar, int i100, int i101) {
        boolean z10;
        c6 c6VarBP;
        boolean z11;
        int iMin;
        int i102 = d6Var.C;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(451858215);
        if (fr.N(bfVar)) {
            bfVar.Z(false);
            return list;
        }
        fq fqVar = (fq) bfVar.Q(fr.B);
        o6.d dVar = (o6.d) bfVar.Q(cm.H);
        bfVar.CD(444074194);
        o6.h hVar = new o6.h(fqVar.CF);
        float fB = d9.B(fr.K(fqVar, bfVar), bfVar);
        cz czVar = fqVar.CG;
        final int iBX = dVar.BX(((o6.h) h0.ct.N(fB + czVar.GT() + czVar.X6() + 0.0f + 0.0f, hVar)).CF);
        bfVar.Z(false);
        bfVar.CD(444080310);
        float fB2 = d9.B(fr.H(fqVar, bfVar), bfVar);
        d3 d3Var = fqVar.CL;
        int iBX2 = dVar.BX(fB2 + d3Var.CJ + d3Var.CG + 0.0f + 0.0f);
        bfVar.Z(false);
        int iBX3 = dVar.BX(fqVar.CM);
        int i103 = i != 3 ? i : 2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            e81.bj bjVar = (e81.bj) obj;
            if (!bjVar.D.isEmpty() || (i24 > 0 && p70.q.H(bjVar.B, "pinned"))) {
                arrayList.add(obj);
            }
        }
        int i104 = d6Var.B;
        int size = arrayList.size();
        int i105 = 0;
        int i106 = 0;
        while (i105 < size) {
            Object obj2 = arrayList.get(i105);
            i105++;
            e81.bj bjVar2 = (e81.bj) obj2;
            String str = bjVar2.B;
            List list2 = bjVar2.D;
            if (p70.q.H(str, "recents")) {
                iMin = 0;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (!(((e81.bf) it.next()) instanceof e81.b9) && (iMin = iMin + 1) < 0) {
                            p52.v.B2();
                            throw null;
                        }
                    }
                }
            } else {
                iMin = p70.q.H(str, "pinned") ? Math.min(g86.d2.K(i103), list2.size() + i24) + 1 : list2.size();
            }
            i106 += iMin;
        }
        int i107 = i106 + i104;
        int i108 = 0;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i109 = 0;
            while (i109 < size2) {
                Object obj3 = arrayList.get(i109);
                i109++;
                if (!p70.q.H(((e81.bj) obj3).B, "pinned") && (i108 = i108 + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        final int size3 = (((arrayList.size() + i102) - (!d6Var.D ? 1 : 0)) * iBX3) + ((i108 + i102) * iBX2) + (i107 * iBX);
        final dt dtVar = (dt) bfVar.Q(cm.X);
        final c6 c6VarBS = h9.j.BS(Boolean.valueOf(z8), bfVar);
        final c6 c6VarBS2 = h9.j.BS(gVar, bfVar);
        final c6 c6VarBS3 = h9.j.BS(bVar, bfVar);
        final c6 c6VarBS4 = h9.j.BS(bVar2, bfVar);
        final c6 c6VarBS5 = h9.j.BS(bVar3, bfVar);
        bfVar.CD(2047899356);
        cj cjVarB7 = k67.bc_.B7(bfVar);
        if (z8) {
            bfVar.CD(-1040583485);
            bfVar.Z(false);
            z10 = true;
        } else {
            bfVar.CD(936264781);
            boolean z12 = true;
            if (((Boolean) cjVarB7.getValue()).booleanValue()) {
                bfVar.CD(-1040561754);
                bfVar.Z(false);
            } else {
                bfVar.CD(936265369);
                z12 = ((l4.c) bfVar.Q(cm.M)).B() == 2;
                bfVar.Z(false);
            }
            z10 = !z12;
            bfVar.Z(false);
        }
        h9.bs bsVar = h9.l.B;
        if (z10) {
            bfVar.Z(false);
            c6VarBP = null;
        } else {
            Boolean bool = Boolean.FALSE;
            Object objBV = bfVar.BV();
            Object obj4 = objBV;
            if (objBV == bsVar) {
                dd ddVar = new dd(2, null);
                bfVar.CQ(ddVar);
                obj4 = ddVar;
            }
            c6VarBP = h9.j.BP(bool, (p69.j) obj4, bfVar, 6);
            bfVar.Z(false);
        }
        final c6 c6VarBS6 = h9.j.BS(c6VarBP, bfVar);
        boolean zM = bfVar.M(i == 4);
        Object objBV2 = bfVar.BV();
        Object objB0 = objBV2;
        if (zM || objBV2 == bsVar) {
            objB0 = h0.ct.B0(bfVar);
        }
        final cf cfVar = (cf) objB0;
        Object[] objArr = {b8Var};
        int i110 = (i100 & 3670016) ^ 1572864;
        if (i110 <= 1048576 || !bfVar.L(b8Var)) {
            z11 = (i100 & 1572864) == 1048576;
        }
        Object objBV3 = bfVar.BV();
        Object obj5 = objBV3;
        if (z11 || objBV3 == bsVar) {
            kt ktVar = new kt(b8Var, (byte) 21);
            bfVar.CQ(ktVar);
            obj5 = ktVar;
        }
        final c6 c6VarB4 = k67.bc_.B4(objArr, (p69.b) obj5, bfVar);
        boolean z13 = true;
        if ((((i100 & 14) ^ 6) <= 4 || !bfVar.L(list)) && (i100 & 6) != 4) {
            z13 = false;
        }
        boolean z14 = true;
        if ((i110 <= 1048576 || !bfVar.L(b8Var)) && (i100 & 1572864) != 1048576) {
            z14 = false;
        }
        boolean zJ = bfVar.J(iBX) | bfVar.L(dtVar) | z14 | z13 | bfVar.J(size3);
        boolean z15 = true;
        if ((((57344 & i100) ^ 24576) <= 16384 || !bfVar.J(i39)) && (i100 & 24576) != 16384) {
            z15 = false;
        }
        boolean z16 = zJ | z15;
        boolean z17 = true;
        if ((((458752 & i100) ^ 196608) <= 131072 || !bfVar.M(z)) && (i100 & 196608) != 131072) {
            z17 = false;
        }
        boolean zL = bfVar.L(cfVar) | z17 | z16;
        Object objBV4 = bfVar.BV();
        Object obj6 = objBV4;
        if (zL || objBV4 == bsVar) {
            h9.bs bsVar2 = h9.bs.CL;
            p69.b bVar4 = new p69.b() { // from class: h48.dc
                /* JADX WARN: Code duplicated, block: B:108:0x0248 A[PHI: r18
                  0x0248: PHI (r18v1 int) = (r18v0 int), (r18v0 int), (r18v0 int), (r18v3 int) binds: [B:102:0x0235, B:103:0x0237, B:105:0x0241, B:107:0x0246] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // p69.b
                public final Object invoke() {
                    h9.dq dqVar;
                    Object next;
                    boolean z18;
                    h9.dq dqVar2;
                    h9.dq dqVar3 = c6VarB4;
                    int iIntValue = ((Number) dqVar3.getValue()).intValue();
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    if (iIntValue <= 0) {
                        numValueOf = null;
                    }
                    m4.dt dtVar2 = dtVar;
                    int iIntValue2 = numValueOf != null ? numValueOf.intValue() + ((Number) ((p69.b) c6VarBS4.getValue()).invoke()).intValue() : (int) (dtVar2.B() & 4294967295L);
                    m3.cf cfVar2 = cfVar;
                    m mVar2 = (m) cfVar2.B;
                    h9.c6 c6Var = c6VarBS6;
                    if (mVar2 == null || ((Boolean) c6VarBS.getValue()).booleanValue() || (mVar2.B != iIntValue2 && dtVar2.C() && ((dqVar2 = (h9.dq) c6Var.getValue()) == null || !((Boolean) dqVar2.getValue()).booleanValue()))) {
                        mVar2 = null;
                    }
                    List<e81.bj> list3 = list;
                    ArrayList arrayList2 = new ArrayList(p52.b3.B5(list3, 10));
                    for (e81.bj bjVarB : list3) {
                        String str2 = bjVarB.B;
                        List<e81.bf> list4 = bjVarB.D;
                        if (p70.q.H(str2, "recents")) {
                            p69.g gVar2 = (p69.g) c6VarBS2.getValue();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj7 : list4) {
                                e81.bf bfVar2 = (e81.bf) obj7;
                                if (bfVar2.J() == k26.b3.CK) {
                                    if (bfVar2 instanceof e81.b7) {
                                        if (((e81.b7) bfVar2).CH || ((Boolean) gVar2.invoke(h02.bk.B9((e81.b9) bfVar2))).booleanValue()) {
                                        }
                                    } else if (!(bfVar2 instanceof e81.bc_) || (!((e81.bc_) bfVar2).K6 && !((Boolean) gVar2.invoke(h02.bk.B9((e81.b9) bfVar2))).booleanValue())) {
                                    }
                                }
                                arrayList3.add(obj7);
                            }
                            HashSet hashSet = new HashSet();
                            int size4 = arrayList3.size();
                            int i111 = 0;
                            while (i111 < size4) {
                                Object obj8 = arrayList3.get(i111);
                                i111++;
                                hashSet.add(((e81.bf) obj8).getKey());
                            }
                            List list5 = p52.b9.CF;
                            ArrayList arrayList4 = null;
                            if (mVar2 != null) {
                                LinkedHashSet linkedHashSet = mVar2.C;
                                ArrayList arrayList5 = new ArrayList(p52.b3.B5(list4, 10));
                                Iterator it2 = list4.iterator();
                                while (it2.hasNext()) {
                                    arrayList5.add(((e81.bf) it2.next()).getKey());
                                }
                                List listDJ = list5;
                                if (!arrayList5.isEmpty()) {
                                    ListIterator listIterator = arrayList5.listIterator(arrayList5.size());
                                    while (listIterator.hasPrevious()) {
                                        if (linkedHashSet.contains((String) listIterator.previous())) {
                                            listDJ = p52.b2.DJ(arrayList5, listIterator.nextIndex() + 1);
                                            break;
                                        }
                                    }
                                }
                                arrayList4 = new ArrayList();
                                for (Object obj9 : listDJ) {
                                    String str3 = (String) obj9;
                                    if (linkedHashSet.contains(str3) || !mVar2.D.contains(str3)) {
                                        arrayList4.add(obj9);
                                    }
                                }
                            }
                            if (arrayList4 != null) {
                                list5 = arrayList4;
                            }
                            LinkedHashSet linkedHashSetB8 = p52.bs.B8(hashSet, list5);
                            int iMax = Math.max((mVar2 == null || !(mVar2.C.containsAll(mVar2.D) ^ true)) ? ((iIntValue2 - ((Number) ((p69.b) c6VarBS3.getValue()).invoke()).intValue()) - size3) / iBX : 0, i39);
                            Iterator it3 = list4.iterator();
                            do {
                                next = null;
                                if (!it3.hasNext()) {
                                    break;
                                }
                                next = it3.next();
                            } while (!(((e81.bf) next) instanceof e81.b9));
                            e81.bf bfVar3 = (e81.bf) next;
                            int i112 = 0;
                            if (!list4.isEmpty()) {
                                for (e81.bf bfVar4 : list4) {
                                    if ((bfVar4 instanceof e81.b9) && (bfVar4 == bfVar3 || linkedHashSetB8.contains(bfVar4.getKey()))) {
                                        i112++;
                                        if (i112 < 0) {
                                            p52.v.B2();
                                            throw null;
                                        }
                                    }
                                }
                            }
                            int i113 = iMax - i112;
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj10 : list4) {
                                e81.bf bfVar5 = (e81.bf) obj10;
                                int i114 = i113;
                                if ((bfVar5 instanceof e81.b9) && bfVar5 != bfVar3 && !linkedHashSetB8.contains(bfVar5.getKey())) {
                                    i114 = i113 - 1;
                                    z18 = i113 > 0;
                                }
                                i113 = i114;
                                if (z18) {
                                    arrayList6.add(obj10);
                                }
                            }
                            if (!z || ((mVar2 != null && (!mVar2.C.containsAll(mVar2.D))) || h02.g.B9(list4.size() - arrayList6.size(), false))) {
                                bjVarB = e81.bj.B(bjVarB, arrayList6);
                            }
                        }
                        arrayList2.add(bjVarB);
                    }
                    if (mVar2 != null) {
                        int i115 = mVar2.B;
                        Integer numValueOf2 = Integer.valueOf(i115);
                        if (i115 != iIntValue2 && (dqVar = (h9.dq) c6Var.getValue()) != null && ((Boolean) dqVar.getValue()).booleanValue()) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        }
                    }
                    if (((Number) dqVar3.getValue()).intValue() > 0 && ((Boolean) ((p69.b) c6VarBS5.getValue()).invoke()).booleanValue()) {
                        HashSet hashSetB8 = h02.r.B8(arrayList2);
                        Iterable iterable = mVar2 != null ? mVar2.C : null;
                        if (iterable == null) {
                            iterable = p52.bc_.CF;
                        }
                        cfVar2.B = new m(iIntValue2, p52.bs.B8(hashSetB8, iterable), h02.r.B8(list3));
                    }
                    return arrayList2;
                }
            };
            f75.q qVar = h9.dl.B;
            h9.b3 b3Var = new h9.b3(bsVar2, bVar4);
            bfVar.CQ(b3Var);
            obj6 = b3Var;
        }
        List list3 = (List) ((dq) obj6).getValue();
        bfVar.Z(false);
        return list3;
    }

    public static List BR(i84.j jVar, p69.b bVar, h9.bf bfVar) {
        String strS;
        i84.c cVar = i84.c.CJ;
        Object obj = jVar;
        h03.bj bjVar = obj == cVar ? h03.bj.CH : null;
        String strS2 = g35.f.S(g.BG(jVar), bfVar);
        g98.d dVarBF = g.BF(jVar);
        boolean z = g.BJ(jVar) == null;
        boolean z8 = obj == cVar;
        if (obj instanceof i84.d) {
            obj = "pin";
        } else if (obj instanceof i84.g) {
            obj = "tab bar";
        }
        g35.h hVarBJ = g.BJ(jVar);
        if (hVarBJ == null) {
            bfVar.CD(-1424396751);
            strS = null;
        } else {
            bfVar.CD(-1424396750);
            strS = g35.f.S(hVarBJ.B, bfVar);
        }
        bfVar.Z(false);
        return p52.t.C0(new h03.bn[]{bjVar, new h03.bg(strS2, dVarBF, z, null, z8, obj, null, null, 0, strS, false, null, 0, 0, null, null, bVar, 4189128)});
    }

    public static final List BS(hz hzVar, h9.bf bfVar) {
        p69.b bVar;
        bfVar.CD(-1552061240);
        boolean zL = bfVar.L(hzVar);
        Object objBV = bfVar.BV();
        Object obj = h9.l.B;
        if (zL || objBV == obj) {
            objBV = N(hzVar.B);
            bfVar.CQ(objBV);
        }
        Object obj2 = (String) objBV;
        if (obj2 == null) {
            bfVar.Z(false);
            return p52.b9.CF;
        }
        Object obj3 = (p92.p) bfVar.Q(k43.b.B);
        Object objBV2 = bfVar.BV();
        if (objBV2 == obj) {
            objBV2 = h9.j.B0(bfVar);
            bfVar.CQ(objBV2);
        }
        Object obj4 = (p90.b8) objBV2;
        byte b = 1;
        p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.N(obj4) | bfVar.N(hzVar) | bfVar.L(obj2) | bfVar.N(obj3), new ck(obj4, hzVar, obj2, obj3, b));
        p69.b bVar3 = (p69.b) g51.r.C(bfVar, bfVar.N(hzVar), new h77.c(hzVar, (byte) 26));
        if (((Boolean) bfVar.Q(k67.cm.B)).booleanValue()) {
            bfVar.CD(-2132819435);
            bfVar.Z(false);
            bVar = null;
        } else {
            bfVar.CD(-2132808336);
            bVar = (p69.b) g51.r.C(bfVar, bfVar.L(bVar2), new h94.bh(bVar2, b));
            bfVar.Z(false);
        }
        List listB9 = B9(bVar3, bVar, bfVar);
        bfVar.Z(false);
        return listB9;
    }

    public static final String BT(d00.bg bgVar, boolean z, float f) {
        Object next;
        List list = (!z || bgVar.C.isEmpty()) ? bgVar.B : bgVar.C;
        if (list.isEmpty()) {
            return null;
        }
        List listDD = p52.b2.DD(list, new h29.b5((byte) 1));
        Iterator it = listDD.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (((d00.bk) next).C < f);
        d00.bk bkVar = (d00.bk) next;
        if (bkVar == null) {
            bkVar = (d00.bk) p52.b2.CC(listDD);
        }
        return fg.B0(bkVar.B);
    }

    public static g51.n BV() {
        return g51.p.B(i08.g.class);
    }

    public static final String BW(h10.h hVar, h9.m mVar) {
        String strVJ = hVar.VJ();
        h9.bf bfVar = (h9.bf) mVar;
        if (strVJ == null) {
            bfVar.CD(696654169);
            strVJ = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b28, bfVar);
            if (hVar.VP()) {
                strVJ = null;
            }
        } else {
            bfVar.CD(696652340);
        }
        bfVar.Z(false);
        if (hVar.B15()) {
            return strVJ;
        }
        return null;
    }

    public static final i33.bd BX(d26.k kVar) {
        Long l = kVar.B;
        p80.m mVar = p80.m.MILLISECONDS;
        p80.j jVar = null;
        if (l != null) {
            p80.h hVar = p80.j.CG;
            jVar = new p80.j(p80.l.X(l.longValue(), mVar));
        }
        Long l52 = kVar.C;
        p80.j jVar2 = null;
        if (l52 != null) {
            p80.h hVar2 = p80.j.CG;
            jVar2 = new p80.j(p80.l.X(l52.longValue(), mVar));
        }
        List<d26.j> list = kVar.D;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        for (d26.j jVar3 : list) {
            p80.n nVar = p80.n.CH;
            arrayList.add(new p76.j(p80.h.B(jVar3.B), p80.h.B(jVar3.C)));
        }
        Long l53 = kVar.F;
        p80.n nVarB = null;
        if (l53 != null) {
            p80.n nVar2 = p80.n.CH;
            nVarB = p80.h.B(l53.longValue());
        }
        p80.n nVar3 = p80.n.CH;
        return new i33.bd(jVar, jVar2, arrayList, nVarB, p80.h.B(kVar.G));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    public static final void C(c5 c5Var, j6.w wVar, float f, c1 c1Var, h9.m mVar, int i, int i24) {
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1014572292);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = (bfVar.L(c5Var) ? 4 : 2) | i;
        }
        int i101 = i24 & 2;
        if (i101 != 0) {
            i100 |= 48;
        } else if ((i & 48) == 0) {
            i100 |= bfVar.L(wVar) ? 32 : 16;
        }
        int i102 = i24 & 4;
        if (i102 != 0) {
            i100 |= 384;
        } else if ((i & 384) == 0) {
            i100 |= bfVar.H(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i24 & 8) == 0) {
                i39 = bfVar.L(c1Var) ? 2048 : 1024;
            }
            i100 |= i39;
        }
        if (bfVar.C1((i100 & 1171) != 1170, i100 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if (i101 != 0) {
                    wVar = j6.s.CF;
                }
                if (i102 != 0) {
                    f = 1.0f;
                }
                if ((i24 & 8) != 0) {
                    j93.b4.B.getClass();
                    c1Var = j93.b3.D;
                    i100 &= -7169;
                }
            } else {
                bfVar.C4();
                if ((i24 & 8) != 0) {
                    i100 &= -7169;
                }
            }
            bfVar.B0();
            g32.s.D(bfVar, 0);
            k68.s sVarBJ = k26.b4.BJ(bfVar);
            if (c5Var instanceof bc_) {
                bfVar.CD(-1438026603);
                boolean zL = bfVar.L(sVarBJ) | ((i100 & 14) == 4);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = new g81.f(c5Var, sVarBJ, (byte) 16);
                    bfVar.CQ(objBV);
                }
                h9.j.J(c5Var, (p69.g) objBV, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1437887258);
                bfVar.Z(false);
            }
            j93.b3 b3Var = j93.b4.B;
            long jC4 = j93.b4.B(bfVar).B.C4();
            j6.w wVarD = k0.l.D(k67.dl.B(sVarBJ.C.TS(wVar), bfVar, 1), c1Var);
            long jN = k3.k.N(jC4, jC4);
            int i103 = bb.C;
            e4.z.B(k0.l.H(wVarD, new b9(jC4, jN, c5Var, f)), bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jg((Object) c5Var, (Object) wVar, f, (Object) c1Var, i, i24, (byte) 6);
        }
    }

    public static final void D(final bs bsVar, final float f, final float f22, final c5 c5Var, final j6.w wVar, final float f59, h9.m mVar, final int i, final int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(439668887);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(bsVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.H(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.H(f22) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.L(c5Var) ? 2048 : 1024;
        }
        int i100 = i24 & 16;
        if (i100 != 0) {
            i39 |= 24576;
        } else if ((i & 24576) == 0) {
            i39 |= bfVar.L(wVar) ? 16384 : 8192;
        }
        int i101 = i24 & 32;
        if (i101 != 0) {
            i39 |= 196608;
        } else if ((196608 & i) == 0) {
            i39 |= bfVar.H(f59) ? 131072 : 65536;
        }
        if (bfVar.C1((74899 & i39) != 74898, i39 & 1)) {
            j6.s sVar = j6.s.CF;
            if (i100 != 0) {
                wVar = sVar;
            }
            if (i101 != 0) {
                f59 = 1.0f;
            }
            bfVar.CD(1615011992);
            float fD3 = ((o6.d) bfVar.Q(cm.H)).D3(d9.D(bsVar, bfVar, i39 & 14));
            bfVar.Z(false);
            g51.h.B(bfVar, dn.K(wVar, fD3), e4.z.D(j6.c.CJ, false));
            C(c5Var, dn.K(dn.H(sVar, f), f22), f59, null, bfVar, (i39 >> 9) & 910, 8);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h02.q
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    r.D(bsVar, f, f22, c5Var, wVar, f59, (h9.m) obj, iC2, i24);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void F(boolean z, boolean z8, String str, p69.b bVar, cz czVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1995415768);
        int iCB = g51.d.CB(bfVar, czVar, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, str, i, g51.d.W(bfVar, z8, i, g51.d.G(bfVar, z, i, i)))));
        if (g51.d.J8(bfVar, iCB)) {
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.B5(sVar, czVar), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            ds.B(d79.c6.F(12.0f, R.string._0_resource_name_obfuscated_res_0x7f141aa9, bfVar, bfVar, sVar), z8, dn.H(sVar, 1.0f), z, null, null, null, null, null, null, 0, str, null, false, bVar, bfVar, (iCB & 112) | 384 | ((iCB << 9) & 7168), (iCB & 896) | ((iCB << 6) & 458752), 28656);
            h0.ct.B6(sVar, 4.0f, bfVar, true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new lg(z, z8, (Object) str, bVar, (Object) czVar, i, (byte) 21);
        }
    }

    public static final void G(boolean z, i9.d dVar, h9.m mVar, int i) {
        Object obj;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(406297302);
        if (g51.d.J6(bfVar, g51.d.G7(bfVar, dVar, i, g51.d.G(bfVar, z, i, i)))) {
            h9.b0 b0Var = cm.V;
            if (z) {
                bfVar.CD(-390312060);
                bfVar.Z(false);
                obj = i65.c.B;
            } else {
                bfVar.CD(-390310915);
                obj = (dm) bfVar.Q(b0Var);
                bfVar.Z(false);
            }
            h9.j.C(b0Var.B(obj), i9.k.G(1738600342, new bj(dVar, (byte) 18), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fz(z, dVar, i, (byte) 13);
        }
    }

    public static final void H(final h39.x xVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bx bxVar;
        d00.bc_ bc_VarB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-440702275);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, xVar, i, i))) {
            d00.b5 b5Var = (d00.b5) xVar.get();
            if (b5Var != null) {
                if (!b5Var.H) {
                    b5Var = null;
                }
                if (b5Var != null && (bxVar = b5Var.G) != null && (bc_VarB = bz.B(bxVar)) != null) {
                    c26.v vVar = (c26.v) g17.b.C(c26.v.class, bfVar);
                    Context context = (Context) bfVar.Q(m4.bf.C);
                    boolean Z = d5.t.Z(bfVar);
                    float fB = ((o6.d) bfVar.Q(cm.H)).B();
                    h9.j.N(bc_VarB, Boolean.valueOf(Z), Float.valueOf(fB), (p69.j) g51.r.C(bfVar, bfVar.H(fB) | bfVar.N(vVar) | bfVar.N(context) | bfVar.L(bc_VarB) | bfVar.M(Z), new h19.bv(vVar, context, bc_VarB, Z, fB)), bfVar);
                }
                ctVarB5.F = jVar;
            }
            ctVarB5 = bfVar.B5();
            if (ctVarB5 != null) {
                final byte b = 0;
                jVar = new p69.j() { // from class: h29.bb
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        h39.x xVar2 = xVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                h02.r.H(xVar2, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                h02.r.H(xVar2, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
                ctVarB5.F = jVar;
            }
            return;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: h29.bb
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    h39.x xVar2 = xVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            h02.r.H(xVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            h02.r.H(xVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x0208  */
    /* JADX WARN: Code duplicated, block: B:42:0x0220  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ba  */
    public static final void J(final String str, final boolean z, final g0 g0Var, final boolean z8, final boolean z10, final boolean z11, final boolean z12, final p69.b bVar, final p69.b bVar2, final i10.d dVar, final cz czVar, final float f, final j6.w wVar, final String str2, h9.m mVar, final int i, final int i24) {
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1078996992);
        int iBV = g51.d.BV(bfVar, true, i, g51.d.BB(bfVar, null, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, str, i, i))));
        if ((i & 24576) == 0) {
            iBV |= bfVar.J(g0Var.ordinal()) ? 16384 : 8192;
        }
        int iH1 = g51.d.H1(bfVar, bVar, i, g51.d.FB(bfVar, z12, i, g51.d.DT(bfVar, z11, i, g51.d.DC(bfVar, z10, i, g51.d.CV(bfVar, z8, i, iBV)))));
        int iBQ = g51.d.BQ(bfVar, f, i24, g51.d.BB(bfVar, czVar, i24, g51.d.H7(bfVar, dVar, i24, g51.d.G5(bfVar, bVar2, i24, i24))));
        if ((i24 & 24576) == 0) {
            iBQ |= bfVar.L(wVar) ? 16384 : 8192;
        }
        if ((196608 & i24) == 0) {
            iBQ |= bfVar.L(str2) ? 131072 : 65536;
        }
        if ((iH1 & 306783379) == 306783378) {
            z13 = (iBQ & 74899) != 74898;
        }
        if (bfVar.C1(z13, iH1 & 1)) {
            g51.h.B(bfVar, dn.H(wVar, 1.0f), e4.z.D(j6.c.CG, false));
            j6.k kVar = j6.c.K2;
            j6.s sVar = j6.s.CF;
            j6.w wVarB2 = h75.bm.B2(e4.q.B5(d5.t.B7(sVar, d5.t.B0(0, bfVar, 0, 1), false, null, false, 14), czVar), f, bfVar);
            e4.j jVar = e4.q.D;
            g51.h.B(bfVar, wVarB2, e4.b5.B(jVar, kVar, bfVar, 48));
            j93.b3 b3Var = j93.b4.B;
            bs bsVarB = bs.B(j93.b4.D(bfVar).W.B.L, 0L, o6.p.T(24), null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777213);
            f07.bs.S(c78.cf.J(p79.b5.C2(p79.x.F2(str, '@', str), '.', ' '), ""), false, null, null, k67.bc_.L(64.0f, bsVarB.B.D, bfVar), str, null, bsVarB, null, bfVar, 432, 0, 1864);
            e4.q.F(dn.K(sVar, 12.0f), bfVar);
            h0.kt.C(str, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.K, bfVar, 0, 0, 130042);
            if (str2 != null) {
                bfVar.CD(192130629);
                h0.kt.C(str2, n1.x.C(e4.q.BB(sVar, 0.0f, 8.0f, 0.0f, 0.0f, 13), false, (p69.g) g51.r.C(bfVar, false, new bt((byte) 9))), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, (iBQ >> 15) & 14, 0, 130040);
                bfVar.Z(false);
            } else {
                bfVar.CD(192568318);
                bfVar.Z(false);
            }
            e4.q.F(dn.K(sVar, 24.0f), bfVar);
            g51.h.B(bfVar, dn.H(sVar, 1.0f), e4.b5.B(jVar, j6.c.K1, bfVar, 0));
            if (z) {
                bfVar.CD(388832633);
                if (z8) {
                    z15 = z10;
                }
                fc.G(((iH1 >> 15) & 112) | ((iH1 >> 21) & 896), bfVar, null, bVar, z15, z10);
                if (z12) {
                    z16 = z10;
                }
                h75.bm.R(z16, 12.0f, null, null, bfVar, 48, 12);
                bfVar.Z(false);
            } else {
                bfVar.CD(389104596);
                bfVar.Z(false);
            }
            bfVar.CD(389138106);
            bfVar.Z(false);
            bfVar.CD(389285388);
            boolean z17 = g0Var.ordinal() == 2;
            int i39 = R.string._0_resource_name_obfuscated_res_0x7f141530;
            if (z17) {
                i39 = R.string._0_resource_name_obfuscated_res_0x7f141514;
            }
            String strS = g35.f.S(i39, bfVar);
            boolean z18 = !z8;
            i9.d dVar2 = null;
            if (!z17 && (dVar2 = h01.bz.B) == null) {
                dVar2 = new i9.d(1650157621, new fv((byte) 9), false);
                h01.bz.B = dVar2;
            }
            ds.B(strS, z11, e4.q.BB(dn.H(sVar, 1.0f), 0.0f, z ? 12.0f : 0.0f, 0.0f, 0.0f, 13), z18, dVar2, g86.bp.CH, g86.b3.H, null, null, null, 0, null, null, false, bVar2, bfVar, ((iH1 >> 18) & 112) | 1769472, (iBQ << 15) & 458752, 32640);
            bfVar.Z(false);
            if (z12) {
                z14 = z10 ? false : true;
            }
            h75.bm.R(z14, 12.0f, null, null, bfVar, 48, 12);
            bfVar.Z(true);
            h75.bm.D(e4.q.BB(sVar, 8.0f, 16.0f, 8.0f, 0.0f, 8), null, 0, dVar, bfVar, ((iBQ << 6) & 7168) | 4102, 6);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h75.jt
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    h02.r.J(str, z, g0Var, z8, z10, z11, z12, bVar, bVar2, dVar, czVar, f, wVar, str2, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void K(p69.g gVar, p69.b bVar, p69.g gVar2, jh jhVar, cz czVar, float f, m3 m3Var, j6.w wVar, boolean z, String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-419474761);
        int iG3 = g51.d.G3(bfVar, str, i, 0, g51.d.FN(bfVar, z, i, 0, g51.d.F4(bfVar, wVar, i, 0, g51.d.DB(bfVar, m3Var, i, g51.d.CQ(bfVar, f, i, g51.d.CB(bfVar, czVar, i, g51.d.BT(bfVar, jhVar, i, g51.d.GB(bfVar, gVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.G5(bfVar, gVar, i, i))))))))));
        if (g51.d.J4(bfVar, iG3)) {
            jr jrVar = m3Var.K7;
            if (jrVar == null) {
                p99.d.B3("SignInAgainScreen needs a WelcomeScreenData whose knownAccount is set: the account to sign back in to");
                return;
            }
            int i24 = iG3 >> 6;
            int i39 = iG3 << 6;
            h75.bm.G(m3Var, jhVar, gVar, bVar, gVar2, null, false, null, z, null, null, bfVar, ((iG3 >> 18) & 14) | (i24 & 112) | (i39 & 896) | (i39 & 7168) | (i39 & 57344) | (234881024 & iG3), 0, 3808);
            Context contextT = h75.bm.T(bfVar);
            i10.d dVar = (i10.d) g17.b.C(i10.d.class, bfVar);
            h9.j.L(bfVar, dVar, (p69.j) g51.r.C(bfVar, bfVar.N(dVar), new d52.p(dVar, (byte) 3)));
            String str2 = jrVar.C;
            boolean zBooleanValue = ((Boolean) m3Var.L4.getValue()).booleanValue();
            k9 k9Var = m3Var.K2.C;
            J(str2, zBooleanValue, m3Var.NZ(), m3Var.M8(), m3Var.P8(), m3Var.P1(), h75.bm.X(m3Var, ((Boolean) m3Var.L2.getValue()).booleanValue(), bfVar), (p69.b) g51.r.C(bfVar, g51.r.D(iG3, 1048576) | bfVar.N(contextT) | bfVar.N(jrVar), new h38.g((Object) m3Var, (Object) contextT, (Object) jrVar, (byte) 22)), (p69.b) g51.r.C(bfVar, g51.r.D(iG3, 1048576) | bfVar.N(contextT), new c7(m3Var, contextT, (byte) 7)), dVar, czVar, f, wVar, str, bfVar, 0, (i24 & 896) | 64 | (i24 & 7168) | ((iG3 >> 9) & 57344) | ((iG3 >> 12) & 458752));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new js(gVar, bVar, gVar2, jhVar, czVar, f, m3Var, wVar, z, str, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0068  */
    public static final void L(String str, List list, p69.g gVar, p69.g gVar2, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(303853133);
        int iD5 = g51.d.D5(bfVar, wVar, i, 32, g51.d.GJ(bfVar, bVar, i, g51.d.GF(bfVar, gVar2, i, g51.d.GB(bfVar, gVar, i, g51.d.H7(bfVar, list, i, g51.d.F(bfVar, str, i, i))))));
        if (g51.d.J5(bfVar, iD5)) {
            g6 g6VarC4 = f93.h.C4(h9.CF, null, null, false, null, false, null, null, null, null, null, bVar, bfVar, 6, (iD5 >> 6) & 896, 4094);
            if ((iD5 & 112) != 32) {
                z = false;
                if ((iD5 & 64) != 0 && bfVar.N(list)) {
                    z = true;
                }
            } else {
                z = true;
            }
            wVar = j6.s.CF;
            dv.R(g6VarC4, str, wVar, null, false, null, null, null, null, null, null, (p69.j) g51.r.C(bfVar, g51.r.D(iD5, 2304) | z, new h23.q((Object) list, (Object) gVar, (Object) gVar2, (byte) 13)), bfVar, ((iD5 << 3) & 112) | 8 | ((iD5 >> 9) & 896), 0, 8184);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new mw(str, (Object) list, (Object) gVar, (Object) gVar2, (Object) bVar, wVar, i, (byte) 19);
        }
    }

    public static final void M(i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2056493977);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(dVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            h5 h5Var = (h5) bfVar.Q(h7.F);
            p69.b bVar = (p69.b) bfVar.Q(jf.B);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            byte b = 0;
            if (objBV == bsVar) {
                objBV = h9.j.BH(null);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            c6 c6Var2 = (c6) objBV2;
            boolean zL = bfVar.L(h5Var) | bfVar.L(bVar);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                ck ckVar = new ck((Object) h5Var, (Object) bVar, (Object) c6Var, (Object) c6Var2, (byte) 2);
                j6.w wVar = c8.B;
                objBV3 = k56.cr.CC(j6.s.CF, null, null, new k51.kt(ckVar, (byte) 3), new k56.c5(b), 27);
                bfVar.CQ(objBV3);
            }
            l7.B((j6.w) objBV3, i9.k.G(810135998, new h23.q((Object) dVar, c6Var, c6Var2, (byte) 21), bfVar), bfVar, 390);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f44.jf(dVar, i, (byte) 19);
        }
    }

    public static final String N(n4.t tVar) {
        g65.g gVarB3;
        n4.s sVar = tVar instanceof n4.s ? (n4.s) tVar : null;
        if (sVar == null || (gVarB3 = g65.g.M.B3(sVar.C, false)) == null) {
            return null;
        }
        return g65.j.C(gVarB3.L, ":/?#[]@&;=+,%");
    }

    public static boolean P(String str) {
        return p79.x.CF(str, "claude.ask", false);
    }

    public static final i42.b1 Q(Throwable th, long j, long j30, i42.p pVar) {
        i42.b1 b1Var = new i42.b1(j, g59.z.CJ);
        BM(b1Var, th, j30, pVar);
        return b1Var;
    }

    public static final h10.j R(h10.h hVar, h10.j jVar) {
        Set set = jVar.B;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue < hVar.N().size()) {
                arrayList.add(obj);
            }
        }
        List listDC = p52.b2.DC(arrayList);
        if (!(hVar instanceof h10.g)) {
            return h10.j.B38(jVar, p52.b2.DZ(listDC), null, 6);
        }
        Integer num = (Integer) p52.b2.C3(listDC);
        return num != null ? new h10.j(p52.v.B1(Integer.valueOf(num.intValue())), null, jVar.D, 2) : new h10.j(null, jVar.C, jVar.D, 1);
    }

    public static DateTimeFormatter S(String str, Locale locale, Map map) {
        String strN = ss.N("P:", str, locale.toLanguageTag());
        Object objWithDecimalStyle = ((LinkedHashMap) map).get(strN);
        if (objWithDecimalStyle == null) {
            objWithDecimalStyle = DateTimeFormatter.ofPattern(str, locale).withDecimalStyle(DecimalStyle.of(locale));
            map.put(strN, objWithDecimalStyle);
        }
        objWithDecimalStyle.getClass();
        return (DateTimeFormatter) objWithDecimalStyle;
    }

    public static final String T(d27.d dVar) {
        if (!(dVar instanceof d27.c) || X(dVar) == 0) {
            return null;
        }
        return i3.b.B8(((d27.c) dVar).B);
    }

    public static void V() {
        i08.h hVar = i08.h.JX;
    }

    public static final Integer W(d27.d dVar) {
        d27.b bVar = dVar instanceof d27.b ? (d27.b) dVar : null;
        if (bVar != null) {
            return Integer.valueOf(bVar.CF);
        }
        d27.c cVar = dVar instanceof d27.c ? (d27.c) dVar : null;
        Throwable th = cVar != null ? cVar.B : null;
        ClaudeRegionUnavailableException claudeRegionUnavailableException = th instanceof ClaudeRegionUnavailableException ? (ClaudeRegionUnavailableException) th : null;
        if (claudeRegionUnavailableException != null) {
            return claudeRegionUnavailableException.CF;
        }
        return null;
    }

    public static final int X(d27.d dVar) {
        if (dVar instanceof d27.b) {
            com.anthropic.claude.api.errors.b bVar = ((d27.b) dVar).CG;
            return (bVar == null || !((bVar instanceof ClaudeApiError$CloudflareChallengeError) || (bVar instanceof ClaudeApiError$CloudflareWaitingRoomError) || (bVar instanceof ClaudeApiError$UnknownPermissionError))) ? 0 : 7;
        }
        Throwable th = ((d27.c) dVar).B;
        if (th == null) {
            return 8;
        }
        if (th instanceof ClaudeRegionUnavailableException) {
            return 0;
        }
        return th instanceof IOException ? 2 : 8;
    }

    public static final int Z(g36.n nVar) {
        if (nVar.equals(g36.l.CH)) {
            return 2;
        }
        if (nVar.equals(g36.m.CH)) {
            return 3;
        }
        if (!(nVar instanceof g36.k)) {
            o80.k.X();
            return 0;
        }
        g36.v vVar = ((g36.k) nVar).CF;
        if (vVar == null) {
            return 7;
        }
        int iOrdinal = vVar.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? 6 : 5;
        }
        return 4;
    }
}
