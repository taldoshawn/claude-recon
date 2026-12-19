package d37;

import android.webkit.WebView;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.app.onboarding.OnboardingPage;
import com.anthropic.claude.artifact.navigation.ChatArtifactPage;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.bj5;
import d54.vd;
import d54.vf;
import d54.wc;
import d71.m9;
import d71.n6;
import d71.ql;
import d71.r5;
import d72.lw;
import d72.n5;
import d72.nr;
import d72.p2;
import d72.rf;
import d72.s3;
import d89.mm;
import d89.mr;
import d98.bv9;
import d98.bw0;
import d98.bw1;
import d98.cl9;
import d98.cm0;
import d98.dp1;
import d98.w4;
import d98.zw;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import k56.mb;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jf implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ jf(d45.h hVar, p69.g gVar, p69.b bVar, d45.d5 d5Var) {
        this.CF = (byte) 3;
        this.CG = hVar;
        this.CJ = gVar;
        this.CH = bVar;
        this.CK = d5Var;
    }

    private final Object B(Object obj, Object obj2) {
        List list = (List) this.CG;
        p69.k kVar = (p69.k) this.CH;
        p69.g gVar = (p69.g) this.CJ;
        ((Integer) obj2).getClass();
        h9.bf bfVar = (h9.bf) ((h9.m) obj);
        bfVar.CD(-1151460436);
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        int i = 0;
        for (Object obj3 : list) {
            int i24 = i + 1;
            if (i < 0) {
                p52.v.B3();
                throw null;
            }
            String str = (String) kVar.invoke(obj3, bfVar, 0);
            Object obj4 = this.CK;
            arrayList.add(new h03.bg(str, null, false, Boolean.valueOf(p70.q.H(obj3, obj4)), false, Integer.valueOf(i), null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar, bfVar.N(obj3) | bfVar.N(obj4) | bfVar.L(gVar), new ql(obj3, obj4, gVar, (byte) 20)), 4194262));
            i = i24;
        }
        bfVar.Z(false);
        return arrayList;
    }

    private final Object C(Object obj, Object obj2) {
        dp1 dp1Var = (dp1) this.CG;
        p69.k kVar = (p69.k) this.CH;
        e6.d dVar = (e6.d) this.CJ;
        h9.m mVar = (h9.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
            if (dp1Var == null) {
                bfVar.CD(1253073002);
                kVar.invoke(dVar, bfVar, 0);
            } else {
                bfVar.CD(1253073834);
                d98.f4 f4Var = d98.f4.JX;
                Object obj3 = this.CK;
                if (obj3 == f4Var) {
                    obj3 = null;
                }
                boolean zL = bfVar.L(dp1Var) | bfVar.L(obj3);
                Object objBV = bfVar.BV();
                byte b = 1;
                if (zL || objBV == h9.l.B) {
                    objBV = new bj5(dp1Var, obj3, b);
                    bfVar.CQ(objBV);
                }
                g51.h.B(bfVar, j6.s.CF, (m1.c7) objBV);
                kVar.invoke(dVar, bfVar, 0);
                bfVar.Z(true);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object D(Object obj, Object obj2) {
        h9.cs[] csVarArr = (h9.cs[]) this.CG;
        p69.j jVar = (p69.j) this.CH;
        cm0 cm0Var = (cm0) this.CJ;
        i9.d dVar = (i9.d) this.CK;
        h9.m mVar = (h9.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
            h9.j.D((h9.cs[]) Arrays.copyOf(csVarArr, csVarArr.length), i9.k.G(591145451, new d77.c4((Object) jVar, (Object) cm0Var, (Object) dVar, (byte) 10), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object F(Object obj, Object obj2) {
        zw zwVar = (zw) this.CG;
        w4 w4Var = (w4) this.CH;
        j6.w wVar = (j6.w) this.CJ;
        j6.w wVar2 = (j6.w) this.CK;
        h9.m mVar = (h9.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
            cl9 cl9Var = zwVar.B7;
            bw1 bw1Var = (bw1) cl9Var.C.invoke();
            c84.c8 c8Var = (c84.c8) cl9Var.H.invoke();
            String str = (String) cl9Var.J.invoke();
            String str2 = (String) cl9Var.K.invoke();
            String str3 = (String) cl9Var.M.invoke();
            p69.b bVar = w4Var.P;
            if (!bw1Var.TJ()) {
                bVar = null;
            }
            p69.b bVar2 = w4Var.V;
            if (!bw1Var.equals(bw0.CH)) {
                bVar2 = null;
            }
            nr.J(c8Var, str, bVar, bVar2, ((Boolean) cl9Var.N.invoke()).booleanValue(), wVar.TS(wVar2), !(bw1Var instanceof bv9) ? null : (bv9) bw1Var, str3, str2, bfVar, 0, 0);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v86 */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v53 */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        i9.d dVarG;
        String str;
        h9.bf bfVar;
        d44.bb bbVar = 0;
        z = false;
        boolean z = false;
        Object objB = 0;
        objB = 0;
        Class cls = null;
        d73.b bVarP2 = null;
        byte b = 0;
        switch (this.CF) {
            case 0:
                d3 d3Var = (d3) this.CG;
                k54.bc_ bc_Var = (k54.bc_) this.CH;
                p69.g gVar = (p69.g) this.CJ;
                h9.c6 c6Var = (h9.c6) this.CK;
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    h9.bf bfVar2 = (h9.bf) mVar;
                    g90.fg.D("mailto:".concat(d3Var.B), (p69.b) g51.r.C(mVar, false, new c9(c6Var, (byte) 6)), (p69.g) g51.r.C(mVar, bfVar2.N(d3Var) | bfVar2.N(bc_Var) | bfVar2.L(gVar), new b61.g((Object) bc_Var, (Object) gVar, (Object) d3Var, (byte) 9)), null, null, null, null, null, true, mVar, 100663344, 760);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return p51.b2.B;
            case 1:
                d45.bh bhVar = (d45.bh) this.CG;
                i47.v vVar = (i47.v) this.CH;
                j6.w wVar = (j6.w) this.CJ;
                io.sentry.internal.debugmeta.d dVar = (io.sentry.internal.debugmeta.d) this.CK;
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    d45.cf.C(bhVar, mVar2, 0);
                    d45.t tVar = bhVar.L8;
                    d45.cf.J(tVar, mVar2, 0);
                    h9.bf bfVar3 = (h9.bf) mVar2;
                    p77.b bVar = (p70.m) g51.r.C(bfVar3, bfVar3.L(tVar), new b70.b4(bbVar, tVar, cls, "", "c88a3a8c413a", false ? 1 : 0, (byte) 15));
                    if (dVar != null) {
                        bVar = null;
                    }
                    p69.b bVar2 = (p69.b) bVar;
                    p77.b bVar3 = (p70.m) g51.r.C(bfVar3, bfVar3.L(tVar), new b70.b4(bbVar, tVar, cls, "", "a10af14ac03f", false ? 1 : 0, (byte) 16));
                    if (dVar != null) {
                        bVar3 = null;
                    }
                    p69.b bVar4 = (p69.b) bVar3;
                    k42.t tVarP8 = bhVar.P8();
                    i47.v vVarC = tVar.C();
                    if (vVarC != null && vVarC.C) {
                        tVarP8 = null;
                    }
                    if (tVarP8 == null || dVar != null) {
                        tVarP8 = null;
                    }
                    if (tVarP8 == null) {
                        bfVar3.CD(-959702003);
                        bfVar3.Z(false);
                        dVarG = null;
                    } else {
                        bfVar3.CD(-959702002);
                        dVarG = i9.k.G(-994912210, new b63.k(bhVar, tVarP8, (byte) 5), bfVar3);
                        bfVar3.Z(false);
                    }
                    i9.d dVar2 = q69.c.B;
                    if (dVar2 == null) {
                        dVar2 = new i9.d(1683016724, new c77.f((byte) 8), false);
                        q69.c.B = dVar2;
                    }
                    p69.b bVarP = d45.cf.P(bhVar, null, bfVar3, 0, 2);
                    if (dVar != null) {
                        bVarP = null;
                    }
                    h05.b.T(vVar, bVar2, bVar4, wVar, dVarG, dVar2, bVarP, dVar != null ? (p69.b) dVar.CF : null, bfVar3, 196608);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            case 2:
                d45.ch chVar = (d45.ch) this.CG;
                d45.bh bhVar2 = (d45.bh) this.CH;
                io.sentry.internal.debugmeta.d dVar3 = (io.sentry.internal.debugmeta.d) this.CJ;
                j6.w wVar2 = (j6.w) this.CK;
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    d45.cf.L(chVar, bhVar2, dVar3 != null ? (p69.b) dVar3.CF : null, wVar2, mVar3, 0);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return p51.b2.B;
            case 3:
                d45.h hVar = (d45.h) this.CG;
                p69.g gVar2 = (p69.g) this.CJ;
                p69.b bVar5 = (p69.b) this.CH;
                d45.d5 d5Var = (d45.d5) this.CK;
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    d48.l lVar = (d48.l) g17.b.C(d48.l.class, mVar4);
                    g12.j jVar = (g12.j) g17.b.C(g12.j.class, mVar4);
                    h9.bf bfVar4 = (h9.bf) mVar4;
                    com.anthropic.claude.app.main.loggedin.m.L(i9.k.G(1947644756, new d45.cq((Object) gVar2, (Object) lVar, (Object) bVar5, l01.b.Q(p70.b8.B(d48.d5.class), l01.b.L(p70.b8.B(d48.d5.class)), null, (p69.g) g51.r.C(bfVar4, bfVar4.N(lVar) | bfVar4.N(hVar) | bfVar4.N(jVar), new b61.g((Object) lVar, (Object) hVar, (Object) jVar, (byte) 12)), bfVar4, 4), (Object) hVar, (Object) d5Var, (byte) 1), bfVar4), bfVar4, 6);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return p51.b2.B;
            case 4:
                OnboardingPage onboardingPage = (OnboardingPage) this.CG;
                com.anthropic.claude.app.onboarding.f fVar = (com.anthropic.claude.app.onboarding.f) this.CH;
                i33.bx bxVar = fVar.K2;
                p69.k kVar = (p69.k) this.CJ;
                d51.bp bpVar = (d51.bp) this.CK;
                h9.m mVar5 = (h9.m) obj;
                if (!g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar5).C4();
                } else if (onboardingPage.equals(OnboardingPage.Grove.INSTANCE) && !bxVar.F() && fVar.P9()) {
                    h9.bf bfVar5 = (h9.bf) mVar5;
                    bfVar5.CD(-1246297130);
                    p69.j jVar2 = (p69.j) g51.r.C(bfVar5, bfVar5.N(fVar), new d51.bd(fVar, (byte) 1));
                    int i = com.anthropic.claude.app.onboarding.f.MC;
                    h9.j.L(bfVar5, fVar, jVar2);
                    boolean z8 = false;
                    if (((Boolean) bxVar.T.getValue()).booleanValue() && !bxVar.F()) {
                        z8 = true;
                    }
                    l60.d.C(null, z8, (p69.b) ((p70.m) g51.r.C(bfVar5, bfVar5.N(fVar), new b70.b4(bbVar, fVar, cls, "", "5f1013507ca9", false ? 1 : 0, (byte) 29))), bfVar5, 0);
                    bfVar5.Z(false);
                } else {
                    h9.bf bfVar6 = (h9.bf) mVar5;
                    bfVar6.CD(-1246035583);
                    kVar.invoke(bpVar, bfVar6, 0);
                    bfVar6.Z(false);
                }
                return p51.b2.B;
            case 5:
                p69.b bVar6 = (p69.b) this.CG;
                j6.w wVar3 = (j6.w) this.CH;
                p69.b bVar7 = (p69.b) this.CJ;
                p69.b bVar8 = (p69.b) this.CK;
                h9.m mVar6 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                g86.bp bpVar2 = g86.bp.CH;
                if (g51.d.J9(mVar6, iIntValue)) {
                    g90.gt.B(mVar6, 0);
                    if (bVar6 != null) {
                        h9.bf bfVar7 = (h9.bf) mVar6;
                        bfVar7.CD(1785491935);
                        g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14021c, bfVar7), null, false, null, null, null, null, null, wVar3, 0, null, null, null, bVar6, bfVar7, 0, 0, 7934);
                        bfVar7.Z(false);
                    } else {
                        h9.bf bfVar8 = (h9.bf) mVar6;
                        bfVar8.CD(1785709121);
                        bfVar8.Z(false);
                    }
                    if (bVar7 != null) {
                        h9.bf bfVar9 = (h9.bf) mVar6;
                        bfVar9.CD(1785750661);
                        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14021f, bfVar9);
                        g86.bt btVar = bpVar2;
                        if (bVar6 == null) {
                            btVar = g86.bn.CH;
                        }
                        g86.w.C(strS, null, false, null, btVar, null, null, null, wVar3, 0, null, null, null, bVar7, bfVar9, 0, 0, 7918);
                        bfVar9.Z(false);
                    } else {
                        h9.bf bfVar10 = (h9.bf) mVar6;
                        bfVar10.CD(1786054337);
                        bfVar10.Z(false);
                    }
                    g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b6, mVar6), null, false, null, bpVar2, null, null, null, null, 0, null, null, null, bVar8, mVar6, 24576, 0, 8174);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return p51.b2.B;
            case 6:
                p69.m mVar7 = (p69.m) this.CG;
                ClaudeAppOverlay.ShellPlacedViewer shellPlacedViewer = (ClaudeAppOverlay.ShellPlacedViewer) this.CH;
                p69.b bVar9 = (p69.b) this.CJ;
                d77.d1 d1Var = (d77.d1) this.CK;
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    mVar7.X5(shellPlacedViewer, bVar9, d1Var, mVar8, 48);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return p51.b2.B;
            case 7:
                wc wcVar = (wc) this.CG;
                d55.bs bsVar = (d55.bs) this.CH;
                l04.c5 c5Var = (l04.c5) this.CJ;
                l04.fd fdVar = (l04.fd) this.CK;
                String str2 = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                vf vfVar = bsVar.D;
                d44.h4 h4Var = wcVar.V;
                d44.b6 b6Var = h4Var.D;
                bbVar = b6Var != null ? b6Var.C : 0;
                boolean z10 = l60.f.X(d55.bh.T(c5Var, fdVar, bbVar != 0 ? bbVar.K6 : null)) == d68.j2.CH;
                l04.b6 b6Var2 = wcVar.B;
                Object objCF = p52.b2.CF(((l04.cp) b6Var2.D.getValue()).D);
                ClaudeAppOverlay.ArtifactLinkViewer artifactLinkViewer = objCF instanceof ClaudeAppOverlay.ArtifactLinkViewer ? (ClaudeAppOverlay.ArtifactLinkViewer) objCF : null;
                if (artifactLinkViewer == null || !p70.q.H(artifactLinkViewer.B.ZG(), str2) || vfVar.B(b6Var2, artifactLinkViewer)) {
                    artifactLinkViewer = null;
                }
                if (artifactLinkViewer == null) {
                    g74.b1 b1VarJ = wcVar.J();
                    ClaudeAppOverlay.ArtifactLinkViewer artifactLinkViewer2 = new ClaudeAppOverlay.ArtifactLinkViewer(zBooleanValue ? new d66.b(str2) : new d66.c(str2));
                    d44.b6 b6Var3 = h4Var.D;
                    d44.bb bbVar2 = b6Var3 != null ? b6Var3.C : null;
                    vfVar.B.B(new vd(b6Var2, b1VarJ, artifactLinkViewer2, z10, bbVar2 != null ? bbVar2.K7 : null));
                } else if (!j78.c0.CG(wcVar, artifactLinkViewer)) {
                    wcVar.C();
                }
                return p51.b2.B;
            case 8:
                j6.w wVar4 = (j6.w) this.CG;
                h0.jh jhVar = (h0.jh) this.CH;
                d56.f fVar2 = (d56.f) this.CJ;
                p69.b bVar10 = (p69.b) this.CK;
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    h11.b1.C(wVar4, null, null, null, i9.k.G(-901485193, new d51.cd(jhVar, (byte) 1), mVar9), null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(-281540438, new d47.d6(fVar2, bVar10, (byte) 4), mVar9), mVar9, 24576, 3072, 8174);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return p51.b2.B;
            case 9:
                d64.b bVar11 = (d64.b) this.CG;
                d64.cv cvVar = (d64.cv) this.CH;
                d64.c cVar = (d64.c) this.CJ;
                p80.n nVar = (p80.n) this.CK;
                h9.m mVar10 = (h9.m) obj;
                if (g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    io.sentry.config.b.C(bVar11, cvVar, cVar, nVar, mVar10, 0);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return p51.b2.B;
            case 10:
                d64.dm dmVar = (d64.dm) this.CG;
                d69.fq fqVar = (d69.fq) this.CH;
                d69.g1 g1Var = (d69.g1) this.CJ;
                p69.b bVar12 = (p69.b) this.CK;
                ((Integer) obj2).getClass();
                h9.bf bfVar11 = (h9.bf) ((h9.m) obj);
                bfVar11.CD(962077036);
                g82.l lVar2 = new g82.l(g98.d.F.C, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403b0, bfVar11), (j6.w) null, false, false, (String) null, false, 0, (String) null, (String) null, (String) null, (p69.j) null, (Object) null, (p69.k) null, (p69.b) g51.r.C(bfVar11, bfVar11.L(dmVar) | bfVar11.L(fqVar) | bfVar11.L(g1Var) | bfVar11.L(bVar12), new c18.t(dmVar, fqVar, g1Var, bVar12, (byte) 19)), 32764);
                if (!dmVar.H().D.B) {
                    lVar2 = null;
                }
                List listV = p52.v.V(lVar2);
                bfVar11.Z(false);
                return listV;
            case 11:
                d71.b2 b2Var = (d71.b2) this.CG;
                List list = (List) this.CH;
                d69.g1 g1Var2 = (d69.g1) this.CJ;
                d69.f0 f0Var = (d69.f0) this.CK;
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    h9.bf bfVar12 = (h9.bf) mVar11;
                    h9.j.L(bfVar12, b2Var, (p69.j) g51.r.C(bfVar12, bfVar12.L(b2Var), new d38.b(b2Var, (byte) 20)));
                    d68.gr grVar = (d68.gr) b2Var.C;
                    d69.b bVarF = f0Var.F();
                    if (bVarF != null) {
                        if (!((Boolean) f0Var.CG.invoke()).booleanValue()) {
                            bVarF = null;
                        }
                        if (bVarF != null && bVarF.KB) {
                            grVar = null;
                        }
                    }
                    d52.cn cnVar = new d52.cn((Object) f0Var, (Object) g1Var2, (Object) b2Var, true, (byte) 11);
                    if (!f0Var.N()) {
                        cnVar = null;
                    }
                    d71.fd.C(list, grVar, cnVar, bfVar12, 0);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return p51.b2.B;
            case 12:
                d71.h5 h5Var = (d71.h5) this.CG;
                d71.q qVar = (d71.q) this.CH;
                p69.b bVar13 = (p69.b) this.CJ;
                d71.hd hdVar = (d71.hd) this.CK;
                WebView webView = (WebView) obj;
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                k84.b9 b9Var = webView instanceof k84.b9 ? (k84.b9) webView : null;
                if (b9Var != null && hdVar != null && hdVar.C == b9Var) {
                    b9Var.KX = null;
                    hdVar.C = null;
                    hdVar.D = null;
                }
                if (((Boolean) h5Var.invoke(webView)).booleanValue()) {
                    d69.cx cxVar = (d69.cx) bVar13.invoke();
                    int i24 = d71.kd.C;
                    d69.g1 g1Var3 = qVar.B;
                    g1Var3.K3.setValue(null);
                    j83.h0 h0Var = g1Var3.LS;
                    if (h0Var != null) {
                        ((LinkedHashMap) h0Var.CG).clear();
                    }
                    g1Var3.KH = false;
                    if (g1Var3.R() != d69.fs.CG || g1Var3.L2) {
                        g1Var3.K2.setValue(bool);
                        d69.g1.L(g1Var3, c70.hj.RENDERER_CRASH, null, null, null, 28);
                    } else {
                        p69.j jVar3 = g1Var3.CH;
                        long jLongValue = ((Number) g1Var3.CJ.invoke()).longValue();
                        Long l = g1Var3.KW;
                        if (l == null) {
                            p99.d.Q("Required value was null.");
                            return null;
                        }
                        jVar3.invoke(Long.valueOf(jLongValue - l.longValue()), Integer.valueOf(g1Var3.KX));
                        g1Var3.KF.setValue(Boolean.TRUE);
                    }
                    d69.f0 f0Var2 = qVar.F;
                    f0Var2.KK.setValue(d69.cz.CF);
                    h9.cj cjVar = f0Var2.KN;
                    Boolean bool2 = Boolean.FALSE;
                    cjVar.setValue(bool2);
                    f0Var2.KP.setValue(bool2);
                    f0Var2.L5 = null;
                    f0Var2.C();
                    qVar.D.B();
                    if (cxVar != null) {
                        cxVar.B();
                    }
                }
                return p51.b2.B;
            case 13:
                r5 r5Var = (r5) this.CG;
                n6 n6Var = (n6) this.CH;
                p69.j jVar4 = (p69.j) this.CJ;
                p69.j jVar5 = (p69.j) this.CK;
                h9.m mVar12 = (h9.m) obj;
                if (g51.d.J9(mVar12, ((Integer) obj2).intValue())) {
                    m9.K(r5Var, "end buttons", i9.k.G(775427979, new fn(n6Var, jVar4, jVar5, (byte) 18), mVar12), mVar12, 432);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return p51.b2.B;
            case 14:
                s3 s3Var = (s3) this.CG;
                k56.c1 c1Var = (k56.c1) this.CH;
                j6.w wVar5 = (j6.w) this.CJ;
                i9.d dVar4 = (i9.d) this.CK;
                h9.m mVar13 = (h9.m) obj;
                if (g51.d.J9(mVar13, ((Integer) obj2).intValue())) {
                    d72.bf.Q(s3Var, c1Var, wVar5, dVar4, mVar13, 3136, 0);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j6.w wVar6 = (j6.w) this.CG;
                d72.gb gbVar = (d72.gb) this.CH;
                String str3 = (String) this.CJ;
                String str4 = (String) this.CK;
                h9.m mVar14 = (h9.m) obj;
                if (g51.d.J9(mVar14, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar14, wVar6.TS(p2.CF), e4.b5.B(e4.q.D, j6.c.K1, mVar14, 0));
                    c79.b9 b9VarB5 = lw.B5(gbVar);
                    if (b9VarB5 == null) {
                        h9.bf bfVar13 = (h9.bf) mVar14;
                        bfVar13.CD(780194055);
                        bfVar13.Z(false);
                    } else {
                        h9.bf bfVar14 = (h9.bf) mVar14;
                        bfVar14.CD(780194056);
                        d71.fd.B(b9VarB5, null, mVar14, 0, 2);
                        bfVar14.Z(false);
                    }
                    g51.h.B(mVar14, j6.s.CF, e4.dc.B(new e4.m(4.0f, true, new f62.bs((byte) 9)), j6.c.JZ, mVar14, 54));
                    h9.bf bfVar15 = (h9.bf) mVar14;
                    if (str3 != null) {
                        bfVar15.CD(-1873430704);
                        lw.K(g98.d.F.F4, mVar14, 0);
                    } else {
                        bfVar15.CD(2053213386);
                    }
                    bfVar15.Z(false);
                    h9.bf bfVar16 = (h9.bf) mVar14;
                    if (str4 != null) {
                        bfVar16.CD(-1873428442);
                        lw.L(0, 0, 6, mVar14, null, str4);
                    } else {
                        bfVar16.CD(2053273898);
                    }
                    bfVar16.Z(false);
                    h9.bf bfVar17 = (h9.bf) mVar14;
                    bfVar17.Z(true);
                    bfVar17.Z(true);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p90.b9.BF((p90.b8) this.CG, null, 0, new d47.cf(this.CH, (String) obj2, this.CJ, this.CK, obj, (byte) 9), 3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                k58.bb bbVar3 = (k58.bb) this.CG;
                ChatArtifactPage chatArtifactPage = (ChatArtifactPage) this.CH;
                d77.h hVar2 = (d77.h) this.CJ;
                d77.cj cjVar2 = (d77.cj) this.CK;
                h9.m mVar15 = (h9.m) obj;
                if (g51.d.J9(mVar15, ((Integer) obj2).intValue())) {
                    h47.d.BB(bbVar3, chatArtifactPage, new d72.kq(hVar2, d77.h.class, "versionIndex", "getVersionIndex()I", 0, (byte) 2), i9.k.G(980174530, new d74.bb(cjVar2, b), mVar15), mVar15, 3072, 0);
                } else {
                    ((h9.bf) mVar15).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                d77.h hVar3 = (d77.h) this.CG;
                p69.b bVar14 = (p69.b) this.CH;
                d77.d dVar5 = (d77.d) this.CK;
                p69.g gVar3 = (p69.g) this.CJ;
                ((Integer) obj2).getClass();
                h9.bf bfVar18 = (h9.bf) ((h9.m) obj);
                bfVar18.CD(-1357495);
                if (!hVar3.K1 ? !(dVar5 == null || !hVar3.PB()) : !(!hVar3.PQ() || bVar14 == null)) {
                    bVarP2 = hVar3.P2();
                }
                int iPK = hVar3.PK();
                Object obj3 = bVarP2 != null ? bVarP2.C : null;
                if (bVarP2 != null) {
                    d73.b bVar15 = bVarP2;
                    if (hVar3.K1) {
                        bVar15 = null;
                    }
                    if (bVar15 != null) {
                        objB = bVar15.B.B();
                    }
                }
                boolean zJ = bfVar18.J(iPK) | bfVar18.L(obj3) | bfVar18.L(objB) | bfVar18.L(gVar3);
                Object objBV = bfVar18.BV();
                if (zJ || objBV == h9.l.B) {
                    objBV = bVarP2 != null ? (g92.t) gVar3.invoke(bVarP2) : null;
                    bfVar18.CQ(objBV);
                }
                g92.t tVar2 = (g92.t) objBV;
                bfVar18.Z(false);
                return tVar2;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                d73.b bVar16 = (d73.b) this.CG;
                d77.bc_ bc_Var2 = (d77.bc_) this.CH;
                p90.b8 b8Var = (p90.b8) this.CJ;
                p69.b bVar17 = (p69.b) this.CK;
                ((Integer) obj2).getClass();
                h9.bf bfVar19 = (h9.bf) ((h9.m) obj);
                bfVar19.CD(1008802576);
                p53.d dVarC = d77.bk.C(bVar16, bc_Var2, b8Var, bVar17, bfVar19, 0);
                bfVar19.Z(false);
                return dVarC;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                d77.dt dtVar = (d77.dt) this.CG;
                com.anthropic.claude.artifact.sheet.c cVar2 = dtVar.J;
                d73.h hVar4 = (d73.h) this.CH;
                p90.c7 c7Var = (p90.c7) this.CJ;
                AtomicReference atomicReference = (AtomicReference) this.CK;
                q41.n nVar2 = (q41.n) obj;
                if (((Long) obj2).longValue() <= 26214400) {
                    d77.d5 d5Var2 = dtVar.K;
                    if (!d5Var2.B()) {
                        if (!((Boolean) d5Var2.C.invoke()).booleanValue()) {
                            str = "isn't multi-process";
                        } else if (((Boolean) d5Var2.D.invoke()).booleanValue()) {
                            q41.bf bfVarF = com.anthropic.claude.artifact.sheet.c.F(cVar2, hVar4.getFileName(), nVar2, 26214400L, new d77.g(bbVar, c7Var, cls, "", "8d5af4130f06", 1, (byte) 9), 8);
                            if (bfVarF != null) {
                                while (!atomicReference.compareAndSet(null, bfVarF)) {
                                    if (atomicReference.get() != null) {
                                        cVar2.B(bfVarF);
                                    }
                                }
                            }
                        } else {
                            str = "can't run document-start scripts";
                        }
                        String str5 = (String) d5Var2.F.invoke();
                        if (str5 == null) {
                            str5 = "unknown";
                        }
                        SilentException.B(new SilentException(j7.b.V("The large HTML viewer is off because this WebView ", str, ". WebView version: ", str5)), g59.z.CF, p52.v.T("large-html-viewer-off", str), 2);
                    }
                }
                return p51.b2.B;
            case 21:
                d5.dl dlVar = (d5.dl) this.CG;
                k1.b2 b2Var2 = (k1.b2) this.CH;
                e0.b7 b7Var = (e0.b7) this.CJ;
                i9.d dVar6 = (i9.d) this.CK;
                h9.m mVar16 = (h9.m) obj;
                if (g51.d.J9(mVar16, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar16, d5.t.R(k1.d.F(f2.d.D(d5.t.V(mb.C(e4.dn.H(j6.s.CF, 1.0f), dlVar, 0.0f, 6), dlVar, false, null, false, 14)), (p69.g) g51.r.C(mVar16, false, new d79.bj(b2Var2, (byte) 0)))), e4.z.D(j6.c.CF, false));
                    h9.j.C(e0.b9.B.B(b7Var), i9.k.G(-1430301036, new d79.bk(dVar6, b2Var2, objB), mVar16), mVar16, 56);
                    ((h9.bf) mVar16).Z(true);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                b14.k kVar2 = (b14.k) this.CG;
                k56.jj jjVar = (k56.jj) this.CH;
                d89.ds dsVar = (d89.ds) this.CJ;
                j6.w wVar7 = (j6.w) this.CK;
                h9.m mVar17 = (h9.m) obj;
                if (g51.d.J9(mVar17, ((Integer) obj2).intValue())) {
                    e99.f4 f4Var = (e99.f4) kVar2.CK;
                    rf.C(k1.d.H(k61.cn.B(n5.CV(j6.s.CF, jjVar, true, true, f4Var), dsVar.J), dsVar.K).TS(wVar7), f4Var, mVar17, 0);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                d89.h0 h0Var2 = (d89.h0) this.CG;
                String str6 = (String) this.CH;
                d89.gz gzVar = (d89.gz) this.CJ;
                p69.j jVar6 = (p69.j) this.CK;
                h9.m mVar18 = (h9.m) obj;
                if (g51.d.J9(mVar18, ((Integer) obj2).intValue())) {
                    e4.m mVar19 = new e4.m(8.0f, true, new f62.bs((byte) 9));
                    j6.w wVarC = j6.s.CF;
                    g51.h.B(mVar18, wVarC, e4.b5.B(mVar19, j6.c.K1, mVar18, 6));
                    j93.b3 b3Var = j93.b4.B;
                    n4.bs bsVar2 = j93.b4.D(mVar18).W.B.N;
                    long jDR = j93.b4.B(mVar18).B.DR();
                    if (h0Var2 != null) {
                        bfVar = (h9.bf) mVar18;
                        bfVar.CD(-1750874335);
                        wVarC = n1.x.C(wVarC, false, (p69.g) g51.r.C(mVar18, false, new d89.bm((byte) 10)));
                    } else {
                        bfVar = (h9.bf) mVar18;
                        bfVar.CD(-1750873143);
                    }
                    bfVar.Z(false);
                    h0.kt.C(str6, wVarC, jDR, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar2, mVar18, 0, 0, 131064);
                    if (gzVar == null || !gzVar.C) {
                        gzVar = null;
                    }
                    h9.bf bfVar20 = (h9.bf) mVar18;
                    if (gzVar == null) {
                        bfVar20.CD(1557591147);
                        bfVar20.Z(false);
                    } else {
                        bfVar20.CD(1557591148);
                        g86.w.C(gzVar.B, null, false, null, g86.br.CH, g86.b6.H, null, null, null, 0, null, null, null, gzVar.D, mVar18, 221184, 0, 8142);
                        bfVar20.Z(false);
                    }
                    h9.bf bfVar21 = (h9.bf) mVar18;
                    if (jVar6 == null) {
                        bfVar21.CD(1557737560);
                    } else {
                        bfVar21.CD(-1750865719);
                        jVar6.invoke(mVar18, 0);
                    }
                    bfVar21.Z(false);
                    ((h9.bf) mVar18).Z(true);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return p51.b2.B;
            case 24:
                j6.w wVarB = j6.s.CF;
                mm.b bVar18 = (mm.b) this.CG;
                mm mmVar = (mm) this.CH;
                String str7 = (String) this.CJ;
                n8.b2 b2Var3 = (n8.b2) this.CK;
                h9.m mVar20 = (h9.m) obj;
                if (g51.d.J9(mVar20, ((Integer) obj2).intValue())) {
                    n4.l lVarH = mr.H(bVar18.C, mmVar);
                    h9.bf bfVar22 = (h9.bf) mVar20;
                    if (str7 == null) {
                        bfVar22.CD(1122487159);
                    } else {
                        bfVar22.CD(1122487910);
                        wVarB = n1.x.B(wVarB, (p69.g) g51.r.C(bfVar22, false, new d50.v((byte) 19)));
                    }
                    bfVar22.Z(false);
                    h0.kt.D(lVarH, wVarB, 0L, null, 0L, null, b2Var3, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, null, null, mVar20, 0, 0, 523196);
                } else {
                    ((h9.bf) mVar20).C4();
                }
                return p51.b2.B;
            case 25:
                return B(obj, obj2);
            case 26:
                return C(obj, obj2);
            case 27:
                return D(obj, obj2);
            case 28:
                return F(obj, obj2);
            default:
                m4.dm dmVar2 = (m4.dm) this.CG;
                p69.b bVar19 = (p69.b) this.CH;
                i02.bp bpVar3 = (i02.bp) this.CJ;
                h9.c6 c6Var2 = (h9.c6) this.CK;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                String str8 = ((i03.b2) obj).B;
                if (zBooleanValue2 && !((Boolean) bVar19.invoke()).booleanValue()) {
                    z = true;
                }
                i02.bj.J(str8, dmVar2, z, bpVar3.B(), new d77.bj(c6Var2, (byte) 11));
                return p51.b2.B;
        }
    }

    public /* synthetic */ jf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }

    public /* synthetic */ jf(Object obj, p51.d dVar, Object obj2, p69.g gVar, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = dVar;
        this.CK = obj2;
        this.CJ = gVar;
    }
}
