package j82;

import d54.ss;
import h0.kt;
import h14.gk;
import j18.bf5;
import j49.gm;
import j49.h5;
import j78.j9;
import j81.q1;
import j84.b31;
import j84.bj0;
import j84.bn0;
import j84.bn6;
import j84.jh;
import j84.nm;
import j84.p8;
import j84.zl;
import j85.hr;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k51.kj;
import k51.kn;
import k56.mb;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class bh {
    public static final long B;
    public static final float C;
    public static final float D;
    public static final float F;
    public static final float G;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(800, p80.m.MILLISECONDS);
        C = 360.0f;
        D = 8.0f;
        F = 10.0f;
        h14.g1 g1Var = h14.g1.B;
        G = h14.g1.R;
        p52.bk.BC(new p51.k(f56.bb.WhichBanksTitleAlreadyLinkedUnnamed, "This bank is already linked"), new p51.k(f56.bb.WhichBanksTitleAllAlreadyLinked, "You’ve already linked these banks"), new p51.k(f56.bb.WhichBanksTitleNoRoom, "You’ve linked the most banks allowed"), new p51.k(f56.bb.WhichBanksTitleNothingNew, "Nothing new to link"), new p51.k(f56.bb.WhichBanksAccountsAlreadyLinked, "These accounts are already linked."), new p51.k(f56.bb.WhichBanksSwitchHintList, "For each bank, only switch if Claude asked you to link it again."), new p51.k(f56.bb.WhichBanksRowAlreadyLinked, "Already linked."), new p51.k(f56.bb.WhichBanksSwitchToNewLink, "Switch to the new link"), new p51.k(f56.bb.WhichBanksKeepBothJoint, "Keep both (for a joint or business account)"), new p51.k(f56.bb.WhichBanksKeepAsItIs, "Keep it as it is"), new p51.k(f56.bb.WhichBanksKeepBothJointDetail, "Claude will also show these accounts. An account that’s already linked may be counted twice in your totals."), new p51.k(f56.bb.WhichBanksKeepAsItIsDetail, "Nothing changes in Claude."), new p51.k(f56.bb.WhichBanksRowMenuSpoken, "choose what to do with this bank"), new p51.k(f56.bb.WhichBanksOldLinkNoAccounts, "No accounts were found with the old link."), new p51.k(f56.bb.WhichBanksSwitchHintOneUnnamed, "Only switch if Claude asked you to link this bank again."), new p51.k(f56.bb.WhichBanksRowOldLinkNoAccounts, "Already linked. No accounts were found with the old link."), new p51.k(f56.bb.WhichBanksRowSameAccounts, "Already linked. Same accounts."), new p51.k(f56.bb.WhichBanksSwitchToNewLinkDetail, "Claude will use the new link from now on."), new p51.k(f56.bb.WhichBanksSending, "Sending…"));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0108  */
    /* JADX WARN: Code duplicated, block: B:30:0x010d  */
    public static final void B(b bVar, h9.m mVar, int i) {
        int i24;
        Object xVar;
        i9.d dVarG;
        fw fwVar = bVar.C;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1608252680);
        int iF = g51.d.F(bfVar, bVar, i, i);
        if (g51.d.J9(bfVar, iF)) {
            g62.c cVar = (g62.c) g17.b.C(g62.c.class, bfVar);
            h9.j.L(bfVar, bVar, (p69.j) g51.r.C(bfVar, g51.r.D(iF, 4), new j69.v(bVar, (byte) 2)));
            String strM = M(bVar.C().B42(), fwVar, false, bfVar, 384);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = ss.R(bfVar);
            }
            k61.cp cpVar = (k61.cp) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = ss.R(bfVar);
            }
            k61.cp cpVar2 = (k61.cp) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = ss.R(bfVar);
            }
            k61.cp cpVar3 = (k61.cp) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = bf5.F(bfVar);
            }
            b31 b31Var = (b31) objBV4;
            k61.h hVarBJ = k26.h.BJ(bfVar);
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV5);
            }
            h9.c6 c6Var = (h9.c6) objBV5;
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = h9.j.BH(null);
                bfVar.CQ(objBV6);
            }
            h9.c6 c6Var2 = (h9.c6) objBV6;
            h14.g6 g6VarC4 = f93.h.C4(null, null, null, false, null, false, (p69.b) g51.r.C(bfVar, false, new j9((byte) 7)), null, null, null, null, (p69.b) g51.r.C(bfVar, false, new j9((byte) 8)), bfVar, 1769472, 384, 3999);
            String strBD = hr.BD(((Boolean) c6Var.getValue()).booleanValue(), strM, bfVar);
            e04.b1 b1Var = new e04.b1(bVar, cpVar, (byte) 11);
            b8 b8VarC = bVar.C();
            j.b bVar2 = b8VarC.K0;
            z zVar = z.CH;
            w wVar = w.CH;
            if (bVar2 != null) {
                q14.w wVar2 = b9.B;
                d dVar = bVar2.D;
                if (dVar == d.CF) {
                    xVar = wVar;
                    if (!bVar2.H) {
                        xVar = zVar;
                        if (dVar != d.CG) {
                            xVar = null;
                        }
                    }
                } else {
                    xVar = zVar;
                    if (dVar != d.CG) {
                        xVar = null;
                    }
                }
            } else if (!b8VarC.B41() || (i24 = b8VarC.JX.B) <= 0) {
                xVar = null;
            } else {
                xVar = new x(i24);
            }
            String strK = null;
            if (xVar == null) {
                bfVar.CD(1098030344);
                bfVar.Z(false);
            } else {
                bfVar.CD(-657316327);
                if (xVar instanceof x) {
                    j78.c9 c9VarN = fwVar.N();
                    if (c9VarN != null) {
                        strK = c9VarN.D(j78.c8.KB, ((x) xVar).B);
                    }
                } else if (xVar.equals(zVar)) {
                    strK = fwVar.K(f56.bb.WhichBanksAccountsAlreadyLinked);
                } else {
                    if (!xVar.equals(wVar)) {
                        o80.k.X();
                        return;
                    }
                    strK = fwVar.K(f56.bb.WhichBanksOldLinkNoAccounts);
                }
                bfVar.Z(false);
            }
            if (strK == null) {
                bfVar.CD(1098051207);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(1098051208);
                dVarG = i9.k.G(697826642, new j23.p(strK, (byte) 18), bfVar);
                bfVar.Z(false);
            }
            gk.C(g6VarC4, strBD, k61.bg.B(k51.b4.BM(), false, 2, false, 5), null, null, 0, b1Var, dVarG, g82.l.B(g82.q.D(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b5, bfVar), bVar.D() != null ? "" : null, (p69.b) g51.r.C(bfVar, g51.r.D(iF, 4), new bc_(bVar, (byte) 2)), bfVar, 0), null, null, i9.k.G(77249190, new i82.bz((Object) bVar, (Object) cpVar2, (Object) c6Var2, (Object) cVar, (byte) 25), bfVar), 49151), null, null, i9.k.G(873295245, new i93.bz(bVar, b31Var, cpVar3, (byte) 24), bfVar), null, false, false, null, 0.0f, false, null, i9.k.G(-1469483627, new d71.dk((Object) cpVar, (Object) bVar, (Object) cpVar2, (Object) b31Var, (Object) cVar, (Object) hVarBJ, (Object) c6Var2, (Object) c6Var, (byte) 25), bfVar), bfVar, 8, 805306416, 521784);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg(bVar, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0068  */
    public static final void C(final j.b bVar, final b8 b8Var, final fw fwVar, final boolean z, final k67.d0 d0Var, final j6.w wVar, final j6.w wVar2, final p69.g gVar, final p69.j jVar, h9.m mVar, int i) {
        boolean z8;
        final String strK;
        final String strV;
        final String strL;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1538932922);
        if (g51.d.J7(bfVar, g51.d.GX(bfVar, jVar, i, g51.d.GW(bfVar, gVar, i, 0, g51.d.DM(bfVar, wVar2, i, 0, g51.d.D5(bfVar, wVar, i, 0, g51.d.CB(bfVar, d0Var, i, g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, fwVar, i, g51.d.H7(bfVar, b8Var, i, g51.d.H4(bfVar, bVar, i, i))))))))))) {
            q14.w wVar3 = b9.B;
            List list = bVar.F;
            c cVar = c.CF;
            if (p70.q.H(list, p52.v.S(cVar))) {
                z8 = b8Var.K1.contains(Integer.valueOf(bVar.B)) ? false : true;
            }
            if (p70.q.H(bVar.F, p52.v.S(cVar))) {
                bfVar.CD(1445801058);
                strK = fwVar.L(z8 ? fv.RowNoRoom : fv.RowWillLink, bfVar);
                bfVar.Z(false);
            } else {
                d dVar = bVar.D;
                if (dVar == d.CG) {
                    bfVar.CD(1445804872);
                    bfVar.Z(false);
                    strK = fwVar.K(f56.bb.WhichBanksRowSameAccounts);
                } else if (dVar == d.CF && bVar.H) {
                    bfVar.CD(1445807853);
                    bfVar.Z(false);
                    strK = fwVar.K(f56.bb.WhichBanksRowOldLinkNoAccounts);
                } else {
                    bfVar.CD(1445810025);
                    bfVar.Z(false);
                    strK = fwVar.K(f56.bb.WhichBanksRowAlreadyLinked);
                }
            }
            String str = bVar.C;
            if (str == null || (strV = k33.t.V(str)) == null || k33.t.H(strV)) {
                strV = null;
            }
            if (strV == null) {
                bfVar.CD(1445813625);
                strL = fwVar.L(fv.UnnamedBank, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1445813284);
                bfVar.Z(false);
                strL = strV;
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            final h9.c6 c6Var = (h9.c6) objBV;
            final k51.fj fjVarBD = k51.b4.BD(bfVar);
            final l4.c cVar2 = (l4.c) bfVar.Q(m4.cm.M);
            final List listB43 = b8Var.B43(bVar);
            final boolean z10 = listB43.size() > 1;
            final String strK2 = fwVar.K(f56.bb.WhichBanksRowMenuSpoken);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = d37.b5.D(bfVar);
            }
            final e2.s sVar = (e2.s) objBV2;
            h9.j.C(d5.c7.B.B(nm.BZ(null, bfVar, 1)), i9.k.G(1631147002, new p69.j() { // from class: j82.bf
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
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    h9.bf bfVar2;
                    j6.w wVarC;
                    i9.d dVarG;
                    i9.d dVar2;
                    i9.d dVarG2;
                    j6.w wVar4 = wVar;
                    boolean z11 = z10;
                    k51.fj fjVar = fjVarBD;
                    h9.c6 c6Var2 = c6Var;
                    j6.w wVar5 = wVar2;
                    e2.s sVar2 = sVar;
                    boolean z12 = z;
                    String str2 = strK2;
                    String str3 = strK;
                    List list2 = listB43;
                    b8 b8Var2 = b8Var;
                    j.b bVar2 = bVar;
                    k67.d0 d0Var2 = d0Var;
                    p69.g gVar2 = gVar;
                    l4.c cVar3 = cVar2;
                    fw fwVar2 = fwVar;
                    p69.j jVar2 = jVar;
                    String str4 = strV;
                    String str5 = strL;
                    h9.m mVar2 = (h9.m) obj;
                    if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                        if (z11) {
                            bfVar2 = (h9.bf) mVar2;
                            bfVar2.CD(240765753);
                            wVarC = k56.cr.K(h13.t.J(fjVar.C(((Boolean) c6Var2.getValue()).booleanValue(), bfVar2, 0).TS(wVar5), sVar2, bfVar2, 48, 2), sVar2, (d5.cc) bfVar2.Q(d5.c7.B), z12, str2, new n1.r(6), (p69.b) g51.r.C(bfVar2, false, new j49.dp(c6Var2, (byte) 28)));
                        } else {
                            bfVar2 = (h9.bf) mVar2;
                            bfVar2.CD(-130774753);
                            wVarC = n1.x.C(j6.s.CF, true, (p69.g) g51.r.C(bfVar2, false, new q1((byte) 1)));
                        }
                        bfVar2.Z(false);
                        j6.w wVarTS = wVar4.TS(wVarC);
                        if (str3 == null) {
                            h9.bf bfVar3 = (h9.bf) mVar2;
                            bfVar3.CD(241386000);
                            bfVar3.Z(false);
                            dVarG = null;
                        } else {
                            h9.bf bfVar4 = (h9.bf) mVar2;
                            bfVar4.CD(241386001);
                            dVarG = i9.k.G(-1337103371, new j23.p(str3, (byte) 16), bfVar4);
                            bfVar4.Z(false);
                        }
                        if (z11) {
                            h9.bf bfVar5 = (h9.bf) mVar2;
                            bfVar5.CD(-130756059);
                            dVar2 = i9.k.G(-209743484, new j29.b0(b8Var2, bVar2, fwVar2, (byte) 21), bfVar5);
                            bfVar5.Z(false);
                        } else if (list2.equals(p52.v.S(c.CH))) {
                            h9.bf bfVar6 = (h9.bf) mVar2;
                            bfVar6.CD(-130752687);
                            dVar2 = i9.k.G(-611372947, new j34.r(fwVar2, (byte) 23), bfVar6);
                            bfVar6.Z(false);
                        } else {
                            q14.w wVar6 = b9.B;
                            if (p70.q.H(bVar2.F, p52.v.S(c.CF)) && b8Var2.K1.contains(Integer.valueOf(bVar2.B))) {
                                h9.bf bfVar7 = (h9.bf) mVar2;
                                bfVar7.CD(-131722662);
                                bfVar7.Z(false);
                                dVar2 = j77.ck.B;
                                if (dVar2 == null) {
                                    dVar2 = new i9.d(-126736116, new j6.n((byte) 15), false);
                                    j77.ck.B = dVar2;
                                }
                            } else {
                                h9.bf bfVar8 = (h9.bf) mVar2;
                                bfVar8.CD(241997475);
                                bfVar8.Z(false);
                                dVar2 = null;
                            }
                        }
                        boolean zBooleanValue = ((Boolean) c6Var2.getValue()).booleanValue();
                        if (z11) {
                            h9.bf bfVar9 = (h9.bf) mVar2;
                            bfVar9.CD(242436312);
                            dVarG2 = i9.k.G(-1331543972, new d71.dk(fjVar, list2, fwVar2, b8Var2, bVar2, gVar2, jVar2, c6Var2, (byte) 24), bfVar9);
                            bfVar9.Z(false);
                        } else {
                            h9.bf bfVar10 = (h9.bf) mVar2;
                            bfVar10.CD(243412068);
                            bfVar10.Z(false);
                            dVarG2 = null;
                        }
                        i9.d dVarG3 = i9.k.G(-580602589, new j45.g((byte) 17, bVar2, str4), mVar2);
                        i9.d dVarG4 = i9.k.G(-1147514622, new j23.p(str5, (byte) 17), mVar2);
                        h9.bf bfVar11 = (h9.bf) mVar2;
                        h13.t.B(dVarG3, dVarG4, wVarTS, dVarG, dVar2, 0L, d0Var2, 0.0f, null, 0.0f, 0.0f, null, zBooleanValue, (p69.b) g51.r.C(bfVar11, bfVar11.L(gVar2) | bfVar11.N(cVar3), new j49.d3(c6Var2, gVar2, cVar3, (byte) 27)), dVarG2, bfVar11, 54, 0, 4000);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d68.fw(bVar, b8Var, fwVar, z, d0Var, wVar, wVar2, gVar, jVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152  */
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
    public static final void D(b bVar, h14.fw fwVar, bn0 bn0Var, b31 b31Var, g62.c cVar, p69.g gVar, h9.m mVar, int i) {
        v pVar;
        int i24;
        t tVar;
        fw fwVar2 = bVar.C;
        e4.cz czVar = fwVar.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1417394859);
        int iGM = g51.d.GM(bfVar, gVar, i, g51.d.HJ(bfVar, cVar, i, g51.d.HF(bfVar, b31Var, i, g51.d.BB(bfVar, bn0Var, i, g51.d.V(bfVar, fwVar, i, g51.d.F(bfVar, bVar, i, i))))));
        if (g51.d.J5(bfVar, iGM)) {
            b8 b8VarC = bVar.C();
            bfVar.CD(-611818792);
            j jVar = b8VarC.JX;
            j.b bVar2 = b8VarC.K0;
            d dVar = d.CF;
            c cVar2 = c.CH;
            q qVar = q.CH;
            s sVar = s.CH;
            if (bVar2 != null) {
                if (!bVar2.J || bVar2.G != cVar2) {
                    List list = bVar2.F;
                    if (list.size() <= 1 || !list.contains(cVar2)) {
                        pVar = null;
                        break;
                    }
                    q14.w wVar = b9.B;
                    if (bVar2.D == dVar && bVar2.H) {
                        pVar = null;
                        break;
                    }
                    String str = bVar2.C;
                    pVar = sVar;
                    if (str != null) {
                        pVar = new r(str);
                    }
                } else {
                    pVar = null;
                    break;
                }
            } else if (!b8VarC.B41() || (i24 = jVar.B) <= 0) {
                List list2 = jVar.C;
                if (list2 != null && list2.isEmpty()) {
                    pVar = null;
                    break;
                }
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        pVar = null;
                        break;
                    }
                    j.b bVar3 = (j.b) it.next();
                    List listB43 = b8VarC.B43(bVar3);
                    if (listB43.size() > 1 && listB43.contains(cVar2)) {
                        q14.w wVar2 = b9.B;
                        pVar = qVar;
                        if (bVar3.D != dVar || !bVar3.H) {
                            break;
                        }
                    }
                }
            } else {
                pVar = new p(i24);
            }
            List list3 = jVar.C;
            t tVar2 = t.CH;
            if (list3 != null && list3.isEmpty()) {
                tVar = null;
                break;
            }
            Iterator it2 = list3.iterator();
            do {
                if (!it2.hasNext()) {
                    tVar = null;
                    break;
                }
                tVar = tVar2;
            } while (!((j.b) it2.next()).K);
            List listC0 = p52.t.C0(new v[]{pVar, tVar});
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) listC0;
            int size = arrayList2.size();
            int i39 = 0;
            while (i39 < size) {
                Object obj = arrayList2.get(i39);
                i39++;
                v vVar = (v) obj;
                String strL = null;
                if (vVar instanceof p) {
                    bfVar.CD(1169010333);
                    bfVar.Z(false);
                    j78.c9 c9VarN = fwVar2.N();
                    if (c9VarN != null) {
                        strL = c9VarN.D(j78.c8.KD, ((p) vVar).B);
                    }
                } else {
                    boolean z = vVar instanceof r;
                    f56.bb bbVar = f56.bb.WhichBanksSwitchHintOneUnnamed;
                    if (z) {
                        bfVar.CD(1169087058);
                        bfVar.Z(false);
                        String strBJ = nm.BJ(((r) vVar).B);
                        if (strBJ == null) {
                            strL = fwVar2.K(bbVar);
                        } else {
                            j78.c9 c9VarN2 = fwVar2.N();
                            strL = c9VarN2 != null ? c9VarN2.G(j78.c8.KC, strBJ) : null;
                            if (strL == null) {
                                strL = fwVar2.K(bbVar);
                            }
                        }
                    } else if (p70.q.H(vVar, sVar)) {
                        bfVar.CD(-1763396992);
                        bfVar.Z(false);
                        strL = fwVar2.K(bbVar);
                    } else if (p70.q.H(vVar, qVar)) {
                        bfVar.CD(-1763393830);
                        bfVar.Z(false);
                        strL = fwVar2.K(f56.bb.WhichBanksSwitchHintList);
                    } else {
                        if (!p70.q.H(vVar, tVar2)) {
                            throw d37.b5.W(-1763407072, false, bfVar);
                        }
                        bfVar.CD(-1763390768);
                        strL = fwVar2.L(fv.SwitchSavedNote, bfVar);
                        bfVar.Z(false);
                    }
                }
                if (strL != null) {
                    arrayList.add(strL);
                }
            }
            bfVar.Z(false);
            k67.d0 d0Var = new k67.d0(czVar, e4.q.C(0.0f, 8.0f, 1));
            d5.dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h0.ct.M(-1, bfVar);
            }
            h9.cf cfVar2 = (h9.cf) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar3 = (h9.cf) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV4);
            }
            h9.c6 c6Var = (h9.c6) objBV4;
            zl.C(bn0Var, z7.d.R("bank-question-row-", cfVar2.N()), cfVar.N(), null, false, ((Boolean) c6Var.getValue()).booleanValue() ? "cancel" : null, (p69.g) g51.r.C(bfVar, g51.r.D(iGM, 131072), new j80.bm((Object) gVar, (Object) cfVar3, (Object) cfVar, (byte) 2)), bfVar, (iGM >> 6) & 14, 12);
            h9.j.J(p51.b2.B, (p69.g) g51.r.C(bfVar, g51.r.D(iGM, 131072), new h39.t(gVar, (byte) 24)), bfVar);
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = bf5.F(bfVar);
            }
            b31 b31Var2 = (b31) objBV5;
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = bf5.F(bfVar);
            }
            b31 b31Var3 = (b31) objBV6;
            bn6.B(dlVarB0, b31Var2, b31Var, cfVar3.N() == cfVar.N(), bn0Var, true, false, true, b31Var3, bfVar, ((iGM >> 3) & 896) | 12780096 | ((iGM << 6) & 57344) | 134217728, 64);
            int i100 = 0;
            g51.h.B(bfVar, e4.q.BB(d5.t.B7(k56.b.B3(b31Var2.C.TS(bn0Var.B2(cVar)), dlVarB0), dlVarB0, false, null, false, 14), 0.0f, fwVar.D, 0.0f, 0.0f, 13), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            j6.s sVar2 = j6.s.CF;
            if (bVar2 != null) {
                bfVar.CD(-814634719);
                jh.C(e4.q.B8(sVar2, D, 0.0f, 2), 0.0f, null, null, null, null, 0, i9.k.G(1242999195, new h23.p(b8VarC, bVar2, arrayList, b31Var3, bVar, (byte) 21), bfVar), bfVar, 3126, 384, 4084);
                if (arrayList.isEmpty()) {
                    bfVar.CD(389437072);
                    h0.ct.B6(sVar2, G, bfVar, false);
                } else {
                    bfVar.CD(-812305565);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-812260088);
                List list4 = b8VarC.JX.C;
                for (Object obj2 : list4) {
                    int i101 = i100 + 1;
                    if (i100 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    j.b bVar4 = (j.b) obj2;
                    boolean z8 = bVar.D() == null;
                    j6.w wVar3 = sVar2;
                    if (arrayList.isEmpty() && i100 == p52.v.R(list4)) {
                        wVar3 = b31Var3.C;
                    }
                    C(bVar4, b8VarC, fwVar2, z8, d0Var, wVar3, bn0Var.BC("bank-question-row-" + bVar4.B), (p69.g) g51.r.C(bfVar, bfVar.N(bVar4), new j24.c2(bVar4, cfVar2, c6Var, cfVar, (byte) 17)), (p69.j) g51.r.C(bfVar, g51.r.D(iGM, 131076) | bfVar.N(bVar4), new j29.b0((Object) gVar, (Object) bVar, (Object) bVar4, (byte) 20)), bfVar, 72);
                    i100 = i101;
                }
                bfVar.Z(false);
            }
            if (arrayList.isEmpty()) {
                bfVar.CD(-810906845);
                bfVar.Z(false);
            } else {
                bfVar.CD(-811115692);
                String strC9 = p52.b2.C9(arrayList, "\n\n", null, null, null, 62);
                j93.b3 b3Var = j93.b4.B;
                kt.C(strC9, e4.q.B8(e4.q.B5(b31Var3.C, czVar), 0.0f, 12.0f, 1), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 131064);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j32.b8((byte) 14, i, bVar, fwVar, bn0Var, b31Var, cVar, gVar);
        }
    }

    public static final void F(b bVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(744713480);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            String strL = bVar.C.L(fv.Sending, bfVar);
            g98.d dVar = g98.d.F.LB;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b5, bfVar);
            if (bVar.D() == null) {
                strL = null;
            }
            String str = strL;
            h14.f4.B.F(dVar, strS, wVar, null, false, null, str, null, null, null, null, (p69.b) g51.r.C(bfVar, g51.r.D(iB5, 4), new bc_(bVar, (byte) 3)), bfVar, (iB5 << 3) & 896, 384, 1976);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h5(bVar, wVar, i, (byte) 9);
        }
    }

    public static final void G(b bVar, h14.fw fwVar, b31 b31Var, k61.cp cpVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1856555119);
        int iHF = g51.d.HF(bfVar, cpVar, i, g51.d.HB(bfVar, b31Var, i, g51.d.V(bfVar, fwVar, i, g51.d.F(bfVar, bVar, i, i))));
        if (g51.d.JC(bfVar, iHF)) {
            h14.dv.D(fwVar, b31Var.C, 0.0f, 0.0f, i9.k.G(1389864565, new j45.g((Object) bVar, (Object) cpVar, (byte) 16), bfVar), bfVar, ((iHF >> 3) & 14) | 24576, 12);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j35.k((Object) bVar, (Object) fwVar, (Object) b31Var, (Object) cpVar, i, (byte) 18);
        }
    }

    public static final void H(c cVar, fw fwVar, h9.m mVar, int i) {
        fv fvVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1864995594);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(cVar.ordinal()) ? 4 : 2) | i;
        }
        if (g51.d.J6(bfVar, g51.d.V(bfVar, fwVar, i, i24))) {
            g51.h.B(bfVar, j6.s.CF, e4.dc.B(new e4.m(4.0f, true, new f62.bs((byte) 9)), j6.c.JZ, bfVar, 54));
            int iOrdinal = cVar.ordinal();
            if (iOrdinal != 2) {
                fvVar = iOrdinal != 3 ? fv.Keep : fv.Switch;
            } else {
                fvVar = fv.KeepBoth;
            }
            String strL = fwVar.L(fvVar, bfVar);
            j93.b3 b3Var = j93.b4.B;
            kt.C(strL, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 131066);
            g98.j.D(g98.d.F.BS, null, null, g98.l.CH, j93.b4.B(bfVar).B.BQ(), bfVar, 3120, 4);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h5(cVar, fwVar, i, (byte) 11);
        }
    }

    public static final void J(b7 b7Var, fw fwVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-635234731);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.V(bfVar, fwVar, i, g51.d.H4(bfVar, b7Var, i, i)));
        if (!g51.d.JF(bfVar, iBN)) {
            bfVar.C4();
        } else if (b7Var instanceof b1) {
            bfVar.CD(-651745036);
            d5.dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = new kj();
                bfVar.CQ(objBV);
            }
            kj kjVar = (kj) objBV;
            float fD = o6.k.D(k67.bc_.BP(bfVar));
            boolean Z = k56.cr.Z(dlVarB0);
            j6.s sVar = j6.s.CF;
            j6.w wVarBB = sVar;
            if (Z) {
                wVarBB = k56.b.BB(sVar, dlVarB0);
            }
            j6.w wVarF = kn.F(e4.dn.M(sVar, 0.0f, ((o6.h) p76.v.P(new o6.h((fD - C) + 0.0f), new o6.h((fD / 4.0f) + 0.0f), new o6.h((fD / 2.0f) + 0.0f))).CF, 1).TS(wVarBB), dlVarB0, 0, true, kjVar, null, 0.0f, false, false, 0, bfVar, 36224, 496);
            float f = p8.C;
            g51.h.B(bfVar, e4.q.B8(d5.t.B7(mb.H(k56.cr.BL(wVarF, f, 0.0f, f, 0.0f, 10), dlVarB0, 0.0f, 0.0f, 14), dlVarB0, k56.cr.Z(dlVarB0), null, false, 12).TS(wVarBB), f, 0.0f, 2), e4.z.D(j6.c.CF, false));
            bj0.S((iBN >> 3) & 112, 0, bfVar, wVar, M(b7Var, fwVar, true, bfVar, (iBN & 14) | 384 | (iBN & 112)));
            bfVar.Z(true);
            bfVar.Z(false);
        } else {
            if (!b7Var.equals(b2.CH) && !(b7Var instanceof b3) && !(b7Var instanceof b4) && !b7Var.equals(b5.CH) && !b7Var.equals(b0.CH) && !b7Var.equals(b6.CH)) {
                throw d37.b5.W(-575214958, false, bfVar);
            }
            bfVar.CD(-575149798);
            bj0.S((iBN >> 3) & 112, 0, bfVar, wVar, M(b7Var, fwVar, true, bfVar, (iBN & 14) | 384 | (iBN & 112)));
            bfVar.Z(false);
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new gm(b7Var, fwVar, i, false, wVar, (byte) 11);
        }
    }

    public static final void K(String str, k61.cp cpVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(652402421);
        int iH7 = g51.d.H7(bfVar, cpVar, i, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
            z9.x lifecycle = k44.q.B(bfVar).getLifecycle();
            Object objBV = bfVar.BV();
            Object obj = objBV;
            if (objBV == h9.l.B) {
                String[] strArr = {str};
                bfVar.CQ(strArr);
                obj = strArr;
            }
            String[] strArr2 = (String[]) obj;
            boolean zL = bfVar.L(dtVar) | g51.r.D(iH7, 4) | bfVar.N(strArr2) | bfVar.L(hVarBJ);
            boolean z = true;
            if ((iH7 & 112) != 32 && ((iH7 & 64) == 0 || !bfVar.N(cpVar))) {
                z = false;
            }
            h9.j.L(bfVar, str, (p69.j) g51.r.C(bfVar, z | zL | bfVar.N(lifecycle), new d37.cb((byte) 24, (Serializable) str, (Object) strArr2, (Object) hVarBJ, (Object) dtVar, (Object) cpVar, (Object) lifecycle)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h5(str, cpVar, i, (byte) 10);
        }
    }

    public static final void L(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(232774598);
        int iG5 = g51.d.G5(bfVar, bVar, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
            l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iG5, 4) | bfVar.N(cVar) | bfVar.L(hVarBJ) | bfVar.L(dtVar), new i54.z((Object) cVar, (Object) hVarBJ, (Object) bVar, (Object) dtVar, (byte) 14)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g45.t(bVar, false, i, (byte) 29);
        }
    }

    public static final String M(b7 b7Var, fw fwVar, boolean z, h9.m mVar, int i) {
        j78.c9 c9VarN;
        boolean z8 = b7Var instanceof b1;
        fv fvVar = fv.TitleAlreadyLinkedUnnamed;
        String strD = null;
        if (z8) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-703426645);
            b1 b1Var = (b1) b7Var;
            String strBJ = nm.BJ(b1Var.B);
            if (strBJ != null) {
                if (!z) {
                    strBJ = b1Var.B;
                }
                if (strBJ != null && (c9VarN = fwVar.N()) != null) {
                    strD = c9VarN.G(j78.c8.K6, strBJ);
                }
            }
            if (strD == null) {
                bfVar.CD(1224238527);
                strD = fwVar.L(fvVar, bfVar);
            } else {
                bfVar.CD(1224234807);
            }
            bfVar.Z(false);
            bfVar.Z(false);
            return strD;
        }
        if (b7Var.equals(b2.CH)) {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(1224241631);
            String strL = fwVar.L(fvVar, bfVar2);
            bfVar2.Z(false);
            return strL;
        }
        if (b7Var instanceof b3) {
            h9.bf bfVar3 = (h9.bf) mVar;
            bfVar3.CD(-703126968);
            j78.c9 c9VarN2 = fwVar.N();
            strD = c9VarN2 != null ? c9VarN2.D(j78.c8.K7, ((b3) b7Var).B) : null;
            if (strD == null) {
                strD = d37.b5.Q(bfVar3, 1224245714, R.string._0_resource_name_obfuscated_res_0x7f14255d, bfVar3, false);
            } else {
                bfVar3.CD(1224244474);
                bfVar3.Z(false);
            }
            bfVar3.Z(false);
            return strD;
        }
        if (b7Var instanceof b4) {
            h9.bf bfVar4 = (h9.bf) mVar;
            bfVar4.CD(-702981144);
            j78.c9 c9VarN3 = fwVar.N();
            strD = c9VarN3 != null ? c9VarN3.D(j78.c8.K8, ((b4) b7Var).B) : null;
            if (strD == null) {
                strD = d37.b5.Q(bfVar4, 1224250418, R.string._0_resource_name_obfuscated_res_0x7f14255d, bfVar4, false);
            } else {
                bfVar4.CD(1224249178);
                bfVar4.Z(false);
            }
            bfVar4.Z(false);
            return strD;
        }
        if (b7Var.equals(b5.CH)) {
            h9.bf bfVar5 = (h9.bf) mVar;
            bfVar5.CD(1224253649);
            String strL2 = fwVar.L(fv.TitleNoRoom, bfVar5);
            bfVar5.Z(false);
            return strL2;
        }
        if (b7Var.equals(b0.CH)) {
            h9.bf bfVar6 = (h9.bf) mVar;
            bfVar6.CD(1224256187);
            String strL3 = fwVar.L(fv.TitleAllAlreadyLinked, bfVar6);
            bfVar6.Z(false);
            return strL3;
        }
        if (!b7Var.equals(b6.CH)) {
            throw d37.b5.W(1224228955, false, (h9.bf) mVar);
        }
        h9.bf bfVar7 = (h9.bf) mVar;
        bfVar7.CD(1224258837);
        String strL4 = fwVar.L(fv.TitleNothingNew, bfVar7);
        bfVar7.Z(false);
        return strL4;
    }
}
