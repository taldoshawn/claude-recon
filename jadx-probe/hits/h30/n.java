package h30;

import android.content.Context;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import c26.v;
import c29.p;
import c31.m;
import c42.s;
import c70.pn;
import c70.pp;
import c70.pz;
import d00.c1;
import d72.mh;
import d81.bj;
import e81.h5;
import e81.jh;
import f16.fs;
import f16.jq;
import g25.bd;
import g90.fd;
import g90.gc;
import h11.cc;
import h14.g6;
import h34.c9;
import h34.cn;
import h34.cr;
import h34.cw;
import h34.dk;
import h34.dl;
import h34.dm;
import h34.fh;
import h34.fl;
import h34.fv;
import h34.g7;
import h34.gg;
import h34.gj;
import h34.gs;
import h34.j1;
import h34.jg;
import h34.jm;
import h34.kw;
import h34.kx;
import h34.kz;
import h34.l0;
import h34.lj;
import h34.ln;
import h34.m4;
import h35.c2;
import h35.cg;
import h35.cm;
import h35.ct;
import h36.bt;
import h39.bh;
import h4.b7;
import h4.b8;
import h40.bm;
import h40.cd;
import h9.c6;
import h9.cf;
import i22.bl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import k26.bb;
import k32.cp;
import k67.dc;
import k84.dj;
import k84.h6;
import n1.b6;
import n1.b9;
import p52.bp;
import p93.d1;
import q13.c5;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ n(m4 m4Var, p69.g gVar, cr crVar) {
        this.CF = (byte) 9;
        this.CH = gVar;
        this.CG = crVar;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:194:0x0550  */
    /* JADX WARN: Code duplicated, block: B:196:0x055a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0561  */
    /* JADX WARN: Code duplicated, block: B:200:0x0565  */
    /* JADX WARN: Code duplicated, block: B:202:0x0570  */
    /* JADX WARN: Code duplicated, block: B:203:0x0575  */
    /* JADX WARN: Code duplicated, block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x012d  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        String string;
        Long lC9;
        l0 l0VarB5;
        String str;
        Long lC10;
        boolean z;
        b7 b7Var;
        boolean z8;
        ct ctVar;
        byte b = 13;
        Class cls = null;
        byte b44 = 1;
        byte b56 = 10;
        switch (this.CF) {
            case 0:
                l lVar = (l) this.CG;
                p69.g gVar = (p69.g) this.CH;
                p51.m mVar = (p51.m) obj;
                Object obj2 = mVar.CF;
                boolean z10 = lVar.P2() instanceof g;
                if (z10) {
                    lVar.K1 = mVar;
                }
                if (!z10) {
                    gVar.invoke(mVar);
                }
                return p51.b2.B;
            case 1:
                l lVar2 = (l) this.CG;
                mh mhVar = new mh((g6) this.CH, (byte) 20);
                lVar2.K2 = mhVar;
                return new cc(lVar2, mhVar, b56);
            case 2:
                c1 c1Var = (c1) this.CG;
                String str2 = (String) this.CH;
                b9 b9Var = (b9) obj;
                b6.B4(c1Var.F, b9Var);
                if (str2.length() > 0) {
                    b6.BQ(str2, b9Var);
                }
                return p51.b2.B;
            case 3:
                fl flVar = (fl) this.CG;
                String str3 = (String) this.CH;
                bl blVar = (bl) obj;
                kw kwVar = kw.CH;
                dk dkVar = dk.CH;
                kz kzVar = kz.CH;
                String str4 = flVar.G;
                flVar.K.invoke();
                if (p70.q.H(bd.C(blVar.D("Content-Type")), "text/html")) {
                    return dm.CH;
                }
                if (blVar.T() != 206) {
                    l0 l0VarB6 = j1.B5(blVar, str4);
                    if (l0VarB6.equals(kzVar)) {
                        return dkVar;
                    }
                    String str5 = null;
                    if (!l0VarB6.equals(kwVar)) {
                        if (!(l0VarB6 instanceof kx)) {
                            o80.k.X();
                            return null;
                        }
                        str5 = ((kx) l0VarB6).B;
                    }
                    p79.v vVar = com.anthropic.claude.filedownload.c.C;
                    String strD = blVar.D("ETag");
                    if (strD == null || (string = p79.x.FG(strD).toString()) == null || string.length() <= 0 || p79.b5.C5(string, "W/", false) || com.anthropic.claude.filedownload.c.G(blVar)) {
                        string = null;
                    }
                    flVar.M = string;
                    String strD2 = blVar.D("Content-Length");
                    Long lC11 = strD2 != null ? p79.b5.C9(strD2, 10) : null;
                    flVar.Q = lC11;
                    if (!flVar.J || com.anthropic.claude.filedownload.c.G(blVar)) {
                        lC11 = null;
                    }
                    return flVar.D(blVar, 0L, lC11, str5);
                }
                long jH = flVar.F.H();
                if (str3 != null) {
                    if (!com.anthropic.claude.filedownload.c.G(blVar)) {
                        String strD3 = blVar.D("ETag");
                        if (p70.q.H(strD3 != null ? p79.x.FG(strD3).toString() : null, str3)) {
                            p79.v vVar2 = com.anthropic.claude.filedownload.c.C;
                            String strD4 = blVar.D("Content-Range");
                            String string2 = strD4 != null ? p79.x.FG(strD4).toString() : null;
                            if (string2 == null) {
                                string2 = "";
                            }
                            p79.s sVarG = vVar2.G(string2);
                            if (sVarG != null) {
                                String str6 = (String) ((bp) sVarG.C()).get(1);
                                String str7 = (String) ((bp) sVarG.C()).get(2);
                                lC9 = p79.b5.C9((String) ((bp) sVarG.C()).get(3), 10);
                                if (lC9 != null) {
                                    long jLongValue = lC9.longValue();
                                    if (jLongValue > jH && (lC10 = p79.b5.C9(str6, 10)) != null && lC10.longValue() == jH) {
                                        Long lC12 = p79.b5.C9(str7, 10);
                                        long j = jLongValue - 1;
                                        if (lC12 == null || lC12.longValue() != j) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (lC9 != null) {
                        return dl.CH;
                    }
                    l0VarB5 = j1.B5(blVar, str4);
                    if (!l0VarB5.equals(kzVar)) {
                        return dkVar;
                    }
                    str = null;
                    if (!l0VarB5.equals(kwVar)) {
                        if (l0VarB5 instanceof kx) {
                            o80.k.X();
                            return null;
                        }
                        str = ((kx) l0VarB5).B;
                    }
                    flVar.Q = lC9;
                    return flVar.D(blVar, jH, lC9, str);
                }
                p79.v vVar3 = com.anthropic.claude.filedownload.c.C;
                lC9 = null;
                if (lC9 != null) {
                    return dl.CH;
                }
                l0VarB5 = j1.B5(blVar, str4);
                if (!l0VarB5.equals(kzVar)) {
                    return dkVar;
                }
                str = null;
                if (!l0VarB5.equals(kwVar)) {
                    if (l0VarB5 instanceof kx) {
                        o80.k.X();
                        return null;
                    }
                    str = ((kx) l0VarB5).B;
                }
                flVar.Q = lC9;
                return flVar.D(blVar, jH, lC9, str);
            case 4:
                g7 g7Var = (g7) this.CG;
                l58.n nVarD = ((l01.bd) this.CH).B.D();
                if (g7Var.K5 != nVarD) {
                    nVarD.D(e8.l.W("FileSaveHost_", g7Var.K2), c5.B, new cn(g7Var, b44));
                    g7Var.K5 = nVarD;
                }
                return new fv();
            case 5:
                g7 g7Var2 = (g7) this.CG;
                c0.k kVar = (c0.k) this.CH;
                c0.j jVarM = c9.M(kVar, g7Var2.NZ(), new g0.j(1, g7Var2, cls, "", "ea8dd51eb29f", 0, (byte) 23));
                g7Var2.K4 = kVar;
                g7Var2.K6.add(jVarM);
                d1 d1Var = g7Var2.JZ;
                gs gsVar = new gs(jVarM);
                d1Var.getClass();
                d1Var.R(null, gsVar);
                g7Var2.CH.B(g7Var2.NZ(), true);
                return new cc(g7Var2, jVarM, (byte) 11);
            case 6:
                g7 g7Var3 = (g7) this.CG;
                p93.p pVar = (p93.p) this.CH;
                g7Var3.K1.add(pVar);
                d1 d1Var2 = g7Var3.K0;
                d1Var2.getClass();
                d1Var2.R(null, pVar);
                return new cc(g7Var3, pVar, (byte) 12);
            case 7:
                p70.b2 b2Var = (p70.b2) this.CG;
                gg ggVar = (gg) this.CH;
                Throwable th = (Throwable) obj;
                boolean z11 = true;
                if (!b2Var.CF && (ggVar.H || ((!gj.B(ggVar.R) && g59.q.M(th)) || g59.q.G(th)))) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case 8:
                fl flVar2 = (fl) this.CG;
                jm jmVar = (jm) this.CH;
                Throwable th2 = (Throwable) obj;
                if (flVar2.P || ((Boolean) jmVar.F.invoke(th2)).booleanValue()) {
                    z = g59.r.G(th2);
                }
                return Boolean.valueOf(z);
            case 9:
                p69.g gVar2 = (p69.g) this.CH;
                cr crVar = (cr) this.CG;
                bl blVar2 = (bl) obj;
                String strC = bd.C(blVar2.D("Content-Type"));
                return ((strC == null || strC.equals("application/octet-stream") || jg.B(strC)) && ((Boolean) gVar2.invoke(blVar2.F2())).booleanValue()) ? new lj(crVar.C) : ln.CH;
            case 10:
                p69.b bVar = (p69.b) this.CG;
                c2 c2Var = (c2) this.CH;
                if (((Boolean) obj).booleanValue()) {
                    bVar.invoke();
                }
                c2Var.B.invoke();
                return p51.b2.B;
            case 11:
                cg cgVar = (cg) this.CG;
                if (((Boolean) ((c6) this.CH).getValue()).booleanValue()) {
                    cgVar.D.setValue(Boolean.TRUE);
                    k26.h.BL(cgVar.B);
                }
                return new gc(cgVar, b);
            case 12:
                g89.c cVar = (g89.c) this.CG;
                c6 c6Var = (c6) this.CH;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue) {
                    ((p69.b) c6Var.getValue()).invoke();
                }
                cVar.B(!zBooleanValue);
                return p51.b2.B;
            case 13:
                d44.w wVar = (d44.w) this.CG;
                Object obj3 = this.CH;
                ((ArrayList) wVar.G).add(obj3);
                return new cc(wVar, obj3, b);
            case 14:
                c84.cc ccVar = (c84.cc) this.CG;
                final c29.n nVar = (c29.n) this.CH;
                c42.g gVar3 = (c42.g) obj;
                gVar3.D = ccVar;
                gVar3.H = e8.l.B8(ccVar.G, ":anim");
                gVar3.P(1280);
                k40.b5.X(gVar3);
                gVar3.M = new c29.n() { // from class: com.anthropic.claude.filepreview.b
                    @Override // c29.n
                    public final p B(m mVar2, s sVar, v vVar4) {
                        p pVarB = nVar.B(mVar2, sVar, vVar4);
                        if (pVarB != null) {
                            return pVarB;
                        }
                        throw new StaysStill();
                    }
                };
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                h36.b7.P3((h36.b7) this.CG, (bb) this.CH, ((h38.b) obj) != null, false, null, 24);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                h5 h5Var = (h5) this.CG;
                g16.b2 b2Var2 = (g16.b2) this.CH;
                return new h36.b7(h5Var, (fh) b2Var2.G(fh.class, null), (cw) b2Var2.G(cw.class, null), (jh) b2Var2.G(jh.class, null), (g12.j) b2Var2.G(g12.j.class, null));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                bt btVar = (bt) this.CG;
                p69.g gVar4 = (p69.g) this.CH;
                String str8 = (String) obj;
                fd fdVar = btVar.B;
                if (fdVar.D() != null) {
                    fdVar.F(null);
                    btVar.C.B = 0;
                    btVar.H.invoke(pp.OPENED);
                }
                gVar4.invoke(str8);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h37.d dVar = (h37.d) this.CG;
                dc dcVar = (dc) this.CH;
                Context context = (Context) obj;
                k84.b2 b2VarC = dVar.C(context);
                if (b2VarC == null) {
                    return new FrameLayout(context);
                }
                dcVar.B(b2VarC);
                return b2VarC;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                h39.b4 b4Var = (h39.b4) this.CG;
                p69.b bVar2 = (p69.b) this.CH;
                h35.s sVar = b4Var.J;
                if (sVar != null) {
                    sVar.B.execute(sVar.J);
                }
                return new cc(bVar2, b4Var, (byte) 14);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                h35.c cVar2 = (h35.c) this.CG;
                bh bhVar = (bh) this.CH;
                if (!cVar2.B()) {
                    bhVar.H(pz.AFTER_RENDERER_GONE);
                }
                return new d78.b5((byte) 4);
            case 21:
                h35.c9 c9Var = (h35.c9) this.CG;
                String str9 = (String) this.CH;
                if (c9Var != null && !p70.q.H(c9Var.B, str9)) {
                    c9Var.C.R();
                    c9Var.D.R();
                    c9Var.B = str9;
                }
                return new b7.b9((byte) 8);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                h4.b9 b9Var2 = (h4.b9) this.CG;
                AccessibilityManager accessibilityManager = (AccessibilityManager) this.CH;
                if (((z9.v) obj) == z9.v.ON_RESUME) {
                    b9Var2.getClass();
                    b9Var2.CH.setValue(Boolean.valueOf(accessibilityManager.isEnabled()));
                    accessibilityManager.addAccessibilityStateChangeListener(b9Var2);
                    b8 b8Var = b9Var2.CJ;
                    if (b8Var != null) {
                        b8Var.CF.setValue(Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()));
                        accessibilityManager.addTouchExplorationStateChangeListener(b8Var);
                    }
                    if (Build.VERSION.SDK_INT >= 33 && (b7Var = b9Var2.CK) != null) {
                        b7Var.B.setValue(Boolean.valueOf(h4.b9.G(accessibilityManager)));
                        b7Var.C.setValue(Boolean.valueOf(h4.b9.H(accessibilityManager)));
                        h4.b6.B(accessibilityManager, g56.m.N(b7Var));
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                h40.c1 c1Var2 = (h40.c1) this.CG;
                k84.b2 b2Var3 = (k84.b2) this.CH;
                String str10 = (String) obj;
                h40.c cVar3 = c1Var2.B;
                try {
                    b2Var3.evaluateJavascript(str10, null);
                    break;
                } catch (Throwable th3) {
                    if (th3 instanceof CancellationException) {
                        throw th3;
                    }
                    cVar3.D.invoke(th3);
                }
                return p51.b2.B;
            case 24:
                bm bmVar = (bm) this.CG;
                z9.x xVar = (z9.x) this.CH;
                bmVar.C.invoke("pdfViewer.away(false)");
                return new jq((b00.w) obj, xVar, bmVar, b44);
            case 25:
                g16.b2 b2Var4 = (g16.b2) this.CG;
                Context context2 = (Context) this.CH;
                q20.k kVar2 = (q20.k) b2Var4.G(q20.k.class, null);
                g37.j jVar = (g37.j) b2Var4.G(g37.j.class, null);
                dj djVar = (dj) b2Var4.G(dj.class, null);
                h6 h6Var = (h6) b2Var4.G(h6.class, null);
                k84.b1 b1Var = (k84.b1) b2Var4.J(k84.b1.class, null);
                c68.b1 b1Var2 = (c68.b1) b2Var4.G(c68.b1.class, null);
                c72.bb bbVar = (c72.bb) b2Var4.G(c72.bb.class, null);
                g62.c cVar4 = (g62.c) b2Var4.G(g62.c.class, null);
                g36.r rVar = (g36.r) b2Var4.G(g36.r.class, null);
                g21.k kVar3 = (g21.k) b2Var4.G(g21.k.class, null);
                context2.getClass();
                g12.j jVar2 = (g12.j) b2Var4.G(g12.j.class, null);
                h36.f fVar = (h36.f) b2Var4.J(h36.f.class, null);
                if (fVar != null) {
                    z8 = fVar.B;
                }
                return new cd(kVar2, jVar, djVar, h6Var, b1Var, b1Var2, bbVar, cVar4, rVar, kVar3, context2, jVar2, z8, new fs(b2Var4, (byte) 29));
            case 26:
                p69.g gVar5 = (p69.g) this.CH;
                f0.b8 b8Var2 = (f0.b8) this.CG;
                ((Boolean) obj).getClass();
                gVar5.invoke(Integer.valueOf(((cf) b8Var2.G.CH).N()));
                return p51.b2.B;
            case 27:
                Map map = (Map) this.CG;
                c6 c6Var2 = (c6) this.CH;
                int iIntValue = ((Integer) obj).intValue();
                if (map == null) {
                    return null;
                }
                Object objC4 = p52.b2.C4((List) c6Var2.getValue(), iIntValue);
                cm cmVar = objC4 instanceof cm ? (cm) objC4 : null;
                String str11 = null;
                if (cmVar != null && (ctVar = cmVar.CF) != null) {
                    str11 = ctVar.D;
                }
                return (bj) map.get(str11 != null ? new cp(str11) : null);
            case 28:
                return new cc((h41.m) this.CG, (c6) this.CH, (byte) 15);
            default:
                k67.fv fvVar = (k67.fv) this.CG;
                c6 c6Var3 = (c6) this.CH;
                pn pnVar = (pn) obj;
                k67.x xVarH = fvVar.H();
                if (xVarH instanceof k67.w) {
                    ((p69.j) c6Var3.getValue()).invoke(pnVar, Boolean.valueOf(((k67.w) xVarH).B));
                } else if (!xVarH.equals(k67.v.CH)) {
                    o80.k.X();
                    return null;
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ n(p69.g gVar, f0.b8 b8Var) {
        this.CF = (byte) 26;
        this.CH = gVar;
        this.CG = b8Var;
    }

    public /* synthetic */ n(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
