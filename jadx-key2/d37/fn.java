package d37;

import android.content.Context;
import android.content.Intent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.anthropic.claude.app.ClaudeAppOverlay;
import d54.bp5;
import d54.s8;
import d55.m9;
import d71.lw;
import d71.n3;
import d71.n6;
import d71.nv;
import d71.q6;
import d71.q7;
import d71.qp;
import d71.qz;
import d71.r2;
import d71.r5;
import d72.p2;
import d72.s3;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fn implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ fn(p69.g gVar, String str, d70.x xVar) {
        this.CF = (byte) 11;
        this.CH = gVar;
        this.CG = str;
        this.CJ = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v106, types: [i9.d] */
    /* JADX WARN: Type inference failed for: r0v13, types: [h9.bf, h9.m] */
    /* JADX WARN: Type inference failed for: r0v45, types: [p70.m] */
    /* JADX WARN: Type inference failed for: r10v0, types: [p58.f] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r1v18, types: [d54.fc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21, types: [p70.m] */
    /* JADX WARN: Type inference failed for: r1v82, types: [p69.j] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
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
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        gr grVar;
        boolean zBooleanValue;
        d27.z zVar;
        float fT;
        j6.w wVarC;
        h9.m mVar;
        g98.d dVarBJ;
        d72.g7 g7Var;
        byte b = this.CF;
        byte b44 = 4;
        byte b56 = 3;
        j6.w wVar = j6.s.CF;
        ?? r10 = 0;
        strS = null;
        j93.v vVarCN = null;
        j6.w wVarTS = null;
        String strS = null;
        r10 = 0;
        byte b78 = 0;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CJ;
        Object obj4 = this.CH;
        Object obj5 = this.CG;
        switch (b) {
            case 0:
                gt gtVar = (gt) obj5;
                p69.g gVar = (p69.g) obj4;
                m4.dt dtVar = (m4.dt) obj3;
                String str = (String) obj;
                String str2 = (String) obj2;
                if (str.equals("notify")) {
                    i35.f fVar = gtVar.B;
                    boolean zBooleanValue2 = ((Boolean) gtVar.C.invoke()).booleanValue();
                    gr grVar2 = gr.CG;
                    if (zBooleanValue2) {
                        grVar = gr.CF;
                    } else {
                        grVar = (!((Boolean) gtVar.D.invoke()).booleanValue() || fVar.D() || !fVar.F() || fVar.G()) ? gr.CH : grVar2;
                    }
                    if (grVar != grVar2 || !str2.equals("{\"ask\":true}")) {
                        String lowerCase = grVar.name().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        gVar.invoke(lowerCase);
                    } else if (dtVar.C()) {
                        gtVar.B.H();
                    }
                } else if (str.equals("notify-settings") && dtVar.C()) {
                    gtVar.B.B();
                }
                return b2Var;
            case 1:
                com.anthropic.claude.app.onboarding.f fVar2 = (com.anthropic.claude.app.onboarding.f) obj5;
                p69.b bVar = (p69.b) obj4;
                j6.w wVar2 = (j6.w) obj3;
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    h9.bf bfVar = (h9.bf) mVar2;
                    com.anthropic.claude.app.onboarding.n.D(wVar2, ((Boolean) fVar2.M6.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, bfVar.N(fVar2) | bfVar.L(bVar), new d50.bq(fVar2, bVar, b44)), bfVar, 0);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 2:
                ?? r2 = (d54.fc) obj5;
                ClaudeAppOverlay.ShellPlacedViewer shellPlacedViewer = (ClaudeAppOverlay.ShellPlacedViewer) obj4;
                d54.l1 l1Var = (d54.l1) obj3;
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    ?? r6 = (h9.bf) mVar3;
                    r2.K(shellPlacedViewer, l1Var, (p69.b) ((p70.m) g51.r.C(r6, r6.L(r2), new d51.cr(0, r2, null, "", "ae66705b1f36", 0, (byte) 16))), null, r6, 0, 8);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 3:
                ((Integer) obj2).getClass();
                h9.bf bfVar2 = (h9.bf) ((h9.m) obj);
                bfVar2.CD(-503613186);
                boolean zF = s8.F((ClaudeAppOverlay.ShellPlacedViewer) obj5, (l04.cp) h9.j.V((p93.cz) obj4, bfVar2, 0, 3).getValue(), (k59.hk) obj3);
                bfVar2.Z(false);
                return Boolean.valueOf(zF);
            case 4:
                String str3 = (String) obj5;
                j6.w wVar3 = (j6.w) obj4;
                p69.b bVar2 = (p69.b) obj3;
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    g86.cb.B(g98.d.F.C, str3, wVar3, false, false, g86.b5.H, g86.bn.CH, null, null, null, null, null, false, null, bVar2, mVar4, 1769472, 0, 16280);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            case 5:
                k58.bb bbVar = (k58.bb) obj5;
                d63.c cVar = (d63.c) obj4;
                ClaudeAppOverlay.SharedChatFullScreen sharedChatFullScreen = (ClaudeAppOverlay.SharedChatFullScreen) obj3;
                d73.n nVar = (d73.n) obj;
                String str4 = (String) obj2;
                if (((Boolean) bbVar.J.invoke()).booleanValue()) {
                    e58.bp bpVar = bbVar.L;
                    String str5 = sharedChatFullScreen.B;
                    cVar.B.C6(new d63.b(null, str4, nVar));
                    bpVar.invoke(new l04.dj(new ClaudeAppOverlay.ArtifactLinkViewer(new d66.d(str5, nVar.B)), null, false, null, 14));
                }
                return b2Var;
            case 6:
                m9 m9Var = (m9) obj5;
                List list = (List) obj4;
                ((Integer) obj2).getClass();
                h9.bf bfVar3 = (h9.bf) ((h9.m) obj);
                bfVar3.CD(908407762);
                h03.bg bgVar = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140bb7, bfVar3), g98.d.F.CF, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar3, bfVar3.L(m9Var) | bfVar3.N(list), new d55.kn(m9Var, list, b44)), 4194300);
                if (l60.f.V((h50.h) obj3) != null) {
                    f09.s sVar = m9Var.B.B;
                    if (list == null) {
                        zBooleanValue = ((Boolean) sVar.LD.getValue()).booleanValue();
                    } else if (list.isEmpty()) {
                        zBooleanValue = false;
                    } else {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                e81.b9 b9Var = (e81.b9) ((p51.k) it.next()).CF;
                                if (b9Var instanceof e81.b7) {
                                    sVar.getClass();
                                } else if (sVar.KR.S(b9Var)) {
                                }
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                        }
                    }
                    if (zBooleanValue) {
                        r10 = bgVar;
                    }
                }
                List listV = p52.v.V(r10);
                bfVar3.Z(false);
                return listV;
            case 7:
                Context context = (Context) obj5;
                h9.c6 c6Var = (h9.c6) obj4;
                h9.c6 c6Var2 = (h9.c6) obj3;
                Intent intent = (Intent) obj2;
                if (((Integer) obj).intValue() == -1) {
                    try {
                        strS = n52.j.C(context).S(intent);
                        break;
                    } catch (Exception unused) {
                    }
                }
                if (strS != null) {
                    ((p69.g) c6Var.getValue()).invoke(strS);
                } else {
                    ((p69.b) c6Var2.getValue()).invoke();
                }
                return b2Var;
            case 8:
                d64.d2 d2Var = (d64.d2) obj5;
                p69.b bVar3 = (p69.b) obj4;
                p69.b bVar4 = (p69.b) obj3;
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    d64.cw cwVar = (d64.cw) d2Var;
                    d27.d dVar = cwVar.B;
                    boolean zQ = d27.n.Q(dVar);
                    d27.z zVar2 = d27.z.CH;
                    d27.z zVar3 = d27.z.CF;
                    d27.z zVar4 = d27.z.CG;
                    if (zQ) {
                        zVar = zVar4;
                    } else {
                        zVar = d27.n.J(dVar) ? zVar3 : zVar2;
                    }
                    boolean zB = zVar.B();
                    d27.d dVar2 = cwVar.B;
                    if (d27.n.Q(dVar2)) {
                        zVar2 = zVar4;
                    } else if (d27.n.J(dVar2)) {
                        zVar2 = zVar3;
                    }
                    f04.f0.G(zB, zVar2.D(), bVar3, null, 0, null, i9.k.G(-1425446337, new d43.l(bVar4, b56), mVar5), mVar5, 1572864, 56);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 9:
                d68.hb hbVar = (d68.hb) obj5;
                d71.q qVar = (d71.q) obj4;
                p69.b bVar5 = (p69.b) obj3;
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    d68.g2.F(hbVar, qVar, bVar5, e4.dn.F(wVar, 1.0f), mVar6, 3072);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 10:
                j6.w wVar4 = (j6.w) obj5;
                d68.hb hbVar2 = (d68.hb) obj4;
                d71.q qVar2 = (d71.q) obj3;
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar7, wVar4.TS(d68.kz.M), e4.z.D(j6.c.CF, false));
                    d68.g2.F(hbVar2, qVar2, (p69.b) ((p70.m) g51.r.C(mVar7, false, new d62.v(0, hbVar2, null, "", "91f8649399bb", 0, (byte) 18))), e4.dn.F(wVar, 1.0f), mVar7, 3078);
                    ((h9.bf) mVar7).Z(true);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var;
            case 11:
                d70.x xVar = (d70.x) obj3;
                c72.c2 c2Var = (c72.c2) obj;
                Long l = (Long) obj2;
                if (((Boolean) ((p69.g) obj4).invoke(new k32.c2((String) obj5))).booleanValue()) {
                    xVar.BW(c72.h.ARTIFACT_CARD_LOOP_START, c72.bn.PLAIN_PAGE, c2Var, l);
                }
                return b2Var;
            case 12:
                q7 q7Var = (q7) obj5;
                String str6 = (String) obj4;
                h9.c6 c6Var3 = (h9.c6) obj3;
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    g86.cb.B(q7Var.B ? g98.d.F.HV : g98.d.F.Q7, str6, k1.d.N(e4.q.B6(e4.b3.B.B(wVar, j6.c.CH), 11.0f), (p69.g) g51.r.C(mVar8, false, new b61.b(c6Var3, (byte) 15))), false, false, g86.b2.H, g86.bm.CH, null, null, null, null, null, true, null, q7Var.C, mVar8, 1769472, 384, 12184);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 13:
                c79.cw cwVar2 = (c79.cw) obj5;
                String str7 = (String) obj4;
                String str8 = (String) obj3;
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    d71.hb.H(cwVar2.C, str7, str8, mVar9, 0);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            case 14:
                d69.db dbVar = (d69.db) obj5;
                d68.fc fcVar = (d68.fc) obj4;
                d71.q qVar3 = (d71.q) obj3;
                h9.m mVar10 = (h9.m) obj;
                if (g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    d71.hb.C(dbVar, fcVar.C, qVar3.B, qVar3.F, mVar10, 0);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d69.fq fqVar = (d69.fq) obj5;
                d71.q qVar4 = (d71.q) obj4;
                nv nvVar = (nv) obj3;
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    d69.g1 g1Var = qVar4.B;
                    d69.f0 f0Var = qVar4.F;
                    d69.c7 c7Var = qVar4.G;
                    g16.b0 b0Var = d71.jb.B;
                    com.anthropic.claude.artifact.frame.ui.p.D(fqVar, g1Var, f0Var, c7Var.B() instanceof d69.c3, qVar4.V != null, qVar4.C.contains(d68.bg.CommentDraftReveal), nvVar, mVar11, 0, 0);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                d69.g1 g1Var2 = (d69.g1) obj5;
                d71.q qVar5 = (d71.q) obj4;
                i9.d dVar3 = (i9.d) obj3;
                h9.m mVar12 = (h9.m) obj;
                if (g51.d.J9(mVar12, ((Integer) obj2).intValue())) {
                    h9.bf bfVar4 = (h9.bf) mVar12;
                    q6.D((p69.g) g51.r.C(bfVar4, bfVar4.L(g1Var2) | bfVar4.N(qVar5), new d71.h5(g1Var2, qVar5)), (p69.j) g51.r.C(bfVar4, bfVar4.L(g1Var2) | bfVar4.N(qVar5), new bp5(g1Var2, qVar5, (p58.f) r10, (byte) (1 == true ? 1 : 0))), dVar3, bfVar4, 0);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(!d71.jb.H((d69.c7) obj5, (d69.bp) obj4) && ((Boolean) ((d68.cg) obj3).invoke((d69.b0) obj, (d68.f2) obj2)).booleanValue());
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                n6 n6Var = (n6) obj5;
                p69.j jVar = (p69.j) obj4;
                p69.j jVar2 = (p69.j) obj3;
                h9.m mVar13 = (h9.m) obj;
                if (g51.d.J9(mVar13, ((Integer) obj2).intValue())) {
                    h14.g1 g1Var3 = h14.g1.B;
                    float fT2 = h14.g1.T(mVar13, 6);
                    if (jVar2 != null) {
                        h9.bf bfVar5 = (h9.bf) mVar13;
                        bfVar5.CD(-2138017753);
                        int i = d71.fd.B;
                        fT = (((h14.g1.T(bfVar5, 6) * 7.0f) + 0.0f) / 4.0f) + 0.0f + h14.g1.V + 0.0f;
                        bfVar5.Z(false);
                    } else {
                        h9.bf bfVar6 = (h9.bf) mVar13;
                        bfVar6.CD(-2138015635);
                        bfVar6.Z(false);
                        fT = 0.0f;
                    }
                    n6Var.B(jVar, new o6.h(fT2 + fT + 0.0f), mVar13, 0);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                r5 r5Var = (r5) obj5;
                p69.k kVar = (p69.k) obj4;
                p69.b bVar6 = (p69.b) obj3;
                h9.m mVar14 = (h9.m) obj;
                if (g51.d.J9(mVar14, ((Integer) obj2).intValue())) {
                    d71.m9.K(r5Var, "close", i9.k.G(-1493024833, new lw((byte) 0, bVar6, kVar), mVar14), mVar14, 432);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p69.k kVar2 = (p69.k) obj5;
                r5 r5Var2 = (r5) obj4;
                h14.fw fwVar = (h14.fw) obj3;
                h9.m mVar15 = (h9.m) obj;
                if (g51.d.J9(mVar15, ((Integer) obj2).intValue())) {
                    j6.w wVarF = e4.dn.F(wVar, 1.0f);
                    h9.bf bfVar7 = (h9.bf) mVar15;
                    if (r5Var2 == null) {
                        bfVar7.CD(-1666805100);
                    } else {
                        bfVar7.CD(-607957235);
                        j6.w wVarR = m1.x.R(wVar, (p69.g) g51.r.C(bfVar7, bfVar7.L(r5Var2) | bfVar7.N("below the page"), new qz(r5Var2, (byte) 0)));
                        if (r5Var2.F()) {
                            bfVar7.CD(-33291930);
                            boolean zL = bfVar7.L(r5Var2) | bfVar7.N("below the page");
                            Object objBV = bfVar7.BV();
                            if (zL || objBV == h9.l.B) {
                                objBV = new r2(r5Var2, (byte) 2);
                                bfVar7.CQ(objBV);
                            }
                            wVarC = l8.bd.C(wVar, "below the page", (PointerInputEventHandler) objBV);
                            bfVar7.Z(false);
                        } else {
                            bfVar7.CD(-33288382);
                            bfVar7.Z(false);
                            wVarC = wVar;
                        }
                        wVarTS = wVarR.TS(wVarC);
                    }
                    bfVar7.Z(false);
                    if (wVarTS != null) {
                        wVar = wVarTS;
                    }
                    kVar2.invoke(h14.dx.B(wVarF.TS(wVar), fwVar.C), mVar15, 0);
                } else {
                    ((h9.bf) mVar15).C4();
                }
                return b2Var;
            case 21:
                m3.cf cfVar = (m3.cf) obj5;
                d69.b2 b2Var2 = (d69.b2) obj4;
                p69.b bVar7 = (p69.b) obj3;
                h9.m mVar16 = (h9.m) obj;
                if (g51.d.J9(mVar16, ((Integer) obj2).intValue())) {
                    d69.b2 b2Var3 = (d69.b2) cfVar.B;
                    if (b2Var3 == null) {
                        b2Var3 = d71.g1.B;
                    }
                    h9.bf bfVar8 = (h9.bf) mVar16;
                    d71.g1.Q(b2Var3, (p69.b) g51.r.C(bfVar8, bfVar8.N(b2Var2) | bfVar8.L(bVar7), new d71.kj(b2Var2, bVar7, (byte) 14)), bfVar8, 0);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                d69.cr crVar = (d69.cr) obj5;
                n6 n6Var2 = (n6) obj4;
                ?? r7 = (p69.j) obj3;
                h9.m mVar17 = (h9.m) obj;
                if (g51.d.J9(mVar17, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar17, wVar, e4.dc.B(new e4.m(6.0f, true, new f62.bs((byte) 9)), j6.c.JZ, mVar17, 54));
                    boolean zH = p70.q.H(n6Var2.D.F.B(d69.n.CM), Boolean.TRUE);
                    h9.bf bfVar9 = (h9.bf) mVar17;
                    p69.b bVar8 = (p69.b) g51.r.C(mVar17, bfVar9.N(n6Var2), new n3(n6Var2, b78));
                    if (1.0f <= 0.0d) {
                        e5.b.B("invalid weight; must be greater than zero");
                    }
                    d71.fs.B(crVar, zH, bVar8, qp.J(new e4.cj(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), mVar17, 0), mVar17, 0);
                    if (r7 == null) {
                        bfVar9.CD(2118818384);
                    } else {
                        bfVar9.CD(2118818385);
                        if (1.0f <= 0.0d) {
                            e5.b.B("invalid weight; must be greater than zero");
                        }
                        g51.h.B(mVar17, new e4.cj(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), e4.z.D(j6.c.CF, false));
                        r7.invoke(mVar17, 0);
                        bfVar9.Z(true);
                    }
                    bfVar9.Z(false);
                    bfVar9.Z(true);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                String str9 = (String) obj5;
                d23.h hVar = (d23.h) obj4;
                n4.bh bhVar = (n4.bh) obj3;
                h9.m mVar18 = (h9.m) obj;
                if (g51.d.J9(mVar18, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar18, p2.CF, e4.b5.B(new e4.m(2.0f, true, new f62.bs((byte) 9)), j6.c.K1, mVar18, 6));
                    if (str9 != null) {
                        h9.bf bfVar10 = (h9.bf) mVar18;
                        bfVar10.CD(1640028968);
                        mVar = mVar18;
                        d72.lw.L(0, 0, 6, mVar, null, str9);
                        bfVar10.Z(false);
                    } else {
                        mVar = mVar18;
                        h9.bf bfVar11 = (h9.bf) mVar;
                        bfVar11.CD(-698695127);
                        bfVar11.Z(false);
                    }
                    d23.b3 b3Var = hVar.G;
                    h9.bf bfVar12 = (h9.bf) mVar;
                    if (b3Var == null) {
                        bfVar12.CD(-698662361);
                    } else {
                        bfVar12.CD(-698662360);
                        h0.kt.D(k67.f0.S(b3Var.B, b3Var.C, bhVar), null, d72.lw.B2(mVar), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d72.lw.B3(mVar), mVar, 0, 0, 262138);
                    }
                    bfVar12.Z(false);
                    ((h9.bf) mVar).Z(true);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return b2Var;
            case 24:
                s3 s3Var = (s3) obj5;
                k56.c1 c1Var = (k56.c1) obj4;
                d72.gd gdVar = (d72.gd) obj3;
                h9.m mVar19 = (h9.m) obj;
                if (g51.d.J9(mVar19, ((Integer) obj2).intValue())) {
                    d72.bf.Q(s3Var, c1Var, null, i9.k.G(-1993509421, new b63.g(gdVar, (byte) 20), mVar19), mVar19, 3136, 4);
                } else {
                    ((h9.bf) mVar19).C4();
                }
                return b2Var;
            case 25:
                d72.gb gbVar = (d72.gb) obj5;
                d72.gd gdVar2 = (d72.gd) obj4;
                j6.w wVar5 = (j6.w) obj3;
                h9.m mVar20 = (h9.m) obj;
                if (g51.d.J9(mVar20, ((Integer) obj2).intValue())) {
                    d72.g8 g8Var = gbVar instanceof d72.g8 ? (d72.g8) gbVar : null;
                    if (gbVar == null) {
                        o80.k.X();
                        return null;
                    }
                    if (gbVar instanceof d72.g8) {
                        d72.g8 g8Var2 = (d72.g8) gbVar;
                        d72.g7 g7Var2 = g8Var2.K7;
                        if (g7Var2 == null || (dVarBJ = g7Var2.JZ) == null) {
                            dVarBJ = d2.fn.X(g8Var2.JX) != 0 ? g98.d.F.H9 : g98.d.F.B3;
                        }
                    } else {
                        d73.b1 b1Var = ((d72.g9) gbVar).K1;
                        dVarBJ = d75.j.BJ(d75.j.BC(b1Var), b1Var);
                    }
                    j93.t tVar = (g8Var == null || (g7Var = g8Var.K7) == null) ? null : g7Var.K0;
                    if (tVar == null) {
                        h9.bf bfVar13 = (h9.bf) mVar20;
                        bfVar13.CD(1331079650);
                        bfVar13.Z(false);
                    } else {
                        h9.bf bfVar14 = (h9.bf) mVar20;
                        bfVar14.CD(1331079651);
                        j93.b3 b3Var2 = j93.b4.B;
                        vVarCN = j78.cf.CN(j93.b4.B(bfVar14), tVar);
                        bfVar14.Z(false);
                    }
                    d72.bf.M(gdVar2, dVarBJ, vVarCN, wVar5, mVar20, 0, 0);
                } else {
                    ((h9.bf) mVar20).C4();
                }
                return b2Var;
            case 26:
                ?? r11 = (i9.d) obj5;
                p69.b bVar9 = (p69.b) obj4;
                h14.g6 g6Var = (h14.g6) obj3;
                h9.m mVar21 = (h9.m) obj;
                if (g51.d.J9(mVar21, ((Integer) obj2).intValue())) {
                    h9.bf bfVar15 = (h9.bf) mVar21;
                    r11.invoke(bVar9, (p70.m) g51.r.C(bfVar15, bfVar15.N(g6Var), new d72.kn(0, g6Var, null, "", "18c303a0960c", 0, (byte) 26)), bfVar15, 384);
                } else {
                    ((h9.bf) mVar21).C4();
                }
                return b2Var;
            case 27:
                i9.d dVar4 = (i9.d) obj5;
                p69.b bVar10 = (p69.b) obj4;
                p69.b bVar11 = (p69.b) obj3;
                h9.m mVar22 = (h9.m) obj;
                if (g51.d.J9(mVar22, ((Integer) obj2).intValue())) {
                    dVar4.invoke(bVar10, bVar11, mVar22, 384);
                } else {
                    ((h9.bf) mVar22).C4();
                }
                return b2Var;
            default:
                i9.d dVar5 = (i9.d) obj5;
                e4.cz czVar = (e4.cz) obj4;
                p69.b bVar12 = (p69.b) obj3;
                h9.m mVar23 = (h9.m) obj;
                if (g51.d.J9(mVar23, ((Integer) obj2).intValue())) {
                    dVar5.invoke(e4.q.X(e4.q.S(e4.q.B5(e4.dn.F(wVar, 1.0f), czVar), czVar)), bVar12, mVar23, 0);
                } else {
                    ((h9.bf) mVar23).C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ fn(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }
}
