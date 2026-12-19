package f92;

import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import com.anthropic.claude.conversation.bardhub.HubOpeningDeadlineException;
import d54.ss;
import d98.d22;
import d98.d29;
import e32.jk;
import e92.hm;
import f16.bz5;
import f16.db4;
import f60.hr;
import f60.hs;
import f60.jd;
import f60.k0;
import f62.jf;
import f88.k3;
import f88.k9;
import f88.kt;
import f88.kx;
import f88.pg;
import f88.v4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class f3 extends q {
    public final c2 CH;
    public final g7 CJ;
    public final f9 CK;
    public final gn CL;
    public final gb CM;
    public final p90.b0 CN;
    public d51.bl CP;
    public boolean JX;
    public boolean JZ;
    public boolean K0;
    public dl K1;
    public dl K2;
    public f60.fk K3;
    public boolean K4;
    public boolean K5;
    public boolean K6;
    public boolean K7;
    public boolean K8;
    public boolean K9;
    public long KB;
    public boolean KC;
    public f60.w KD;
    public Long KF;
    public boolean KG;
    public boolean KH;
    public final HashSet KJ;
    public long KK;
    public boolean KL;
    public boolean KM;
    public int KN;
    public boolean KP;
    public final e98.bn KQ;
    public final e98.bn KR;
    public final e98.bn KS;
    public final p51.p KT;
    public volatile String KV;
    public f14.c4 KW;
    public boolean KX;
    public p90.cx KZ;
    public int L0;
    public final boolean L1;
    public int L2;

    public f3(cj cjVar) {
        super(cjVar);
        this.CH = new c2(cjVar);
        this.CJ = new g7(cjVar);
        this.CK = new f9(cjVar);
        this.CL = new gn(cjVar);
        this.CM = new gb(cjVar);
        this.CN = p90.b9.C();
        this.L2 = 1;
        this.CP = t.Z(new bl(new byte[64]));
        this.KJ = new HashSet();
        this.KQ = new e98.bn(cjVar);
        this.KR = new e98.bn(cjVar);
        this.KS = new e98.bn(cjVar);
        this.KT = p51.j.D(cjVar.H.J);
        this.KV = BL();
        this.L1 = cjVar.F.JS();
    }

    public final void B0(boolean z) {
        byte[] bArr = m.B;
        cj cjVar = (cj) this.CF;
        if (z) {
            byte[] bArr2 = new byte[128];
            bArr2[0] = 1;
            f88.g6.H(70, 0L, Arrays.copyOf(bArr2, 1), cjVar);
        }
        c2 c2Var = this.CH;
        c2Var.CK = true;
        c2Var.S();
        if (!B6()) {
            f88.g6.H(7, 0L, bArr, cjVar);
        } else if (this.CP.B == 5) {
            f88.g6.H(15, 0L, bArr, cjVar);
        } else {
            f88.g6.H(120, 4L, bArr, cjVar);
        }
    }

    public final void B1(int i, d27.d dVar) {
        this.L2 = i;
        gf gfVar = (gf) this.CG;
        f60.fc fcVarDD = gfVar.B.DD();
        if (fcVarDD != null) {
            if (fcVarDD.F != null) {
                fcVarDD = null;
            }
            if (fcVarDD != null) {
                gfVar.C6(f60.fc.B(fcVarDD, null, null, new f60.g0(false, p80.j.P(fcVarDD.B.B()), dVar, 8), 7));
            }
        }
    }

    public final boolean B2() {
        Object objInvoke = ((cj) this.CF).H.B.invoke();
        g36.k kVar = objInvoke instanceof g36.k ? (g36.k) objInvoke : null;
        g36.v vVar = kVar != null ? kVar.CF : null;
        return vVar == g36.v.CF || vVar == g36.v.CH;
    }

    public final boolean B3() {
        dr drVar;
        return (this.K2 == null && !this.K8 && ((drVar = this.CM.D) == null || !drVar.L || this.CJ.F == f60.x.CG)) ? false : true;
    }

    public final void B4(String str) {
        ClaudeApiError$OtherApiError claudeApiError$OtherApiError = str != null ? new ClaudeApiError$OtherApiError(str, null, null, str, null, null, null, null, null, null, null, 8160) : null;
        this.CJ.B();
        ((gf) this.CG).C0.setValue(Boolean.FALSE);
        B1(B2() ? 5 : 4, claudeApiError$OtherApiError != null ? new d27.b(0, claudeApiError$OtherApiError, (p80.j) null, 12) : new d27.c(new HubOpeningDeadlineException()));
    }

    public final boolean B5() {
        return this.CP.B == 4;
    }

    public final boolean B6() {
        return this.L2 == 3;
    }

    public final boolean B7() {
        return this.K4 || this.K5;
    }

    public final boolean B8() {
        return ((g36.n) ((cj) this.CF).H.B.invoke()) instanceof g36.k;
    }

    public final boolean B9(dl dlVar) {
        Throwable th = dlVar.R;
        p51.k kVar = dlVar.G;
        if (th != null) {
            return false;
        }
        if (dlVar.B.equals("not_found")) {
            if (!p70.q.H(kVar != null ? (String) kVar.CF : null, "project_not_found")) {
                return false;
            }
        }
        if (p70.q.H((Boolean) this.CP.T, Boolean.FALSE)) {
            return true;
        }
        if (((Boolean) this.CP.T) == null) {
            return p70.q.H(kVar != null ? (String) kVar.CF : null, "cowork_presented_session_unavailable");
        }
        return false;
    }

    public final boolean BB() {
        return ((gf) this.CG).BK() != null;
    }

    public final boolean BC() {
        return (this.L2 != 2 || BB() || ((cj) this.CF).G.B) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    public final void BD(f60.fp fpVar) {
        boolean z;
        boolean z8;
        f60.fm fmVar = f60.fm.CH;
        if (B7()) {
            return;
        }
        b14.k kVar = ((cj) this.CF).B4.CJ;
        if (((p51.k) ((gf) kVar.CJ).BC.getValue()) == null) {
            kVar.N();
        }
        byte b = 1;
        boolean z10 = this.L2 == 1;
        if (p70.q.H(((gf) this.CG).B.CP(), f60.ft.CH)) {
            ((gf) this.CG).C6(new f60.fc(((p80.x) ((b64.q) ((cj) this.CF).G.H).CJ).B(), B8(), null, null));
        }
        if (!this.K6) {
            z = fpVar.equals(fmVar);
        }
        this.K6 = z;
        if (fpVar.equals(fmVar)) {
            this.CH.B();
        }
        int i = this.L2;
        if (i != 4) {
            z8 = i == 5;
        }
        this.CJ.G();
        BG();
        if (((cj) this.CF).G.B && this.CP.B == 1 && !this.K6) {
            c2 c2Var = this.CH;
            c2Var.CK = true;
            c2Var.S();
        } else if (!this.K7 || B6() || !((gf) this.CG).B.BC().isEmpty()) {
            if (!z10 || ((cj) this.CF).G.B) {
                if (z8 && this.CP.B != 1) {
                    ((cj) this.CF).M(new s(4L, 120, m.B));
                } else if ((!fpVar.equals(f60.fl.CH) || z8 || d2.fn.C(this.CP.B, 5) >= 0) && (!B6() || d2.fn.C(this.CP.B, 5) >= 0)) {
                    B0(false);
                }
            } else if (this.CJ.D || !this.L1) {
                B0(false);
            } else {
                String strB3 = k26.h.B3(((cj) this.CF).D);
                k32.cm cmVar = k32.cm.B;
                String strH = k32.cm.H(strB3);
                if (strH == null) {
                    strH = null;
                }
                if (strH == null) {
                    B0(true);
                } else {
                    p90.b9.BF(((cj) this.CF).P, null, 0, new f1(this, b), 3);
                }
            }
        }
        if (this.KD == f60.w.CG) {
            this.KG = true;
            this.JX = true;
        }
    }

    public final void BF(String str, p51.k... kVarArr) {
        if (this.KJ.add(str + p52.t.C4(kVarArr))) {
            ((cj) this.CF).B(new b6(str, kVarArr, (byte) 6));
        }
    }

    public final void BG() {
        cj cjVar = (cj) this.CF;
        if (B6()) {
            return;
        }
        if (this.L2 != 2 || BB()) {
            this.L2 = 2;
            this.KK = cjVar.K().F;
            this.KL = B8();
            int i = 0;
            this.KM = false;
            if (!BB()) {
                this.K1 = null;
            }
            if (!cjVar.G.B) {
                this.KQ.BK(30000L, new f53.cz(i, this, null, "", "f9782ffeeb76", 0, (byte) 27));
            }
            this.JX = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:63:0x00df  */
    /* JADX WARN: Code duplicated, block: B:84:0x0144  */
    /* JADX WARN: Code duplicated, block: B:86:0x0148  */
    /* JADX WARN: Code duplicated, block: B:87:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x014d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:0x015a  */
    /* JADX WARN: Code duplicated, block: B:94:0x015d  */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x014d, please report this as an issue */
    public final void BH(dl dlVar) {
        boolean z;
        boolean z8;
        final boolean z10;
        String str;
        f60.fc fcVarDD;
        k3 k3Var;
        b58.dv dvVar;
        p51.k kVar;
        cj cjVar = (cj) this.CF;
        gf gfVar = (gf) this.CG;
        g04.f fVar = gfVar.B;
        final boolean z11 = false;
        if (!BB()) {
            gfVar.C4.setValue(new jd(null));
        }
        this.L0 = 0;
        this.KQ.Z();
        String str2 = null;
        if (dlVar != null && (kVar = dlVar.G) != null) {
            str2 = (String) kVar.CF;
        }
        String str3 = null;
        if (dlVar != null && (dvVar = dlVar.D) != null) {
            str3 = (String) dvVar.CH;
        }
        boolean zH = p70.q.H(str3, "chat_conversation_not_found");
        if (this.CJ.F == null) {
            z = B6();
        }
        if (zH && this.K6 && !z) {
            z8 = this.K9 ? false : true;
        }
        this.K7 = z8;
        if (zH && ((z || !this.K6) && !this.K9)) {
            this.K5 = true;
        }
        f62.n nVar = cjVar.F;
        gm gmVar = cjVar.B0;
        boolean zJ1 = nVar.J1();
        if (dlVar != null && B9(dlVar) && (f4.B(dlVar) != null || (zJ1 && p52.b2.BQ(f4.B, str2)))) {
            this.K2 = dlVar;
        }
        if (p52.b2.BQ(cv.B, str2) && cjVar.C.K && !this.K8) {
            this.K8 = true;
            if (!B6()) {
                cjVar.B(new b2(this, (byte) 3));
            }
            this.JX = true;
        }
        if (p70.q.H(str2, "cowork_presented_session_unavailable") && B9(dlVar) && p70.q.H((Boolean) this.CP.T, Boolean.FALSE)) {
            z10 = p70.q.H(dlVar.G.CG, "org_denied") ? false : true;
        }
        String strCJ = fVar.CJ();
        if (strCJ != null) {
            fVar.G.M(strCJ, new f84.cl((byte) 9));
        }
        fVar.G.P();
        gfVar.F7(fVar.D8().C(strCJ));
        kt ktVarDW = fVar.DW();
        if (ktVarDW == null || gmVar.V(ktVarDW)) {
            if (this.K4) {
                str = "hub_conversation_deleted";
            } else if (zH) {
                str = "hub_conversation_not_found";
            } else {
                if (p70.q.H(dlVar != null ? dlVar.B : null, "not_found")) {
                    str = "hub_conversation_not_found";
                } else {
                    str = "hub_reconnect_exhausted";
                }
            }
            f07.bv.B0(gfVar, new f60.d7(str, null), cjVar.K(), null);
        } else if (ss.B7(ktVarDW.CG.B, gmVar.JZ) && !((cj) gmVar.CF).B8.CP.D && (k3Var = ktVarDW.CF) != null) {
            f88.dx dxVarC1 = ((gf) gmVar.CG).B.C1();
            Map map = dxVarC1 != null ? dxVarC1.B : null;
            if (map == null) {
                map = p52.bb.CF;
            }
            if (!map.containsKey(new k32.d5(k3Var.B))) {
                if (this.K4) {
                    str = "hub_conversation_deleted";
                } else if (zH) {
                    if (p70.q.H(dlVar != null ? dlVar.B : null, "not_found")) {
                        str = "hub_reconnect_exhausted";
                    } else {
                        str = "hub_conversation_not_found";
                    }
                } else {
                    str = "hub_conversation_not_found";
                }
                f07.bv.B0(gfVar, new f60.d7(str, null), cjVar.K(), null);
            }
        }
        byte b = 2;
        if (this.L2 == 2 && (fcVarDD = fVar.DD()) != null) {
            if (fcVarDD.F != null) {
                fcVarDD = null;
            }
            if (fcVarDD != null) {
                gfVar.C6(f60.fc.B(fcVarDD, null, null, new f60.g0(false, p80.j.P(fcVarDD.B.B()), dlVar != null ? dlVar.C() : null, gfVar.CF()), 7));
            }
        }
        final d22 d22Var = (d22) cjVar.G.F;
        final boolean z12 = this.K4;
        if (this.K5 || (z10 && zJ1)) {
            z11 = true;
        }
        cjVar.B(new b() { // from class: f92.dw
            @Override // f92.b
            public final void run() {
                p96.f fVar2 = ((cj) this.CF.CF).P;
                boolean z13 = z12;
                d22 d22Var2 = d22Var;
                p90.b9.BF(fVar2, null, 0, new jk(z13, d22Var2, z11), 3);
                if (z10) {
                    ((d29) d22Var2.J).C.B9.C(new k32.bp(d22Var2.C));
                }
            }
        });
        BJ(new f78.b7(this, dlVar, (byte) 10));
        cjVar.P("streamStopped", new f23.b6(dlVar, this, b));
    }

    public final void BJ(p69.g gVar) {
        f14.c4 c4Var = this.KW;
        if (c4Var != null) {
            ((cj) this.CF).B(new b6(gVar, c4Var, (byte) 7));
        }
    }

    public final void BK() {
        cj cjVar = (cj) this.CF;
        if (((gf) this.CG).B.CP() instanceof f60.fr) {
            byte b = 2;
            if (cjVar.N.L2 != 2 || h47.d.BX((g36.n) cjVar.H.B.invoke())) {
                Long l = this.KF;
                long jLongValue = l != null ? (l.longValue() + 10000) - cjVar.K().F : 0L;
                e98.bn bnVar = this.KR;
                if (jLongValue > 0) {
                    bnVar.BK(jLongValue, new f53.cz(0, this, null, "", "484774c30637", 0, (byte) 28));
                    return;
                }
                f60.w wVar = f60.w.CF;
                this.KD = wVar;
                byte b44 = 0;
                this.KG = false;
                if (!cjVar.B2.T()) {
                    cjVar.B(new b2(wVar, b));
                }
                this.JX = true;
                bnVar.BK(50000L, new dx(this, b44));
            }
        }
    }

    public final String BL() {
        cj cjVar = (cj) this.CF;
        if (this.CM.D == null) {
            return null;
        }
        return f69.b.N((String) this.KT.getValue(), (String) cjVar.H.H.invoke(), (Boolean) cjVar.H.K.get());
    }

    @Override // f92.q
    public final void C() {
        this.K9 = ((gf) this.CG).B.DW() != null;
    }

    @Override // f92.q
    public final void D() {
        c2 c2Var = this.CH;
        c2Var.CF.L(new c0(c2Var, (byte) 5));
    }

    @Override // f92.q
    public final void Q() {
        cj cjVar = (cj) this.CF;
        byte[] bArr = new byte[128];
        bArr[0] = (byte) (this.CM.D != null ? 1 : 0);
        cjVar.M(new s(0L, 120, Arrays.copyOf(bArr, 1)));
        p96.f fVar = cjVar.P;
        cjVar.M(new s(2L, 18, m.B));
        int i = cjVar.N.L2;
        byte b = 3;
        byte b44 = 2;
        if (i == 2) {
            p90.b9.BF(fVar, null, 0, new f1(this, b44), 3);
        }
        p90.b9.BF(fVar, null, 0, new f1(this, b), 3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    public final f60.fq T(dl dlVar) {
        boolean z;
        boolean z8;
        Object next;
        p51.k kVar = dlVar.G;
        String str = kVar != null ? (String) kVar.CG : null;
        f60.fk fkVar = f60.fk.CH;
        String str2 = dlVar.C;
        hr hrVarB = f4.B(dlVar);
        p51.k kVar2 = dlVar.G;
        if (p70.q.H(kVar2 != null ? (String) kVar2.CF : null, "cowork_presented_session_unavailable") && p70.q.H(str, "org_denied")) {
            z = ((gf) this.CG).CF() == null;
        }
        boolean zEquals = dlVar.B.equals("feature_not_available");
        if (dlVar.M) {
            str = "compliance_restricted";
        }
        hs hsVar = null;
        if (str != null) {
            if (f4.B(dlVar) == null) {
                str = null;
            }
            if (str != null) {
                p52.d dVar = new p52.d(hs.CL, (byte) 0);
                do {
                    next = null;
                    if (!dVar.hasNext()) {
                        break;
                    }
                    next = dVar.next();
                } while (!((hs) next).CF.equals(str));
                hsVar = (hs) next;
                if (hsVar == null) {
                    hsVar = hs.OTHER;
                }
            }
        }
        com.anthropic.claude.api.errors.b bVarB = dlVar.B();
        String strB6 = bVarB != null ? bVarB.B6() : null;
        Throwable th = dlVar.P;
        if (th != null) {
            q14.w wVar = f70.v.B;
            z8 = f70.v.P(th);
        }
        return new f60.fq(fkVar, str2, hrVarB, z, false, zEquals, hsVar, strB6, z8, 16);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    public final jf V(dl dlVar) {
        p51.k kVar;
        String str;
        if (this.K4) {
            str = "chat_conversation_deleted";
        } else {
            b58.dv dvVar = dlVar.D;
            if (dvVar == null || (str = (String) dvVar.CH) == null) {
                kVar = dlVar.G;
                str = null;
                if (kVar != null) {
                    str = (String) kVar.CF;
                }
            } else {
                if (!str.equals("chat_conversation_not_found")) {
                    str = null;
                }
                if (str == null) {
                    kVar = dlVar.G;
                    str = null;
                    if (kVar != null) {
                        str = (String) kVar.CF;
                    }
                }
            }
        }
        Throwable th = dlVar.P;
        return new jf(th != null ? f70.v.BR(th) : dlVar.C(), 4, str);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0117  */
    /* JADX WARN: Code duplicated, block: B:47:0x011d  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0063, code lost:
    
        if (p90.b9.V(r0, r19) != r17) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d1, code lost:
    
        if (p90.b9.V(60000, r19) == r17) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d3, code lost:
    
        return r17;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00d1 -> B:51:0x00d4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object W(long r14, long r16, boolean r18, f92.dz r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.f3.W(long, long, boolean, f92.dz):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    public final void Z() {
        int i;
        boolean z;
        boolean z8;
        cj cjVar = (cj) this.CF;
        if (!BC() || (i = this.CP.B) == 1) {
            return;
        }
        if (i != 3) {
            z = i == 4;
        }
        if (cjVar.B2.T()) {
            z8 = true;
        } else {
            p90.cx cxVar = this.KZ;
            z8 = false;
            if (cxVar != null && cxVar.F()) {
                z8 = true;
            }
        }
        if (z8 || (z && cjVar.K().F - this.KK < 180000)) {
            this.KM = !z8;
            this.KQ.BK(z8 ? 30000L : (this.KK + 180000) - cjVar.K().F, new f53.cz(0, this, null, "", "f9782ffeeb76", 0, (byte) 25));
        } else {
            B4(z ? "hub_opening_limit" : null);
        }
        this.JX = true;
    }

    /* JADX WARN: Code duplicated, block: B:211:0x032f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x0331  */
    /* JADX WARN: Code duplicated, block: B:214:0x0336  */
    /* JADX WARN: Code duplicated, block: B:217:0x033c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0340  */
    /* JADX WARN: Code duplicated, block: B:265:0x03df  */
    /* JADX WARN: Code duplicated, block: B:272:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:361:0x0574  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:66:0x010d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0157  */
    /* JADX WARN: Code duplicated, block: B:86:0x015a  */
    /* JADX WARN: Instruction removed from duplicated block: B:212:0x0331, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v150 */
    /* JADX WARN: Type inference failed for: r0v151 */
    /* JADX WARN: Type inference failed for: r0v152, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v162 */
    /* JADX WARN: Type inference failed for: r0v325 */
    /* JADX WARN: Type inference failed for: r0v79, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r43v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r43v1 */
    /* JADX WARN: Type inference failed for: r43v2, types: [java.util.ArrayList] */
    @Override // f92.q
    public final void B() {
        List listG;
        k3 k3Var;
        List list;
        boolean z;
        boolean z8;
        boolean z10;
        v4 v4Var;
        List list2;
        pg pgVarG;
        c70.dx dxVarB0;
        p90.cx cxVar;
        f60.fq fqVarT;
        Object objT;
        int i;
        boolean z11;
        int i24;
        f60.fr frVar;
        p51.k kVar;
        dr drVar;
        ?? arrayList = p52.b9.CF;
        if (this.KC != ((cj) this.CF).B2.T()) {
            this.JX = true;
        }
        if (this.KC) {
            this.KG = true;
        }
        this.KC = ((cj) this.CF).B2.T();
        this.CH.S();
        while (true) {
            z = false;
            boolean z12 = false;
            if (!this.JX) {
                break;
            }
            this.JX = false;
            dl dlVar = this.K1;
            cj cjVar = (cj) this.CF;
            Throwable th = cjVar.BX;
            if (this.CP.B == 6 && !BB() && dlVar != null && B9(dlVar) && (drVar = this.CM.D) != null) {
                cj cjVar2 = drVar.B;
                drVar.B();
                if (!drVar.L) {
                    drVar.L = true;
                    cjVar2.P("savedCopy", dq.CG);
                    cjVar2.B8.JX = true;
                }
            }
            if (this.CP.B == 5 && BC() && this.KM) {
                B4("hub_opening_deadline");
            } else if (this.CP.B == 5 && BC() && this.KL && B8()) {
                g7 g7Var = this.CJ;
                if (!g7Var.G && ((g7Var.F == null || B3()) && th != null && g59.q.H(th))) {
                    B1(5, new d27.c(th));
                } else if (this.CP.B == 6) {
                    if (dlVar == null) {
                        BH(dlVar);
                    } else {
                        BH(dlVar);
                    }
                }
            } else if (this.CP.B == 6 && !BB() && ((cxVar = this.KZ) == null || !cxVar.F())) {
                if (dlVar == null && B9(dlVar) && BC() && !this.K9 && cjVar.F.BS()) {
                    this.KZ = p90.b9.BF(cjVar.P, null, 0, new d44.dd(this, dlVar, (byte) 13), 3);
                } else {
                    BH(dlVar);
                }
            }
            this.CK.J();
            f60.gv gvVar = f60.gv.CH;
            g7 g7Var2 = this.CJ;
            cj cjVar3 = (cj) this.CF;
            gf gfVar = (gf) this.CG;
            dl dlVar2 = this.K1;
            if (dlVar2 == null || !BB() || !B9(dlVar2)) {
                dlVar2 = null;
            }
            if (BB()) {
                dl dlVar3 = this.K1;
                String str = null;
                if (dlVar3 != null && (kVar = dlVar3.G) != null) {
                    str = (String) kVar.CF;
                }
                if (p70.q.H(str, "region_unavailable")) {
                    fqVarT = new f60.fq(f60.fk.CK, null, null, false, false, false, null, null, false, 510);
                } else {
                    fqVarT = null;
                    if (dlVar2 != null) {
                        fqVarT = T(dlVar2);
                    }
                }
            } else {
                fqVarT = null;
                if (dlVar2 != null) {
                    fqVarT = T(dlVar2);
                }
            }
            if (B7() && BB() && gfVar.B.DW() == null) {
                f60.fk fkVar = f60.fk.CG;
                if (this.K4 && !B6()) {
                    z12 = true;
                }
                objT = new f60.fq(fkVar, null, null, false, z12, false, null, null, false, 494);
            } else if (B6()) {
                objT = new f60.fr(f60.x.CH, false);
            } else if (g7Var2.F != null && !B3()) {
                f60.x xVar = g7Var2.F;
                boolean z13 = false;
                if (BC() && (this.CP.D || (gfVar.B.F() && !this.KM && !this.KL && !cjVar3.B2.T()))) {
                    z13 = true;
                }
                objT = new f60.fr(xVar, z13);
            } else if (cjVar3.G.B) {
                objT = new f60.fr(null, false);
            } else if (g7Var2.G) {
                objT = new f60.fs(this.K3, this.KM);
            } else if (BB() || (i = this.L2) == 4) {
                objT = fqVarT;
                if (fqVarT == null) {
                    dl dlVar4 = this.K2;
                    objT = dlVar4 != null ? T(dlVar4) : null;
                    if (objT == null) {
                        f60.fk fkVar2 = f60.fk.CM;
                        dl dlVar5 = this.K1;
                        String str2 = dlVar5 != null ? dlVar5.C : null;
                        if (BB()) {
                            str2 = null;
                        }
                        objT = new f60.fq(fkVar2, str2, null, false, false, false, null, null, false, 508);
                    }
                }
            } else if (i == 5) {
                dl dlVar6 = this.K2;
                objT = dlVar6 != null ? T(dlVar6) : new f60.fq(f60.fk.CL, null, null, false, false, false, null, null, false, 510);
            } else if (i == 2) {
                objT = new f60.fs(this.K3, this.KM);
            } else if (!gfVar.B.BC().isEmpty()) {
                objT = new f60.fr(null, false);
            } else {
                objT = f60.ft.CH;
            }
            gfVar.B.B2.setValue(objT);
            if (objT instanceof f60.fq) {
                this.K3 = ((f60.fq) objT).JX;
            }
            d51.bl blVar = this.CP;
            boolean z14 = false;
            if (blVar.K && blVar.C && ((!blVar.D || gfVar.C0()) && B6())) {
                z14 = true;
            }
            if (z14 && !this.CP.R && !gfVar.C0()) {
                gfVar.B.R.P(gfVar.B.R.N() + 1);
            }
            boolean z15 = false;
            if (z14 && !this.CP.R) {
                z15 = true;
            }
            gfVar.BX.setValue(Boolean.valueOf(z15));
            boolean z16 = false;
            if (this.CH.J()) {
                d51.bl blVar2 = this.CP;
                if (!blVar2.M && !blVar2.P && (!B5() ? !(!((Boolean) gfVar.BZ.getValue()).booleanValue() || this.K0 || this.CP.B == 1 || BB()) : !(!z14 || (!this.CP.Q && !this.JZ && !((Boolean) gfVar.BZ.getValue()).booleanValue())))) {
                    z16 = true;
                }
            }
            gfVar.BZ.setValue(Boolean.valueOf(z16));
            Object jdVar = null;
            if (BB()) {
                if (dlVar2 != null) {
                    Set set = f4.B;
                    if (dlVar2.B.equals("feature_not_available")) {
                        jdVar = f60.jf.CH;
                    } else {
                        if (fqVarT != null) {
                            frVar = objT instanceof f60.fr ? (f60.fr) objT : null;
                            if ((frVar != null ? frVar.CF : null) == null) {
                                fqVarT = null;
                            }
                        } else {
                            fqVarT = null;
                        }
                        jdVar = new jd(fqVarT);
                    }
                } else {
                    if (fqVarT != null) {
                        if (objT instanceof f60.fr) {
                        }
                        if ((frVar != null ? frVar.CF : null) == null) {
                            fqVarT = null;
                        }
                    } else {
                        fqVarT = null;
                    }
                    jdVar = new jd(fqVarT);
                }
            }
            gfVar.C4.setValue(jdVar);
            boolean z17 = false;
            if (this.K8 && !B6() && !(objT instanceof f60.fr)) {
                z17 = true;
            }
            gfVar.C5.setValue(Boolean.valueOf(z17));
            String strC = g7Var2.C();
            String str3 = null;
            if (strC != null) {
                k32.d5 d5Var = new k32.d5(strC);
                if (B3() || BB() || g7Var2.N) {
                    d5Var = null;
                }
                if (d5Var != null) {
                    str3 = d5Var.B;
                }
            }
            gfVar.C6.setValue(str3 != null ? new k32.d5(str3) : null);
            if (this.K0 && (objT instanceof f60.fr)) {
                if (gfVar.B.G() == null) {
                    gfVar.H(gvVar);
                }
            } else if (p70.q.H(gfVar.B.G(), gvVar)) {
                gfVar.H(null);
            }
            d51.bl blVar3 = this.CP;
            if (blVar3.K || (i24 = blVar3.B) == 1 || i24 == 6 || !(objT instanceof f60.fr)) {
                this.KD = null;
                this.KR.Z();
                this.KG = false;
            }
            if (!this.KG) {
                z11 = cjVar3.B2.T();
            }
            this.KG = z11;
            f60.w wVar = this.KD;
            if (wVar == null) {
                wVar = null;
            } else {
                if (cjVar3.B2.T()) {
                    wVar = null;
                }
                if (wVar == null) {
                    wVar = null;
                } else if (this.KG && wVar == f60.w.CG) {
                    wVar = f60.w.CH;
                }
            }
            gfVar.C1.setValue(wVar);
        }
        d8 d8Var = ((cj) this.CF).B7;
        cj cjVar4 = (cj) d8Var.CF;
        gf gfVar2 = (gf) d8Var.CG;
        f88.dx dxVarC1 = gfVar2.B.C1();
        f88.dx dxVar = d8Var.CP;
        if (dxVarC1 != dxVar || d8Var.JZ) {
            if (dxVarC1 != dxVar) {
                p83.l lVar = dxVar != null ? dxVar.B : null;
                if ((lVar == null || lVar.isEmpty()) && !cjVar4.G.B) {
                    gfVar2.F7(gfVar2.B.D8().H(dxVarC1 != null ? dxVarC1.C : null));
                }
            }
            f04.f2.CF(gfVar2, new f53.ch(1, d8Var.JX, null, "", "729546dd37db", 0, (byte) 20));
        }
        if (gfVar2.C0() && !gfVar2.FD() && cjVar4.K().F - d8Var.CN >= 6000) {
            f04.f2.C2(gfVar2);
        }
        d54.q qVar = d8Var.CL;
        if (qVar != null) {
            gf gfVar3 = (gf) qVar.CG;
            HashSet hashSet = (HashSet) qVar.CM;
            if (!((HashMap) qVar.CH).isEmpty() && ((f88.dx) qVar.CN) != gfVar3.BL()) {
                qVar.CN = gfVar3.BL();
                f80.m mVarB3 = ((hm) qVar.CJ).B3(gfVar3, gfVar3.BL(), (f80.k) qVar.CK, (LinkedHashMap) qVar.CL, hashSet);
                ?? r2 = mVarB3 != null ? (ArrayList) mVarB3.CK : 0;
                if (r2 == 0) {
                    r2 = arrayList;
                }
                p52.b7.BB(hashSet, r2);
                if (mVarB3 != null) {
                    pgVarG = mVarB3.G();
                } else {
                    pgVarG = pg.D;
                }
                gfVar3.BT.setValue(pgVarG);
                if (((c70.dx) qVar.CP) == null) {
                    if (mVarB3 == null || (dxVarB0 = mVarB3.B0(gfVar3)) == null) {
                        dxVarB0 = null;
                    } else {
                        ((cj) qVar.CF).B7.CJ.L(dxVarB0);
                    }
                    qVar.CP = dxVarB0;
                }
            }
        }
        f88.cg cgVar = gfVar2.B.D8().F;
        f88.cd cdVar = cgVar instanceof f88.cd ? (f88.cd) cgVar : null;
        if (cdVar != null && (list2 = cdVar.JZ) != null && list2.isEmpty()) {
            gfVar2.F7(gfVar2.B.D8().M());
        }
        d8Var.CP = null;
        gn gnVar = this.CL;
        cj cjVar5 = gnVar.B;
        gf gfVar4 = gnVar.C;
        v4 v4Var2 = (v4) gnVar.D.getValue();
        if (v4Var2 != null && (!v4Var2.B() || !((p52.b) gfVar4.B.C9()).isEmpty() || !cjVar5.X.CP.isEmpty())) {
            if (cjVar5.B8.B6() || cjVar5.G.B) {
                g04.b9.B(gfVar4);
            }
            f88.f1 f1VarM = gfVar4.M();
            if (f1VarM != null) {
                z = f1VarM.B;
            } else {
                z = false;
                if (cjVar5.G.B || (cjVar5.D instanceof k26.f)) {
                }
            }
            if (!z) {
                z8 = cjVar5.B8.K4;
            }
            p83.j jVarD = gfVar4.D();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : jVarD) {
                k kVar2 = (k) obj;
                if (kVar2.C() == j.CH) {
                    k0 k0Var = kVar2.B;
                    if ((k0Var != null ? k0Var.G : null) == kx.CJ) {
                        arrayList2.add(obj);
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i39 = 0;
            while (i39 < size) {
                Object obj2 = arrayList2.get(i39);
                i39++;
                p52.b7.BB(arrayList3, ((k) obj2).B0);
            }
            if (z8) {
                z10 = false;
            } else {
                db4 db4Var = gnVar.G;
                p83.j jVarC9 = gfVar4.B.C9();
                p83.l lVarBC = gfVar4.B.BC();
                kx kxVarR = gfVar4.R();
                if (jVarC9 == db4Var.CF && lVarBC == db4Var.CG && kxVarR == db4Var.CH) {
                    z10 = true;
                    if (!arrayList3.equals(gnVar.F)) {
                    }
                } else {
                    db4Var.CF = jVarC9;
                    db4Var.CG = lVarBC;
                    db4Var.CH = kxVarR;
                }
                z10 = false;
            }
            gnVar.F = arrayList3;
            if (!z10 || !p70.q.H(v4Var2.C, cjVar5.X.CP) || !p70.q.H(v4Var2.F, gnVar.B(v4Var2))) {
                if (z8) {
                    v4Var = v4.G;
                } else {
                    v4 v4VarD = g04.b9.D(gfVar4, new c55.r(arrayList3, (byte) 29));
                    Set set2 = cjVar5.X.CP;
                    kx kxVarR2 = gfVar4.R();
                    v4Var = new v4(v4VarD.B, set2, kxVarR2 != null ? com.anthropic.claude.conversation.bardhub.sends.b.BH(kxVarR2) : null, gnVar.B(v4VarD));
                }
                if (!v4Var.equals(v4Var2)) {
                    gnVar.D.setValue(v4Var);
                    cjVar5.B(new b6(gnVar, v4Var, (byte) 11));
                }
            }
        }
        gb gbVar = this.CM;
        dr drVar2 = gbVar.D;
        if (drVar2 != null) {
            if (drVar2.B.B8.B7()) {
                drVar2.B();
                return;
            }
            f88.f1 f1VarM2 = drVar2.D.M();
            if (f1VarM2 != null) {
                if (!drVar2.B.B8.B6()) {
                    f1VarM2 = null;
                }
                if (f1VarM2 != null) {
                    Long l = f1VarM2.B0;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    Set set3 = drVar2.J;
                    if (set3 == null || drVar2.D.FD()) {
                        set3 = null;
                    }
                    if (set3 == null) {
                        if (jLongValue <= drVar2.G && (list = drVar2.F) != null) {
                            gf gfVar5 = drVar2.D;
                            cj cjVar6 = drVar2.B;
                            if (!f69.b.F(gfVar5, list, cjVar6.B8.CK.J, cjVar6.M, drVar2.H)) {
                                return;
                            }
                        }
                        drVar2.B();
                        return;
                    }
                    drVar2.J = null;
                    ArrayList arrayListB = drVar2.C.B(drVar2.D.BL());
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayListB.size();
                    int i100 = 0;
                    while (i100 < size2) {
                        Object obj3 = arrayListB.get(i100);
                        i100++;
                        if (set3.contains(((k3) obj3).B)) {
                            arrayList4.add(obj3);
                        }
                    }
                    if (drVar2.B.M) {
                        f88.f7 f7Var = drVar2.D.B.G;
                        List listDK = p52.b2.DK(arrayList4, 32);
                        Iterator it = listDK.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            arrayList = new ArrayList(p52.b3.B5(listDK, 10));
                            arrayList.add(next);
                            Object obj4 = next;
                            while (it.hasNext()) {
                                k3 k3VarB = k3.B((k3) it.next(), null, ((k3) obj4).B, null, 0, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -3, Integer.MAX_VALUE);
                                arrayList.add(k3VarB);
                                obj4 = k3VarB;
                            }
                        }
                        listG = f88.f8.J(f7Var, arrayList);
                    } else {
                        listG = f69.b.G(arrayList4, new f53.ch(1, drVar2.D.B.G, null, "", "b5a5b7650095", 1, (byte) 22));
                    }
                    if (drVar2.H && listG.equals(drVar2.F)) {
                        return;
                    }
                    k9 k9Var = (k9) p52.b2.C3(listG);
                    if (k9Var != null && (k3Var = k9Var.B) != null) {
                        drVar2.F = listG;
                        drVar2.G = jLongValue;
                        drVar2.H = true;
                        f88.f1 f1VarB = f88.f1.B(f1VarM2, false, null, null, null, null, false, false, false, null, f1VarM2.B0 != null ? Long.valueOf(drVar2.K) : null, drVar2.B.B8.KV, null, 5242879);
                        gb gbVar2 = drVar2.C;
                        k32.d5 d5Var2 = new k32.d5(k3Var.B);
                        if (k3Var.C == null) {
                            d5Var2 = null;
                        }
                        ((p92.p) gbVar2.B5.getValue()).G(new c62.b1(gbVar2, new bz5((Object) gbVar2, (Object) listG, (Object) f1VarB, (Object) (d5Var2 != null ? d5Var2.B : null), (byte) 17), (byte) 18));
                        return;
                    }
                    drVar2.B();
                    return;
                }
                return;
            }
            return;
        }
        if (gbVar.X && !f81.b9.BN(gbVar.C.BL())) {
            gbVar.Q = true;
        }
        gbVar.X = f81.b9.BN(gbVar.C.BL());
        int i101 = gbVar.W;
        if (i101 > 0) {
            int i102 = i101 - 1;
            gbVar.W = i102;
            if (i102 == 0) {
                gbVar.F();
            }
        }
        db4 db4Var2 = gbVar.F;
        f88.dx dxVarBL = gbVar.C.BL();
        if (gbVar.B.B8.CP.J) {
            dxVarBL = null;
        }
        p83.l lVarBC2 = gbVar.C.B.BC();
        f88.f1 f1VarM3 = gbVar.C.M();
        if (dxVarBL == db4Var2.CF && lVarBC2 == db4Var2.CG && f1VarM3 == db4Var2.CH) {
            return;
        }
        db4Var2.CF = dxVarBL;
        db4Var2.CG = lVarBC2;
        db4Var2.CH = f1VarM3;
        gbVar.F();
    }
}
