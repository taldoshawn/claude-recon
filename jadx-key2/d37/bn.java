package d37;

import c70.s9;
import c70.vh;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.chat.bottomsheet.ChatScreenArtifactSheetDestination;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination;
import com.anthropic.claude.settings.navigation.SettingsPageHint;
import d54.b27;
import d54.b41;
import d54.bd9;
import d54.ss;
import d54.xw;
import d54.z0;
import d55.ls;
import d55.lt;
import d71.ql;
import d72.pf;
import d98.b22;
import d98.b23;
import d98.b45;
import d98.b79;
import d98.b81;
import d98.bb2;
import d98.bg6;
import d98.mm;
import d98.zv;
import e32.pp;
import e32.q9;
import e32.qw;
import e32.rd;
import e89.r2;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bn implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ bn(p69.b bVar, p69.g gVar, e36.dt dtVar) {
        this.CF = (byte) 12;
        this.CH = bVar;
        this.CG = gVar;
        this.CJ = dtVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r4v0, types: [p58.f] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v35 */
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
        h70.b2 b2VarV9;
        q41.bf bfVarT;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        h9.bs bsVar = h9.l.B;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CJ;
        Object obj4 = this.CH;
        Object obj5 = this.CG;
        boolean z = false;
        ?? BX = 0;
        Object objF = null;
        BX = 0;
        ?? r6 = 0;
        r6 = 0;
        byte b44 = 2;
        int i = 0;
        String upperCase = null;
        byte b56 = 1;
        byte b78 = 3;
        switch (b) {
            case 0:
                c6 c6Var = (c6) obj5;
                p69.b bVar = (p69.b) obj4;
                j6.w wVar = (j6.w) obj3;
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    n nVar = (n) g17.b.C(n.class, bfVar);
                    d44.g2 g2Var = (d44.g2) g17.b.C(d44.g2.class, bfVar);
                    j07.c5 c5Var = (j07.c5) g17.b.C(j07.c5.class, bfVar);
                    boolean zL = bfVar.L(g2Var);
                    Object objBV = bfVar.BV();
                    if (zL || objBV == bsVar) {
                        j4.l lVarB = j4.k.B();
                        p69.g gVarG = lVarB != null ? lVarB.G() : null;
                        j4.l lVarC = j4.k.C(lVarB);
                        try {
                            g2Var.T();
                            c5Var.getClass();
                            i36.z.B.L("nav_shell", String.valueOf(true));
                            g59.b1 b1Var = g59.b1.B;
                            g59.b1.B("new", "navigation_drawn");
                            j4.k.F(lVarB, lVarC, gVarG);
                            bfVar.CQ(b2Var);
                        } catch (Throwable th) {
                            j4.k.F(lVarB, lVarC, gVarG);
                            throw th;
                        }
                    }
                    g16.b2 b2VarB = g17.b.B(bfVar);
                    k54.bc_ bc_Var = (k54.bc_) bfVar.Q(k54.bd.B);
                    p69.b bVar2 = (p69.b) bfVar.Q(g74.p.C);
                    boolean zL2 = bfVar.L(b2VarB) | bfVar.L(bc_Var) | bfVar.L(g2Var) | bfVar.L(bVar2);
                    Object objBV2 = bfVar.BV();
                    byte b88 = 2;
                    Object obj6 = objBV2;
                    if (zL2 || objBV2 == bsVar) {
                        c68.h hVar = new c68.h(b2VarB, (byte) 7);
                        b70.b6 b6Var = new b70.b6(2, g2Var, BX, "", "dd9cf357366f", false ? 1 : 0, b88);
                        bp bpVar = new bp((Object) g2Var, (Object) bVar2, (byte) (false ? 1 : 0));
                        Set set = dh.B;
                        d2.c3 c3Var = new d2.c3((Object) bc_Var, (Object) bpVar, (Object) b6Var, (Object) hVar, (byte) 4);
                        bfVar.CQ(c3Var);
                        obj6 = c3Var;
                    }
                    dh.C((g90.fk) g17.b.C(g90.fk.class, bfVar), (p69.g) obj6, dh.H(bfVar), dh.J(bfVar), i9.k.G(660614516, new d2.bt(c6Var, nVar, bVar, wVar, b88), bfVar), bfVar, 24576);
                } else {
                    bfVar.C4();
                }
                return b2Var;
            case 1:
                i9.d dVar = (i9.d) obj5;
                h9.c6 c6Var2 = (h9.c6) obj4;
                g90.fk fkVar = (g90.fk) obj3;
                h9.m mVar2 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar2 = (h9.bf) mVar2;
                if (bfVar2.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    dVar.invoke(bfVar2, 0);
                    j1 j1Var = (j1) c6Var2.getValue();
                    if (j1Var == null) {
                        bfVar2.CD(-1729107642);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(-1729107641);
                        String str = j1Var.B;
                        boolean zL3 = bfVar2.L(c6Var2);
                        Object objBV3 = bfVar2.BV();
                        if (zL3 || objBV3 == bsVar) {
                            objBV3 = new r(c6Var2, b78);
                            bfVar2.CQ(objBV3);
                        }
                        p69.b bVar3 = (p69.b) objBV3;
                        if (j1Var.C) {
                            fkVar = null;
                        }
                        g90.fg.D(str, bVar3, null, fkVar, null, null, null, null, false, bfVar2, 0, 1012);
                        bfVar2.Z(false);
                    }
                } else {
                    bfVar2.C4();
                }
                return b2Var;
            case 2:
                h78.g gVar = (h78.g) obj5;
                d45.bh bhVar = (d45.bh) obj4;
                j6.w wVar2 = (j6.w) obj3;
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    h78.t.B(gVar, bhVar.PC(), wVar2, mVar3, 0);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 3:
                d48.x xVar = (d48.x) obj5;
                g66.bg bgVar = (g66.bg) obj4;
                i9.d dVar2 = (i9.d) obj3;
                h9.m mVar4 = (h9.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                h9.bf bfVar3 = (h9.bf) mVar4;
                if (bfVar3.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    xVar.G(bfVar3, 0);
                    if (bgVar.M()) {
                        bfVar3.CD(1532755547);
                    } else {
                        bfVar3.CD(-227651867);
                        com.anthropic.claude.app.main.loggedin.m.K(dVar2, bfVar3, 0);
                    }
                    bfVar3.Z(false);
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            case 4:
                bd9 bd9Var = (bd9) obj5;
                b27 b27Var = (b27) obj4;
                p69.j jVar = (p69.j) obj3;
                h9.m mVar5 = (h9.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                h9.bf bfVar4 = (h9.bf) mVar5;
                if (bfVar4.C1((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    bd9Var.D.invoke(i9.k.G(1315009984, new bp((Object) b27Var, (Object) jVar, (byte) 14), bfVar4), bfVar4, 6);
                } else {
                    bfVar4.C4();
                }
                return b2Var;
            case 5:
                k51.fx fxVar = (k51.fx) obj5;
                h0.df dfVar = (h0.df) obj4;
                p69.j jVar2 = (p69.j) obj3;
                h9.m mVar6 = (h9.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                h9.bf bfVar5 = (h9.bf) mVar6;
                if (bfVar5.C1((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    boolean zL4 = bfVar5.L(dfVar);
                    Object objBV4 = bfVar5.BV();
                    if (zL4 || objBV4 == bsVar) {
                        objBV4 = new d50.bk(dfVar, b78);
                        bfVar5.CQ(objBV4);
                    }
                    d54.jw.W(fxVar, (p69.b) objBV4, jVar2, bfVar5, 6);
                } else {
                    bfVar5.C4();
                }
                return b2Var;
            case 6:
                h9.c6 c6Var3 = (h9.c6) obj4;
                e4.ds dsVar = (e4.ds) obj3;
                o6.d dVar3 = (o6.d) obj;
                h9.dq dqVar = (h9.dq) obj2;
                if (xw.B8((h9.c6) obj5) && ((Boolean) dqVar.getValue()).booleanValue()) {
                    BX = dVar3.BX(80.0f) + (c6Var3.getValue() == o6.r.CF ? dsVar.F(dVar3, (o6.r) c6Var3.getValue()) : dsVar.C(dVar3, (o6.r) c6Var3.getValue()));
                }
                return Integer.valueOf((int) BX);
            case 7:
                d54.c7 c7Var = (d54.c7) obj5;
                d54.c7 c7Var2 = (d54.c7) obj4;
                p69.j jVar3 = (p69.j) obj3;
                h9.m mVar7 = (h9.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                h9.bf bfVar6 = (h9.bf) mVar7;
                if (bfVar6.C1((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    d54.b7.B1(c7Var, true, c7Var2.B, jVar3, bfVar6, 48, 0);
                } else {
                    bfVar6.C4();
                }
                return b2Var;
            case 8:
                l04.b6 b6Var2 = (l04.b6) obj5;
                i33.bl blVar = (i33.bl) obj4;
                g29.d dVar4 = (g29.d) obj3;
                h9.m mVar8 = (h9.m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                h9.bf bfVar7 = (h9.bf) mVar8;
                if (bfVar7.C1((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    h9.c6 c6VarV = h9.j.V(b6Var2.D, bfVar7, 0, 3);
                    boolean zL5 = bfVar7.L(c6VarV);
                    Object objBV5 = bfVar7.BV();
                    Object obj7 = objBV5;
                    if (zL5 || objBV5 == bsVar) {
                        h9.b3 b3VarC = h9.dl.C(new d54.cd(c6VarV, (byte) 8));
                        bfVar7.CQ(b3VarC);
                        obj7 = b3VarC;
                    }
                    h9.dq dqVar2 = (h9.dq) obj7;
                    boolean zL6 = bfVar7.L(dqVar2) | bfVar7.N(b6Var2);
                    Object objBV6 = bfVar7.BV();
                    Object obj8 = objBV6;
                    if (zL6 || objBV6 == bsVar) {
                        b41 b41Var = new b41(dqVar2, b6Var2);
                        bfVar7.CQ(b41Var);
                        obj8 = b41Var;
                    }
                    p69.b bVar4 = (p69.b) obj8;
                    boolean zN = bfVar7.N(b6Var2);
                    Object objBV7 = bfVar7.BV();
                    Object obj9 = objBV7;
                    if (zN || objBV7 == bsVar) {
                        z0 z0Var = new z0(b6Var2, b44);
                        bfVar7.CQ(z0Var);
                        obj9 = z0Var;
                    }
                    p69.g gVar2 = (p69.g) obj9;
                    boolean zN2 = bfVar7.N(b6Var2);
                    Object objBV8 = bfVar7.BV();
                    Object obj10 = objBV8;
                    if (zN2 || objBV8 == bsVar) {
                        z0 z0Var2 = new z0(b6Var2, b78);
                        bfVar7.CQ(z0Var2);
                        obj10 = z0Var2;
                    }
                    Set set2 = i33.bl.BF;
                    com.anthropic.claude.app.b6.B(b6Var2, bVar4, gVar2, (p69.g) obj10, blVar, dVar4, bfVar7, 294912);
                } else {
                    bfVar7.C4();
                }
                return b2Var;
            case 9:
                return l60.d.BJ((SettingsPageHint) obj, (String) obj2, (j20.s) obj5, new ls((p51.p) obj4, false ? (byte) 1 : (byte) 0), new lt((p51.p) obj3, false ? (byte) 1 : (byte) 0));
            case 10:
                d77.d dVar5 = (d77.d) obj5;
                g16.b2 b2Var2 = (g16.b2) obj4;
                String str2 = (String) obj3;
                d73.n nVar2 = (d73.n) obj;
                p69.b bVar5 = (p69.b) obj2;
                String strC = nVar2.C();
                if (strC != null) {
                    upperCase = strC.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                }
                if (dVar5 == null || !nVar2.K() || upperCase == null) {
                    return null;
                }
                d43.k kVar = new d43.k(b2Var2, b78);
                return new g95.b(new d77.bd(bVar5, str2, dVar5, kVar, d77.fg.B(new d77.m.c(nVar2.D())), (byte) 2), new ql(bVar5, dVar5, kVar), (d75.c) null, new d52.b6(upperCase, (byte) 16), 20);
            case 11:
                e36.cc ccVar = (e36.cc) obj5;
                e36.cc ccVar2 = (e36.cc) obj4;
                mm mmVar = (mm) obj3;
                h9.m mVar9 = (h9.m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                h9.bf bfVar8 = (h9.bf) mVar9;
                if (bfVar8.C1((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    e36.cl.C(ccVar, null, bfVar8, 0);
                    if (ccVar == ccVar2) {
                        bfVar8.CD(-196461776);
                        d98.cz.B(mmVar.BG5, bfVar8, 0);
                    } else {
                        bfVar8.CD(-1795312201);
                    }
                    bfVar8.Z(false);
                } else {
                    bfVar8.C4();
                }
                return b2Var;
            case 12:
                p69.b bVar6 = (p69.b) obj4;
                p69.g gVar3 = (p69.g) obj5;
                e36.dt dtVar = (e36.dt) obj3;
                h9.m mVar10 = (h9.m) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                h9.bf bfVar9 = (h9.bf) mVar10;
                if (bfVar9.C1((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    ((k73.gh) ((i63.dv) g17.b.C(i63.dv.class, bfVar9))).B(bVar6, i9.k.G(1790872699, new d47.d6(gVar3, dtVar, (byte) 29), bfVar9), bfVar9, 48);
                } else {
                    bfVar9.C4();
                }
                return b2Var;
            case 13:
                mm mmVar2 = (mm) obj5;
                e32.k0 k0Var = (e32.k0) obj4;
                d98.d9 d9Var = (d98.d9) obj3;
                com.anthropic.claude.chat.dialogs.b bVar7 = (com.anthropic.claude.chat.dialogs.b) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                if (bVar7 == com.anthropic.claude.chat.dialogs.b.CK && zBooleanValue) {
                    mmVar2.B36(new c70.w((byte) 7, z));
                }
                if (bVar7 == com.anthropic.claude.chat.dialogs.b.CJ && k0Var.V9() != null && ((b2VarV9 = k0Var.V9()) == null || !b2VarV9.B40())) {
                    if (zBooleanValue) {
                        h70.b2 b2VarV10 = k0Var.V9();
                        if (b2VarV10 != null) {
                            if (!b2VarV10.K4) {
                                b2VarV10 = null;
                            }
                            if (b2VarV10 != null) {
                                r6 = b2VarV10.K3;
                            }
                        }
                        if (r6 != 0) {
                            e56.p pVar = mmVar2.QD;
                            p90.cx cxVar = pVar.LN;
                            if (cxVar != null) {
                                cxVar.J(null);
                            }
                            pVar.LN = p90.b9.BF(pVar.K0, null, 0, new c0(pVar, r6, (byte) 25), 3);
                        }
                    }
                    k0Var.CM.S(k0Var.VJ());
                    if (!zBooleanValue) {
                        d9Var.B2.invoke(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140c16));
                    }
                }
                return b2Var;
            case 14:
                mm mmVar3 = (mm) obj5;
                f04.dr drVar = (f04.dr) obj4;
                d98.gm gmVar = (d98.gm) obj3;
                h9.m mVar11 = (h9.m) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                h9.bf bfVar10 = (h9.bf) mVar11;
                if (bfVar10.C1((iIntValue10 & 3) != 2, iIntValue10 & 1)) {
                    boolean zL7 = bfVar10.L(mmVar3);
                    Object objBV9 = bfVar10.BV();
                    Object obj11 = objBV9;
                    if (zL7 || objBV9 == bsVar) {
                        b22 b22Var = new b22(mmVar3, r6, b78);
                        bfVar10.CQ(b22Var);
                        obj11 = b22Var;
                    }
                    l01.m.C(l56.d.CJ, (p69.g) obj11, bfVar10, 6, 0);
                    b45.S(mmVar3, bfVar10, 0);
                    b45.D(mmVar3, bfVar10, 0);
                    m4.dt dtVar2 = (m4.dt) bfVar10.Q(m4.cm.X);
                    p69.b bVar8 = (p69.b) bfVar10.Q(k58.d4.G);
                    if (drVar == null) {
                        bfVar10.CD(1657674273);
                        boolean zL8 = bfVar10.L(mmVar3) | bfVar10.L(dtVar2) | bfVar10.L(bVar8);
                        Object objBV10 = bfVar10.BV();
                        Object obj12 = objBV10;
                        if (zL8 || objBV10 == bsVar) {
                            b23 b23Var = new b23(mmVar3, dtVar2, bVar8, (p58.f) null);
                            bfVar10.CQ(b23Var);
                            obj12 = b23Var;
                        }
                        l01.m.C(null, (p69.g) obj12, bfVar10, 0, 1);
                    } else {
                        bfVar10.CD(-151580157);
                    }
                    bfVar10.Z(false);
                    if (gmVar.C) {
                        bfVar10.CD(1657679496);
                        boolean zL9 = bfVar10.L(mmVar3);
                        Object objBV11 = bfVar10.BV();
                        Object obj13 = objBV11;
                        if (zL9 || objBV11 == bsVar) {
                            b22 b22Var2 = new b22(mmVar3, false ? 1 : 0, (byte) 4);
                            bfVar10.CQ(b22Var2);
                            obj13 = b22Var2;
                        }
                        l01.m.G((p69.g) obj13, bfVar10, 0);
                    } else {
                        bfVar10.CD(-151473021);
                    }
                    bfVar10.Z(false);
                } else {
                    bfVar10.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                r2 r2Var = (r2) obj5;
                e96.bk bkVar = (e96.bk) obj4;
                d98.d0 d0Var = (d98.d0) obj3;
                h9.m mVar12 = (h9.m) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                h9.bf bfVar11 = (h9.bf) mVar12;
                if (bfVar11.C1((iIntValue11 & 3) != 2, iIntValue11 & 1)) {
                    pf.F(r2Var, bkVar, d0Var.X, bfVar11, 0);
                } else {
                    bfVar11.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                i62.cs csVar = (i62.cs) obj5;
                b79 b79Var = (b79) obj4;
                mm mmVar4 = (mm) obj3;
                ((Integer) obj2).getClass();
                h9.bf bfVar12 = (h9.bf) ((h9.m) obj);
                bfVar12.CD(845314491);
                if (csVar == null) {
                    bfVar12.CD(1370778228);
                } else {
                    bfVar12.CD(598407981);
                    objF = csVar.F(ChatOptionsBottomSheetDestination.Plans.INSTANCE, b79Var.F, s9.CHAT_OPTIONS, mmVar4.WF(), null, bfVar12, 390, 16);
                }
                bfVar12.Z(false);
                if (objF == null) {
                    objF = new h14.fx();
                }
                bfVar12.Z(false);
                return objF;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact = (ChatScreenArtifactSheetDestination.ViewArtifact) obj5;
                bg6 bg6Var = (bg6) obj4;
                e00.hm hmVar = (e00.hm) obj3;
                h9.m mVar13 = (h9.m) obj;
                if (g51.d.J9(mVar13, ((Integer) obj2).intValue())) {
                    e00.j7 j7VarF = com.anthropic.claude.chat.bottomsheet.d7.F(viewArtifact.B, bg6Var, mVar13);
                    if (j7VarF.B()) {
                        d77.m mVarPF = d77.k.B(viewArtifact.B, (String) bg6Var.B.CM, bg6Var.D, bg6Var.J, viewArtifact.G, mVar13, 0).PF();
                        d77.m.b bVar9 = !(mVarPF instanceof d77.m.b) ? null : (d77.m.b) mVarPF;
                        if (bVar9 != null && (bfVarT = bg6Var.D.K9.T(bVar9.F())) != null) {
                            h37.h hVarBX = h01.bz.BX(bfVarT.CF.B3(), mVar13);
                            h9.bf bfVar13 = (h9.bf) mVar13;
                            h9.j.J(hVarBX, (p69.g) g51.r.C(mVar13, bfVar13.L(hVarBX) | bfVar13.L(hmVar) | bfVar13.L(j7VarF) | bfVar13.N(bfVarT), new e00.cj((Object) hmVar, (Object) j7VarF, (Object) bfVarT, (Object) hVarBX, (byte) 6)), mVar13);
                        }
                    }
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h14.g6 g6Var = (h14.g6) obj5;
                b79 b79Var2 = (b79) obj4;
                e19.f0 f0Var = (e19.f0) obj3;
                h9.m mVar14 = (h9.m) obj;
                if (g51.d.J9(mVar14, ((Integer) obj2).intValue())) {
                    long jC = h10.l.C(mVar14);
                    e32.k0 k0VarRZ = b79Var2.B.RZ();
                    h9.bf bfVar14 = (h9.bf) mVar14;
                    j77.ck.D(g6Var, jC, null, (p69.g) ((p70.m) g51.r.C(bfVar14, bfVar14.N(k0VarRZ), new e00.h5(k0VarRZ, (byte) 12))), null, i9.k.G(438640191, new e00.kf(f0Var, (byte) 5), bfVar14), bfVar14, 196616, 20);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                b81.J((b79) obj5, (qw) obj, (Integer) obj2, (c68.b1) obj4, (m4.dm) obj3);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                pp ppVar = (pp) obj2;
                e19.ct.L((c68.b1) obj4, (mm) obj3, (c70.gs) obj, ppVar, 16);
                ((e32.k0) obj5).QK(ppVar);
                return b2Var;
            case 21:
                q9 q9Var = (q9) obj5;
                j6.w wVar3 = (j6.w) obj3;
                p69.g gVar4 = (p69.g) obj4;
                h9.m mVar15 = (h9.m) obj;
                if (g51.d.J9(mVar15, ((Integer) obj2).intValue())) {
                    k47.b0.N(g98.d.F.J7, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140062, mVar15), q9Var.C, gVar4, e4.q.BB(k56.cr.C4(n1.x.C(wVar3, false, (p69.g) g51.r.B(mVar15, new e29.v((byte) 10))), true, null, mVar15, 2), 8.0f, 0.0f, 0.0f, 0.0f, 14), q9Var.D, null, null, 0.0f, null, null, mVar15, 0, 0, 1984);
                } else {
                    ((h9.bf) mVar15).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p69.k kVar2 = (p69.k) obj5;
                j6.w wVar4 = (j6.w) obj3;
                k51.bz bzVar = (k51.bz) obj4;
                h9.m mVar16 = (h9.m) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                h9.bf bfVar15 = (h9.bf) mVar16;
                if (bfVar15.C1((iIntValue12 & 3) != 2, iIntValue12 & 1)) {
                    kVar2.invoke(k51.c0.G(wVar4, bzVar, bfVar15, 0), bfVar15, 0);
                } else {
                    bfVar15.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                e32.c cVar = (e32.c) obj5;
                h9.c6 c6Var4 = (h9.c6) obj4;
                rd rdVar = (rd) obj3;
                h9.m mVar17 = (h9.m) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                h9.bf bfVar16 = (h9.bf) mVar17;
                if (bfVar16.C1((iIntValue13 & 3) != 2, iIntValue13 & 1)) {
                    Object objBV12 = bfVar16.BV();
                    Object objR = objBV12;
                    if (objBV12 == bsVar) {
                        objR = ss.R(bfVar16);
                    }
                    k61.cp cpVar = (k61.cp) objR;
                    p69.b bVarC1 = k51.l.C1(bfVar16);
                    j6.w wVarB = k61.cn.B(sVar, cpVar);
                    float f = k47.b1.B;
                    j6.w wVarB8 = e4.q.B8(wVarB, 8.0f, 0.0f, 2);
                    boolean zL10 = bfVar16.L(c6Var4) | bfVar16.N(cpVar) | bfVar16.L(bVarC1) | bfVar16.N(rdVar);
                    Object objBV13 = bfVar16.BV();
                    Object obj14 = objBV13;
                    if (zL10 || objBV13 == bsVar) {
                        e00.gd gdVar = new e00.gd(cpVar, bVarC1, rdVar, c6Var4, (byte) 17);
                        bfVar16.CQ(gdVar);
                        obj14 = gdVar;
                    }
                    e32.bm.G(cVar, wVarB8, (p69.b) obj14, bfVar16, 0);
                } else {
                    bfVar16.C4();
                }
                return b2Var;
            case 24:
                p69.m mVar18 = (p69.m) obj5;
                h9.c6 c6Var5 = (h9.c6) obj4;
                rd rdVar2 = (rd) obj3;
                h9.m mVar19 = (h9.m) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                h9.bf bfVar17 = (h9.bf) mVar19;
                if (bfVar17.C1((iIntValue14 & 3) != 2, iIntValue14 & 1)) {
                    float f22 = k47.b1.B;
                    e4.d3 d3VarC = e4.q.C(8.0f, 0.0f, 2);
                    boolean zL11 = bfVar17.L(c6Var5);
                    Object objBV14 = bfVar17.BV();
                    if (zL11 || objBV14 == bsVar) {
                        objBV14 = new e32.r(c6Var5, b56);
                        bfVar17.CQ(objBV14);
                    }
                    mVar18.X5(d3VarC, (p69.b) objBV14, rdVar2.C, bfVar17, 512);
                } else {
                    bfVar17.C4();
                }
                return b2Var;
            case 25:
                j77.dl dlVar = (j77.dl) obj5;
                e32.k0 k0Var2 = (e32.k0) obj4;
                h9.c6 c6Var6 = (h9.c6) obj3;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                int iOrdinal = ((j77.bb) obj).ordinal();
                if (iOrdinal == 2) {
                    c6Var6.setValue(j77.bc_.TOOLBAR);
                } else if (iOrdinal == 3 && zBooleanValue2) {
                    if (dlVar.P9() == j77.d9.CG && p70.q.H(dlVar.KV, "hold")) {
                        dlVar.KV = "tap";
                    }
                    k0Var2.B88(j77.f9.Mic);
                    k0Var2.B87(true);
                    k0Var2.B75(null);
                }
                return b2Var;
            case 26:
                String str3 = (String) obj5;
                h0.kl klVar = (h0.kl) obj4;
                p69.g gVar5 = (p69.g) obj3;
                h9.m mVar20 = (h9.m) obj;
                if (g51.d.J9(mVar20, ((Integer) obj2).intValue())) {
                    String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140b9c, new Object[]{str3}, mVar20);
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b9d, mVar20);
                    h9.bf bfVar18 = (h9.bf) mVar20;
                    k47.c7.C(str3, strT, n4.bs.B((n4.bs) bfVar18.Q(h0.kt.B), klVar.B7, 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214), 10, (p69.b) g51.r.C(bfVar18, bfVar18.L(gVar5) | bfVar18.L(str3), new d71.g5(gVar5, str3, (byte) 11)), null, strS, bfVar18, 3072, 32);
                } else {
                    ((h9.bf) mVar20).C4();
                }
                return b2Var;
            case 27:
                p69.j jVar4 = (p69.j) obj5;
                p69.j jVar5 = (p69.j) obj4;
                p69.j jVar6 = (p69.j) obj3;
                h9.m mVar21 = (h9.m) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                h9.bf bfVar19 = (h9.bf) mVar21;
                if (bfVar19.C1((iIntValue15 & 3) != 2, iIntValue15 & 1)) {
                    g51.h.B(bfVar19, sVar, e4.b5.B(e4.q.D, j6.c.K1, bfVar19, 0));
                    if (jVar4 == null) {
                        bfVar19.CD(794238765);
                    } else {
                        bfVar19.CD(-1359852716);
                        jVar4.invoke(bfVar19, 0);
                    }
                    bfVar19.Z(false);
                    if (jVar5 != null) {
                        bfVar19.CD(794295868);
                        float f59 = k47.b1.B;
                        e4.q.F(e4.dn.K(sVar, 8.0f), bfVar19);
                        jVar5.invoke(bfVar19, 0);
                        bfVar19.Z(false);
                    } else {
                        bfVar19.CD(794413110);
                        bfVar19.Z(false);
                    }
                    if (jVar6 == null) {
                        bfVar19.CD(794454029);
                    } else {
                        bfVar19.CD(-1359845772);
                        jVar6.invoke(bfVar19, 0);
                    }
                    bfVar19.Z(false);
                    bfVar19.Z(true);
                } else {
                    bfVar19.C4();
                }
                return b2Var;
            case 28:
                bb2 bb2Var = (bb2) obj5;
                l08.j jVar7 = (l08.j) obj4;
                List<c84.cs> list = (List) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                String str4 = ((mm) obj3).RP;
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                for (c84.cs csVar2 : list) {
                    arrayList.add(new ChatScreenModalBottomSheetDestination.b(b96.b.V(csVar2), g25.b3.C(csVar2.C), new e00.dc(zv.BX(csVar2).B51(str4)), csVar2.B, csVar2.K, i));
                }
                bb2Var.W(jVar7, new ChatScreenModalBottomSheetDestination.PreviewImages(iIntValue16, arrayList));
                return b2Var;
            default:
                d98.bv bvVar = (d98.bv) obj;
                e58.bp bpVar2 = ((k58.bb) obj5).L;
                vh vhVarC = bvVar.C();
                String strB = bvVar.B();
                boolean zWF = ((mm) obj3).WF();
                ((d55.j) ((e58.cc) obj4)).getClass();
                ClaudeAppOverlay.BuyCreditsBottomSheet buyCreditsBottomSheet = new ClaudeAppOverlay.BuyCreditsBottomSheet(vhVarC, strB);
                buyCreditsBottomSheet.JX = (p69.b) obj2;
                buyCreditsBottomSheet.D = true;
                buyCreditsBottomSheet.F = zWF;
                bpVar2.invoke(new l04.dj(buyCreditsBottomSheet, null, false, null, 14));
                return b2Var;
        }
    }

    public /* synthetic */ bn(Object obj, j6.w wVar, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CJ = wVar;
        this.CH = obj2;
    }

    public /* synthetic */ bn(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }
}
