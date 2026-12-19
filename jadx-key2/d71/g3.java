package d71;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import d54.b70;
import d54.rw;
import d54.sm;
import d54.ss;
import d54.vc;
import d54.xz;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g3 {
    public static final c26.b5 B = new c26.b5((byte) 13);
    public static final d37.db C = new d37.db(26);
    public static final d3.ck D = new d3.ck(1.0f, 110.0f, Float.valueOf(0.001f));
    public static volatile i9.d F;

    public static final void B(p69.b bVar, j6.w wVar, boolean z, boolean z8, String str, long j, p69.j jVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1346030328);
        int iGQ = g51.d.GQ(bfVar, jVar, i, g51.d.CZ(bfVar, j, i, i24, g51.d.CN(bfVar, str, i, i24, g51.d.C6(bfVar, z8, i, i24, g51.d.BP(bfVar, z, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.G5(bfVar, bVar, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 8) != 0) {
                    z8 = false;
                }
                if ((i24 & 16) != 0) {
                    str = null;
                }
                wVar = j6.s.CF;
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            h9.c6 c6Var = (h9.c6) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, false, new d65.b4((byte) 25)), bfVar, 48);
            C(((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new d56.k(c6Var, (byte) 22)), bVar, wVar, z, z8, str, j, jVar, bfVar, (iGQ << 6) & 268435328);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d9(bVar, wVar, z, z8, str, j, jVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00fb  */
    public static final void B0(String str, Object obj, boolean z, p69.j jVar, p69.j jVar2, qg qgVar, p69.j jVar3, p69.b bVar, h0.jh jhVar, p69.b bVar2, boolean z8, j6.w wVar, h14.f7 f7Var, p69.k kVar, boolean z10, h23.bl blVar, p69.k kVar2, boolean z11, p69.k kVar3, h9.m mVar, int i, int i24) {
        boolean z12;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1672605189);
        int iH1 = g51.d.H1(bfVar, bVar2, i, g51.d.F9(bfVar, jhVar, i, g51.d.GT(bfVar, bVar, i, g51.d.GQ(bfVar, jVar3, i, g51.d.CT(bfVar, qgVar, i, g51.d.GJ(bfVar, jVar2, i, g51.d.GF(bfVar, jVar, i, g51.d.BC(bfVar, z, i, g51.d.G7(bfVar, obj, i, g51.d.F(bfVar, str, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.N(null) ? 4 : 2) | i24;
        }
        int iW = g51.d.W(bfVar, z8, i24, i39);
        if ((i24 & 384) == 0) {
            iW |= bfVar.L(wVar) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            iW |= (i24 & 4096) == 0 ? bfVar.L(f7Var) : bfVar.N(f7Var) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            iW |= bfVar.N(kVar) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            iW |= bfVar.M(z10) ? 131072 : 65536;
        }
        if ((1572864 & i24) == 0) {
            iW |= bfVar.L(blVar) ? 1048576 : 524288;
        }
        if ((12582912 & i24) == 0) {
            iW |= bfVar.N(kVar2) ? 8388608 : 4194304;
        }
        if ((100663296 & i24) == 0) {
            iW |= bfVar.M(z11) ? 67108864 : 33554432;
        }
        int iH2 = g51.d.H1(bfVar, kVar3, i24, iW);
        if ((iH1 & 306783379) == 306783378) {
            z12 = (iH2 & 306783379) != 306783378;
        }
        if (bfVar.C1(z12, iH1 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            int i100 = iH1 >> 12;
            T(jVar2, qgVar, jhVar, z10, (i9.d) kVar3, i9.k.G(1708174885, new qc(z, z11, blVar, str, obj, bVar, wVar, jVar, jVar3, kVar, bVar2, z8, f7Var, kVar2), bfVar), bfVar, (i100 & 112) | (i100 & 14) | 196608 | ((iH1 >> 18) & 896) | ((iH2 >> 6) & 7168) | ((iH2 >> 15) & 57344));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new qd(str, obj, z, jVar, (lm) jVar2, qgVar, jVar3, bVar, jhVar, bVar2, z8, wVar, f7Var, kVar, z10, blVar, kVar2, z11, (i9.d) kVar3, i, i24);
        }
    }

    public static final void B1(List list, qg qgVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1781491139);
        int iV = g51.d.V(bfVar, qgVar, i, g51.d.H4(bfVar, list, i, i));
        byte b = 1;
        if (g51.d.J6(bfVar, iV)) {
            io.sentry.internal.debugmeta.d dVarB7 = B7(list, qgVar, bfVar);
            m9.G(list, bfVar, iV & 14);
            h23.cl.G(p52.b2.CZ(p52.v.V(h23.b2.J(0, bfVar, 0, 1)), (ArrayList) dVarB7.CF), (p69.g) ((p70.m) g51.r.C(bfVar, g51.r.D(iV, 32), new mb(1, qgVar, null, "", "46ae0ed8cfe7", b, (byte) 11))), (p69.k) dVarB7.CG, bfVar, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new q9(list, qgVar, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    public static final void B2(jj jjVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-585985);
        int iH4 = g51.d.H4(bfVar, jjVar, i, i);
        if (g51.d.J9(bfVar, iH4)) {
            Configuration configuration = (Configuration) bfVar.Q(m4.bf.B);
            jjVar.F.setValue(configuration);
            Resources resources = (Resources) bfVar.Q(m4.bf.D);
            Activity activity = (Activity) bfVar.Q(b7.s.B);
            jd jdVarC = jjVar.C();
            byte b = 0;
            byte b44 = 1;
            if (jdVarC == null || !jdVarC.F.S(configuration, resources, activity)) {
                bfVar.CD(-276789341);
            } else {
                bfVar.CD(-563119784);
                if ((iH4 & 14) != 4) {
                    z8 = false;
                    if ((iH4 & 8) != 0 && bfVar.N(jjVar)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                h9.j.L(bfVar, jjVar, (p69.j) g51.r.C(bfVar, z8, new jp(jjVar, b)));
            }
            bfVar.Z(false);
            if (jjVar.H.B.B9()) {
                bfVar.CD(-276746313);
                if ((iH4 & 14) != 4) {
                    z = false;
                    if ((iH4 & 8) != 0 && bfVar.N(jjVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                h9.j.L(bfVar, jjVar, (p69.j) g51.r.C(bfVar, z, new jp(jjVar, b44)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-276488765);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.c0(jjVar, i, (byte) 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    public static final void B3(q qVar, boolean z, boolean z8, h9.m mVar, int i) {
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1980992855);
        int iBC = g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.H4(bfVar, qVar, i, i)));
        if (g51.d.JF(bfVar, iBC)) {
            d69.g1 g1Var = qVar.B;
            if (z == z8 || !g1Var.BC()) {
                bfVar.CD(-1387138709);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1387271327);
                boolean zL = bfVar.L(g1Var);
                if ((iBC & 14) != 4) {
                    z10 = false;
                    if ((iBC & 8) != 0 && bfVar.N(qVar)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, z10 | zL, new c67.t(g1Var, qVar, (byte) 26)));
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new km((Object) qVar, z, z8, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    public static final void B4(q qVar, k85.m mVar, h9.m mVar2, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(-769690026);
        int iH7 = g51.d.H7(bfVar, mVar, i, g51.d.H4(bfVar, qVar, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            h9.c6 c6VarBS = h9.j.BS(Boolean.valueOf(k67.bc_.Q(bfVar)), bfVar);
            if ((iH7 & 14) != 4) {
                z = false;
                if ((iH7 & 8) != 0 && bfVar.N(qVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zL = z | bfVar.L(c6VarBS);
            boolean z8 = true;
            if ((iH7 & 112) != 32 && ((iH7 & 64) == 0 || !bfVar.N(mVar))) {
                z8 = false;
            }
            h9.j.H(qVar, mVar, (p69.g) g51.r.C(bfVar, z8 | zL, new d55.kv((Object) qVar, (Object) mVar, (Object) c6VarBS, (byte) 24)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq((Object) qVar, (Object) mVar, i, (byte) 26);
        }
    }

    public static final void B5(e4.cz czVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-19760342);
        int iG7 = g51.d.G7(bfVar, dVar, i, g51.d.F(bfVar, czVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            k65.bb bbVarC6 = p6.f.C6(czVar, bfVar, iG7 & 14);
            k65.bb bbVar = bbVarC6 != null ? (k65.bb) bbVarC6.L.getValue() : null;
            h9.j.C(k65.b3.C.B(bbVar), i9.k.G(1495445482, new b63.k(dVar, bbVar, (byte) 19), bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new n9(czVar, dVar, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x036d  */
    public static final void B6(d68.hb hbVar, d68.gm gmVar, Set set, i9.d dVar, h9.m mVar, int i) {
        p69.b bVar;
        p93.p pVar;
        d70.x xVar = hbVar.CG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1010445538);
        int iF = g51.d.F(bfVar, hbVar, i, i);
        if ((i & 48) == 0) {
            iF |= bfVar.J(gmVar.ordinal()) ? 32 : 16;
        }
        p58.f fVar = null;
        int iGJ = g51.d.GJ(bfVar, dVar, i, g51.d.HF(bfVar, set, i, g51.d.B8(bfVar, 0, i, iF)));
        if (g51.d.J8(bfVar, iGJ)) {
            p69.g gVarC3 = f81.b9.C3(k54.l.D(bfVar), bfVar);
            Object objBV = bfVar.BV();
            Object obj = h9.l.B;
            if (objBV == obj) {
                objBV = d37.b5.M(bfVar);
            }
            int iP1 = hbVar.P1(gmVar, objBV);
            h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iGJ, 36) | bfVar.N(objBV), new d67.l((Object) hbVar, (Object) gmVar, objBV, (byte) 23)), bfVar);
            Object obj2 = (Boolean) bfVar.Q(g92.b2.B);
            obj2.getClass();
            byte b = 4;
            boolean zD = g51.r.D(iGJ, 4);
            Object objBV2 = bfVar.BV();
            if (zD || objBV2 == obj) {
                bfVar.CQ(obj2);
                objBV2 = obj2;
            }
            d69.c cVar = null;
            if (((Boolean) objBV2).booleanValue() && d55.fc.C(hbVar.MG) && !xVar.S.D()) {
                cVar = (d69.c) hbVar.L8.getValue();
            }
            if (bfVar.Q(d68.cd.B) != null) {
                o80.k.T();
                return;
            }
            d68.fc fcVar = hbVar.K1.B;
            boolean z = hbVar.KT;
            boolean z8 = hbVar.KV;
            Class cls = null;
            int i24 = 0;
            p77.b bVar2 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new mb(1, hbVar, cls, "", "ec6ff3648297", i24, (byte) 1));
            p77.b bVar3 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new j1(0, hbVar, cls, "", "54727607fb71", i24, (byte) 28));
            p77.b bVar4 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new kg(2, hbVar, cls, "", "676aa0548111", i24, (byte) 2));
            byte b44 = 3;
            p77.b bVar5 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new d51.t(4, hbVar, cls, "", "3d6d789fd2da", i24, b44));
            p77.b bVar6 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new kg(2, hbVar, cls, "", "b0384f587e3e", i24, b44));
            p77.b bVar7 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new mb(1, hbVar, cls, "", "084cf393eb69", i24, (byte) 5));
            p77.b bVar8 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new kg(2, hbVar, cls, "", "198a3ced1111", i24, (byte) 4));
            int i39 = 1;
            p77.b bVar9 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new mb(i39, hbVar, cls, "", "a4d78994f92e", i24, (byte) 6));
            p77.b bVar10 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new mb(i39, hbVar, cls, "", "cc91a2fa96a0", i24, (byte) 7));
            p77.b bVar11 = (p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new mb(i39, hbVar, cls, "", "0417a4f8ac81", i24, (byte) 2));
            int i100 = 0;
            int i101 = 0;
            q qVarBR = BR(fcVar, set, (p69.b) bVar3, (p69.j) bVar4, (p69.l) bVar5, (p69.j) bVar6, (p69.g) bVar7, (p69.j) bVar8, (p69.g) bVar9, (p69.g) bVar10, (p69.g) bVar11, hbVar.L7, (p69.g) ((p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new mb(i39, hbVar, cls, "", "5bef6dde2b7a", i24, (byte) 3))), iP1, (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new j1(0, hbVar, cls, "", "896d41f893b9", i24, (byte) 27))), hbVar.MD != null ? xVar.C9.D.N() - hbVar.MF : 0, z, z8, (p69.g) bVar2, (p69.g) ((p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new mb(1, hbVar, cls, "", "fcd145d9d1d5", i24, (byte) 4))), hbVar.M5, hbVar.M7, null, hbVar.LJ, hbVar.MD, bfVar, 0, 0, 384);
            d69.g1 g1Var = qVarBR.B;
            d69.f0 f0Var = qVarBR.F;
            byte b56 = 1;
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(qVarBR) | g51.r.D(iGJ, 260), new d68.fz(qVarBR, hbVar, b56)), bfVar);
            if (g1Var.M0.contains(d68.bg.DragFile)) {
                bfVar.CD(-375470741);
                d68.b2.B(hbVar.K1.B.C.JX, qVarBR, bfVar, 0);
            } else {
                bfVar.CD(1245352164);
            }
            bfVar.Z(false);
            if (hbVar.PL() == null || hbVar.PK() != null) {
                bfVar.CD(1245452356);
            } else {
                bfVar.CD(-375468067);
                h9.j.L(bfVar, g1Var, (p69.j) g51.r.C(bfVar, bfVar.N(qVarBR), new hs(qVarBR, fVar, b56)));
            }
            bfVar.Z(false);
            bfVar.CD(1245465685);
            bfVar.Z(false);
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(null) | g51.r.D(iGJ, 4), new h6((byte) 6)), bfVar);
            k67.gj.B(new d37.gd(g1Var, d69.g1.class, "showsThePage", "getShowsThePage()Z", i24, (byte) 28), bfVar, 0);
            d68.cl.B(g1Var, bfVar, 0);
            if (bfVar.Q(d68.t.B) != null) {
                o80.k.T();
                return;
            }
            p69.b bVar12 = hbVar.M8;
            if (bVar12 == null) {
                bfVar.CD(1245733774);
                boolean zL = bfVar.L(null);
                Object objBV3 = bfVar.BV();
                if (zL || objBV3 == obj) {
                    bfVar.CQ(null);
                    objBV3 = null;
                }
                bVar12 = (p69.b) objBV3;
            } else {
                bfVar.CD(-375457811);
            }
            bfVar.Z(false);
            jb.G(g1Var, bVar12, hbVar.M9, bfVar, 512);
            d68.jq jqVar = hbVar.MB;
            if (jqVar == null) {
                bfVar.CD(1245830958);
            } else {
                bfVar.CD(1245830959);
                int i102 = d68.jq.T;
                jb.C(g1Var, f0Var, jqVar, bfVar, 512);
            }
            bfVar.Z(false);
            int i103 = iGJ & 14;
            h9.j.P(hbVar, g1Var, (p69.j) g51.r.C(bfVar, g51.r.D(iGJ, 4) | bfVar.N(qVarBR), new c72.c9(hbVar, qVarBR, fVar, b)), bfVar);
            int iOrdinal = gmVar.ordinal();
            if (iOrdinal == 1) {
                bfVar.CD(-1184769094);
                bVar = (p69.b) bfVar.Q(g92.h.F);
                bfVar.Z(false);
            } else if (iOrdinal == 2) {
                bfVar.CD(1927033198);
                bVar = (p69.b) bfVar.Q(k51.ft.B);
                if (bVar == null) {
                    bVar = B;
                }
                bfVar.Z(false);
            } else if (iOrdinal != 3) {
                bfVar.CD(-1184761384);
                bfVar.Z(false);
                bVar = C;
            } else {
                bfVar.CD(-1184769094);
                bVar = (p69.b) bfVar.Q(g92.h.F);
                bfVar.Z(false);
            }
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            int i104 = (iGJ << 3) & 112;
            boolean zP7 = hbVar.P7(gmVar, bfVar);
            d69.m mVar2 = hbVar.M6;
            if (mVar2 == null || !zP7) {
                mVar2 = null;
            }
            if (mVar2 == null) {
                bfVar.CD(1246310559);
            } else {
                bfVar.CD(1246310560);
                F(mVar2, qVarBR, bVar, bfVar, 0);
            }
            bfVar.Z(false);
            d68.gl glVar = hbVar.K1;
            if (glVar.JX && (glVar.C instanceof d68.c4) && !((Boolean) hbVar.LF.getValue()).booleanValue()) {
                bfVar.CD(-375431782);
                g90.fq.B(0, (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new j1(i100, hbVar, null, "", "a0d61d08bc99", i101, (byte) 26))), bfVar, 0);
            } else {
                bfVar.CD(1246574308);
            }
            bfVar.Z(false);
            fd.D(hbVar, f0Var, bfVar, i103);
            h9.c6 c6VarBS2 = h9.j.BS(bfVar.Q(d68.fs.D), bfVar);
            k56.h5 h5Var = (k56.h5) bfVar.Q(k56.h7.F);
            h9.j.P(g1Var, f0Var, (p69.j) g51.r.C(bfVar, g51.r.D(iGJ, 4) | bfVar.N(qVarBR) | bfVar.L(c6VarBS) | bfVar.N(h5Var) | bfVar.L(c6VarBS2), new d37.cb((byte) 2, c6VarBS, c6VarBS2, (Object) hbVar, (Object) qVarBR, (Object) h5Var)), bfVar);
            d68.l1 l1Var = (d68.l1) xVar.D1.getValue();
            if (l1Var == null || !p70.q.H(l1Var.B, hbVar.K1.B.C.JX) || !p70.q.H(l1Var.C, hbVar.CJ) || hbVar.Q1()) {
                l1Var = null;
            }
            byte b78 = 9;
            if (l1Var == null) {
                bfVar.CD(1248269542);
            } else {
                bfVar.CD(1248269543);
                X(l1Var, hbVar, qVarBR, (p69.b) g51.r.C(bfVar, bfVar.L(c6VarBS), new gq(c6VarBS, b78)), bfVar, i104);
            }
            bfVar.Z(false);
            p3 p3Var = new p3(qVarBR, iP1, (p69.b) g51.r.C(bfVar, g51.r.D(iGJ, 36), new d67.l((Object) hbVar, (Object) gmVar, (Object) h9.j.BS(g1Var, bfVar), (byte) 24)), (p69.g) g51.r.C(bfVar, bfVar.L(gVarC3) | g51.r.D(iGJ, 4), new hq(gVarC3, hbVar, b78)), cVar);
            boolean zD2 = g51.r.D(iGJ, 4) | bfVar.L(bVar);
            Object objBV4 = bfVar.BV();
            if (zD2 || objBV4 == obj) {
                d68.fq fqVar = xVar.BW;
                if (fqVar == null || (pVar = fqVar.G) == null) {
                    pVar = new c13.p(Boolean.TRUE, (byte) 17);
                }
                objBV4 = new d54.lp(pVar, h9.j.BX(bVar), new mc((byte) 0, 3, null), (byte) 3);
                bfVar.CQ(objBV4);
            }
            h9.cs csVarB = rm.B.B((p93.p) objBV4);
            h9.cs csVarB2 = rh.B.B(xVar.CN);
            h9.b7 b7Var = rh.C;
            boolean zD3 = g51.r.D(iGJ, 4);
            Object objBV5 = bfVar.BV();
            if (zD3 || objBV5 == obj) {
                d68.fq fqVar2 = xVar.BW;
                if (fqVar2 == null || (objBV5 = fqVar2.K) == null) {
                    objBV5 = new c13.p(Boolean.TRUE, (byte) 17);
                }
                bfVar.CQ(objBV5);
            }
            h9.j.D(new h9.cs[]{csVarB, csVarB2, b7Var.B((p93.p) objBV5), pq.B.B((p70.m) g51.r.C(bfVar, g51.r.D(iGJ, 4), new mb(1, hbVar, null, "", "72d1c34a05dc", 0, (byte) 0)))}, i9.k.G(1760941662, new b63.k(dVar, p3Var, (byte) 18), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.bg((Object) hbVar, (Object) gmVar, (Object) set, (Object) dVar, i, (byte) 22);
        }
    }

    public static final io.sentry.internal.debugmeta.d B7(List list, qg qgVar, h9.m mVar) {
        j6.w wVarJ;
        j6.w wVarB;
        g35.j jVarB = g35.k.B(mVar);
        w wVar = w.CG;
        j6.s sVar = j6.s.CF;
        if (list != null && list.isEmpty()) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1094476429);
            bfVar.Z(false);
            wVarJ = sVar;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                h9.bf bfVar2 = (h9.bf) mVar;
                bfVar2.CD(1094476429);
                bfVar2.Z(false);
                wVarJ = sVar;
                break;
            }
            v vVar = (v) it.next();
            if ((vVar instanceof s) && ((s) vVar).B == wVar) {
                h9.bf bfVar3 = (h9.bf) mVar;
                bfVar3.CD(1094475392);
                wVarJ = qp.J(sVar, bfVar3, 6);
                bfVar3.Z(false);
                break;
            }
        }
        h9.bf bfVar4 = (h9.bf) mVar;
        p69.g gVar = (p69.g) g51.r.C(bfVar4, bfVar4.L(jVarB), new qb(jVarB, (byte) 0));
        p69.g gVar2 = (p69.g) g51.r.C(bfVar4, bfVar4.L(jVarB), new qb(jVarB, (byte) 1));
        p69.j jVar = qgVar.D;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            v vVar2 = (v) it2.next();
            if (vVar2 == null) {
                o80.k.X();
                return null;
            }
            if (!(vVar2 instanceof t)) {
                if (vVar2 instanceof s) {
                    s sVar2 = (s) vVar2;
                    List list2 = sVar2.D;
                    ArrayList arrayList3 = new ArrayList(p52.b3.B5(list2, 10));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(g1.B9((b0) it3.next(), gVar, gVar2, linkedHashMap, jVar, true));
                    }
                    k61.cp cpVar = ((b0) p52.b2.C1(list2)).K8;
                    if (cpVar == null || (wVarB = k61.cn.B(sVar, cpVar)) == null) {
                        wVarB = sVar;
                    }
                    Integer num = sVar2.C;
                    h23.b9 b9Var = (h23.b9) p52.b2.C1(arrayList3);
                    List listBT = p52.b2.BT(arrayList3, 1);
                    w wVar2 = sVar2.B;
                    j6.w wVar3 = wVarJ;
                    if (wVar2 != wVar) {
                        wVar3 = sVar;
                    }
                    arrayList.add(new h23.bl(num, b9Var, listBT, wVar3.TS(wVarB), 48));
                } else {
                    r rVar = (r) vVar2;
                    List list3 = rVar.C;
                    if (rVar.F) {
                        Iterator it4 = list3.iterator();
                        while (it4.hasNext()) {
                            arrayList.add(new h23.bl(null, g1.B9((b0) it4.next(), gVar, gVar2, linkedHashMap, jVar, false), null, null, 44));
                        }
                    } else {
                        arrayList2.add(vVar2);
                        if (rVar.G) {
                            Iterator it5 = list3.iterator();
                            while (it5.hasNext()) {
                                arrayList.add(new h23.bl(null, g1.B9((b0) it5.next(), gVar, gVar2, linkedHashMap, jVar, false), null, null, 28));
                            }
                        }
                    }
                }
            }
        }
        return new io.sentry.internal.debugmeta.d(arrayList, arrayList2.isEmpty() ? null : new d47.d6(arrayList2, jVar, (byte) 13));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public static final void B8(d69.g1 g1Var, d69.f0 f0Var, d69.fq fqVar) {
        d69.b2 b2VarH;
        boolean z;
        d64.df dfVarK;
        if (f0Var.B5() || (b2VarH = f0Var.H()) == null) {
            return;
        }
        if (fqVar != null && fqVar.R.N() > 0) {
            z = fqVar.K() != null;
        }
        if (z && (dfVarK = fqVar.K()) != null) {
            fqVar.P(dfVarK);
        }
        if (!z || (!b2VarH.D && b2VarH.B)) {
            if (!b2VarH.D) {
                if (!b2VarH.B) {
                    f0Var.BB();
                } else if (fqVar != null) {
                    d64.dg dgVarJ = fqVar.J();
                    fqVar.P(!(dgVarJ instanceof d64.f9) ? null : (d64.f9) dgVarJ);
                }
                g1Var.F(b2VarH);
                return;
            }
            if (fqVar != null) {
                fqVar.R(null);
                b63.q qVarD = fqVar.D();
                if (qVarD != null) {
                    b63.q.L(qVarD, 16);
                }
            }
        }
    }

    public static final boolean B9(d68.hb hbVar, q qVar) {
        d69.g1 g1Var = qVar.B;
        if (g1Var.BX(hbVar.K1.C)) {
            return true;
        }
        Set set = qVar.C;
        d68.bg bgVar = d68.bg.ViewerShare;
        return set.contains(bgVar) && g1Var.M0.contains(bgVar);
    }

    public static final j6.w BB(j6.w wVar, k65.bd bdVar, k3.c1 c1Var, h9.m mVar, int i) {
        j6.w wVar2;
        if ((i & 1) != 0) {
            bdVar = null;
        }
        if ((i & 2) != 0) {
            j93.b4.B.getClass();
            c1Var = j93.b3.L;
        }
        j6.w wVarP = m1.x.P(e4.h.D(e4.dn.H(wVar, 1.0f), 1.7777778f, false), new d37.cr((byte) 21));
        if (bdVar == null || (wVar2 = bdVar.BG) == null) {
            wVar2 = j6.s.CF;
        }
        j6.w wVarD = k0.l.D(wVarP.TS(wVar2), c1Var);
        j93.b3 b3Var = j93.b4.B;
        return d5.t.K(wVarD, j93.b4.B(mVar).B.B3(), k3.k.C);
    }

    public static final long BC(h9.m mVar) {
        j93.b3 b3Var = j93.b4.B;
        j93.x xVarB = j93.b4.B(mVar);
        boolean z = xVarB.C;
        j93.s sVar = xVarB.B;
        return z ? k3.k.N(sVar.B3(), k3.k.N(sVar.B3(), sVar.BK())) : sVar.BK();
    }

    public static final long BD(h9.m mVar) {
        j93.b3 b3Var = j93.b4.B;
        return j93.b4.B(mVar).DH;
    }

    public static final d5.cc BF(n8 n8Var, h9.m mVar) {
        d5.cc ccVar = n8Var != null ? n8Var.J : null;
        h9.bf bfVar = (h9.bf) mVar;
        if (ccVar == null) {
            bfVar.CD(-1373575390);
            ccVar = (d5.cc) bfVar.Q(d5.c7.B);
        } else {
            bfVar.CD(-1373576289);
        }
        bfVar.Z(false);
        return ccVar;
    }

    public static final LinkedHashSet BG(d68.hb hbVar, h9.m mVar) {
        if (((h9.bf) mVar).Q(d68.t.B) == null) {
            return p52.bs.B8(hbVar.KF, p52.t.C0(new d68.bg[]{null, null}));
        }
        o80.k.T();
        return null;
    }

    public static final j6.w BH(j6.w wVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        if (((Boolean) bfVar.Q(k67.r.B)).booleanValue()) {
            bfVar.CD(1083850977);
        } else {
            bfVar.CD(1083851546);
            wVar = m1.x.P(wVar, (p69.k) g51.r.C(bfVar, false, new d37.cr((byte) 15)));
        }
        bfVar.Z(false);
        return wVar;
    }

    public static final boolean BJ(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        return (layoutParams instanceof WindowManager.LayoutParams) && (((WindowManager.LayoutParams) layoutParams).flags & 8192) != 0;
    }

    public static final d69.bp BK(d68.fc fcVar, d69.g1 g1Var, p90.b8 b8Var) {
        d68.f8 f8Var = fcVar.D;
        int i = 0;
        int i24 = 0;
        Class cls = null;
        return new d69.bp(f8Var != null ? f8Var.B : null, new d37.gd(g1Var, d69.g1.class, "isError", "isError()Z", 0, (byte) 24), new j1(i24, g1Var, cls, "", "eaaf168be7b6", i, (byte) 10), new j1(i24, g1Var, cls, "", "0563f4f70403", i, (byte) 11), b8Var);
    }

    public static final d69.c7 BL(d68.fc fcVar, d69.g1 g1Var, d69.bp bpVar, p69.g gVar, p90.b8 b8Var) {
        return new d69.c7(new b70(g1Var, fcVar, (byte) 3), new kv(bpVar, g1Var), new j1(0, g1Var, null, "", "7aebb1023312", 0, (byte) 12), new kj(fcVar, g1Var, (byte) 5), gVar, b8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final d69.f0 BM(d69.g1 g1Var, d69.bp bpVar, d69.c7 c7Var, com.anthropic.claude.artifact.frame.state.c cVar, boolean z, boolean z8, p69.g gVar, p69.g gVar2, p69.g gVar3, p69.g gVar4, p69.b bVar, p69.g gVar5, p69.b bVar2, p90.b8 b8Var) {
        return new d69.f0(new kv(g1Var, bpVar, (byte) 0), new kv(g1Var, bpVar, (byte) 1), new kj(c7Var, bpVar, (byte) 4), cVar, new d37.gd(g1Var, d69.g1.class, "declaredHostCaps", "getDeclaredHostCaps()Ljava/util/Set;", 0, (byte) 25), new d47.dh((byte) 0, z), z8, gVar, gVar2, gVar3, new h5(g1Var, (byte) 3), gVar4, new d25.p(g1Var, bVar, gVar5, c7Var, bpVar, (byte) 13), new d68.h6(1, c7Var, null, "", "b008a67fe8cb", 0, (byte) 28), new d68.h6(1, c7Var, 0 == true ? 1 : 0, "", "97d0e7fb8c1f", 0, (byte) 29), new d68.h6(1, g1Var, 0 == true ? 1 : 0, "", "5d914e2ca5cb", 0, (byte) 27), new j3(bVar2, g1Var), new d52.bf(bVar2, (byte) 18), new d52.bf(bVar2, (byte) 19), new kg(2, g1Var, null, "", "1f9b6c4f9bb8", 0, (byte) 1), b8Var);
    }

    public static final void BN(qg qgVar, h23.cc ccVar) {
        if (ccVar instanceof h23.cb) {
            qgVar.B.invoke(Integer.valueOf(((h23.cb) ccVar).B));
            return;
        }
        if (ccVar instanceof h23.c9) {
            qgVar.C.invoke(Integer.valueOf(((h23.c9) ccVar).B.size()));
            return;
        }
        if (ccVar.equals(h23.c7.CH) || ccVar.equals(h23.c8.CH) || ccVar.equals(h23.c5.CH) || ccVar.equals(h23.c6.CH) || ccVar.equals(h23.c4.CH)) {
            return;
        }
        o80.k.X();
    }

    public static final h23.bg BP(g35.j jVar, int i) {
        String strD;
        if (i > 99) {
            strD = ((g35.b) jVar).D(R.string._0_resource_name_obfuscated_res_0x7f1402ab, 99);
        } else {
            strD = ((g35.b) jVar).D(R.string._0_resource_name_obfuscated_res_0x7f1402aa, Integer.valueOf(i));
        }
        return new h23.bg(strD, ((g35.b) jVar).B(R.plurals._0_resource_name_obfuscated_res_0x7f12001e, i, Integer.valueOf(i)));
    }

    /* JADX WARN: Code duplicated, block: B:127:0x023b  */
    /* JADX WARN: Code duplicated, block: B:176:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:204:0x032a  */
    /* JADX WARN: Code duplicated, block: B:211:0x033f  */
    /* JADX WARN: Code duplicated, block: B:218:0x0356  */
    /* JADX WARN: Code duplicated, block: B:239:0x039c  */
    /* JADX WARN: Code duplicated, block: B:280:0x04cd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [d69.c7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v9, types: [d69.c7] */
    /* JADX WARN: Type inference failed for: r16v2, types: [d69.c7] */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.lang.Object, p70.m] */
    /* JADX WARN: Type inference failed for: r25v1, types: [java.lang.Object, p70.m] */
    /* JADX WARN: Type inference failed for: r29v0, types: [d47.bd] */
    /* JADX WARN: Type inference failed for: r39v0, types: [d71.kx] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11, types: [d69.c7] */
    /* JADX WARN: Type inference failed for: r8v1, types: [h9.bf, h9.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11, types: [h9.bf, h9.m] */
    public static final q BQ(final d68.fc fcVar, final Set set, final d69.bg bgVar, final p69.b bVar, final p69.j jVar, final p69.l lVar, final p69.j jVar2, final p69.g gVar, final p69.j jVar3, final p69.g gVar2, final p69.g gVar3, final p69.g gVar4, final p69.g gVar5, final p69.g gVar6, final p69.g gVar7, final p69.g gVar8, int i, p69.b bVar2, final int i24, final boolean z, final boolean z8, final p69.g gVar9, final p69.g gVar10, final d69.j jVar4, final d68.d8 d8Var, final Object obj, final k84.g0 g0Var, final d70.b5 b5Var, final g56.k kVar, jg jgVar, final p69.g gVar11, final d68.h9 h9Var, final p69.b bVar3, g36.r rVar, final d70.c cVar, final d70.c1 c1Var, final boolean z10, boolean z11, h9.m mVar, int i39, int i100, int i101, int i102) {
        jj jjVar;
        boolean z12;
        ?? r13;
        d69.cx cxVar;
        boolean z13;
        q qVar;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        jg jgVar2 = jgVar;
        g62.c cVar2 = (g62.c) g17.b.C(g62.c.class, mVar);
        final k64.n nVar = (k64.n) g17.b.C(k64.n.class, mVar);
        final h34.kt ktVar = (h34.kt) g17.b.C(h34.kt.class, mVar);
        final k84.dj djVar = (k84.dj) g17.b.C(k84.dj.class, mVar);
        final d57.b3 b3Var = (d57.b3) g17.b.C(d57.b3.class, mVar);
        final k84.h6 h6Var = (k84.h6) g17.b.C(k84.h6.class, mVar);
        final k84.hn hnVar = (k84.hn) g17.b.C(k84.hn.class, mVar);
        final d3 d3Var = (d3) ((h9.bf) mVar).Q(d4.B);
        int i103 = (i101 & 3670016) ^ 1572864;
        boolean z20 = true;
        if ((i103 <= 1048576 || !((h9.bf) mVar).N(cVar2)) && (i101 & 1572864) != 1048576) {
            z20 = false;
        }
        int i104 = 0;
        Class cls = null;
        int i105 = 0;
        final ?? r24 = (p70.m) g51.r.C(mVar, z20, new j1(i104, cVar2, cls, "", "7470168de58f", i105, (byte) 14));
        boolean z21 = true;
        if ((i103 <= 1048576 || !((h9.bf) mVar).N(cVar2)) && (i101 & 1572864) != 1048576) {
            z21 = false;
        }
        final ?? r25 = (p70.m) g51.r.C(mVar, z21, new j1(i104, cVar2, cls, "", "6494c51b6f2e", i105, (byte) 15));
        ?? r14 = 0;
        final p69.j jVar5 = (p69.j) g51.r.C(mVar, false, new c77.f((byte) 27));
        if (b5Var == null) {
            jgVar2 = null;
        }
        Object obj2 = h9.l.B;
        if (jgVar2 != null) {
            ?? r10 = (h9.bf) mVar;
            r10.CD(1598619644);
            boolean zL = r10.L(jgVar2);
            boolean z22 = true;
            if ((((i102 & 234881024) ^ 100663296) <= 67108864 || !r10.L(gVar11)) && (i102 & 100663296) != 67108864) {
                z22 = false;
            }
            boolean z23 = zL | z22;
            boolean z24 = true;
            if ((((i39 & 7168) ^ 3072) <= 2048 || !r10.L(bVar)) && (i39 & 3072) != 2048) {
                z24 = false;
            }
            boolean z25 = z23 | z24;
            boolean z26 = true;
            if ((((i39 & 57344) ^ 24576) <= 16384 || !r10.L(jVar)) && (i39 & 24576) != 16384) {
                z26 = false;
            }
            boolean z27 = z25 | z26;
            boolean z28 = true;
            if ((((i39 & 458752) ^ 196608) <= 131072 || !r10.L(lVar)) && (i39 & 196608) != 131072) {
                z28 = false;
            }
            boolean z29 = z27 | z28;
            boolean z30 = true;
            if ((((i39 & 3670016) ^ 1572864) <= 1048576 || !r10.L(jVar2)) && (i39 & 1572864) != 1048576) {
                z30 = false;
            }
            boolean z31 = z29 | z30;
            boolean z32 = true;
            if ((((i39 & 29360128) ^ 12582912) <= 8388608 || !r10.L(gVar)) && (i39 & 12582912) != 8388608) {
                z32 = false;
            }
            boolean z33 = z31 | z32;
            boolean z34 = true;
            if ((((i39 & 234881024) ^ 100663296) <= 67108864 || !r10.L(jVar3)) && (i39 & 100663296) != 67108864) {
                z34 = false;
            }
            boolean z35 = z33 | z34;
            boolean z36 = true;
            if ((((i39 & 1879048192) ^ 805306368) <= 536870912 || !r10.L(gVar2)) && (i39 & 805306368) != 536870912) {
                z36 = false;
            }
            boolean zL2 = r10.L(r25) | r10.L(r24) | z36 | z35;
            boolean z37 = true;
            if ((((i100 & 234881024) ^ 100663296) <= 67108864 || !r10.J(i24)) && (i100 & 100663296) != 67108864) {
                z37 = false;
            }
            boolean zL3 = zL2 | z37 | r10.L(bVar3);
            boolean z38 = true;
            if ((((i39 & 14) ^ 6) <= 4 || !r10.N(fcVar)) && (i39 & 6) != 4) {
                z38 = false;
            }
            boolean z39 = zL3 | z38 | ((((i101 & 896) ^ 384) > 256 && r10.L(gVar10)) || (i101 & 384) == 256) | ((((i39 & 896) ^ 384) > 256 && r10.N(bgVar)) || (i39 & 384) == 256);
            boolean z40 = true;
            if ((((i101 & 29360128) ^ 12582912) <= 8388608 || !r10.N(nVar)) && (i101 & 12582912) != 8388608) {
                z40 = false;
            }
            boolean z41 = z39 | z40;
            boolean z42 = true;
            if ((((i101 & 234881024) ^ 100663296) <= 67108864 || !r10.N(ktVar)) && (i101 & 100663296) != 67108864) {
                z42 = false;
            }
            boolean z43 = z41 | z42;
            if (((i100 & 1879048192) ^ 805306368) <= 536870912 || !r10.M(z)) {
                z14 = (i100 & 805306368) == 536870912;
            }
            boolean z44 = z43 | z14;
            boolean z45 = true;
            if ((((i101 & 14) ^ 6) <= 4 || !r10.M(z8)) && (i101 & 6) != 4) {
                z45 = false;
            }
            boolean z46 = z44 | z45;
            boolean z47 = true;
            if ((((i101 & 112) ^ 48) <= 32 || !r10.L(gVar9)) && (i101 & 48) != 32) {
                z47 = false;
            }
            boolean z48 = z46 | z47;
            boolean z49 = true;
            if ((((i100 & 896) ^ 384) <= 256 || !r10.L(gVar5)) && (i100 & 384) != 256) {
                z49 = false;
            }
            boolean z50 = z48 | z49;
            boolean z51 = true;
            if ((((i100 & 7168) ^ 3072) <= 2048 || !r10.L(gVar6)) && (i100 & 3072) != 2048) {
                z51 = false;
            }
            boolean z52 = z50 | z51;
            boolean z53 = true;
            if ((((i100 & 57344) ^ 24576) <= 16384 || !r10.L(gVar7)) && (i100 & 24576) != 16384) {
                z53 = false;
            }
            boolean z54 = z52 | z53;
            boolean z55 = true;
            if ((((i101 & 7168) ^ 3072) <= 2048 || !r10.L(jVar4)) && (i101 & 3072) != 2048) {
                z55 = false;
            }
            boolean z56 = z54 | z55;
            if (((i100 & 458752) ^ 196608) <= 131072 || !r10.L(gVar8)) {
                z15 = (i100 & 196608) == 131072;
            }
            boolean z57 = z56 | z15;
            boolean z58 = true;
            if ((((i102 & 1879048192) ^ 805306368) <= 536870912 || !r10.N(h9Var)) && (i102 & 805306368) != 536870912) {
                z58 = false;
            }
            boolean z59 = z57 | z58;
            boolean z60 = true;
            if ((((i39 & 112) ^ 48) <= 32 || !r10.N(set)) && (i39 & 48) != 32) {
                z60 = false;
            }
            boolean z61 = z59 | z60;
            boolean z62 = true;
            if ((((i101 & 1879048192) ^ 805306368) <= 536870912 || !r10.N(djVar)) && (i101 & 805306368) != 536870912) {
                z62 = false;
            }
            boolean z63 = z61 | z62;
            if (((i102 & 14) ^ 6) <= 4 || !r10.N(b3Var)) {
                z16 = (i102 & 6) == 4;
            }
            boolean z64 = z63 | z16;
            if (((i102 & 112) ^ 48) <= 32 || !r10.N(h6Var)) {
                z17 = (i102 & 48) == 32;
            }
            boolean z65 = z64 | z17;
            if (((i102 & 896) ^ 384) <= 256 || !r10.N(hnVar)) {
                z18 = (i102 & 384) == 256;
            }
            boolean z66 = z65 | z18;
            boolean z67 = true;
            if ((((i101 & 57344) ^ 24576) <= 16384 || !r10.N(d8Var)) && (i101 & 24576) != 16384) {
                z67 = false;
            }
            boolean zN = z66 | z67 | r10.N(obj);
            boolean z68 = true;
            if ((((i102 & 7168) ^ 3072) <= 2048 || !r10.N(g0Var)) && (i102 & 3072) != 2048) {
                z68 = false;
            }
            boolean z69 = zN | z68;
            if (((i102 & 57344) ^ 24576) <= 16384 || !r10.N(d3Var)) {
                z19 = (i102 & 24576) == 16384;
            }
            boolean zN2 = z69 | z19 | r10.N(b5Var);
            boolean z70 = true;
            if ((((i102 & 3670016) ^ 1572864) <= 1048576 || !r10.J(kVar.ordinal())) && (i102 & 1572864) != 1048576) {
                z70 = false;
            }
            boolean zM = r10.M(z10) | r10.N(cVar) | z70 | zN2 | r10.N(c1Var);
            boolean z71 = true;
            if ((((i100 & 14) ^ 6) <= 4 || !r10.L(gVar3)) && (i100 & 6) != 4) {
                z71 = false;
            }
            boolean z72 = zM | z71;
            boolean z73 = true;
            if ((((i100 & 112) ^ 48) <= 32 || !r10.L(gVar4)) && (i100 & 48) != 32) {
                z73 = false;
            }
            final jg jgVar3 = jgVar2;
            p69.g gVar12 = (p69.g) g51.r.C(mVar, z73 | z72, new p69.g() { // from class: d71.kw
                @Override // p69.g
                public final Object invoke(Object obj3) {
                    return new jj(jgVar3, gVar11, new kz(bVar, jVar, lVar, jVar2, gVar, jVar3, gVar2, r24, r25, (p90.b8) obj3, jVar5, i24, bVar3, fcVar, gVar10, bgVar, nVar, ktVar, z, z8, gVar9, gVar5, gVar6, gVar7, gVar8, set, djVar, b3Var, h6Var, hnVar, d8Var, obj, g0Var, d3Var, b5Var, kVar, cVar, c1Var, z10, gVar3, gVar4, jVar4, h9Var));
                }
            });
            r10.CD(2094004651);
            jgVar2.R.N();
            p90.b8 b8Var = jgVar2.B;
            jjVar = jgVar2.J;
            if (jjVar == null) {
                jjVar = null;
                if (!jgVar2.Q) {
                    p96.f fVarD = p90.b9.D(b8Var.CG().BV(new p90.c8((p90.c7) b8Var.CG().F0(p90.b5.CG))));
                    jjVar = (jj) gVar12.invoke(fVarD);
                    jgVar2.J = jjVar;
                    jgVar2.K = fVarD;
                }
            }
            Object objBV = r10.BV();
            if (objBV == obj2) {
                objBV = d37.b5.M(r10);
            }
            h9.j.H(jgVar2, objBV, (p69.g) g51.r.C(r10, r10.L(jgVar2) | r10.N(objBV), new hq(jgVar2, objBV, (byte) 1)), r10);
            r14 = 0;
            if (jjVar == null) {
                r10.Z(false);
                jjVar = null;
            } else {
                B2(jjVar, r10, 0);
                r10.Z(false);
            }
            r10.Z(false);
        } else {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1600294512);
            bfVar.Z(false);
            jjVar = null;
        }
        if (jjVar != null) {
            jjVar.G.setValue(kVar);
        }
        if (jgVar2 != null) {
            z12 = jjVar == null;
        }
        h9.c6 c6VarBS = h9.j.BS(gVar3, mVar);
        h9.c6 c6VarBS2 = h9.j.BS(gVar4, mVar);
        p69.b bVar4 = (p69.b) r24;
        p69.b bVar5 = (p69.b) r25;
        ?? bdVar = new d47.bd((Object) fcVar, (Object) bgVar, (Object) nVar, (Object) ktVar, (byte) 9);
        l0 l0Var = null;
        if (jjVar != null && (qVar = jjVar.H) != null) {
            l0Var = new l0(qVar.B, qVar.D, qVar.F, qVar.G, qVar.H, qVar.J);
        }
        ?? kxVar = new kx(jjVar, fcVar, djVar, b3Var, h6Var, hnVar, d3Var, kVar, set, g0Var, b5Var, z12, cVar, c1Var, z10, c6VarBS, c6VarBS2);
        int i106 = i101 << 18;
        int i107 = ((i100 >> 12) & 524286) | (i106 & 3670016) | (i106 & 29360128) | (i106 & 234881024) | (i106 & 1879048192);
        int i108 = i101 >> 12;
        int i109 = (i108 & 112) | (i108 & 14) | 196608 | ((i102 >> 21) & 896);
        g16.b0 b0Var = jb.B;
        ?? r11 = (h9.bf) mVar;
        Object objBV2 = r11.BV();
        if (objBV2 == obj2) {
            objBV2 = h9.j.B0(r11);
            r11.CQ(objBV2);
        }
        p90.b8 b8Var2 = (p90.b8) objBV2;
        d69.g1 g1Var = l0Var != null ? l0Var.B : null;
        if (g1Var == null) {
            r11.CD(-1166473581);
            boolean zL4 = r11.L(fcVar.C);
            Object objBV3 = r11.BV();
            if (zL4 || objBV3 == obj2) {
                objBV3 = new d69.g1(!(bVar.invoke() instanceof d69.fx), jVar, lVar, jVar2, bVar4, bVar5, b8Var2, jVar5, gVar, jVar3, i24, bVar3, gVar2);
                r11.CQ(objBV3);
            }
            g1Var = (d69.g1) objBV3;
            r11.Z(r14);
        } else {
            r11.CD(-1007459970);
            r11.Z(r14);
        }
        h9.c6 c6VarBS3 = h9.j.BS(gVar5, r11);
        h9.c6 c6VarBS4 = h9.j.BS(gVar6, r11);
        h9.c6 c6VarBS5 = h9.j.BS(gVar7, r11);
        h9.c6 c6VarBS6 = h9.j.BS(gVar8, r11);
        h9.c6 c6VarBS7 = h9.j.BS(jVar4, r11);
        h9.c6 c6VarBS8 = h9.j.BS(gVar10, r11);
        h9.c6 c6VarBS9 = h9.j.BS(h9Var, r11);
        h9.c6 c6VarBS10 = h9.j.BS(gVar9, r11);
        d69.bp bpVar = l0Var != null ? l0Var.G : null;
        if (bpVar == null) {
            r11.CD(-1165311949);
            boolean zL5 = r11.L(fcVar.C);
            Object objBV4 = r11.BV();
            if (zL5 || objBV4 == obj2) {
                objBV4 = BK(fcVar, g1Var, b8Var2);
                r11.CQ(objBV4);
            }
            bpVar = (d69.bp) objBV4;
            r11.Z(r14);
        } else {
            r11.CD(-1007422498);
            r11.Z(r14);
        }
        if (l0Var != null) {
            r14 = l0Var.F;
        }
        byte b = 0;
        if (r14 == 0) {
            r11.CD(-1165177378);
            boolean zL6 = r11.L(fcVar.C) | r11.L(bpVar);
            Object objBV5 = r11.BV();
            if (zL6 || objBV5 == obj2) {
                objBV5 = BL(fcVar, g1Var, bpVar, new b61.b(c6VarBS8, (byte) 17), b8Var2);
                r11.CQ(objBV5);
            }
            r11.Z(false);
            r13 = (d69.c7) objBV5;
        } else {
            r11.CD(-1007418312);
            r11.Z(false);
            r13 = r14;
        }
        com.anthropic.claude.artifact.frame.state.c cVar3 = l0Var != null ? l0Var.C : null;
        if (cVar3 == null) {
            r11.CD(-1007407675);
            boolean zL7 = r11.L(g1Var) | r11.L(r13) | r11.L(bpVar);
            Object objBV6 = r11.BV();
            if (zL7 || objBV6 == obj2) {
                objBV6 = new j9(r13, bpVar, g1Var, b);
                r11.CQ(objBV6);
            }
            cVar3 = (com.anthropic.claude.artifact.frame.state.c) bdVar.invoke((p69.j) objBV6, r11, 0);
            r11.Z(false);
        } else {
            r11.CD(-1007408264);
            r11.Z(false);
        }
        d69.f0 f0Var = l0Var != null ? l0Var.D : null;
        if (f0Var == null) {
            r11.CD(-1164700691);
            boolean zL8 = r11.L(fcVar.C) | r11.L(cVar3) | r11.L(r13) | r11.L(bpVar);
            Object objBV7 = r11.BV();
            if (zL8 || objBV7 == obj2) {
                objBV7 = BM(g1Var, bpVar, r13, cVar3, z, z8, new b61.b(c6VarBS10, (byte) 18), new b61.b(c6VarBS3, (byte) 19), new b61.b(c6VarBS4, (byte) 20), new b61.b(c6VarBS5, (byte) 21), new gq(c6VarBS7, (byte) 3), new b61.b(c6VarBS6, (byte) 16), new gq(c6VarBS9, (byte) 4), b8Var2);
                r11.CQ(objBV7);
            }
            f0Var = (d69.f0) objBV7;
            r11.Z(false);
        } else {
            r11.CD(-1007402780);
            r11.Z(false);
        }
        jb.F((p69.b) g51.r.C(r11, r11.L(c6VarBS9), new gq(c6VarBS9, (byte) 5)), g1Var, f0Var, r11, 0);
        Boolean bool = (Boolean) g1Var.KF.getValue();
        bool.getClass();
        boolean zL9 = r11.L(g1Var);
        boolean z74 = true;
        if ((((i107 & 7168) ^ 3072) <= 2048 || !r11.L(bVar2)) && (i107 & 3072) != 2048) {
            z74 = false;
        }
        h47.d.W(bool, null, (p69.g) g51.r.C(r11, z74 | zL9, new j3(g1Var, bVar2)), r11, 0, 2);
        h47.d.M(z9.v.ON_STOP, null, (p69.b) g51.r.C(r11, r11.L(g1Var), new d68.ch(g1Var, (byte) 8)), r11, 6, 2);
        d69.g1 g1Var2 = g1Var;
        if (l0Var != null) {
            r11.CD(-1007365763);
            r11.Z(false);
            cxVar = l0Var.H;
        } else {
            r11.CD(-1163548421);
            boolean zL10 = r11.L(f0Var) | r11.L(g1Var) | r11.L(bpVar) | r11.L(r13);
            boolean z75 = true;
            if ((((i109 & 14) ^ 6) <= 4 || !r11.L(d8Var)) && (i109 & 6) != 4) {
                z75 = false;
            }
            boolean zL11 = r11.L(obj) | z75 | zL10;
            Object objBV8 = r11.BV();
            if (zL11 || objBV8 == obj2) {
                objBV8 = d8Var != null ? new d69.cx(d8Var, obj, new c18.t(g1Var2, f0Var, r13, bpVar, (byte) 25)) : null;
                r11.CQ(objBV8);
            }
            cxVar = (d69.cx) objBV8;
            r11.Z(false);
        }
        h9.j.J(cxVar, (p69.g) g51.r.C(r11, r11.N(l0Var) | r11.L(cxVar), new hq(l0Var, cxVar, (byte) 2)), r11);
        q qVar2 = (q) kxVar.invoke(new l0(g1Var2, cVar3, f0Var, r13, bpVar, cxVar), r11, 0);
        int i110 = k84.hn.F;
        jb.B(g1Var, i24, i, qVar2.R, bVar2, (p69.g) ((p70.m) g51.r.C(r11, r11.N(qVar2), new d68.h6(1, qVar2, null, "", "9a32c727db42", 0, (byte) 22))), r11, ((i107 >> 9) & 112) | (i107 & 896) | 4096 | ((i107 << 3) & 57344));
        if (rVar != null) {
            r11.CD(-1007338342);
            z13 = !((Boolean) k67.bc_.B7(r11).getValue()).booleanValue();
            r11.Z(false);
        } else {
            r11.CD(-1162716293);
            r11.Z(false);
            z13 = false;
        }
        if (z13) {
            r11.CD(-1007337030);
            h9.j.P(g1Var, rVar, (p69.j) g51.r.C(r11, r11.L(g1Var) | r11.N(rVar), new d69.fp((Object) g1Var, (Object) rVar, (byte) 9)), r11);
        } else {
            r11.CD(-1162609586);
        }
        r11.Z(false);
        if (rVar == null || !z11) {
            r11.CD(-1162340754);
            r11.Z(false);
        } else {
            r11.CD(-1162559862);
            h9.c6 c6VarW = f81.b9.W(((z9.b4) r11.Q(b00.b1.B)).getLifecycle(), r11);
            h9.j.N(g1Var, rVar, c6VarW, (p69.j) g51.r.C(r11, r11.L(g1Var) | r11.N(rVar) | r11.L(c6VarW), new d67.v(g1Var, rVar, c6VarW, (byte) 14)), r11);
            r11.Z(false);
        }
        return qVar2;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0283  */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    public static final q BR(d68.fc fcVar, Set set, p69.b bVar, p69.j jVar, p69.l lVar, p69.j jVar2, p69.g gVar, p69.j jVar3, p69.g gVar2, p69.g gVar3, p69.g gVar4, d69.fq fqVar, p69.g gVar5, int i, p69.b bVar2, int i24, boolean z, boolean z8, p69.g gVar6, p69.g gVar7, d69.j jVar4, d68.d8 d8Var, Object obj, jg jgVar, d68.h9 h9Var, h9.m mVar, int i39, int i100, int i101) {
        boolean z10;
        p69.g gVar8;
        d70.c1 c1Var;
        g56.k kVarN;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1762981784);
        g16.b2 b2VarB = g17.b.B(bfVar);
        boolean zL = bfVar.L(b2VarB);
        if (((i39 & 112) ^ 48) <= 32 || !bfVar.L(set)) {
            z10 = (i39 & 48) == 32;
        }
        boolean z11 = z10 | zL;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        if (z11 || objBV == bsVar) {
            if (set.contains(d68.bg.SelectionMenu) && b2VarB.J(g3.class, null) != null) {
                o80.k.T();
                return null;
            }
            bfVar.CQ(set);
            objBV = set;
        }
        Set set2 = (Set) objBV;
        bfVar.Z(false);
        h9.b0 b0Var = m4.bf.C;
        Context applicationContext = ((Context) bfVar.Q(b0Var)).getApplicationContext();
        g62.c cVar = (g62.c) g17.b.C(g62.c.class, bfVar);
        Class<g66.bg> cls = g66.bg.class;
        g66.bg bgVar = (g66.bg) g17.b.C(g66.bg.class, bfVar);
        boolean zL2 = bfVar.L(applicationContext) | bfVar.L(cVar) | bfVar.L(bgVar);
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == bsVar) {
            applicationContext.getClass();
            d37.gd gdVar = new d37.gd(bgVar, cls, "isHidden", "isHidden()Z", 0, (byte) 26);
            DateTimeFormatter dateTimeFormatter = h34.h8.B;
            objBV2 = Build.VERSION.SDK_INT >= 29 ? new h34.h7(applicationContext, cVar, gdVar) : new h34.gz(applicationContext, gdVar);
            bfVar.CQ(objBV2);
        }
        h34.jd jdVar = (h34.jd) objBV2;
        f81.n nVar = h34.h2.B;
        bfVar.CD(-557304011);
        if (h34.h0.B) {
            gVar8 = h34.h2.B;
        } else {
            Context applicationContext2 = ((Context) bfVar.Q(b0Var)).getApplicationContext();
            Object objQ = bfVar.Q(b7.s.B);
            b6.s sVar = objQ instanceof b6.s ? (b6.s) objQ : null;
            boolean zL3 = bfVar.L(sVar);
            Object objBV3 = bfVar.BV();
            if (zL3 || objBV3 == bsVar) {
                objBV3 = null;
                if (sVar != null) {
                    Handler handler = h34.mv.B;
                    if (sVar.getLifecycle().C() != z9.w.CF) {
                        h34.mv.F = sVar;
                        LinkedHashMap linkedHashMap = h34.mv.D;
                        if (!linkedHashMap.containsKey(sVar)) {
                            linkedHashMap.put(sVar, sVar.getActivityResultRegistry().D("com.anthropic.claude.filedownload.publicDownloadsAccess", new c1.m(), new h34.ms((byte) 0)));
                            sVar.getLifecycle().B(new d79.d(sVar, (byte) 1));
                        }
                    }
                    objBV3 = p51.b2.B;
                }
                bfVar.CQ(objBV3);
            }
            gVar8 = (p69.g) g51.r.C(bfVar, bfVar.L(applicationContext2), new h34.h1(applicationContext2, z13 ? 1 : 0));
        }
        bfVar.Z(false);
        g12.z zVar = (g12.z) g17.b.C(g12.z.class, bfVar);
        g12.j jVar5 = (g12.j) g17.b.C(g12.j.class, bfVar);
        g25.m mVar2 = (g25.m) g17.b.C(g25.m.class, bfVar);
        g62.c cVar2 = (g62.c) g17.b.C(g62.c.class, bfVar);
        g33.n nVar2 = (g33.n) g17.b.C(g33.n.class, bfVar);
        boolean zL4 = bfVar.L(jdVar) | bfVar.L(gVar8) | bfVar.L(zVar) | bfVar.L(jVar5) | bfVar.L(mVar2) | bfVar.L(cVar2) | bfVar.L(nVar2) | bfVar.L(null);
        Object objBV4 = bfVar.BV();
        if (zL4 || objBV4 == bsVar) {
            objBV4 = new d69.bg(p90.b9.BH(zVar, jVar5.B()), jVar5.C(), new vc(3, mVar2, null, "", "eb8f480f9d05", 0, (byte) 5), new io.sentry.internal.debugmeta.d(jdVar, nVar2), new j1(0, cVar2, z14 ? 1 : 0, "", "aa85cd815312", 0, (byte) 0), nVar2, gVar8);
            bfVar.CQ(objBV4);
        }
        d69.bg bgVar2 = (d69.bg) objBV4;
        bfVar.CD(2084914075);
        g16.b2 b2VarB2 = g17.b.B(bfVar);
        boolean zL5 = bfVar.L(b2VarB2);
        Object objBV5 = bfVar.BV();
        if (zL5 || objBV5 == bsVar) {
            objBV5 = (k84.s) b2VarB2.J(k84.s.class, null);
            bfVar.CQ(objBV5);
        }
        k84.s sVar2 = (k84.s) objBV5;
        bfVar.Z(false);
        bfVar.CD(274532214);
        g16.b2 b2VarB3 = g17.b.B(bfVar);
        boolean zL6 = bfVar.L(b2VarB3);
        Object objBV6 = bfVar.BV();
        if (zL6 || objBV6 == bsVar) {
            objBV6 = (d70.b5) b2VarB3.J(d70.b5.class, null);
            bfVar.CQ(objBV6);
        }
        d70.b5 b5Var = (d70.b5) objBV6;
        bfVar.Z(false);
        bfVar.CD(1763025048);
        g16.b2 b2VarB4 = g17.b.B(bfVar);
        boolean zL7 = bfVar.L(b2VarB4);
        Object objBV7 = bfVar.BV();
        if (zL7 || objBV7 == bsVar) {
            objBV7 = (d70.c) b2VarB4.J(d70.c.class, null);
            bfVar.CQ(objBV7);
        }
        d70.c cVar3 = (d70.c) objBV7;
        bfVar.Z(false);
        bfVar.CD(1763028871);
        g16.b2 b2VarB5 = g17.b.B(bfVar);
        boolean zL8 = bfVar.L(b2VarB5);
        Object objBV8 = bfVar.BV();
        Object obj2 = objBV8;
        if (zL8 || objBV8 == bsVar) {
            d70.c1 c1Var2 = (d70.c1) b2VarB5.J(d70.c1.class, null);
            if (c1Var2 == null || !((g48.b) c1Var2.C).C()) {
                c1Var = null;
            } else {
                boolean zBooleanValue = ((Boolean) c1Var2.B.invoke()).booleanValue();
                c1Var = c1Var2;
                if (!zBooleanValue) {
                    c1Var = null;
                }
            }
            bfVar.CQ(c1Var);
            obj2 = c1Var;
        }
        d70.c1 c1Var3 = (d70.c1) obj2;
        bfVar.Z(false);
        bfVar.CD(1606555453);
        g16.b2 b2VarB6 = g17.b.B(bfVar);
        boolean zL9 = bfVar.L(b2VarB6);
        Object objBV9 = bfVar.BV();
        if (zL9 || objBV9 == bsVar) {
            objBV9 = (g56.bg) b2VarB6.J(g56.bg.class, null);
            bfVar.CQ(objBV9);
        }
        g56.bg bgVar3 = (g56.bg) objBV9;
        bfVar.Z(false);
        if (bgVar3 == null || (kVarN = ((g56.b9) bgVar3).N()) == null) {
            kVarN = g56.k.DEFAULT;
        }
        bfVar.CD(1763035585);
        g16.b2 b2VarB7 = g17.b.B(bfVar);
        boolean zL10 = bfVar.L(b2VarB7);
        Object objBV10 = bfVar.BV();
        if (zL10 || objBV10 == bsVar) {
            objBV10 = Boolean.valueOf(((g2) b2VarB7.J(g2.class, null)) != null);
            bfVar.CQ(objBV10);
        }
        boolean zBooleanValue2 = ((Boolean) objBV10).booleanValue();
        bfVar.Z(false);
        bfVar.CD(1763039588);
        g16.b2 b2VarB8 = g17.b.B(bfVar);
        boolean zL11 = bfVar.L(b2VarB8);
        Object objBV11 = bfVar.BV();
        if (zL11 || objBV11 == bsVar) {
            if (b2VarB8.J(g1.class, null) != null) {
                o80.k.T();
                return null;
            }
            objBV11 = Boolean.FALSE;
            bfVar.CQ(objBV11);
        }
        boolean zBooleanValue3 = ((Boolean) objBV11).booleanValue();
        bfVar.Z(false);
        g29.d dVar = (g29.d) g17.b.C(g29.d.class, bfVar);
        byte b = 13;
        p77.b bVar3 = (p70.m) g51.r.C(bfVar, bfVar.N(dVar), new j1(0, dVar, null, "", "23c3b6d4d5a3", 0, b));
        g16.b0 b0Var2 = jb.B;
        bfVar.CD(-154491353);
        g16.b2 b2VarB9 = g17.b.B(bfVar);
        boolean zL12 = bfVar.L(b2VarB9);
        Object objBV12 = bfVar.BV();
        if (zL12 || objBV12 == bsVar) {
            objBV12 = (g36.r) b2VarB9.J(g36.r.class, jb.B);
            if (objBV12 == null) {
                objBV12 = (g36.r) b2VarB9.J(g36.r.class, null);
            }
            bfVar.CQ(objBV12);
        }
        g36.r rVar = (g36.r) objBV12;
        bfVar.Z(false);
        p69.g gVar9 = (p69.g) g51.r.C(bfVar, bfVar.L(fqVar), new d69.fl(fqVar, (byte) 5));
        p69.g gVar10 = (p69.g) g51.r.C(bfVar, bfVar.L(fqVar), new d69.fl(fqVar, (byte) 6));
        p69.g gVar11 = (p69.g) g51.r.C(bfVar, bfVar.L(fqVar), new d69.fl(fqVar, (byte) 7));
        boolean zL13 = bfVar.L(fqVar);
        Object objBV13 = bfVar.BV();
        if (zL13 || objBV13 == bsVar) {
            objBV13 = new d2.fs(fqVar, z12, b);
            bfVar.CQ(objBV13);
        }
        int i102 = i39 << 3;
        int i103 = ((i101 << 12) & 29360128) | ((i101 << 15) & 1879048192);
        t5.d dVar2 = d70.c1.Q;
        return BQ(fcVar, set2, bgVar2, bVar, jVar, lVar, jVar2, gVar, jVar3, gVar2, gVar3, gVar4, gVar9, gVar10, gVar11, gVar5, i, bVar2, i24, z, z8, gVar6, gVar7, jVar4, d8Var, obj, sVar2, b5Var, kVarN, jgVar, (p69.g) objBV13, h9Var, (p69.b) bVar3, rVar, cVar3, c1Var3, zBooleanValue2, zBooleanValue3, bfVar, (i39 & 14) | 512 | (i102 & 7168) | (57344 & i102) | (458752 & i102) | (3670016 & i102) | (i102 & 29360128) | (i102 & 234881024) | (i102 & 1879048192), ((i39 >> 27) & 14) | ((i100 << 9) & 234881024), (i101 << 9) & 523264, i103);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    public static final n8 BS(long j, f3.c cVar, boolean z, h9.m mVar) {
        k65.bd bdVarC9;
        k65.bd bdVar;
        h9.c6 c6VarF;
        h9.bf bfVar = (h9.bf) mVar;
        k65.bb bbVar = (k65.bb) bfVar.Q(k65.b3.C);
        if (bbVar == null) {
            bfVar.CD(-82703741);
            bfVar.Z(false);
            bdVarC9 = null;
        } else {
            bfVar.CD(690068798);
            bdVarC9 = p6.f.C9(bbVar, j, cVar, false, bfVar, 0, 4);
            bfVar.Z(false);
        }
        if (bdVarC9 != null) {
            bdVar = bdVarC9;
            if (z) {
                bdVar = null;
            }
        } else {
            bdVar = null;
        }
        if (bdVar == null) {
            bfVar.CD(-82608447);
            c6VarF = null;
        } else {
            bfVar.CD(-82608446);
            c6VarF = k67.fj.F(bfVar);
        }
        bfVar.Z(false);
        boolean zL = bfVar.L(c6VarF) | bfVar.L(bbVar) | bfVar.L(bdVarC9);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new n8(bbVar, bdVarC9, null, false, c6VarF);
            bfVar.CQ(objBV);
        }
        return (n8) objBV;
    }

    public static final p69.j BT(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = m90.jm.B(-1, 0, null, 6);
            bfVar.CQ(objBV);
        }
        p92.p pVar = (p92.p) objBV;
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = new c1.m();
            bfVar.CQ(objBV2);
        }
        b7.x xVarBK = k26.b4.BK((c1.m) objBV2, (p69.g) g51.r.C(bfVar, bfVar.N(pVar), new e50.k(pVar, (byte) 20)), bfVar, 0);
        boolean zL = bfVar.L(xVarBK);
        Object objBV3 = bfVar.BV();
        if (zL || objBV3 == bsVar) {
            objBV3 = new i55.m(pVar, xVarBK, (byte) 29);
            bfVar.CQ(objBV3);
        }
        p69.j jVar = (p69.j) objBV3;
        return (p69.j) g51.r.C(bfVar, bfVar.L(jVar), new q1(jVar, (byte) 0));
    }

    public static final r5 BV(hf hfVar, h9.m mVar) {
        d69.dw dwVarX;
        int i = 0;
        if (hfVar == null) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-226410435);
            bfVar.Z(false);
            return null;
        }
        q qVar = hfVar.B;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(-226410434);
        boolean zB6 = qVar.F.B6();
        d69.f0 f0Var = qVar.F;
        boolean z = false;
        if (f0Var.B6() && (((dwVarX = f0Var.X()) != null && !dwVarX.C) || ((Boolean) f0Var.KN.getValue()).booleanValue())) {
            z = true;
        }
        r5 r5VarBW = BW(zB6, z, (p69.b) ((p70.m) g51.r.C(bfVar2, bfVar2.N(hfVar), new n5(0, hfVar, null, "", "e3ddb6172687", i, (byte) 5))), bfVar2);
        bfVar2.Z(false);
        return r5VarBW;
    }

    public static final r5 BW(boolean z, boolean z8, p69.b bVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new r5();
            bfVar.CQ(objBV);
        }
        r5 r5Var = (r5) objBV;
        r5Var.B.setValue(Boolean.valueOf(z));
        r5Var.C.setValue(Boolean.valueOf(z8));
        r5Var.D = bVar;
        return r5Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00b7  */
    public static final n8 BX(String str, d68.l5 l5Var, long j, f3.c cVar, float f, h9.m mVar, int i) {
        k65.bd bdVarC9;
        int i24;
        k65.bd bdVarP;
        h9.c6 c6VarF;
        boolean zD;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.C8(-1512645353, new k32.c2(str));
        k65.bb bbVar = (k65.bb) bfVar.Q(k65.b3.C);
        r8 r8VarB8 = g1.B8(l5Var);
        if (bbVar == null) {
            bfVar.CD(352705087);
            bfVar.Z(false);
            bdVarC9 = null;
        } else {
            bfVar.CD(-1512643070);
            bdVarC9 = p6.f.C9(bbVar, j, cVar, false, bfVar, (i >> 3) & 1008, 4);
            bfVar.Z(false);
        }
        k65.bb bbVar2 = null;
        if (bbVar != null && ((Boolean) bbVar.G.invoke()).booleanValue()) {
            bbVar2 = bbVar;
        }
        if (bbVar2 == null) {
            bfVar.CD(352884453);
            bfVar.Z(false);
            bdVarP = null;
        } else {
            bfVar.CD(352884454);
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            float fD3 = dVar.D3(cVar.CF.F(0L, dVar));
            h14.g1 g1Var = h14.g1.B;
            long jL = h14.g1.L(bfVar);
            j93.b3 b3Var = j93.b4.B;
            k65.n nVar = new k65.n(j, fD3, jL, j93.b4.C(bfVar).D());
            long jBC = BC(bfVar);
            long jBD = BD(bfVar);
            long jBD2 = BD(bfVar);
            boolean zG = ((d68.j9) g17.b.C(d68.j9.class, bfVar)).G(str);
            if (r8VarB8 == r8.Standing) {
                i24 = zG ? r8VarB8.CK : 4;
            }
            bdVarP = k65.b3.P(bbVar2, jBC, jBD, jBD2, f, 0.0f, i24, null, null, nVar, null, Boolean.TRUE, null, bfVar, (i & 57344) | 196608, 48, 5504);
            bfVar.Z(false);
        }
        if (bdVarC9 == null) {
            bfVar.CD(353339037);
            c6VarF = null;
        } else {
            bfVar.CD(353339038);
            c6VarF = k67.fj.F(bfVar);
        }
        bfVar.Z(false);
        if (bdVarP != null) {
            bfVar.CD(-1512619974);
            zD = r8VarB8.D(bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(353422299);
            bfVar.Z(false);
            zD = false;
        }
        boolean zL = bfVar.L(c6VarF) | bfVar.L(bbVar) | bfVar.L(bdVarC9) | bfVar.L(bdVarP) | bfVar.M(zD);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new n8(bbVar, bdVarC9, bdVarP, zD, c6VarF);
            bfVar.CQ(objBV);
        }
        n8 n8Var = (n8) objBV;
        bfVar.Z(false);
        return n8Var;
    }

    public static Object BZ(d68.hb hbVar, q qVar, gq gqVar, c72.b9 b9Var) {
        WebView webView;
        p51.j.F(b9Var.CH);
        if (b9Var.CJ) {
            gqVar = (gq) b9Var.CL;
            qVar = (q) b9Var.CK;
            hbVar = (d68.hb) b9Var.CG;
        } else {
            p93.cg cgVarBX = h9.j.BX(new d68.fx(qVar, (byte) 15));
            k3 k3Var = new k3((byte) 9, 2, null);
            b9Var.CG = hbVar;
            b9Var.CK = qVar;
            b9Var.CL = gqVar;
            b9Var.CJ = true;
            Object objB7 = p93.v.B7(cgVarBX, k3Var, b9Var);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        boolean z = hbVar.K1.JX;
        p51.b2 b2Var = p51.b2.B;
        if (z && !hbVar.LD && !((Boolean) hbVar.LF.getValue()).booleanValue()) {
            d69.g1 g1Var = qVar.B;
            d69.f0 f0Var = qVar.F;
            if (!((Boolean) g1Var.MS.getValue()).booleanValue() && (webView = (WebView) qVar.B.K3.getValue()) != null && webView.hasWindowFocus() && hbVar.K8 && !((Boolean) gqVar.invoke()).booleanValue() && f0Var.B2() && !f0Var.B5() && g1Var.S() == null) {
                String str = hbVar.K1.K0;
                Set set = d69.g2.B;
                String strConcat = str != null ? ", request: ".concat(f04.f1.BB(str)) : null;
                if (strConcat == null) {
                    strConcat = "";
                }
                if (g1Var.BR("window.postMessage({ __frame_chrome: true, cmd: \"share\", fromLink: true" + strConcat + " }, location.origin)", false)) {
                    hbVar.QB(f0Var.B0(), false);
                    return b2Var;
                }
            }
            hbVar.QM(true);
        }
        return b2Var;
    }

    public static final void C(final boolean z, final p69.b bVar, final p69.b bVar2, final j6.w wVar, final boolean z8, final boolean z10, final String str, final long j, final p69.j jVar, h9.m mVar, final int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(804543776);
        int iGX = g51.d.GX(bfVar, jVar, i, g51.d.DX(bfVar, j, i, 0, g51.d.DM(bfVar, str, i, 0, g51.d.D6(bfVar, z10, i, 0, g51.d.CP(bfVar, z8, i, 0, g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, z, i, i)))))))));
        if (g51.d.J7(bfVar, iGX)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            j6.l lVar = j6.c.JZ;
            e4.m mVar2 = new e4.m(6.0f, true, new f62.bs((byte) 9));
            k56.q4 q4VarBW = k56.cr.BW(false, 7);
            n1.r rVar = new n1.r(0);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c2, bfVar);
            if (bVar2 == null) {
                strS = null;
            }
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, n1.x.C(k56.cr.BP(sVar, k56.cr.Q(sVar, null, q4VarBW, false, null, rVar, strS, bVar2, false, bVar, 140).TS(k56.c8.B), 4.0f), false, (p69.g) g51.r.C(bfVar, g51.r.D(iGX, 36), new db(z, bVar, (byte) 0))), e4.dc.B(mVar2, lVar, bfVar, 54));
            g98.c cVar = g98.d.F;
            g98.d dVar = cVar.PB;
            j93.b3 b3Var = j93.b4.B;
            long jBQ = j93.b4.B(bfVar).B.BQ();
            g98.l lVar2 = g98.l.CH;
            g98.j.D(dVar, null, null, lVar2, jBQ, bfVar, 3120, 4);
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f14020d;
            if (!z10) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f141b2a;
                if (z8) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1400c8;
                }
            }
            h0.kt.C(g35.f.S(i24, bfVar), new e4.cj(1.0f, false), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, (iGX >> 15) & 896, 0, 131064);
            g98.j.D(z ? cVar.BM : cVar.BQ, null, null, lVar2, j93.b4.B(bfVar).D4, bfVar, 3120, 4);
            bfVar.Z(true);
            String str2 = null;
            if (str != null && !p79.x.D1(str)) {
                str2 = str;
            }
            if (str2 == null) {
                bfVar.CD(-1135016358);
            } else {
                bfVar.CD(-1135016357);
                h18.n.B(str2, k0.l.F(sVar), j93.b4.B(bfVar).B.BQ(), 0, 3, null, j93.b4.D(bfVar).W.B.R, bfVar, 24624, 40);
            }
            bfVar.Z(false);
            if (z) {
                bfVar.CD(2041601791);
                h0.ct.B1((iGX >> 24) & 14, jVar, bfVar, false);
            } else {
                bfVar.CD(-1134845268);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d71.dc
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    g3.C(z, bVar, bVar2, wVar, z8, z10, str, j, jVar, (h9.m) obj, iC2);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final boolean C0(h9.m mVar) {
        long jB = ((m4.dt) ((h9.bf) mVar).Q(m4.cm.X)).B();
        return ((float) ((int) (jB >> 32))) < ((float) ((int) (jB & 4294967295L))) * 0.7f;
    }

    public static final void D(d69.l lVar, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(529506121);
        int iGB = g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, lVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            byte b = 1;
            d5.dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var2 = (h9.c6) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.B0(bfVar);
                bfVar.CQ(objBV3);
            }
            p90.b8 b8Var = (p90.b8) objBV3;
            j6.w wVarN = k1.d.N(j6.s.CF, (p69.g) g51.r.C(bfVar, bfVar.N(b8Var) | bfVar.L(dlVarB0), new d55.kv((Object) b8Var, (Object) c6Var, (Object) dlVarB0, (byte) 12)));
            g90.fq.B(0, null, bfVar, 1);
            h14.g6 g6VarC4 = f93.h.C4(h14.h9.CH, null, null, false, null, false, null, null, null, null, bVar2, bVar2, bfVar, 6, ((iGB >> 3) & 112) | (iGB & 896), 2046);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14022f, bfVar);
            i9.d dVar = null;
            if (dlVarB0.P() && !((Boolean) c6Var2.getValue()).booleanValue() && (dVar = g1.C) == null) {
                dVar = new i9.d(-1011266613, new c77.f((byte) 28), false);
                g1.C = dVar;
            }
            h14.dv.B(g6VarC4, strS, null, null, false, null, null, 0, null, dVar, new fx(dlVarB0, bVar, c6Var2), null, null, null, null, dlVarB0, false, false, false, false, 0.0f, i9.k.G(-196132661, new d68.gc(wVarN, lVar, c6Var, b), bfVar), bfVar, 8, 0, 48, 2062844);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) lVar, (Object) bVar, (Object) bVar2, i, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e7  */
    public static final void F(final d69.m mVar, final q qVar, final p69.b bVar, h9.m mVar2, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(1669007564);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, qVar, i, g51.d.F(bfVar, mVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            boolean zD = g51.r.D(iGB, 4);
            int i24 = iGB & 112;
            if (i24 != 32) {
                z = false;
                if ((iGB & 64) != 0 && bfVar.N(qVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h9.j.R((p69.b) g51.r.C(bfVar, z | zD, new d68.k5(mVar, qVar, (byte) 17)), bfVar);
            final byte b = 0;
            if (!((z9.w) f81.b9.W(((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle(), bfVar).getValue()).B(z9.w.CK) || ((Boolean) bVar.invoke()).booleanValue()) {
                bfVar.CD(-1431613162);
                bfVar.Z(false);
            } else {
                bfVar.CD(1893478511);
                h9.j.J(mVar, (p69.g) g51.r.C(bfVar, g51.r.D(iGB, 4), new d54.nt(mVar, (byte) 25)), bfVar);
                bfVar.Z(false);
            }
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            final d69.l lVar = (d69.l) mVar.L.getValue();
            if (lVar == null || !((Boolean) ((rw) lVar.F.CH).get()).booleanValue()) {
                lVar = null;
            }
            if (lVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar = new p69.j() { // from class: d71.ft
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        p69.b bVar2 = bVar;
                        q qVar2 = qVar;
                        d69.m mVar3 = mVar;
                        h9.m mVar4 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b56) {
                            case 0:
                                g3.F(mVar3, qVar2, bVar2, mVar4, h9.j.C2(i39 | 1));
                                break;
                            default:
                                g3.F(mVar3, qVar2, bVar2, mVar4, h9.j.C2(i39 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.C8(1893484783, lVar);
                if (i24 != 32) {
                    z8 = false;
                    if ((iGB & 64) != 0 && bfVar.N(qVar)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                h9.j.J(mVar, (p69.g) g51.r.C(bfVar, g51.r.D(iGB, 4) | z8 | bfVar.N(lVar) | bfVar.N(b8Var), new d44.h3((Object) qVar, (Object) mVar, (Object) lVar, (Object) b8Var, (byte) 12)), bfVar);
                final byte b56 = 1;
                D(lVar, (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 4) | bfVar.N(lVar), new p69.b() { // from class: d71.fv
                    @Override // p69.b
                    public final Object invoke() {
                        byte b78 = b;
                        p51.b2 b2Var = p51.b2.B;
                        d69.l lVar2 = lVar;
                        d69.m mVar3 = mVar;
                        switch (b78) {
                            case 0:
                                h9.cj cjVar = mVar3.L;
                                if (!((Boolean) ((rw) lVar2.F.CH).get()).booleanValue() && ((d69.l) cjVar.getValue()) == lVar2) {
                                    cjVar.setValue(null);
                                    mVar3.C.BL(lVar2.B);
                                }
                                if (((d69.l) cjVar.getValue()) == lVar2) {
                                    cjVar.setValue(null);
                                    k26.b9 b9Var = lVar2.G;
                                    if (b9Var != null && ((Boolean) mVar3.F.invoke()).booleanValue() && !((Boolean) mVar3.J.invoke(new d68.q(lVar2.D.Q(), b9Var))).booleanValue()) {
                                        mVar3.K.invoke();
                                    }
                                }
                                break;
                            default:
                                h9.cj cjVar2 = mVar3.L;
                                if (((d69.l) cjVar2.getValue()) == lVar2) {
                                    cjVar2.setValue(null);
                                    mVar3.C.BL(lVar2.B);
                                }
                                break;
                        }
                        return b2Var;
                    }
                }), (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 4) | bfVar.N(lVar), new p69.b() { // from class: d71.fv
                    @Override // p69.b
                    public final Object invoke() {
                        byte b78 = b56;
                        p51.b2 b2Var = p51.b2.B;
                        d69.l lVar2 = lVar;
                        d69.m mVar3 = mVar;
                        switch (b78) {
                            case 0:
                                h9.cj cjVar = mVar3.L;
                                if (!((Boolean) ((rw) lVar2.F.CH).get()).booleanValue() && ((d69.l) cjVar.getValue()) == lVar2) {
                                    cjVar.setValue(null);
                                    mVar3.C.BL(lVar2.B);
                                }
                                if (((d69.l) cjVar.getValue()) == lVar2) {
                                    cjVar.setValue(null);
                                    k26.b9 b9Var = lVar2.G;
                                    if (b9Var != null && ((Boolean) mVar3.F.invoke()).booleanValue() && !((Boolean) mVar3.J.invoke(new d68.q(lVar2.D.Q(), b9Var))).booleanValue()) {
                                        mVar3.K.invoke();
                                    }
                                }
                                break;
                            default:
                                h9.cj cjVar2 = mVar3.L;
                                if (((d69.l) cjVar2.getValue()) == lVar2) {
                                    cjVar2.setValue(null);
                                    mVar3.C.BL(lVar2.B);
                                }
                                break;
                        }
                        return b2Var;
                    }
                }), bfVar, 8);
                bfVar.Z(false);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 1;
            jVar = new p69.j() { // from class: d71.ft
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    p69.b bVar2 = bVar;
                    q qVar2 = qVar;
                    d69.m mVar3 = mVar;
                    h9.m mVar4 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b510) {
                        case 0:
                            g3.F(mVar3, qVar2, bVar2, mVar4, h9.j.C2(i39 | 1));
                            break;
                        default:
                            g3.F(mVar3, qVar2, bVar2, mVar4, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void G(d69.f9 f9Var, p69.g gVar, d64.bm bmVar, g35.h hVar, boolean z, p69.b bVar, j6.w wVar, e4.cz czVar, h9.m mVar, int i) {
        String strS;
        j6.w wVar2 = wVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1140688317);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(f9Var.ordinal()) ? 4 : 2) | i;
        }
        int iF4 = g51.d.F4(bfVar, czVar, i, 64, g51.d.DM(bfVar, wVar2, i, 64, g51.d.GM(bfVar, bVar, i, g51.d.CC(bfVar, z, i, g51.d.BT(bfVar, hVar, i, g51.d.BB(bfVar, bmVar, i, g51.d.G7(bfVar, gVar, i, i24)))))));
        if (g51.d.JB(bfVar, iF4)) {
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140268, bfVar);
            String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14026a, bfVar);
            e4.m mVar2 = new e4.m(12.0f, true, new f62.bs((byte) 9));
            wVar2 = j6.s.CF;
            j6.w wVarBB = e4.q.BB(e4.q.B5(e4.dn.H(wVar2, 1.0f), czVar), 0.0f, 0.0f, 0.0f, 8.0f, 7);
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarBB, e4.b5.B(mVar2, kVar, bfVar, 6));
            g86.cl.B0(384, 2, bfVar, i9.k.G(317308055, new d47.d6(f9Var, gVar, (byte) 6), bfVar), n1.x.C(wVar2, false, (p69.g) g51.r.C(bfVar, bfVar.L(strS2), new d55.hz(strS2, (byte) 11))), false);
            g51.h.B(bfVar, wVar2, e4.b5.B(e4.q.D, kVar, bfVar, 0));
            String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140269, bfVar);
            j93.b3 b3Var = j93.b4.B;
            h0.kt.C(strS4, null, j93.b4.B(bfVar).D4, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131066);
            if (hVar == null) {
                bfVar.CD(-1488194792);
                bfVar.Z(false);
                strS = null;
            } else {
                bfVar.CD(-1488194791);
                strS = g35.f.S(hVar.B, bfVar);
                bfVar.Z(false);
            }
            if (strS == null) {
                strS = "";
            }
            h0.kt.C(strS, n1.x.C(strS.length() == 0 ? e4.dn.K(wVar2, 0.0f) : e4.q.BB(wVar2, 0.0f, 8.0f, 0.0f, 0.0f, 13), false, (p69.g) g51.r.C(bfVar, false, new fb((byte) 8))), j93.b4.B(bfVar).B.M(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131064);
            bfVar.Z(true);
            k92.b8.B(bmVar, strS3, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140265, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14026b, bfVar), z, bVar, null, bfVar, ((iF4 >> 6) & 14) | (57344 & iF4) | (iF4 & 458752));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d44.dl(f9Var, gVar, bmVar, hVar, z, bVar, wVar2, czVar, i);
        }
    }

    public static final void H(d69.f8 f8Var, h9.m mVar, int i) {
        h9.ct ctVarB5;
        hg hgVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2129470658);
        int iF = g51.d.F(bfVar, f8Var, i, i);
        if (g51.d.J9(bfVar, iF)) {
            if (((Boolean) f8Var.K.getValue()).booleanValue()) {
                bfVar.C8(-2016857100, f8Var);
                J(f8Var, bfVar, iF & 14);
                bfVar.Z(false);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    hgVar = new hg(f8Var, i, (byte) 0);
                }
            }
            ctVarB5.F = hgVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            hgVar = new hg(f8Var, i, (byte) 1);
            ctVarB5.F = hgVar;
        }
    }

    public static final void J(d69.f8 f8Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-706355055);
        int iF = g51.d.F(bfVar, f8Var, i, i);
        if (g51.d.J9(bfVar, iF)) {
            h14.dv.B(f93.h.C4(h14.h9.CK, null, null, false, null, false, null, null, null, null, null, (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iF, 4), new d62.v(0, f8Var, null, "", "15edaa7fc70e", 0, (byte) 28))), bfVar, 6, 0, 4094), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140263, bfVar), null, null, false, null, null, 0, null, null, null, null, null, null, null, null, false, true, false, false, 0.0f, i9.k.G(-2020419437, new d38.dk(f8Var, (byte) 2), bfVar), bfVar, 8, 12582912, 48, 1966076);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hg(f8Var, i, (byte) 2);
        }
    }

    public static final void K(d68.hb hbVar, d68.gm gmVar, p69.b bVar, p69.j jVar, h9.m mVar, int i) {
        d68.fd fdVarB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(6379712);
        int iF = g51.d.F(bfVar, hbVar, i, i);
        if ((i & 48) == 0) {
            iF |= bfVar.J(gmVar.ordinal()) ? 32 : 16;
        }
        p69.l lVar = null;
        int iGP = g51.d.GP(bfVar, jVar, i, 0, g51.d.GJ(bfVar, bVar, i, g51.d.BR(bfVar, 0, i, g51.d.GB(bfVar, null, i, iF))));
        if (g51.d.J5(bfVar, iGP)) {
            int i24 = iGP & 14;
            LinkedHashSet linkedHashSetBG = BG(hbVar, bfVar);
            boolean zD = g51.r.D(iGP, 260);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                boolean z = hbVar.K1.R;
                bfVar.CQ(null);
                objBV = null;
            }
            p69.k kVar = (p69.k) objBV;
            d68.hc hcVar = (d68.hc) bfVar.Q(d68.hf.B);
            if (hcVar != null && (fdVarB = hcVar.B(hbVar.K1.C)) != null) {
                if (gmVar != d68.gm.CF || !linkedHashSetBG.contains(d68.bg.LeaveLosesWork)) {
                    fdVarB = null;
                }
                if (fdVarB != null) {
                    lVar = (p69.l) fdVarB.F.invoke(new k32.c2(hbVar.K1.B.C.JX));
                }
            }
            B6(hbVar, gmVar, linkedHashSetBG, i9.k.G(-540011423, new d55.g0((Object) lVar, (Object) hbVar, (Object) bVar, (Object) gmVar, (Object) kVar, (Object) jVar, (Object) linkedHashSetBG, (byte) 2), bfVar), bfVar, ((iGP >> 3) & 896) | i24 | 24576 | (iGP & 112));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.bg(hbVar, gmVar, bVar, jVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:112:0x040d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0446  */
    /* JADX WARN: Code duplicated, block: B:126:0x0455  */
    /* JADX WARN: Code duplicated, block: B:133:0x0470  */
    /* JADX WARN: Code duplicated, block: B:57:0x0258  */
    /* JADX WARN: Code duplicated, block: B:78:0x02f4  */
    public static final void L(q qVar, d68.fc fcVar, k84.dk dkVar, jd jdVar, mg mgVar, p69.g gVar, p69.g gVar2, p69.b bVar, h9.m mVar, int i) {
        g56.k kVar;
        p69.j jVarC;
        p69.g gVar3;
        boolean z;
        boolean zBooleanValue;
        boolean zBD;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        jj jjVar = qVar.V;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1868993372);
        int iGT = g51.d.GT(bfVar, bVar, i, g51.d.GQ(bfVar, gVar2, i, g51.d.GM(bfVar, gVar, i, g51.d.HJ(bfVar, mgVar, i, g51.d.HF(bfVar, jdVar, i, g51.d.HB(bfVar, dkVar, i, g51.d.H7(bfVar, fcVar, i, g51.d.H4(bfVar, qVar, i, i))))))));
        if (g51.d.JB(bfVar, iGT)) {
            d69.g1 g1Var = qVar.B;
            h9.cj cjVar = g1Var.K3;
            j93.b3 b3Var = j93.b4.B;
            boolean z15 = j93.b4.B(bfVar).C;
            if (jjVar == null || (kVar = (g56.k) jjVar.G.getValue()) == null) {
                kVar = qVar.T;
            }
            k67.dc dcVarC2 = k67.fq.C2(bfVar);
            int i24 = iGT & 14;
            int i39 = i24 | 8;
            h9.c6 c6VarBS = h9.j.BS(bfVar.Q(d68.g3.B), bfVar);
            h9.b7 b7Var = k67.gg.C;
            boolean z16 = false;
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, false, new kl(c6VarBS, h9.j.BS(bfVar.Q(b7Var), bfVar), h9.j.BS(bfVar.Q(d68.cv.B), bfVar), h9.j.BS(qVar, bfVar), (byte) 0));
            boolean z17 = qVar.B0;
            g59.m mVar2 = new g59.m("ArtifactViewer");
            if (z17) {
                bfVar.CD(1721735701);
                jVarC = h34.jc.C(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1834232010);
                jVarC = (p69.j) g51.r.C(bfVar, false, new d27.t((byte) 21, 2, z16 ? 1 : 0));
                bfVar.Z(false);
            }
            p69.j jVarBN = k28.b.BN(mVar2, jVarC, bfVar);
            h9.b0 b0Var = m4.cm.X;
            h9.c6 c6VarBS2 = h9.j.BS(bfVar.Q(b0Var), bfVar);
            h9.c6 c6VarBS3 = h9.j.BS(qVar, bfVar);
            p69.b bVar3 = (p69.b) g51.r.C(bfVar, bfVar.L(bVar2) | bfVar.L(c6VarBS3), new d37.bf(bVar2, c6VarBS3, (byte) 6));
            boolean zL = bfVar.L(jVarBN) | bfVar.M(z17);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (zL || objBV == bsVar) {
                d45.c5 c5Var = new d45.c5(z17, (Object) bVar3, (Object) jVarBN, (Object) c6VarBS2, (byte) 5);
                bfVar.CQ(c5Var);
                obj = c5Var;
            }
            p69.j jVar = (p69.j) obj;
            int i100 = iGT & 112;
            int i101 = i39 | i100;
            bfVar.CD(-1710375035);
            if (qVar.C.contains(d68.bg.ContactPick)) {
                ContentResolver contentResolver = ((Context) bfVar.Q(m4.bf.C)).getContentResolver();
                g12.j jVar2 = (g12.j) g17.b.C(g12.j.class, bfVar);
                Object objBV2 = bfVar.BV();
                Object obj2 = objBV2;
                if (objBV2 == bsVar) {
                    p90.b8 b8VarB0 = h9.j.B0(bfVar);
                    bfVar.CQ(b8VarB0);
                    obj2 = b8VarB0;
                }
                p90.b8 b8Var = (p90.b8) obj2;
                h9.c6 c6VarBS4 = h9.j.BS(bfVar.Q(b0Var), bfVar);
                h9.c6 c6VarBS5 = h9.j.BS(bfVar.Q(pq.B), bfVar);
                Object objBV3 = bfVar.BV();
                Object obj3 = objBV3;
                if (objBV3 == bsVar) {
                    h9.cj cjVarBH = h9.j.BH(null);
                    bfVar.CQ(cjVarBH);
                    obj3 = cjVarBH;
                }
                h9.c6 c6Var = (h9.c6) obj3;
                Object objBV4 = bfVar.BV();
                Object obj4 = objBV4;
                if (objBV4 == bsVar) {
                    c1.n nVar = new c1.n();
                    bfVar.CQ(nVar);
                    obj4 = nVar;
                }
                c1.n nVar2 = (c1.n) obj4;
                boolean z18 = true;
                if ((((i101 & 14) ^ 6) <= 4 || !bfVar.N(qVar)) && (i101 & 6) != 4) {
                    z18 = false;
                }
                b7.x xVarBK = k26.b4.BK(nVar2, (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS5) | ((((i101 & 112) ^ 48) > 32 && bfVar.N(fcVar)) || (i101 & 48) == 32) | bfVar.L(bVar2) | bfVar.N(b8Var) | z18 | bfVar.N(jVar2) | bfVar.N(contentResolver), new kq(qVar, b8Var, c6Var, bVar2, fcVar, jVar2, contentResolver, c6VarBS5)), bfVar, 0);
                boolean zL2 = bfVar.L(xVarBK) | bfVar.L(bVar2);
                Object objBV5 = bfVar.BV();
                Object obj5 = objBV5;
                if (zL2 || objBV5 == bsVar) {
                    d25.p pVar = new d25.p(bVar2, xVarBK, c6Var, c6VarBS4, c6VarBS5, (byte) 12);
                    bfVar.CQ(pVar);
                    obj5 = pVar;
                }
                gVar3 = (p69.g) obj5;
                bfVar.Z(false);
            } else {
                bfVar.Z(false);
                gVar3 = null;
            }
            k65.w wVar = (k65.w) bfVar.Q(k65.b3.F);
            boolean zL3 = bfVar.L(wVar);
            Object objBV6 = bfVar.BV();
            Object obj6 = objBV6;
            if (zL3 || objBV6 == bsVar) {
                h9.b3 b3VarC = h9.dl.C(new jv(wVar, (byte) 2));
                bfVar.CQ(b3VarC);
                obj6 = b3VarC;
            }
            boolean zBooleanValue2 = ((Boolean) ((p69.b) bfVar.Q(b7Var)).invoke()).booleanValue();
            View view = (View) cjVar.getValue();
            if (!((Boolean) ((h9.dq) obj6).getValue()).booleanValue()) {
                z = zBooleanValue2;
            }
            k51.kd.B(view, z, bfVar, 0);
            if (zBooleanValue2) {
                bfVar.CD(775598501);
                bfVar.Z(false);
                zBooleanValue = true;
            } else {
                bfVar.CD(-806263797);
                zBooleanValue = ((Boolean) bfVar.Q(k61.bm.C)).booleanValue();
                bfVar.Z(false);
            }
            if (zBooleanValue) {
                bfVar.CD(-806262669);
                zBD = k26.h.BJ(bfVar).BD();
                bfVar.Z(false);
            } else {
                bfVar.CD(775662274);
                bfVar.Z(false);
                zBD = false;
            }
            if (zBD) {
                bfVar.CD(-806262109);
                V((View) cjVar.getValue(), bfVar, 0);
            } else {
                bfVar.CD(775708190);
            }
            bfVar.Z(false);
            d70.c1 c1Var = qVar.Z;
            if (c1Var == null) {
                bfVar.CD(775747621);
                bfVar.Z(false);
            } else {
                bfVar.CD(775747622);
                h9.c6 c6VarW = f81.b9.W(((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle(), bfVar);
                boolean zL4 = bfVar.L(g1Var) | bfVar.L(bVar2);
                if (i24 != 4) {
                    z8 = false;
                    if ((iGT & 8) != 0 && bfVar.N(qVar)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                p69.j jVar3 = (p69.j) g51.r.C(bfVar, bfVar.L(c6VarW) | z8 | zL4 | bfVar.N(c1Var), new d47.cf((Object) c1Var, (Object) g1Var, (Object) bVar2, (Object) qVar, (Object) c6VarW, (byte) 5));
                t5.d dVar = d70.c1.Q;
                h9.j.P(c1Var, qVar, jVar3, bfVar);
                bfVar.Z(false);
            }
            if (bfVar.Q(d68.t.C) != null) {
                bfVar.CD(-806246739);
                k85.m mVar3 = (k85.m) bfVar.Q(k85.n.B);
                if (mVar3 == null) {
                    bfVar.CD(776154868);
                } else {
                    bfVar.CD(776154869);
                    B4(qVar, mVar3, bfVar, i24 | 72);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(776194270);
            }
            bfVar.Z(false);
            if (jjVar == null || jdVar == null) {
                bfVar.CD(776471286);
                Object objBV7 = bfVar.BV();
                Object obj7 = objBV7;
                if (objBV7 == bsVar) {
                    h9.cj cjVarBH2 = h9.j.BH(null);
                    bfVar.CQ(cjVarBH2);
                    obj7 = cjVarBH2;
                }
                h9.c6 c6Var2 = (h9.c6) obj7;
                h9.c6 c6VarBS6 = h9.j.BS(jVar, bfVar);
                if (i24 != 4) {
                    z10 = false;
                    if ((iGT & 8) != 0 && bfVar.N(qVar)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(gVar3) | z10, new kj(qVar, gVar3, (byte) 3)), bfVar);
                if (i24 != 4) {
                    z11 = false;
                    if ((iGT & 8) != 0 && bfVar.N(qVar)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                p77.b bVar4 = (p70.m) g51.r.C(bfVar, z11, new d68.h6(1, qVar, null, "", "f912e65741ae", 0, (byte) 26));
                j6.w wVarBH = BH(e4.dn.F(j6.s.CF, 1.0f), bfVar);
                if (i100 != 32) {
                    z12 = false;
                    if ((iGT & 64) != 0 && bfVar.N(fcVar)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                if (i24 != 4) {
                    z13 = false;
                    if ((iGT & 8) != 0 && bfVar.N(qVar)) {
                        z13 = true;
                    }
                } else {
                    z13 = true;
                }
                boolean z19 = z12 | z13;
                if ((iGT & 57344) != 16384) {
                    z14 = false;
                    if ((iGT & 32768) != 0 && bfVar.N(mgVar)) {
                        z14 = true;
                    }
                } else {
                    z14 = true;
                }
                k84.f7.B((p69.g) g51.r.C(bfVar, bfVar.M(z15) | z19 | z14 | bfVar.J(kVar.ordinal()) | bfVar.L(c6VarBS6) | g51.r.D(iGT, 8388608) | bfVar.L(g1Var) | bfVar.L(bVar2) | bfVar.N(dcVarC2), new kp(fcVar, qVar, mgVar, z15, kVar, bVar, c6VarBS6, g1Var, c6Var2, dcVarC2, bVar2)), wVarBH, (p69.g) bVar4, null, (p69.g) g51.r.C(bfVar, bfVar.M(z15), new f0(z15, c6Var2, (byte) 1)), bfVar, 0, 8);
                fn fnVar = (fn) c6Var2.getValue();
                if (fnVar == null || !(fnVar instanceof fl)) {
                    bfVar.CD(-806181368);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-806185736);
                    B3(qVar, ((fl) fnVar).B, z15, bfVar, i39);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(776242320);
                p69.g gVar4 = (p69.g) ((p70.m) g51.r.C(bfVar, bfVar.N(dcVarC2), new d68.h6(1, dcVarC2, null, "", "3b45762163d6", 0, (byte) 25)));
                if (gVar == null) {
                    p99.d.Q("Required value was null.");
                    return;
                } else {
                    int i102 = iGT << 3;
                    S(jjVar, jdVar, fcVar, dkVar, z15, kVar, gVar4, gVar, gVar2, jVar, gVar3, bfVar, ((iGT >> 6) & 112) | 72 | (i102 & 896) | 4096 | (i102 & 7168) | ((iGT << 6) & 234881024), 0);
                    bfVar.Z(false);
                }
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d55.m7(qVar, fcVar, dkVar, jdVar, mgVar, gVar, gVar2, bVar, i);
        }
    }

    public static final void M(h0.jh jhVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1454222740);
        int iG7 = g51.d.G7(bfVar, dVar, i, g51.d.F(bfVar, jhVar, i, i));
        byte b = 0;
        if (g51.d.J6(bfVar, iG7)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = i3.b.J();
                bfVar.CQ(objBV);
            }
            p92.p pVar = (p92.p) objBV;
            if (jhVar != null) {
                bfVar.CD(-1643671701);
                h9.j.C(h16.w.B.B(null), i9.k.G(1184087793, new b63.k(pVar, jhVar, (byte) 21), bfVar), bfVar, 48);
            } else {
                bfVar.CD(585906870);
            }
            bfVar.Z(false);
            h9.b7 b7Var = k43.b.B;
            if (jhVar != null) {
                bfVar.CD(-1643664809);
            } else {
                bfVar.CD(-1643663597);
                pVar = (p92.p) bfVar.Q(b7Var);
            }
            bfVar.Z(false);
            h9.j.C(b7Var.B(pVar), dVar, bfVar, iG7 & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new q9(jhVar, dVar, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    public static final void N(final Object obj, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final k61.cp cpVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1000499796);
        int iHJ = g51.d.HJ(bfVar, cpVar, i, g51.d.GF(bfVar, bVar3, i, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.G5(bfVar, obj, i, i)))));
        if (g51.d.J8(bfVar, iHJ)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            if (hVarBJ.BD()) {
                m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
                l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
                boolean zL = bfVar.L(hVarBJ) | g51.r.D(iHJ, 2080) | g51.r.D(iHJ, 256);
                if ((57344 & iHJ) != 16384) {
                    z = false;
                    if ((iHJ & 32768) != 0 && bfVar.N(cpVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                h9.j.M(hVarBJ, dtVar, cpVar, obj, (p69.j) g51.r.C(bfVar, bfVar.L(dtVar) | z | zL | bfVar.N(cVar), new p0(bVar3, bVar2, hVarBJ, cpVar, dtVar, bVar, cVar)), bfVar);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d71.nx
                    @Override // p69.j
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                g3.N(obj, bVar, bVar2, bVar3, cpVar, (h9.m) obj2, iC2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                g3.N(obj, bVar, bVar2, bVar3, cpVar, (h9.m) obj2, iC3);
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
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d71.nx
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iC2 = h9.j.C2(i24 | 1);
                            g3.N(obj, bVar, bVar2, bVar3, cpVar, (h9.m) obj2, iC2);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iC3 = h9.j.C2(i24 | 1);
                            g3.N(obj, bVar, bVar2, bVar3, cpVar, (h9.m) obj2, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void P(r8 r8Var, boolean z, k65.bd bdVar, i9.d dVar, j6.w wVar, k65.bz bzVar, i9.d dVar2, h9.m mVar, int i) {
        j6.w wVarM;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-554837387);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(r8Var.ordinal()) ? 4 : 2) | i;
        }
        int iGQ = g51.d.GQ(bfVar, dVar2, i, g51.d.D5(bfVar, bzVar, i, 0, g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, dVar, i, g51.d.BB(bfVar, bdVar, i, g51.d.W(bfVar, z, i, i24))))));
        if (g51.d.JD(bfVar, iGQ)) {
            d3.j jVarC = d3.k.C(z ? 1.0f : 0.0f, D, 0.0f, null, bfVar, 48, 28);
            d3.j jVarC2 = d3.k.C(z ? 1.0f : 0.0f, j93.cp.B2, 0.0f, null, bfVar, 0, 28);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.dl.C(new sm(jVarC2, (byte) 9));
                bfVar.CQ(objBV);
            }
            h9.dq dqVar = (h9.dq) objBV;
            boolean z8 = r8Var.CL;
            j6.s sVar = j6.s.CF;
            if (z8) {
                bfVar.CD(-622765721);
                j93.b3 b3Var = j93.b4.B;
                long j = j93.b4.B(bfVar).DH;
                j93.b4.B.getClass();
                wVarM = d5.t.M(sVar, 0.0f, j, j93.b3.L);
                bfVar.Z(false);
            } else {
                bfVar.CD(-622762979);
                bfVar.Z(false);
                wVarM = sVar;
            }
            int i39 = iGQ >> 3;
            int i100 = i39 & 112;
            g51.h.B(bfVar, BB(wVar, bdVar, null, bfVar, 2).TS(wVarM), e4.z.D(j6.c.CF, false));
            if (((Boolean) dqVar.getValue()).booleanValue()) {
                bfVar.CD(1663542739);
                ss.W((iGQ >> 6) & 112, dVar, k3.k.S(e4.dn.F(sVar, 1.0f), (p69.g) g51.r.C(bfVar, bfVar.L(jVarC2), new d52.cb(jVarC2, (byte) 3))), bfVar, false);
            } else {
                bfVar.CD(30282707);
                bfVar.Z(false);
            }
            R(r8Var, bdVar, k3.k.S(sVar, (p69.g) g51.r.C(bfVar, bfVar.L(jVarC2) | g51.r.D(iGQ, 4) | bfVar.L(jVarC), new d55.kv((Object) r8Var, (Object) jVarC2, (Object) jVarC, (byte) 25))), false, bzVar, dVar2, bfVar, (iGQ & 14) | i100 | (57344 & i39) | (i39 & 458752), 8);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.t((Object) r8Var, (Object) bdVar, (p51.d) dVar2, (Object) dVar, z, (Object) wVar, (Object) bzVar, i, (byte) 3);
        }
    }

    public static final void Q(d68.hb hbVar, p69.g gVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1350126234);
        int iF = g51.d.F(bfVar, hbVar, i, i);
        if ((i & 48) == 0) {
            iF |= bfVar.J(3) ? 32 : 16;
        }
        int iGJ = g51.d.GJ(bfVar, dVar, i, g51.d.GH(bfVar, gVar, i, 0, g51.d.B8(bfVar, 0, i, iF)));
        if (g51.d.J8(bfVar, iGJ)) {
            B6(hbVar, d68.gm.CJ, hbVar.KF, i9.k.G(1303077733, new c27.b2(hbVar, gVar, dVar), bfVar), bfVar, (iGJ & 896) | (iGJ & 14) | 24576 | (iGJ & 112));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((byte) 23, i, (Object) hbVar, (Object) dVar, gVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void R(r8 r8Var, k65.bd bdVar, j6.w wVar, boolean z, k65.bz bzVar, i9.d dVar, h9.m mVar, int i, int i24) {
        f3.l lVar;
        boolean z8;
        j6.w wVarP;
        j6.w wVar2;
        j6.w wVarD;
        j6.w wVar3;
        boolean z10 = r8Var.CL;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1807545410);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.J(r8Var.ordinal()) ? 4 : 2) | i;
        }
        int iGM = g51.d.GM(bfVar, dVar, i, g51.d.CN(bfVar, bzVar, i, i24, g51.d.C6(bfVar, z, i, i24, g51.d.BN(bfVar, wVar, i, i24, g51.d.V(bfVar, bdVar, i, i39)))));
        if (g51.d.J5(bfVar, iGM)) {
            if ((i24 & 8) != 0) {
                z = false;
            }
            if ((i24 & 16) != 0) {
                bzVar = null;
            }
            if (z) {
                j93.b4.B.getClass();
                lVar = j93.b3.C;
            } else {
                j93.b4.B.getClass();
                lVar = j93.b3.G;
            }
            if (z) {
                z8 = bdVar != null;
            }
            byte b = 0;
            g51.h.B(bfVar, e4.dn.F(wVar, 1.0f), e4.z.D(j6.c.CF, false));
            j6.w wVar4 = j6.s.CF;
            if (z10) {
                wVarP = e4.dn.F(wVar4, 1.0f);
            } else {
                wVarP = m1.x.P(wVar4, new p5(r8Var, z ? (r8Var.B() / 4.0f) + 0.0f : r8Var.B(), b));
            }
            if (bdVar == null || (wVar2 = bdVar.BH) == null) {
                wVar2 = wVar4;
            }
            j6.w wVarTS = wVarP.TS(wVar2);
            if (z10) {
                bfVar.CD(-454721116);
                bfVar.Z(false);
                wVarD = wVar4;
            } else {
                bfVar.CD(-454718969);
                wVarD = k0.l.D(d5.t.M(wVar4, 0.0f, BD(bfVar), lVar), lVar);
                bfVar.Z(false);
            }
            j6.w wVarTS2 = wVarTS.TS(wVarD);
            boolean z11 = true;
            boolean z12 = true;
            if (bzVar != null) {
                wVarTS2 = m1.x.P(k0.l.F(wVarTS2), new k47.d9(bzVar, z11, z12 ? 1 : 0));
            }
            j6.w wVarP2 = wVar4;
            if (z8) {
                wVarP2 = m1.x.P(wVar4, new d37.cr((byte) 20));
            }
            j6.w wVarTS3 = wVarTS2.TS(wVarP2);
            if (bdVar != null && (wVar3 = bdVar.BJ) != null) {
                wVar4 = wVar3;
            }
            g51.h.B(bfVar, d5.t.K(wVarTS3.TS(wVar4), BC(bfVar), k3.k.C), e4.z.D(j6.c.CK, false));
            h9.cr crVar = m4.cm.H;
            o6.d dVar2 = (o6.d) bfVar.Q(crVar);
            o6.d fVar = dVar2;
            if (z8) {
                fVar = new o6.f(dVar2.B() * 2.0f, dVar2.D7());
            }
            h9.j.C(crVar.B(fVar), dVar, bfVar, ((iGM >> 12) & 112) | 8);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d64.cn((Object) r8Var, (Object) bdVar, wVar, z, (Object) bzVar, dVar, i, i24, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x012e  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x0222  */
    public static final void S(final jj jjVar, final jd jdVar, final d68.fc fcVar, final k84.dk dkVar, final boolean z, final g56.k kVar, final p69.g gVar, final p69.g gVar2, final p69.g gVar3, final p69.j jVar, final p69.g gVar4, h9.m mVar, final int i, final int i24) {
        boolean z8;
        h9.ct ctVarB5;
        p69.j jVar2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1082334466);
        int iCC = g51.d.CC(bfVar, z, i, g51.d.HF(bfVar, dkVar, i, g51.d.HB(bfVar, fcVar, i, g51.d.G7(bfVar, jdVar, i, g51.d.H4(bfVar, jjVar, i, i)))));
        if ((196608 & i) == 0) {
            iCC |= bfVar.J(kVar.ordinal()) ? 131072 : 65536;
        }
        int iH1 = g51.d.H1(bfVar, jVar, i, g51.d.GX(bfVar, gVar3, i, g51.d.GT(bfVar, gVar2, i, g51.d.GQ(bfVar, gVar, i, iCC))));
        int iG5 = g51.d.G5(bfVar, gVar4, i24, i24);
        if ((306783379 & iH1) == 306783378) {
            z8 = (iG5 & 3) != 2;
        }
        if (bfVar.C1(z8, iH1 & 1)) {
            Configuration configuration = (Configuration) jjVar.F.getValue();
            if (configuration == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar2 = new p69.j() { // from class: d71.jk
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
                                g3.S(jjVar, jdVar, fcVar, dkVar, z, kVar, gVar, gVar2, gVar3, jVar, gVar4, (h9.m) obj, iC2, iC3);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i100 | 1);
                                int iC5 = h9.j.C2(i39);
                                g3.S(jjVar, jdVar, fcVar, dkVar, z, kVar, gVar, gVar2, gVar3, jVar, gVar4, (h9.m) obj, iC4, iC5);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC6 = h9.j.C2(i100 | 1);
                                int iC7 = h9.j.C2(i39);
                                g3.S(jjVar, jdVar, fcVar, dkVar, z, kVar, gVar, gVar2, gVar3, jVar, gVar4, (h9.m) obj, iC6, iC7);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                Resources resources = (Resources) bfVar.Q(m4.bf.D);
                Activity activity = (Activity) bfVar.Q(b7.s.B);
                if (jdVar.F.S(configuration, resources, activity)) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 1;
                    jVar2 = new p69.j() { // from class: d71.jk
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
                                    g3.S(jjVar, jdVar, fcVar, dkVar, z, kVar, gVar, gVar2, gVar3, jVar, gVar4, (h9.m) obj, iC2, iC3);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i100 | 1);
                                    int iC5 = h9.j.C2(i39);
                                    g3.S(jjVar, jdVar, fcVar, dkVar, z, kVar, gVar, gVar2, gVar3, jVar, gVar4, (h9.m) obj, iC4, iC5);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC6 = h9.j.C2(i100 | 1);
                                    int iC7 = h9.j.C2(i39);
                                    g3.S(jjVar, jdVar, fcVar, dkVar, z, kVar, gVar, gVar2, gVar3, jVar, gVar4, (h9.m) obj, iC6, iC7);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    int i39 = iH1 & 14;
                    if (i39 != 4) {
                        z10 = false;
                        if ((iH1 & 8) != 0 && bfVar.L(jjVar)) {
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                    boolean zL = bfVar.L(jdVar) | z10;
                    Object objBV = bfVar.BV();
                    if (zL || objBV == h9.l.B) {
                        objBV = d37.b5.M(bfVar);
                    }
                    k84.bd bdVar = jdVar.D;
                    j6.w wVarBH = BH(e4.dn.F(j6.s.CF, 1.0f), bfVar);
                    k84.bh bhVar = k84.bh.CG;
                    d68.gr grVar = jjVar.B.G;
                    if (i39 != 4) {
                        z11 = false;
                        if ((iH1 & 8) != 0 && bfVar.N(jjVar)) {
                            z11 = true;
                        }
                    } else {
                        z11 = true;
                    }
                    if ((iH1 & 896) != 256) {
                        z12 = false;
                        if ((iH1 & 512) != 0 && bfVar.N(fcVar)) {
                            z12 = true;
                        }
                    } else {
                        z12 = true;
                    }
                    boolean z18 = z11 | z12;
                    if ((iH1 & 7168) != 2048) {
                        z13 = false;
                        if ((iH1 & 4096) != 0 && bfVar.N(dkVar)) {
                            z13 = true;
                        }
                    } else {
                        z13 = true;
                    }
                    p69.g gVar5 = (p69.g) g51.r.C(bfVar, bfVar.N(jdVar) | z13 | z18 | g51.r.D(iH1, 147456) | bfVar.N(configuration) | bfVar.N(resources) | bfVar.N(activity), new jl(jjVar, fcVar, dkVar, jdVar, z, kVar, configuration, resources, activity));
                    boolean zD = g51.r.D(iH1, 1048576);
                    if (i39 != 4) {
                        z14 = false;
                        if ((iH1 & 8) != 0 && bfVar.N(jjVar)) {
                            z14 = true;
                        }
                    } else {
                        z14 = true;
                    }
                    Object obj = objBV;
                    p69.g gVar6 = (p69.g) g51.r.C(bfVar, bfVar.N(obj) | z14 | zD, new d55.kv((Object) gVar, (Object) jjVar, obj, (byte) 16));
                    boolean zD2 = g51.r.D(iH1, 536870912) | bfVar.N(jdVar) | g51.r.D(iH1, 75497472);
                    if (i39 != 4) {
                        z15 = false;
                        if ((iH1 & 8) != 0 && bfVar.N(jjVar)) {
                            z15 = true;
                        }
                    } else {
                        z15 = true;
                    }
                    p69.b bVar = (p69.b) g51.r.C(bfVar, z15 | zD2 | g51.r.D(iG5, 4), new d47.bs((Object) jdVar, (Object) gVar2, (Object) gVar3, (Object) jVar, (Object) jjVar, (Object) gVar4, (byte) 7));
                    p69.g gVar7 = (p69.g) g51.r.C(bfVar, bfVar.N(jdVar) | g51.r.D(iH1, 16384), new b7.h((Object) jdVar, z, (byte) 8));
                    if (i39 != 4) {
                        z16 = false;
                        if ((iH1 & 8) != 0 && bfVar.N(jjVar)) {
                            z16 = true;
                        }
                    } else {
                        z16 = true;
                    }
                    k84.bk.D(bdVar, gVar5, wVarBH, gVar6, bVar, gVar7, null, null, bhVar, (p69.b) g51.r.C(bfVar, z16, new jf(jjVar, (byte) 2)), grVar, bfVar, 0, 0, 192);
                    if (i39 != 4) {
                        z17 = false;
                        if ((iH1 & 8) != 0 && bfVar.N(jjVar)) {
                            z17 = true;
                        }
                    } else {
                        z17 = true;
                    }
                    h9.j.P(jjVar, jdVar, (p69.j) g51.r.C(bfVar, z17, new c73.k(jjVar, null, (byte) 5)), bfVar);
                    boolean zD3 = g51.r.D(iH1, 75497472) | bfVar.N(jdVar) | g51.r.D(iH1, 536870912);
                    boolean z19 = true;
                    if (i39 != 4 && ((iH1 & 8) == 0 || !bfVar.N(jjVar))) {
                        z19 = false;
                    }
                    h9.j.H(jjVar, obj, (p69.g) g51.r.C(bfVar, g51.r.D(iG5, 4) | zD3 | z19 | bfVar.N(obj), new xz((Object) jdVar, (Object) gVar2, (Object) gVar3, (Object) jVar, (Object) jjVar, (Object) gVar4, obj, (byte) 3)), bfVar);
                }
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 2;
            jVar2 = new p69.j() { // from class: d71.jk
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i310 = i24;
                    int i100 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            int iC3 = h9.j.C2(i310);
                            g3.S(jjVar, jdVar, fcVar, dkVar, z, kVar, gVar, gVar2, gVar3, jVar, gVar4, (h9.m) obj2, iC2, iC3);
                            break;
                        case 1:
                            ((Integer) obj3).getClass();
                            int iC4 = h9.j.C2(i100 | 1);
                            int iC5 = h9.j.C2(i310);
                            g3.S(jjVar, jdVar, fcVar, dkVar, z, kVar, gVar, gVar2, gVar3, jVar, gVar4, (h9.m) obj2, iC4, iC5);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iC6 = h9.j.C2(i100 | 1);
                            int iC7 = h9.j.C2(i310);
                            g3.S(jjVar, jdVar, fcVar, dkVar, z, kVar, gVar, gVar2, gVar3, jVar, gVar4, (h9.m) obj2, iC6, iC7);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    public static final void T(p69.j jVar, qg qgVar, h0.jh jhVar, boolean z, i9.d dVar, i9.d dVar2, h9.m mVar, int i) {
        h0.jh jhVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(902886468);
        if (g51.d.J5(bfVar, g51.d.GM(bfVar, dVar2, i, g51.d.GJ(bfVar, dVar, i, g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, jhVar, i, g51.d.V(bfVar, qgVar, i, g51.d.G5(bfVar, jVar, i, i)))))))) {
            if (jhVar == null) {
                bfVar.CD(-1489085250);
                Object objBV = bfVar.BV();
                if (objBV == h9.l.B) {
                    objBV = d37.b5.F(bfVar);
                }
                jhVar2 = (h0.jh) objBV;
                bfVar.Z(false);
            } else {
                bfVar.CD(90511673);
                bfVar.Z(false);
                jhVar2 = jhVar;
            }
            M(jhVar2, i9.k.G(-590714904, new d51.cm((Object) jVar, (Object) qgVar, z, (Object) dVar2, (Object) jhVar2, (Object) dVar, (byte) 2), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.f((Object) jVar, (Object) qgVar, (Object) jhVar, z, (Object) dVar, (Object) dVar2, i, (byte) 1);
        }
    }

    public static final void V(View view, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1170649006);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, view, i, i))) {
            h9.j.J(view, (p69.g) g51.r.C(bfVar, bfVar.N(view), new kn(view, (byte) 0)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.c0(view, i, (byte) 14);
        }
    }

    public static final void W(d68.bm bmVar, String str, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1633338212);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, bmVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            bfVar.C8(-1974955204, bmVar);
            g16.b2 b2VarB = g17.b.B(bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                c79.c cVar = (c79.c) b2VarB.G(c79.c.class, null);
                String str2 = ((g66.bg) b2VarB.G(g66.bg.class, null)).F;
                objBV = new d69.g9((k64.n) b2VarB.G(k64.n.class, null), (g12.z) b2VarB.G(g12.z.class, null), new c62.b6((Object) cVar, (Object) str2, (byte) 15), new d39.b2(cVar, bmVar, str2, str, (byte) 3));
                bfVar.CQ(objBV);
            }
            hb.F((d69.g9) objBV, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1402a2, bfVar), d68.bz.N(bmVar.JZ, bmVar.JX).B41(), g35.f.S(R.string.artifact_report_use_form, bfVar), bVar, bfVar, ((iGB << 6) & 57344) | 6);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) bmVar, (Object) str, (Object) bVar, i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    public static final void X(d68.l1 l1Var, d68.hb hbVar, q qVar, p69.b bVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(934067956);
        int iGF = g51.d.GF(bfVar, bVar, i, g51.d.HB(bfVar, qVar, i, g51.d.V(bfVar, hbVar, i, g51.d.H4(bfVar, l1Var, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            boolean zD = g51.r.D(iGF, 32);
            int i24 = iGF & 14;
            if (i24 != 4) {
                z = false;
                if ((iGF & 8) != 0 && bfVar.N(l1Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h9.j.J(l1Var, (p69.g) g51.r.C(bfVar, z | zD, new hq(hbVar, l1Var, (byte) 8)), bfVar);
            d69.g1 g1Var = qVar.B;
            d69.f0 f0Var = qVar.F;
            boolean zD2 = g51.r.D(iGF, 32);
            if ((iGF & 896) != 256) {
                z8 = false;
                if ((iGF & 512) != 0 && bfVar.N(qVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean zD3 = zD2 | z8 | g51.r.D(iGF, 2048);
            if (i24 != 4) {
                z10 = false;
                if ((iGF & 8) != 0 && bfVar.N(l1Var)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            h9.j.N(l1Var, g1Var, f0Var, (p69.j) g51.r.C(bfVar, zD3 | z10, new d38.c(qVar, hbVar, bVar, l1Var, (byte) 2)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.bg((Object) l1Var, (Object) hbVar, (Object) qVar, bVar, i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00fc  */
    public static final void Z(String str, Object obj, boolean z, p69.j jVar, p69.j jVar2, qg qgVar, p69.j jVar3, p69.b bVar, h0.jh jhVar, j6.w wVar, p69.k kVar, boolean z8, h23.bl blVar, p69.k kVar2, h14.f7 f7Var, k3.b1 b1Var, boolean z10, boolean z11, p69.k kVar3, h9.m mVar, int i, int i24) {
        boolean z12;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-938686467);
        int iG3 = g51.d.G3(bfVar, wVar, i, 0, g51.d.F9(bfVar, jhVar, i, g51.d.GT(bfVar, bVar, i, g51.d.GQ(bfVar, jVar3, i, g51.d.CT(bfVar, qgVar, i, g51.d.GJ(bfVar, jVar2, i, g51.d.GF(bfVar, jVar, i, g51.d.BC(bfVar, z, i, g51.d.G7(bfVar, obj, i, g51.d.F(bfVar, str, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.N(kVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.M(z8) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.L(blVar) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i39 |= bfVar.N(kVar2) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i39 |= (32768 & i24) == 0 ? bfVar.L(f7Var) : bfVar.N(f7Var) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i39 |= bfVar.L(b1Var) ? 131072 : 65536;
        }
        if ((1572864 & i24) == 0) {
            i39 |= bfVar.M(z10) ? 1048576 : 524288;
        }
        if ((12582912 & i24) == 0) {
            i39 |= bfVar.M(z11) ? 8388608 : 4194304;
        }
        int iGX = g51.d.GX(bfVar, kVar3, i24, i39);
        if ((306783379 & iG3) == 306783378) {
            z12 = (38347923 & iGX) != 38347922;
        }
        if (bfVar.C1(z12, iG3 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            int i100 = iG3 >> 12;
            T(jVar2, qgVar, jhVar, z8, (i9.d) kVar3, i9.k.G(-110707747, new qc(z, z11, z10, blVar, str, obj, bVar, wVar, jVar, jVar3, kVar, kVar2, f7Var, b1Var), bfVar), bfVar, (i100 & 112) | (i100 & 14) | 196608 | ((iG3 >> 18) & 896) | ((iGX << 6) & 7168) | ((iGX >> 12) & 57344));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new qd(str, obj, z, jVar, (lm) jVar2, qgVar, jVar3, bVar, jhVar, wVar, kVar, z8, blVar, kVar2, f7Var, b1Var, z10, z11, (i9.d) kVar3, i, i24);
        }
    }
}
