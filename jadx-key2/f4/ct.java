package f4;

import b05.dh;
import com.anthropic.claude.mainactivity.AssistantOverlayActivity;
import d5.dl;
import d54.dz;
import d54.ss;
import d55.fc;
import d72.ns;
import d98.wq;
import e4.dn;
import e4.ds;
import e4.f4;
import e89.xc;
import f16.cc5;
import f16.dd1;
import f19.gc;
import f33.c98;
import f33.lp;
import f33.pj;
import f34.k6;
import f36.b45;
import f36.b86;
import f36.bf7;
import f36.bg6;
import f36.sg;
import f41.h6;
import f41.h8;
import f44.fn;
import f44.fp;
import f44.gr;
import f44.h9;
import f44.hj;
import f44.hz;
import f44.lv;
import f44.m5;
import h0.jh;
import h0.kt;
import h14.dv;
import h14.fw;
import h14.g1;
import h14.g6;
import h14.h3;
import h14.j0;
import h48.fr;
import i02.dp;
import i02.fq;
import i02.ft;
import i50.fh;
import i50.g3;
import i54.f1;
import i54.f2;
import i54.f3;
import j18.vw;
import java.util.List;
import java.util.WeakHashMap;
import k56.jj;
import k73.dk;
import m4.dt;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ct implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ ct(fw fwVar, p69.k kVar, h14.d9 d9Var, dl dlVar, int[] iArr, boolean z) {
        this.CF = (byte) 11;
        this.CG = fwVar;
        this.CH = kVar;
        this.CJ = d9Var;
        this.CK = iArr;
    }

    private final Object B(Object obj, Object obj2, Object obj3) {
        h88.d3 d3Var = (h88.d3) this.CG;
        String str = (String) this.CH;
        p69.b bVar = (p69.b) this.CJ;
        p69.b bVar2 = (p69.b) this.CK;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            if (d3Var != null) {
                bfVar.CD(-1938462286);
                h01.bk.W(0, 2, bfVar, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14162d, bfVar));
            } else {
                bfVar.CD(37267018);
            }
            bfVar.Z(false);
            h93.j.J(str, bfVar, 0);
            if (bVar != null) {
                bfVar.CD(37351276);
                h93.j.D((p69.b) g51.r.C(bfVar, bfVar.L(bVar2) | bfVar.L(bVar), new cc5(bVar2, bVar, (byte) 21)), bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(37503114);
                bfVar.Z(false);
            }
            if (d3Var != null) {
                bfVar.CD(-1938448686);
                h05.b.BC(d3Var.H, null, bfVar, 0);
            } else {
                bfVar.CD(37657866);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object C(Object obj, Object obj2, Object obj3) {
        j6.w wVarK;
        g6 g6Var = (g6) this.CG;
        AssistantOverlayActivity assistantOverlayActivity = (AssistantOverlayActivity) this.CH;
        String str = (String) this.CJ;
        k54.p pVar = (k54.p) this.CK;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        int i = AssistantOverlayActivity.KS;
        byte b = 6;
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            boolean zP = k67.bc_.P(bfVar);
            j6.s sVar = j6.s.CF;
            if (zP) {
                bfVar.CD(1756795988);
                bfVar.Z(false);
                wVarK = sVar;
            } else {
                bfVar.CD(1756796827);
                float fD = (o6.k.D(k67.bc_.BP(bfVar)) / 2.0f) + 0.0f;
                g1 g1Var = g1.B;
                wVarK = dn.K(sVar, fD + g1.M + 0.0f + g1.V(bfVar) + 0.0f);
                bfVar.Z(false);
            }
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV;
            i9.d dVarG = i9.k.G(639163995, new b45((Object) b2Var, (Object) g6Var, (Object) assistantOverlayActivity, str, (byte) 25), bfVar);
            g51.h.B(bfVar, k51.b4.BN(wVarK, (p69.b) g51.r.C(bfVar, false, new d52.b7(b2Var, b)), bfVar, 48), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (k67.bc_.P(bfVar)) {
                bfVar.CD(-589705297);
                g51.h.B(bfVar, sVar, e4.z.D(j6.c.CF, false));
                e8.l.B6(dVarG, bfVar, 6, true, false);
            } else {
                bfVar.CD(-589704313);
                dVarG.invoke(bfVar, 6);
                bfVar.Z(false);
            }
            assistantOverlayActivity.X(str, pVar, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(g6Var), new h94.p(0, g6Var, null, "", "31f7cf4d4771", 0, (byte) 0))), bfVar, 64);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object D(Object obj, Object obj2, Object obj3) {
        j6.w wVar = (j6.w) this.CG;
        h9.c6 c6Var = (h9.c6) this.CH;
        k9.d dVar = (k9.d) this.CJ;
        String str = (String) this.CK;
        h97.g gVar = (h97.g) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((h9.bf) mVar).J(gVar.ordinal()) ? 4 : 2;
        }
        if (!g51.d.J6(mVar, iIntValue)) {
            ((h9.bf) mVar).C4();
        } else if (gVar.ordinal() != 3) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1889363252);
            j93.b3 b3Var = j93.b4.B;
            long j = j93.b4.B(bfVar).P;
            j93.b4.B.getClass();
            g51.h.B(bfVar, d5.t.K(wVar, j, j93.b3.J), e4.z.D(j6.c.CK, false));
            if (gVar == h97.g.CF) {
                bfVar.CD(-756259842);
                h02.m.B(null, h02.s.CN, j93.b4.B(bfVar).B.DR(), false, false, bfVar, 48, 25);
            } else {
                bfVar.CD(-1969135974);
            }
            bfVar.Z(false);
            if (gVar == h97.g.CG) {
                bfVar.CD(-1969030450);
                g98.j.D(g98.d.F.L4, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412d5, bfVar), dn.W(j6.s.CF, 36.0f), null, j93.b4.B(bfVar).B.DR(), bfVar, 384, 8);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1968650886);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(1889339322);
            c27.k kVar = (c27.k) c6Var.getValue();
            kVar.getClass();
            h02.bk.J(((c27.j) kVar).C.B, i9.k.G(-1539507881, new h23.q((Object) dVar, (Object) wVar, (Object) str, (byte) 22), bfVar2), bfVar2, 48);
            bfVar2.Z(false);
        }
        return p51.b2.B;
    }

    private final Object F(Object obj, Object obj2, Object obj3) {
        i02.bf bfVar = (i02.bf) this.CG;
        fq fqVar = (fq) this.CH;
        String str = (String) this.CJ;
        p69.b bVar = (p69.b) this.CK;
        String str2 = (String) obj;
        Integer num = (Integer) obj2;
        String str3 = (String) obj3;
        p69.k kVar = bfVar.T;
        if (kVar != null) {
            kVar.invoke(str2, num, str3);
        }
        if (str2.equals("WebViewError") || str2.equals("WebViewHttpError") || str2.equals("SandboxUrlInvalid") || str2.equals("timeout") || str2.equals("WebViewUnavailable") || str2.equals("TlsWithheld") || str2.equals("PreviousProcessAlive") || str2.equals("pageKeptCrashing")) {
            fqVar.C(str);
            bVar.invoke();
        }
        return p51.b2.B;
    }

    private final Object G(Object obj, Object obj2, Object obj3) {
        p69.l lVar = (p69.l) this.CG;
        ft ftVar = (ft) this.CH;
        fq fqVar = (fq) this.CJ;
        dp dpVar = (dp) this.CK;
        String str = (String) obj;
        Integer num = (Integer) obj2;
        String str2 = (String) obj3;
        if (lVar != null) {
            lVar.invoke(i02.bj.L(ftVar), str, num, str2);
        }
        if (str.equals("WebViewError") || str.equals("WebViewHttpError") || str.equals("SandboxUrlInvalid") || str.equals("timeout") || str.equals("WebViewUnavailable") || str.equals("TlsWithheld") || str.equals("PreviousProcessAlive") || str.equals("pageKeptCrashing")) {
            fqVar.C(dpVar.B);
        }
        return p51.b2.B;
    }

    private final Object H(Object obj, Object obj2, Object obj3) {
        String str = (String) this.CG;
        fh fhVar = (fh) this.CH;
        i50.x xVar = (i50.x) this.CJ;
        i50.w wVar = (i50.w) this.CK;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            h01.bs.F(g98.d.F.LB, str, (p69.b) g51.r.C(bfVar, bfVar.L(fhVar) | bfVar.L(xVar) | bfVar.L(wVar), new i50.b1(fhVar, xVar, wVar, (byte) 4)), e4.q.BB(j6.s.CF, 0.0f, 0.0f, g3.C, 0.0f, 11), null, false, null, bfVar, 0, 112);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object J(Object obj, Object obj2, Object obj3) {
        k67.d1 d1Var = (k67.d1) this.CG;
        e7.b9 b9Var = (e7.b9) this.CH;
        List list = (List) this.CJ;
        f3 f3Var = (f3) this.CK;
        e4.b4 b4Var = (e4.b4) obj;
        h9.m mVar = (h9.m) obj2;
        if (b05.dg.V((Integer) obj3, mVar, b4Var, mVar)) {
            k65.bb bbVarC6 = p6.f.C6(d1Var, mVar, 0);
            h9.j.C(k65.b3.C.B(bbVarC6), i9.k.G(-1006358353, new e72.g(d1Var, bbVarC6, b9Var, list, f3Var, ((o6.h) p76.v.G(new o6.h((b4Var.F() - 56.0f) + 0.0f), new o6.h(420.0f))).CF, h05.b.BQ(b4Var, mVar)), mVar), mVar, 56);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object K(Object obj, Object obj2, Object obj3) {
        boolean zF;
        f2 f2Var = (f2) this.CG;
        i53.z zVar = (i53.z) this.CH;
        p69.g gVar = (p69.g) this.CJ;
        i9.d dVar = (i9.d) this.CK;
        e4.cz czVar = (e4.cz) obj;
        h9.m mVar = (h9.m) obj2;
        if (d26.g.G((Integer) obj3, mVar, czVar, mVar)) {
            j6.s sVar = j6.s.CF;
            g51.h.B(mVar, e4.q.X(e4.q.B5(k67.d3.C(sVar, mVar), k67.bc_.B0(czVar))), e4.b5.B(e4.q.D, j6.c.K1, mVar, 0));
            h9.bf bfVar = (h9.bf) mVar;
            if (f2Var != null) {
                bfVar.CD(-391584002);
                zF = i54.cl.F(mVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(745799063);
                bfVar.Z(false);
                zF = false;
            }
            if (zF) {
                h9.bf bfVar2 = (h9.bf) mVar;
                bfVar2.CD(-391583435);
                h05.k.B8(zVar, f2Var, gVar, dn.H(e4.q.B9(e4.q.B5(sVar, new k67.cx(czVar)), 16.0f, 16.0f, 16.0f, 8.0f), 1.0f), mVar, 0, 0);
                bfVar2.Z(false);
            } else {
                h9.bf bfVar3 = (h9.bf) mVar;
                bfVar3.CD(745971087);
                bfVar3.Z(false);
            }
            dVar.invoke(new k67.d0(new k67.d1(czVar), k67.d3.D(0.0f, mVar, 1)), mVar, 0);
            ((h9.bf) mVar).Z(true);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object L(Object obj, Object obj2, Object obj3) {
        h14.d5 d5Var = (h14.d5) this.CG;
        i74.h hVar = (i74.h) this.CH;
        g66.bg bgVar = hVar.CH;
        p69.g gVar = (p69.g) this.CJ;
        h3 h3Var = (h3) this.CK;
        fw fwVar = (fw) obj;
        h9.m mVar = (h9.m) obj2;
        if (fc.V((Integer) obj3, mVar, fwVar, mVar)) {
            byte b = 1;
            d5Var.B(null, mVar, 0, 1);
            h9.bf bfVar = (h9.bf) mVar;
            p92.p pVar = (p92.p) bfVar.Q(k43.b.B);
            h9.j.P(hVar, pVar, (p69.j) g51.r.C(bfVar, bfVar.N(pVar) | bfVar.L(hVar), new i67.p(pVar, hVar, (byte) 6)), bfVar);
            k61.b8 b8VarB = k61.b9.B(bfVar);
            i3.b.K(hVar.JX, (p69.j) g51.r.C(bfVar, bfVar.L(b8VarB) | bfVar.L(gVar), new i74.b(b8VarB, gVar, b)), bfVar, 0);
            g51.h.B(bfVar, dv.BG(j6.s.CF, fwVar), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            g3.w wVar = hVar.K1;
            g3.w wVar2 = hVar.K2;
            String strBW = i94.c2.BW(bgVar.G(), bfVar);
            boolean zP = bgVar.P();
            boolean zNZ = hVar.NZ();
            boolean zP8 = hVar.P8();
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, bfVar.L(hVar), new i74.k(hVar, b));
            k1.b2 b2VarB7 = k51.b4.B7(false, null, bfVar, 0, 3);
            boolean zP6 = hVar.P6();
            g90.d4 d4Var = hVar.K5;
            if (!h3Var.J().G) {
                d4Var = null;
            }
            h01.bm.L(wVar, wVar2, strBW, zP, zNZ, zP8, gVar2, b2VarB7, zP6, d4Var, null, bfVar, 6, 0, 2176);
            bfVar.Z(true);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x04ce  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        j6.w wVar;
        dk dkVar;
        j6.w wVarT;
        boolean z;
        p51.b2 b2Var;
        j6.w wVar2;
        j6.w wVarN;
        byte b = this.CF;
        h9.bs bsVar = h9.l.B;
        j6.s sVar = j6.s.CF;
        p51.b2 b2Var2 = p51.b2.B;
        Object obj4 = this.CK;
        Object obj5 = this.CJ;
        Object obj6 = this.CH;
        Object obj7 = this.CG;
        byte b44 = 0;
        int i = 0;
        p58.f fVar = null;
        k9.d dVarB = null;
        switch (b) {
            case 0:
                k3.c3 c3Var = (k3.c3) obj7;
                cf cfVar = (cf) obj6;
                n9.b4 b4Var = (n9.b4) obj5;
                long j = b4Var.C;
                n9.w wVar3 = (n9.w) obj4;
                j6.w wVar4 = (j6.w) obj;
                ((Integer) obj3).getClass();
                h9.bf bfVar = (h9.bf) ((h9.m) obj2);
                bfVar.CD(-84507373);
                boolean zBooleanValue = ((Boolean) bfVar.Q(m4.cm.B3)).booleanValue();
                boolean zM = bfVar.M(zBooleanValue);
                Object objBV = bfVar.BV();
                if (zM || objBV == bsVar) {
                    objBV = new g4.b1(zBooleanValue);
                    bfVar.CQ(objBV);
                }
                g4.b1 b1Var = (g4.b1) objBV;
                boolean z8 = c3Var.CF != 16;
                if (((dt) bfVar.Q(m4.cm.X)).C() && cfVar.D() && n4.br.F(j) && z8) {
                    bfVar.CD(-707487962);
                    n4.l lVar = b4Var.B;
                    n4.br brVar = new n4.br(j);
                    boolean zN = bfVar.N(b1Var);
                    Object objBV2 = bfVar.BV();
                    if (zN || objBV2 == bsVar) {
                        objBV2 = new b63.f(b1Var, fVar, (byte) 15);
                        bfVar.CQ(objBV2);
                    }
                    h9.j.P(lVar, brVar, (p69.j) objBV2, bfVar);
                    boolean zL = bfVar.L(c3Var) | bfVar.N(b1Var) | bfVar.N(wVar3) | bfVar.L(b4Var) | bfVar.N(cfVar);
                    Object objBV3 = bfVar.BV();
                    if (zL || objBV3 == bsVar) {
                        objBV3 = new b86((Object) b1Var, (Object) wVar3, (Object) b4Var, (Object) cfVar, (Object) c3Var, (byte) 3);
                        bfVar.CQ(objBV3);
                    }
                    j6.w wVarJ = k0.l.J(wVar4, (p69.g) objBV3);
                    bfVar.Z(false);
                    wVar = wVarJ;
                } else {
                    bfVar.CD(-705473241);
                    bfVar.Z(false);
                    wVar = sVar;
                }
                bfVar.Z(false);
                return wVar;
            case 1:
                pj pjVar = (pj) obj7;
                k6 k6Var = (k6) obj6;
                dd1 dd1Var = (dd1) obj5;
                j08.g gVar = (j08.g) obj4;
                e89.k kVar = (e89.k) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar, kVar, iIntValue, iIntValue);
                if (g51.d.J6(mVar, iF)) {
                    h9.bf bfVar2 = (h9.bf) mVar;
                    f07.b3.G(pjVar, (p69.g) g51.r.C(bfVar2, bfVar2.L(k6Var) | g51.r.D(iF, 4), new cx((Object) k6Var, (Object) kVar, (byte) 2)), (p69.g) g51.r.C(bfVar2, g51.r.D(iF, 4) | bfVar2.L(dd1Var) | bfVar2.N(gVar), new bg6((Object) kVar, (Object) dd1Var, (Object) gVar, (byte) 7)), kVar.B, bfVar2, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var2;
            case 2:
                h8 h8Var = (h8) obj7;
                e6.b8 b8Var = (e6.b8) obj6;
                g3.w wVar5 = (g3.w) obj5;
                h9.c6 c6Var = (h9.c6) obj4;
                fw fwVar = (fw) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar2, fwVar, iIntValue2, iIntValue2);
                if (g51.d.J6(mVar2, iF2)) {
                    lp lpVarC = h8Var.CL.C();
                    String str = lpVarC != null ? lpVarC.B : null;
                    h9.bf bfVar3 = (h9.bf) mVar2;
                    f34.w.C.D(h8Var.CM, fwVar, str != null ? new vw(str, str.equals(((c98) h8Var.CH.getValue()).C)) : null, (p69.g) ((p70.m) g51.r.C(bfVar3, bfVar3.L(h8Var), new bf7(1, h8Var, false ? 1 : 0, "", "fbc7756225db", i, (byte) 12))), b8Var, wVar5, ((Boolean) c6Var.getValue()).booleanValue(), h8Var.CF, bfVar3, ((iF2 << 3) & 112) | 196608);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var2;
            case 3:
                xc xcVar = (xc) obj7;
                gc gcVar = (gc) obj6;
                k73.bh bhVar = (k73.bh) obj5;
                fw fwVar2 = (fw) obj4;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) mVar3;
                if (bfVar4.C1((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    p69.g gVar2 = xcVar.C;
                    if (gcVar == null || (dkVar = gcVar.B) == null) {
                        dkVar = k73.dg.CH;
                    }
                    j78.c0.X(bhVar, gVar2, fwVar2, dn.H(sVar, 1.0f), dkVar, bfVar4, 3072);
                } else {
                    bfVar4.C4();
                }
                return b2Var2;
            case 4:
                String str2 = (String) obj7;
                fn fnVar = (fn) obj6;
                p69.b bVar = (p69.b) obj5;
                p69.b bVar2 = (p69.b) obj4;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                h9.bf bfVar5 = (h9.bf) mVar4;
                if (bfVar5.C1((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    j93.b3 b3Var = j93.b4.B;
                    n4.bs bsVar2 = j93.b4.D(bfVar5).W.B.K;
                    float f = k47.b1.B;
                    kt.C(str2, e4.q.B7(sVar, 13.0f, 8.0f), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar2, bfVar5, 0, 0, 131068);
                    gr.B(3072, 0, bfVar5, i9.k.G(-1975122188, new d44.dn(bVar, bVar2, (byte) 8), bfVar5), e4.q.B8(dn.H(sVar, 1.0f), 8.0f, 0.0f, 2), fnVar.C);
                } else {
                    bfVar5.C4();
                }
                return b2Var2;
            case 5:
                hj hjVar = (hj) obj7;
                f44.h8 h8Var2 = (f44.h8) obj6;
                h9 h9Var = (h9) obj5;
                p69.k kVar2 = (p69.k) obj4;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) mVar5;
                if (bfVar6.C1((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    g51.h.B(bfVar6, hz.R(fp.CG(sVar, hjVar, h8Var2.equals(h9Var), bfVar6, 6)), e4.z.D(j6.c.CF, false));
                    kVar2.invoke(h8Var2.C, bfVar6, 0);
                    bfVar6.Z(true);
                } else {
                    bfVar6.C4();
                }
                return b2Var2;
            case 6:
                String str3 = (String) obj7;
                String str4 = (String) obj6;
                k26.bh bhVar2 = (k26.bh) obj5;
                m5 m5Var = (m5) obj4;
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                h9.bf bfVar7 = (h9.bf) mVar6;
                if (bfVar7.C1((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    lv.F(str3, str4, bhVar2, m5Var, bfVar7, 0);
                } else {
                    bfVar7.C4();
                }
                return b2Var2;
            case 7:
                f53.c8 c8Var = (f53.c8) obj7;
                jh jhVar = (jh) obj6;
                f53.bh bhVar3 = (f53.bh) obj5;
                i9.d dVar = (i9.d) obj4;
                e4.cz czVar = (e4.cz) obj;
                h9.m mVar7 = (h9.m) obj2;
                if (d26.g.G((Integer) obj3, mVar7, czVar, mVar7)) {
                    f89.p.D(c8Var.JZ, jhVar, mVar7, 48);
                    h9.bf bfVar8 = (h9.bf) mVar7;
                    l01.m.F(null, (p69.g) g51.r.C(bfVar8, bfVar8.N(c8Var), new f53.b6(c8Var, b44)), bfVar8, 0, 1);
                    j6.w wVarB5 = e4.q.B5(dn.F(sVar, 1.0f), czVar);
                    if (bhVar3 != null) {
                        bfVar8.CD(481290888);
                        f53.bg.J(bhVar3, wVarB5, 0.0f, null, bfVar8, 0, 12);
                        bfVar8.Z(false);
                    } else {
                        bfVar8.CD(481292441);
                        ss.W(0, dVar, wVarB5, bfVar8, false);
                    }
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var2;
            case 8:
                g92.bz bzVar = (g92.bz) obj7;
                h08.j jVar = (h08.j) obj6;
                g92.bb bbVar = (g92.bb) obj5;
                g92.b0 b0Var = (g92.b0) obj4;
                String str5 = (String) obj;
                m1.bh bhVar4 = (m1.bh) obj2;
                k2.d dVar2 = (k2.d) obj3;
                bzVar.C = str5;
                try {
                    dh dhVarB = jVar.B(h05.k.BT(str5));
                    g92.r rVar = bzVar.B;
                    h9.c6 c6Var2 = b0Var.B;
                    g92.b9 b9Var = b0Var.C;
                    int i24 = b0Var.D;
                    g92.b1 b1Var2 = new g92.b1(g92.p.C((String) ((p69.b) c6Var2.getValue()).invoke()), b9Var, i24, rVar);
                    long j30 = dVar2.B;
                    g92.v vVar = new g92.v(dhVarB.CG, (p69.g) dhVarB.CH);
                    try {
                        g92.bd bdVar = bbVar.B;
                        boolean zFS = false;
                        if (bdVar != null) {
                            if (!bdVar.K2) {
                                bdVar = null;
                            }
                            if (bdVar != null) {
                                try {
                                    zFS = bdVar.FS(b1Var2, bhVar4, j30, vVar);
                                } catch (Throwable th) {
                                    th = th;
                                    b1Var2.B();
                                    throw th;
                                }
                            }
                            break;
                        }
                        if (!zFS) {
                            b1Var2.B();
                        } else if (!b1Var2.B) {
                            b1Var2.B = true;
                            b9Var.B(i24, rVar, 1);
                        }
                        bzVar.C = "";
                        return Boolean.valueOf(zFS);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    bzVar.C = "";
                    throw th3;
                }
                break;
            case 9:
                i9.d dVar3 = (i9.d) obj7;
                h07.bd bdVar2 = (h07.bd) obj6;
                f0.d dVar4 = (f0.d) obj5;
                jj jjVar = (jj) obj4;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                h9.bf bfVar9 = (h9.bf) mVar8;
                if (bfVar9.C1((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    j6.w wVarK = d5.t.K(dn.H(sVar, 1.0f), h07.bk.B, k3.k.C);
                    WeakHashMap weakHashMap = f4.B4;
                    g51.h.B(bfVar9, e4.q.BM(wVarK, new ds(e4.cx.F(bfVar9).G, new e4.cl(e4.cx.F(bfVar9).C, 47))), e4.b5.B(e4.q.D, j6.c.K1, bfVar9, 0));
                    dVar3.X5(bdVar2, Integer.valueOf(((h9.cf) dVar4.G.CH).N()), jjVar, bfVar9, 0);
                    bfVar9.Z(true);
                } else {
                    bfVar9.C4();
                }
                return b2Var2;
            case 10:
                f0.b8 b8Var2 = (f0.b8) obj7;
                j6.w wVar6 = (j6.w) obj6;
                p69.g gVar3 = (p69.g) obj5;
                h07.cf cfVar2 = (h07.cf) obj4;
                j6.w wVar7 = (j6.w) obj;
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((h9.bf) mVar9).L(wVar7) ? 4 : 2;
                }
                h9.bf bfVar10 = (h9.bf) mVar9;
                if (bfVar10.C1((iIntValue8 & 19) != 18, iIntValue8 & 1)) {
                    j6.w wVarTS = e4.q.BB(wVar7, 0.0f, 0.0f, 0.0f, 8.0f, 7).TS(wVar6);
                    if (gVar3 != null) {
                        bfVar10.CD(-395770003);
                        boolean zN2 = bfVar10.N(cfVar2);
                        Object objBV4 = bfVar10.BV();
                        if (zN2 || objBV4 == bsVar) {
                            objBV4 = new h07.br(cfVar2, (byte) 0);
                            bfVar10.CQ(objBV4);
                        }
                        wVarT = m1.x.T(sVar, (p69.g) objBV4);
                    } else {
                        bfVar10.CD(-395768625);
                        wVarT = sVar;
                    }
                    bfVar10.Z(false);
                    h01.bm.J(wVarTS.TS(wVarT), b8Var2, bfVar10, 0);
                } else {
                    bfVar10.C4();
                }
                return b2Var2;
            case 11:
                fw fwVar3 = (fw) obj7;
                p69.k kVar3 = (p69.k) obj6;
                h14.d9 d9Var = (h14.d9) obj5;
                int[] iArr = (int[]) obj4;
                e4.b7 b7Var = (e4.b7) obj;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ((h9.bf) mVar10).L(b7Var) ? 4 : 2;
                }
                h9.bf bfVar11 = (h9.bf) mVar10;
                if (bfVar11.C1((iIntValue9 & 19) != 18, iIntValue9 & 1)) {
                    e4.q.F(dn.K(sVar, fwVar3.D), bfVar11);
                    kVar3.invoke(fw.B(fwVar3, 0.0f, 0.0f, 25), bfVar11, 0);
                    p69.l lVar2 = d9Var.CM;
                    bfVar11.CD(-1534972053);
                    bfVar11.Z(false);
                    if (iArr != null) {
                        bfVar11.CD(-1573533724);
                        boolean zN3 = bfVar11.N(iArr);
                        Object objBV5 = bfVar11.BV();
                        if (zN3 || objBV5 == bsVar) {
                            objBV5 = new e29.k(iArr, (byte) 2);
                            bfVar11.CQ(objBV5);
                        }
                        e4.q.F(m1.x.T(sVar, (p69.g) objBV5), bfVar11);
                    } else {
                        bfVar11.CD(-1534831189);
                    }
                    bfVar11.Z(false);
                    bfVar11.CD(-1573529083);
                    h0.ct.B6(sVar, fwVar3.C, bfVar11, false);
                } else {
                    bfVar11.C4();
                }
                return b2Var2;
            case 12:
                h23.cs csVar = (h23.cs) obj7;
                h9.c6 c6Var3 = (h9.c6) obj6;
                h9.c6 c6Var4 = (h9.c6) obj5;
                h9.c6 c6Var5 = (h9.c6) obj4;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                h9.bf bfVar12 = (h9.bf) mVar11;
                if (bfVar12.C1((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    if (csVar != null) {
                        z = csVar.Q();
                    }
                    bfVar12.C8(345367925, Boolean.valueOf(z));
                    g82.p pVar = (g82.p) c6Var3.getValue();
                    if (pVar == null || (csVar != null && csVar.Q())) {
                        pVar = null;
                    }
                    if (pVar == null) {
                        bfVar12.CD(2116577383);
                        bfVar12.Z(false);
                        b2Var = null;
                    } else {
                        bfVar12.CD(345371354);
                        pVar.WP(bfVar12, 0);
                        bfVar12.Z(false);
                        b2Var = b2Var2;
                    }
                    if (b2Var == null) {
                        bfVar12.CD(345371736);
                        String str6 = (String) c6Var4.getValue();
                        p69.j jVar2 = (p69.j) c6Var5.getValue();
                        if (jVar2 == null) {
                            bfVar12.CD(2116633989);
                            wVar2 = null;
                        } else {
                            wVar2 = (j6.w) ss.G(bfVar12, 345373180, 0, jVar2, bfVar12);
                        }
                        bfVar12.Z(false);
                        j6.w wVar8 = sVar;
                        if (wVar2 != null) {
                            wVar8 = wVar2;
                        }
                        h23.ch.D(wVar8, str6, bfVar12, 0);
                    } else {
                        bfVar12.CD(345369318);
                    }
                    bfVar12.Z(false);
                    bfVar12.Z(false);
                } else {
                    bfVar12.C4();
                }
                return b2Var2;
            case 13:
                p69.j jVar3 = (p69.j) obj6;
                h23.bk bkVar = (h23.bk) obj5;
                h23.bp bpVar = (h23.bp) obj4;
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                h9.bf bfVar13 = (h9.bf) mVar12;
                if (bfVar13.C1((iIntValue11 & 17) != 16, iIntValue11 & 1)) {
                    bfVar13.C8(-1798832202, obj7);
                    h23.cl.Q(jVar3, bkVar, bpVar, bfVar13, 0);
                    bfVar13.Z(false);
                } else {
                    bfVar13.C4();
                }
                return b2Var2;
            case 14:
                e81.b8 b8Var3 = (e81.b8) obj7;
                String str7 = (String) obj6;
                d23.p pVar2 = (d23.p) obj5;
                String str8 = (String) obj4;
                e4.dg dgVar = (e4.dg) obj;
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                int iF3 = g51.d.F(mVar13, dgVar, iIntValue12, iIntValue12);
                if (g51.d.J6(mVar13, iF3)) {
                    String str9 = b8Var3.K0;
                    String str10 = b8Var3.JZ;
                    g98.d dVarK = sg.K(str9);
                    String str11 = b8Var3.K1;
                    h9.b7 b7Var2 = fr.B;
                    h9.bf bfVar14 = (h9.bf) mVar13;
                    fr.C(dVarK, pVar2, h01.d.D(e4.q.B5(sVar, ((h48.fq) bfVar14.Q(b7Var2)).CH), str7 != null), null, str11, bfVar14, 0, 8);
                    if (str7 != null) {
                        bfVar14.CD(-1878602793);
                        g51.h.B(bfVar14, dgVar.C(sVar, 1.0f, true), e4.b5.B(e4.q.D, j6.c.K1, bfVar14, 0));
                        String strBK = k67.bc_.BK(str10, 1);
                        n4.bs bsVarK = fr.K((h48.fq) bfVar14.Q(b7Var2), bfVar14);
                        j93.b3 b3Var2 = j93.b4.B;
                        kt.C(strBK, h01.d.D(sVar, true), j93.b4.B(bfVar14).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bsVarK, bfVar14, 0, 24960, 110584);
                        h01.d.C(0, 4, bfVar14, null, str7, j93.b4.D(bfVar14).W.B.R);
                        bfVar14.Z(true);
                        h48.bf.B(bfVar14, 0);
                        bfVar14.Z(false);
                    } else {
                        bfVar14.CD(-1877888398);
                        h48.bf.C(dgVar, k67.bc_.BK(str10, 1), null, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar14, bfVar14.L(str8), new h14.f2(str8, (byte) 25))), null, null, null, bfVar14, iF3 & 14, 58);
                        bfVar14.Z(false);
                    }
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p69.j jVar4 = (p69.j) obj7;
                h48.fq fqVar = (h48.fq) obj6;
                p69.j jVar5 = (p69.j) obj5;
                i9.d dVar5 = (i9.d) obj4;
                e4.dg dgVar2 = (e4.dg) obj;
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                j6.m mVar15 = j6.c.CF;
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= ((h9.bf) mVar14).L(dgVar2) ? 4 : 2;
                }
                h9.bf bfVar15 = (h9.bf) mVar14;
                if (bfVar15.C1((iIntValue13 & 19) != 18, iIntValue13 & 1)) {
                    if (jVar4 != null) {
                        bfVar15.CD(1955366540);
                        g51.h.B(bfVar15, e4.q.B5(sVar, fqVar.CH), e4.z.D(mVar15, false));
                        fr.B(fqVar, jVar4, bfVar15, 0);
                        bfVar15.Z(true);
                        bfVar15.Z(false);
                    } else {
                        bfVar15.CD(1955467445);
                        bfVar15.Z(false);
                    }
                    dVar5.invoke(bfVar15, d37.b5.L(mVar15, false, bfVar15, dgVar2.C(sVar, 1.0f, true), 6));
                    bfVar15.Z(true);
                    if (jVar5 != null) {
                        bfVar15.CD(-2015127623);
                        fr.B(fqVar, i9.k.G(-572323876, new j0(fqVar, jVar5, (byte) 28), bfVar15), bfVar15, 48);
                    } else {
                        bfVar15.CD(1955626165);
                    }
                    bfVar15.Z(false);
                } else {
                    bfVar15.C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g98.d dVar6 = (g98.d) obj7;
                String str12 = (String) obj6;
                String str13 = (String) obj5;
                h48.b4 b4Var2 = (h48.b4) obj4;
                e4.dg dgVar3 = (e4.dg) obj;
                h9.m mVar16 = (h9.m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                if ((iIntValue14 & 6) == 0) {
                    iIntValue14 |= ((h9.bf) mVar16).L(dgVar3) ? 4 : 2;
                }
                h9.bf bfVar16 = (h9.bf) mVar16;
                if (bfVar16.C1((iIntValue14 & 19) != 18, iIntValue14 & 1)) {
                    j93.b3 b3Var3 = j93.b4.B;
                    n4.bs bsVarB = n4.bs.B(j93.b4.D(bfVar16).W.B.N, j93.b4.B(bfVar16).B.BQ(), 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214);
                    h48.fq fqVar2 = (h48.fq) bfVar16.Q(fr.B);
                    if (fqVar2.ordinal() != 0) {
                        bfVar16.CD(-1988753813);
                        kt.C(str13, g86.w.D(dn.BB(dgVar3.C(sVar, 1.0f, true), j6.c.K1, 2), str12), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVarB, bfVar16, 0, 0, 131068);
                        if (dVar6 != null) {
                            bfVar16.CD(-202695509);
                            fr.B(fqVar2, i9.k.G(-765824609, new h23.q((Object) dVar6, (Object) fqVar2, (Object) bsVarB, (byte) 9), bfVar16), bfVar16, 48);
                        } else {
                            bfVar16.CD(-1988463746);
                        }
                        bfVar16.Z(false);
                        if ((b4Var2 != null ? b4Var2.C : null) != null) {
                            bfVar16.CD(-202689132);
                            h48.bf.B(bfVar16, 0);
                        } else {
                            bfVar16.CD(-1988380418);
                        }
                        bfVar16.Z(false);
                        bfVar16.Z(false);
                    } else {
                        bfVar16.CD(-1988960366);
                        if (dVar6 == null) {
                            bfVar16.CD(-1988922826);
                        } else {
                            bfVar16.CD(-202706133);
                            dVarB = g98.w.B(dVar6, bfVar16, 0);
                        }
                        bfVar16.Z(false);
                        g98.b3.C(str13, g86.w.D(sVar, str12), bsVarB, dVarB, 2, 0L, 0.0f, 0L, 0, 0, null, bfVar16, 28672, 0, 2016);
                        bfVar16.Z(false);
                    }
                } else {
                    bfVar16.C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                i9.d dVar7 = (i9.d) obj7;
                k1.b2 b2Var3 = (k1.b2) obj6;
                p69.b bVar3 = (p69.b) obj5;
                h50.g gVar4 = (h50.g) obj4;
                j6.w wVar9 = (j6.w) obj;
                h9.m mVar17 = (h9.m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                int iF4 = g51.d.F(mVar17, wVar9, iIntValue15, iIntValue15);
                if (g51.d.J6(mVar17, iF4)) {
                    j93.b3 b3Var4 = j93.b4.B;
                    dVar7.N7(b2Var3, bVar3, new k3.b1(j93.b4.B(mVar17).CK), gVar4, wVar9, mVar17, Integer.valueOf(((iF4 << 12) & 57344) | 196608));
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                String str14 = (String) obj7;
                h9.c6 c6Var6 = (h9.c6) obj6;
                h9.c6 c6Var7 = (h9.c6) obj5;
                h9.c6 c6Var8 = (h9.c6) obj4;
                p69.b bVar4 = (p69.b) obj;
                h9.m mVar18 = (h9.m) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar18, bVar4, iIntValue16, iIntValue16);
                if (g51.d.J6(mVar18, iG5)) {
                    h9.bf bfVar17 = (h9.bf) mVar18;
                    h03.bw.B(((Boolean) c6Var6.getValue()).booleanValue(), bVar4, new h03.bs(new h03.bg(str14, g98.d.F.KV, false, null, true, null, null, null, 3, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar17, bfVar17.L(c6Var6) | bfVar17.L(c6Var7) | bfVar17.L(c6Var8), new wq(c6Var6, c6Var7, c6Var8, (byte) 6)), 4193772), (byte) 1), null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, bfVar17, (iG5 << 3) & 112, 0, 131064);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return B(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return C(obj, obj2, obj3);
            case 21:
                return D(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return F(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return G(obj, obj2, obj3);
            case 24:
                return H(obj, obj2, obj3);
            case 25:
                i53.z zVar = (i53.z) obj7;
                f1 f1Var = (f1) obj6;
                p69.g gVar5 = (p69.g) obj5;
                f3 f3Var = (f3) obj4;
                e4.cz czVar2 = (e4.cz) obj;
                h9.m mVar19 = (h9.m) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                int iF5 = g51.d.F(mVar19, czVar2, iIntValue17, iIntValue17);
                if (g51.d.J6(mVar19, iF5)) {
                    i54.bv.B(zVar, f1Var, gVar5, czVar2, false, f3Var, mVar19, ((iF5 << 9) & 7168) | 24576, 0);
                } else {
                    ((h9.bf) mVar19).C4();
                }
                return b2Var2;
            case 26:
                return J(obj, obj2, obj3);
            case 27:
                return K(obj, obj2, obj3);
            case 28:
                return L(obj, obj2, obj3);
            default:
                j6.w wVar10 = (j6.w) obj7;
                p69.b bVar5 = (p69.b) obj6;
                c84.cc ccVar = (c84.cc) obj5;
                i79.cp cpVar = (i79.cp) obj4;
                j6.w wVar11 = (j6.w) obj;
                h9.m mVar20 = (h9.m) obj2;
                if (dz.G((Integer) obj3, mVar20, wVar11, mVar20)) {
                    j6.w wVarTS2 = k67.fq.Z(wVar10).TS(wVar11);
                    h9.bf bfVar18 = (h9.bf) mVar20;
                    if (bVar5 != null) {
                        bfVar18.CD(-195612777);
                        wVarN = k56.cr.N(k51.ft.G(k51.cx.G(sVar, null, bfVar18, 6, 1), null, 2), false, null, new n1.r(0), null, bVar5, 11);
                    } else {
                        bfVar18.CD(-195611089);
                        wVarN = sVar;
                    }
                    bfVar18.Z(false);
                    g51.h.B(mVar20, wVarTS2.TS(wVarN), e4.z.D(j6.c.CF, false));
                    ns.N(ccVar, null, null, null, ((i79.cn) cpVar).C, null, null, null, null, null, mVar20, 0, 0, 2030);
                    ((h9.bf) mVar20).Z(true);
                } else {
                    ((h9.bf) mVar20).C4();
                }
                return b2Var2;
        }
    }

    public /* synthetic */ ct(h8 h8Var, h6 h6Var, e6.b8 b8Var, g3.w wVar, h9.c6 c6Var) {
        this.CF = (byte) 2;
        this.CG = h8Var;
        this.CH = b8Var;
        this.CJ = wVar;
        this.CK = c6Var;
    }

    public /* synthetic */ ct(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }
}
