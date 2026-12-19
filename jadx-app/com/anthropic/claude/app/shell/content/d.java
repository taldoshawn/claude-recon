package com.anthropic.claude.app.shell.content;

import c78.fh;
import com.anthropic.claude.app.shell.content.CoworkDetail;
import com.anthropic.claude.app.shell.content.CoworkScheduledTaskHistory;
import com.anthropic.claude.app.shell.content.CoworkScheduledTaskRuns;
import com.anthropic.claude.app.shell.content.CoworkScheduledTasks;
import com.anthropic.router.model.Destination;
import d37.d6;
import d37.dl;
import d37.n;
import d52.cn;
import d54.kl;
import d54.v2;
import d54.vb;
import d55.c4;
import d55.ds;
import d55.f1;
import d55.ff;
import d55.h2;
import d55.h4;
import d55.h5;
import d55.h8;
import d55.h9;
import d55.hb;
import d55.hg;
import d55.lc;
import d98.b55;
import d98.dg3;
import f16.b49;
import f23.bl;
import f34.q8;
import g51.r;
import h9.bf;
import h9.c6;
import h9.ct;
import h9.m;
import j6.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import k58.b5;
import k58.bb;
import k58.cm;
import k58.d4;
import k58.dm;
import l04.b7;
import l04.c7;
import l04.cp;
import l04.d0;
import l04.db;
import l04.fd;
import l04.fq;
import p51.p;
import p52.b9;
import p52.v;
import p70.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final p B = p51.j.D(new v2((byte) 24));

    /* JADX WARN: Code duplicated, block: B:17:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    public static final void B(final bb bbVar, final CoworkDetail.CoworkScheduledTask coworkScheduledTask, final w wVar, m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(515788426);
        int iBB = g51.d.BB(bfVar, wVar, i, g51.d.H7(bfVar, coworkScheduledTask, i, g51.d.F(bfVar, bbVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            d6 d6Var = (d6) g17.b.C(d6.class, bfVar);
            int i24 = iBB & 14;
            if (d4.C(bbVar, ((g20.b) g17.b.C(g20.b.class, bfVar)).F().B(), null, null, bfVar, i24, 6)) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 1;
                jVar = new p69.j() { // from class: d55.h0
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        j6.w wVar2 = wVar;
                        CoworkDetail.CoworkScheduledTask coworkScheduledTask2 = coworkScheduledTask;
                        k58.bb bbVar2 = bbVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                com.anthropic.claude.app.shell.content.d.B(bbVar2, coworkScheduledTask2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                            default:
                                com.anthropic.claude.app.shell.content.d.B(bbVar2, coworkScheduledTask2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                String str = coworkScheduledTask.B;
                String str2 = coworkScheduledTask.C;
                final byte b44 = 1;
                final byte b56 = 0;
                k41.c cVarC = bbVar.C(null, bfVar, (iBB << 3) & 112, 1);
                boolean zD = d6Var.C.D();
                p69.g gVarN = N(bbVar, d6Var, bfVar, i24 | 64, 2);
                boolean z10 = !((Boolean) bfVar.Q(b5.L)).booleanValue();
                p69.g gVarM = M(bbVar, bfVar, i24);
                p69.j jVarP = P(bbVar, false, bfVar, i24 | 48);
                boolean zD2 = r.D(iBB, 4);
                int i39 = iBB & 112;
                if (i39 != 32) {
                    z = false;
                    if ((iBB & 64) != 0 && bfVar.N(coworkScheduledTask)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                p69.b bVar = (p69.b) r.C(bfVar, z | zD2, new p69.b() { // from class: d55.gz
                    @Override // p69.b
                    public final Object invoke() {
                        byte b78 = b56;
                        p51.b2 b2Var = p51.b2.B;
                        CoworkDetail.CoworkScheduledTask coworkScheduledTask2 = coworkScheduledTask;
                        k58.bb bbVar2 = bbVar;
                        switch (b78) {
                            case 0:
                                bbVar2.L.invoke(new l04.d6((Destination) new CoworkDetail.CoworkScheduledTaskHistory(coworkScheduledTask2.B), (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022));
                                break;
                            default:
                                com.anthropic.claude.app.shell.content.d.J(bbVar2, coworkScheduledTask2.B);
                                break;
                        }
                        return b2Var;
                    }
                });
                boolean zD3 = r.D(iBB, 4);
                if (i39 != 32) {
                    z8 = false;
                    if ((iBB & 64) != 0 && bfVar.N(coworkScheduledTask)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                p69.b bVar2 = (p69.b) r.C(bfVar, z8 | zD3, new p69.b() { // from class: d55.gz
                    @Override // p69.b
                    public final Object invoke() {
                        byte b78 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        CoworkDetail.CoworkScheduledTask coworkScheduledTask2 = coworkScheduledTask;
                        k58.bb bbVar2 = bbVar;
                        switch (b78) {
                            case 0:
                                bbVar2.L.invoke(new l04.d6((Destination) new CoworkDetail.CoworkScheduledTaskHistory(coworkScheduledTask2.B), (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022));
                                break;
                            default:
                                com.anthropic.claude.app.shell.content.d.J(bbVar2, coworkScheduledTask2.B);
                                break;
                        }
                        return b2Var;
                    }
                });
                k41.c cVar = k41.c.J;
                b49.C(str, str2, cVarC, null, false, zD, gVarN, bVar, bVar2, jVarP, wVar, z10, gVarM, null, null, null, bfVar, 27648, (iBB >> 6) & 14, 57344);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 0;
            jVar = new p69.j() { // from class: d55.h0
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i310 = i;
                    j6.w wVar2 = wVar;
                    CoworkDetail.CoworkScheduledTask coworkScheduledTask2 = coworkScheduledTask;
                    k58.bb bbVar2 = bbVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.app.shell.content.d.B(bbVar2, coworkScheduledTask2, wVar2, mVar2, h9.j.C2(i310 | 1));
                            break;
                        default:
                            com.anthropic.claude.app.shell.content.d.B(bbVar2, coworkScheduledTask2, wVar2, mVar2, h9.j.C2(i310 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    public static final void C(final bb bbVar, final CoworkScheduledTaskHistory coworkScheduledTaskHistory, final w wVar, m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z;
        l04.bb bbVarB38;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1955135058);
        int iBB = g51.d.BB(bfVar, wVar, i, g51.d.H7(bfVar, coworkScheduledTaskHistory, i, g51.d.F(bfVar, bbVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            d6 d6Var = (d6) g17.b.C(d6.class, bfVar);
            int i24 = iBB & 14;
            Destination destination = null;
            if (d4.C(bbVar, ((g20.b) g17.b.C(g20.b.class, bfVar)).F().B(), null, null, bfVar, i24, 6)) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d55.h6
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        j6.w wVar2 = wVar;
                        CoworkScheduledTaskHistory coworkScheduledTaskHistory2 = coworkScheduledTaskHistory;
                        k58.bb bbVar2 = bbVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                com.anthropic.claude.app.shell.content.d.C(bbVar2, coworkScheduledTaskHistory2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                            default:
                                com.anthropic.claude.app.shell.content.d.C(bbVar2, coworkScheduledTaskHistory2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                List listF = ds.F(bfVar);
                dg3 dg3Var = (dg3) g17.b.C(dg3.class, bfVar);
                cm cmVarK = b5.K(bbVar, (c7) g17.b.C(c7.class, bfVar), bfVar, iBB & 14);
                if (cmVarK != null && (bbVarB38 = cmVarK.B38()) != null) {
                    destination = bbVarB38.C;
                }
                String strH = dm.H(destination, listF);
                String str = coworkScheduledTaskHistory.B;
                k41.c cVarC = bbVar.C(null, bfVar, (iBB << 3) & 112, 1);
                String strD = destination != null ? c4.D(destination) : null;
                if (kl.B5(destination) == null) {
                    z = kl.B3(destination, d6Var.D, dg3Var);
                }
                boolean zD = d6Var.C.D();
                p69.g gVarN = N(bbVar, d6Var, bfVar, i24 | 64, 2);
                boolean z8 = !((Boolean) bfVar.Q(b5.L)).booleanValue();
                k41.c cVar = k41.c.J;
                b49.B(str, cVarC, strH, z, zD, gVarN, wVar, z8, strH, strD, bfVar, (iBB << 12) & 3670016, 0);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d55.h6
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    j6.w wVar2 = wVar;
                    CoworkScheduledTaskHistory coworkScheduledTaskHistory2 = coworkScheduledTaskHistory;
                    k58.bb bbVar2 = bbVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.app.shell.content.d.C(bbVar2, coworkScheduledTaskHistory2, wVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            com.anthropic.claude.app.shell.content.d.C(bbVar2, coworkScheduledTaskHistory2, wVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(final bb bbVar, final CoworkDetail.CoworkScheduledTaskHistory coworkScheduledTaskHistory, final w wVar, m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(1825212509);
        int iBB = g51.d.BB(bfVar, wVar, i, g51.d.H7(bfVar, coworkScheduledTaskHistory, i, g51.d.F(bfVar, bbVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            d6 d6Var = (d6) g17.b.C(d6.class, bfVar);
            int i24 = iBB & 14;
            if (d4.C(bbVar, ((g20.b) g17.b.C(g20.b.class, bfVar)).F().B(), null, null, bfVar, i24, 6)) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d55.h7
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        j6.w wVar2 = wVar;
                        CoworkDetail.CoworkScheduledTaskHistory coworkScheduledTaskHistory2 = coworkScheduledTaskHistory;
                        k58.bb bbVar2 = bbVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                com.anthropic.claude.app.shell.content.d.D(bbVar2, coworkScheduledTaskHistory2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                            default:
                                com.anthropic.claude.app.shell.content.d.D(bbVar2, coworkScheduledTaskHistory2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                String str = coworkScheduledTaskHistory.B;
                k41.c cVarC = bbVar.C(null, bfVar, (iBB << 3) & 112, 1);
                boolean zD = d6Var.C.D();
                p69.g gVarN = N(bbVar, d6Var, bfVar, i24 | 64, 2);
                boolean z = !((Boolean) bfVar.Q(b5.L)).booleanValue();
                k41.c cVar = k41.c.J;
                b49.B(str, cVarC, null, false, zD, gVarN, wVar, z, null, null, bfVar, ((iBB << 12) & 3670016) | 3456, 768);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d55.h7
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    j6.w wVar2 = wVar;
                    CoworkDetail.CoworkScheduledTaskHistory coworkScheduledTaskHistory2 = coworkScheduledTaskHistory;
                    k58.bb bbVar2 = bbVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.app.shell.content.d.D(bbVar2, coworkScheduledTaskHistory2, wVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            com.anthropic.claude.app.shell.content.d.D(bbVar2, coworkScheduledTaskHistory2, wVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:37:0x0146  */
    /* JADX WARN: Code duplicated, block: B:44:0x016e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0191  */
    public static final void F(final bb bbVar, final CoworkScheduledTaskRuns coworkScheduledTaskRuns, final w wVar, m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z;
        boolean z8;
        boolean z10;
        l04.bb bbVarB38;
        bf bfVar = (bf) mVar;
        bfVar.CG(1806368394);
        int iBB = g51.d.BB(bfVar, wVar, i, g51.d.H7(bfVar, coworkScheduledTaskRuns, i, g51.d.F(bfVar, bbVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            d6 d6Var = (d6) g17.b.C(d6.class, bfVar);
            n nVar = (n) g17.b.C(n.class, bfVar);
            int i24 = iBB & 14;
            Destination destination = null;
            if (d4.C(bbVar, ((g20.b) g17.b.C(g20.b.class, bfVar)).F().B(), null, null, bfVar, i24, 6)) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d55.h3
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        j6.w wVar2 = wVar;
                        CoworkScheduledTaskRuns coworkScheduledTaskRuns2 = coworkScheduledTaskRuns;
                        k58.bb bbVar2 = bbVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                com.anthropic.claude.app.shell.content.d.F(bbVar2, coworkScheduledTaskRuns2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                            default:
                                com.anthropic.claude.app.shell.content.d.F(bbVar2, coworkScheduledTaskRuns2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                List listF = ds.F(bfVar);
                dg3 dg3Var = (dg3) g17.b.C(dg3.class, bfVar);
                cm cmVarK = b5.K(bbVar, (c7) g17.b.C(c7.class, bfVar), bfVar, iBB & 14);
                if (cmVarK != null && (bbVarB38 = cmVarK.B38()) != null) {
                    destination = bbVarB38.C;
                }
                c7 c7Var = (c7) g17.b.C(c7.class, bfVar);
                boolean zJ = bb.J(bfVar);
                String strH = dm.H(destination, listF);
                p69.b bVarBF = j82.g.BF(bbVar, bfVar, i24);
                String str = coworkScheduledTaskRuns.B;
                String str2 = coworkScheduledTaskRuns.C;
                k41.c cVarC = bbVar.C(null, bfVar, (iBB << 3) & 112, 1);
                String strD = destination != null ? c4.D(destination) : null;
                if (kl.B5(destination) == null) {
                    z = kl.B3(destination, d6Var.D, dg3Var);
                }
                boolean zD = d6Var.C.D();
                int i39 = i24 | 64;
                p69.g gVarN = N(bbVar, d6Var, bfVar, i39, 2);
                boolean z11 = !((Boolean) bfVar.Q(b5.L)).booleanValue();
                p69.g gVarM = M(bbVar, bfVar, i24);
                p69.j jVarP = P(bbVar, true, bfVar, i24 | 48);
                bfVar.CD(753316043);
                int i100 = i39 & 14;
                p69.g gVarN2 = N(bbVar, d6Var, bfVar, i100 | 448, 0);
                p69.b bVarBC = j82.g.BC(bfVar);
                boolean z12 = true;
                if (((i100 ^ 6) <= 4 || !bfVar.L(bbVar)) && (i39 & 6) != 4) {
                    z12 = false;
                }
                p69.g gVar = (p69.g) r.C(bfVar, bfVar.L(bVarBC) | z12 | bfVar.L(gVarN2), new b61.g((Object) bbVar, (Object) bVarBC, gVarN2, (byte) 28));
                if (i45.c.B1(bbVar, bfVar, i24) && d6Var.D.G()) {
                    g21.k kVar = nVar.B;
                    d37.k.C.getClass();
                    if (!g21.p.C(kVar, d37.k.D4())) {
                        gVar = null;
                    }
                } else {
                    gVar = null;
                }
                bfVar.Z(false);
                boolean zJ2 = bfVar.J(c7Var.ordinal()) | r.D(iBB, 4) | bfVar.M(zJ);
                int i101 = iBB & 112;
                if (i101 != 32) {
                    z8 = false;
                    if ((iBB & 64) != 0 && bfVar.N(coworkScheduledTaskRuns)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                p69.b bVar = (p69.b) r.C(bfVar, zJ2 | z8, new cn((Object) bbVar, zJ, (Object) c7Var, (Object) coworkScheduledTaskRuns, (byte) 8));
                boolean zL = bfVar.L(bVarBF);
                if (i101 != 32) {
                    z10 = false;
                    if ((iBB & 64) != 0 && bfVar.N(coworkScheduledTaskRuns)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                p69.b bVar2 = (p69.b) r.C(bfVar, r.D(iBB, 4) | z10 | zL, new vb(bVarBF, bbVar, coworkScheduledTaskRuns, (byte) 22));
                k41.c cVar = k41.c.J;
                b49.C(str, str2, cVarC, strH, z, zD, gVarN, bVar, bVar2, jVarP, wVar, z11, gVarM, strH, strD, gVar, bfVar, 0, (iBB >> 6) & 14, 0);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d55.h3
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i310 = i;
                    j6.w wVar2 = wVar;
                    CoworkScheduledTaskRuns coworkScheduledTaskRuns2 = coworkScheduledTaskRuns;
                    k58.bb bbVar2 = bbVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.app.shell.content.d.F(bbVar2, coworkScheduledTaskRuns2, wVar2, mVar2, h9.j.C2(i310 | 1));
                            break;
                        default:
                            com.anthropic.claude.app.shell.content.d.F(bbVar2, coworkScheduledTaskRuns2, wVar2, mVar2, h9.j.C2(i310 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void G(final bb bbVar, final CoworkScheduledTasks coworkScheduledTasks, final w wVar, m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-455487504);
        int iBB = g51.d.BB(bfVar, wVar, i, g51.d.H7(bfVar, coworkScheduledTasks, i, g51.d.F(bfVar, bbVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            int i24 = iBB & 14;
            if (d4.C(bbVar, ((g20.b) g17.b.C(g20.b.class, bfVar)).F().B(), null, null, bfVar, i24, 6)) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d55.h1
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        j6.w wVar2 = wVar;
                        CoworkScheduledTasks coworkScheduledTasks2 = coworkScheduledTasks;
                        k58.bb bbVar2 = bbVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                com.anthropic.claude.app.shell.content.d.G(bbVar2, coworkScheduledTasks2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                            default:
                                com.anthropic.claude.app.shell.content.d.G(bbVar2, coworkScheduledTasks2, wVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                b55 b55Var = (b55) g17.b.C(b55.class, bfVar);
                boolean zB1 = i45.c.B1(bbVar, bfVar, i24);
                boolean zH = q.H(d4.D(bbVar, bfVar, i24), lc.CH);
                p69.g gVarBG = j82.g.BG(bbVar, bfVar, i24);
                c75.h hVar = coworkScheduledTasks.B;
                byte b44 = 0;
                k41.c cVarC = bbVar.C(null, bfVar, (iBB << 3) & 112, 1);
                p69.g gVar = (p69.g) r.C(bfVar, r.D(iBB, 4) | bfVar.N(b55Var), new h2(bbVar, b55Var, b44));
                if (zB1 || zH) {
                    gVar = null;
                }
                p69.g gVarB0 = j69.l.B0(bbVar, gVarBG, bfVar, i24);
                String strBH = j82.g.BH(bbVar, bfVar, i24);
                boolean zL = bfVar.L(gVarBG);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = new h9(gVarBG, b44);
                    bfVar.CQ(objBV);
                }
                k41.c cVar = k41.c.J;
                b49.F(hVar, cVarC, (p69.j) objBV, gVar, wVar, true, gVarB0, strBH, null, bfVar, 196608 | ((iBB << 6) & 57344));
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar = new p69.j() { // from class: d55.h1
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    j6.w wVar2 = wVar;
                    CoworkScheduledTasks coworkScheduledTasks2 = coworkScheduledTasks;
                    k58.bb bbVar2 = bbVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.app.shell.content.d.G(bbVar2, coworkScheduledTasks2, wVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            com.anthropic.claude.app.shell.content.d.G(bbVar2, coworkScheduledTasks2, wVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void H(bb bbVar, w wVar, m mVar, int i) {
        ct ctVarB5;
        h4 h4Var;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1535853011);
        int iV = g51.d.V(bfVar, wVar, i, g51.d.F(bfVar, bbVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            g20.b bVar = (g20.b) g17.b.C(g20.b.class, bfVar);
            byte b = 0;
            if (bVar.F().B()) {
                b55 b55Var = (b55) g17.b.C(b55.class, bfVar);
                q8 q8Var = (q8) g17.b.C(q8.class, bfVar);
                boolean zH = q.H(d4.D(bbVar, bfVar, iV & 14), lc.CH);
                p69.g gVar = (p69.g) r.C(bfVar, r.D(iV, 4) | bfVar.N(q8Var) | bfVar.N(b55Var), new h5(bbVar, q8Var, b55Var, b));
                if (bVar.F() != fh.CF || zH) {
                    gVar = null;
                }
                b49.G(gVar, wVar, null, bfVar, iV & 112);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    h4Var = new h4(bbVar, wVar, i, b);
                }
            }
            ctVarB5.F = h4Var;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            h4Var = new h4(bbVar, wVar, i, (byte) 1);
            ctVarB5.F = h4Var;
        }
    }

    public static final void J(bb bbVar, String str) {
        Iterator it = v.T(new CoworkScheduledTaskHistory(str), new CoworkScheduledTaskRuns(str, ""), new CoworkDetail.CoworkScheduledTaskHistory(str), new CoworkDetail.CoworkScheduledTask(str, "")).iterator();
        while (it.hasNext()) {
            bbVar.B.J(new db((Destination) it.next()));
        }
    }

    public static final boolean K(g20.b bVar) {
        List listT = v.T(d01.c.DRAMATIC_SHRIMP, d01.c.MARBLE_HERON, d01.c.CHAT);
        if (listT.isEmpty()) {
            return false;
        }
        Iterator it = listT.iterator();
        while (it.hasNext()) {
            if (dl.H(bVar, (d01.c) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final fd L(Destination destination, d0 d0Var) {
        hg hgVar = hg.B;
        return new fd("coworkRemote", v.S(destination), d0Var, 120);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0034  */
    public static final p69.g M(bb bbVar, m mVar, int i) {
        boolean z;
        d6 d6Var = (d6) g17.b.C(d6.class, mVar);
        i88.h hVar = (i88.h) g17.b.C(i88.h.class, mVar);
        int i24 = i & 14;
        p69.g gVarM = ff.M(bbVar, new bl(12), mVar, i24);
        k54.k kVarD = k54.l.D(mVar);
        if ((i24 ^ 6) <= 4 || !((bf) mVar).L(bbVar)) {
            z = (i & 6) == 4;
        }
        bf bfVar = (bf) mVar;
        boolean zL = bfVar.L(kVarD) | bfVar.L(d6Var) | z | bfVar.L(hVar) | bfVar.L(gVarM);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new f1(d6Var, hVar, gVarM, bbVar, kVarD, (byte) 2);
            bfVar.CQ(objBV);
        }
        return (p69.g) objBV;
    }

    public static final p69.g N(bb bbVar, d6 d6Var, m mVar, int i, int i24) {
        boolean z = (i24 & 2) == 0;
        f86.r rVar = (f86.r) g17.b.C(f86.r.class, mVar);
        b55 b55Var = (b55) g17.b.C(b55.class, mVar);
        List listF = ds.F(mVar);
        c7 c7Var = (c7) g17.b.C(c7.class, mVar);
        c6 c6VarBS = h9.j.BS(Boolean.valueOf(bb.J(mVar)), mVar);
        boolean z8 = true;
        if ((((i & 14) ^ 6) <= 4 || !((bf) mVar).L(bbVar)) && (i & 6) != 4) {
            z8 = false;
        }
        boolean z10 = true;
        if ((((i & 112) ^ 48) <= 32 || !((bf) mVar).L(d6Var)) && (i & 48) != 32) {
            z10 = false;
        }
        bf bfVar = (bf) mVar;
        boolean zJ = bfVar.J(c7Var.ordinal()) | bfVar.L(rVar) | z10 | z8 | bfVar.L(b55Var) | bfVar.L(listF);
        Object objBV = bfVar.BV();
        if (zJ || objBV == h9.l.B) {
            objBV = new h8(d6Var, rVar, b55Var, listF, bbVar, z, c7Var, c6VarBS);
            bfVar.CQ(objBV);
        }
        return (p69.g) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    public static final p69.j P(bb bbVar, boolean z, m mVar, int i) {
        boolean z8;
        c7 c7Var = (c7) g17.b.C(c7.class, mVar);
        c6 c6VarBS = h9.j.BS(Boolean.valueOf(bb.J(mVar)), mVar);
        if (((i & 14) ^ 6) <= 4 || !((bf) mVar).L(bbVar)) {
            z8 = (i & 6) == 4;
        }
        bf bfVar = (bf) mVar;
        boolean zJ = z8 | bfVar.J(c7Var.ordinal());
        boolean z10 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.M(z)) && (i & 48) != 32) {
            z10 = false;
        }
        boolean z11 = z10 | zJ;
        Object objBV = bfVar.BV();
        if (z11 || objBV == h9.l.B) {
            objBV = new hb(bbVar, z, c7Var, c6VarBS);
            bfVar.CQ(objBV);
        }
        return (p69.j) objBV;
    }

    public static final List Q(cp cpVar, l04.bf bfVar, String str, String str2, boolean z, c7 c7Var) {
        Object objPrevious;
        Destination destination;
        Object objPrevious2;
        fq fqVarW;
        List list = b9.CF;
        if (!z) {
            CoworkScheduledTaskRuns coworkScheduledTaskRuns = new CoworkScheduledTaskRuns(str, str2);
            cm cmVarJ = dm.J(cpVar, bfVar, z, c7Var);
            l04.bb bbVarB38 = cmVarJ != null ? cmVarJ.B38() : null;
            Destination destination2 = bbVarB38 != null ? bbVarB38.C : null;
            return (destination2 == null || !b7.BF(destination2, coworkScheduledTaskRuns)) ? v.S(new l04.d6((Destination) coworkScheduledTaskRuns, (String) null, (l04.bf) null, false, (d0) null, false, 0, false, false, 1022)) : list;
        }
        ArrayList arrayList = null;
        if (bfVar != null && (fqVarW = cpVar.W(bfVar.CF)) != null) {
            arrayList = fqVarW.H;
        }
        if (arrayList != null) {
            list = arrayList;
        }
        CoworkDetail.CoworkScheduledTask coworkScheduledTask = new CoworkDetail.CoworkScheduledTask(str, str2);
        CoworkScheduledTaskRuns coworkScheduledTaskRuns2 = new CoworkScheduledTaskRuns(str, str2);
        ListIterator listIterator = list.listIterator(list.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (!b7.BF(((l04.bb) objPrevious).C, coworkScheduledTask));
        l04.bb bbVar = (l04.bb) objPrevious;
        if (bbVar == null) {
            ListIterator listIterator2 = list.listIterator(list.size());
            do {
                objPrevious2 = null;
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                objPrevious2 = listIterator2.previous();
            } while (!b7.BF(((l04.bb) objPrevious2).C, coworkScheduledTaskRuns2));
            bbVar = (l04.bb) objPrevious2;
        }
        if (bbVar == null || (destination = bbVar.C) == null) {
            destination = coworkScheduledTask;
        }
        return v.S(new l04.d6(destination, (String) null, (l04.bf) null, false, (d0) null, false, 0, false, false, 1022));
    }
}
