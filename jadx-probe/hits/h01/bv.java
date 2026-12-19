package h01;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c70.pr;
import c70.pz;
import d00.c3;
import d5.dl;
import d50.d9;
import d50.dt;
import d51.cq;
import d52.cc;
import d54.fp;
import d54.kh;
import d54.ss;
import d55.mx;
import d71.hl;
import d71.lr;
import d71.p9;
import d72.kg;
import d72.n0;
import d72.n4;
import d98.cg6;
import e4.cj;
import e4.dc;
import e4.dh;
import e4.dn;
import e4.ds;
import e52.h1;
import e86.cp;
import f04.fh;
import f19.k9;
import f36.b59;
import f36.b67;
import f36.b86;
import f36.bh6;
import f36.gb;
import f36.t3;
import f44.fs;
import f44.gc;
import f44.kk;
import f44.n7;
import f53.cd;
import f84.cm;
import g82.fm;
import g86.cl;
import g90.c4;
import g90.d2;
import g90.g8;
import h0.f4;
import h0.fz;
import h0.jh;
import h0.k1;
import h0.kt;
import h01.bv;
import h14.dv;
import h14.fc;
import h14.g1;
import h34.cn;
import h34.fb;
import h34.kf;
import h35.c9;
import h75.fj;
import h75.fk;
import h75.j2;
import h75.j3;
import h75.j4;
import h75.j7;
import h75.j8;
import h75.j9;
import h75.jb;
import h75.jd;
import h9.c6;
import h9.ct;
import h9.dq;
import h91.f9;
import i13.cg;
import i13.cs;
import i50.cv;
import i54.d6;
import i54.db;
import i82.c2;
import i82.d4;
import i82.d5;
import i82.d8;
import i82.dx;
import i82.dz;
import j77.fg;
import j93.ck;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import k51.c5;
import k51.cx;
import k56.cr;
import k56.fq;
import k84.dk;
import m3.cf;
import m4.dm;
import m90.kq;
import okhttp3.OkHttpClient;
import org.chromium.net.R;
import org.xmlpull.v1.XmlPullParserException;
import p51.b2;
import q02.s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class bv {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;

    /* JADX WARN: Code duplicated, block: B:28:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    public static final void B(final h79.f fVar, final p69.g gVar, j6.w wVar, String str, boolean z, boolean z8, h9.m mVar, int i, int i24) {
        boolean z10;
        String strQ;
        boolean z11;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2022427315);
        int iD6 = g51.d.D6(bfVar, z8, i, i24, g51.d.CP(bfVar, z, i, i24, g51.d.C0(bfVar, str, i, i24, g51.d.BN(bfVar, wVar, i, i24, g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, fVar, i, i))))));
        if (g51.d.J5(bfVar, iD6)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 4) != 0) {
                    wVar = j6.s.CF;
                }
                if ((i24 & 8) != 0) {
                    str = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1427f4, bfVar);
                    iD6 &= -7169;
                }
                if ((i24 & 16) != 0) {
                    z = true;
                }
            } else {
                bfVar.C4();
                if ((i24 & 8) != 0) {
                    iD6 &= -7169;
                }
            }
            bfVar.B0();
            boolean z12 = fVar instanceof h79.c;
            final byte b = 0;
            if (z12) {
                bfVar.CD(331348832);
                h79.c cVar = (h79.c) fVar;
                q02.s sVar = cVar.C;
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1402f0, bfVar);
                q02.s sVarCG = fh.CG(cVar.B);
                boolean zD = g51.r.D(iD6, 32);
                if ((iD6 & 14) != 4) {
                    z11 = false;
                    if ((iD6 & 8) != 0 && bfVar.N(fVar)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                int i39 = (iD6 << 6) & 57344;
                int i100 = iD6 << 3;
                h02.c.H(sVar, (p69.g) g51.r.C(bfVar, z11 | zD, new p69.g() { // from class: h79.b
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b44 = b;
                        b2 b2Var = b2.B;
                        f fVar2 = fVar;
                        p69.g gVar2 = gVar;
                        switch (b44) {
                            case 0:
                                gVar2.invoke(c.B38((c) fVar2, (s) obj, 13));
                                break;
                            default:
                                gVar2.invoke(d.B38((d) fVar2, ((Boolean) obj).booleanValue(), 6));
                                break;
                        }
                        return b2Var;
                    }
                }), strS, sVarCG, wVar, z, z8, bfVar, i39 | (458752 & i100) | (i100 & 3670016));
                bfVar.Z(false);
            } else {
                bfVar.CD(331945830);
                h79.d dVar = (h79.d) fVar;
                String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1427f8, new Object[]{Integer.valueOf(dVar.C)}, bfVar);
                boolean z13 = dVar.B;
                boolean zD2 = g51.r.D(iD6, 32);
                if ((iD6 & 14) != 4) {
                    z10 = false;
                    if ((iD6 & 8) != 0 && bfVar.N(fVar)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                final byte b44 = 1;
                h02.g.J(((iD6 << 3) & 7168) | (iD6 & 57344), bfVar, wVar, strT, (p69.g) g51.r.C(bfVar, z10 | zD2, new p69.g() { // from class: h79.b
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b410 = b44;
                        b2 b2Var = b2.B;
                        f fVar2 = fVar;
                        p69.g gVar2 = gVar;
                        switch (b410) {
                            case 0:
                                gVar2.invoke(c.B38((c) fVar2, (s) obj, 13));
                                break;
                            default:
                                gVar2.invoke(d.B38((d) fVar2, ((Boolean) obj).booleanValue(), 6));
                                break;
                        }
                        return b2Var;
                    }
                }), z13, z);
                bfVar.Z(false);
            }
            boolean z14 = false;
            if (fVar.B33() && z12 && ((h79.c) fVar).C == null) {
                z14 = true;
            }
            boolean zB14 = fVar.B14();
            boolean z15 = true;
            if (!zB14) {
                h79.c cVar2 = z12 ? (h79.c) fVar : null;
                if ((cVar2 != null ? cVar2.C : null) == null) {
                    if (zB14 || !fVar.B33()) {
                        z15 = false;
                    }
                }
            } else if (zB14) {
                z15 = false;
            } else {
                z15 = false;
            }
            if (z14) {
                strQ = d37.b5.Q(bfVar, -2067464975, R.string._0_resource_name_obfuscated_res_0x7f1427f7, bfVar, false);
            } else {
                bfVar.CD(-2067462848);
                bfVar.Z(false);
                strQ = str;
            }
            k26.b0.J(strQ, z15, null, false, 0, bfVar, 0, 28);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h1(fVar, gVar, wVar, str, z, z8, i, i24);
        }
    }

    public static final void B0(i74.b4 b4Var, boolean z, i74.z zVar, boolean z8, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1037170333);
        int iBV = g51.d.BV(bfVar, z8, i, g51.d.GB(bfVar, zVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, b4Var, i, i))));
        if (g51.d.JC(bfVar, iBV)) {
            d2.r.B(((iBV >> 9) & 14) | 1572864, 62, bfVar, null, null, Boolean.valueOf(z8), null, null, null, i9.k.G(-1099207386, new n0((Object) b4Var, (Object) zVar, z, (byte) 6), bfVar));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d65.l(b4Var, z, zVar, z8, i);
        }
    }

    public static final void B1(int i, String str, h9.m mVar, int i24) throws XmlPullParserException, IOException {
        k9.d dVarB8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1055103241);
        int iS = g51.d.S(bfVar, i, i24, g51.d.F(bfVar, str, i24, i24));
        if (g51.d.J6(bfVar, iS)) {
            j6.l lVar = j6.c.JZ;
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, dn.H(sVar, 1.0f), dc.B(e4.q.B, lVar, bfVar, 48));
            if (f93.h.B) {
                bfVar.CD(2028038736);
                dVarB8 = g93.f.B("!XGBG?8SkS-Ly^TgxCzBN2sqNn!NnnJ:dxfFwNFfB1QFXbrh-_F-pR.TH?YSyl.:QB=2QS0FQ6s21lN2NWHhv:hKh9yPD1m,DHxLtvcG4jR=B62?yzJLyvLKc45NX9H8mkDrKmWDhr:9Z1DcK|tFb!8::MxL8vK.Nb14_6=H,^:!|rXzvrZP;.,pBZ;K7lpRJBBND?J+.^LhcpGXf8x4LC-0,zTN4jd-+GJvQPR8w!4BhMGNjwDPbx.+!G|yHvS3Ft;;1V7^7YCdX0cL0lX;.!YGCZx2wDFl+;Cg-:z.HBg,bd36LQgKkwFl6B", false, 0L, 0L, bfVar, 14);
            } else {
                bfVar.CD(2028040628);
                dVarB8 = l6.g.B8(2131231351, bfVar, 0);
            }
            bfVar.Z(false);
            d5.t.F(dVarB8, null, dn.W(sVar, 32.0f), null, null, 0.0f, null, bfVar, 440, 120);
            e4.q.F(dn.B2(sVar, 12.0f), bfVar);
            g51.h.B(bfVar, sVar, e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            j93.b3 b3Var = j93.b4.B;
            kt.C(str, sVar, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, (iS & 14) | 48, 0, 131068);
            e4.q.F(dn.K(sVar, 4.0f), bfVar);
            kt.C(g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f12015d, i, new Object[]{Integer.valueOf(i)}, bfVar), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 131070);
            bfVar = bfVar;
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new kg(str, i, i24, (byte) 4);
        }
    }

    public static final void B2(int i, h51.s sVar, h9.m mVar, j6.w wVar, boolean z) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1250936666);
        byte b = 0;
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.W(bfVar, z, i, g51.d.F(bfVar, sVar, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            byte b44 = 1;
            j6.w wVarR = m1.x.R(m1.x.V(wVar, (p69.g) g51.r.C(bfVar, g51.r.D(iBN, 4), new h51.h(sVar, b))), (p69.g) g51.r.C(bfVar, g51.r.D(iBN, 4), new h51.h(sVar, b44)));
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zD = g51.r.D(iBN, 36);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = new h10.bb(z, sVar, b44);
                bfVar.CQ(objBV);
            }
            e4.z.B(k0.l.H(l8.bd.D(wVarR, sVar, boolValueOf, (PointerInputEventHandler) objBV), (p69.g) g51.r.C(bfVar, g51.r.D(iBN, 4), new h51.h(sVar, (byte) 2))), bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h51.g(sVar, z, wVar, i);
        }
    }

    public static final void B3(g98.d dVar, String str, boolean z, f4 f4Var, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2085366422);
        int iGJ = g51.d.GJ(bfVar, bVar, i, g51.d.BT(bfVar, f4Var, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, dVar, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            h21.b bVarK = h21.g.K(str, false, null, false, bfVar, (iGJ >> 3) & 14, 30);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV;
            j6.m mVar2 = j6.c.CK;
            bfVar.CD(1712611338);
            g1 g1Var = g1.B;
            float fT = g1.T(bfVar, 6);
            j6.s sVar2 = j6.s.CF;
            j6.w wVarB3 = cr.B3(fq.C(dn.W(sVar2, fT), bVarK, null, false, 6).TS(cr.N(cx.D(sVar2, f3.n.B, sVar, false, false, bfVar, 390, 12), z, null, new n1.r(0), sVar, bVar, 2)), z);
            bfVar.Z(false);
            g51.h.B(bfVar, wVarB3, e4.z.D(mVar2, false));
            h21.g.D(bVarK, i9.k.G(1311068971, new f19.bs(z, (Object) f4Var, (Object) dVar, (Object) str, (byte) 24), bfVar), bfVar, 48);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cd((Object) dVar, (Object) str, z, (Object) f4Var, (Object) bVar, i, (byte) 9);
        }
    }

    public static final void B4(j2 j2Var, p69.b bVar, p69.g gVar, j6.w wVar, h9.m mVar, int i, int i24) {
        p69.b bVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-99936047);
        int iC5 = g51.d.C5(bfVar, wVar, i, i24, g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, j2Var, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            if ((i24 & 8) != 0) {
                wVar = j6.s.CF;
            }
            p69.j jVarCM = CM(bfVar);
            jb jbVar = j2Var.K0;
            jd jdVarR8 = jbVar != null ? jbVar.R8() : null;
            if (j2Var.B39()) {
                jdVarR8 = null;
            }
            n4.l lVarCN = CN(j2Var, bfVar);
            String strCL = CL(j2Var, bfVar);
            if (strCL == null) {
                strCL = "";
            }
            if (j2Var.B39()) {
                bfVar.CD(-1549249416);
                bfVar.Z(false);
                bVar2 = bVar;
            } else {
                bfVar.CD(-782069039);
                if (jdVarR8 == null) {
                    bfVar.CD(-782069040);
                    bfVar.Z(false);
                    bVar2 = null;
                } else {
                    bfVar.CD(-782069039);
                    bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iC5, 256) | bfVar.J(jdVarR8.ordinal()) | bfVar.L(jVarCM) | bfVar.J(jdVarR8.ordinal()), new kk(gVar, (Object) jdVarR8, (Object) jVarCM, (Enum) jdVarR8, (byte) 23));
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            g94.r.F(lVarCN, wVar, null, strCL, bVar2, null, false, null, bfVar, (iC5 >> 6) & 112, 228);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new gc((Object) j2Var, i, (Object) gVar, bVar, (Object) wVar, i24, (byte) 13);
        }
    }

    public static final void B5(List list, jd jdVar, p69.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1197386816);
        int iH4 = g51.d.H4(bfVar, list, i, i);
        if ((i & 48) == 0) {
            iH4 |= bfVar.J(jdVar != null ? jdVar.ordinal() : -1) ? 32 : 16;
        }
        int iGB = g51.d.GB(bfVar, gVar, i, iH4);
        if (g51.d.JF(bfVar, iGB)) {
            p69.j jVarCM = CM(bfVar);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jd jdVar2 = (jd) it.next();
                g86.w.C(g35.f.S(jdVar2.CF, bfVar), null, false, null, jdVar2 == jdVar ? g86.bn.CH : g86.bp.CH, null, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 256) | bfVar.J(jdVar2.ordinal()) | bfVar.L(jVarCM), new h38.g((Object) gVar, (Object) jdVar2, (Object) jVarCM, (byte) 21)), bfVar, 0, 0, 8174);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j3((Object) list, (Object) jdVar, (Object) gVar, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    public static final void B6(j2 j2Var, p69.g gVar, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        jd jdVarR8;
        jd jdVar;
        p69.g gVar2;
        g86.bt btVar;
        jb jbVar;
        jb jbVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1856137151);
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, j2Var, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h0.ct.B0(bfVar);
            }
            cf cfVar = (cf) objBV;
            if (j2Var != null) {
                cfVar.B = j2Var;
            }
            j2 j2Var2 = (j2) cfVar.B;
            List listTQ = null;
            if (j2Var2 != null && (jbVar2 = j2Var2.K0) != null) {
                listTQ = jbVar2.TQ();
            }
            if (listTQ == null) {
                listTQ = p52.b9.CF;
            }
            if (j2Var2 != null) {
                z = C4(j2Var2);
            }
            jb jbVar3 = j2Var2 != null ? j2Var2.K0 : null;
            if ((jbVar3 instanceof j8) || (jbVar3 instanceof j7)) {
                z8 = false;
                if (listTQ.isEmpty() && !z) {
                }
                g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(12.0f, true, new f62.bs((byte) 9)), j6.c.K2, bfVar, 54));
                if (j2Var2 == null) {
                    jdVarR8 = null;
                } else {
                    jbVar = j2Var2.K0;
                    if (jbVar != null) {
                        jdVarR8 = jbVar.R8();
                    } else {
                        jdVarR8 = null;
                    }
                    if (j2Var2.B39()) {
                        jdVarR8 = null;
                    }
                }
                List listCX = p52.b2.CX(listTQ, p52.v.V(jdVarR8));
                jdVar = null;
                if (!z8 && !z) {
                    jdVar = jd.OPEN_CLAUDE_AI;
                }
                if (j2Var != null) {
                    bfVar.CD(1134563803);
                    bfVar.Z(false);
                    gVar2 = gVar;
                } else {
                    bfVar.CD(811751648);
                    gVar2 = (p69.g) g51.r.C(bfVar, false, new h75.bt((byte) 8));
                    bfVar.Z(false);
                }
                B5(listCX, jdVar, gVar2, bfVar, 0);
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1414ca, bfVar);
                if (z8) {
                    btVar = g86.bn.CH;
                } else {
                    btVar = g86.bp.CH;
                }
                g86.w.C(strS, null, false, null, btVar, null, null, null, null, 0, null, null, null, bVar, bfVar, 0, (iC5 << 3) & 7168, 8174);
                bfVar.Z(true);
            } else if (!p70.q.H(jbVar3, j9.CH) && jbVar3 != null) {
                o80.k.X();
                return;
            }
            z8 = true;
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(12.0f, true, new f62.bs((byte) 9)), j6.c.K2, bfVar, 54));
            if (j2Var2 == null) {
                jdVarR8 = null;
            } else {
                jbVar = j2Var2.K0;
                if (jbVar != null) {
                    jdVarR8 = jbVar.R8();
                } else {
                    jdVarR8 = null;
                }
                if (j2Var2.B39()) {
                    jdVarR8 = null;
                }
            }
            List listCX2 = p52.b2.CX(listTQ, p52.v.V(jdVarR8));
            jdVar = null;
            if (!z8) {
                jdVar = jd.OPEN_CLAUDE_AI;
            }
            if (j2Var != null) {
                bfVar.CD(1134563803);
                bfVar.Z(false);
                gVar2 = gVar;
            } else {
                bfVar.CD(811751648);
                gVar2 = (p69.g) g51.r.C(bfVar, false, new h75.bt((byte) 8));
                bfVar.Z(false);
            }
            B5(listCX2, jdVar, gVar2, bfVar, 0);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1414ca, bfVar);
            if (z8) {
                btVar = g86.bn.CH;
            } else {
                btVar = g86.bp.CH;
            }
            g86.w.C(strS2, null, false, null, btVar, null, null, null, null, 0, null, null, null, bVar, bfVar, 0, (iC5 << 3) & 7168, 8174);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f53.n((Object) j2Var, gVar, bVar, wVar, i, (byte) 25);
        }
    }

    public static final void B7(com.anthropic.claude.project.details.custominstructions.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(740017622);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, gVar, i, i))) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = (d27.d) gVar.K1.getValue();
                bfVar.CQ(objBV);
            }
            d27.d dVar = (d27.d) objBV;
            d27.d dVar2 = (d27.d) gVar.K1.getValue();
            if (dVar2 == null) {
                bfVar.CD(-201869994);
            } else {
                bfVar.CD(-201869993);
                B8(dVar2, dVar2 != dVar, bfVar, 0);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fc(gVar, i, (byte) 28);
        }
    }

    public static final void B8(d27.d dVar, boolean z, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(877715410);
        if (g51.d.J6(bfVar, g51.d.B6(bfVar, z, i, 0, g51.d.H4(bfVar, dVar, i, i)))) {
            String strB7 = j77.fc.B7(dVar, bfVar);
            if (strB7 == null) {
                strB7 = d37.b5.Q(bfVar, 1670923035, R.string._0_resource_name_obfuscated_res_0x7f1412db, bfVar, false);
            } else {
                bfVar.CD(1670921919);
                bfVar.Z(false);
            }
            k61.h hVarBJ = k26.h.BJ(bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = e8.l.K(bfVar);
            }
            f1.d dVar2 = (f1.d) objBV;
            j93.b3 b3Var = j93.b4.B;
            kt.C(strB7, f1.f.C(e4.q.BB(j6.s.CF, 0.0f, 8.0f, 0.0f, 0.0f, 13), dVar2), j93.b4.B(bfVar).B.M(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bfVar, 0, 0, 262136);
            if (z) {
                bfVar.CD(259329090);
                h9.j.L(bfVar, dVar, (p69.j) g51.r.C(bfVar, bfVar.L(hVarBJ) | bfVar.L(strB7) | bfVar.N(dVar2), new h92.l(hVarBJ, strB7, dVar2, (byte) 4)));
                bfVar.Z(false);
            } else {
                bfVar.CD(259557808);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hl((Object) dVar, z, i, (byte) 27);
        }
    }

    public static final void B9(j2 j2Var, p69.b bVar, p69.g gVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1368455145);
        int iGF = g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, j2Var, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            jb jbVar = j2Var.K0;
            List listTQ = jbVar != null ? jbVar.TQ() : null;
            if (listTQ == null) {
                listTQ = p52.b9.CF;
            }
            d2.C(bVar2, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1414d0, bfVar), null, CN(j2Var, bfVar).CG, false, null, null, 0, null, null, false, null, null, i9.k.G(1539093058, new f39.b3((Object) j2Var, (Object) listTQ, gVar, (Object) bVar, (Object) bVar2, (byte) 22), bfVar), bfVar, (iGF >> 9) & 14, 3072, 8180);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f53.n(j2Var, bVar, gVar, bVar2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01db  */
    /* JADX WARN: Code duplicated, block: B:92:0x0262  */
    public static final void BB(final h39.h hVar, final dk dkVar, final h34.hl hlVar, final pr prVar, final pz pzVar, final p69.j jVar, final j6.w wVar, final float f, final c9 c9Var, final h39.bh bhVar, final p69.g gVar, final p69.b bVar, final p69.g gVar2, final boolean z, final boolean z8, h9.m mVar, final int i, final int i24) {
        boolean z10;
        LinkedHashMap linkedHashMap;
        boolean z11;
        boolean z12;
        p69.j jVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-447329559);
        int iH7 = g51.d.H7(bfVar, dkVar, i, g51.d.H4(bfVar, hVar, i, i));
        if ((i & 384) == 0) {
            iH7 |= bfVar.J(hlVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            iH7 |= bfVar.J(prVar.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            iH7 |= bfVar.J(pzVar.ordinal()) ? 16384 : 8192;
        }
        int iG3 = g51.d.G3(bfVar, bhVar, i, 0, g51.d.J0(bfVar, c9Var, i, 0, g51.d.F1(bfVar, f, i, 0, g51.d.DM(bfVar, wVar, i, 0, g51.d.GM(bfVar, jVar, i, iH7)))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.N(gVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.N(gVar2) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i39 |= bfVar.M(z) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i39 |= bfVar.M(z8) ? 16384 : 8192;
        }
        if ((306783379 & iG3) == 306783378) {
            z10 = (i39 & 9363) != 9362;
        }
        if (bfVar.C1(z10, iG3 & 1)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141810, bfVar);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1423d7, new Object[]{5000}, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1423d6, bfVar);
            String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142348, bfVar);
            Locale localeStripExtensions = g30.g.K(bfVar).B.stripExtensions();
            localeStripExtensions.getClass();
            String languageTag = localeStripExtensions.toLanguageTag();
            languageTag.getClass();
            Locale localeStripExtensions2 = g30.g.K(bfVar).B.stripExtensions();
            localeStripExtensions2.getClass();
            String languageTag2 = localeStripExtensions2.toLanguageTag();
            languageTag2.getClass();
            if (hlVar != h34.hl.XLSX && hlVar != h34.hl.XLS) {
                languageTag2 = null;
            }
            if (z) {
                bfVar.CD(-386942437);
                ArrayList arrayList = h39.bx.B;
                bfVar.CD(533027363);
                LinkedHashMap linkedHashMap2 = h39.bx.C;
                linkedHashMap = new LinkedHashMap(p52.bl.B7(linkedHashMap2.size()));
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    linkedHashMap.put(entry.getKey(), g35.f.S(((g35.h) entry.getValue()).B, bfVar));
                }
                bfVar.Z(false);
                bfVar.Z(false);
            } else {
                bfVar.CD(889709716);
                bfVar.Z(false);
                linkedHashMap = null;
            }
            String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142350, bfVar);
            d44.w wVar2 = c9Var != null ? c9Var.D : null;
            Object objBQ = h35.b7.BQ(wVar2, bfVar);
            bfVar.C8(-386931552, Boolean.valueOf(z));
            boolean zN = bfVar.N(wVar2) | bfVar.N(linkedHashMap) | bfVar.L(strS) | bfVar.L(languageTag) | g51.r.D(i39, 256);
            int i100 = iG3 & 14;
            if (i100 != 4) {
                z11 = false;
                if ((iG3 & 8) != 0 && bfVar.N(hVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            h39.q qVar = new h39.q(hVar, (p69.k) g51.r.C(bfVar, g51.r.D(i39, 16384) | z11 | zN | bfVar.L(strS4) | g51.r.D(iG3, 536870912) | bfVar.L(strT) | bfVar.L(strS2) | bfVar.L(strS3) | bfVar.L(languageTag2), new f02.z(linkedHashMap, strS, languageTag, gVar2, wVar2, hVar, z8, strS4, strT, strS2, strS3, languageTag2, bhVar)), p52.v.B1(linkedHashMap != null ? "https://officeproxy.local/word/tabs.js" : "https://cdn.sheetjs.com/xlsx-0.20.3/package/dist/xlsx.full.min.js"), hlVar, dkVar);
            if (wVar2 == null) {
                bfVar.CD(892145541);
                bfVar.Z(false);
                jVar2 = null;
            } else {
                bfVar.CD(892145542);
                boolean zN2 = bfVar.N(wVar2) | bfVar.N(objBQ);
                if (i100 != 4) {
                    z12 = false;
                    if ((iG3 & 8) != 0 && bfVar.N(hVar)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                jVar2 = (p69.j) g51.r.C(bfVar, z12 | zN2, new h39.c(wVar2, objBQ, hVar, (byte) 1));
                bfVar.Z(false);
            }
            int i101 = iG3 >> 12;
            int i102 = iG3 >> 3;
            int i103 = (i101 & 112) | 8 | (i102 & 896) | (i102 & 7168) | ((iG3 >> 9) & 57344) | (i101 & 458752);
            int i104 = i39 << 21;
            h05.b.S(qVar, jVar, prVar, pzVar, f, bhVar, jVar2, gVar, bVar, gVar2, wVar, bfVar, i103 | (29360128 & i104) | (234881024 & i104) | (i104 & 1879048192), (iG3 >> 18) & 14);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h39.bz
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    h01.bv.BB(hVar, dkVar, hlVar, prVar, pzVar, jVar, wVar, f, c9Var, bhVar, gVar, bVar, gVar2, z, z8, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void BC(i82.b1 b1Var, boolean z, p69.b bVar, h9.m mVar, int i) {
        ct ctVarB5;
        dx dxVar;
        fs fsVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-725046580);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(b1Var) : bfVar.N(b1Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            if (z) {
                int size = b1Var.LQ.J().size();
                h9.bs bsVar = h9.l.B;
                if (size != 0 && ((Boolean) b1Var.LT.getValue()).booleanValue() && b1Var.Q7()) {
                    bfVar.CD(-471858410);
                    bfVar.Z(false);
                    d8 d8Var = (d8) b1Var.LS.getValue();
                    if (d8Var == null) {
                        bfVar.CD(-985030157);
                        String strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120165, size, new Object[]{Integer.valueOf(size)}, bfVar);
                        boolean zN = b1Var.CG.N();
                        int i39 = R.string._0_resource_name_obfuscated_res_0x7f141b13;
                        if (zN) {
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f141b14;
                        }
                        fsVar = new fs(strP, g35.f.S(i39, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a5b, bfVar), (byte) 4);
                        bfVar.Z(false);
                    } else if (d8Var instanceof d4) {
                        bfVar.CD(-985049337);
                        fsVar = new fs(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a5d, bfVar), k33.b1.BM(g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141a5c, new Object[]{k33.b0.B(((d4) d8Var).B.C)}, bfVar)), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a5b, bfVar), (byte) 4);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-985039181);
                        fsVar = new fs(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140dee, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140ded, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140dea, bfVar), (byte) 4);
                        bfVar.Z(false);
                    }
                    boolean z8 = (i24 & 896) == 256;
                    boolean z10 = true;
                    if ((i24 & 14) != 4 && ((i24 & 8) == 0 || !bfVar.N(b1Var))) {
                        z10 = false;
                    }
                    boolean z11 = z10 | z8;
                    Object objBV = bfVar.BV();
                    if (z11 || objBV == bsVar) {
                        objBV = new dz(bVar, b1Var);
                        bfVar.CQ(objBV);
                    }
                    d2.R(fsVar.C, fsVar.D, fsVar.F, g86.bn.CH, (p69.b) objBV, bVar, null, null, null, false, false, null, null, null, false, null, null, false, null, false, false, bfVar, ((i24 << 9) & 458752) | 3072, 0, 0, 4194240);
                } else {
                    bfVar.CD(-471921836);
                    boolean z12 = (i24 & 896) == 256;
                    Object objBV2 = bfVar.BV();
                    if (z12 || objBV2 == bsVar) {
                        objBV2 = new h43.b9(bVar, (byte) 10);
                        bfVar.CQ(objBV2);
                    }
                    ctVarB5 = d26.g.D(p51.b2.B, (p69.j) objBV2, bfVar, false);
                    if (ctVarB5 == null) {
                        return;
                    } else {
                        dxVar = new dx(b1Var, z, bVar, i, (byte) 2);
                    }
                }
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    dxVar = new dx(b1Var, z, bVar, i, (byte) 1);
                }
            }
            ctVarB5.F = dxVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            dxVar = new dx(b1Var, z, bVar, i, (byte) 3);
            ctVarB5.F = dxVar;
        }
    }

    public static final void BD(i82.b1 b1Var, boolean z, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1266201251);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(b1Var) : bfVar.N(b1Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            int i39 = i82.b1.LZ;
            int i100 = (i24 & 14) | 8;
            BC(b1Var, z, bVar, bfVar, (i24 & 112) | i100 | (i24 & 896));
            BF(b1Var, bfVar, i100);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dx(b1Var, z, bVar, i, (byte) 0);
        }
    }

    public static final void BF(final i82.b1 b1Var, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        fs fsVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(974008355);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(b1Var) : bfVar.N(b1Var) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            h74.b bVar = b1Var.LR;
            final byte b = 0;
            if (bVar.F()) {
                int size = bVar.D().size();
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (objBV == bsVar) {
                    objBV = (d8) b1Var.LS.getValue();
                    bfVar.CQ(objBV);
                }
                d8 d8Var = (d8) objBV;
                if (d8Var == null) {
                    bfVar.CD(-280807979);
                    fsVar = new fs(g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120167, size, new Object[]{Integer.valueOf(size)}, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b15, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a7b, bfVar), (byte) 4);
                    bfVar.Z(false);
                } else if (d8Var instanceof d4) {
                    bfVar.CD(-280828421);
                    fsVar = new fs(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a7d, bfVar), k33.b1.BM(g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141a7c, new Object[]{k33.b0.B(((d4) d8Var).B.C)}, bfVar)), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a7b, bfVar), (byte) 4);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-280818313);
                    fsVar = new fs(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140e36, bfVar), k33.b1.BM(g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140e35, new Object[]{k33.b0.B(((d5) d8Var).B.C)}, bfVar)), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412ba, bfVar), (byte) 4);
                    bfVar.Z(false);
                }
                boolean z = size == 0;
                boolean zN = bfVar.N(bVar);
                Object objBV2 = bfVar.BV();
                if (zN || objBV2 == bsVar) {
                    objBV2 = new c2(0, bVar, null, "", "92a39460f3b5", b, (byte) 3);
                    bfVar.CQ(objBV2);
                }
                p69.b bVar2 = (p69.b) ((p70.m) objBV2);
                boolean zN2 = bfVar.N(bVar);
                Object objBV3 = bfVar.BV();
                if (zN2 || objBV3 == bsVar) {
                    objBV3 = new c2(0, bVar, null, "", "8a7d352f2a50", 0, (byte) 4);
                    bfVar.CQ(objBV3);
                }
                p69.b bVar3 = (p69.b) ((p70.m) objBV3);
                boolean zN3 = bfVar.N(bVar);
                Object objBV4 = bfVar.BV();
                if (zN3 || objBV4 == bsVar) {
                    objBV4 = new c2(0, bVar, null, "", "86faed98701d", 0, (byte) 5);
                    bfVar.CQ(objBV4);
                }
                h02.b7.F(z, fsVar.C, fsVar.D, fsVar.F, g86.bj.CH, bVar2, bVar3, (p69.b) ((p70.m) objBV4), null, null, bfVar, 24576, 768);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: i82.f0
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            b1 b1Var2 = b1Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    h01.bv.BF(b1Var2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    h01.bv.BF(b1Var2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: i82.f0
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    b1 b1Var2 = b1Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            h01.bv.BF(b1Var2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            h01.bv.BF(b1Var2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void BG(boolean z, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(453325835);
        if (g51.d.J9(bfVar, g51.d.G(bfVar, z, i, i))) {
            g51.h.B(bfVar, dn.H(j6.s.CF, 1.0f), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (z) {
                bfVar.CD(-2001998975);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2002047986);
                BM(bfVar, 0);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d9(z, i, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00a3  */
    public static final void BH(i74.b4 b4Var, e32.t tVar, boolean z, boolean z8, p69.b bVar, String str, j6.w wVar, h9.m mVar, int i) {
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2128919513);
        int iDM = g51.d.DM(bfVar, wVar, i, 0, g51.d.CT(bfVar, str, i, g51.d.GJ(bfVar, bVar, i, g51.d.BV(bfVar, z8, i, g51.d.BC(bfVar, z, i, g51.d.H7(bfVar, tVar, i, g51.d.F(bfVar, b4Var, i, i)))))));
        if (g51.d.JD(bfVar, iDM)) {
            j6.w wVarB7 = e4.q.B7(wVar, 24.0f, 16.0f);
            e4.j jVar = e4.q.D;
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarB7, e4.b5.B(jVar, kVar, bfVar, 0));
            j6.s sVar = j6.s.CF;
            if (z8) {
                bfVar.CD(1301853286);
                g51.h.B(bfVar, sVar, e4.b5.B(jVar, kVar, bfVar, 0));
                C(b4Var, tVar, z, bfVar, iDM & 1022);
                e4.q.F(dn.K(sVar, 16.0f), bfVar);
                BG(z, bfVar, (iDM >> 6) & 14);
                e4.q.F(dn.K(sVar, 16.0f), bfVar);
                bfVar.Z(true);
                bfVar.Z(false);
            } else {
                bfVar.CD(1302129093);
                bfVar.Z(false);
            }
            if (!((Boolean) b4Var.K2.getValue()).booleanValue()) {
                z10 = b4Var.K0.C0() ? false : true;
            }
            g86.w.C(str, dn.H(sVar, 1.0f), z10, null, null, g86.b9.C(g86.b4.H, bfVar), null, null, null, 0, null, null, null, bVar, bfVar, ((iDM >> 15) & 14) | 48, (iDM >> 3) & 7168, 8152);
            WeakHashMap weakHashMap = e4.f4.B4;
            e4.q.F(e4.h.Q(sVar, e4.cx.F(bfVar).R), bfVar);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cc(b4Var, tVar, z, z8, bVar, str, wVar, i);
        }
    }

    public static final void BJ(i74.z zVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1356972505);
        int iB5 = g51.d.B5(bfVar, wVar, i, 2, g51.d.G5(bfVar, zVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            wVar = j6.s.CF;
            g94.p.D(g98.w.B(g98.d.F.DZ, bfVar, 0), zVar.K1.D, wVar, null, null, 0.0f, bfVar, ((iB5 << 3) & 896) | 8, 56);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new db(zVar, wVar, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006a  */
    public static final void BK(final i74.bf bfVar, final p69.b bVar, final p69.g gVar, final j6.w wVar, i74.b4 b4Var, final c68.b1 b1Var, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z;
        int i24;
        i74.b4 b4Var2 = b4Var;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(-524266260);
        int iHN = g51.d.HN(bfVar2, b1Var, i, 48, g51.d.CH(bfVar2, b4Var2, i, 48, g51.d.C5(bfVar2, wVar, i, 48, g51.d.GB(bfVar2, gVar, i, g51.d.G7(bfVar2, bVar, i, g51.d.F(bfVar2, bfVar, i, i))))));
        if (g51.d.J5(bfVar2, iHN)) {
            bfVar2.C6();
            int i39 = 0;
            byte b = 4;
            if ((i & 1) == 0 || bfVar2.BC()) {
                g16.b2 b2Var = (g16.b2) bfVar2.Q(g17.b.B);
                if (((iHN & 14) ^ 6) <= 4 || !bfVar2.L(bfVar)) {
                    z = (iHN & 6) == 4;
                }
                b4Var2 = (i74.b4) l01.b.Q(p70.b8.B(i74.b4.class), l01.b.L(p70.b8.B(i74.b4.class)), null, (p69.g) g51.r.C(bfVar2, bfVar2.N(b2Var) | z, new i54.bn((Object) bfVar, (Object) b2Var, (byte) 15)), bfVar2, 4);
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar2);
                i24 = (-516097) & iHN;
            } else {
                bfVar2.C4();
                i24 = (-516097) & iHN;
            }
            bfVar2.B0();
            i74.b4 b4Var3 = b4Var2;
            Class cls = null;
            e32.t tVarB = i79.t.B((p69.j) ((p70.m) g51.r.C(bfVar2, bfVar2.L(b4Var2), new kf(2, b4Var3, cls, "", "58948420b964", i39, (byte) 23))), (p69.g) ((p70.m) g51.r.C(bfVar2, bfVar2.L(b4Var2), new i54.bq(1, b4Var3, cls, "", "a2e7cc62b2e1", i39, (byte) 11))), bfVar2);
            i74.z zVar = (i74.z) b4Var2.CM.getValue();
            if (zVar == null) {
                ctVarB5 = bfVar2.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final i74.b4 b4Var4 = b4Var2;
                final byte b44 = 0;
                jVar = new p69.j() { // from class: i74.b5
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var2 = p51.b2.B;
                        int i100 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i100 | 1);
                                bv.BK(bfVar, bVar, gVar, wVar, b4Var4, b1Var, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i100 | 1);
                                bv.BK(bfVar, bVar, gVar, wVar, b4Var4, b1Var, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var2;
                    }
                };
            } else {
                c68.b1 b1Var2 = b1Var;
                l01.b.D((p69.g) g51.r.C(bfVar2, bfVar2.N(b1Var2), new cq(b1Var2, (byte) 23)), bfVar2, 0);
                l01.m.G((p69.g) g51.r.C(bfVar2, bfVar2.L(b4Var2), new cm(b4Var2, (byte) 27)), bfVar2, 0);
                i3.b.K(b4Var2.CL, (p69.j) g51.r.C(bfVar2, g51.r.D(i24, 256), new cp(gVar, b)), bfVar2, 0);
                i62.cq cqVar = b4Var2.NZ().ordinal() != 0 ? new i62.cq(0, b4Var3, cls, "", "c8637e4d9412", i39, (byte) 15) : null;
                l01.b.B(cqVar != null, (p69.b) g51.r.C(bfVar2, bfVar2.L(cqVar), new h94.bh((p69.b) cqVar, (byte) 10)), bfVar2, 0);
                p69.b bVar2 = (p69.b) g51.r.C(bfVar2, bfVar2.L(b4Var2) | g51.r.D(i24, 32), new i54.bl(b4Var2, bVar, (byte) 24));
                Object objBV = bfVar2.BV();
                if (objBV == h9.l.B) {
                    objBV = d37.b5.F(bfVar2);
                }
                jh jhVar = (jh) objBV;
                f89.p.D(b4Var2.CK, jhVar, bfVar2, 48);
                boolean zP = k67.bc_.P(bfVar2);
                h11.b1.C(wVar, null, i9.k.G(10002951, new d44.dn(bVar2, cqVar, (byte) 11), bfVar2), i9.k.G(1807453414, new gb((Object) b4Var2, (Object) tVarB, zP, (byte) 17), bfVar2), i9.k.G(-690063419, new d51.cd(jhVar, (byte) 25), bfVar2), null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(1022359154, new t3((Object) wVar, zP, (Object) b4Var2, (Object) zVar, (byte) 11), bfVar2), bfVar2, ((i24 >> 9) & 14) | 28032, 3072, 8162);
            }
            ctVarB5.F = jVar;
        }
        bfVar2.C4();
        ctVarB5 = bfVar2.B5();
        if (ctVarB5 != null) {
            final i74.b4 b4Var5 = b4Var2;
            final byte b56 = 1;
            jVar = new p69.j() { // from class: i74.b5
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b56;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i100 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            bv.BK(bfVar, bVar, gVar, wVar, b4Var5, b1Var, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i100 | 1);
                            bv.BK(bfVar, bVar, gVar, wVar, b4Var5, b1Var, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var2;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void BL(j6.w wVar, boolean z, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar;
        j6.w wVar2;
        k41.c cVarH;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(-1569915491);
        int iBN = g51.d.BN(bfVar2, wVar, i, 4, g51.d.W(bfVar2, z, i, g51.d.G5(bfVar2, bVar, i, i)));
        if (g51.d.JF(bfVar2, iBN)) {
            if (z) {
                bfVar2.CD(-1453301542);
                cVarH = k41.d.G(k41.c.J, bVar, bfVar2, (iBN << 3) & 112);
                bfVar2.Z(false);
            } else {
                bfVar2.CD(-1453067616);
                bfVar2.Z(false);
                cVarH = k41.d.H(k41.c.J, bVar);
            }
            j6.s sVar = j6.s.CF;
            bfVar = bfVar2;
            g82.db.C(sVar, null, g82.bl.F(cVarH, null, false, bfVar2, 3), null, 0.0f, null, null, false, 0, null, null, false, false, null, bfVar, (iBN >> 6) & 14, 0, 32762);
            wVar2 = sVar;
        } else {
            bfVar = bfVar2;
            bfVar.C4();
            wVar2 = wVar;
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dt(bVar, z, wVar2, i, (byte) 16);
        }
    }

    public static final void BM(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1002009429);
        if (bfVar.C1(i != 0, i & 1)) {
            j6.l lVar = j6.c.JZ;
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, dn.H(sVar, 1.0f), dc.B(e4.q.B, lVar, bfVar, 48));
            g98.d dVar = g98.d.F.G3;
            j93.b3 b3Var = j93.b4.B;
            g98.j.D(dVar, null, null, g98.l.CJ, j93.b4.B(bfVar).B.BQ(), bfVar, 3120, 4);
            e4.q.F(dn.B2(sVar, 12.0f), bfVar);
            kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14261e, bfVar), new cj(1.0f, true), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131064);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h11.h(i, (byte) 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    public static final long BN(c55.b1 b1Var, long j, long j30) {
        long jMax;
        long jMin;
        int i;
        ArrayList arrayList = b1Var.B;
        int size = arrayList.size();
        int i24 = 0;
        long j60 = 0;
        while (i24 < size) {
            Object obj = arrayList.get(i24);
            i24++;
            c55.v vVar = (c55.v) obj;
            long jMin2 = (vVar == null || !((vVar instanceof c55.n) || (vVar instanceof c55.bb))) ? j30 : Math.min((2 * j30) + 1, 200000L);
            if (vVar == null) {
                jMax = Math.max(1L, vVar.C.length());
            } else if (vVar instanceof c55.b3) {
                jMax = ((long) (Math.abs(((c55.b3) vVar).L) / 18.0f)) + 1;
            } else if (vVar instanceof c55.b5) {
                ArrayList arrayList2 = ((c55.b5) vVar).M;
                int size2 = arrayList2.size();
                jMax = 0;
                int i39 = 0;
                while (i39 < size2) {
                    Object obj2 = arrayList2.get(i39);
                    i39++;
                    jMax += ((long) ((List) obj2).size()) + 1;
                }
            } else {
                jMax = Math.max(1L, vVar.C.length());
            }
            long j68 = jMax * j;
            if (vVar instanceof c55.b5) {
                jMin = ((long) ((c55.b5) vVar).M.size()) * jMin2;
            } else if (vVar instanceof c55.bb) {
                jMin = Math.min(jMin2, 128L);
            } else {
                jMin = 0;
                if (vVar instanceof c55.n) {
                    c55.n nVar = (c55.n) vVar;
                    if (nVar.M != null || nVar.N != null) {
                        jMin = Math.min(jMin2, 128L);
                    }
                }
            }
            long j90 = (jMin + j68) * 64;
            ArrayList arrayList3 = (ArrayList) p52.b2.BX(CB(vVar));
            int size3 = arrayList3.size();
            int i100 = 0;
            long jBN = 0;
            while (i100 < size3) {
                Object obj3 = arrayList3.get(i100);
                i100++;
                c55.b1 b1Var2 = (c55.b1) obj3;
                if (vVar instanceof c55.c) {
                    if (b1Var2 == ((c55.c) vVar).N) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                } else if (vVar instanceof c55.bf) {
                    i = 1;
                } else if ((vVar instanceof c55.p) && vVar.C.length() == 1) {
                    i = 1;
                    if (p79.x.CF("∏∐∑∫∬∭∮⋀⋁⋂⋃⨀⨁⨂⨄⨆", vVar.C, false)) {
                        i = 0;
                    }
                } else {
                    i = 0;
                }
                jBN += BN(b1Var2, j + ((long) i), jMin2);
            }
            j60 = j90 + jBN + j60;
        }
        return j60;
    }

    public static final String BP(String str, int i) {
        String strF8 = p79.x.F8(str, i);
        for (int iCQ = p79.x.CQ(strF8); -1 < iCQ; iCQ--) {
            if (!Character.isHighSurrogate(strF8.charAt(iCQ))) {
                return strF8.substring(0, iCQ + 1);
            }
        }
        return "";
    }

    public static final k3.l BQ(List list, float f, float f22, k3.l lVar) {
        lVar.Q();
        if (list.isEmpty()) {
            return lVar;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (((k2.d) list.get(0)).B >> 32)) * f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (((k2.d) list.get(0)).B & 4294967295L)) * f22;
        lVar.M(fIntBitsToFloat, fIntBitsToFloat2);
        int size = list.size();
        int i = 1;
        while (i < size) {
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (((k2.d) list.get(i)).B >> 32)) * f;
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (((k2.d) list.get(i)).B & 4294967295L)) * f22;
            lVar.P(fIntBitsToFloat, fIntBitsToFloat2, (fIntBitsToFloat + fIntBitsToFloat3) / 2.0f, (fIntBitsToFloat2 + fIntBitsToFloat4) / 2.0f);
            i++;
            fIntBitsToFloat2 = fIntBitsToFloat4;
            fIntBitsToFloat = fIntBitsToFloat3;
        }
        lVar.L(fIntBitsToFloat, fIntBitsToFloat2);
        return lVar;
    }

    public static final OkHttpClient BR(OkHttpClient okHttpClient, p80.j jVar, boolean z) {
        q20.bn bnVarC = okHttpClient.C();
        ArrayList arrayList = bnVarC.D;
        p52.b7.BG(arrayList, new cg((byte) 0), true);
        arrayList.add(0, cs.B);
        if (jVar != null) {
            bnVarC.B2 = q21.l.D(jVar.CF);
        }
        bnVarC.N = new i17.v(okHttpClient.M);
        bnVarC.L = false;
        bnVarC.M = false;
        bnVarC.H = z;
        return new OkHttpClient(bnVarC);
    }

    public static OkHttpClient BS(OkHttpClient okHttpClient) {
        return BR(okHttpClient, new p80.j(i13.bv.B), false);
    }

    public static final q14.f BT(q14.n nVar) {
        if (nVar instanceof q14.f) {
            return (q14.f) nVar;
        }
        return null;
    }

    public static final Boolean BV(q14.n nVar) {
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (b9Var.D()) {
            b9Var = null;
        }
        if (b9Var != null) {
            return q14.p.H(b9Var);
        }
        return null;
    }

    public static final Long BW(q14.n nVar) {
        Double dC3;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (b9Var.D()) {
            p80.n nVar2 = p80.n.CH;
            p80.n nVarG = p80.h.G(b9Var.B());
            dC3 = null;
            if (nVarG != null) {
                dC3 = Double.valueOf(nVarG.K());
            }
        } else {
            dC3 = C3(nVar);
        }
        if (dC3 == null) {
            return null;
        }
        if (Math.abs(dC3.doubleValue()) > 8.64E15d) {
            dC3 = null;
        }
        if (dC3 != null) {
            return Long.valueOf((long) dC3.doubleValue());
        }
        return null;
    }

    public static final q14.b4 BX(q14.n nVar) {
        if (nVar instanceof q14.b4) {
            return (q14.b4) nVar;
        }
        return null;
    }

    public static h88.cf BZ() {
        return f9.JX;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x010f  */
    public static final void C(i74.b4 b4Var, e32.t tVar, boolean z, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1341348639);
        int iBC = g51.d.BC(bfVar, z, i, g51.d.H7(bfVar, tVar, i, g51.d.F(bfVar, b4Var, i, i)));
        if (g51.d.JF(bfVar, iBC)) {
            j6.s sVar = j6.s.CF;
            byte b = 9;
            g51.h.B(bfVar, dn.H(sVar, 1.0f), dc.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.JZ, bfVar, 54));
            boolean z10 = false;
            if (!((Boolean) b4Var.K2.getValue()).booleanValue() && !b4Var.K0.C0()) {
                z10 = true;
            }
            long jB = z ? g86.d.C : o6.k.B(g86.d.C, 0.0f, 60.0f, 1);
            boolean zB = b4Var.CH.B();
            dh dhVar = dh.B;
            if (zB) {
                bfVar.CD(368528832);
                p69.b bVar = tVar.D;
                if (bVar != null) {
                    bfVar.CD(368606022);
                    cl.C(g98.w.B(g98.d.F.BK, bfVar, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142768, bfVar), z10, (p69.b) g51.r.C(bfVar, bfVar.L(bVar), new h94.bh(bVar, (byte) 11)), dhVar.C(sVar, 1.0f, true), null, null, jB, 0.0f, bfVar, 8, 352);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(368957221);
                    bfVar.Z(false);
                }
                cl.C(g98.w.B(g98.d.F.G0, bfVar, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14276b, bfVar), z10, tVar.C, dhVar.C(sVar, 1.0f, true), null, null, jB, 0.0f, bfVar, 8, 352);
                bfVar.Z(false);
            } else {
                bfVar.CD(369302437);
                bfVar.Z(false);
            }
            k9.d dVarB = g98.w.B(g98.d.F.F0, bfVar, 0);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142769, bfVar);
            j6.w wVarC = dhVar.C(sVar, 1.0f, true);
            if ((iBC & 112) != 32) {
                z8 = false;
                if ((iBC & 64) != 0 && bfVar.N(tVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            cl.C(dVarB, strS, z10, (p69.b) g51.r.C(bfVar, z8, new cv(tVar, b)), wVarC, null, null, jB, 0.0f, bfVar, 8, 352);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h98.r((Object) b4Var, (Object) tVar, z, i, (byte) 5);
        }
    }

    public static final Double C0(q14.n nVar) {
        String strB;
        Double dBL;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null || (strB = b9Var.B()) == null || (dBL = p79.b4.BL(strB)) == null || Math.abs(dBL.doubleValue()) > Double.MAX_VALUE) {
            return null;
        }
        return dBL;
    }

    public static final Integer C1(q14.n nVar) {
        Double dC0 = C0(nVar);
        if (dC0 == null) {
            return null;
        }
        if (Math.abs(dC0.doubleValue()) >= 1.0E9d) {
            dC0 = null;
        }
        if (dC0 != null) {
            return Integer.valueOf((int) dC0.doubleValue());
        }
        return null;
    }

    public static final Float C2(q14.n nVar) {
        Double dC0 = C0(nVar);
        if (dC0 != null) {
            return Float.valueOf((float) p76.v.H(dC0.doubleValue(), -20000.0d, 20000.0d));
        }
        return null;
    }

    public static final Double C3(q14.n nVar) {
        String strB;
        Double dBL;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (b9Var.D()) {
            b9Var = null;
        }
        if (b9Var == null || (strB = b9Var.B()) == null || (dBL = p79.b4.BL(strB)) == null || Math.abs(dBL.doubleValue()) > Double.MAX_VALUE) {
            return null;
        }
        return dBL;
    }

    public static final boolean C4(j2 j2Var) {
        if (!j2Var.B39()) {
            return false;
        }
        jb jbVar = j2Var.K0;
        j7 j7Var = jbVar instanceof j7 ? (j7) jbVar : null;
        return j7Var != null && j7Var.K2;
    }

    public static final String C5(q14.n nVar) {
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D() && p70.q.H(b9Var.B(), "null")) {
            b9Var = null;
        }
        if (b9Var != null) {
            return b9Var.B();
        }
        return null;
    }

    public static final Double C6(q14.n nVar) {
        Double dC0 = C0(nVar);
        if (dC0 != null) {
            return Double.valueOf(p76.v.H(dC0.doubleValue(), 0.0d, 1.0d));
        }
        return null;
    }

    public static final int C7(String str, int i) {
        int i24 = 0;
        int i39 = 0;
        int i100 = 0;
        while (i24 < str.length()) {
            int i101 = i100 + 1;
            if (Character.isDigit(str.charAt(i24))) {
                int i102 = i39 + 1;
                if (i39 == i) {
                    return i100;
                }
                i39 = i102;
            }
            i24++;
            i100 = i101;
        }
        return str.length();
    }

    public static final boolean C8(Map map, String str) {
        return p70.q.H(BV((q14.n) map.get(str)), Boolean.TRUE);
    }

    public static final Float C9(Map map, String str) {
        return C2((q14.n) map.get(str));
    }

    public static final ArrayList CB(c55.v vVar) {
        Iterable iterableS;
        List listT = p52.v.T(vVar.D, vVar.F);
        if (vVar instanceof c55.m) {
            c55.m mVar = (c55.m) vVar;
            iterableS = p52.v.T(mVar.L, mVar.M);
        } else if (vVar instanceof c55.bb) {
            c55.bb bbVar = (c55.bb) vVar;
            iterableS = p52.v.T(bbVar.L, bbVar.M);
        } else if (vVar instanceof c55.b5) {
            iterableS = p52.b3.B6(((c55.b5) vVar).M);
        } else if (vVar instanceof c55.c) {
            iterableS = p52.v.S(((c55.c) vVar).N);
        } else if (vVar instanceof c55.d) {
            iterableS = p52.v.S(((c55.d) vVar).L);
        } else if (vVar instanceof c55.f) {
            iterableS = p52.v.S(((c55.f) vVar).L);
        } else if (vVar instanceof c55.n) {
            iterableS = p52.v.S(((c55.n) vVar).L);
        } else if (vVar instanceof c55.p) {
            iterableS = p52.v.S(((c55.p) vVar).N);
        } else if (vVar instanceof c55.z) {
            iterableS = p52.v.S(((c55.z) vVar).L);
        } else if (vVar instanceof c55.b0) {
            iterableS = p52.v.S(((c55.b0) vVar).L);
        } else if (vVar instanceof c55.b6) {
            iterableS = p52.v.S(((c55.b6) vVar).L);
        } else if (vVar instanceof c55.b7) {
            iterableS = p52.v.S(((c55.b7) vVar).L);
        } else if (vVar instanceof c55.b9) {
            iterableS = p52.v.S(((c55.b9) vVar).L);
        } else if (vVar instanceof c55.bd) {
            iterableS = p52.v.S(((c55.bd) vVar).L);
        } else {
            iterableS = vVar instanceof c55.bf ? p52.v.S(((c55.bf) vVar).L) : p52.b9.CF;
        }
        return p52.b2.CZ(listT, iterableS);
    }

    public static final j6.w CC(j6.w wVar, dl dlVar, int i, h9.m mVar, int i24, int i39) {
        if ((i39 & 2) != 0) {
            i = 0;
        }
        boolean z = true;
        if ((((i24 & 112) ^ 48) <= 32 || !((h9.bf) mVar).L(dlVar)) && (i24 & 48) != 32) {
            z = false;
        }
        boolean z8 = true;
        if ((((i24 & 896) ^ 384) <= 256 || !((h9.bf) mVar).J(i)) && (i24 & 384) != 256) {
            z8 = false;
        }
        return CF(wVar, 0.0f, (p69.b) g51.r.C(mVar, z8 | z, new bt((byte) 0, i, dlVar)), mVar, i24 & 14, 1);
    }

    public static final j6.w CD(j6.w wVar, e6.b8 b8Var, float f, h9.m mVar, int i) {
        return CF(wVar, f, (p69.b) g51.r.C(mVar, ((h9.bf) mVar).L(b8Var), new f19.kt(b8Var, (byte) 13)), mVar, (i & 14) | ((i >> 3) & 112), 0);
    }

    public static final j6.w CF(j6.w wVar, float f, p69.b bVar, h9.m mVar, int i, int i24) {
        if ((i24 & 1) != 0) {
            f = 0.0f;
        }
        k9.d dVarB = g98.w.B(g98.d.F.BM, mVar, 0);
        j93.b3 b3Var = j93.b4.B;
        k3.s sVar = new k3.s(j93.b4.B(mVar).B.DR(), 5);
        float f22 = ((o6.h) h0.ct.N(k67.bc_.H(16.0f, mVar), new o6.h(16.0f))).CF;
        h9.bf bfVar = (h9.bf) mVar;
        boolean zH = bfVar.H(f22);
        boolean z = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.H(f)) && (i & 48) != 32) {
            z = false;
        }
        boolean z8 = zH | z;
        boolean z10 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.L(bVar)) && (i & 384) != 256) {
            z10 = false;
        }
        return k0.l.H(wVar, (p69.g) g51.r.C(bfVar, bfVar.N(dVarB) | z10 | z8 | bfVar.L(sVar), new b67(f22, f, bVar, dVarB, sVar)));
    }

    public static i52.b6 CG(Context context) {
        i52.b6 b6Var = i52.b6.H;
        if (b6Var != null) {
            return b6Var;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("app_prefs", 0);
        sharedPreferences.getClass();
        i52.b6 b6Var2 = new i52.b6(new i58.q(sharedPreferences));
        i52.b6.H = b6Var2;
        return b6Var2;
    }

    public static final float CH(q14.n nVar) {
        h87.b bVar = h87.b.JX;
        h87.b bVarC9 = bk.C9(nVar);
        if (bVarC9 == null) {
            return 0.0f;
        }
        Float f = bVarC9.B;
        if (f == null) {
            f = bVarC9.C;
        }
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public static final h70.b2 CJ(Intent intent, g74.b1 b1Var) {
        Object next;
        Object next2;
        String strQ = g28.c.Q(intent, "com.anthropic.claude.intent.extra.START_CHAT_CHAT_ID");
        String strQ2 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.START_CHAT_VOICE_ENTRY_SOURCE");
        String strQ3 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.START_CHAT_MODE");
        Iterator it = h70.b0.CN.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!p70.q.H(((h70.b0) next).name(), strQ3));
        h70.b0 b0Var = (h70.b0) next;
        if (b0Var == null) {
            b0Var = h70.b0.CF;
        }
        String str = null;
        if (strQ != null) {
            k32.cm cmVar = k32.cm.B;
            if (!k32.cm.C(strQ)) {
                strQ = null;
            }
            if (strQ == null) {
                strQ = null;
            }
            k32.bp bpVar = strQ != null ? new k32.bp(strQ) : null;
            if (bpVar != null) {
                str = bpVar.B;
            }
        }
        p52.d dVar = new p52.d(h70.b6.K0, (byte) 0);
        do {
            next2 = null;
            if (!dVar.hasNext()) {
                break;
            }
            next2 = dVar.next();
        } while (!p70.q.H(((h70.b6) next2).name(), strQ2));
        return new h70.b2(b0Var, 1, str, (String) null, false, (String) null, false, (h70.q) null, false, (String) null, (h70.b6) next2, g28.c.D(intent, "com.anthropic.claude.intent.extra.START_CHAT_CARRIES_ON_A_CALL", false), (Long) null, b1Var, (h70.b1) null, (h70.z) null, 103416);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    public static final h70.b2 CK(Uri uri, g74.b1 b1Var) {
        String string;
        String strX = g28.c.X(uri);
        if (strX == null || !g65.m.T(strX).equals(p52.v.S("new")) || (g65.m.X(strX, "claude", false) && p70.q.H(g65.m.S(strX), "code"))) {
            return null;
        }
        String strB5 = g65.m.B5(strX, "q");
        String strG = strB5 != null ? h70.h.G(strB5) : null;
        boolean z = strG != null;
        String strB6 = g65.m.B5(strX, "model");
        String strF8 = null;
        if (strB6 != null) {
            if (strB6.length() <= 0) {
                strB6 = null;
            }
            if (strB6 != null) {
                strF8 = p79.x.F8(strB6, 64);
            }
        }
        Set setD9 = p52.t.D9(new String[]{"true", "1"});
        String strB7 = g65.m.B5(strX, "reload_account");
        String lowerCase = null;
        if (strB7 != null) {
            lowerCase = strB7.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        boolean zBQ = p52.b2.BQ(setD9, lowerCase);
        String strB8 = g65.m.B5(strX, "utm_source");
        if (strB8 != null) {
            String strF9 = p79.x.F8(strB8, 64);
            StringBuilder sb = new StringBuilder();
            int length = strF9.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = strF9.charAt(i);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_' || cCharAt == '-') {
                    sb.append(cCharAt);
                }
            }
            string = sb.toString();
            if (string.length() <= 0) {
                string = null;
            }
        } else {
            string = null;
        }
        return new h70.b2(h70.b0.CF, 1, (String) null, strG, z, strF8, false, (h70.q) null, zBQ, string, (h70.b6) null, false, (Long) null, b1Var, (h70.b1) null, (h70.z) null, 113860);
    }

    public static final String CL(j2 j2Var, h9.m mVar) {
        g35.h hVar;
        if (j2Var.B39()) {
            hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1412f0);
        } else {
            jb jbVar = j2Var.K0;
            jd jdVarR8 = jbVar != null ? jbVar.R8() : null;
            if (j2Var.B39()) {
                jdVarR8 = null;
            }
            hVar = null;
            if (jdVarR8 != null) {
                hVar = new g35.h(jdVarR8.CF);
            }
        }
        h9.bf bfVar = (h9.bf) mVar;
        if (hVar == null) {
            bfVar.CD(515485481);
            bfVar.Z(false);
            return null;
        }
        bfVar.CD(515485482);
        String strS = g35.f.S(hVar.B, bfVar);
        bfVar.Z(false);
        return strS;
    }

    public static final p69.j CM(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        dm dmVar = (dm) bfVar.Q(m4.cm.V);
        ((fj) bfVar.Q(fk.B)).getClass();
        return (p69.j) g51.r.C(bfVar, bfVar.N(dmVar) | bfVar.L(null), new j4(dmVar, (byte) 0));
    }

    public static final n4.l CN(j2 j2Var, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        ((fj) bfVar.Q(fk.B)).getClass();
        bfVar.CD(104745316);
        n4.h hVar = new n4.h();
        bfVar.CD(-2002194193);
        k42.t sVar = j2Var.JZ;
        jb jbVar = j2Var.K0;
        if (jbVar instanceof j7) {
            g35.h hVar2 = ((j7) jbVar).K4;
            if (hVar2 != null) {
                sVar = new k42.s(hVar2, false);
            }
        } else if (!(jbVar instanceof j8) && !p70.q.H(jbVar, j9.CH) && jbVar != null) {
            o80.k.X();
            return null;
        }
        hVar.L(fg.BB(sVar, bfVar, 0));
        bfVar.Z(false);
        g35.h hVarLD = jbVar != null ? jbVar.LD() : null;
        if (hVarLD == null) {
            bfVar.CD(-1938399656);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1938399655);
            int i = hVarLD.B;
            hVar.K("\n\n");
            bfVar.CD(1054153308);
            bfVar.Z(false);
            hVar.K(d37.b5.Q(bfVar, -381636502, i, bfVar, false));
            bfVar.Z(false);
        }
        n4.l lVarT = hVar.T();
        bfVar.Z(false);
        return lVarT;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public static final String CP(d00.bg bgVar, boolean z, h9.m mVar, int i) {
        boolean z8;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        float fB = ((o6.d) bfVar.Q(m4.cm.H)).B();
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(bgVar)) {
            z8 = (i & 6) == 4;
        }
        if (((i & 112) ^ 48) <= 32 || !bfVar.M(z)) {
            z10 = (i & 48) == 32;
        }
        boolean zH = bfVar.H(fB) | z10 | z8;
        Object objBV = bfVar.BV();
        if (zH || objBV == h9.l.B) {
            objBV = h02.r.BT(bgVar, z, fB);
            bfVar.CQ(objBV);
        }
        return (String) objBV;
    }

    public static g51.n CQ() {
        return g51.p.B(i03.b4.class);
    }

    public static g51.n CR() {
        return g51.p.B(i64.f.class);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    public static final c72.bv CS(d27.d dVar, boolean z) {
        c72.bv bvVar;
        String strConcat;
        if ((dVar instanceof d27.b) && ((d27.b) dVar).CF == 413) {
            bvVar = new c72.bv(12, c72.b.K(dVar), false, "request_entity_too_large_413");
        } else if (dVar instanceof d27.c) {
            d27.c cVar = (d27.c) dVar;
            if (g59.q.S(cVar.B) != null || g59.q.L(cVar.B)) {
                Throwable th = cVar.B;
                if (g59.q.S(th) != null) {
                    strConcat = "local_file_missing";
                } else {
                    String strT = g59.q.T(th);
                    strConcat = strT != null ? "LocalSourceUnavailableException.".concat(strT) : "error_file_access_denied";
                }
                bvVar = new c72.bv(12, "client_error", false, strConcat);
            } else {
                bvVar = new c72.bv(dVar);
            }
        } else {
            bvVar = new c72.bv(dVar);
        }
        return (!p70.q.H(bvVar.B, "network") || z) ? bvVar : c72.bv.B38(bvVar, null, "suspended_in_background", null, 13);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0203  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2  */
    public static final i42.b1 CT(byte[] bArr, long j, String str, String str2) {
        long j30;
        long j60;
        Object objPrevious;
        String strP;
        boolean z;
        boolean zEquals;
        i40.m mVar = new i40.m(new i40.k(bArr, 0, bArr.length));
        b10.l lVar = mVar.F;
        if (lVar != null && lVar.CG == 35) {
            p99.d.B3("Failed requirement.");
            return null;
        }
        long jMax = Math.max(mVar.K, 16384L);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = mVar.J;
        int size = arrayList2.size();
        i40.g gVar = null;
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = arrayList2.get(i);
            i++;
            i40.k kVar = (i40.k) obj;
            i40.g gVar2 = new i40.g();
            gVar2.G = "";
            gVar2.H = "";
            while (true) {
                Integer numD = kVar.D();
                if (numD == null) {
                    break;
                }
                int iIntValue = numD.intValue();
                if (iIntValue == 1) {
                    gVar2.B = kVar.G;
                } else if (iIntValue == 2) {
                    gVar2.C = kVar.G;
                } else if (iIntValue == 3) {
                    gVar2.D = kVar.G;
                } else if (iIntValue == 4) {
                    gVar2.F = kVar.G != 0;
                } else if (iIntValue == 7) {
                    gVar2.G = kVar.C();
                } else if (iIntValue == 8) {
                    gVar2.H = kVar.C();
                }
            }
            if (gVar2.F && gVar2.G.length() != 0 && !p79.b5.C5(gVar2.G, "/dev/", false)) {
                i40.g gVar3 = (i40.g) p52.b2.CF(arrayList);
                if (gVar3 == null || !gVar3.G.equals(gVar2.G)) {
                    gVar3 = null;
                }
                if (gVar2.H.length() != 0) {
                    zEquals = gVar2.H.equals(gVar3 != null ? gVar3.H : null);
                } else if (gVar != null) {
                    long j68 = gVar2.B;
                    if (j68 >= gVar.C) {
                        long j90 = gVar2.D;
                        long j100 = gVar.D;
                        if (j90 >= j100) {
                            zEquals = true;
                            if (Math.abs((j68 - gVar.B) - (j90 - j100)) > jMax) {
                                zEquals = false;
                            }
                        } else {
                            zEquals = false;
                        }
                    } else {
                        zEquals = false;
                    }
                } else {
                    zEquals = false;
                }
                if (gVar3 != null && zEquals) {
                    gVar3.C = Math.max(gVar3.C, gVar2.C);
                } else if (gVar2.H.length() > 0) {
                    arrayList.add(gVar2);
                }
                gVar = gVar2;
            }
        }
        TreeSet treeSet = new TreeSet();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList3 = mVar.H;
        ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
        int size2 = arrayList3.size();
        int i24 = 0;
        while (true) {
            j30 = mVar.C;
            j60 = mVar.B;
            if (i24 >= size2) {
                break;
            }
            Object obj2 = arrayList3.get(i24);
            i24++;
            i40.k kVar2 = (i40.k) obj2;
            ArrayList arrayList5 = new ArrayList();
            String strC = "";
            long j101 = 0;
            while (true) {
                Integer numD2 = kVar2.D();
                if (numD2 == null) {
                    break;
                }
                int iIntValue2 = numD2.intValue();
                if (iIntValue2 == 1) {
                    j101 = kVar2.G;
                } else if (iIntValue2 == 2) {
                    strC = kVar2.C();
                } else if (iIntValue2 == 4) {
                    i40.k kVarB = kVar2.B();
                    String strC2 = "";
                    String strC3 = "";
                    String strC4 = "";
                    long j102 = 0;
                    long j103 = 0;
                    while (true) {
                        Integer numD3 = kVarB.D();
                        if (numD3 == null) {
                            break;
                        }
                        int iIntValue3 = numD3.intValue();
                        if (iIntValue3 == 1) {
                            j103 = kVarB.G;
                        } else if (iIntValue3 == 2) {
                            j102 = kVarB.G;
                        } else if (iIntValue3 == 4) {
                            strC4 = kVarB.C();
                        } else if (iIntValue3 == 6) {
                            strC2 = kVarB.C();
                        } else if (iIntValue3 == 8) {
                            strC3 = kVarB.C();
                        }
                    }
                    i42.n nVar = null;
                    if ((i40.j.B.H(strC2) || (p79.b5.C5(strC2, "<anonymous", false) && strC4.length() > 0)) && !p79.b5.BW(strC2, "libart.so", false)) {
                        treeSet.add(Long.valueOf(j102));
                        String str3 = strC4;
                        nVar = new i42.n(null, str3);
                        nVar.K = strC2;
                        nVar.L = "0x".concat(kq.BK(j102, 16));
                        nVar.N = true;
                        if (strC3.length() > 0 && j102 >= j103) {
                            nVar.Q = "0x".concat(kq.BK(j102 - j103, 16));
                        }
                        if (p79.b5.C5(str3, str, false)) {
                            z = true;
                        } else {
                            z = false;
                            if (str2 != null && p79.b5.C5(strC2, str2, false)) {
                                z = true;
                            }
                        }
                        nVar.G = Boolean.valueOf(z);
                    }
                    if (nVar != null) {
                        arrayList5.add(nVar);
                    }
                }
            }
            sb.append(strC);
            sb.append('\n');
            if (j101 == j60) {
                strC = "main";
            }
            long j104 = j101;
            i42.b2 b2Var = new i42.b2(j104, strC, new i42.bb(new p52.bn(arrayList5), false));
            if (j104 == j60) {
                b2Var.J = Boolean.TRUE;
            }
            if (j101 == j30) {
                b2Var.G = Boolean.TRUE;
            }
            arrayList4.add(b2Var);
        }
        Long lValueOf = Long.valueOf(j30);
        ListIterator listIterator = arrayList4.listIterator(arrayList4.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (!p70.q.H(((i42.b2) objPrevious).G, Boolean.TRUE));
        i42.b2 b2Var2 = (i42.b2) objPrevious;
        i42.b1 b1VarB = i40.j.B(j, mVar.F, 6, lValueOf, b2Var2 != null ? b2Var2.D : null);
        String str4 = "pid = " + j60 + " (" + p52.b2.C9(mVar.D, " ", null, null, null, 62) + ")";
        String str5 = mVar.G;
        if (lVar == null) {
            strP = "Fatal exit ".concat(str4);
        } else {
            String strConcat = str5.length() != 0 ? str5.concat(": ") : "";
            String str6 = (String) lVar.CH;
            int i39 = lVar.CG;
            String str7 = (String) lVar.CK;
            Integer num = (Integer) lVar.CJ;
            StringBuilder sb2 = new StringBuilder(strConcat);
            sb2.append("Fatal signal ");
            sb2.append(str6);
            sb2.append(" (");
            sb2.append(i39);
            sb2.append("), ");
            sb2.append(str7);
            sb2.append(" (");
            sb2.append(num);
            strP = ss.P(sb2, "), ", str4);
        }
        b1VarB.H = strP;
        i40.j.C(b1VarB, str5);
        b1VarB.L = arrayList4;
        b1VarB.S = sb;
        ArrayList arrayList6 = new ArrayList();
        int size3 = arrayList.size();
        int i100 = 0;
        while (i100 < size3) {
            Object obj3 = arrayList.get(i100);
            i100++;
            i40.g gVar4 = (i40.g) obj3;
            long j105 = gVar4.B;
            Long l = (Long) treeSet.ceiling(Long.valueOf(j105));
            if (l != null) {
                long jLongValue = l.longValue();
                long j106 = gVar4.C - j105;
                long j107 = jLongValue - j105;
                if (0 <= j107 && j107 < j106) {
                    arrayList6.add(obj3);
                }
            }
        }
        ArrayList arrayList7 = new ArrayList(p52.b3.B5(arrayList6, 10));
        int size4 = arrayList6.size();
        int i101 = 0;
        while (i101 < size4) {
            Object obj4 = arrayList6.get(i101);
            i101++;
            i40.g gVar5 = (i40.g) obj4;
            String str8 = gVar5.H;
            long j108 = gVar5.B;
            arrayList7.add(new i42.q(str8, gVar5.G, Long.valueOf(j108), Long.valueOf(gVar5.C - j108), 16));
        }
        b1VarB.R = arrayList7;
        i42.b1 b1VarCQ = bs.CQ(b1VarB);
        if (b1VarCQ != null) {
            return b1VarCQ;
        }
        p99.d.Q("Required value was null.");
        return null;
    }

    public static final String CV(String str) {
        return (str == null || str.equals("file")) ? "video" : "video_".concat(str);
    }

    public static final long CW(c55.b1 b1Var, int i) {
        List listS = p52.v.S(b1Var);
        long j = 0;
        long j30 = 0;
        int size = 0;
        while (!listS.isEmpty() && j <= 200000) {
            ArrayList arrayList = new ArrayList();
            Iterator it = listS.iterator();
            while (it.hasNext()) {
                p52.b7.BB(arrayList, ((c55.b1) it.next()).B);
            }
            size += listS.size() + arrayList.size();
            if (size > i) {
                return Long.MAX_VALUE;
            }
            j30++;
            long size2 = listS.size();
            int size3 = arrayList.size();
            int i24 = 0;
            long j60 = 0;
            while (i24 < size3) {
                Object obj = arrayList.get(i24);
                i24++;
                c55.v vVar = (c55.v) obj;
                long jAbs = 0;
                if (vVar instanceof c55.b3) {
                    jAbs = (long) (Math.abs(((c55.b3) vVar).L) / 18.0f);
                    if (jAbs > 200000) {
                        jAbs = 200000;
                    }
                }
                j60 += jAbs + 1;
            }
            j += (j60 + size2) * j30 * j30;
            ArrayList arrayList2 = new ArrayList();
            int size4 = arrayList.size();
            int i39 = 0;
            while (i39 < size4) {
                Object obj2 = arrayList.get(i39);
                i39++;
                p52.b7.BB(arrayList2, CB((c55.v) obj2));
            }
            listS = p52.b2.BX(arrayList2);
        }
        return j;
    }

    public static final q20.br CX(q20.br brVar) {
        q20.bv bvVar = brVar.F;
        if (bvVar == null) {
            return brVar;
        }
        q20.bq bqVarB = brVar.B();
        bqVarB.D(brVar.C, new i13.bz(bvVar));
        return new q20.br(bqVarB);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0044  */
    /* JADX WARN: Code duplicated, block: B:14:0x008a  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9 A[SYNTHETIC] */
    public static final void D(int i, int i24, long j, h9.m mVar, j6.w wVar, String str, n4.bs bsVar) {
        String strB0;
        int[] iArrC;
        ArrayList arrayList;
        Iterator it;
        int iNextInt;
        int i39;
        int i100;
        int i101;
        Object obj;
        j6.w wVar2 = wVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1305511377);
        int iC5 = g51.d.C5(bfVar, wVar, i, i24, g51.d.B9(bfVar, j, i, g51.d.V(bfVar, bsVar, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            if ((i24 & 8) != 0) {
                wVar2 = j6.s.CF;
            }
            boolean zD = g51.r.D(iC5, 4);
            Object objBV = bfVar.BV();
            if (zD) {
                strB0 = k33.t.B0(str);
                p70.p pVar = new p70.p(3);
                pVar.B(0);
                int[] iArrB = h95.g.B.B(strB0);
                int i102 = pVar.C;
                pVar.C = i102 + 1;
                pVar.D[i102] = iArrB;
                pVar.B(strB0.length());
                iArrC = pVar.C();
                p76.n nVar = new p76.n(1, iArrC.length - 1, 1);
                arrayList = new ArrayList(p52.b3.B5(nVar, 10));
                it = nVar.iterator();
                while (((p76.m) it).CH) {
                    iNextInt = ((p52.bh) it).nextInt();
                    i39 = iArrC[iNextInt - 1];
                    i100 = iArrC[iNextInt];
                    if (iNextInt > 1) {
                        i39++;
                    }
                    if (iNextInt < iArrC.length - 1) {
                        i101 = i100 - 1;
                        if (strB0.charAt(i101) != '\n') {
                            i101 = i100;
                        }
                    } else {
                        i101 = i100;
                    }
                    if (i101 < i39) {
                        i101 = i39;
                    }
                    arrayList.add(strB0.substring(i39, i101));
                }
                bfVar.CQ(arrayList);
                obj = arrayList;
            } else {
                obj = objBV;
                if (objBV == h9.l.B) {
                    strB0 = k33.t.B0(str);
                    p70.p pVar2 = new p70.p(3);
                    pVar2.B(0);
                    int[] iArrB2 = h95.g.B.B(strB0);
                    int i103 = pVar2.C;
                    pVar2.C = i103 + 1;
                    pVar2.D[i103] = iArrB2;
                    pVar2.B(strB0.length());
                    iArrC = pVar2.C();
                    p76.n nVar2 = new p76.n(1, iArrC.length - 1, 1);
                    arrayList = new ArrayList(p52.b3.B5(nVar2, 10));
                    it = nVar2.iterator();
                    while (((p76.m) it).CH) {
                        iNextInt = ((p52.bh) it).nextInt();
                        i39 = iArrC[iNextInt - 1];
                        i100 = iArrC[iNextInt];
                        if (iNextInt > 1 && strB0.charAt(i39) == '\n' && strB0.charAt(i39 - 1) != '\n') {
                            i39++;
                        }
                        if (iNextInt < iArrC.length - 1) {
                            i101 = i100 - 1;
                            if (strB0.charAt(i101) != '\n') {
                                i101 = i100;
                            }
                        } else {
                            i101 = i100;
                        }
                        if (i101 < i39) {
                            i101 = i39;
                        }
                        arrayList.add(strB0.substring(i39, i101));
                    }
                    bfVar.CQ(arrayList);
                    obj = arrayList;
                }
            }
            List list = (List) obj;
            if (list.size() == 1) {
                bfVar.CD(1561394133);
                j93.bh.B((String) p52.b2.D7(list), wVar2, j, null, 0, 0, null, bsVar, bfVar, (iC5 & 896) | ((iC5 >> 6) & 112) | ((iC5 << 18) & 29360128), 120);
                bfVar.Z(false);
            } else {
                bfVar.CD(1561497983);
                Iterator itM = d55.fc.M(bfVar, wVar2, e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0), 1224818461, list);
                while (itM.hasNext()) {
                    j93.bh.B((String) itM.next(), null, j, null, 0, 0, null, bsVar, bfVar, (iC5 & 896) | ((iC5 << 18) & 29360128), 122);
                }
                h0.ct.B5(bfVar, false, true, false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e18.g(str, bsVar, j, wVar2, i, i24, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    public static final void F(final String str, final int i, final j6.w wVar, final long j, final o5.m mVar, final boolean z, final int i24, final n4.bs bsVar, final p69.g gVar, h9.m mVar2, final int i39, final int i100) {
        int i101;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(877515778);
        int i102 = i39;
        if ((i39 & 6) == 0) {
            i102 = (bfVar.L(str) ? 4 : 2) | i39;
        }
        if ((i39 & 48) == 0) {
            i102 |= bfVar.J(i) ? 32 : 16;
        }
        int i103 = i100 & 4;
        if (i103 != 0) {
            i102 |= 384;
        } else if ((i39 & 384) == 0) {
            i102 |= bfVar.L(wVar) ? 256 : 128;
        }
        int i104 = i100 & 8;
        if (i104 != 0) {
            i102 |= 3072;
        } else if ((i39 & 3072) == 0) {
            i102 |= bfVar.K(j) ? 2048 : 1024;
        }
        int i105 = i100 & 16;
        if (i105 != 0) {
            i102 |= 24576;
        } else if ((i39 & 24576) == 0) {
            i102 |= bfVar.L(mVar) ? 16384 : 8192;
        }
        int i106 = i100 & 32;
        if (i106 != 0) {
            i102 |= 196608;
        } else if ((196608 & i39) == 0) {
            i102 |= bfVar.M(z) ? 131072 : 65536;
        }
        if ((1572864 & i39) == 0) {
            i102 |= bfVar.J(i24) ? 1048576 : 524288;
        }
        if ((12582912 & i39) == 0) {
            if ((i100 & 128) == 0) {
                i101 = bfVar.L(bsVar) ? 8388608 : 4194304;
            }
            i102 |= i101;
        }
        int i107 = i100 & 256;
        if (i107 != 0) {
            i102 |= 100663296;
        } else if ((100663296 & i39) == 0) {
            i102 |= bfVar.N(gVar) ? 67108864 : 33554432;
        }
        if (bfVar.C1((38347923 & i102) != 38347922, i102 & 1)) {
            bfVar.C6();
            if ((i39 & 1) == 0 || bfVar.BC()) {
                if (i103 != 0) {
                    wVar = j6.s.CF;
                }
                if (i104 != 0) {
                    j = k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
                }
                if (i105 != 0) {
                    mVar = null;
                }
                if (i106 != 0) {
                    z = true;
                }
                if ((i100 & 128) != 0) {
                    bsVar = (n4.bs) bfVar.Q(kt.B);
                    i102 &= -29360129;
                }
                if (i107 != 0) {
                    gVar = null;
                }
            } else {
                bfVar.C4();
                if ((i100 & 128) != 0) {
                    i102 &= -29360129;
                }
            }
            bfVar.B0();
            bz.S(str, i, wVar, j, mVar, z, i24, bsVar, gVar, bfVar, i102 & 268435454);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h18.d
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i39 | 1);
                    bv.F(str, i, wVar, j, mVar, z, i24, bsVar, gVar, (h9.m) obj, iC2, i100);
                    return b2.B;
                }
            };
        }
    }

    public static final void G(final n4.l lVar, final int i, final j6.w wVar, final long j, final boolean z, final int i24, final n4.bs bsVar, final p69.g gVar, h9.m mVar, final int i39, final int i100) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-964584326);
        int iH0 = g51.d.H0(bfVar, gVar, i39, i100, g51.d.DZ(bfVar, bsVar, i39, i100, g51.d.DL(bfVar, i24, i39, i100, g51.d.D6(bfVar, z, i39, i100, g51.d.CN(bfVar, null, i39, i100, g51.d.C4(bfVar, j, i39, i100, g51.d.BN(bfVar, wVar, i39, i100, g51.d.S(bfVar, i, i39, g51.d.F(bfVar, lVar, i39, i39)))))))));
        if (g51.d.J7(bfVar, iH0)) {
            bfVar.C6();
            if ((i39 & 1) == 0 || bfVar.BC()) {
                if ((i100 & 4) != 0) {
                    wVar = j6.s.CF;
                }
                if ((i100 & 8) != 0) {
                    j = k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
                }
                if ((i100 & 256) != 0) {
                    gVar = (p69.g) g51.r.C(bfVar, false, new k9((byte) 14));
                }
                z = true;
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            bz.T(lVar, i, wVar, j, z, i24, bsVar, gVar, bfVar, iH0 & 268435454);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h18.c
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i39 | 1);
                    bv.G(lVar, i, wVar, j, z, i24, bsVar, gVar, (h9.m) obj, iC2, i100);
                    return b2.B;
                }
            };
        }
    }

    public static final void H(String str, String str2, p69.b bVar, p69.b bVar2, j6.w wVar, j6.w wVar2, jh jhVar, p69.k kVar, i9.d dVar, h9.m mVar, int i, int i24) {
        boolean zM;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-695174851);
        byte b = 0;
        int iH1 = g51.d.H1(bfVar, dVar, i, g51.d.H0(bfVar, kVar, i, i24, g51.d.F5(bfVar, false, i, i24, g51.d.DM(bfVar, jhVar, i, i24, g51.d.D5(bfVar, wVar2, i, i24, g51.d.CN(bfVar, wVar, i, i24, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))))))));
        if (g51.d.J4(bfVar, iH1)) {
            int i39 = i24 & 32;
            j6.s sVar = j6.s.CF;
            if (i39 != 0) {
                wVar2 = sVar;
            }
            c6 c6VarBS = h9.j.BS(bVar, bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(k2.f.G);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV2;
            h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, false, new n4(b2Var, (byte) 3)));
            boolean z = ((l4.c) bfVar.Q(m4.cm.M)).B() == 1;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = d37.b5.V(bfVar);
            }
            c5 c5Var = (c5) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = d37.b5.V(bfVar);
            }
            c5 c5Var2 = (c5) objBV4;
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = new h07.bp();
                bfVar.CQ(objBV5);
            }
            h07.bp bpVar = (h07.bp) objBV5;
            bfVar.C8(1951905742, bfVar.BK(Boolean.valueOf(z), Boolean.valueOf(c5Var.B())));
            if (z) {
                bfVar.CD(1951908498);
                zM = k67.bc_.M(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(379622531);
                bfVar.Z(false);
                zM = false;
            }
            k1.b2 b2VarB7 = k51.b4.B7(zM, (p69.g) g51.r.C(bfVar, bfVar.N(bpVar), new h07.bm(c5Var, bpVar)), bfVar, 0, 0);
            bfVar.Z(false);
            h9.j.L(bfVar, Boolean.valueOf(z), (p69.j) g51.r.C(bfVar, bfVar.M(z), new f92.gc(z, c5Var2, b2Var, (byte) 25)));
            j93.b3 b3Var = j93.b4.B;
            j93.b4.B(bfVar).B.F3();
            float f = ((Boolean) bfVar.Q(h07.bv.B)).booleanValue() ? 1.0f : 0.8f;
            j6.w wVarF = dn.F(wVar, 1.0f);
            bfVar.CD(1951929925);
            bfVar.Z(false);
            j6.w wVarC = n1.x.C(wVarF.TS(sVar).TS(c5Var.C), false, (p69.g) g51.r.C(bfVar, g51.r.D(iH1, 32), new h0.cs(str2, (byte) 22)));
            j6.m mVar2 = j6.c.CF;
            g51.h.B(bfVar, wVarC, e4.z.D(mVar2, false));
            j6.w wVarF2 = dn.F(sVar, 1.0f);
            WeakHashMap weakHashMap = e4.f4.B4;
            j6.w wVarG = k0.l.G(e4.q.BM(wVarF2, e4.cx.F(bfVar).B), (p69.g) g51.r.C(bfVar, bfVar.H(f) | g51.r.D(iH1, 2048), new f44.bv(f, bVar2)));
            boolean zL = bfVar.L(c6VarBS);
            Object objBV6 = bfVar.BV();
            if (zL || objBV6 == bsVar) {
                objBV6 = new cg6(c6VarBS, (byte) 3);
                bfVar.CQ(objBV6);
            }
            e4.z.B(k1.d.F(k1.d.H(l8.bd.C(wVarG, p51.b2.B, (PointerInputEventHandler) objBV6), b2VarB7).TS(c5Var2.C), (p69.g) g51.r.C(bfVar, bfVar.N(bpVar), new h07.bm(bpVar, c5Var2))).TS(k1.b7.CF), bfVar, 0);
            g51.h.B(bfVar, k3.k.S(e4.q.BM(dn.F(sVar, 1.0f), new ds(e4.cx.F(bfVar).J, e4.cx.F(bfVar).C)), (p69.g) g51.r.C(bfVar, g51.r.D(iH1, 8390656), new h02.j(bVar2, (byte) 5))), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            h9.j.C(fm.B.B(null), i9.k.G(1513062145, new f27.bj(str, bVar, bVar2, b2Var, wVar2, kVar, false, (byte) 14), bfVar), bfVar, 48);
            g51.h.B(bfVar, e4.q.BB(new cj(1.0f, true), 24.0f, 0.0f, 24.0f, 24.0f, 2), e4.z.D(mVar2, false));
            dVar.invoke((p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS), new mx(c6Var, c6VarBS, (byte) 23)), bfVar, Integer.valueOf((iH1 >> 24) & 112));
            if (jhVar != null) {
                bfVar.CD(-84284448);
                int i100 = (iH1 >> 18) & 14;
                h16.n.B(jhVar, m1.x.R(e4.b3.B.B(sVar, j6.c.CN), (p69.g) g51.r.C(bfVar, false, new h07.bn(c6Var, b))), null, null, null, false, bfVar, i100, 60);
                h14.d2.B(jhVar, bfVar, i100);
                bfVar.Z(false);
            } else {
                bfVar.CD(-83847193);
                bfVar.Z(false);
            }
            h0.ct.B5(bfVar, true, true, true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p9(str, str2, bVar, bVar2, wVar, wVar2, jhVar, kVar, dVar, i, i24);
        }
    }

    public static final void J(i74.z zVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1341444047);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, zVar, i, i))) {
            g51.h.B(bfVar, j6.s.CF, e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            e4.b7 b7Var = e4.b7.B;
            byte b = 1;
            d2.cc ccVarJ = d2.c5.J(null, 0.01f, 1);
            i9.d dVar = bb.C;
            if (dVar == null) {
                dVar = new i9.d(-74290013, new h95.j((byte) 14), false);
                bb.C = dVar;
            }
            d2.r.L(b7Var, true, null, ccVarJ, null, null, dVar, bfVar, 1575990, 26);
            d2.r.L(b7Var, true, null, d2.c5.J(null, 0.01f, 1).B(d2.c5.W((p69.g) g51.r.C(bfVar, false, new i74.b6(b)), 1)), null, null, i9.k.G(-1620026164, new i74.v(zVar, (byte) 2), bfVar), bfVar, 1575990, 26);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fc(zVar, i, (byte) 25);
        }
    }

    public static final void K(e81.bd bdVar, p69.b bVar, j6.w wVar, boolean z, h9.m mVar, int i) {
        String strQ;
        String strT;
        String str = bdVar.JZ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2001789511);
        int iC6 = g51.d.C6(bfVar, z, i, 0, g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, bdVar, i, i))));
        if (g51.d.JC(bfVar, iC6)) {
            if (str == null) {
                strQ = d37.b5.Q(bfVar, -425622688, R.string._0_resource_name_obfuscated_res_0x7f1417c5, bfVar, false);
            } else {
                bfVar.CD(-425623184);
                bfVar.Z(false);
                strQ = str;
            }
            if (str == null) {
                bfVar.CD(-425613940);
                bfVar.Z(false);
                strT = strQ;
            } else {
                bfVar.CD(-425613526);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1417c4, new Object[]{strQ}, bfVar);
                bfVar.Z(false);
            }
            h48.bf.D(false, bVar, wVar, null, null, null, null, null, null, null, null, null, false, 0, i9.k.G(1369640818, new t3(z, (Object) strQ, (Object) strT, (Object) bdVar, (byte) 8), bfVar), bfVar, (iC6 & 112) | 6 | (iC6 & 896), 24576, 16376);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bh6((Object) bdVar, (Object) bVar, (Object) wVar, z, i, (byte) 23);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    public static final void L(String str, g3.w wVar, boolean z, boolean z8, p69.b bVar, p69.b bVar2, p69.b bVar3, g90.d4 d4Var, String str2, boolean z10, p69.j jVar, h9.m mVar, int i, int i24) {
        boolean z11;
        String strQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(150833968);
        int iG4 = g51.d.G4(bfVar, z10, i, 0, g51.d.FM(bfVar, str2, i, 0, g51.d.F4(bfVar, d4Var, i, 0, g51.d.GR(bfVar, bVar3, i, 0, g51.d.GM(bfVar, bVar2, i, g51.d.GJ(bfVar, bVar, i, g51.d.BV(bfVar, z8, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, wVar, i, g51.d.F(bfVar, str, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.N(jVar) ? 4 : 2);
        }
        if ((306783379 & iG4) == 306783378) {
            z11 = (i39 & 3) != 2;
        }
        if (bfVar.C1(z11, iG4 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV;
            boolean z12 = true;
            if (!z10 && z) {
                z12 = false;
            }
            if (str2 == null) {
                strQ = d37.b5.Q(bfVar, -1077422469, R.string._0_resource_name_obfuscated_res_0x7f141a86, bfVar, false);
            } else {
                bfVar.CD(-1077422717);
                bfVar.Z(false);
                strQ = str2;
            }
            c4.B(bVar2, strQ, null, g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141a84, new Object[]{str}, bfVar), null, z8, false, false, null, d4Var != null ? g90.cq.B() : 0.0f, 0, 0.0f, dv.BN(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412f2, bfVar), false, z, null, bVar, bfVar, 10), i9.k.G(-385712893, new fp((Object) d4Var, z, (Object) bVar, z8, (Object) bVar3, (Object) b2Var, (byte) 10), bfVar), i9.k.G(-1435084894, new d56.l(str2, b2Var, d4Var, wVar, z12, z10, jVar), bfVar), bfVar, ((iG4 >> 15) & 14) | 1572864 | ((iG4 << 6) & 458752), 1769472, 15252);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new lr(str, wVar, z, z8, bVar, bVar2, bVar3, d4Var, str2, z10, jVar, i, i24);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void M(String str, final p69.b bVar, p69.g gVar, final com.anthropic.claude.project.details.custominstructions.g gVar2, String str2, c68.b1 b1Var, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-215419825);
        int iHN = g51.d.HN(bfVar, b1Var, i, i24, g51.d.CN(bfVar, str2, i, i24, g51.d.BT(bfVar, gVar2, i, g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))));
        if (g51.d.J5(bfVar, iHN)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 16) != 0) {
                    str2 = null;
                }
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
            } else {
                bfVar.C4();
            }
            int i39 = iHN & (-458753);
            bfVar.B0();
            c68.b1 b1Var2 = b1Var;
            Class cls = null;
            Object[] objArr = 0;
            l01.b.D((p69.g) g51.r.C(bfVar, bfVar.N(b1Var2), new cq(b1Var2, (byte) 24)), bfVar, 0);
            g3.w wVar = gVar2.CL;
            boolean z = gVar2.NZ() != i76.b.CG;
            boolean z8 = gVar2.NZ() != i76.b.CH;
            p69.b bVar2 = (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(i39, 2048), new i75.cf(0, gVar2, cls, "", "4249e62d1d22", 0, (byte) 3)));
            boolean zD = g51.r.D(i39, 2080);
            final Object[] objArr2 = objArr == true ? 1 : 0;
            final byte b = 1;
            L(str, wVar, z, z8, bVar2, (p69.b) g51.r.C(bfVar, zD, new p69.b() { // from class: i76.h
                @Override // p69.b
                public final Object invoke() {
                    byte b44 = objArr2;
                    b2 b2Var = b2.B;
                    p69.b bVar3 = bVar;
                    com.anthropic.claude.project.details.custominstructions.g gVar3 = gVar2;
                    switch (b44) {
                        case 0:
                            gVar3.JX = 2;
                            if (gVar3.JZ.F()) {
                                bVar3.invoke();
                            }
                            break;
                        default:
                            gVar3.JX = 3;
                            if (gVar3.JZ.F()) {
                                bVar3.invoke();
                            }
                            break;
                    }
                    return b2Var;
                }
            }), (p69.b) g51.r.C(bfVar, g51.r.D(i39, 2080), new p69.b() { // from class: i76.h
                @Override // p69.b
                public final Object invoke() {
                    byte b44 = b;
                    b2 b2Var = b2.B;
                    p69.b bVar3 = bVar;
                    com.anthropic.claude.project.details.custominstructions.g gVar3 = gVar2;
                    switch (b44) {
                        case 0:
                            gVar3.JX = 2;
                            if (gVar3.JZ.F()) {
                                bVar3.invoke();
                            }
                            break;
                        default:
                            gVar3.JX = 3;
                            if (gVar3.JZ.F()) {
                                bVar3.invoke();
                            }
                            break;
                    }
                    return b2Var;
                }
            }), gVar2.K0, str2, gVar2.NZ() == i76.b.CF, i9.k.G(-493959621, new d6(gVar2, bVar, gVar, (byte) 8), bfVar), bfVar, (i39 & 14) | ((i39 << 12) & 234881024), 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new v(str, bVar, gVar, gVar2, str2, b1Var, i, i24);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    public static final void N(final d00.bc_ bc_Var, final j6.w wVar, final c26.v vVar, h9.m mVar, final int i) {
        boolean z;
        k3.b1 b1Var;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1963329268);
        if (g51.d.JF(bfVar, g51.d.HC(bfVar, vVar, i, 0, g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, bc_Var, i, i))))) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            d00.c4 c4VarM = b4.b.M(bc_Var);
            if (c4VarM == null) {
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: h29.j
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            c26.v vVar2 = vVar;
                            j6.w wVar2 = wVar;
                            d00.bc_ bc_Var2 = bc_Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    h01.bv.N(bc_Var2, wVar2, vVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                case 1:
                                    h01.bv.N(bc_Var2, wVar2, vVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    h01.bv.N(bc_Var2, wVar2, vVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            if (d5.t.Z(bfVar)) {
                z = true;
                if ((c4VarM instanceof c3) && ((c3) c4VarM).B.C == null) {
                    z = false;
                }
            } else {
                z = false;
            }
            String strCP = CP(c4VarM.F5(), z, bfVar, 0);
            if (strCP == null) {
                ct ctVarB6 = bfVar.B5();
                if (ctVarB6 != null) {
                    final byte b44 = 1;
                    ctVarB6.F = new p69.j() { // from class: h29.j
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            c26.v vVar2 = vVar;
                            j6.w wVar2 = wVar;
                            d00.bc_ bc_Var2 = bc_Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b410) {
                                case 0:
                                    h01.bv.N(bc_Var2, wVar2, vVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                case 1:
                                    h01.bv.N(bc_Var2, wVar2, vVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    h01.bv.N(bc_Var2, wVar2, vVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            String str = bc_Var.G;
            j93.b3 b3Var = j93.b4.B;
            j93.x xVarB = j93.b4.B(bfVar);
            j93.s sVar = xVarB.B;
            if (str != null) {
                switch (str) {
                    case "accentMain100":
                        b1Var = new k3.b1(sVar.DT());
                        break;
                    case "bg000":
                        b1Var = new k3.b1(sVar.BK());
                        break;
                    case "bg100":
                        b1Var = new k3.b1(xVarB.D3);
                        break;
                    case "bg300":
                        b1Var = new k3.b1(xVarB.CN);
                        break;
                    case "accentSecondary900":
                        b1Var = new k3.b1(sVar.C0());
                        break;
                    default:
                        b1Var = null;
                        break;
                }
            } else {
                b1Var = null;
            }
            j6.w wVarH = dn.H(wVar, 1.0f);
            j6.w wVarK = j6.s.CF;
            if (b1Var != null) {
                wVarK = d5.t.K(wVarK, b1Var.B, k3.k.C);
            }
            e4.q.B(wVarH.TS(wVarK), null, false, i9.k.G(-1050166686, new d52.s((Object) bc_Var, (Object) b1Var, (Object) c4VarM, z, (Object) strCP, (Object) vVar, (byte) 24), bfVar), bfVar, 3072, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB7 = bfVar.B5();
        if (ctVarB7 != null) {
            final byte b56 = 2;
            ctVarB7.F = new p69.j() { // from class: h29.j
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    c26.v vVar2 = vVar;
                    j6.w wVar2 = wVar;
                    d00.bc_ bc_Var2 = bc_Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            h01.bv.N(bc_Var2, wVar2, vVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        case 1:
                            h01.bv.N(bc_Var2, wVar2, vVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            h01.bv.N(bc_Var2, wVar2, vVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void P(j6.w wVar, boolean z, boolean z8, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1285383174);
        int iBN = g51.d.BN(bfVar, wVar, i, i24, g51.d.W(bfVar, z8, i, g51.d.G(bfVar, z, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            if ((i24 & 4) != 0) {
                wVar = j6.s.CF;
            }
            j93.b3 b3Var = j93.b4.B;
            long j = j93.b4.B(bfVar).BR;
            long j30 = j93.b4.B(bfVar).BQ;
            p51.f fVar = j93.bm.B;
            bfVar.CD(1697388165);
            long j60 = j93.b4.B(bfVar).CG;
            bfVar.Z(false);
            bfVar.CD(1697391349);
            long j68 = j93.b4.B(bfVar).BS;
            bfVar.Z(false);
            k1 k1VarV = h02.bn.V(j, j30, j60, j68, bfVar, 0);
            h20.g.C(z8, i9.k.G(772314562, new i33.r(z8), bfVar), wVar, z, false, 0L, 0.0f, k1VarV, null, null, bfVar, ((iBN << 9) & 7168) | ((iBN >> 3) & 14) | 48 | (iBN & 896), 880);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b59(wVar, z, i, z8, i24);
        }
    }

    public static final void Q(com.anthropic.claude.project.details.custominstructions.g gVar, p69.b bVar, p69.g gVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1736765640);
        int iGB = g51.d.GB(bfVar, gVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, gVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            i3.b.K(gVar.CJ, (p69.j) g51.r.C(bfVar, g51.r.D(iGB, 288) | bfVar.L(hVarBJ), new kh((Object) bVar, (Object) gVar2, (Object) hVarBJ, (byte) 17)), bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i63.c((Object) gVar, bVar, (Object) gVar2, i, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x023e  */
    /* JADX WARN: Code duplicated, block: B:51:0x024e  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static final void R(final d00.bd bdVar, final m1.b1 b1Var, final j6.w wVar, final i9.d dVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        h9.bs bsVar = h9.l.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1720896686);
        byte b = 0;
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.BN(bfVar, wVar, i, 0, g51.d.V(bfVar, b1Var, i, g51.d.F(bfVar, bdVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            boolean zD = g51.r.D(iGF, 4);
            Object objBV = bfVar.BV();
            if (zD || objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            if (bdVar != null) {
                int i24 = i04.g.C;
                if (!f93.h.B || ((Boolean) c6Var.getValue()).booleanValue()) {
                    bfVar.CD(1791706111);
                    ctVarB5 = d37.b5.H((iGF >> 9) & 14, dVar, bfVar, false);
                    if (ctVarB5 != null) {
                        return;
                    }
                    final byte b44 = 3;
                    jVar = new p69.j() { // from class: h29.k
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            switch (b56) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i39 | 1);
                                    h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i39 | 1);
                                    h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC3);
                                    break;
                                case 2:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i39 | 1);
                                    h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC4);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC5 = h9.j.C2(i39 | 1);
                                    h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC5);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    bfVar.CD(1791722448);
                    bfVar.Z(false);
                    p69.b bVar = (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new h13.x(c6Var, (byte) 26));
                    g12.j jVar2 = (g12.j) g17.b.C(g12.j.class, bfVar);
                    g93.c cVar = (g93.c) h9.j.BN(null, bdVar, (p69.j) g51.r.C(bfVar, bfVar.N(jVar2) | g51.r.D(iGF, 4) | bfVar.L(bVar), new h29.l(jVar2, bVar, bdVar, b)), bfVar, ((iGF << 3) & 112) | 6).getValue();
                    if (cVar == null) {
                        ctVarB5 = bfVar.B5();
                        if (ctVarB5 == null) {
                            return;
                        }
                        final byte b56 = 0;
                        jVar = new p69.j() { // from class: h29.k
                            @Override // p69.j
                            public final Object invoke(Object obj, Object obj2) {
                                byte b510 = b56;
                                p51.b2 b2Var = p51.b2.B;
                                int i39 = i;
                                switch (b510) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iC2 = h9.j.C2(i39 | 1);
                                        h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC2);
                                        break;
                                    case 1:
                                        ((Integer) obj2).getClass();
                                        int iC3 = h9.j.C2(i39 | 1);
                                        h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC3);
                                        break;
                                    case 2:
                                        ((Integer) obj2).getClass();
                                        int iC4 = h9.j.C2(i39 | 1);
                                        h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC4);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iC5 = h9.j.C2(i39 | 1);
                                        h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC5);
                                        break;
                                }
                                return b2Var;
                            }
                        };
                    } else {
                        List<d00.bf> list = bdVar.C;
                        int iB7 = p52.bl.B7(p52.b3.B5(list, 10));
                        if (iB7 < 16) {
                            iB7 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
                        for (d00.bf bfVar2 : list) {
                            linkedHashMap.put(bfVar2.B, bfVar2.C);
                        }
                        n8.n nVar = (n8.n) bfVar.Q(m4.cm.K);
                        j93.b3 b3Var = j93.b4.B;
                        j93.b9 b9VarD = j93.b4.D(bfVar);
                        List listT = p52.v.T(new k3.b1(j93.b4.B(bfVar).B.DR()), new k3.b1(j93.b4.B(bfVar).B.DT()), new k3.b1(j93.d.H), new k3.b1(j93.d.D));
                        boolean zB2 = j77.z.B2(bfVar);
                        boolean z = bfVar.Q(m4.cm.N) == o6.r.CG;
                        boolean zB = com.anthropic.claude.ui.utils.motion.c.B(bfVar);
                        float[] fArr = (float[]) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, false, new h98.v((byte) 22)), bfVar, 48);
                        boolean zL = bfVar.L(cVar) | bfVar.L(linkedHashMap) | bfVar.L(nVar) | bfVar.L((o1.c) bfVar.Q(m4.cm.P)) | bfVar.L(b9VarD) | bfVar.L(listT) | bfVar.M(zB2) | bfVar.M(z) | bfVar.M(zB);
                        Object objBV2 = bfVar.BV();
                        if (zL || objBV2 == bsVar) {
                            f80.d dVar2 = new f80.d(cVar, zB2, z, listT);
                            objBV2 = new i04.f(dVar2, new f80.m(dVar2, linkedHashMap, new h95.bj(b9VarD, nVar, (byte) 2)), zB, fArr);
                            bfVar.CQ(objBV2);
                        }
                        i04.f fVar = (i04.f) objBV2;
                        if (fVar.D()) {
                            fVar = null;
                        }
                        if (fVar == null) {
                            bfVar.CD(1792266839);
                            h9.j.R(bVar, bfVar);
                            bfVar.Z(false);
                            ctVarB5 = bfVar.B5();
                            if (ctVarB5 == null) {
                                return;
                            }
                            final byte b78 = 1;
                            jVar = new p69.j() { // from class: h29.k
                                @Override // p69.j
                                public final Object invoke(Object obj, Object obj2) {
                                    byte b510 = b78;
                                    p51.b2 b2Var = p51.b2.B;
                                    int i39 = i;
                                    switch (b510) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int iC2 = h9.j.C2(i39 | 1);
                                            h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC2);
                                            break;
                                        case 1:
                                            ((Integer) obj2).getClass();
                                            int iC3 = h9.j.C2(i39 | 1);
                                            h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC3);
                                            break;
                                        case 2:
                                            ((Integer) obj2).getClass();
                                            int iC4 = h9.j.C2(i39 | 1);
                                            h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC4);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int iC5 = h9.j.C2(i39 | 1);
                                            h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC5);
                                            break;
                                    }
                                    return b2Var;
                                }
                            };
                        } else {
                            bfVar.CD(-219282395);
                            bfVar.Z(false);
                            g51.h.B(bfVar, wVar, e4.z.D(j6.c.CF, false));
                            e4.b3 b3Var2 = e4.b3.B;
                            i04.g.B(fVar, b1Var, dn.F(j6.s.CF, 1.0f), bfVar, (iGF & 112) | 384);
                            boolean zBooleanValue = ((Boolean) fVar.F.getValue()).booleanValue();
                            if (com.anthropic.claude.ui.utils.motion.c.B(bfVar)) {
                                bfVar.CD(433600522);
                            } else {
                                bfVar.CD(-1648584034);
                                h02.b5.H(b3Var2, zBooleanValue, (p69.b) g51.r.C(bfVar, bfVar.L(fVar) | bfVar.M(zBooleanValue), new g8((Object) fVar, zBooleanValue, (byte) 3)), fVar.C(), bfVar, 6, 0);
                            }
                            bfVar.Z(false);
                            bfVar.Z(true);
                        }
                    }
                }
            } else {
                bfVar.CD(1791706111);
                ctVarB5 = d37.b5.H((iGF >> 9) & 14, dVar, bfVar, false);
                if (ctVarB5 != null) {
                    return;
                }
                final byte b410 = 3;
                jVar = new p69.j() { // from class: h29.k
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b510 = b410;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b510) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC3);
                                break;
                            case 2:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i39 | 1);
                                h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC4);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC5 = h9.j.C2(i39 | 1);
                                h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC5);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b88 = 2;
            jVar = new p69.j() { // from class: h29.k
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b88;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC3);
                            break;
                        case 2:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i39 | 1);
                            h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC4);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC5 = h9.j.C2(i39 | 1);
                            h01.bv.R(bdVar, b1Var, wVar, dVar, (h9.m) obj, iC5);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void S(String str, m1.b1 b1Var, c26.v vVar, k9.d dVar, j6.w wVar, p69.b bVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-373660790);
        int iGP = g51.d.GP(bfVar, bVar, i, i24, g51.d.CN(bfVar, wVar, i, i24, g51.d.HF(bfVar, dVar, i, g51.d.HB(bfVar, vVar, i, g51.d.V(bfVar, b1Var, i, g51.d.F(bfVar, str, i, i))))));
        if (g51.d.J5(bfVar, iGP)) {
            if ((i24 & 32) != 0) {
                bVar = (p69.b) g51.r.C(bfVar, false, new h24.n((byte) 27));
            }
            int i39 = iGP << 3;
            k40.b5.D(k40.b5.S(str, new Object[0], null, bfVar, 12), null, wVar, vVar, dVar, dVar, null, null, (p69.g) g51.r.C(bfVar, g51.r.D(iGP, 131072), new h02.j(bVar, (byte) 12)), null, b1Var, 0.0f, null, 0, false, bfVar, ((iGP >> 6) & 896) | 48 | (i39 & 7168) | 32768 | (i39 & 57344) | 262144 | ((iGP << 6) & 458752), iGP & 112, 62912);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new v(str, b1Var, vVar, dVar, wVar, bVar, i, i24);
        }
    }

    public static final void T(j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(555108517);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            g51.h.B(bfVar, e4.q.B6(dn.F(wVar, 1.0f), 16.0f), e4.z.D(j6.c.CK, false));
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = new g94.t(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14139a), null, null, null, 0, 30));
                bfVar.CQ(objBV);
            }
            g94.r.B((g94.t) objBV, bVar, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412eb, bfVar), bfVar, ((iB5 << 3) & 112) | 8, 4);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g90.dm(bVar, wVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x013f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    public static final void V(final q41.bf bfVar, final pr prVar, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final dk dkVar, final g12.j jVar, final g12.z zVar, final h37.h hVar, final j6.w wVar, final i9.d dVar, h9.m mVar, final int i, final int i24) {
        boolean z;
        ct ctVarB5;
        p69.j jVar2;
        h37.h hVarBX;
        h36.bt btVarBN;
        Object obj;
        boolean z8;
        q41.p pVar = bfVar.CF;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(-238740627);
        int iG5 = g51.d.G5(bfVar2, bfVar, i, i);
        if ((i & 48) == 0) {
            iG5 |= bfVar2.J(prVar.ordinal()) ? 32 : 16;
        }
        int iFS = g51.d.FS(bfVar2, wVar, i, g51.d.F9(bfVar2, hVar, i, g51.d.GT(bfVar2, zVar, i, g51.d.HQ(bfVar2, jVar, i, g51.d.HM(bfVar2, dkVar, i, g51.d.GJ(bfVar2, bVar3, i, g51.d.GF(bfVar2, bVar2, i, g51.d.GB(bfVar2, bVar, i, iG5))))))));
        int iG6 = g51.d.G5(bfVar2, dVar, i24, i24);
        if ((iFS & 306783379) == 306783378) {
            z = (iG6 & 3) != 2;
        }
        if (bfVar2.C1(z, iFS & 1)) {
            c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar2);
            if (hVar == null) {
                bfVar2.CD(-1796458023);
                hVarBX = bz.BX(pVar.B3(), bfVar2);
                bfVar2.Z(false);
            } else {
                bfVar2.CD(-1796458271);
                bfVar2.Z(false);
                hVarBX = hVar;
            }
            h9.cj cjVar = hVarBX.F;
            h9.cf cfVar = hVarBX.D;
            h9.cj cjVar2 = hVarBX.H;
            boolean zL = bfVar2.L(hVarBX);
            Object objBV = bfVar2.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = Integer.valueOf(cfVar.N());
                if (((h37.p) cjVar.getValue()) == null) {
                    objBV = null;
                }
                bfVar2.CQ(objBV);
            }
            Integer num = (Integer) objBV;
            int iN = cfVar.N();
            h37.h hVar2 = hVarBX;
            Boolean boolValueOf = 0;
            boolValueOf = 0;
            Class cls = null;
            byte b = 0;
            if (num == null || num.intValue() != iN) {
                bfVar2.CD(144703125);
                bfVar2.Z(false);
                g16.b2 b2Var = (g16.b2) bfVar2.Q(g17.b.B);
                Object objBV2 = bfVar2.BV();
                if (objBV2 == bsVar) {
                    h36.f fVar = (h36.f) b2Var.J(h36.f.class, null);
                    if (fVar != null) {
                        z8 = fVar.B;
                    }
                    objBV2 = Boolean.valueOf(z8);
                    bfVar2.CQ(objBV2);
                }
                if (((Boolean) objBV2).booleanValue()) {
                    bfVar2.CD(144944863);
                    btVarBN = h36.b.BN(pVar.B3(), "html", prVar, b1Var, (p69.b) ((p70.m) g51.r.C(bfVar2, bfVar2.L(hVarBX), new fb(boolValueOf, hVar2, cls, "", "bd4a0b9b98e9", b, (byte) 22))), hVarBX.B, bfVar2, ((iFS << 3) & 896) | 2097200);
                    bfVar2.Z(false);
                } else {
                    bfVar2.CD(145126337);
                    bfVar2.Z(false);
                    btVarBN = null;
                }
                if (btVarBN == null) {
                    bfVar2.CD(145161583);
                } else {
                    bfVar2.CD(145161584);
                    h36.b.Z(btVarBN, bfVar2, 0);
                }
                bfVar2.Z(false);
                h47.d.M(z9.v.ON_STOP, null, (p69.b) g51.r.C(bfVar2, bfVar2.L(hVarBX), new cn((Object) hVarBX, (byte) 9)), bfVar2, 6, 2);
                h37.p pVar2 = (h37.p) cjVar.getValue();
                if (pVar2 == null) {
                    bfVar2.CD(139714357);
                    bfVar2.C8(-1796419418, bfVar2.BK(Integer.valueOf(cfVar.N()), bVar3.invoke()));
                    boolean zL2 = bfVar2.L(hVarBX) | bfVar2.N(zVar);
                    boolean z10 = true;
                    if ((3670016 & iFS) != 1048576 && ((2097152 & iFS) == 0 || !bfVar2.N(jVar))) {
                        z10 = false;
                    }
                    Object obj2 = (p69.g) g51.r.C(bfVar2, bfVar2.N(bfVar) | z10 | zL2 | g51.r.D(iFS, 256), new b86((Object) hVarBX, (Object) zVar, (Object) jVar, (Object) bVar, (Object) bfVar, (byte) 20));
                    if (btVarBN == null) {
                        bfVar2.CD(146099426);
                        bfVar2.Z(false);
                        obj = null;
                    } else {
                        bfVar2.CD(146099427);
                        obj = (p70.m) g51.r.C(bfVar2, bfVar2.L(btVarBN), new h35.d6(1, btVarBN, null, "", "032930d497a7", 0, (byte) 7));
                        bfVar2.Z(false);
                    }
                    dVar.X5(obj2, obj, dn.F(wVar, 1.0f), bfVar2, Integer.valueOf((iG6 << 9) & 7168));
                    bfVar2.Z(false);
                    bfVar2.Z(false);
                } else {
                    bfVar2.CD(-1796390818);
                    if (!pVar2.equals(new h37.m(false)) || !((Boolean) hVarBX.G.getValue()).booleanValue() || ((Boolean) cjVar2.getValue()).booleanValue() || ((Boolean) bVar2.invoke()).booleanValue()) {
                        bfVar2.CD(146836204);
                        if (pVar2 instanceof h37.m) {
                            boolValueOf = Boolean.valueOf(((h37.m) pVar2).B);
                        } else if (!pVar2.equals(h37.n.CH) && !pVar2.equals(h37.l.CH)) {
                            o80.k.X();
                            return;
                        }
                        k84.bk.G(dkVar, boolValueOf, cjVar2, null, bfVar2, ((iFS >> 15) & 14) | 8, 8);
                        T(wVar, (p69.b) ((p70.m) g51.r.C(bfVar2, bfVar2.L(hVarBX), new fb(0, hVarBX, null, "", "01a0c32b2efb", 0, (byte) 21))), bfVar2, (iFS >> 24) & 112);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(146601813);
                        h47.d.W(Integer.valueOf(cfVar.N()), null, (p69.g) g51.r.C(bfVar2, bfVar2.L(hVarBX), new h37.g(hVarBX, b)), bfVar2, 0, 2);
                        bfVar2.Z(false);
                    }
                    bfVar2.Z(false);
                }
            } else {
                bfVar2.CD(144672373);
                h9.j.R((p69.b) ((p70.m) g51.r.C(bfVar2, bfVar2.L(hVarBX), new fb(boolValueOf, hVar2, cls, "", "01a0c32b2efb", b, (byte) 20))), bfVar2);
                bfVar2.Z(false);
                ctVarB5 = bfVar2.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar2 = new p69.j() { // from class: h37.f
                    @Override // p69.j
                    public final Object invoke(Object obj3, Object obj4) {
                        byte b56 = b44;
                        b2 b2Var2 = b2.B;
                        int i39 = i24;
                        int i100 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj4).getClass();
                                int iC2 = h9.j.C2(i100 | 1);
                                int iC3 = h9.j.C2(i39);
                                bv.V(bfVar, prVar, bVar, bVar2, bVar3, dkVar, jVar, zVar, hVar, wVar, dVar, (h9.m) obj3, iC2, iC3);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                int iC4 = h9.j.C2(i100 | 1);
                                int iC5 = h9.j.C2(i39);
                                bv.V(bfVar, prVar, bVar, bVar2, bVar3, dkVar, jVar, zVar, hVar, wVar, dVar, (h9.m) obj3, iC4, iC5);
                                break;
                        }
                        return b2Var2;
                    }
                };
            }
            ctVarB5.F = jVar2;
        }
        bfVar2.C4();
        ctVarB5 = bfVar2.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar2 = new p69.j() { // from class: h37.f
                @Override // p69.j
                public final Object invoke(Object obj3, Object obj4) {
                    byte b510 = b56;
                    b2 b2Var2 = b2.B;
                    int i39 = i24;
                    int i100 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            int iC3 = h9.j.C2(i39);
                            bv.V(bfVar, prVar, bVar, bVar2, bVar3, dkVar, jVar, zVar, hVar, wVar, dVar, (h9.m) obj3, iC2, iC3);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iC4 = h9.j.C2(i100 | 1);
                            int iC5 = h9.j.C2(i39);
                            bv.V(bfVar, prVar, bVar, bVar2, bVar3, dkVar, jVar, zVar, hVar, wVar, dVar, (h9.m) obj3, iC4, iC5);
                            break;
                    }
                    return b2Var2;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    public static final void W(k3.bd bdVar, h51.s sVar, j6.w wVar, boolean z, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1499636572);
        if (g51.d.JC(bfVar, g51.d.C6(bfVar, z, i, 4, g51.d.BN(bfVar, wVar, i, 4, g51.d.V(bfVar, sVar, i, g51.d.H4(bfVar, bdVar, i, i)))))) {
            j6.m mVar2 = j6.c.CK;
            wVar = j6.s.CF;
            j6.w wVarF = dn.F(wVar, 1.0f);
            int i24 = ck.G;
            e4.q.B(d5.t.K(wVarF, -72057594037927936L, k3.k.C), mVar2, false, i9.k.G(-1988768518, new n7((Object) bdVar, (Object) sVar, z, (byte) 11), bfVar), bfVar, 3120, 4);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bh6((Object) bdVar, (Object) sVar, (Object) wVar, z, i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:22:0x0113  */
    public static final void X(int i, h51.s sVar, h9.m mVar, j6.w wVar, boolean z) {
        boolean z8;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-478726646);
        int iBP = g51.d.BP(bfVar, z, i, 2, g51.d.B5(bfVar, wVar, i, 2, g51.d.F(bfVar, sVar, i, i)));
        if (g51.d.JF(bfVar, iBP)) {
            g1 g1Var = g1.B;
            f4 f4VarS = fz.S(g1.L(bfVar), g1.M(bfVar), 0L, 0L, bfVar, 12);
            boolean zD = g51.r.D(iBP, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                objBV = h9.dl.C(new h51.f(sVar, (byte) 0));
                bfVar.CQ(objBV);
            }
            dq dqVar = (dq) objBV;
            boolean zD2 = g51.r.D(iBP, 4);
            Object objBV2 = bfVar.BV();
            if (zD2 || objBV2 == bsVar) {
                objBV2 = h9.dl.C(new h51.f(sVar, (byte) 1));
                bfVar.CQ(objBV2);
            }
            dq dqVar2 = (dq) objBV2;
            j6.l lVar = j6.c.JZ;
            float fT = g1.T(bfVar, 6);
            wVar = j6.s.CF;
            g51.h.B(bfVar, d5.t.K(k0.l.D(dn.K(wVar, fT), f3.n.B), f4VarS.B, k3.k.C), dc.B(e4.q.B, lVar, bfVar, 48));
            g98.c cVar = g98.d.F;
            g98.d dVar = cVar.LS;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1413c0, bfVar);
            if (z) {
                z8 = ((Boolean) dqVar.getValue()).booleanValue();
            }
            Class cls = null;
            B3(dVar, strS, z8, f4VarS, (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iBP, 4), new h40.b7(0, sVar, cls, "", "bd03cb6d7b8a", 0, (byte) 19))), bfVar, 0);
            j93.b3 b3Var = j93.b4.B;
            f07.x.J(1.0f, 432, 0, j93.b4.B(bfVar).DH, bfVar, dn.K(wVar, 20.0f));
            g98.d dVar2 = cVar.LR;
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1413bd, bfVar);
            if (z) {
                z10 = ((Boolean) dqVar2.getValue()).booleanValue();
            }
            B3(dVar2, strS2, z10, f4VarS, (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iBP, 4), new h40.b7(0, sVar, cls, "", "5dda19c2b7f5", 0, (byte) 20))), bfVar, 0);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h51.g(sVar, wVar, z, i);
        }
    }

    public static final void Z(i74.b4 b4Var, i74.z zVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(488951760);
        if (g51.d.J6(bfVar, g51.d.G7(bfVar, zVar, i, g51.d.F(bfVar, b4Var, i, i)))) {
            byte b = 0;
            e4.b6 b6VarB = e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, sVar, b6VarB);
            d21.b6 b6Var = (d21.b6) b4Var.JZ.getValue();
            boolean z = b6Var != null;
            d2.cc ccVarJ = d2.c5.J(null, 0.01f, 1);
            j6.l lVar = j6.c.JX;
            d2.r.L(e4.b7.B, z, null, ccVarJ.B(d2.c5.G(null, lVar, false, null, 13)), d2.c5.K(null, 0.0f, 3).B(d2.c5.R(null, lVar, false, null, 13)), null, i9.k.G(-2022032574, new i74.b7(b6Var, b), bfVar), bfVar, 1600518, 18);
            String str = zVar.K1.C;
            j93.b3 b3Var = j93.b4.B;
            kt.C(str, e4.q.BB(sVar, 0.0f, 0.0f, 0.0f, 10.0f, 7), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.P, bfVar, 48, 0, 131064);
            h9.j.C(k43.b.B.B(b4Var.CK), i9.k.G(800871514, new i74.b8(b4Var, zVar, b), bfVar), bfVar, 48);
            h0.ct.B6(sVar, 24.0f, bfVar, true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new db(b4Var, zVar, i, (byte) 6);
        }
    }
}
