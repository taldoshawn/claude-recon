package h02;

import android.app.Activity;
import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.RemoteException;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c72.bt;
import c72.bv;
import com.google.android.play.core.integrity.IntegrityServiceException;
import com.google.android.play.core.integrity.StandardIntegrityException;
import d2.f8;
import d2.fn;
import d3.d3;
import d3.d9;
import d37.hs;
import d54.ss;
import d54.v7;
import d72.nw;
import d89.cg;
import d98.cg6;
import f36.bg5;
import f4.cc;
import f4.cd;
import f44.p6;
import g82.fh;
import g90.d2;
import g90.g8;
import h0.bw;
import h0.cs;
import h0.h4;
import h0.kl;
import h14.f2;
import h14.g1;
import h19.cw;
import h34.cm;
import h75.bx;
import h75.c0;
import h75.c1;
import h75.hb;
import h85.c2;
import h85.c3;
import h85.d6;
import h88.dq;
import h9.c6;
import h9.ct;
import i05.cl;
import i05.cn;
import i75.cf;
import i79.bs;
import j77.fc;
import j93.cp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import k51.cx;
import k56.cr;
import k56.fq;
import k56.g4;
import k56.q0;
import kotlinx.serialization.SerializationException;
import m90.l2;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b5 {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;

    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    public static final void B(String str, p69.g gVar, String str2, j6.w wVar, boolean z, boolean z8, boolean z10, p69.j jVar, int i, cc ccVar, kl klVar, p69.j jVar2, h9.m mVar, int i24, int i39, int i100) {
        int i101;
        boolean z11;
        int i102;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(940561334);
        int iG2 = g51.d.G2(bfVar, i, i24, i100, g51.d.GZ(bfVar, jVar, i24, i100, g51.d.F5(bfVar, false, i24, i100, g51.d.DN(bfVar, z10, i24, i100, g51.d.D6(bfVar, z8, i24, i100, g51.d.CP(bfVar, z, i24, i100, g51.d.C5(bfVar, wVar, i24, i100, g51.d.BB(bfVar, str2, i24, g51.d.G7(bfVar, gVar, i24, g51.d.F(bfVar, str, i24, i24))))))))));
        int i103 = i100 & 1024;
        if (i103 != 0) {
            i101 = i39 | 6;
        } else {
            i101 = i39;
            if ((i39 & 6) == 0) {
                i101 = i39 | (bfVar.L(ccVar) ? 4 : 2);
            }
        }
        if ((i39 & 48) == 0) {
            if ((i100 & 2048) == 0) {
                i102 = bfVar.L(klVar) ? 32 : 16;
            }
            i101 |= i102;
        }
        int i104 = i100 & 4096;
        if (i104 != 0) {
            i101 |= 384;
        } else if ((i39 & 384) == 0) {
            i101 |= bfVar.N(jVar2) ? 256 : 128;
        }
        if ((306783379 & iG2) == 306783378) {
            z11 = (i101 & 147) != 146;
        }
        if (bfVar.C1(z11, iG2 & 1)) {
            bfVar.C6();
            if ((i24 & 1) == 0 || bfVar.BC()) {
                if ((i100 & 16) != 0) {
                    z = false;
                }
                if ((i100 & 32) != 0) {
                    z8 = false;
                }
                if ((i100 & 256) != 0) {
                    jVar = new i9.d(-1527846260, new p6(str2, (byte) 21), true);
                    iG2 &= -234881025;
                }
                if (i103 != 0) {
                    ccVar = cc.C;
                }
                if ((i100 & 2048) != 0) {
                    klVar = g04.b.L(0L, bfVar, 48, 1);
                }
                if (i104 != 0) {
                    jVar2 = null;
                }
            } else {
                bfVar.C4();
                if ((i100 & 256) != 0) {
                    iG2 &= -234881025;
                }
            }
            bfVar.B0();
            int i105 = iG2 >> 3;
            K(str, gVar, wVar, z, z8, i, i9.k.G(1923210717, new d72.s((Object) klVar, z10, (Object) ccVar, (Object) str2, (Object) str, (Object) jVar, (Object) jVar2, (byte) 20), bfVar), bfVar, (iG2 & 14) | 1572864 | (iG2 & 112) | (i105 & 896) | (i105 & 7168) | (i105 & 57344) | ((iG2 >> 12) & 458752));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h19.bf(str, gVar, str2, wVar, z, z8, z10, jVar, i, ccVar, klVar, jVar2, i24, i39, i100);
        }
    }

    public static final h52.m B0(int i) {
        if (i == -100) {
            return h52.m.INTERNAL_ERROR;
        }
        switch (i) {
            case -18:
            case -17:
                return h52.m.CLIENT_TRANSIENT_ERROR;
            case -16:
                return h52.m.CLOUD_PROJECT_NUMBER_INVALID;
            case -15:
                return h52.m.PLAY_SERVICES_VERSION_OUTDATED;
            case -14:
                return h52.m.PLAY_STORE_VERSION_OUTDATED;
            case -13:
            case -11:
            case -10:
                return h52.m.NONCE_INVALID;
            case -12:
                return h52.m.GOOGLE_SERVER_UNAVAILABLE;
            case -9:
                return h52.m.CANNOT_BIND_TO_SERVICE;
            case -8:
                return h52.m.TOO_MANY_REQUESTS;
            case -7:
                return h52.m.APP_UID_MISMATCH;
            case -6:
                return h52.m.PLAY_SERVICES_NOT_FOUND;
            case -5:
                return h52.m.APP_NOT_INSTALLED;
            case -4:
                return h52.m.PLAY_STORE_ACCOUNT_NOT_FOUND;
            case -3:
                return h52.m.NETWORK_ERROR;
            case -2:
                return h52.m.PLAY_STORE_NOT_FOUND;
            case -1:
                return h52.m.API_NOT_AVAILABLE;
            default:
                return h52.m.OTHER;
        }
    }

    public static void B1() {
        h47.c cVar = h47.c.JX;
    }

    public static final boolean B2(long j) {
        return j != 9205357640488583168L && Float.intBitsToFloat((int) (j >> 32)) > 0.0f && Float.intBitsToFloat((int) (j & 4294967295L)) > 0.0f;
    }

    public static final boolean B3(g21.k kVar, g21.n nVar) {
        h72.b.C.getClass();
        return g21.p.N(kVar, h72.b.J()) && g21.p.C(kVar, nVar);
    }

    public static final float B4(long j, long j30, boolean z) {
        if (!B2(j) || !B2(j30)) {
            return 5.0f;
        }
        float fX = X(j, j30);
        if (z) {
            fX = Math.min(fX, 1.0f);
        }
        float f = 6.0f / fX;
        return f > 1.0f ? f : Math.max(5.0f, W(j, j30));
    }

    public static final h52.m B5(Throwable th) {
        if (th instanceof IntegrityServiceException) {
            return B0(((IntegrityServiceException) th).D());
        }
        if (th instanceof StandardIntegrityException) {
            return B0(((StandardIntegrityException) th).D());
        }
        if (th instanceof RemoteException) {
            return h52.m.PLAY_STORE_APP_CONNECTION_LOST;
        }
        return null;
    }

    public static h88.ct B6(double d, double d42) {
        dq dqVar;
        double dH = p76.v.H(Math.max(Math.min(d / 130.0d, d42 / 160.0d), Math.min(d / 269.0d, d42 / 99.0d)), 0.8d, 1.0d);
        double dRint = Math.rint((d / dH) * 100.0d) / 100.0d;
        if (Math.rint((d42 / dH) * 100.0d) / 100.0d < 280.0d) {
            dqVar = dRint < 250.0d ? dq.Small : dq.Wide;
        } else {
            dqVar = dRint < 250.0d ? dq.Tall : dq.Large;
        }
        return new h88.ct(d, d42, dqVar, dH);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051 A[EDGE_INSN: B:25:0x0051->B:26:0x0052 BREAK  A[LOOP:0: B:17:0x0036->B:23:0x004a]] */
    public static final g65.c B7(g65.c cVar, String str) {
        Object lVar;
        try {
            lVar = cVar.B40(str);
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        if (lVar instanceof p51.l) {
            lVar = null;
        }
        g65.c cVar2 = (g65.c) lVar;
        if (cVar2 != null && cVar2.B39().equals(cVar.B39())) {
            String str2 = cVar2.K1;
            if (!p79.b5.C5(str2, "/", false)) {
                str2 = null;
                break;
            }
            int i = 0;
            if (!p79.b5.C5(str2, "//", false)) {
                while (true) {
                    if (i >= str2.length()) {
                        k26.b8.B(str2);
                        break;
                    }
                    char cCharAt = str2.charAt(i);
                    if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                        str2 = null;
                        break;
                    }
                    i++;
                }
            } else {
                str2 = null;
                break;
            }
            if (str2 != null) {
                return cVar2;
            }
        }
        return null;
    }

    public static final boolean B8(g21.k kVar, g21.n nVar) {
        h72.b.C.getClass();
        return g21.p.N(kVar, h72.b.J()) && g21.p.N(kVar, nVar);
    }

    public static final void B9(h85.b3 b3Var, float f, h87.v vVar, h84.c cVar, h87.bb bbVar) {
        float f22 = cVar.B;
        float fMax = f > 0.0f ? f22 + Math.max(c.B9(cVar) * f, Math.min(c.B8(cVar), c.B9(cVar))) : f22 - 4.0f;
        float f59 = fMax + 4.0f;
        if (f59 < cVar.D) {
            b3Var.BG(new c3(h84.c.B38(cVar, f59, 0.0f, 0.0f, 0.0f, 14), Math.min(c.B8(cVar), (cVar.D - fMax) - 4.0f) / 2.0f, 4), vVar, null);
        }
        if (f > 0.0f) {
            b3Var.BF(new c3(h84.c.B38(cVar, 0.0f, 0.0f, fMax, 0.0f, 11), Math.min(c.B8(cVar), c.B9(cVar)) / 2.0f, 4), b3Var.M(bbVar, cVar, 1.0d), null);
        }
        b3Var.BG(new c2(c.Z(cVar.D - (c.B8(cVar) / 2.0f), c.B6(cVar), Math.min(c.B8(cVar), 4.0f) / 2.0f)), (h87.v) p52.b2.CC(bbVar.CW()), null);
    }

    public static final boolean BB(g56.b bVar) {
        Object next;
        p52.d dVar = new p52.d(g33.h.KC, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
        } while (!((g33.h) next).CF.equals(bVar.C));
        g33.h hVar = (g33.h) next;
        return (hVar == null || hVar.CH) ? false : true;
    }

    public static final List BC(h48.c2 c2Var, boolean z, boolean z8, h9.m mVar, int i) {
        if ((i & 4) != 0) {
            z8 = false;
        }
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1417bd, mVar);
        String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1417c3, mVar);
        String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a28, mVar);
        String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1417be, mVar);
        String strS5 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1417bf, mVar);
        h48.bn bnVar = h48.bn.CHATS;
        boolean z10 = true;
        if (!z8 && !c2Var.CD(bnVar, z)) {
            z10 = false;
        }
        h48.bn bnVar2 = h48.bn.PROJECTS;
        boolean zCD = c2Var.CD(bnVar2, z);
        h48.bn bnVar3 = h48.bn.CODE;
        boolean zCD2 = c2Var.CD(bnVar3, z);
        h48.bn bnVar4 = h48.bn.ARTIFACTS;
        boolean zCD3 = c2Var.CD(bnVar4, z);
        h48.bn bnVar5 = h48.bn.ROUTINES;
        boolean zCD4 = c2Var.CD(bnVar5, z);
        i45.f fVarB4 = c2Var.B4();
        h9.bf bfVar = (h9.bf) mVar;
        boolean zM = bfVar.M(z10) | bfVar.M(zCD) | bfVar.M(zCD2) | bfVar.M(zCD3) | bfVar.M(zCD4) | bfVar.L(strS) | bfVar.L(strS2) | bfVar.L(strS3) | bfVar.L(strS4) | bfVar.L(strS5) | bfVar.L(fVarB4);
        Object objBV = bfVar.BV();
        if (zM || objBV == h9.l.B) {
            p53.d dVarP = p52.v.P();
            int i24 = 0;
            int i39 = 24;
            if (z10) {
                dVarP.add(new h48.bp(bnVar, g98.d.F.C7, strS, i24, i39));
            }
            if (zCD) {
                dVarP.add(new h48.bp(bnVar2, g98.d.F.J1, strS2, 0, 24));
            }
            if (zCD2) {
                dVarP.add(new h48.bp(bnVar3, g98.d.F.CQ, strS4, i24, i39));
            }
            if (zCD3) {
                dVarP.add(new h48.bp(bnVar4, g98.d.F.B3, strS3, i24, i39));
            }
            if (zCD4) {
                dVarP.add(new h48.bp(bnVar5, g98.d.F.CK, strS5, i24, i39));
            }
            if (fVarB4 != null) {
                dVarP.add(new h48.bp(h48.bn.ON_DEMAND_ONE, g98.d.F.DH, fVarB4.B, fVarB4.C ? 2 : 1, 16));
            }
            objBV = p52.v.J(dVarP);
            bfVar.CQ(objBV);
        }
        return (List) objBV;
    }

    public static final cn BD(h9.m mVar) {
        p69.g gVar = (p69.g) g51.r.C(mVar, false, new cm((byte) 29));
        return ((h38.c) l01.b.Q(p70.b8.B(h38.c.class), l01.b.L(p70.b8.B(h38.c.class)), null, gVar, mVar, 4)).CF;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static final i57.b BF(String str, boolean z, h9.m mVar, int i) {
        boolean z8;
        if (((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(str)) {
            z8 = (i & 6) == 4;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (z8 || objBV == h9.l.B) {
            objBV = new i57.b(z);
            bfVar.CQ(objBV);
        }
        i57.b bVar = (i57.b) objBV;
        boolean zL = bfVar.L(bVar);
        boolean z10 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.M(z)) && (i & 48) != 32) {
            z10 = false;
        }
        h9.j.R((p69.b) g51.r.C(bfVar, z10 | zL, new g8((Object) bVar, z, (byte) 13)), bfVar);
        return bVar;
    }

    public static final i81.b BG(String str, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
        return (i81.b) l01.b.R(p70.b8.B(i81.b.class), "project_text_form_typed", g51.p.B(bs.class), (p69.g) g51.r.C(bfVar, false, new i81.c((byte) 0)), null, (p69.g) g51.r.C(bfVar, bfVar.L(str) | bfVar.N(b2Var), new d56.z(str, b2Var, (byte) 8)), bfVar, 3120, 16);
    }

    public static final Object BH(d0.bn bnVar) {
        if (bnVar.M()) {
            o80.k.B0("List is empty.");
            return null;
        }
        int i = bnVar.C - 1;
        Object objK = bnVar.K(i);
        bnVar.Q(i);
        return objK;
    }

    public static final void BJ(c72.bb bbVar, String str, c72.c2 c2Var, c72.b3 b3Var, Long l) {
        c72.bb.D(bbVar, c72.h.LOGIN, c2Var, str, null, l, b3Var, null, null, null, null, null, null, null, null, 16328);
    }

    public static final void BL(c72.bb bbVar, String str, String str2, boolean z) {
        bt btVar = new bt(str2);
        c72.bb.D(bbVar, c72.h.LOGIN, btVar, str, null, null, null, null, null, null, null, null, null, null, null, 16376);
        if (z) {
            c72.bb.D(bbVar, c72.h.SIGNUP, btVar, str, null, null, null, null, null, null, null, null, null, null, null, 16376);
        }
    }

    public static final void BM(c72.bb bbVar, String str, boolean z) {
        BL(bbVar, str, "different_account", z);
    }

    public static final void BN(c72.bb bbVar, String str, d27.d dVar) {
        com.anthropic.claude.api.errors.b bVar;
        bv bvVar = new bv(dVar);
        c72.bb.D(bbVar, c72.h.LOGIN, bvVar, str, null, null, null, null, null, null, null, null, null, null, null, 16376);
        d27.b bVar2 = dVar instanceof d27.b ? (d27.b) dVar : null;
        if (bVar2 == null || (bVar = bVar2.CG) == null || !bVar.J()) {
            return;
        }
        c72.bb.D(bbVar, c72.h.SIGNUP, bvVar, str, null, null, null, null, null, null, null, null, null, null, null, 16376);
    }

    public static final void BP(c72.bb bbVar, String str, boolean z) {
        BL(bbVar, str, "account_on_hold", z);
    }

    public static final void BQ(c72.bb bbVar, String str, c78.j jVar, boolean z) {
        bv bvVar = new bv(12, "client_error", false, "missing_organization");
        c72.bb.D(bbVar, c72.h.LOGIN, bvVar, str, null, null, null, null, null, null, null, null, null, null, null, 16376);
        if (z) {
            c72.bb.D(bbVar, c72.h.SIGNUP, bvVar, str, null, null, null, null, null, null, null, null, null, null, null, 16376);
        }
        g59.b1 b1Var = g59.b1.B;
        g59.b1.K(g59.z.CG, "Signed in, but the account has no chat-capable organization", new g59.b2[]{new g59.b2("membership_count", Integer.valueOf(jVar.J.size()))}, null, p52.v.S("missing_organization"), 40);
    }

    public static final void BR(c72.bb bbVar, String str, c1 c1Var) {
        String str2;
        if (c1Var.equals(c0.CH)) {
            str2 = "login_attempt_superseded";
        } else if (c1Var.equals(h75.c2.CH)) {
            str2 = "sso_sign_in_replaced";
        } else {
            if (!c1Var.equals(bx.CH)) {
                o80.k.X();
                return;
            }
            str2 = "signed_in_elsewhere";
        }
        BJ(bbVar, str, new bt(str2), null, null);
    }

    public static final void BS(c72.bb bbVar, String str, c72.b3 b3Var, long j) {
        c72.bb.D(bbVar, c72.h.SIGNUP, c72.c1.CH, str, null, Long.valueOf(j), b3Var, null, null, null, null, null, null, null, null, 16328);
    }

    public static final boolean BT(long j, long j30) {
        if (!B2(j) || !B2(j30)) {
            return false;
        }
        int i = (int) (j >> 32);
        int i24 = (int) (j30 & 4294967295L);
        return Math.abs((Float.intBitsToFloat(i24) * Float.intBitsToFloat(i)) - (Float.intBitsToFloat((int) (j & 4294967295L)) * Float.intBitsToFloat((int) (j30 >> 32)))) <= Float.intBitsToFloat(i24) * (Float.intBitsToFloat(i) * Math.max(0.01f, 1.0f / Math.min(k2.h.H(j), k2.h.H(j30))));
    }

    public static g51.n BV() {
        return g51.p.B(i54.k.class);
    }

    public static g51.n BW() {
        return g51.p.B(i66.l.class);
    }

    public static final d0.bn BX(d0.bn bnVar, p69.g gVar) {
        if (bnVar.C > 1) {
            byte b = 0;
            cl clVar = (cl) gVar;
            Comparable comparable = (Comparable) clVar.invoke(bnVar.K(0));
            int i = bnVar.C;
            int i24 = 1;
            while (i24 < i) {
                Comparable comparable2 = (Comparable) clVar.invoke(bnVar.K(i24));
                if (comparable.compareTo(comparable2) > 0) {
                    d0.bn bnVar2 = new d0.bn(bnVar.C);
                    Object[] objArr = bnVar.B;
                    int i39 = bnVar.C;
                    for (int i100 = 0; i100 < i39; i100++) {
                        bnVar2.C(objArr[i100]);
                    }
                    d0.bl blVar = bnVar2.D;
                    if (blVar == null) {
                        blVar = new d0.bl(bnVar2, b);
                        bnVar2.D = blVar;
                    }
                    if (((d0.bn) blVar.CG).C > 1) {
                        p52.b6.B9(blVar, new d88.d(gVar));
                    }
                    return bnVar2;
                }
                i24++;
                comparable = comparable2;
            }
        }
        return bnVar;
    }

    public static final String BZ(long j) {
        String str;
        if (j < 5000) {
            str = "under_5s";
        } else if (j < 15000) {
            str = "under_15s";
        } else if (j < 60000) {
            str = "under_1m";
        } else {
            str = j < 300000 ? "under_5m" : "longer";
        }
        return "sso_page_returned_empty.".concat(str);
    }

    public static final void C(String str, String str2, String str3, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1531056617);
        int iGJ = g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            F(new i79.f(str, str2), str3, bVar, bVar2, bfVar, (iGJ >> 3) & 8176);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i79.h(str, str2, str3, bVar, bVar2, i, (byte) 1);
        }
    }

    public static h88.ct C0() {
        return new h88.ct(179.0d, 204.0d, dq.Small, 1.0d);
    }

    public static final d12.x C1(i11.g gVar, String str, boolean z) {
        List list;
        Object next;
        List list2;
        Object next2;
        List list3;
        Object next3;
        if (str == null) {
            return null;
        }
        if (z) {
            Set set = d12.b2.C;
            d12.w wVarC = gVar.C("voice");
            if (wVarC != null && (list3 = wVarC.C) != null) {
                Iterator it = list3.iterator();
                do {
                    next3 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    next3 = it.next();
                } while (!p70.q.H(((d12.x) next3).B, str));
                return (d12.x) next3;
            }
        } else {
            Set set2 = d12.b2.C;
            d12.w wVarC2 = gVar.C("chat");
            if (wVarC2 != null && (list2 = wVarC2.C) != null) {
                Iterator it2 = list2.iterator();
                do {
                    next2 = null;
                    if (!it2.hasNext()) {
                        break;
                    }
                    next2 = it2.next();
                } while (!p70.q.H(((d12.x) next2).B, str));
                d12.x xVar = (d12.x) next2;
                if (xVar != null) {
                    return xVar;
                }
            }
            Set set3 = d12.b2.C;
            d12.w wVarC3 = gVar.C("voice");
            if (wVarC3 != null && (list = wVarC3.C) != null) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    next = it3.next();
                    if (p70.q.H(((d12.x) next).B, str)) {
                        return (d12.x) next;
                    }
                }
                next = null;
                return (d12.x) next;
            }
        }
        return null;
    }

    public static final d12.c1 C2(i11.g gVar, String str) {
        d12.c1 c1VarC;
        String strF;
        Set set = d12.b2.C;
        d12.b0 b0VarM = gVar.M("voice");
        if (b0VarM == null || str == null) {
            c1VarC = null;
        } else {
            c1VarC = str.equals(b0VarM.C) ? b0VarM.D : b0VarM.C(str);
        }
        d12.bq bqVar = d12.c1.D9;
        String strD = c1VarC != null ? d12.z.D(c1VarC) : null;
        if (c1VarC == null || (strF = d12.z.F(c1VarC)) == null) {
            strF = "off";
        }
        bqVar.getClass();
        return strD != null ? new d12.bv(strD, strF) : new d12.bx(strF);
    }

    public static final void D(String str, String str2, String str3, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(110133846);
        int iGJ = g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            F(new i79.g(str, str2), str3, bVar, bVar2, bfVar, (iGJ >> 3) & 8176);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i79.h(str, str2, str3, bVar, bVar2, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    public static final void F(i79.j jVar, String str, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        boolean z;
        String strB7;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(428733453);
        int iGF = g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.H4(bfVar, jVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            if (((iGF & 14) ^ 6) <= 4 || !bfVar.N(jVar)) {
                z = (iGF & 6) == 4;
            }
            int i24 = 0;
            i79.d dVar = (i79.d) l01.b.Q(p70.b8.B(i79.d.class), g04.b.BP(l01.b.L(p70.b8.B(i79.d.class)), jVar), null, (p69.g) g51.r.C(bfVar, bfVar.N(b2Var) | z, new i54.bn((Object) jVar, (Object) b2Var, (byte) 21)), bfVar, 4);
            Class cls = null;
            i3.b.K(dVar.CG, (p69.j) g51.r.C(bfVar, g51.r.D(iGF, 2048), new d52.bm(bVar2, (byte) 7)), bfVar, 0);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141ab1, new Object[]{k33.b1.C(k33.b1.W(d81.m.Q(k33.h.B(str), bfVar), 60))}, bfVar);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14106a, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141ab0, bfVar);
            boolean zM8 = dVar.M8();
            boolean zDF = dVar.DF();
            d27.d dVarG = dVar.G();
            if (dVarG == null) {
                bfVar.CD(-833576196);
                bfVar.Z(false);
                strB7 = null;
            } else {
                bfVar.CD(-303984219);
                strB7 = fc.B7(dVarG, bfVar);
                bfVar.Z(false);
            }
            d2.R(strT, strS, strS2, g86.bj.CH, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(dVar), new cf(0, dVar, cls, "", "9f6f9bbc93c1", i24, (byte) 6))), bVar, null, null, null, zM8, zDF, strB7, null, null, false, null, null, false, null, false, false, bfVar, ((iGF << 9) & 458752) | 3072, 0, 0, 4190656);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i64.n((byte) 4, i, (Object) jVar, (Object) str, bVar, bVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006a  */
    public static final void G(int i, h9.m mVar, j6.w wVar, p69.b bVar, boolean z, boolean z8) {
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(93655348);
        if (g51.d.JC(bfVar, g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z8, i, g51.d.G(bfVar, z, i, i)))))) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV;
            k51.ct ctVarJ = cx.J(f3.n.B, sVar, true, false, bfVar, 25008, 8);
            c6 c6VarBN = h47.d.BN(sVar, bfVar, 6);
            c6 c6VarBB = nw.BB(sVar, bfVar, 6);
            if (!z8 && !((Boolean) c6VarBN.getValue()).booleanValue()) {
                z10 = ((Boolean) c6VarBB.getValue()).booleanValue();
            }
            d9 d9VarB7 = d3.h.B7(200, 0, cp.Q, 2);
            g1 g1Var = g1.B;
            long jL = g1.L(bfVar);
            long jM = g1.M(bfVar);
            if (!z10) {
                jL = k3.b1.D(jL, 0.0f);
            }
            d3.j jVarC = f8.C(jL, d9VarB7, "disc", bfVar, 384, 8);
            if (!z10) {
                jM = k3.b1.D(jM, 0.0f);
            }
            d3.j jVarC2 = f8.C(jM, d9VarB7, "icon", bfVar, 384, 8);
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f1423d5;
            if (z) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1423d4;
            }
            String strS = g35.f.S(i24, bfVar);
            h21.b bVarK = h21.g.K(strS, false, null, false, bfVar, 0, 30);
            float fT = g1.T(bfVar, 6);
            g51.h.B(bfVar, k0.l.G(cr.L(fq.C(n1.x.C(k56.b.BL(wVar.TS(ctVarJ.B), 48.0f, fT, fT, 8), false, (p69.g) g51.r.C(bfVar, bfVar.L(strS), new f2(strS, (byte) 14))), bVarK, null, false, 6).TS(ctVarJ.C), sVar, h4.B(false, (fT / 2.0f) + 0.0f, 0L, null, false, false, 252), false, null, new n1.r(0), bVar, 12), (p69.g) g51.r.C(bfVar, bfVar.L(jVarC) | bfVar.H(fT), new d3(fT, (Object) jVarC, (byte) 11))), e4.z.D(j6.c.CK, false));
            h21.g.D(bVarK, i9.k.G(1504329427, new hs(z, (Object) jVarC2, (byte) 24), bfVar), bfVar, 48);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cg(z, z8, bVar, wVar, i, (byte) 2);
        }
    }

    public static final void H(e4.b2 b2Var, boolean z, p69.b bVar, boolean z8, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(441737324);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, b2Var, i, i)));
        int i39 = i24 & 4;
        if (i39 != 0) {
            iGB |= 3072;
        } else if ((i & 3072) == 0) {
            iGB |= bfVar.M(z8) ? 2048 : 1024;
        }
        if (g51.d.JC(bfVar, iGB)) {
            if (i39 != 0) {
                z8 = false;
            }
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
            c6 c6Var = (c6) objBV2;
            p69.g gVarB4 = k61.w.B4(bfVar);
            h9.j.L(bfVar, Integer.valueOf(cfVar.N()), (p69.j) g51.r.C(bfVar, bfVar.L(gVarB4), new fh(gVarB4, cfVar, c6Var, (byte) 12)));
            c6 c6VarBS = h9.j.BS((p69.b) g51.r.C(bfVar, g51.r.D(iGB, 256), new h29.bh(bVar, c6Var, cfVar)), bfVar);
            k61.h hVarBJ = k26.h.BJ(bfVar);
            j6.s sVar = j6.s.CF;
            j6.w wVarC = b2Var.C(sVar);
            boolean zL = bfVar.L(c6VarBS);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                objBV3 = new cg6(c6VarBS, (byte) 6);
                bfVar.CQ(objBV3);
            }
            e4.z.B(l8.bd.C(wVarC, p51.b2.B, (PointerInputEventHandler) objBV3), bfVar, 0);
            boolean z10 = true;
            if ((z || z8) && !((Boolean) c6Var.getValue()).booleanValue() && !hVarBJ.BD()) {
                z10 = false;
            }
            G((iGB >> 3) & 14, bfVar, e4.q.BB(b2Var.B(sVar, j6.c.CP), 0.0f, 0.0f, 16.0f, 12.0f, 3), (p69.b) c6VarBS.getValue(), z, z10);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f25.b0((Object) b2Var, z, (Object) bVar, z8, i, i24, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    public static final void J(final String str, final j6.w wVar, final n4.bs bsVar, final long j, final int i, final int i24, final o5.m mVar, final boolean z, final boolean z8, final p69.k kVar, final p69.l lVar, h9.m mVar2, final int i39, final int i100, final int i101) {
        int i102;
        boolean z10;
        int i103;
        k68.s sVarBJ;
        k3.x xVar;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(1832969329);
        int iH2 = g51.d.H2(bfVar, kVar, i39, i101, g51.d.FN(bfVar, z8, i39, i101, g51.d.F5(bfVar, z, i39, i101, g51.d.DM(bfVar, mVar, i39, i101, g51.d.D3(bfVar, i24, i39, i101, g51.d.CL(bfVar, i, i39, i101, g51.d.BZ(bfVar, j, i39, i101, g51.d.BH(bfVar, bsVar, i39, i101, g51.d.B5(bfVar, wVar, i39, i101, g51.d.F(bfVar, str, i39, i39))))))))));
        int i104 = i101 & 1024;
        if (i104 != 0) {
            i102 = i100 | 6;
        } else {
            i102 = i100;
            if ((i100 & 6) == 0) {
                i102 = i100 | (bfVar.N(lVar) ? 4 : 2);
            }
        }
        if ((306783379 & iH2) == 306783378) {
            z10 = (i102 & 3) != 2;
        }
        if (bfVar.C1(z10, iH2 & 1)) {
            bfVar.C6();
            int i105 = i39 & 1;
            j6.w wVar2 = j6.s.CF;
            if (i105 == 0 || bfVar.BC()) {
                if ((i101 & 2) != 0) {
                    wVar = wVar2;
                }
                if ((i101 & 8) != 0) {
                    j = ((k3.b1) bfVar.Q(bw.B)).B;
                    iH2 &= -7169;
                }
                if ((i101 & 16) != 0) {
                    i = Integer.MAX_VALUE;
                }
                if ((i101 & 32) != 0) {
                    i24 = 1;
                }
                if ((i101 & 64) != 0) {
                    mVar = null;
                }
                if ((i101 & 128) != 0) {
                    z = true;
                }
                if ((i101 & 256) != 0) {
                    z8 = true;
                }
                i103 = (-1879048193) & iH2;
                kVar = b4.CF;
                if (i104 != 0) {
                    final int i106 = i;
                    final int i107 = i24;
                    final o5.m mVar3 = mVar;
                    lVar = i9.k.G(-910046976, new p69.l() { // from class: h02.b2
                        @Override // p69.l
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            j6.w wVar3 = (j6.w) obj;
                            n4.bs bsVar2 = (n4.bs) obj2;
                            h9.m mVar4 = (h9.m) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            int iV = g51.d.V(mVar4, bsVar2, iIntValue, g51.d.F(mVar4, wVar3, iIntValue, iIntValue));
                            if (g51.d.JF(mVar4, iV)) {
                                j93.bh.B(str, wVar3, 0L, mVar3, i107, i106, null, bsVar2, mVar4, ((iV << 3) & 112) | ((iV << 18) & 29360128), 68);
                            } else {
                                ((h9.bf) mVar4).C4();
                            }
                            return p51.b2.B;
                        }
                    }, bfVar);
                }
            } else {
                bfVar.C4();
                if ((i101 & 8) != 0) {
                    iH2 &= -7169;
                }
                i103 = (-1879048193) & iH2;
            }
            bfVar.B0();
            if (z) {
                bfVar.CD(546956296);
                sVarBJ = k26.b4.BJ(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-224195828);
                bfVar.Z(false);
                sVarBJ = null;
            }
            if (sVarBJ == null || !sVarBJ.B()) {
                bfVar.CD(-223976596);
                xVar = null;
            } else {
                bfVar.CD(546963647);
                xVar = (k3.x) kVar.invoke(new k3.b1(j), bfVar, Integer.valueOf((i103 >> 9) & 14));
            }
            bfVar.Z(false);
            if (z && z8) {
                bfVar.CD(-223916982);
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412de, bfVar);
                boolean zL = bfVar.L(strS);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = n1.x.C(wVar2, false, new cs(strS, (byte) 14));
                    bfVar.CQ(objBV);
                }
                wVar2 = (j6.w) objBV;
                bfVar.Z(false);
            } else {
                bfVar.CD(-223749799);
                bfVar.Z(false);
            }
            j6.w wVarJ = wVar;
            if (sVarBJ != null) {
                wVarJ = k68.b8.J(k3.k.T(wVar.TS(sVarBJ.C), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, 1048575));
            }
            lVar.invoke(wVarJ.TS(wVar2), xVar != null ? bb.C(bsVar, xVar) : n4.bs.B(bsVar, j, 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214), bfVar, Integer.valueOf((i102 << 6) & 896));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h02.b3
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i39 | 1);
                    int iC3 = h9.j.C2(i100);
                    b5.J(str, wVar, bsVar, j, i, i24, mVar, z, z8, kVar, lVar, (h9.m) obj, iC2, iC3, i101);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void K(String str, p69.g gVar, j6.w wVar, boolean z, boolean z8, int i, i9.d dVar, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2034565985);
        int iGQ = g51.d.GQ(bfVar, dVar, i24, g51.d.CR(bfVar, i, i24, g51.d.CC(bfVar, z8, i24, g51.d.BV(bfVar, z, i24, g51.d.BB(bfVar, wVar, i24, g51.d.G7(bfVar, gVar, i24, g51.d.F(bfVar, str, i24, i24)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            byte b = 4;
            if (objBV == bsVar) {
                int length = str.length();
                objBV = h9.j.BH(new n9.b4(n4.bg.B(length, length), 4, str));
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            boolean zD = g51.r.D(iGQ, 4);
            Object objBV2 = bfVar.BV();
            if (zD || objBV2 == bsVar) {
                StringBuilder sb = new StringBuilder(16);
                ArrayList arrayListX = z7.d.X();
                new ArrayList();
                sb.append(str);
                arrayListX.add(new n4.g(0, 0, new n4.bk(""), "drawn"));
                String string = sb.toString();
                ArrayList arrayList = new ArrayList(arrayListX.size());
                int size = arrayListX.size();
                for (int i39 = 0; i39 < size; i39++) {
                    arrayList.add(((n4.g) arrayListX.get(i39)).B(sb.length()));
                }
                objBV2 = new n4.l(string, arrayList);
                bfVar.CQ(objBV2);
            }
            n9.b4 b4VarB = n9.b4.B((n9.b4) c6Var.getValue(), (n4.l) objBV2, 0L, 6);
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(b4VarB), new h14.h((byte) 20, c6Var, (Object) b4VarB)), bfVar);
            boolean zD2 = g51.r.D(iGQ, 4);
            Object objBV3 = bfVar.BV();
            if (zD2 || objBV3 == bsVar) {
                objBV3 = h9.j.BH(str);
                bfVar.CQ(objBV3);
            }
            c6 c6Var2 = (c6) objBV3;
            n9.bd xVar = (z || z8) ? n9.bc_.B : new n9.x();
            Boolean bool = Boolean.FALSE;
            cd cdVar = new cd(0, bool, z8 ? 10 : 7, i, (Boolean) null, 113);
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = h9.j.BH(bool);
                bfVar.CQ(objBV4);
            }
            c6 c6Var3 = (c6) objBV4;
            if (((Boolean) c6Var3.getValue()).booleanValue()) {
                bfVar.CD(-1699460010);
                k56.q.H(bfVar, 0);
            } else {
                bfVar.CD(-1143624887);
            }
            bfVar.Z(false);
            j6.w wVarN = k1.d.N(wVar, (p69.g) g51.r.C(bfVar, false, new k05.bs(c6Var3, (byte) 26)));
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = g4.CF;
                bfVar.CQ(objBV5);
            }
            h9.j.C(j3.k.B.B(null), i9.k.G(381339297, new h19.bd(dVar, new cw(b4VarB, xVar, cdVar, n1.x.C(l6.j.F(wVarN, (p69.g) ((p70.m) objBV5)), false, (p69.g) g51.r.C(bfVar, g51.r.D(iGQ, 16384), new g67.p((byte) 21, z8))), (p69.g) g51.r.C(bfVar, bfVar.L(c6Var2) | g51.r.D(iGQ, 32), new d99.b2(gVar, c6Var, c6Var2, b))), (byte) 2), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg5(str, gVar, wVar, z, z8, i, dVar, i24);
        }
    }

    public static final List L(d26.l lVar) {
        List list = lVar.D;
        if (list == null) {
            list = p52.b9.CF;
        }
        List listBX = p52.b2.BX(list);
        if (((ArrayList) listBX).size() == list.size()) {
            return listBX;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    public static final boolean M(g56.b bVar) {
        Object next;
        boolean z;
        Iterator it = g33.h.KC.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!((g33.h) next).CF.equals(bVar.C));
        g33.h hVar = (g33.h) next;
        if (hVar != null) {
            z = hVar.CP ? false : true;
        }
        return !z;
    }

    public static final d27.c N() {
        return new d27.c(new SerializationException("A day of the saved quiet hours can't be read"));
    }

    public static final i33.bm P(i33.bm bmVar, d26.p pVar) {
        if (pVar == null) {
            o80.k.X();
            return null;
        }
        if (pVar instanceof d26.m) {
            return new i33.bm(((d26.m) pVar).B, bmVar.C);
        }
        return new i33.bm(bmVar.B, ((d26.n) pVar).B);
    }

    public static final b6.s Q(Context context) {
        Activity activityB = q0.B(context);
        b6.s sVar = activityB instanceof b6.s ? (b6.s) activityB : null;
        if (sVar == null || sVar.isFinishing() || sVar.isDestroyed()) {
            return null;
        }
        return sVar;
    }

    public static final void R(g60.c cVar, int i) {
        byte[] bArr = cVar.C;
        bArr[3] = 1;
        i3.b.CC(i, 4, bArr, 4);
    }

    public static final String S(String str) {
        if (p79.x.D1(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!l2.B4(cCharAt)) {
                sb.append(cCharAt);
            } else if (sb.length() > 0 && p79.x.D2(sb) != ' ') {
                sb.append(' ');
            }
        }
        String strB5 = k33.b1.B5(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        int length2 = strB5.length();
        for (int i24 = 0; i24 < length2; i24++) {
            char cCharAt2 = strB5.charAt(i24);
            if (Character.isLetterOrDigit(cCharAt2) || cCharAt2 == ' ' || cCharAt2 == '_' || cCharAt2 == '-') {
                sb2.append(cCharAt2);
            }
        }
        String string = p79.x.FG(sb2.toString()).toString();
        return string.length() == 0 ? "section" : p79.b5.C2(string, ' ', '-');
    }

    public static final d6 T(v7 v7Var, final Map map, final h85.bg bgVar, String str) {
        h87.b1 b1Var;
        h87.b1 xVar;
        int iIntValue;
        hb hbVar = new hb(1, bgVar, null, "", "cb8f41ca0682", 0, (byte) 19);
        Iterable iterableBT = h01.bv.BT((q14.n) map.get("data"));
        if (iterableBT == null) {
            iterableBT = p52.b9.CF;
        }
        List listDJ = p52.b2.DJ(iterableBT, 2000);
        ArrayList arrayList = new ArrayList(p52.b3.B5(listDJ, 10));
        Iterator it = listDJ.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            b1Var = h87.w.CH;
            xVar = h87.z.CH;
            if (!zHasNext) {
                break;
            }
            q14.n nVar = (q14.n) it.next();
            Double dC0 = h01.bv.C0(nVar);
            if (dC0 == null) {
                Boolean boolBV = h01.bv.BV(nVar);
                dC0 = null;
                if (boolBV != null) {
                    dC0 = Double.valueOf(boolBV.booleanValue() ? 1.0d : 0.0d);
                }
            }
            if (dC0 == null) {
                xVar = b1Var;
                if (!p70.q.H(nVar, q14.b1.INSTANCE)) {
                    h87.v vVarB = h87.q.B(nVar, hbVar);
                    xVar = vVarB != null ? new h87.x(vVarB) : new h87.b0(1.0d);
                }
            } else if (dC0.doubleValue() > 0.0d) {
                xVar = new h87.b0(Math.min(dC0.doubleValue(), 1.0d));
            }
            arrayList.add(xVar);
        }
        Integer numC1 = h01.bv.C1((q14.n) map.get("columns"));
        Integer numC2 = h01.bv.C1((q14.n) map.get("rows"));
        boolean z = false;
        if (numC1 == null && numC2 != null) {
            z = true;
        }
        if (numC1 != null) {
            iIntValue = numC1.intValue();
        } else {
            iIntValue = 7;
            if (numC2 != null) {
                iIntValue = numC2.intValue();
            }
        }
        int iK = p76.v.K(iIntValue, 1, 100);
        int iMax = ((Math.max(arrayList.size(), 1) + iK) - 1) / iK;
        int i = iMax;
        if (!z) {
            i = iK;
        }
        if (!z) {
            iK = iMax;
        }
        Float fC9 = h01.bv.C9(map, "gap");
        float fJ = p76.v.J(fC9 != null ? fC9.floatValue() : 0.25f, 0.0f, 2.0f);
        Map mapBC = p52.bk.BC(new p51.k("square", Float.valueOf(0.0f)), new p51.k("rounded", Float.valueOf(0.28f)));
        String strC5 = h01.bv.C5((q14.n) map.get("shape"));
        Float f = (Float) (strC5 != null ? mapBC.get(strC5) : null);
        float fFloatValue = f != null ? f.floatValue() : 0.5f;
        h87.v vVarB2 = h87.q.B((q14.n) map.get("empty"), hbVar);
        Object obj = map.get("today");
        if (h01.bv.C3((q14.n) obj) == null) {
            obj = null;
        }
        Integer numC3 = h01.bv.C1((q14.n) obj);
        Integer numValueOf = null;
        if (numC3 != null) {
            int iIntValue2 = numC3.intValue();
            if (iIntValue2 < 0) {
                iIntValue2 += arrayList.size();
            }
            numValueOf = Integer.valueOf(iIntValue2);
        }
        final h87.b2 b2Var = new h87.b2(arrayList, i, iK, z, fJ, fFloatValue, vVarB2, numValueOf);
        final h87.v vVarB46 = bgVar.G;
        if (vVarB46 == null) {
            vVarB46 = bgVar.B46("onSurface");
        }
        int i24 = b2Var.C;
        float f22 = b2Var.G;
        final float f59 = i24 + ((i24 - 1) * f22);
        int i39 = b2Var.D;
        final float f83 = (f22 * (i39 - 1)) + i39;
        List list = b2Var.B;
        int i100 = 0;
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!p70.q.H((h87.b1) it2.next(), b1Var) && (i100 = i100 + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        d6 d6Var = new d6((b05.cc) v7Var.CN, new p69.g() { // from class: h85.bp
            @Override // p69.g
            public final Object invoke(Object obj2) {
                l lVar = (l) obj2;
                float f100 = lVar.C;
                final float f101 = f59;
                float f102 = lVar.F;
                final float f103 = f83;
                final float fMin = Math.min(f100 / f101, f102 / f103);
                if (Math.abs(fMin) > Float.MAX_VALUE) {
                    fMin = 10.0f;
                }
                final float fB43 = lVar.B43(fMin * f101);
                final float fB41 = lVar.B41(fMin * f103);
                final bg bgVar2 = bgVar;
                final Map map2 = map;
                final h87.b2 b2Var2 = b2Var;
                final h87.v vVar = vVarB46;
                return new bn(fB43, fB41, 0, new p69.k() { // from class: h85.bq
                    @Override // p69.k
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        h87.v vVarB3;
                        h87.v vVarNV;
                        b3 b3Var = (b3) obj3;
                        float fFloatValue2 = ((Float) obj4).floatValue();
                        float fFloatValue3 = ((Float) obj5).floatValue();
                        float f104 = fMin;
                        float f105 = f101 * f104;
                        float fV = fn.V(fB43, f105, 2.0f, fFloatValue2);
                        float f106 = f103 * f104;
                        h84.c cVarB0 = h02.c.B0(fV, fn.V(fB41, f106, 2.0f, fFloatValue3), f105, f106);
                        if (f104 > 0.25f) {
                            h50.bj bjVar = new h50.bj((Object) new HashMap(), (Object) b3Var, (Object) cVarB0, (Object) b3Var.G(cVarB0), (byte) 5);
                            q14.n nVar2 = (q14.n) map2.get("color");
                            bg bgVar3 = bgVar2;
                            h87.v vVarB39 = bgVar3.B39(nVar2);
                            if (vVarB39 == null || (vVarB3 = (h87.v) ((h87.bb) bjVar.invoke(new h87.b9(vVarB39))).CW().get(0)) == null) {
                                vVarB3 = b3Var.B2(bgVar3.B46("primary"), cVarB0);
                            }
                            h87.b2 b2Var3 = b2Var2;
                            int i101 = 0;
                            for (Object obj6 : b2Var3.B) {
                                int i102 = i101 + 1;
                                if (i101 < 0) {
                                    p52.v.B3();
                                    throw null;
                                }
                                h87.b1 b1Var2 = (h87.b1) obj6;
                                p51.k kVar = b2Var3.F ? new p51.k(Integer.valueOf(i101 / b2Var3.D), Integer.valueOf(i101 % b2Var3.D)) : new p51.k(Integer.valueOf(i101 % b2Var3.C), Integer.valueOf(i101 / b2Var3.C));
                                int iIntValue3 = ((Number) kVar.CF).intValue();
                                int iIntValue4 = ((Number) kVar.CG).intValue();
                                float f107 = cVarB0.B;
                                float f108 = b2Var3.G + 1.0f;
                                h84.c cVarB1 = h02.c.B0((iIntValue3 * f104 * f108) + f107, cVarB0.C + (iIntValue4 * f104 * f108), f104, f104);
                                if (!p70.q.H(b1Var2, h87.w.CH)) {
                                    boolean zH = p70.q.H(b1Var2, h87.z.CH);
                                    h87.v vVar2 = vVar;
                                    if (zH) {
                                        vVarNV = b2Var3.J;
                                        if (vVarNV == null) {
                                            vVarNV = vVar2.NV(0.12d);
                                        }
                                    } else if (b1Var2 instanceof h87.b0) {
                                        vVarNV = vVarB3.NV((((h87.b0) b1Var2).B * 0.75d) + 0.25d);
                                    } else {
                                        if (!(b1Var2 instanceof h87.x)) {
                                            o80.k.X();
                                            return null;
                                        }
                                        vVarNV = (h87.v) ((h87.bb) bjVar.invoke(new h87.b9(((h87.x) b1Var2).B))).CW().get(0);
                                    }
                                    b3Var.BG(new c3(cVarB1, b2Var3.H * f104, 4), vVarNV, null);
                                    float fMax = Math.max(1.0f, 0.12f * f104);
                                    Integer num = b2Var3.K;
                                    if (num != null && i101 == num.intValue() && f104 > fMax * 2.0f) {
                                        b3Var.BG(new c3(h02.c.BC(cVarB1, (-fMax) / 2.0f), Math.max(0.0f, (b2Var3.H * f104) - (fMax / 2.0f)), 4), vVar2, new h87.bm(fMax, null, 14));
                                    }
                                }
                                i101 = i102;
                            }
                        }
                        return p51.b2.B;
                    }
                }, 12);
            }
        });
        f80.d dVar = (f80.d) v7Var.CH;
        List list2 = b2Var.B;
        int i101 = 0;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                if (p70.q.H((h87.b1) it3.next(), xVar) && (i101 = i101 + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        return d6Var.C(new e01.d(str, ((g35.b) ((g35.j) dVar.CF)).D(R.string._0_resource_name_obfuscated_res_0x7f14160c, Integer.valueOf(i100 - i101), Integer.valueOf(i100)), (byte) 8));
    }

    public static final k2.f V(long j, long j30, float f, long j60, boolean z) {
        if (!B2(j) || !B2(j30)) {
            return null;
        }
        float fX = X(j, j30);
        if (z) {
            fX = Math.min(fX, 1.0f);
        }
        long jL = k2.h.L(j, fX * f);
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (j30 >> 32)) - Float.intBitsToFloat((int) (jL >> 32))) / 2.0f;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j30 & 4294967295L)) - Float.intBitsToFloat((int) (jL & 4294967295L))) / 2.0f;
        return i3.b.Q(k2.d.M((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), j60), jL);
    }

    public static final float W(long j, long j30) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j30 >> 32)) / Float.intBitsToFloat((int) (j30 & 4294967295L));
        return Math.max(fIntBitsToFloat2 / fIntBitsToFloat, fIntBitsToFloat / fIntBitsToFloat2);
    }

    public static final float X(long j, long j30) {
        return Math.min(Float.intBitsToFloat((int) (j30 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j30 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static final String Z(long j, String str, Locale locale, Map map) {
        String strN = ss.N("S:", str, locale.toLanguageTag());
        Object obj = ((LinkedHashMap) map).get(strN);
        Object obj2 = obj;
        if (obj == null) {
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            instanceForSkeleton.setTimeZone(TimeZone.GMT_ZONE);
            map.put(strN, instanceForSkeleton);
            obj2 = instanceForSkeleton;
        }
        return ((DateFormat) obj2).format(new Date(j));
    }
}
