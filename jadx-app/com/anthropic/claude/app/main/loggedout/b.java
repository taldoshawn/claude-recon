package com.anthropic.claude.app.main.loggedout;

import c72.bg;
import com.anthropic.claude.app.main.loggedout.LoggedOutAppDestination;
import d2.c3;
import d37.b5;
import d37.db;
import d37.fh;
import d38.c2;
import d38.dw;
import d44.dm;
import d44.hd;
import d45.cf;
import d47.dn;
import g21.t;
import h75.bm;
import h75.fj;
import h75.kb;
import h75.l4;
import h75.lp;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import h9.l;
import h9.m;
import i36.bj;
import j93.d8;
import l43.q;
import l43.s;
import p51.b2;
import p69.g;
import p69.j;
import p69.k;
import p70.b8;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    public static final void B(final fj fjVar, final p69.b bVar, final p69.b bVar2, final k kVar, final j jVar, final p69.b bVar3, final p69.b bVar4, final p69.b bVar5, final j jVar2, final lp lpVar, final j jVar3, final g gVar, m mVar, final int i, final int i24) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(-2117133490);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(fjVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(kVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.N(jVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= bfVar.N(bVar3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= bfVar.N(bVar4) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i39 |= bfVar.N(bVar5) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i39 |= bfVar.N(jVar2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i39 |= bfVar.J(lpVar != null ? lpVar.ordinal() : -1) ? 536870912 : 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.N(jVar3) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((306783379 & i39) == 306783378) {
            z = (i100 & 19) != 18;
        }
        if (bfVar.C1(z, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            bm.P(kb.CH, bVar3, null, i9.k.G(-283648085, new k() { // from class: d49.b
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    final p69.b bVar6 = (p69.b) obj;
                    m mVar2 = (m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((bf) mVar2).N(bVar6) ? 4 : 2;
                    }
                    bf bfVar2 = (bf) mVar2;
                    boolean zC1 = bfVar2.C1((iIntValue & 19) != 18, iIntValue & 1);
                    b2 b2Var = b2.B;
                    if (!zC1) {
                        bfVar2.C4();
                        return b2Var;
                    }
                    int i101 = dn.C;
                    t tVar = (t) g17.b.C(t.class, bfVar2);
                    g56.g gVar2 = (g56.g) g17.b.C(g56.g.class, bfVar2);
                    c2 c2Var = (c2) g17.b.C(c2.class, bfVar2);
                    dw dwVar = (dw) g17.b.C(dw.class, bfVar2);
                    boolean zN = bfVar2.N(tVar) | bfVar2.N(gVar2);
                    final lp lpVar2 = lpVar;
                    boolean zJ = bfVar2.J(lpVar2 != null ? lpVar2.ordinal() : -1) | zN | bfVar2.N(c2Var);
                    Object objBV = bfVar2.BV();
                    bs bsVar = l.B;
                    if (zJ || objBV == bsVar) {
                        objBV = new bg(tVar, gVar2, lpVar2, c2Var);
                        bfVar2.CQ(objBV);
                    }
                    c6 c6Var = (c6) l01.b.P((p69.b) objBV, bfVar2);
                    if (((Boolean) c6Var.getValue()).booleanValue()) {
                        bfVar2.CD(-616759486);
                        boolean zN2 = bfVar2.N(tVar) | bfVar2.N(dwVar) | bfVar2.L(c6Var);
                        Object objBV2 = bfVar2.BV();
                        if (zN2 || objBV2 == bsVar) {
                            objBV2 = new fh(tVar, dwVar, c6Var, (byte) 11);
                            bfVar2.CQ(objBV2);
                        }
                        h9.j.L(bfVar2, b2Var, (j) objBV2);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(-616611492);
                        bfVar2.Z(false);
                    }
                    if (((Boolean) c6Var.getValue()).booleanValue()) {
                        bfVar2.CD(-1959261942);
                        cf.N(null, 0, bfVar2, 1);
                        bfVar2.Z(false);
                        return b2Var;
                    }
                    bfVar2.CD(-1959218697);
                    bfVar2.Z(false);
                    final p69.b bVar7 = bVar;
                    final j jVar4 = jVar3;
                    final p69.g gVar3 = gVar;
                    final j jVar5 = jVar2;
                    final k kVar2 = kVar;
                    final fj fjVar2 = fjVar;
                    final j jVar6 = jVar;
                    final p69.b bVar8 = bVar2;
                    final p69.b bVar9 = bVar4;
                    final p69.b bVar10 = bVar5;
                    d8.B(false, null, i9.k.G(296908685, new j() { // from class: d49.d
                        @Override // p69.j
                        public final Object invoke(Object obj4, Object obj5) {
                            m mVar3 = (m) obj4;
                            int iIntValue2 = ((Integer) obj5).intValue();
                            bf bfVar3 = (bf) mVar3;
                            boolean zC2 = bfVar3.C1((iIntValue2 & 3) != 2, iIntValue2 & 1);
                            b2 b2Var2 = b2.B;
                            if (!zC2) {
                                bfVar3.C4();
                                return b2Var2;
                            }
                            Object objBV3 = bfVar3.BV();
                            bs bsVar2 = l.B;
                            if (objBV3 == bsVar2) {
                                objBV3 = new db((byte) 27);
                                bfVar3.CQ(objBV3);
                            }
                            p69.b bVar11 = (p69.b) objBV3;
                            String strL = l01.b.L(b8.B(LoggedOutAppDestination.class));
                            Object objBV4 = bfVar3.BV();
                            if (objBV4 == bsVar2) {
                                objBV4 = h.CF;
                                bfVar3.CQ(objBV4);
                            }
                            l08.j jVarBK = k28.b.BK(strL, true, (p69.b) objBV4, null, null, bVar11, bfVar3);
                            bj.V(jVarBK, null, bfVar3, 0, 3);
                            g45.b8.C(bfVar3, 6);
                            q qVarF = s.F(s.C(null, 3), null, 6);
                            final p69.b bVar12 = bVar7;
                            final j jVar7 = jVar4;
                            final p69.g gVar4 = gVar3;
                            final j jVar8 = jVar5;
                            final p69.b bVar13 = bVar6;
                            final k kVar3 = kVar2;
                            final fj fjVar3 = fjVar2;
                            final j jVar9 = jVar6;
                            final p69.b bVar14 = bVar8;
                            final lp lpVar3 = lpVar2;
                            final p69.b bVar15 = bVar9;
                            final p69.b bVar16 = bVar10;
                            bj.J(jVarBK, "loggedout.app", null, qVarF, null, i9.k.G(-431301340, new p69.l() { // from class: d49.f
                                @Override // p69.l
                                public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                                    LoggedOutAppDestination loggedOutAppDestination = (LoggedOutAppDestination) obj7;
                                    m mVar4 = (m) obj8;
                                    int iIntValue3 = ((Integer) obj9).intValue();
                                    if ((iIntValue3 & 48) == 0) {
                                        iIntValue3 |= (iIntValue3 & 64) == 0 ? ((bf) mVar4).L(loggedOutAppDestination) : ((bf) mVar4).N(loggedOutAppDestination) ? 32 : 16;
                                    }
                                    bf bfVar4 = (bf) mVar4;
                                    boolean zC3 = bfVar4.C1((iIntValue3 & 145) != 144, iIntValue3 & 1);
                                    b2 b2Var3 = b2.B;
                                    if (!zC3) {
                                        bfVar4.C4();
                                        return b2Var3;
                                    }
                                    if (!(loggedOutAppDestination instanceof LoggedOutAppDestination.LoginApp)) {
                                        throw b5.W(2131243022, false, bfVar4);
                                    }
                                    bfVar4.CD(1644100566);
                                    p69.b bVar17 = bVar12;
                                    boolean zL = bfVar4.L(bVar17);
                                    Object objBV5 = bfVar4.BV();
                                    bs bsVar3 = l.B;
                                    if (zL || objBV5 == bsVar3) {
                                        objBV5 = new c73.b(bVar17, null, (byte) 14);
                                        bfVar4.CQ(objBV5);
                                    }
                                    h9.j.L(bfVar4, b2Var3, (j) objBV5);
                                    c2 c2Var2 = (c2) g17.b.C(c2.class, bfVar4);
                                    l4 l4Var = (l4) jVar7.invoke(bfVar4, 0);
                                    p69.g gVar5 = gVar4;
                                    boolean zL2 = bfVar4.L(gVar5);
                                    j jVar10 = jVar8;
                                    boolean zL3 = zL2 | bfVar4.L(jVar10);
                                    p69.b bVar18 = bVar13;
                                    boolean zL4 = zL3 | bfVar4.L(bVar18);
                                    k kVar4 = kVar3;
                                    boolean zL5 = bfVar4.L(kVar4) | zL4;
                                    Object objBV6 = bfVar4.BV();
                                    if (zL5 || objBV6 == bsVar3) {
                                        objBV6 = new c3(gVar5, jVar10, bVar18, kVar4, (byte) 8);
                                        bfVar4.CQ(objBV6);
                                    }
                                    p69.g gVar6 = (p69.g) objBV6;
                                    boolean zL6 = bfVar4.L(bVar18);
                                    j jVar11 = jVar9;
                                    boolean zL7 = zL6 | bfVar4.L(jVar11);
                                    Object objBV7 = bfVar4.BV();
                                    if (zL7 || objBV7 == bsVar3) {
                                        objBV7 = new hd(bVar18, jVar11, (byte) 1);
                                        bfVar4.CQ(objBV7);
                                    }
                                    j jVar12 = (j) objBV7;
                                    boolean zN3 = bfVar4.N(c2Var2);
                                    Object objBV8 = bfVar4.BV();
                                    if (zN3 || objBV8 == bsVar3) {
                                        objBV8 = new dm(c2Var2, (byte) 9);
                                        bfVar4.CQ(objBV8);
                                    }
                                    com.anthropic.claude.login.f.C(kb.CH, gVar6, fjVar3, jVar12, bVar14, null, lpVar3, l4Var, null, null, bVar15, bVar16, true, null, null, (p69.b) objBV8, bfVar4, 6, 384, 25376);
                                    bfVar4.Z(false);
                                    return b2Var3;
                                }
                            }, bfVar3), bfVar3, 196656, 20);
                            Object objBV5 = bfVar3.BV();
                            if (objBV5 == bsVar2) {
                                objBV5 = new g((byte) 0, 2, null);
                                bfVar3.CQ(objBV5);
                            }
                            h9.j.L(bfVar3, b2Var2, (j) objBV5);
                            return b2Var2;
                        }
                    }, bfVar2), bfVar2, 384, 3);
                    return b2Var;
                }
            }, bfVar), bfVar, ((i39 >> 12) & 112) | 3078, 4);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j() { // from class: d49.c
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    com.anthropic.claude.app.main.loggedout.b.B(fjVar, bVar, bVar2, kVar, jVar, bVar3, bVar4, bVar5, jVar2, lpVar, jVar3, gVar, (m) obj, iC2, iC3);
                    return b2.B;
                }
            };
        }
    }
}
