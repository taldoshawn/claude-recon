package l60;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import b08.bb;
import b09.t;
import c29.w;
import c29.x;
import c42.s;
import c78.g0;
import c79.dj;
import c84.bs;
import c84.g5;
import c91.cs;
import com.anthropic.claude.settings.navigation.SettingsPageHint;
import d0.bn;
import d10.bk;
import d2.d3;
import d2.d7;
import d2.d8;
import d2.fn;
import d2.fs;
import d22.b7;
import d28.q;
import d37.gd;
import d50.dt;
import d51.bq;
import d51.c6;
import d51.cb;
import d54.cp;
import d54.ss;
import d55.ls;
import d55.lt;
import d68.l8;
import d68.l9;
import d68.lb;
import d68.lc;
import d71.g1;
import d71.hq;
import d71.ml;
import d71.mz;
import d71.q6;
import d71.qf;
import d71.r5;
import d72.fg;
import d72.kz;
import d72.l0;
import d94.b9;
import e4.dn;
import f53.bx;
import g51.n;
import g51.p;
import g82.b5;
import g90.d2;
import g90.r;
import h9.bf;
import h9.cj;
import h9.ct;
import j77.z;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import k26.b0;
import k51.bz;
import k51.c0;
import org.chromium.net.R;
import p52.b2;
import p52.b3;
import p52.bl;
import p52.v;
import p70.b8;
import q14.b1;
import q14.b4;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static volatile i9.d B;
    public static volatile i9.d C;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(p69.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(4174686);
        int iG5 = g51.d.G5(bfVar, bVar, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            d2.D(bVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1401fb, bfVar), v.S(new r(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c1, bfVar), null, false, false, bVar, 14)), null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1401fa, bfVar), 0, false, null, bfVar, iG5 & 14, 232);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.v(bVar, false, i, 0 == true ? 1 : 0);
        }
    }

    public static n B0() {
        return p.B(g0.class);
    }

    public static void B1() {
        cs csVar = cs.B;
    }

    public static n B2() {
        return p.B(dj.class);
    }

    public static n B3() {
        return p.B(bs.class);
    }

    public static n B4() {
        return p.B(g5.class);
    }

    public static n B5() {
        return p.B(d05.f.class);
    }

    public static n B6() {
        return p.B(bk.class);
    }

    public static n B7() {
        return p.B(b7.class);
    }

    public static n B8() {
        return p.B(q.class);
    }

    public static final void B9(Context context) {
        c54.b.B = new b63.b(context.getAssets(), (byte) 6);
    }

    public static void BB(bb bbVar) {
        bbVar.P(3);
        bbVar.P(8);
        boolean zG = bbVar.G();
        boolean zG2 = bbVar.G();
        if (zG) {
            bbVar.P(5);
        }
        if (zG2) {
            bbVar.P(6);
        }
    }

    public static void BC(bb bbVar) {
        int iH;
        int iH2 = bbVar.H(2);
        if (iH2 == 0) {
            bbVar.P(6);
            return;
        }
        int iV = V(bbVar, 5, 8, 16) + 1;
        if (iH2 == 1) {
            bbVar.P(iV * 7);
            return;
        }
        if (iH2 == 2) {
            boolean zG = bbVar.G();
            int i = zG ? 1 : 5;
            int i24 = zG ? 7 : 5;
            int i39 = zG ? 8 : 6;
            int i100 = 0;
            while (i100 < iV) {
                if (bbVar.G()) {
                    bbVar.P(7);
                    iH = 0;
                } else {
                    if (bbVar.H(2) == 3 && bbVar.H(i24) * i != 0) {
                        bbVar.N();
                    }
                    iH = bbVar.H(i39) * i;
                    if (iH != 0 && iH != 180) {
                        bbVar.N();
                    }
                    bbVar.N();
                }
                if (iH != 0 && iH != 180 && bbVar.G()) {
                    i100++;
                }
                i100++;
            }
        }
    }

    public static final b5 BD(l0 l0Var, p69.g gVar) {
        return new b5(l0Var.JX, kz.CL, kz.LastOpened, new hq(l0Var, gVar, (byte) 26), new fg((byte) 12), new d48.f(l0Var, (byte) 10), null, new ml(l0Var, (byte) 5), new qf((byte) 4), 64);
    }

    public static final f16.b7 BF(b9 b9Var) {
        int iX = fn.X(b9Var.JX);
        if (iX == 0) {
            return f16.b7.COULD_NOT_START;
        }
        if (iX == 1) {
            return f16.b7.BLOCKED_BY_CALL;
        }
        if (iX == 2) {
            return f16.b7.STOPPED_EARLY;
        }
        if (iX != 3) {
            return iX != 4 ? f16.b7.RATE_LIMITED : f16.b7.NOTHING_TO_SPEAK;
        }
        return f16.b7.COULD_NOT_PLAY_AUDIO;
    }

    public static final ImageDecoder.Source BG(w wVar, s sVar, boolean z) {
        q41.bf bfVarGF;
        if (wVar.getFileSystem() == q41.w.CF && (bfVarGF = wVar.GF()) != null) {
            return ImageDecoder.createSource(bfVarGF.toFile());
        }
        j82.g gVarM = wVar.M();
        if (gVarM instanceof c29.b) {
            return ImageDecoder.createSource(sVar.B.getAssets(), ((c29.b) gVarM).D);
        }
        if (!(gVarM instanceof c29.j) || Build.VERSION.SDK_INT < 29) {
            if (gVarM instanceof x) {
                x xVar = (x) gVarM;
                if (xVar.D.equals(sVar.B.getPackageName())) {
                    return ImageDecoder.createSource(sVar.B.getResources(), xVar.F);
                }
            }
            if ((gVarM instanceof c29.h) && (Build.VERSION.SDK_INT >= 30 || !z || ((c29.h) gVarM).D.isDirect())) {
                return ImageDecoder.createSource(((c29.h) gVarM).D);
            }
        } else {
            try {
                AssetFileDescriptor assetFileDescriptor = ((c29.j) gVarM).F;
                Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource(new c29.b5(assetFileDescriptor, (byte) 0));
            } catch (ErrnoException unused) {
            }
        }
        return null;
    }

    public static final void BH(t tVar, long j, long j30, long j60, boolean z) {
        cj cjVar = (cj) tVar.CG;
        cj cjVar2 = (cj) tVar.CJ;
        cj cjVar3 = (cj) tVar.CH;
        if (!k2.d.F(((k2.d) cjVar3.getValue()).B, j60) || !k2.h.D(tVar.BV(), j) || z) {
            ((cj) tVar.CF).setValue(new k2.h(j));
            cjVar3.setValue(new k2.d(j60));
            if (z) {
                cjVar.setValue(new k2.d(k2.d.L(k2.d.L(j30, j60), k2.d.L(((k2.d) cjVar2.getValue()).B, ((k2.d) cjVar.getValue()).B))));
            }
        }
        cjVar2.setValue(new k2.d(k2.d.L(j30, j60)));
    }

    public static final String BJ(SettingsPageHint settingsPageHint, String str, j20.s sVar, ls lsVar, lt ltVar) {
        String strC1;
        h64.f fVar = settingsPageHint.D;
        h64.d dVar = fVar instanceof h64.d ? (h64.d) fVar : null;
        if (dVar == null || ((Boolean) ltVar.invoke(dVar.B)).booleanValue()) {
            String str2 = settingsPageHint.B;
            gd gdVar = new gd(sVar, j20.s.class, "isKnownOff", "isKnownOff()Z", 0, (byte) 21);
            Map map = com.anthropic.claude.settings.f.B;
            boolean zEquals = str2.equals("reflect");
            p52.b9 b9Var = p52.b9.CF;
            if (zEquals && ((Boolean) gdVar.get()).booleanValue()) {
                strC1 = j77.w.C1(cp.B, str, v.T("settings", settingsPageHint.B), b9Var);
            } else {
                if (!p70.q.H(settingsPageHint.B, "capabilities?memory-apps-or-web") || ((Boolean) lsVar.invoke()).booleanValue()) {
                    return null;
                }
                strC1 = j77.w.C1(cp.B, str, b2.BT(p79.x.DQ("/customize/memory/apps", new char[]{'/'}, 0, 6), 1), b9Var);
            }
        } else {
            strC1 = j77.w.C1(cp.B, str, v.T("directory", dVar.B), p52.bk.BP(dVar.C));
        }
        return g65.m.BD(strC1, "no_universal_links");
    }

    public static final void C(j6.w wVar, boolean z, p69.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(187495922);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, wVar, i, 4, g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, z, i, i))))) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412e2, bfVar);
            bz bzVarK = c0.K(bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141825, bfVar);
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, false, new c6((byte) 2));
            wVar = j6.s.CF;
            cb.D(strS2, null, null, bVar2, dn.F(wVar, 1.0f), c0.D(wVar, bzVarK, new bz[0], bfVar, 6), false, false, null, 0, null, 0.0f, null, null, null, i9.k.G(1369250860, new d52.c((byte) 0, (Object) bzVarK, (Object) bVar, strS, z), bfVar), bfVar, 3504, 1572864, 65472);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dt(z, bVar, wVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void D(final long j, final j6.w wVar, final float f, final p69.b bVar, final lc lcVar, h9.m mVar, final int i) {
        mz mzVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(39120741);
        byte b = 0;
        Object[] objArr = 0;
        int iHJ = g51.d.HJ(bfVar, lcVar, i, g51.d.GH(bfVar, bVar, i, 0, g51.d.BK(bfVar, f, i, 0, g51.d.B5(bfVar, wVar, i, 0, g51.d.D(bfVar, j, i, i)))));
        if (g51.d.J8(bfVar, iHJ)) {
            bfVar.CD(614513226);
            if (lcVar.F) {
                bfVar.CD(1813040429);
                r5 r5Var = lcVar.C;
                boolean z = true;
                if ((((iHJ & 7168) ^ 3072) <= 2048 || !bfVar.L(bVar)) && (iHJ & 3072) != 2048) {
                    z = false;
                }
                boolean z8 = true;
                if ((((iHJ & 14) ^ 6) <= 4 || !bfVar.K(j)) && (iHJ & 6) != 4) {
                    z8 = false;
                }
                boolean zL = z8 | z | bfVar.L(r5Var);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = new mz(bVar, new lb(j), true, new l8(lcVar, b), new fs(lcVar, objArr == true ? 1 : 0, (byte) 12));
                    bfVar.CQ(objBV);
                }
                mzVar = (mz) objBV;
                bfVar.Z(false);
            } else {
                bfVar.CD(1813241587);
                bfVar.Z(false);
                mzVar = null;
            }
            h9.j.C(q6.B.B(mzVar), i9.k.G(682790282, new l9(j, wVar, lcVar, f), bfVar), bfVar, 56);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d68.gp
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    l60.d.D(j, wVar, f, bVar, lcVar, (h9.m) obj, iC2);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void F(j6.w wVar, lc lcVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1935813372);
        int iH7 = g51.d.H7(bfVar, lcVar, i, g51.d.P(bfVar, wVar, i, 1, i));
        if (g51.d.J6(bfVar, iH7)) {
            bfVar.CD(973790229);
            wVar = j6.s.CF;
            g1.Z(wVar, lcVar.B, bfVar, iH7 & 14);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bq(wVar, (Object) lcVar, i, (byte) 18);
        }
    }

    public static final String G(String str) {
        return b0.B4(str) ? "" : g18.g.B(z.C0(str));
    }

    public static final long H(t tVar, k2.f fVar) {
        return k2.d.M(k2.d.L(fVar.M(), ((k2.d) ((cj) tVar.CG).getValue()).B), ((k2.d) ((cj) tVar.CJ).getValue()).B);
    }

    public static final String J(String str) {
        return b0.B4(str) ? str : G(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Serializable K(q14.n nVar) {
        if (nVar != 0) {
            if (nVar instanceof b4) {
                Map map = (Map) nVar;
                LinkedHashMap linkedHashMap = new LinkedHashMap(bl.B7(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), K((q14.n) entry.getValue()));
                }
                return linkedHashMap;
            }
            if (nVar instanceof q14.f) {
                Iterable iterable = (Iterable) nVar;
                ArrayList arrayList = new ArrayList(b3.B5(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(K((q14.n) it.next()));
                }
                return arrayList;
            }
            if (nVar instanceof b1) {
                return null;
            }
            if (nVar instanceof q14.b9) {
                q14.b9 b9Var = (q14.b9) nVar;
                if (b9Var.D()) {
                    return b9Var.B();
                }
                Serializable serializableH = q14.p.H(b9Var);
                return (serializableH == null && (serializableH = p79.b4.BL(b9Var.B())) == null) ? b9Var.B() : serializableH;
            }
        }
        o80.k.X();
        return null;
    }

    public static final String L(String str) {
        return ss.N("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '", str, "')");
    }

    public static final String M(String str, q12.f fVar) {
        StringBuilder sbW = z7.d.W("Cannot deserialize ", str, " with '");
        sbW.append(b8.B(fVar.getClass()).D());
        sbW.append("'. This serializer can only be used with SavedStateDecoder. Use 'decodeFromSavedState' instead.");
        return sbW.toString();
    }

    public static final String N(String str, q12.g gVar) {
        StringBuilder sbW = z7.d.W("Cannot serialize ", str, " with '");
        sbW.append(b8.B(gVar.getClass()).D());
        sbW.append("'. This serializer can only be used with SavedStateEncoder. Use 'encodeToSavedState' instead.");
        return sbW.toString();
    }

    public static float P(long j, long j30) {
        float f = (int) (j30 >> 32);
        float f22 = (int) (j30 & 4294967295L);
        int i = (int) (j >> 32);
        int i24 = (int) (j & 4294967295L);
        return Math.max(Math.max((float) Math.hypot(Float.intBitsToFloat(i), Float.intBitsToFloat(i24)), (float) Math.hypot(f - Float.intBitsToFloat(i), Float.intBitsToFloat(i24))), Math.max((float) Math.hypot(Float.intBitsToFloat(i), f22 - Float.intBitsToFloat(i24)), (float) Math.hypot(f - Float.intBitsToFloat(i), f22 - Float.intBitsToFloat(i24))));
    }

    public static final k2.f Q(t tVar) {
        return i3.b.Q(k2.d.M(((k2.d) ((cj) tVar.CG).getValue()).B, ((k2.d) ((cj) tVar.CH).getValue()).B), tVar.BV());
    }

    public static final k2.f R(d7 d7Var, d3 d3Var) {
        if (d3Var == null) {
            return null;
        }
        bn bnVar = d7Var.F;
        Object[] objArr = bnVar.B;
        int i = bnVar.C;
        for (int i24 = 0; i24 < i; i24++) {
            if (p70.q.H(((d8) objArr[i24]).K3, d3Var)) {
                if (d3Var.K2) {
                    return !d3Var.K7 ? d3Var.K5 : i3.b.Q(d3Var.FQ().BR(m3.d.V(d3Var), 0L, (6 & 4) != 0), o6.p.B4(m3.d.V(d3Var).CH));
                }
                return null;
            }
        }
        return null;
    }

    public static float S(float f, float f22) {
        float f59 = 0.0f;
        int i = 0;
        float f83 = 1.0f;
        while (i < 20) {
            float f100 = (f59 + f83) / 2.0f;
            if (T(f100, f22) >= f) {
                f83 = f100;
                f100 = f59;
            }
            i++;
            f59 = f100;
        }
        return f59;
    }

    public static float T(float f, float f22) {
        return Math.max(2.0f, j93.cp.Q.B(f) * (f22 + 1.0f));
    }

    public static int V(bb bbVar, int i, int i24, int i39) {
        l58.m.N(Math.max(Math.max(i, i24), i39) <= 31);
        int i100 = (1 << i) - 1;
        int i101 = (1 << i24) - 1;
        l39.h.D(l39.h.D(i100, i101), 1 << i39);
        if (bbVar.C() < i) {
            return -1;
        }
        int iH = bbVar.H(i);
        if (iH == i100) {
            if (bbVar.C() < i24) {
                return -1;
            }
            int iH2 = bbVar.H(i24);
            iH += iH2;
            if (iH2 == i101) {
                if (bbVar.C() < i39) {
                    return -1;
                }
                return bbVar.H(i39) + iH;
            }
        }
        return iH;
    }

    public static final String W(d27.d dVar) {
        com.anthropic.claude.api.errors.b bVar;
        d27.b bVar2 = dVar instanceof d27.b ? (d27.b) dVar : null;
        if (bVar2 == null || (bVar = bVar2.CG) == null) {
            return null;
        }
        return bVar.B3();
    }

    public static final void X(bx bxVar, h64.c cVar) {
        f53.d3 d3VarC = f53.bz.C(cVar.B, cVar.C);
        if (d3VarC != null) {
            bxVar.J.R(null, d3VarC);
        }
    }

    public static d33.bf Z() {
        return d33.bf.C;
    }
}
