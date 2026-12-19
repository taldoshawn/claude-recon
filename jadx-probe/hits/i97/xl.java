package i97;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class xl {
    public static final long CB;
    public static final long CC;
    public static final /* synthetic */ int CD = 0;
    public final dt B;
    public final xn B0;
    public final xp B1;
    public final xn B2;
    public final h9.cj B3 = h9.j.BH(null);
    public final jc B4;
    public final h9.cj B5;
    public final h9.cj B6;
    public final h9.cj B7;
    public final h9.cj B8;
    public final h9.cj B9;
    public final h9.cj BB;
    public final h9.cj BC;
    public final h9.cj BD;
    public final h9.cj BF;
    public final h9.cf BG;
    public final h9.cj BH;
    public final h9.cj BJ;
    public final h9.cj BK;
    public String BL;
    public boolean BM;
    public String BN;
    public boolean BP;
    public boolean BQ;
    public boolean BR;
    public final zn BS;
    public p3 BT;
    public final LinkedHashMap BV;
    public p90.cx BW;
    public boolean BX;
    public final LinkedHashSet BZ;
    public final String C;
    public final LinkedHashSet C0;
    public int C1;
    public final h9.cj C2;
    public f33.x1 C3;
    public final p80.w C4;
    public final LinkedHashSet C5;
    public f44.kb C6;
    public final h9.cj C7;
    public String C8;
    public p90.cx C9;
    public final xn D;
    public final g12.z F;
    public final vc G;
    public final f19.hl H;
    public final xn J;
    public final c K;
    public final xn L;
    public final hb M;
    public final j7 N;
    public final xn P;
    public final xq Q;
    public final lr R;
    public final xq S;
    public final xn T;
    public final i79.bj V;
    public final i86.b W;
    public final xn X;
    public final xn Z;

    static {
        p80.h hVar = p80.j.CG;
        CB = p80.l.W(10, p80.m.MINUTES);
        CC = p80.l.W(5, p80.m.SECONDS);
    }

    public xl(dt dtVar, String str, xn xnVar, g12.z zVar, vc vcVar, f19.hl hlVar, xn xnVar2, c cVar, xn xnVar3, hb hbVar, j7 j7Var, xn xnVar4, xq xqVar, lr lrVar, xq xqVar2, xn xnVar5, i79.bj bjVar, i86.b bVar, xn xnVar6, xn xnVar7, xn xnVar8, xp xpVar, e77.dg dgVar, xn xnVar9) {
        this.B = dtVar;
        this.C = str;
        this.D = xnVar;
        this.F = zVar;
        this.G = vcVar;
        this.H = hlVar;
        this.J = xnVar2;
        this.K = cVar;
        this.L = xnVar3;
        this.M = hbVar;
        this.N = j7Var;
        this.P = xnVar4;
        this.Q = xqVar;
        this.R = lrVar;
        this.S = xqVar2;
        this.T = xnVar5;
        this.V = bjVar;
        this.W = bVar;
        this.X = xnVar6;
        this.Z = xnVar7;
        this.B0 = xnVar8;
        this.B1 = xpVar;
        this.B2 = xnVar9;
        Class cls = null;
        int i = 0;
        this.B4 = new jc(dgVar, zVar, new vl(0, this, cls, "", "3ebcdfd75db8", i, (byte) 2));
        Boolean bool = Boolean.FALSE;
        this.B5 = h9.j.BH(bool);
        this.B6 = h9.j.BH(null);
        this.B7 = h9.j.BH(null);
        this.B8 = h9.j.BH(null);
        this.B9 = h9.j.BH(null);
        this.BB = h9.j.BH(bool);
        this.BC = h9.j.BH(null);
        this.BD = h9.j.BH(null);
        this.BF = h9.j.BH(null);
        this.BG = new h9.cf(0);
        this.BH = h9.j.BH(p52.b9.CF);
        this.BJ = h9.j.BH(null);
        this.BK = h9.j.BH(null);
        this.BS = new zn(zVar, new x3(this, (byte) 0), new xd(1, this, cls, "", "332a60643be5", i, (byte) 0));
        this.BV = new LinkedHashMap();
        this.BZ = new LinkedHashSet();
        this.C0 = new LinkedHashSet();
        this.C2 = h9.j.BH(null);
        this.C4 = p80.w.B;
        this.C5 = new LinkedHashSet();
        this.C7 = h9.j.BH(null);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x011a  */
    public static void CV(xl xlVar, v8 v8Var, String str, String str2, boolean z, p69.b bVar, boolean z8, i49.n nVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i) {
        boolean z15;
        String str3;
        String str4;
        boolean z16 = z;
        p69.b jkVar = bVar;
        if ((i & 8) != 0) {
            z16 = false;
        }
        if ((i & 16) != 0) {
            jkVar = new jk((byte) 7);
        }
        if ((i & 32) != 0) {
            z8 = false;
        }
        if ((i & 64) != 0) {
            nVar = null;
        }
        if ((i & 128) != 0) {
            z10 = false;
        }
        if ((i & 256) != 0) {
            z11 = false;
        }
        if ((i & 512) != 0) {
            z12 = false;
        }
        if ((i & 1024) != 0) {
            z13 = false;
        }
        boolean z17 = (i & 2048) != 0;
        boolean z18 = (i & 4096) == 0;
        if ((i & 8192) != 0) {
            z14 = false;
        }
        vc vcVar = xlVar.G;
        h9.cj cjVar = xlVar.BC;
        if (vcVar != null) {
            p90.cx cxVar = xlVar.C9;
            if (cxVar != null) {
                cxVar.J(null);
            }
            p3 p3Var = xlVar.BT;
            if (p3Var != null) {
                if (!p3Var.B.equals(v8Var.JX) || !p3Var.G.equals(v8Var.JZ) || !p3Var.L.equals(v8Var.K1) || p3Var.H != v8Var.K2 || p3Var.B5 != v8Var.L5 || !p70.q.H(p3Var.B9, v8Var.LB) || p3Var.BB != v8Var.LC || p3Var.R != v8Var.K9 || p3Var.BF != v8Var.LD || !p70.q.H(p3Var.Z, v8Var.KB) || !p70.q.H(p3Var.B0, v8Var.KC) || !p70.q.H(p3Var.B3, v8Var.L3)) {
                    p3Var = null;
                }
                if (p3Var != null) {
                    String str5 = p3Var.B;
                    kl klVarBV = xlVar.BV(p3Var);
                    if (klVarBV.G(p3Var)) {
                        p90.cx cxVar2 = xlVar.BW;
                        if (cxVar2 == null || !cxVar2.F()) {
                            xlVar.CM(null);
                            xlVar.CL(null);
                            xlVar.CK(null);
                            if (!z16) {
                                int i24 = klVarBV.BC;
                                j7 j7Var = xlVar.N;
                                if (i24 >= ((j7Var != null ? j7Var.F() : null) != null ? 1 : 2)) {
                                    p90.b9.BF(xlVar.F, null, 0, new x9(xlVar, (byte) 2), 3);
                                }
                            }
                            if (z16 && !z8) {
                                z15 = klVarBV.B();
                            }
                            rh rhVar = klVarBV.B3;
                            if (rhVar == null || !klVarBV.B()) {
                                rhVar = null;
                            }
                            d6 d6Var = klVarBV.Q;
                            if (d6Var == null || (str3 = d6Var.B) == null) {
                                d6 d6Var2 = klVarBV.P;
                                str3 = null;
                                if (d6Var2 != null) {
                                    str3 = d6Var2.B;
                                }
                            }
                            if (!p70.q.H(str3, klVarBV.BB)) {
                                klVarBV.B4 = 0;
                            }
                            klVarBV.B3 = null;
                            d6 d6Var3 = klVarBV.Q;
                            if (d6Var3 == null || (str4 = d6Var3.B) == null) {
                                d6 d6Var4 = klVarBV.P;
                                str4 = null;
                                if (d6Var4 != null) {
                                    str4 = d6Var4.B;
                                }
                            }
                            klVarBV.BB = str4;
                            if (d6Var3 == null || !z16 || !z13 || !xlVar.D1(p3Var, klVarBV)) {
                                d6Var3 = null;
                            }
                            sm smVar = vcVar.D;
                            if (!z16 || (d6Var3 == null && !xlVar.D0(p3Var, klVarBV))) {
                                smVar = null;
                            }
                            f19.hl hlVar = xlVar.H;
                            kj kjVar = null;
                            if (hlVar != null) {
                                if (!z8 || smVar == null) {
                                    hlVar = null;
                                }
                                if (hlVar != null) {
                                    kjVar = new kj(p3Var, new dd(hlVar.B, (Set) hlVar.J().CH, p52.b2.DZ(((LinkedHashMap) hlVar.P).keySet())));
                                }
                            }
                            klVarBV.CW = kjVar;
                            if (str2.length() == 0) {
                                xlVar.C6 = null;
                            }
                            cjVar.setValue(str5);
                            xlVar.C2.setValue(str5);
                            i79.b1 b1Var = new i79.b1(xlVar, p3Var, jkVar, (byte) 16);
                            xlVar.C1(p3Var, klVarBV, b1Var, new xk(xlVar, p3Var, z18, klVarBV, z10, z17, rhVar, vcVar, str2, str, v8Var, smVar, nVar, z14, z11, z12, d6Var3, z8, z15));
                            if (klVarBV.BK) {
                                return;
                            }
                            cjVar.setValue(null);
                            b1Var.invoke();
                        }
                    }
                }
            }
        }
    }

    public static Object D(xl xlVar, hj hjVar, p3 p3Var, d6 d6Var, kl klVar, boolean z, g51.f fVar, int i) {
        if ((i & 16) != 0) {
            z = false;
        }
        return xlVar.C(hjVar, p3Var, d6Var, klVar, z, (i & 32) == 0, new h95.c3(xlVar, fVar, (byte) 20));
    }

    public final boolean B(wh whVar) {
        p3 p3Var = this.BT;
        return p3Var != null && !p3Var.B.equals(whVar.C().B) && p3Var.F.equals(whVar.C().F) && p3Var.J;
    }

    public final void B0(kl klVar, String str) {
        klVar.BN = true;
        if (!klVar.BK) {
            C9(klVar);
            klVar.C4 = null;
            klVar.C5 = null;
            CP(klVar, klVar.BN);
        }
        p90.cx cxVar = klVar.BR;
        if (cxVar != null) {
            cxVar.J(null);
        }
        p3 p3Var = this.BT;
        if (p70.q.H(p3Var != null ? p3Var.B : null, str)) {
            this.BT = null;
        }
        this.B4.D(this.BT);
        this.B5.setValue(Boolean.FALSE);
        h9.cj cjVar = this.B7;
        if (p70.q.H((String) cjVar.getValue(), str)) {
            cjVar.setValue(null);
        }
        C8();
        this.BS.H();
    }

    public final int B1() {
        return this.BG.N();
    }

    public final g4 B2() {
        return (g4) this.B3.getValue();
    }

    public final g6 B3() {
        return (g6) this.BJ.getValue();
    }

    public final boolean B4() {
        return ((Boolean) this.X.invoke()).booleanValue();
    }

    public final boolean B5() {
        return ((Boolean) this.T.invoke()).booleanValue();
    }

    public final ck B6() {
        return (ck) this.B8.getValue();
    }

    public final v8 B7() {
        return (v8) this.C7.getValue();
    }

    public final boolean B8() {
        return ((Boolean) this.B0.invoke()).booleanValue();
    }

    public final boolean B9() {
        return ((Boolean) this.Z.invoke()).booleanValue();
    }

    public final boolean BB() {
        vc vcVar = this.G;
        return vcVar != null && vcVar.D.G();
    }

    public final List BC() {
        return (List) this.BH.getValue();
    }

    public final v8 BD() {
        return (v8) this.B6.getValue();
    }

    public final wh BF() {
        return (wh) this.BF.getValue();
    }

    public final boolean BG(p3 p3Var, kl klVar) {
        p3 p3Var2 = this.BT;
        if (((Boolean) this.D.invoke()).booleanValue()) {
            return (p70.q.H(p3Var2 != null ? p3Var2.B : null, p3Var.B) && p3Var2.G.equals(p3Var.G) && xm.B(p3Var2) && !klVar.BQ && p3Var2.C == p2.CF && p3Var2.H == p3Var.H && p3Var2.R == p3Var.R && p3Var2.BB == p3Var.BB) ? false : true;
        }
        return true;
    }

    public final void BH() {
        p90.cx cxVar = this.BW;
        if (cxVar == null || !cxVar.F()) {
            this.BW = p90.b9.BF(this.F, null, 0, new x9(this, (byte) 0), 3);
            p3 p3Var = this.BT;
            if (p3Var != null) {
                D2(p3Var, BV(p3Var));
            }
            C8();
        }
    }

    public final void BJ(String str, String str2) {
        jc jcVar = this.B4;
        jcVar.B(str);
        jcVar.F.put(str, new jb(str2, ((Number) jcVar.B.invoke()).longValue() + p80.j.P(jc.H), p90.b9.BF(jcVar.C, null, 0, new i67.p(jcVar, str, (byte) 27), 3)));
        C8();
    }

    public final Object BK(kl klVar, p90.c7 c7Var, i82.z zVar) {
        p90.cx cxVarC5;
        p51.j.F(zVar.CG);
        boolean z = zVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (!z) {
            cxVarC5 = C5(klVar);
            if (B4()) {
                long j = xm.H;
                g12.x xVar = new g12.x(cxVarC5, c7Var);
                zVar.CJ = klVar;
                zVar.CK = cxVarC5;
                zVar.CH = true;
                Object objC2 = p90.b9.C2(j, xVar, zVar);
                p59.b bVar = p59.b.CF;
                if (objC2 == bVar) {
                    return bVar;
                }
            }
            return b2Var;
        }
        cxVarC5 = (p90.cx) zVar.CK;
        klVar = (kl) zVar.CJ;
        cxVarC5.J(null);
        if (klVar.BW == cxVarC5) {
            klVar.BW = null;
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    public final boolean BL(kl klVar) {
        boolean z;
        d6 d6Var = klVar.R;
        if (d6Var == null || !(d6Var.F instanceof dw)) {
            return false;
        }
        b13.c4 c4Var = klVar.CH;
        boolean zH = false;
        Boolean boolValueOf = null;
        if (c4Var != null) {
            f19.hl hlVar = this.H;
            if (hlVar != null) {
                String str = d6Var.B;
                if (!((Set) c4Var.CH).contains(str) && !hlVar.V(str)) {
                    z = hlVar.T(str, c4Var.CG);
                }
                boolValueOf = Boolean.valueOf(z);
            }
            zH = p70.q.H(boolValueOf, Boolean.TRUE);
        }
        return !zH;
    }

    public final void BM(p3 p3Var, kl klVar) {
        if (!klVar.CJ || klVar.BK) {
            return;
        }
        CN(p52.b2.D0(BC(), new t3(p3Var.B, p3Var.G, p3Var.H, true, false, false, false, klVar.CN, true, false, false, null, false, 32256)));
    }

    public final void BN(p3 p3Var, kl klVar) {
        if (klVar.BK) {
            klVar.CL = p3Var;
            return;
        }
        if ((!klVar.BM && klVar.CZ != 1) || klVar.CJ || klVar.BL) {
            return;
        }
        boolean zB = xm.B(p3Var);
        String str = p3Var.B;
        if (zB || (p3Var.B() && !p3Var.M)) {
            boolean zBQ = p52.b2.BQ(xm.J, p3Var.D);
            List listBC = BC();
            String str2 = p3Var.G;
            boolean z = p3Var.H;
            String str3 = klVar.CN;
            boolean z8 = !zBQ;
            boolean z10 = p3Var.R;
            boolean zC = p3Var.C();
            r3 r3VarR = klVar.C6 ? qz.CH : null;
            if (r3VarR == null) {
                r3VarR = R(str);
            }
            CN(p52.b2.D0(listBC, new t3(str, str2, z, false, false, false, false, str3, z8, z10, zBQ, r3VarR, zC, 12288)));
        }
    }

    public final void BP(wh whVar) {
        if (BF() != whVar || whVar.D() == wg.CG) {
            return;
        }
        if (((Boolean) whVar.J.getValue()).booleanValue()) {
            S(c70.mc.UPDATE, c70.mb.SKIPPED);
        }
        W(whVar, whVar.B instanceof wd ? qz.CH : qx.CH);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    public final void BQ(p3 p3Var, kl klVar) {
        boolean z;
        String str = p3Var.B;
        r3 r3VarR = R(str);
        if (!klVar.CK || klVar.BK) {
            return;
        }
        if (klVar.CJ || klVar.BM || (r3VarR != null && klVar.CZ == 1)) {
            r3 r3VarCD = CD(str);
            if (r3VarCD != null) {
                p76.n nVar = sn.B;
                boolean z8 = r3VarCD instanceof qr;
                if (z8) {
                    switch (((qr) r3VarCD).CF.ordinal()) {
                        case 10:
                        default:
                            if (((Boolean) this.T.invoke()).booleanValue() || (!z8 && !r3VarCD.equals(r2.CH) && !r3VarCD.equals(qv.CH) && !r3VarCD.equals(qq.CH))) {
                            }
                        case 8:
                        case 9:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                        case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                        case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                        case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                        case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                            if (klVar.CM) {
                            }
                            break;
                    }
                    if (r3VarCD == null) {
                        r3VarCD = r3VarR;
                    }
                } else if (((Boolean) this.T.invoke()).booleanValue()) {
                }
                if ((!sn.B(r3VarCD) || !klVar.CR) && (!r3VarCD.equals(qz.CH) || klVar.CM)) {
                    r3VarCD = null;
                }
                if (r3VarCD == null) {
                    r3VarCD = r3VarR;
                }
            } else {
                r3VarCD = r3VarR;
            }
            List listBC = BC();
            String str2 = p3Var.B;
            String str3 = p3Var.G;
            boolean z10 = false;
            if (p3Var.H && (!klVar.CJ || !B8())) {
                z10 = true;
            }
            boolean z11 = p3Var.R;
            boolean zC = p3Var.C();
            String str4 = klVar.CN;
            boolean z12 = klVar.CJ;
            boolean z13 = klVar.CM;
            if (!klVar.CR) {
                z = klVar.CS;
            }
            CN(p52.b2.D0(listBC, new t3(str2, str3, z10, z12, z13, z, klVar.CS, str4, false, z11, false, r3VarCD, zC, 13568)));
            d2 d2Var = new d2(str, klVar.C);
            if (!klVar.B || p3Var.B() || p3Var.B8) {
                d2Var = null;
            }
            CM(d2Var);
            C6();
        }
    }

    public final t3 BR(p3 p3Var) {
        Object objPrevious;
        List listBC = BC();
        ListIterator listIterator = listBC.listIterator(listBC.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (!p70.q.H(((t3) objPrevious).B, p3Var.B));
        return (t3) objPrevious;
    }

    public final Object BS(x8 x8Var) {
        Object objC2 = x8Var.CG;
        p51.j.F(objC2);
        if (!x8Var.CJ) {
            long j = xm.H;
            x9 x9Var = new x9(this, (byte) 1);
            x8Var.CJ = true;
            objC2 = p90.b9.C2(j, x9Var, x8Var);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        k6 k6Var = objC2 instanceof k6 ? (k6) objC2 : null;
        if (k6Var != null) {
            return k6Var.B;
        }
        return null;
    }

    public final boolean BT(p3 p3Var, d6 d6Var) {
        b19.f fVar;
        String str;
        if (!((Boolean) this.P.invoke()).booleanValue() || p3Var.S) {
            return false;
        }
        k6 k6Var = BV(p3Var).BT;
        return ((k6Var != null && k6Var.B42()) || (fVar = p3Var.T) == null || !((String) fVar.CH).equals(d6Var.B) || (str = (String) fVar.CJ) == null || !str.equals(d6Var.D) || p3Var.B() || (d6Var.F instanceof dw)) ? false : true;
    }

    public final kl BV(p3 p3Var) {
        String str = p3Var.B;
        LinkedHashMap linkedHashMap = this.BV;
        Object klVar = linkedHashMap.get(str);
        if (klVar == null) {
            klVar = new kl();
            linkedHashMap.put(str, klVar);
        }
        return (kl) klVar;
    }

    public final String BW(p3 p3Var, kl klVar) {
        f44.kb kbVar = this.C6;
        if (kbVar == null) {
            return null;
        }
        if (!kbVar.B.equals(p3Var.B6) || klVar.CX != 3 || klVar.F) {
            kbVar = null;
        }
        if (kbVar != null) {
            return kbVar.C;
        }
        return null;
    }

    public final void BX(p3 p3Var, String str, r3 r3Var, boolean z) {
        t3 t3VarBR = BR(p3Var);
        t3 t3VarB38 = t3VarBR != null ? t3.B38(t3VarBR, r3Var, 30719) : new t3(p3Var.B, p3Var.G, p3Var.H, false, false, false, false, str, z, false, false, r3Var, false, 30208);
        List listBC = BC();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBC) {
            if (((t3) obj) != t3VarBR) {
                arrayList.add(obj);
            }
        }
        CN(p52.b2.D0(arrayList, t3VarB38));
    }

    public final void BZ(boolean z) {
        zn znVar = this.BS;
        znVar.D(z);
        if (!znVar.B()) {
            this.BM = false;
            this.BR = false;
            p3 p3Var = this.BT;
            if (p3Var != null) {
                kl klVarBV = BV(p3Var);
                if (klVarBV.D0 != 3) {
                    klVarBV = null;
                }
                if (klVarBV != null) {
                    klVarBV.CP = true;
                    return;
                }
                return;
            }
            return;
        }
        C6();
        if (this.BX) {
            this.BX = false;
            p3 p3Var2 = this.BT;
            if (p3Var2 != null) {
                if (p3Var2.C == p2.CF) {
                    C4(p3Var2, BV(p3Var2));
                }
                C8();
            }
        }
        p3 p3Var3 = this.BT;
        if (p3Var3 != null) {
            D2(p3Var3, BV(p3Var3));
        }
        C8();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009f, code lost:
    
        if (BK(r13, null, new i82.z(r9, r16, 9)) == r7) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0163, code lost:
    
        if (BK(r13, r3, new i82.z(r9, r16, 9)) == r7) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0165, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(i97.hj r10, i97.p3 r11, i97.d6 r12, i97.kl r13, boolean r14, boolean r15, h95.c3 r16) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i97.xl.C(i97.hj, i97.p3, i97.d6, i97.kl, boolean, boolean, h95.c3):java.lang.Object");
    }

    public final void C0(String str, String str2) {
        p51.k kVar;
        List<lc> list;
        kl klVar = (kl) this.BV.get(str);
        if (klVar != null) {
            if (!B4()) {
                klVar = null;
            }
            if (klVar != null) {
                j7 j7Var = this.N;
                if (str2 != null && j7Var != null && ((list = j7Var.S) == null || !list.isEmpty())) {
                    for (lc lcVar : list) {
                        if (p70.q.H(lcVar.B, str2) && !lcVar.G) {
                            return;
                        }
                    }
                }
                klVar.BF = str2;
                if (str2 != null) {
                    if (j7Var != null) {
                        j7Var.R = new p51.k(str, str2);
                        return;
                    }
                    return;
                }
                String str3 = null;
                if (j7Var != null && (kVar = j7Var.R) != null) {
                    str3 = (String) kVar.CF;
                }
                if (p70.q.H(str3, str)) {
                    j7Var.R = null;
                }
            }
        }
    }

    public final void C1(p3 p3Var, kl klVar, p69.b bVar, p69.g gVar) {
        String str = p3Var.B;
        if (klVar.BK) {
            return;
        }
        if (!((Boolean) this.D.invoke()).booleanValue()) {
            B0(klVar, str);
            return;
        }
        klVar.BK = true;
        klVar.D0 = 4;
        f19.hl hlVar = this.H;
        if (hlVar != null) {
            hlVar.G(str);
        }
        this.B5.setValue(Boolean.FALSE);
        this.B7.setValue(null);
        C8();
        p90.b9.BF(this.F, null, 0, new h34.kn(gVar, klVar, this, p3Var, bVar, (byte) 17), 3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if (r3 != r4) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r3 == r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        r3 = (i97.r3) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r3 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        return new i97.q(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        return i97.n.CH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r0 != 1) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C2(i97.rq r6, i97.k2 r7) {
        /*
            r5 = this;
            java.lang.Object r3 = r7.CG
            p51.j.F(r3)
            byte r0 = r7.CJ
            p59.b r4 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L13
            java.lang.Object r6 = r7.CK
            i97.rq r6 = (i97.rq) r6
            if (r0 == r1) goto L2b
            goto L4d
        L13:
            i97.vc r0 = r5.G
            r3 = 0
            if (r0 == 0) goto L2d
            i97.sm r0 = r0.D
            r7.CK = r6
            r7.CJ = r1
            h90.n r1 = new h90.n
            r2 = 24
            r1.<init>(r0, r7, r2)
            java.lang.Object r3 = r0.B2(r6, r1)
            if (r3 == r4) goto L4c
        L2b:
            i97.t8 r3 = (i97.t8) r3
        L2d:
            if (r3 != 0) goto L32
            i97.p r0 = i97.p.CH
            return r0
        L32:
            boolean r0 = r3 instanceof i97.t7
            if (r0 == 0) goto L5a
            java.lang.String r0 = r6.B
            i97.t7 r3 = (i97.t7) r3
            r2 = 0
            r7.CK = r2
            r1 = 2
            r7.CJ = r1
            i97.x8 r1 = new i97.x8
            r1.<init>(r5, r7, r2)
            java.lang.Object r3 = r5.J(r0, r3, r1)
            if (r3 != r4) goto L4d
        L4c:
            return r4
        L4d:
            i97.r3 r3 = (i97.r3) r3
            if (r3 == 0) goto L57
            i97.q r0 = new i97.q
            r0.<init>(r3)
            return r0
        L57:
            i97.n r0 = i97.n.CH
            return r0
        L5a:
            boolean r0 = r3 instanceof i97.t6
            if (r0 == 0) goto L67
            i97.q r0 = new i97.q
            i97.qn r1 = i97.qn.CH
            r0.<init>(r1)
            return r0
        L67:
            i97.q r0 = new i97.q
            i97.qm r1 = i97.qm.CH
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i97.xl.C2(i97.rq, i97.k2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:124:0x01db  */
    /* JADX WARN: Code duplicated, block: B:126:0x01df  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:134:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:136:0x01fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x0200  */
    /* JADX WARN: Code duplicated, block: B:139:0x0208  */
    /* JADX WARN: Code duplicated, block: B:141:0x020b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0211  */
    /* JADX WARN: Code duplicated, block: B:145:0x0219  */
    /* JADX WARN: Code duplicated, block: B:147:0x021d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x021e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:68:0x0117  */
    /* JADX WARN: Code duplicated, block: B:71:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:77:0x013b  */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0145  */
    /* JADX WARN: Code duplicated, block: B:85:0x014d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0168  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (r3 != r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r3 == r5) goto L27;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x008e, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C3(i97.k2 r15) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i97.xl.C3(i97.k2):java.lang.Object");
    }

    public final void C4(p3 p3Var, kl klVar) {
        if (klVar.CX == 1 && xm.B(p3Var)) {
            boolean z = false;
            if (((Boolean) this.D.invoke()).booleanValue() && !((Boolean) this.L.invoke()).booleanValue()) {
                klVar.CX = 3;
                klVar.D = null;
                klVar.CD = true;
                return;
            }
            klVar.CX = 2;
            boolean z8 = false;
            if (this.H != null && L() && p3Var.Q) {
                z8 = true;
            }
            klVar.CQ = z8;
            klVar.V = p90.b9.BF(this.F, null, 0, new d44.dd((Object) this, (Object) klVar, (Object) p3Var, z, (byte) 17), 3);
        }
    }

    public final p90.cx C5(kl klVar) {
        klVar.C2 = false;
        p90.cx cxVarBF = p90.b9.BF(this.F, null, 0, new d44.dd(klVar, this, (byte) 18), 3);
        klVar.BW = cxVarBF;
        return cxVarBF;
    }

    public final void C6() {
        p90.cx cxVar;
        d2 d2Var = (d2) this.BK.getValue();
        if (d2Var != null) {
            if (!d2Var.C || !this.BP || !this.BS.B()) {
                d2Var = null;
            }
            if (d2Var != null) {
                if (!((Boolean) this.D.invoke()).booleanValue() || ((cxVar = this.BW) != null && cxVar.F())) {
                    CM(new d2(d2Var.B, false));
                } else {
                    p90.b9.BF(this.F, null, 0, new l1(this, d2Var, (byte) 10), 3);
                }
            }
        }
    }

    public final void C7(kj kjVar, String str, String str2) {
        if (((Boolean) this.D.invoke()).booleanValue()) {
            kjVar.F = p90.b9.M(this.F, null, 0, new w7((Object) this, (Object) kjVar, (Object) str2, (Object) str, (byte) 4), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0140  */
    /* JADX WARN: Code duplicated, block: B:101:0x0146  */
    /* JADX WARN: Code duplicated, block: B:125:0x0198  */
    /* JADX WARN: Code duplicated, block: B:164:0x0217  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:233:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:249:0x0317  */
    /* JADX WARN: Code duplicated, block: B:266:0x034f  */
    /* JADX WARN: Code duplicated, block: B:270:0x0359  */
    /* JADX WARN: Code duplicated, block: B:275:0x0369  */
    /* JADX WARN: Code duplicated, block: B:386:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:403:0x050d  */
    /* JADX WARN: Code duplicated, block: B:412:0x0528  */
    /* JADX WARN: Code duplicated, block: B:461:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:509:0x064c  */
    /* JADX WARN: Code duplicated, block: B:540:0x06bb  */
    public final void C8() {
        boolean z;
        j8 j8Var;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        g4 g4VarB2;
        d6 d6Var;
        p90.cx cxVar;
        j3 j3Var;
        d6 d6Var2;
        d6 d6Var3;
        d6 d6Var4;
        k6 k6Var;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        p90.cx cxVar2;
        d6 d6Var5;
        d6 d6Var6;
        d6 d6Var7;
        k6 k6Var2;
        b06.f fVar;
        p3 p3Var = this.BT;
        p90.cx cxVar3 = this.BW;
        boolean z20 = false;
        if (cxVar3 != null && cxVar3.F()) {
            z20 = true;
        }
        vc vcVar = this.G;
        boolean z21 = false;
        if (p3Var != null && vcVar != null && ((Boolean) this.D.invoke()).booleanValue() && BV(p3Var).G(p3Var)) {
            z21 = true;
        }
        f19.hl hlVar = this.H;
        if (hlVar != null && (p3Var == null || p3Var.B4)) {
            z = ((Boolean) this.J.invoke()).booleanValue();
        }
        if (p3Var == null || (fVar = p3Var.V) == null) {
            j8Var = null;
        } else {
            if (p3Var.C != p2.CF) {
                fVar = null;
            }
            if (fVar != null) {
                String strF = this.B4.F((String) fVar.CH);
                if (strF != null) {
                    boolean z22 = fVar.CG;
                    if (p3Var.X) {
                        int length = strF.length();
                        if (4 <= length && length < 65 && p79.x.CM(strF) != ' ') {
                            int i = 0;
                            if (p79.x.D2(strF) != ' ') {
                                while (true) {
                                    if (i < strF.length()) {
                                        char cCharAt = strF.charAt(i);
                                        if (' ' <= cCharAt && cCharAt < 127) {
                                            i++;
                                        }
                                    } else {
                                        if (!P(strF)) {
                                        }
                                        if (strF != null) {
                                            j8Var = new j8(strF, fVar);
                                        } else {
                                            j8Var = null;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (z22) {
                        int length2 = strF.length();
                        if (4 <= length2 && length2 < 65 && p79.x.CM(strF) != ' ' && p79.x.D2(strF) != ' ') {
                            StringBuilder sb = new StringBuilder();
                            for (int i24 = 0; i24 < strF.length(); i24++) {
                                char cCharAt2 = strF.charAt(i24);
                                if (!p79.x.CG(" -", cCharAt2)) {
                                    sb.append(cCharAt2);
                                }
                            }
                            String string = sb.toString();
                            int length3 = string.length();
                            if (4 <= length3) {
                                int i39 = 0;
                                if (length3 < 9) {
                                    while (true) {
                                        if (i39 < string.length()) {
                                            char cCharAt3 = string.charAt(i39);
                                            if ('0' <= cCharAt3 && cCharAt3 < ':') {
                                                i39++;
                                            }
                                        } else {
                                            if (!P(strF)) {
                                            }
                                            if (strF != null) {
                                                j8Var = new j8(strF, fVar);
                                            } else {
                                                j8Var = null;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        int length4 = strF.length();
                        if (4 <= length4 && length4 < 17 && !p79.x.CG(" -", p79.x.CM(strF))) {
                            int i100 = 0;
                            if (!p79.x.CG(" -", p79.x.D2(strF))) {
                                while (true) {
                                    if (i100 < strF.length()) {
                                        char cCharAt4 = strF.charAt(i100);
                                        if (p79.x.CG(" -", cCharAt4) || (('a' <= cCharAt4 && cCharAt4 < '{') || (('A' <= cCharAt4 && cCharAt4 < '[') || ('0' <= cCharAt4 && cCharAt4 < ':')))) {
                                            i100++;
                                        }
                                    } else {
                                        if (!P(strF)) {
                                        }
                                        if (strF != null) {
                                            j8Var = new j8(strF, fVar);
                                        } else {
                                            j8Var = null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    strF = null;
                    if (strF != null) {
                        j8Var = new j8(strF, fVar);
                    } else {
                        j8Var = null;
                    }
                } else {
                    j8Var = null;
                }
            } else {
                j8Var = null;
            }
        }
        hb hbVar = this.M;
        kp kpVar = kp.CH;
        Object g2Var = null;
        if (p3Var != null) {
            boolean z23 = p3Var.M;
            String str = p3Var.G;
            boolean z24 = p3Var.S;
            boolean z25 = p3Var.N;
            kl klVarBV = BV(p3Var);
            if (z && (d6Var7 = klVarBV.D) != null && d6Var7.H && (((k6Var2 = klVarBV.BT) == null || !k6Var2.B42()) && !klVarBV.C8 && hbVar != null && hbVar.M(d6Var7) && !z25 && hlVar != null && !hlVar.V(d6Var7.B))) {
                z14 = this.C0.contains(p3Var.F) ? false : true;
            }
            boolean z26 = false;
            if (B8() && z && (d6Var6 = klVarBV.D) != null && !d6Var6.C() && ((z24 || (d6Var6.F instanceof dx)) && p70.q.H(klVarBV.CC, new p51.k(d6Var6.B, d6Var6.D)))) {
                z26 = true;
            }
            if (!z14 && !z26) {
                klVarBV.CB = false;
            }
            boolean zB4 = B4();
            boolean zEquals = str.equals(this.BL);
            Set set = xm.B;
            d6 d6Var8 = klVarBV.D;
            boolean z27 = false;
            if (p70.q.H(klVarBV.B2, d6Var8 != null ? d6Var8.B : null) && p70.q.H(klVarBV.BG, str)) {
                z27 = true;
            }
            n0 n0Var = klVarBV.BH;
            if (p52.b2.BQ(xm.C, n0Var) && !z27) {
                n0Var = null;
            }
            kp kpVar2 = klVarBV.X;
            if (kpVar2 == kpVar && !z27) {
                kpVar2 = null;
            }
            if (!zB4 && z27) {
                z15 = klVarBV.Z >= 3;
            }
            if (!klVarBV.BN) {
                int i101 = klVarBV.CZ;
                if (i101 == 0 || klVarBV.BK) {
                    int i102 = klVarBV.D0;
                    if (i102 == 2 || i102 == 3) {
                        g2Var = new g2(p3Var, false, false, 12);
                    } else if (klVarBV.CJ && klVarBV.BM && !klVarBV.BK) {
                        g2Var = new g2(p3Var, false, false, 12);
                    } else if (klVarBV.BK || klVarBV.BM) {
                        g2Var = new g2(p3Var, klVarBV.BL, klVarBV.T, 2);
                    } else if (klVarBV.BJ) {
                        g2Var = new fq(p3Var, klVarBV.BL);
                    } else if (p3Var.B() && !z23 && z21) {
                        g2Var = new fr(p3Var, j8Var, klVarBV.CT);
                    } else if (!p3Var.J || z25) {
                        g2Var = new fw(p3Var);
                    } else if (z23) {
                        g2Var = new g3(p3Var);
                    } else if (p3Var.B3 != null) {
                        g2Var = new fv(p3Var);
                    } else {
                        int i103 = klVarBV.CX;
                        if ((i103 == 1 || i103 == 2) && z20) {
                            g2Var = new fs(p3Var);
                        } else if (i103 == 1 || i103 == 2) {
                            if (klVarBV.CQ && klVarBV.D0 != 4) {
                                g2Var = new g0(p3Var, true);
                            } else if (z21) {
                                g2Var = new g0(p3Var, false);
                            }
                        } else if (i103 == 4 && !klVarBV.CD) {
                            g2Var = new fs(p3Var);
                        } else if (d6Var8 == null) {
                            g2Var = new fv(p3Var);
                        } else if (d6Var8.J) {
                            g2Var = new g1(p3Var, n0.K0, null, null, false, false, false);
                        } else if (n0Var != null) {
                            if ((!xm.L.contains(n0Var) || klVarBV.D(d6Var8)) && !(n0Var == n0.CJ && d6Var8.C())) {
                                d6Var5 = d6Var8;
                                if (z20) {
                                    d6Var5 = null;
                                }
                            } else {
                                d6Var5 = null;
                            }
                            k6 k6Var3 = klVarBV.BT;
                            boolean z28 = klVarBV.BX;
                            boolean zD = klVarBV.D(d6Var8);
                            boolean z29 = false;
                            if (zD && !z20) {
                                z29 = true;
                            }
                            g2Var = new g1(p3Var, n0Var, d6Var5, k6Var3, z15, z28, z29);
                        } else {
                            if (z20) {
                                kpVar2 = kp.CK;
                            }
                            if (z14) {
                                z16 = true;
                            } else {
                                z16 = false;
                                if (z) {
                                    f2 f2Var = d6Var8.F;
                                    if ((f2Var instanceof dx) || (z24 && (f2Var instanceof dw))) {
                                        z16 = true;
                                    }
                                }
                            }
                            boolean z30 = false;
                            if ((z14 || z) && klVarBV.CB) {
                                z30 = true;
                            }
                            k6 k6Var4 = klVarBV.BT;
                            boolean zBT = BT(p3Var, d6Var8);
                            boolean z31 = klVarBV.C9;
                            Boolean bool = klVarBV.N;
                            if (d6Var8.C() && klVarBV.BT == null && (cxVar2 = klVarBV.BW) != null && cxVar2.F()) {
                                z17 = klVarBV.C2 ? false : true;
                            }
                            if (z27) {
                                z18 = klVarBV.Z == 1;
                            }
                            boolean z32 = p3Var.B7;
                            b19.f fVar2 = p3Var.T;
                            if (fVar2 != null) {
                                z19 = fVar2.CG;
                            }
                            g2Var = new fx(p3Var, d6Var8, kpVar2, z16, z14, z30, k6Var4, z15, zBT, z31, z17, bool, z18, z32, z19, zEquals);
                        }
                    }
                } else {
                    g2Var = new ft(p3Var, i101 == 1, klVarBV.CT);
                }
            }
        }
        this.B3.setValue(g2Var);
        v8 v8Var = null;
        if (p3Var != null) {
            if (!z21) {
                p3Var = null;
            }
            if (p3Var != null) {
                String str2 = p3Var.G;
                b19.f fVar3 = p3Var.T;
                boolean z33 = p3Var.B5;
                kl klVarBV2 = BV(p3Var);
                boolean z34 = false;
                if (!z33) {
                    if ((vcVar != null ? vcVar.D : null) != null && D1(p3Var, klVarBV2)) {
                        z34 = true;
                    }
                }
                boolean z35 = false;
                if (!z33) {
                    if (((vcVar != null ? vcVar.D : null) != null && D0(p3Var, klVarBV2)) || z34) {
                        z35 = true;
                    }
                }
                xn xnVar = this.T;
                boolean z36 = false;
                if (((Boolean) xnVar.invoke()).booleanValue() && BB() && z35 && !klVarBV2.C() && (k6Var = klVarBV2.BT) != null && k6Var.B42() && !k6Var.G) {
                    z36 = true;
                }
                boolean z37 = false;
                if (z35 && ((Boolean) xnVar.invoke()).booleanValue() && !klVarBV2.C() && (d6Var2 = klVarBV2.D) != null && d6Var2.C() && (z36 || ((d6Var3 = klVarBV2.D) != null && p70.q.H(klVarBV2.B2, d6Var3.B) && p70.q.H(klVarBV2.BG, str2) && ((klVarBV2.X == kpVar || p52.b2.BQ(xm.C, klVarBV2.BH)) && (d6Var4 = klVarBV2.D) != null && (!BT(p3Var, d6Var4)))))) {
                    z37 = true;
                }
                boolean z38 = false;
                if (z36 && !z37) {
                    z38 = true;
                }
                if (z37 || z38) {
                    z8 = false;
                } else if ((vcVar != null ? vcVar.D : null) == null || !((Boolean) this.L.invoke()).booleanValue() || klVarBV2.CF || !((klVarBV2.J || klVarBV2.H) && !klVarBV2.C() && BB() && klVarBV2.CX == 3 && !p3Var.B())) {
                    z8 = false;
                } else {
                    Set set2 = xm.B;
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (g65.j.J(p79.x.DH(lowerCase, "."), "claude.app") || p3Var.B3 != null || z34) {
                        z8 = false;
                    } else {
                        d6 d6Var9 = klVarBV2.D;
                        z8 = true;
                        if (d6Var9 != null && d6Var9.J) {
                            z8 = false;
                        }
                    }
                }
                String str3 = p3Var.B;
                String str4 = p3Var.F;
                String str5 = p3Var.L;
                boolean z39 = p3Var.H;
                boolean z40 = p3Var.P;
                k6 k6Var5 = klVarBV2.BT;
                j7 j7Var = this.N;
                if (k6Var5 != null) {
                    z10 = k6Var5.K;
                } else {
                    z10 = false;
                    if (j7Var != null && ((Boolean) j7Var.F.invoke()).booleanValue()) {
                        z10 = true;
                    }
                }
                boolean z41 = false;
                if (z35 && !z37) {
                    if (!z38) {
                        z41 = true;
                    } else if ((j7Var != null ? j7Var.F() : null) != null) {
                        z41 = true;
                    }
                }
                boolean z42 = klVarBV2.F;
                boolean z43 = false;
                if (z38) {
                    Boolean bool2 = null;
                    if (j7Var != null && (j3Var = j7Var.H) != null) {
                        bool2 = (Boolean) j3Var.V.get();
                    }
                    if (bool2 != null) {
                        if (z && (this.BQ || klVarBV2.L)) {
                            z43 = true;
                        }
                    }
                } else if (z) {
                    z43 = true;
                }
                boolean z44 = p3Var.R;
                int i104 = p3Var.BF;
                String str6 = p3Var.Z;
                String str7 = p3Var.B0;
                Integer num = p3Var.B1;
                boolean z45 = klVarBV2.P != null;
                boolean zC = klVarBV2.C();
                boolean z46 = false;
                if (klVarBV2.C() && BL(klVarBV2)) {
                    z46 = true;
                }
                boolean z47 = false;
                if (z34 && !z37 && !z38) {
                    z47 = true;
                }
                d6 d6Var10 = klVarBV2.Q;
                String str8 = d6Var10 != null ? d6Var10.C : null;
                if (!z34) {
                    str8 = null;
                }
                d6 d6Var11 = klVarBV2.R;
                String str9 = d6Var11 != null ? d6Var11.C : null;
                if (z34 && fVar3 != null && fVar3.CF && !z37 && !z38 && d6Var10 != null && d6Var10.C() && ((cxVar = klVarBV2.BW) == null || !cxVar.F())) {
                    g4 g4VarB3 = B2();
                    fx fxVar = g4VarB3 instanceof fx ? (fx) g4VarB3 : null;
                    if (fxVar != null && fxVar.K6) {
                        z11 = fxVar.K0 == null;
                    }
                }
                boolean z48 = false;
                if (z35 && fVar3 != null && fVar3.CF && BB()) {
                    if ((j7Var != null ? j7Var.F() : null) != null && klVarBV2.C()) {
                        g4 g4VarB4 = B2();
                        fx fxVar2 = g4VarB4 instanceof fx ? (fx) g4VarB4 : null;
                        if (fxVar2 != null && fxVar2.K6 && fxVar2.K0 == null) {
                            if (p3Var.H == (fxVar2.JZ.C != null)) {
                                z48 = true;
                            }
                        }
                    }
                }
                g4 g4VarB5 = B2();
                fx fxVar3 = g4VarB5 instanceof fx ? (fx) g4VarB5 : null;
                String str10 = null;
                if (fxVar3 != null && (d6Var = fxVar3.JZ) != null) {
                    str10 = d6Var.C;
                }
                boolean z49 = p3Var.W;
                if (((Boolean) xnVar.invoke()).booleanValue() && (g4VarB2 = B2()) != null) {
                    d6 d6VarF = xm.F(g4VarB2);
                    z12 = d6VarF != null ? p70.q.H(hbVar != null ? Boolean.valueOf(hbVar.M(d6VarF)) : null, Boolean.TRUE) : false;
                }
                boolean z50 = false;
                if (z8 && klVarBV2.H && ((Boolean) xnVar.invoke()).booleanValue() && ((Boolean) this.B2.invoke()).booleanValue()) {
                    z50 = true;
                }
                k6 k6Var6 = klVarBV2.BT;
                String str11 = k6Var6 != null ? k6Var6.B : null;
                String str12 = k6Var6 != null ? k6Var6.F : null;
                rh rhVar = klVarBV2.B3;
                qg qgVar = null;
                if (rhVar != null) {
                    if (!klVarBV2.B()) {
                        rhVar = null;
                    }
                    if (rhVar != null) {
                        qgVar = new qg(rhVar, klVarBV2.B4, !B4());
                    }
                }
                Boolean bool3 = klVarBV2.M;
                Boolean bool4 = klVarBV2.N;
                if (klVarBV2.BV) {
                    z13 = true;
                } else {
                    k6 k6Var7 = klVarBV2.BT;
                    z13 = false;
                    if (k6Var7 != null && k6Var7.H && !k6Var7.G) {
                        z13 = true;
                    }
                }
                h3 h3Var = new h3(klVarBV2.B7, klVarBV2.B8 >= 3, klVarBV2.B9);
                if (!klVarBV2.B6) {
                    h3Var = null;
                }
                String str13 = p3Var.B3;
                boolean z51 = p3Var.B5;
                String strBW = BW(p3Var, klVarBV2);
                if (!z35 || z34) {
                    strBW = null;
                }
                v8Var = new v8(str3, str2, str4, str5, z39, z40, z41, z42, z20, z10, z43, z44, i104, str6, str7, num, z45, z8, zC, z47, str8, str9, z11, z48, str10, z49, z12, z50, z37, str11, str12, qgVar, z38, z13, bool3, h3Var, str13, bool4, z51, strBW, p3Var.BC, z46, p3Var.BD, p3Var.B9, p3Var.BB);
            }
        }
        this.B6.setValue(v8Var);
    }

    public final void C9(kl klVar) {
        String str;
        f19.hl hlVar;
        kj kjVar = klVar.CW;
        if (kjVar == null || (str = kjVar.D) == null || (hlVar = this.H) == null) {
            return;
        }
        hlVar.N(str);
    }

    public final void CB(wh whVar) {
        this.BF.setValue(null);
        t3 t3VarBR = BR(whVar.C());
        t3 t3VarB38 = t3VarBR != null ? t3.B38(t3VarBR, null, 28671) : new t3(whVar.C().B, whVar.C().G, whVar.C().H, false, false, false, false, whVar.C, false, false, false, null, false, 28416);
        List listBC = BC();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBC) {
            if (((t3) obj) != t3VarBR) {
                arrayList.add(obj);
            }
        }
        CN(p52.b2.D0(arrayList, t3VarB38));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v11, types: [i97.r3] */
    /* JADX WARN: Type inference failed for: r3v12, types: [i97.r3] */
    /* JADX WARN: Type inference failed for: r3v16, types: [i97.r3] */
    /* JADX WARN: Type inference failed for: r3v17, types: [i97.qr] */
    /* JADX WARN: Type inference failed for: r3v18 */
    public final Object CC(sm smVar, p3 p3Var, kl klVar, String str, String str2, i49.n nVar, boolean z, boolean z8, boolean z10, boolean z11, boolean z12, d6 d6Var, xg xgVar) {
        p70.b2 b2Var;
        p70.b2 b2Var2;
        boolean z13;
        boolean z14;
        ?? qrVar;
        ln lnVar;
        j7 j7Var;
        j3 j3Var;
        ln lmVar;
        kl klVar2 = klVar;
        p3 p3Var2 = p3Var;
        Object objZ = xgVar.CM;
        p51.j.F(objZ);
        boolean z15 = xgVar.CP;
        h9.cj cjVar = this.B9;
        byte b = 11;
        if (z15) {
            z = xgVar.CL;
            b2Var2 = xgVar.CK;
            b2Var = xgVar.CJ;
            klVar2 = xgVar.CH;
            p3Var2 = xgVar.CG;
            smVar = xgVar.CF;
        } else {
            cjVar.setValue(p3Var2.B);
            d6 d6Var2 = klVar2.P;
            h24.ch chVar = null;
            if (d6Var2 != null) {
                if (!z11 || klVar2.CW != null) {
                    d6Var2 = null;
                }
                if (d6Var2 != null) {
                    chVar = new h24.ch(d6Var2.B, new fm(p3Var2, klVar2, (byte) 6));
                }
            }
            b2Var = new p70.b2();
            b2Var2 = new p70.b2();
            boolean z16 = klVar2.F;
            String str3 = klVar2.BF;
            if (klVar2.CW != null) {
                z13 = z10;
            }
            if (D7()) {
                z14 = p3Var2.N ? false : true;
            }
            String str4 = d6Var != null ? d6Var.B : null;
            boolean zBL = BL(klVar2);
            d37.bd bdVar = new d37.bd(b2Var2, (byte) 9);
            i79.b4 b4Var = new i79.b4(b2Var, this, klVar2, b);
            x4 x4Var = new x4(this, p3Var2, klVar2);
            xgVar.CF = smVar;
            xgVar.CG = p3Var2;
            xgVar.CH = klVar2;
            xgVar.CJ = b2Var;
            xgVar.CK = b2Var2;
            xgVar.CL = z;
            xgVar.CP = true;
            smVar.getClass();
            objZ = smVar.Z(this.C, p3Var, str, str2, z16, nVar, z13, z, z8, z14, bdVar, b4Var, x4Var, chVar, z12, str4, str3, zBL, new sf(smVar, xgVar));
            p59.b bVar = p59.b.CF;
            if (objZ == bVar) {
                return bVar;
            }
        }
        rs rsVar = (rs) objZ;
        if (rsVar == null) {
            o80.k.X();
            return null;
        }
        boolean z17 = rsVar instanceof rr;
        g12.z zVar = this.F;
        c70.mb mbVar = c70.mb.DONE;
        c70.mc mcVar = c70.mc.SAVE;
        byte b44 = 15;
        if (z17) {
            if (b2Var.CF) {
                S(mcVar, mbVar);
            }
            rr rrVar = (rr) rsVar;
            klVar2.C3 = rrVar;
            String str5 = p3Var2.B;
            ck ckVar = new ck(str5, qj.CH);
            if (!z) {
                ckVar = null;
            }
            CL(ckVar);
            if (rrVar.F || (b2Var2.CF && ((Boolean) this.T.invoke()).booleanValue())) {
                if (B6() == null) {
                    CL(new ck(str5, new qw(null)));
                }
                p90.b9.BF(zVar, null, 0, new w7((Object) new i79.b1(this, klVar2, rsVar, b44), (Object) this, (Object) str5, (Object) new i94.bv((byte) 10), (byte) 3), 3);
            }
            kj kjVar = klVar2.CW;
            if (kjVar != null) {
                C7(kjVar, rrVar.B, rrVar.D);
            }
        } else {
            byte b56 = 3;
            if (rsVar instanceof rp) {
                p90.b9.BF(zVar, null, 0, new w7((Object) this, (Object) rsVar, (Object) smVar, (Object) p3Var2, (byte) 5), 3);
            } else if (rsVar instanceof rm) {
                boolean z18 = b2Var.CF;
                byte b78 = 12;
                if (!z18 || (j7Var = this.N) == null || (j3Var = j7Var.H) == null || !((Boolean) j3Var.B.invoke()).booleanValue()) {
                    qrVar = ((rm) rsVar).B;
                } else {
                    qrVar = ((rm) rsVar).B;
                    p76.n nVar2 = sn.B;
                    if (qrVar instanceof qr) {
                        qrVar = (qr) qrVar;
                        rh rhVar = qrVar.CF;
                        int iOrdinal = rhVar.ordinal();
                        if (iOrdinal == 12 || iOrdinal == 13) {
                            lmVar = new lm(null);
                        } else if (iOrdinal != 15) {
                            lmVar = null;
                            if (iOrdinal == 18) {
                                lmVar = new lj(false, false);
                            }
                        } else {
                            lmVar = lk.CH;
                        }
                        if (lmVar != null) {
                            qrVar = new qr(rhVar, qrVar.CG, lmVar);
                        }
                    }
                }
                qr qrVar2 = qrVar instanceof qr ? (qr) qrVar : null;
                if (qrVar2 != null && (lnVar = qrVar2.CH) != null) {
                    S(mcVar, i93.c4.B3(lnVar));
                }
                ck ckVar2 = new ck(p3Var2.B, qrVar);
                CL(ckVar2);
                qr qrVar3 = qrVar instanceof qr ? (qr) qrVar : null;
                if ((qrVar3 != null ? qrVar3.CF : null) == rh.K4) {
                    p90.b9.BF(zVar, null, 0, new w7((Object) new fm(this, ckVar2, b56), (Object) this, (Object) p3Var2.B, (Object) new i79.bj(qrVar3, b78), (byte) 3), 3);
                }
            } else if (rsVar instanceof rn) {
                if (b2Var.CF) {
                    S(mcVar, mbVar);
                }
                this.C5.remove(p3Var2.G);
                CL(null);
                klVar2.CS = true;
                klVar2.P = null;
                kj kjVar2 = klVar2.CW;
                if (kjVar2 != null) {
                    p79.v vVar = dv.C;
                    rn rnVar = (rn) rsVar;
                    String str6 = rnVar.B;
                    if (!vVar.H(str6)) {
                        kjVar2 = null;
                    }
                    if (kjVar2 != null) {
                        kjVar2.D = str6;
                        f19.hl hlVar = this.H;
                        if (hlVar != null) {
                            kjVar2.C = hlVar.F(str6, kjVar2.C);
                        }
                        C7(kjVar2, str6, rnVar.C);
                    }
                }
            } else if (rsVar instanceof rq) {
                klVar2.C5 = (rq) rsVar;
                CL(null);
            } else {
                klVar2.C4 = (rl) rsVar;
                CL(null);
                kj kjVar3 = klVar2.CW;
                if (kjVar3 != null) {
                    if (!L()) {
                        kjVar3 = null;
                    }
                    if (kjVar3 != null) {
                        kjVar3.G = p90.b9.M(zVar, null, 0, new l1(this, kjVar3, b), 3);
                    }
                }
            }
        }
        cjVar.setValue(null);
        return p51.b2.B;
    }

    public final r3 CD(String str) {
        r3 r3Var;
        kl klVar;
        ck ckVarB6 = B6();
        if (ckVarB6 == null) {
            return null;
        }
        if (!p70.q.H(ckVarB6.B, str)) {
            ckVarB6 = null;
        }
        if (ckVarB6 == null || (r3Var = ckVarB6.C) == null) {
            return null;
        }
        if (!sn.B(r3Var) || ((klVar = (kl) this.BV.get(str)) != null && klVar.CR)) {
            return r3Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    public final void CF(boolean z) {
        boolean z8;
        for (kl klVar : this.BV.values()) {
            p90.cx cxVar = klVar.V;
            if (cxVar != null) {
                cxVar.J(null);
            }
            if (klVar.G) {
                z8 = true;
            } else {
                z8 = false;
                if (klVar.CX == 3 && !klVar.F) {
                    z8 = true;
                }
            }
            klVar.G = z8;
            klVar.CX = 1;
            if (p52.b2.BQ(xm.K, klVar.BH)) {
                klVar.BH = null;
            }
            klVar.C0 = null;
            int i = klVar.D0;
            if (i == 1 || i == 2) {
                klVar.D0 = 4;
            }
            klVar.CQ = false;
            p90.cx cxVar2 = klVar.BW;
            if (cxVar2 != null) {
                cxVar2.J(null);
            }
            klVar.BW = null;
            klVar.BT = null;
            klVar.BD = false;
        }
        wh whVarBF = BF();
        if (whVarBF != null) {
            if (!z || !((Boolean) this.T.invoke()).booleanValue() || whVarBF.H.N() <= 0) {
                whVarBF = null;
            }
            if (whVarBF != null) {
                this.BF.setValue(null);
            }
        }
        if (!this.BS.B()) {
            this.BX = true;
            return;
        }
        p3 p3Var = this.BT;
        if (p3Var == null) {
            return;
        }
        if (p3Var.C == p2.CF) {
            C4(p3Var, BV(p3Var));
        }
        C8();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        if (r4 != r7) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009a, code lost:
    
        if (r4 != r7) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00be, code lost:
    
        if (r4 == r7) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v4, types: [i97.fc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object CH(i97.rl r10, i97.kl r11, i49.n r12, p69.b r13, d38.gt r14) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i97.xl.CH(i97.rl, i97.kl, i49.n, p69.b, d38.gt):java.lang.Object");
    }

    public final void CJ(g6 g6Var) {
        this.BJ.setValue(g6Var);
    }

    public final void CK(cj cjVar) {
        this.BD.setValue(cjVar);
    }

    public final void CL(ck ckVar) {
        this.B8.setValue(ckVar);
    }

    public final void CM(d2 d2Var) {
        this.BK.setValue(d2Var);
    }

    public final void CN(ArrayList arrayList) {
        this.BH.setValue(arrayList);
    }

    public final void CP(kl klVar, boolean z) {
        h24.ch chVar = klVar.C7;
        if (chVar != null) {
            if (klVar.BK) {
                chVar = null;
            }
            if (chVar != null) {
                d3 d3VarC = sn.C(klVar.BS);
                if (d3VarC != null || z) {
                    klVar.C7 = null;
                    p90.b9.BF(this.F, null, 0, new h34.kn(chVar, d3VarC, this, klVar, (byte) 18), 3);
                }
            }
        }
    }

    public final void CQ(p3 p3Var, kl klVar) {
        d3 d3VarC;
        String str;
        d3 d3VarC2;
        d3 d3VarC3;
        d3 d3VarC4;
        p80.j jVar;
        rl rlVar = klVar.C4;
        g12.z zVar = this.F;
        d3 d3Var = d3.CF;
        byte b = 5;
        if (rlVar != null) {
            if (klVar.BK) {
                rlVar = null;
            }
            if (rlVar != null && ((d3VarC4 = sn.C(klVar.BS)) != null || klVar.BN)) {
                klVar.C4 = null;
                fm fmVar = new fm(this, rlVar, (byte) 4);
                if (rlVar.J) {
                    if (d3VarC4 == d3Var && D7() && !B9() && (jVar = (p80.j) fmVar.invoke()) != null && p80.j.B0(jVar.CF)) {
                        M(new wh(new wd(rlVar), klVar.CN, B4(), B9()), fmVar);
                    } else {
                        klVar.C6 = !klVar.BL;
                    }
                } else if (d3VarC4 == d3Var && ((Boolean) this.D.invoke()).booleanValue() && ((Boolean) this.L.invoke()).booleanValue()) {
                    p90.b9.BF(zVar, null, 0, new l3(this, rlVar, klVar, b), 3);
                }
            }
        }
        rq rqVar = klVar.C5;
        if (rqVar != null) {
            if (klVar.BK) {
                rqVar = null;
            }
            if (rqVar != null && ((d3VarC3 = sn.C(klVar.BS)) != null || klVar.BN)) {
                klVar.C5 = null;
                if (d3VarC3 == d3Var && D7()) {
                    M(new wh(new wc(rqVar), klVar.CN, B4(), B9()), new fm(this, rqVar, b));
                } else {
                    p2 p2Var = klVar.BS;
                    if (p2Var == p2.CG || p2Var == p2.CH) {
                        klVar.C6 = !klVar.BL;
                    }
                }
            }
        }
        kj kjVar = klVar.CW;
        if (kjVar != null && (str = kjVar.D) != null) {
            if (klVar.BK) {
                str = null;
            }
            if (str != null && (d3VarC2 = sn.C(klVar.BS)) != null) {
                int iOrdinal = d3VarC2.ordinal();
                if (iOrdinal == 0) {
                    CR(klVar, str);
                } else if (iOrdinal == 1) {
                    C9(klVar);
                }
            }
        }
        rr rrVar = klVar.C3;
        if (rrVar != null) {
            if (klVar.BK) {
                rrVar = null;
            }
            if (rrVar == null || (d3VarC = sn.C(klVar.BS)) == null) {
                return;
            }
            int iOrdinal2 = d3VarC.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 == 1) {
                    CZ(p3Var, klVar, rrVar);
                }
            } else {
                klVar.C3 = null;
                klVar.CR = true;
                this.C5.remove(p3Var.G);
                p90.b9.BF(zVar, null, 0, new l1(this, rrVar, (byte) 12), 3);
                CR(klVar, rrVar.B);
            }
        }
    }

    public final void CR(kl klVar, String str) {
        kj kjVar = klVar.CW;
        if (kjVar != null) {
            klVar.CW = null;
            f19.hl hlVar = this.H;
            if (hlVar == null) {
                return;
            }
            p90.b9.BF(this.F, null, 0, new d37.cb(kjVar, this, hlVar, str, klVar), 3);
        }
    }

    public final Object CS(tv tvVar, p3 p3Var, kl klVar, d6 d6Var, f19.hl hlVar, i82.z zVar) {
        p51.j.F(zVar.CG);
        boolean z = zVar.CH;
        zn znVar = this.BS;
        tt ttVar = tt.CH;
        if (z) {
            klVar = (kl) zVar.CK;
            tvVar = (ts) zVar.CJ;
        } else {
            tq tqVar = tq.CH;
            c cVar = this.K;
            if (cVar != null) {
                Set set = xm.B;
                int i = 2;
                if (!p70.q.H(tvVar, ttVar)) {
                    i = 7;
                    if (!(tvVar instanceof tr)) {
                        i = 5;
                        if (!p70.q.H(tvVar, tqVar)) {
                            i = 6;
                            if (!(tvVar instanceof ts)) {
                                o80.k.X();
                                return null;
                            }
                        }
                    }
                }
                cVar.C(i, false);
            }
            if (p70.q.H(tvVar, ttVar)) {
                if (!p70.q.H(this.BL, p3Var.G)) {
                    this.BL = null;
                }
                klVar.BM = true;
            } else if (tvVar instanceof tr) {
                klVar.D0 = 4;
                if (((tr) tvVar).CF && znVar.B()) {
                    klVar.CX = 1;
                    C4(p3Var, klVar);
                }
            } else if (p70.q.H(tvVar, tqVar)) {
                klVar.D0 = 4;
            } else {
                if (!(tvVar instanceof ts)) {
                    o80.k.X();
                    return null;
                }
                ts tsVar = (ts) tvVar;
                zVar.CJ = tsVar;
                zVar.CK = klVar;
                zVar.CH = true;
                Object objF = F(tsVar, p3Var, klVar, d6Var, hlVar, new e32.mx(this, zVar, (byte) 9));
                p59.b bVar = p59.b.CF;
                if (objF == bVar) {
                    return bVar;
                }
            }
        }
        if (p70.q.H(tvVar, ttVar) || (tvVar instanceof ts)) {
            klVar.CJ = true;
        }
        if (p70.q.H(tvVar, ttVar)) {
            znVar.F();
        } else {
            znVar.H();
        }
        return p51.b2.B;
    }

    public final void CT(kl klVar, boolean z) {
        klVar.T = z;
        this.BB.setValue(Boolean.valueOf(z));
        C8();
    }

    public final Serializable CW(p3 p3Var, x8 x8Var) {
        List<d6> list;
        Object objG = x8Var.CG;
        p51.j.F(objG);
        if (!x8Var.CJ) {
            i79.bm bmVar = new i79.bm(this, p3Var, (byte) 19);
            x8Var.CJ = true;
            objG = sq.G(bmVar, x8Var);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        zf zfVar = objG instanceof zf ? (zf) objG : null;
        if (zfVar == null || (list = zfVar.CF) == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (d6 d6Var : list) {
            String str = d6Var.B;
            f2 f2Var = d6Var.F;
            f1 f1Var = f2Var instanceof f1 ? (f1) f2Var : null;
            String str2 = null;
            if (f1Var != null) {
                str2 = f1Var.CF;
            }
            linkedHashSet.add(new p51.k(str, str2));
        }
        return linkedHashSet;
    }

    public final boolean CX(g4 g4Var) {
        g4 g4VarB2 = B2();
        return g4VarB2 != null && g4VarB2.K().B.equals(g4Var.K().B) && g4VarB2.K().L.equals(g4Var.K().L) && g4VarB2.K().G.equals(g4Var.K().G);
    }

    public final void CZ(p3 p3Var, kl klVar, rr rrVar) {
        r3 r3Var;
        klVar.C3 = null;
        ck ckVarB6 = B6();
        if (ckVarB6 != null && (r3Var = ckVarB6.C) != null && sn.B(r3Var)) {
            CL(null);
        }
        this.BZ.add(rrVar.B);
        p90.b9.BF(this.F, null, 0, new l3((Object) this, (Object) rrVar, (Object) p3Var, (byte) 6), 3);
    }

    public final boolean D0(p3 p3Var, kl klVar) {
        if (!((Boolean) this.L.invoke()).booleanValue() || !klVar.F(p3Var) || klVar.H || this.C0.contains(p3Var.F)) {
            return false;
        }
        return (klVar.J && BB() && !klVar.C()) ? false : true;
    }

    public final boolean D1(p3 p3Var, kl klVar) {
        return D7() && BB() && klVar.Q != null && klVar.F(p3Var) && !this.C0.contains(p3Var.F);
    }

    public final void D2(p3 p3Var, kl klVar) {
        p90.cx cxVar;
        int i = klVar.D0;
        if (i == 1 || i == 2) {
            int i24 = klVar.CX;
            if (i24 == 1 || i24 == 2) {
                if (!xm.B(p3Var) || ((cxVar = this.BW) != null && cxVar.F())) {
                    klVar.D0 = 4;
                    return;
                }
                return;
            }
            d6 d6Var = klVar.D;
            f19.hl hlVar = this.H;
            if (hlVar == null || d6Var == null) {
                klVar.D0 = 4;
                return;
            }
            tw twVarZ = Z(p3Var, klVar, d6Var, hlVar, false);
            if (twVarZ.B() && twVarZ.Q) {
                klVar.D0 = 3;
                klVar.BK = true;
                p90.b9.BF(this.F, null, 0, new e81.dm(hlVar, p3Var, this, klVar, d6Var), 3);
            } else if (twVarZ.B()) {
                klVar.D0 = 2;
            } else {
                klVar.D0 = 4;
            }
        }
    }

    public final void D3(String str, h34.gf gfVar) {
        f19.hl hlVar;
        cj cjVar = (cj) this.BD.getValue();
        if (cjVar != null) {
            if (!cjVar.B.equals(str)) {
                cjVar = null;
            }
            if (cjVar == null || (hlVar = this.H) == null) {
                return;
            }
            CK(null);
            p90.b9.BF(this.F, null, 0, new h34.kn(hlVar, gfVar, this, cjVar, str, (byte) 20), 3);
        }
    }

    public final wh D4(ArrayList arrayList) {
        wh whVarBF = BF();
        if (whVarBF == null || !p52.b2.BQ(arrayList, whVarBF.C)) {
            return null;
        }
        return whVarBF;
    }

    public final void D5(wh whVar, i49.n nVar) {
        h9.cj cjVar = whVar.G;
        vc vcVar = this.G;
        if (vcVar != null) {
            sm smVar = vcVar.D;
            if (BF() == whVar) {
                wg wgVarD = whVar.D();
                wg wgVar = wg.CG;
                if (wgVarD != wgVar) {
                    wf wfVar = whVar.B;
                    boolean z = wfVar instanceof wd;
                    g12.z zVar = this.F;
                    if (z) {
                        rl rlVar = ((wd) wfVar).B;
                        cjVar.setValue(wgVar);
                        p90.b9.BF(zVar, null, 0, new d39.b4(this, rlVar, whVar, nVar, smVar, (byte) 25), 3);
                    } else {
                        rq rqVar = ((wc) wfVar).B;
                        S(c70.mc.UPDATE, ((Boolean) whVar.J.getValue()).booleanValue() ? c70.mb.TRY_AGAIN : c70.mb.ASKED);
                        cjVar.setValue(wgVar);
                        whVar.K.setValue(null);
                        p90.b9.BF(zVar, null, 0, new d39.b4(smVar, rqVar, nVar, whVar, ((Boolean) this.T.invoke()).booleanValue() ? p90.b9.BF(zVar, null, 0, new l3(whVar, this), 3) : null, this, (byte) 26), 3);
                    }
                }
            }
        }
    }

    public final void D6(wh whVar) {
        S(c70.mc.UPDATE, c70.mb.LOST_IT);
        wf wfVar = whVar.B;
        wc wcVar = wfVar instanceof wc ? (wc) wfVar : null;
        kf kfVar = null;
        if (wcVar != null) {
            rq rqVar = wcVar.B;
            kfVar = new kf(rqVar.B, rqVar.D.G, null);
        }
        if (!((Boolean) this.T.invoke()).booleanValue()) {
            kfVar = null;
        }
        this.V.invoke(kfVar);
    }

    public final boolean D7() {
        return ((Boolean) this.D.invoke()).booleanValue() && ((Boolean) this.L.invoke()).booleanValue() && ((Boolean) this.P.invoke()).booleanValue();
    }

    public final Object D8(p3 p3Var, x8 x8Var) {
        Object objG = x8Var.CG;
        p51.j.F(objG);
        if (!x8Var.CJ) {
            if (!this.BS.B()) {
                return null;
            }
            String str = p3Var.B;
            x8Var.CJ = true;
            dt dtVar = this.B;
            objG = dtVar.G(this.C, str, new i79.b(dtVar, x8Var, (byte) 12));
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        mv mvVar = objG instanceof mv ? (mv) objG : null;
        if (mvVar != null) {
            return mvVar.CF;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r3 != r5) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r3 == r5) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D9(i97.kj r7, i97.vh r8) {
        /*
            r6 = this;
            java.lang.Object r3 = r8.CG
            p51.j.F(r3)
            byte r0 = r8.CH
            p59.b r5 = p59.b.CF
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L16
            java.lang.Object r4 = r8.CK
            java.util.Set r4 = (java.util.Set) r4
            java.util.Set r4 = (java.util.Set) r4
            goto L45
        L16:
            java.lang.Object r7 = r8.CJ
            i97.kj r7 = (i97.kj) r7
            goto L2a
        L1b:
            p90.bf r0 = r7.G
            r4 = 0
            if (r0 == 0) goto L2d
            r8.CJ = r7
            r8.CH = r2
            java.lang.Object r3 = r0.V(r8)
            if (r3 == r5) goto L44
        L2a:
            r4 = r3
            java.util.Set r4 = (java.util.Set) r4
        L2d:
            i97.p3 r3 = r7.B
            r8.CJ = r1
            r0 = r4
            java.util.Set r0 = (java.util.Set) r0
            r8.CK = r0
            r2 = 2
            r8.CH = r2
            i97.x8 r0 = new i97.x8
            r0.<init>(r6, r8, r2)
            java.io.Serializable r3 = r6.CW(r3, r0)
            if (r3 != r5) goto L45
        L44:
            return r5
        L45:
            java.util.Set r3 = (java.util.Set) r3
            if (r4 == 0) goto L55
            if (r3 == 0) goto L55
            boolean r0 = r4.equals(r3)
            if (r0 != 0) goto L54
            i97.f5 r0 = i97.f5.CH
            return r0
        L54:
            return r1
        L55:
            i97.f9 r0 = new i97.f9
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i97.xl.D9(i97.kj, i97.vh):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e A[PHI: r12
      0x008e: PHI (r12v4 i97.kl) = (r12v1 i97.kl), (r12v2 i97.kl), (r12v2 i97.kl), (r12v5 i97.kl) binds: [B:30:0x008c, B:37:0x00b2, B:39:0x00ba, B:51:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f5  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00df, code lost:
    
        if (r1 == r7) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(i97.ts r10, i97.p3 r11, i97.kl r12, i97.d6 r13, f19.hl r14, e32.mx r15) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i97.xl.F(i97.ts, i97.p3, i97.kl, i97.d6, f19.hl, e32.mx):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    public final void G(g4 g4Var, h34.gf gfVar, i49.n nVar) {
        d6 d6VarF;
        boolean z;
        boolean z8;
        hb hbVar;
        p3 p3Var = this.BT;
        if (p3Var != null) {
            if (!CX(g4Var)) {
                p3Var = null;
            }
            if (p3Var != null) {
                kl klVarBV = BV(p3Var);
                g4 g4VarB2 = B2();
                if (g4VarB2 == null || (d6VarF = xm.F(g4VarB2)) == null) {
                    return;
                }
                String str = d6VarF.B;
                d6 d6VarF2 = xm.F(g4Var);
                if (!p70.q.H(str, d6VarF2 != null ? d6VarF2.B : null)) {
                    d6VarF = null;
                }
                if (d6VarF != null) {
                    p90.cx cxVar = this.BW;
                    if ((cxVar == null || !cxVar.F()) && !klVarBV.BK) {
                        T(klVarBV);
                        c cVar = this.K;
                        if (cVar != null) {
                            cVar.B(2, gfVar != null ? 3 : 2);
                        }
                        if (gfVar == null && (hbVar = this.M) != null) {
                            z = hbVar.L(d6VarF, nVar);
                        }
                        if (z && ((Boolean) this.T.invoke()).booleanValue()) {
                            z8 = klVarBV.D(d6VarF);
                        }
                        boolean z10 = true;
                        if (!klVarBV.C1 && !z8) {
                            z10 = false;
                        }
                        klVarBV.C1 = z10;
                        klVarBV.C0 = null;
                        if (z) {
                            S(c70.mc.FILL, (!p70.q.H(klVarBV.B2, d6VarF.B) || klVarBV.Z <= 0) ? c70.mb.ASKED : c70.mb.TRY_AGAIN);
                        }
                        klVarBV.BH = null;
                        klVarBV.X = null;
                        p90.cx cxVar2 = klVarBV.BW;
                        if (cxVar2 != null) {
                            cxVar2.J(null);
                        }
                        klVarBV.BW = null;
                        klVarBV.BD = false;
                        klVarBV.CV = gfVar;
                        CK(null);
                        C1(p3Var, klVarBV, new jk((byte) 8), new x7(gfVar, this, d6VarF, nVar, klVarBV, z8, z, p3Var));
                    }
                }
            }
        }
    }

    public final void H(g4 g4Var, fx fxVar, i49.n nVar) {
        f19.hl hlVar;
        d6 d6Var = fxVar.JZ;
        f2 f2Var = d6Var.F;
        f1 f1Var = f2Var instanceof f1 ? (f1) f2Var : null;
        if (f1Var == null || (hlVar = this.H) == null) {
            return;
        }
        if (!fxVar.K1) {
            hlVar = null;
        }
        if (hlVar != null) {
            G(g4Var, new h34.gf(d6Var.B, f1Var, hlVar.L(), (byte) 13), nVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object J(String str, t7 t7Var, x8 x8Var) {
        fc fcVar;
        dp dpVar;
        Object objW = x8Var.CG;
        p51.j.F(objW);
        int i = 0;
        Object[] objArr = 0;
        if (x8Var.CJ) {
            fcVar = (fc) objW;
            if (!p70.q.H(fcVar, f3.CH)) {
                if (fcVar != null) {
                    dpVar = new dp(fcVar, false, (xj) null, 14);
                    if (dpVar.B() != fd.CF || dpVar.B() == fd.CG) {
                        dpVar = null;
                    }
                } else {
                    dpVar = null;
                }
                return new qp(dpVar);
            }
        } else if (!t7Var.F) {
            String str2 = t7Var.G;
            f19.hl hlVar = this.H;
            if (hlVar == null || str2 == null) {
                return qk.CH;
            }
            dx dxVar = new dx(str2);
            dd ddVarL = hlVar.L();
            byte b = 1;
            vl vlVar = new vl(0, this, null, "", "a6720de27f5c", i, b);
            x8Var.CJ = true;
            objW = hlVar.W(str, dxVar, ddVarL, new d37.db((byte) 26), vlVar, new f81.n((byte) 23, b, objArr == true ? 1 : 0), new e37.c4(hlVar, x8Var, (byte) 3));
            p59.b bVar = p59.b.CF;
            if (objW == bVar) {
                return bVar;
            }
            fcVar = (fc) objW;
            if (!p70.q.H(fcVar, f3.CH)) {
                if (fcVar != null) {
                    dpVar = new dp(fcVar, false, (xj) null, 14);
                    if (dpVar.B() != fd.CF) {
                        dpVar = null;
                    } else {
                        dpVar = null;
                    }
                } else {
                    dpVar = null;
                }
                return new qp(dpVar);
            }
        }
        return null;
    }

    public final dp K(ArrayList arrayList) {
        cj cjVar = (cj) this.BD.getValue();
        if (cjVar == null) {
            return null;
        }
        if (!p52.b2.BQ(arrayList, cjVar.D)) {
            cjVar = null;
        }
        if (cjVar != null) {
            return cjVar.C;
        }
        return null;
    }

    public final boolean L() {
        return ((Boolean) this.D.invoke()).booleanValue() && ((Boolean) this.J.invoke()).booleanValue();
    }

    public final void M(wh whVar, p69.b bVar) {
        this.BF.setValue(whVar);
        if (B(whVar)) {
            W(whVar, qz.CH);
        } else {
            p90.b9.BF(this.F, null, 0, new l3(bVar, this, whVar), 3);
        }
    }

    public final void N(fx fxVar, boolean z) {
        kl klVarBV = BV(fxVar.JX);
        klVarBV.CB = z;
        d6 d6Var = fxVar.JZ;
        p51.k kVar = new p51.k(d6Var.B, d6Var.D);
        if (!z) {
            kVar = null;
        }
        klVarBV.CC = kVar;
        if (z) {
            CL(null);
        }
        C8();
    }

    public final boolean P(String str) {
        if (this.G == null) {
            return false;
        }
        byte[] bArr = i96.c.F;
        return i93.m.V(str);
    }

    public final void Q() {
        c cVar;
        v8 v8VarB7 = B7();
        h9.cj cjVar = this.BC;
        if (v8VarB7 != null) {
            if (p70.q.H((String) cjVar.getValue(), v8VarB7.JX)) {
                v8VarB7 = null;
            }
            if (v8VarB7 != null) {
                C0(v8VarB7.JX, null);
            }
        }
        v8 v8VarB8 = B7();
        if (v8VarB8 != null) {
            String str = v8VarB8.JX;
            if (p70.q.H(this.C8, str) || p70.q.H((String) cjVar.getValue(), str)) {
                v8VarB8 = null;
            }
            if (v8VarB8 != null && (cVar = this.K) != null) {
                cVar.D(xm.D(v8VarB8), v8VarB8.B39(BD()) ? 4 : 5);
            }
        }
        p90.cx cxVar = this.C9;
        if (cxVar != null) {
            cxVar.J(null);
        }
        this.C7.setValue(null);
        this.C2.setValue(null);
        p3 p3Var = this.BT;
        if (p3Var != null) {
            BV(p3Var).B3 = null;
            BV(p3Var).B6 = false;
            BV(p3Var).B9 = false;
        }
        C8();
    }

    public final r3 R(String str) {
        r3 r3VarCD = CD(str);
        if (r3VarCD == null) {
            return null;
        }
        if (r3VarCD.equals(qn.CH) || r3VarCD.equals(qm.CH)) {
            return r3VarCD;
        }
        return null;
    }

    public final void S(c70.mc mcVar, c70.mb mbVar) {
        c cVar;
        if (!((Boolean) this.T.invoke()).booleanValue() || (cVar = this.K) == null) {
            return;
        }
        cVar.F.invoke(new i79.b1(cVar, mcVar, mbVar, (byte) 10));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public final void T(kl klVar) {
        boolean z;
        int iC = 10;
        if (!(B2() instanceof g0)) {
            g4 g4VarB2 = B2();
            iC = 0;
            if (g4VarB2 != null) {
                iC = xm.C(g4VarB2);
            }
        }
        if (iC == 0 || klVar.BP) {
            return;
        }
        c cVar = this.K;
        if (cVar != null) {
            z = cVar.F(2, iC);
        }
        klVar.BP = z;
    }

    public final void V(String str) {
        this.B4.B(str);
        C8();
    }

    public final void W(wh whVar, r3 r3Var) {
        this.BF.setValue(null);
        if (r3Var != null) {
            BX(whVar.C(), whVar.C, r3Var, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000e  */
    public final void X(kl klVar, String str) {
        boolean z;
        String str2;
        f19.hl hlVar;
        if (klVar.C5 == null) {
            rl rlVar = klVar.C4;
            z = false;
            if (rlVar != null && rlVar.J) {
                z = true;
            }
        } else {
            z = true;
        }
        klVar.C4 = null;
        if (z && !klVar.BL) {
            klVar.C6 = true;
            CL(new ck(str, qz.CH));
        }
        klVar.C5 = null;
        CP(klVar, true);
        kj kjVar = klVar.CW;
        if (kjVar != null && (str2 = kjVar.D) != null && (hlVar = this.H) != null) {
            ((LinkedHashSet) hlVar.S).remove(str2);
        }
        if (klVar.BM && klVar.CZ == 0) {
            klVar.CZ = 1;
        }
        if (klVar.CZ == 1) {
            C8();
        } else {
            B0(klVar, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    public final tw Z(p3 p3Var, kl klVar, d6 d6Var, f19.hl hlVar, boolean z) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean zL = L();
        boolean z12 = p3Var.Q;
        boolean z13 = p3Var.C == p2.CF;
        boolean z14 = p3Var.J;
        boolean z15 = p3Var.N;
        boolean z16 = p3Var.M;
        boolean z17 = d6Var.F instanceof dw;
        boolean z18 = klVar.D0 == 4;
        boolean zBooleanValue = ((Boolean) ((h9.cj) hlVar.L).getValue()).booleanValue();
        boolean z19 = false;
        if (!z) {
            if (((LinkedHashSet) hlVar.M).contains(p3Var.B)) {
                z19 = true;
            }
        }
        b13.c4 c4Var = klVar.CH;
        if (c4Var != null) {
            String str = d6Var.B;
            if (!((Set) c4Var.CH).contains(str) && !hlVar.V(str)) {
                z8 = hlVar.T(str, c4Var.CG);
            }
        }
        p90.cx cxVar = this.BW;
        if (cxVar != null) {
            z10 = cxVar.F();
        }
        if (this.BM) {
            z11 = klVar.CP ? false : true;
        }
        return new tw(zL, z12, z13, z14, z15, z16, z17, z18, zBooleanValue, z19, z8, z10, z11, this.BR, B7() != null);
    }
}
