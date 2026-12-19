package com.anthropic.claude.chat.bottomsheet;

import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination;
import d2.fn;
import d54.ss;
import d71.h7;
import d72.nh;
import d72.nw;
import d98.bb2;
import d98.bs7;
import d98.c58;
import d98.d67;
import d98.df5;
import d98.dq8;
import d98.mm;
import d98.qg;
import d98.s0;
import d98.ws;
import e00.fm;
import e00.fw;
import e00.gb;
import e00.gg;
import e00.gt;
import e00.gv;
import e00.gw;
import e00.kr;
import e00.kv;
import e00.l6;
import e00.l8;
import e00.lf;
import e00.lg;
import e52.gl;
import e89.gj;
import e89.rl;
import e89.rm;
import e89.rp;
import e89.sb;
import e89.sj;
import e89.tz;
import e89.v3;
import e89.vn;
import e89.w4;
import e92.jc;
import e92.jx;
import e92.kd;
import f16.bh6;
import f41.g8;
import h14.j5;
import h14.j6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d2 {
    /* JADX WARN: Code duplicated, block: B:159:0x0421  */
    /* JADX WARN: Code duplicated, block: B:164:0x043d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0441  */
    /* JADX WARN: Code duplicated, block: B:168:0x0447  */
    /* JADX WARN: Code duplicated, block: B:207:0x0703  */
    /* JADX WARN: Code duplicated, block: B:85:0x0225  */
    /* JADX WARN: Type inference failed for: r4v27, types: [e00.ff] */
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
    public static final void B(ChatScreenModalBottomSheetDestination.ViewCollapsedTools viewCollapsedTools, mm mmVar, l08.j jVar, bb2 bb2Var, c58 c58Var, p69.g gVar, p69.g gVar2, p69.k kVar, g8 g8Var, lg lgVar, p25.bd bdVar, d77.d dVar, p90.b8 b8Var, p69.b bVar, l8 l8Var, ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination, kv kvVar, h9.m mVar, int i, int i24) {
        p69.g gVar3;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z;
        int i39;
        boolean z8;
        boolean z10;
        rl rlVarF;
        h14.d9 d9VarB;
        jc jcVar = mmVar.W1;
        jx jxVar = mmVar.BB3;
        gj gjVar = mmVar.XB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-1472233486);
        if ((i24 & 16384) != 0) {
            l8Var = null;
        }
        if ((i24 & 32768) != 0) {
            chatScreenModalBottomSheetDestination = null;
        }
        if ((i24 & 65536) != 0) {
            kvVar = null;
        }
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        final byte b = 0;
        if (objBV == bsVar) {
            objBV = h9.j.BH(null);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        l8 l8Var2 = l8Var;
        boolean z11 = true;
        if ((((57344 & i) ^ 24576) <= 16384 || !bfVar.L(l8Var2)) && (i & 24576) != 16384) {
            z11 = false;
        }
        boolean zL = bfVar.L(jVar) | z11;
        Object objBV2 = bfVar.BV();
        if (zL || objBV2 == bsVar) {
            objBV2 = l8Var != null ? l8Var2.B : new d45.cr(jVar, (byte) 19);
            bfVar.CQ(objBV2);
        }
        p69.b bVar2 = (p69.b) objBV2;
        p69.g gVarF = bq.F(jVar, mmVar, bVar2, bfVar, 0, 0);
        h9.c6 c6VarBS = h9.j.BS(gVarF, bfVar);
        p69.b bVar3 = (p69.b) bfVar.Q(j93.br.C);
        boolean zL2 = bfVar.L(mmVar);
        Object objBV3 = bfVar.BV();
        if (zL2 || objBV3 == bsVar) {
            objBV3 = new fc(chatScreenModalBottomSheetDestination, new bs7(viewCollapsedTools, mmVar, (byte) 14), new h7((Object) mmVar, (Object) b8Var, (Object) jVar, (Object) c6Var, (Object) c6VarBS, (byte) 2));
            if (chatScreenModalBottomSheetDestination == null && (l8Var != null || !((Boolean) bVar3.invoke()).booleanValue())) {
                objBV3 = null;
            }
            bfVar.CQ(objBV3);
        }
        final fc fcVar = (fc) objBV3;
        if (kvVar == null || fcVar == null) {
            bfVar.CD(900578512);
        } else {
            bfVar.CD(-1772066661);
            int i100 = i >> 9;
            bfVar.CD(-1801847694);
            final ChatScreenModalBottomSheetDestination.SessionDetails sessionDetails = ChatScreenModalBottomSheetDestination.SessionDetails.INSTANCE;
            p69.b bVar4 = (p69.b) g51.r.C(bfVar, bfVar.L(jVar) | bfVar.L(fcVar), new ws(jVar, sessionDetails, fcVar, (byte) 25));
            int i101 = (i100 & 7168) ^ 3072;
            kv kvVar2 = kvVar;
            boolean zL3 = ((i101 > 2048 && bfVar.L(kvVar2)) || (i100 & 3072) == 2048) | bfVar.L(fcVar) | bfVar.L(mmVar) | bfVar.L(jVar);
            Object objBV4 = bfVar.BV();
            if (zL3 || objBV4 == bsVar) {
                p69.g gVar4 = new p69.g() { // from class: e00.ff
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b44 = b;
                        ChatScreenModalBottomSheetDestination.SessionDetails sessionDetails2 = sessionDetails;
                        com.anthropic.claude.chat.bottomsheet.fc fcVar2 = fcVar;
                        switch (b44) {
                            case 0:
                                return Boolean.valueOf(fcVar2.D(new CollapsedToolsSheetDestination.HostPage((ChatScreenModalBottomSheetDestination) obj), sessionDetails2));
                            case 1:
                                fcVar2.D(new CollapsedToolsSheetDestination.ProductPage((String) obj), sessionDetails2);
                                return p51.b2.B;
                            default:
                                e65.c6 c6Var2 = (e65.c6) obj;
                                fx fxVar = fcVar2.H;
                                boolean z12 = false;
                                if (fxVar != null && fcVar2.D((CollapsedToolsSheetDestination) fxVar.invoke(c6Var2), sessionDetails2)) {
                                    z12 = true;
                                }
                                return Boolean.valueOf(z12);
                        }
                    }
                };
                final byte b44 = 1;
                ?? r6 = new p69.g() { // from class: e00.ff
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b410 = b44;
                        ChatScreenModalBottomSheetDestination.SessionDetails sessionDetails2 = sessionDetails;
                        com.anthropic.claude.chat.bottomsheet.fc fcVar2 = fcVar;
                        switch (b410) {
                            case 0:
                                return Boolean.valueOf(fcVar2.D(new CollapsedToolsSheetDestination.HostPage((ChatScreenModalBottomSheetDestination) obj), sessionDetails2));
                            case 1:
                                fcVar2.D(new CollapsedToolsSheetDestination.ProductPage((String) obj), sessionDetails2);
                                return p51.b2.B;
                            default:
                                e65.c6 c6Var2 = (e65.c6) obj;
                                fx fxVar = fcVar2.H;
                                boolean z12 = false;
                                if (fxVar != null && fcVar2.D((CollapsedToolsSheetDestination) fxVar.invoke(c6Var2), sessionDetails2)) {
                                    z12 = true;
                                }
                                return Boolean.valueOf(z12);
                        }
                    }
                };
                final byte b56 = 2;
                objBV4 = cf.V(mmVar, kvVar2, gVar4, r6, new p69.g() { // from class: e00.ff
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b410 = b56;
                        ChatScreenModalBottomSheetDestination.SessionDetails sessionDetails2 = sessionDetails;
                        com.anthropic.claude.chat.bottomsheet.fc fcVar2 = fcVar;
                        switch (b410) {
                            case 0:
                                return Boolean.valueOf(fcVar2.D(new CollapsedToolsSheetDestination.HostPage((ChatScreenModalBottomSheetDestination) obj), sessionDetails2));
                            case 1:
                                fcVar2.D(new CollapsedToolsSheetDestination.ProductPage((String) obj), sessionDetails2);
                                return p51.b2.B;
                            default:
                                e65.c6 c6Var2 = (e65.c6) obj;
                                fx fxVar = fcVar2.H;
                                boolean z12 = false;
                                if (fxVar != null && fcVar2.D((CollapsedToolsSheetDestination) fxVar.invoke(c6Var2), sessionDetails2)) {
                                    z12 = true;
                                }
                                return Boolean.valueOf(z12);
                        }
                    }
                });
                bfVar.CQ(objBV4);
            }
            rm rmVar = (rm) objBV4;
            p69.b bVar5 = (p69.b) g51.r.C(bfVar, bfVar.L(bVar4) | ((i101 > 2048 && bfVar.L(kvVar2)) || (i100 & 3072) == 2048), new df5(bVar4, kvVar2, (byte) 23));
            rp rpVar = gjVar.BS;
            if (rpVar == null) {
                bfVar.CD(-342631230);
                bfVar.Z(false);
                rlVarF = null;
            } else {
                bfVar.CD(-703789281);
                rlVarF = ((f41.c1) rpVar).F(rmVar, bfVar);
                bfVar.Z(false);
            }
            if (rlVarF == null) {
                bfVar.Z(false);
                d9VarB = null;
            } else {
                bh6 bh6Var = rlVarF.C;
                if (bh6Var != null) {
                    fcVar.F.setValue(bh6Var);
                }
                d9VarB = h14.d9.B(nw.BP(rlVarF.B, false, null, i9.k.G(1810854628, new e00.fb(rlVarF, bVar5, (byte) 1), bfVar), 28), null, null, null, null, false, false, null, true, null, 393215);
                bfVar.Z(false);
            }
            c6Var.setValue(d9VarB);
        }
        bfVar.Z(false);
        C(viewCollapsedTools.B, mmVar, bfVar, 0);
        m4.cg cgVar = (m4.cg) bfVar.Q(m4.cm.F);
        bfVar.CD(-1772059888);
        Object objQ = bfVar.Q(j6.B);
        j5 j5Var = (j5) objQ;
        Object objBV5 = bfVar.BV();
        if (objBV5 == bsVar) {
            if (l8Var == null && chatScreenModalBottomSheetDestination == null && !viewCollapsedTools.D) {
                z10 = true;
                if (!((Boolean) bVar3.invoke()).booleanValue() && (j5Var == null || !j5Var.J())) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            objBV5 = Boolean.valueOf(z10);
            bfVar.CQ(objBV5);
        }
        if (!((Boolean) objBV5).booleanValue()) {
            objQ = null;
        }
        j5 j5Var2 = (j5) objQ;
        bfVar.Z(false);
        boolean zL4 = bfVar.L(j5Var2);
        Object objBV6 = bfVar.BV();
        if (zL4 || objBV6 == bsVar) {
            objBV6 = j5Var2 != null ? new lf(j5Var2, new d98.dk(jVar, bb2Var, (byte) 1)) : null;
            bfVar.CQ(objBV6);
        }
        lf lfVar = (lf) objBV6;
        p69.b bVar6 = (p69.b) g51.r.C(bfVar, bfVar.L(j5Var2) | bfVar.L(bVar2), new gv(j5Var2, bVar2, (byte) 0));
        boolean zL5 = bfVar.L(viewCollapsedTools.B);
        Object objBV7 = bfVar.BV();
        if (zL5 || objBV7 == bsVar) {
            h9.bs bsVar2 = h9.bs.CL;
            fm fmVar = new fm((byte) 3, mmVar, viewCollapsedTools);
            f75.q qVar = h9.dl.B;
            objBV7 = new h9.b3(bsVar2, fmVar);
            bfVar.CQ(objBV7);
        }
        h9.dq dqVar = (h9.dq) objBV7;
        if (chatScreenModalBottomSheetDestination == null) {
            bfVar.CD(901712275);
            d67 d67Var = (d67) dqVar.getValue();
            if (d67Var.JX.isEmpty()) {
                d67Var = null;
            }
            d67 d67Var2 = d67.K3;
            nh.J(mmVar, d67Var, bVar, bfVar, (i >> 3) & 896);
            if (((d67) dqVar.getValue()).JX.isEmpty()) {
                bfVar.Z(false);
                bfVar.Z(false);
                return;
            }
            bfVar.Z(false);
        } else {
            bfVar.CD(901863152);
            bfVar.Z(false);
        }
        bfVar.CD(2057866780);
        if (f07.t.BH(((g68.b) g17.b.C(g68.b.class, bfVar)).G())) {
            boolean zL6 = bfVar.L(bVar2) | bfVar.L(mmVar);
            Object objBV8 = bfVar.BV();
            if (zL6 || objBV8 == bsVar) {
                objBV8 = new gw(mmVar, bVar2);
                bfVar.CQ(objBV8);
            }
            gVar3 = (p69.g) objBV8;
            bfVar.Z(false);
        } else {
            bfVar.Z(false);
            gVar3 = null;
        }
        boolean zL7 = bfVar.L(bVar2) | bfVar.L(gVar);
        Object objBV9 = bfVar.BV();
        if (zL7 || objBV9 == bsVar) {
            objBV9 = gVar != null ? new gb(bVar2, gVar, (byte) 1) : null;
            bfVar.CQ(objBV9);
        }
        p69.g gVar5 = (p69.g) objBV9;
        boolean zL8 = bfVar.L(bVar2) | bfVar.L(gVar2);
        Object objBV10 = bfVar.BV();
        if (zL8 || objBV10 == bsVar) {
            objBV10 = new d0(bVar2, gVar2);
            bfVar.CQ(objBV10);
        }
        p69.g gVar6 = (p69.g) objBV10;
        final s0 s0Var = (s0) g17.b.C(s0.class, bfVar);
        kr krVarCP = d74.bm.CP(bfVar);
        boolean zM = bfVar.M(viewCollapsedTools.D) | bfVar.L(mmVar) | bfVar.L(jVar) | bfVar.L(fcVar);
        Object objBV11 = bfVar.BV();
        if (zM || objBV11 == bsVar) {
            objBV11 = null;
            if (!viewCollapsedTools.D) {
                if (fcVar != null) {
                    p70.b7 b7Var = new p70.b7();
                    if (mmVar.B47(new fw((byte) 2), new d3.dd((byte) 20), false) != null) {
                        objBV11 = new i9.d(-899063802, new d1(b7Var, mmVar, fcVar), true);
                    }
                } else {
                    objBV11 = mmVar.B47(new d45.cr(jVar, (byte) 20), new d56.br(jVar, (byte) 5), true);
                }
            }
            bfVar.CQ(objBV11);
        }
        p69.l lVar = (p69.l) objBV11;
        tz tzVar = gjVar.C1;
        tz tzVar2 = gjVar.C1;
        if (tzVar == null) {
            bfVar.CD(902922328);
            bfVar.Z(false);
            boolValueOf = null;
        } else {
            bfVar.CD(-1771988791);
            boolean zLB = tzVar.LB(bfVar);
            bfVar.Z(false);
            boolValueOf = Boolean.valueOf(zLB);
        }
        Boolean bool = Boolean.TRUE;
        boolean zH = p70.q.H(boolValueOf, bool);
        if (tzVar2 == null) {
            bfVar.CD(903018676);
            bfVar.Z(false);
            boolValueOf2 = null;
        } else {
            bfVar.CD(-1771985683);
            boolean zFW = tzVar2.FW(bfVar);
            bfVar.Z(false);
            boolValueOf2 = Boolean.valueOf(zFW);
        }
        boolean zH2 = p70.q.H(boolValueOf2, bool);
        if (tzVar2 != null) {
            z = tzVar2.GQ();
        }
        d98.dg dgVar = (d98.dg) bfVar.Q(d98.dh.B);
        d67 d67Var3 = (d67) dqVar.getValue();
        boolean zXG = mmVar.XG();
        boolean z12 = d67Var3.JZ;
        if (z12) {
            i39 = 2;
            if (!zXG) {
                i39 = 1;
                if (!z12) {
                    i39 = 4;
                    if (!d67Var3.K0) {
                        i39 = 3;
                    }
                }
            }
        } else {
            i39 = 1;
            if (!z12) {
                i39 = 4;
                if (!d67Var3.K0) {
                    i39 = 3;
                }
            }
        }
        boolean zL9 = bfVar.L(mmVar) | ((((i & 112) ^ 48) > 32 && bfVar.L(dVar)) || (i & 48) == 32) | bfVar.L(gVar3) | bfVar.L(gVar5) | bfVar.L(gVar6) | bfVar.L(kVar) | bfVar.L(jVar) | bfVar.L(bVar6) | bfVar.L(bb2Var) | bfVar.J(fn.X(i39)) | bfVar.L(g8Var) | bfVar.L(lgVar) | bfVar.L(lVar) | bfVar.M(zH) | bfVar.M(zH2) | bfVar.M(z) | bfVar.L(s0Var) | bfVar.L(krVarCP) | bfVar.L(c58Var.L) | bfVar.L(dgVar);
        Object objBV12 = bfVar.BV();
        if (zL9 || objBV12 == bsVar) {
            d48.f fVar = tzVar2 != null ? new d48.f(tzVar2, (byte) 28) : null;
            v3 v3Var = gjVar.C2;
            d48.f fVar2 = v3Var != null ? new d48.f(v3Var, (byte) 29) : null;
            boolean zF3 = mmVar.F3();
            w4 w4Var = gjVar.C9;
            i9.d dVar2 = w4Var != null ? new i9.d(-1558855332, new d38.dk(w4Var, (byte) 10), true) : null;
            i9.d dVar3 = tzVar2 != null ? new i9.d(192591551, new d38.dk(tzVar2, (byte) 11), true) : null;
            f60.d1 d1VarC7 = mmVar.PX.Q().CF.C7();
            vn vnVar = gjVar.C7;
            cv cvVar = new cv(2, jcVar, null, "", "5b9d672866c6", 0);
            cw cwVar = new cw(1, jcVar, null, "", "19ffba235c3d", 0);
            cx cxVar = new cx(1, jcVar, null, "", "eb97e20ad5bd", 0);
            sb sbVar = c58Var.L;
            sj sjVar = gjVar.BW;
            final byte b78 = 1;
            objBV12 = new gg(i9.k.C(-764444692, new bs7(dVar, mmVar, (byte) 15)), i39, fVar, zH, zH2, z, fVar2, zF3, dVar2, dVar3, new p69.b() { // from class: e00.gx
                @Override // p69.b
                public final Object invoke() {
                    byte b88 = b;
                    s0 s0Var2 = s0Var;
                    switch (b88) {
                        case 0:
                            Boolean bool2 = (Boolean) s0Var2.G.getValue();
                            bool2.getClass();
                            return bool2;
                        default:
                            Boolean bool3 = (Boolean) s0Var2.W.getValue();
                            bool3.getClass();
                            return bool3;
                    }
                }
            }, new p69.b() { // from class: e00.gx
                @Override // p69.b
                public final Object invoke() {
                    byte b88 = b78;
                    s0 s0Var2 = s0Var;
                    switch (b88) {
                        case 0:
                            Boolean bool2 = (Boolean) s0Var2.G.getValue();
                            bool2.getClass();
                            return bool2;
                        default:
                            Boolean bool3 = (Boolean) s0Var2.W.getValue();
                            bool3.getClass();
                            return bool3;
                    }
                }
            }, g8Var, d1VarC7, lVar, lgVar, cvVar, cwVar, cxVar, gVar3, gVar5, gVar6, new e00.cj((Object) mmVar, (Object) jVar, (Object) bb2Var, (Object) krVarCP, (byte) 5), kVar, new d44.fh(mmVar, jVar, bVar6, bb2Var, krVarCP, dgVar, (byte) 11), new d56.br(jVar, (byte) 6), sbVar, sjVar != null ? new d45.c5((Object) sjVar, (Object) bb2Var, (Object) jVar, true, (byte) 10) : null, new cr(mmVar), new cz(2, mmVar, null, "", "dde6e80b8546", 1), new cs(mmVar), new ct(mmVar), vnVar, mmVar.BB4);
            bfVar.CQ(objBV12);
        }
        gg ggVar = (gg) objBV12;
        ArrayList arrayList = ((d67) dqVar.getValue()).K1;
        String str = ((d67) dqVar.getValue()).K2;
        e65.c6 c6Var2 = viewCollapsedTools.C;
        boolean z13 = viewCollapsedTools.D;
        p77.b bVar7 = (p70.m) g51.r.C(bfVar, bfVar.L(mmVar), new cl(2, mmVar, null, "", "c600896e023c", 1));
        p77.b bVar8 = (p70.m) g51.r.C(bfVar, bfVar.N(jxVar), new cm(1, jxVar, null, "", "9dd249413b9a", 0));
        p77.b bVar9 = (p70.m) g51.r.C(bfVar, bfVar.N(jxVar), new cn(0, jxVar, null, "", "269beec07967", 0));
        p77.b bVar10 = (p70.m) g51.r.C(bfVar, bfVar.N(jxVar), new cp(1, jxVar, null, "", "59d098bdd286", 0));
        p77.b bVar11 = (p70.m) g51.r.C(bfVar, bfVar.N(jxVar), new cq(0, jxVar, null, "", "e077ea70061a", 0));
        if (fcVar == null) {
            bfVar.CD(-1771809529);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1771808608);
            bdVar = e54.d7.N(mmVar, (p69.g) g51.r.C(bfVar, bfVar.L(fcVar), new dq8(fcVar, (byte) 11)), null, bfVar, 0, 4);
            bfVar.Z(false);
        }
        p23.b8 b8VarB = gl.B(bfVar);
        boolean zBooleanValue = ((Boolean) krVarCP.CG.getValue()).booleanValue();
        p69.j jVar2 = (p69.j) bVar7;
        boolean zN = bfVar.N(cgVar);
        if (((i & 896) ^ 384) <= 256 || !bfVar.N(b8Var)) {
            z8 = (i & 384) == 256;
        }
        p69.g gVar7 = (p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | z8 | zN, new gt(cgVar, b8Var, mmVar, b));
        p69.g gVar8 = (p69.g) bVar8;
        p69.b bVar12 = (p69.b) g51.r.C(bfVar, bfVar.L(mmVar), new qg(mmVar, (byte) 25));
        p69.b bVar13 = (p69.b) bVar9;
        p69.g gVar9 = (p69.g) bVar10;
        p69.b bVar14 = (p69.b) bVar11;
        i9.d dVarG = i9.k.G(323456139, new e00.cc(mmVar, viewCollapsedTools, (byte) 7), bfVar);
        ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination2 = chatScreenModalBottomSheetDestination;
        boolean z14 = true;
        if ((((458752 & i) ^ 196608) <= 131072 || !bfVar.N(chatScreenModalBottomSheetDestination2)) && (i & 196608) != 131072) {
            z14 = false;
        }
        ck.B(arrayList, bVar, ggVar, str, jVar2, c6Var2, z13, gVar7, gVarF, gVar8, bVar12, bVar13, gVar9, bVar14, bdVar, b8VarB, zBooleanValue, dVarG, (p69.b) g51.r.C(bfVar, z14, new e00.dr(chatScreenModalBottomSheetDestination2, (byte) 1)), l8Var, lfVar, fcVar, bfVar, (i >> 6) & 112, 12582912 | ((i << 15) & 1879048192), 0, 0);
        bfVar.Z(false);
    }

    public static final void C(List list, mm mmVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1806577026);
        if (g51.d.J6(bfVar, g51.d.V(bfVar, mmVar, i, g51.d.H4(bfVar, list, i, i)))) {
            e98.x xVar = mmVar.S5;
            if (xVar == null) {
                bfVar.CD(499118226);
            } else {
                bfVar.CD(499118227);
                bfVar.CD(-953728848);
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ss.Z(((e65.c6) it.next()).B, arrayList);
                }
                Iterator it2 = p52.b2.BS(arrayList).iterator();
                while (it2.hasNext()) {
                    String str = ((k32.d5) it2.next()).B;
                    bfVar.C8(120091408, new k32.d5(str));
                    xVar.B(str, bfVar, 0);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.b1(list, mmVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006d  */
    public static final void D(l6 l6Var, d77.d dVar, kd kdVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(284288617);
        int iHB = g51.d.HB(bfVar, kdVar, i, g51.d.V(bfVar, dVar, i, g51.d.F(bfVar, l6Var, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            e65.c6 c6Var = l6Var.C;
            String str = c6Var.B + ":" + c6Var.C + ":" + c6Var.D;
            String str2 = l6Var.F;
            if (p79.x.D1(str2)) {
                str2 = null;
            }
            String str3 = l6Var.D;
            boolean z8 = l6Var.G;
            String strConcat = l6Var.B ? "thinking:".concat(str) : "narration:".concat(str);
            h0.f4 f4Var = l6Var.H;
            if ((iHB & 896) != 256) {
                z = false;
                if ((iHB & 512) != 0 && bfVar.N(kdVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            d77.dv.P(str2, str3, z8, dVar, strConcat, null, f4Var, (p69.g) g51.r.C(bfVar, g51.r.D(iHB, 4) | z, new e00.fg(kdVar, l6Var, (byte) 4)), bfVar, ((iHB << 9) & 57344) | 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.b1(l6Var, dVar, kdVar, i, (byte) 28);
        }
    }
}
