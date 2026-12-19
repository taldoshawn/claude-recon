package com.anthropic.claude.app.main;

import c09.bh;
import c62.bb;
import c67.bn;
import c68.cl;
import com.anthropic.claude.app.main.MainAppScreens;
import com.anthropic.claude.core.telemetry.SilentException;
import d2.c3;
import d2.fs;
import d37.b5;
import d37.bq;
import d37.cf;
import d37.db;
import d37.fh;
import d37.h4;
import d37.hz;
import d37.jh;
import d38.dw;
import d38.f9;
import d38.g0;
import d38.g9;
import d44.dm;
import d44.fp;
import d45.bx;
import d45.c0;
import d47.bc_;
import d47.bt;
import d47.bv;
import d47.c1;
import d47.cw;
import d47.cx;
import d47.d0;
import d47.d5;
import d47.d7;
import d47.d8;
import d48.x;
import d54.tl;
import d89.fz;
import g21.t;
import g56.b9;
import g59.z;
import g74.b1;
import h45.b3;
import h75.fj;
import h75.fl;
import h75.gt;
import h75.jm;
import h75.jw;
import h75.jx;
import h75.kd;
import h75.lp;
import h80.dp;
import h9.b0;
import h9.b7;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cs;
import h9.ct;
import h9.dq;
import j6.w;
import j93.br;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import k67.g8;
import k67.gc;
import l01.bd;
import l43.s;
import p51.b2;
import p52.v;
import p90.b8;
import z9.b4;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(boolean z, d45.g gVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1878170994);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(gVar) : bfVar.N(gVar) ? 32 : 16;
        }
        byte b = 0;
        Object[] objArr = 0;
        if (!bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.C4();
        } else if (z) {
            bfVar.CD(2053369232);
            bfVar.Z(false);
        } else {
            bfVar.CD(2053270249);
            boolean z8 = true;
            if ((i24 & 112) != 32 && ((i24 & 64) == 0 || !bfVar.N(gVar))) {
                z8 = false;
            }
            Object objBV = bfVar.BV();
            if (z8 || objBV == h9.l.B) {
                objBV = new c73.b(gVar, objArr == true ? 1 : 0, (byte) 8);
                bfVar.CQ(objBV);
            }
            h9.j.L(bfVar, b2.B, (p69.j) objBV);
            bfVar.Z(false);
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c1(z, gVar, i, b);
        }
    }

    public static final void C(g16.b2 b2Var, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(406279209);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(b2Var != null ? new g53.f(b2Var) : null) ? 4 : 2) | i;
        }
        if (g51.d.J9(bfVar, i24)) {
            if (b2Var != null) {
                bfVar.CD(-407700619);
                h9.j.C(g17.b.B.B(b2Var), b3.X(), bfVar, 48);
            } else {
                bfVar.CD(246286489);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c0(b2Var, i, (byte) 1);
        }
    }

    public static final void D(p69.b bVar, p69.j jVar, bd bdVar, w wVar, b9 b9Var, i59.d dVar, dw dwVar, g29.d dVar2, d45.g gVar, x xVar, h9.m mVar, int i) {
        k2.f fVarB;
        bf bfVar = (bf) mVar;
        bfVar.CG(-755252325);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= (i & 512) == 0 ? bfVar.L(bdVar) : bfVar.N(bdVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(wVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i24 |= 33554432;
        }
        if ((805306368 & i) == 0) {
            i24 |= 268435456;
        }
        if (bfVar.C1((306783379 & i24) != 306783378, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b9Var = (b9) g17.b.C(b9.class, bfVar);
                dVar = (i59.d) g17.b.C(i59.d.class, bfVar);
                dwVar = (dw) g17.b.C(dw.class, bfVar);
                dVar2 = (g29.d) g17.b.C(g29.d.class, bfVar);
                gVar = (d45.g) g17.b.C(d45.g.class, bfVar);
                xVar = (x) g17.b.C(x.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            bfVar.CD(52007264);
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            boolean zL = bfVar.L(b2Var);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            byte b = 0;
            boolean z = false;
            boolean z8 = false;
            Object obj = objBV;
            if (zL || objBV == bsVar) {
                cf cfVar = (cf) b2Var.J(cf.class, null);
                bfVar.CQ(cfVar);
                obj = cfVar;
            }
            cf cfVar2 = (cf) obj;
            bfVar.Z(false);
            if (cfVar2 == null) {
                bfVar.CD(1612307955);
            } else {
                bfVar.CD(52009934);
                bfVar.CD(694555924);
                fz.B(null, bfVar, 0);
                bfVar.Z(false);
            }
            bfVar.Z(false);
            x xVar2 = xVar;
            boolean zN = bfVar.N(xVar2);
            Object objBV2 = bfVar.BV();
            Object obj2 = objBV2;
            if (zN || objBV2 == bsVar) {
                bb bbVar = new bb(xVar2, z ? 1 : 0, (byte) 12);
                bfVar.CQ(bbVar);
                obj2 = bbVar;
            }
            b2 b2Var2 = b2.B;
            h9.j.L(bfVar, b2Var2, (p69.j) obj2);
            g29.d dVar3 = dVar2;
            dw dwVar2 = dwVar;
            boolean zN2 = bfVar.N(dVar3) | bfVar.N(dwVar2);
            Object objBV3 = bfVar.BV();
            Object obj3 = objBV3;
            if (zN2 || objBV3 == bsVar) {
                c63.j jVar2 = new c63.j((Object) dVar3, (Object) dwVar2, (p58.f) (z8 ? 1 : 0), (byte) 14);
                bfVar.CQ(jVar2);
                obj3 = jVar2;
            }
            h9.j.L(bfVar, b2Var2, (p69.j) obj3);
            d59.p pVar = ((d59.h) g17.b.C(d59.h.class, bfVar)).B;
            if (pVar.D() && pVar.B()) {
                bfVar.CD(1613180265);
                boolean zN3 = bfVar.N(dVar3) | bfVar.N(dwVar2);
                Object objBV4 = bfVar.BV();
                Object obj4 = objBV4;
                if (zN3 || objBV4 == bsVar) {
                    bn bnVar = new bn(dVar3, dwVar2, (byte) 17);
                    bfVar.CQ(bnVar);
                    obj4 = bnVar;
                }
                h9.j.L(bfVar, b2Var2, (p69.j) obj4);
                bfVar.Z(false);
            } else {
                bfVar.CD(1613424359);
                bfVar.Z(false);
            }
            cs csVarB = l01.bf.B.B(bdVar);
            b7 b7Var = kd.B;
            e59.j jVar3 = (e59.j) g17.b.C(e59.j.class, bfVar);
            Object[] objArr = new Object[0];
            boolean zN4 = bfVar.N(jVar3);
            Object objBV5 = bfVar.BV();
            byte b44 = 1;
            Object obj5 = objBV5;
            if (zN4 || objBV5 == bsVar) {
                bx bxVar = new bx(jVar3, b44);
                bfVar.CQ(bxVar);
                obj5 = bxVar;
            }
            p69.j jVar4 = (p69.j) obj5;
            boolean zN5 = bfVar.N(jVar3);
            Object objBV6 = bfVar.BV();
            Object obj6 = objBV6;
            if (zN5 || objBV6 == bsVar) {
                b66.f fVar = new b66.f(jVar3, (byte) 16);
                bfVar.CQ(fVar);
                obj6 = fVar;
            }
            j3.n nVar = new j3.n(jVar4, (p69.g) obj6);
            Object objBV7 = bfVar.BV();
            Object obj7 = objBV7;
            if (objBV7 == bsVar) {
                db dbVar = new db((byte) 18);
                bfVar.CQ(dbVar);
                obj7 = dbVar;
            }
            j3.b.G(objArr, nVar, (p69.b) obj7, bfVar, 384);
            boolean zL2 = bfVar.L(jVar3);
            Object objBV8 = bfVar.BV();
            if (zL2 || objBV8 == bsVar) {
                objBV8 = new dm(jVar3, (byte) 1);
                bfVar.CQ(objBV8);
            }
            cs csVarB2 = b7Var.B((p69.b) objBV8);
            cs csVarB3 = br.D.B(Boolean.TRUE);
            b7 b7Var2 = g8.B;
            t tVar = (t) g17.b.C(t.class, bfVar);
            fl.C.getClass();
            if (g21.p.N(tVar, fl.M())) {
                bfVar.CD(52060081);
                fVarB = gc.B(bfVar, 0, 1);
                bfVar.Z(false);
            } else {
                bfVar.CD(1613889730);
                bfVar.Z(false);
                fVarB = null;
            }
            h9.j.D(new cs[]{csVarB, csVarB2, csVarB3, b7Var2.B(fVarB)}, i9.k.G(-1168517029, new bt(b9Var, gVar, cfVar2, xVar, bVar, jVar, wVar, dVar, b), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bv(bVar, jVar, bdVar, wVar, b9Var, dVar, dwVar, dVar2, gVar, xVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0213  */
    public static final void F(final l08.j jVar, final d47.ct ctVar, final d45.g gVar, final x xVar, final cf cfVar, final p69.b bVar, final p69.j jVar2, final p69.b bVar2, final w wVar, h9.m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(-2103401746);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(jVar) : bfVar.N(jVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(ctVar) : bfVar.N(ctVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= (i & 512) == 0 ? bfVar.L(gVar) : bfVar.N(gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= (i & 4096) == 0 ? bfVar.L(xVar) : bfVar.N(xVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= (32768 & i) == 0 ? bfVar.L(cfVar) : bfVar.N(cfVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.N(bVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= bfVar.N(jVar2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= bfVar.N(bVar2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i24 |= bfVar.L(wVar) ? 67108864 : 33554432;
        }
        if (bfVar.C1((38347923 & i24) != 38347922, i24 & 1)) {
            p58.f fVar = null;
            g06.j jVar3 = new g06.j(g06.p.CM, null, 0, 14);
            final g67.w wVar2 = (g67.w) g17.b.C(g67.w.class, bfVar);
            final b9 b9Var = (b9) g17.b.C(b9.class, bfVar);
            final g56.d dVar = (g56.d) g17.b.C(g56.d.class, bfVar);
            final g53.m mVar2 = (g53.m) g17.b.C(g53.m.class, bfVar);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = b5.M(bfVar);
            }
            final b1 b1Var = (b1) bfVar.Q(g74.p.B);
            final dp dpVar = (dp) g17.b.C(dp.class, bfVar);
            if (b1Var != null) {
                bfVar.CD(1132397501);
                boolean zN = bfVar.N(mVar2) | bfVar.L(b1Var) | bfVar.N(objBV) | bfVar.N(dpVar);
                Object objBV2 = bfVar.BV();
                if (zN || objBV2 == bsVar) {
                    objBV2 = new c3((Object) dpVar, (Object) b1Var, (Object) mVar2, objBV, (byte) 7);
                    bfVar.CQ(objBV2);
                }
                h9.j.H(b1Var, objBV, (p69.g) objBV2, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1132880884);
                bfVar.Z(false);
            }
            final h80.b1 b1Var2 = (h80.b1) g17.b.C(h80.b1.class, bfVar);
            d47.n nVar = (d47.n) g17.b.C(d47.n.class, bfVar);
            cl clVar = (cl) g17.b.C(cl.class, bfVar);
            final g9 g9Var = (g9) g17.b.C(g9.class, bfVar);
            final g0 g0Var = (g0) g17.b.C(g0.class, bfVar);
            bfVar.CD(1560576854);
            b0 b0Var = g17.b.B;
            g16.b2 b2Var = (g16.b2) bfVar.Q(b0Var);
            boolean zL = bfVar.L(b2Var);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                objBV3 = b2Var.H(h80.p.class);
                bfVar.CQ(objBV3);
            }
            List list = (List) objBV3;
            bfVar.Z(false);
            bfVar.CD(1560580598);
            g16.b2 b2Var2 = (g16.b2) bfVar.Q(b0Var);
            boolean zL2 = bfVar.L(b2Var2);
            Object objBV4 = bfVar.BV();
            if (zL2 || objBV4 == bsVar) {
                objBV4 = b2Var2.H(h80.bb.class);
                bfVar.CQ(objBV4);
            }
            final List list2 = (List) objBV4;
            bfVar.Z(false);
            boolean zL3 = bfVar.L(mVar2) | bfVar.L(b9Var);
            int i39 = i24;
            if ((i39 & 7168) != 2048) {
                int i100 = i39 & 4096;
                z = false;
                if (i100 != 0 && bfVar.L(xVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = zL3 | z;
            Object objBV5 = bfVar.BV();
            if (z8 || objBV5 == bsVar) {
                objBV5 = new bc_(mVar2, b9Var, new b7.b5(1, xVar, null, "", "421e51032e25", 0, (byte) 17));
                bfVar.CQ(objBV5);
            }
            bc_ bc_Var = (bc_) objBV5;
            boolean zN2 = bfVar.N(bc_Var);
            Object objBV6 = bfVar.BV();
            if (zN2 || objBV6 == bsVar) {
                objBV6 = new c73.b(bc_Var, fVar, (byte) 10);
                bfVar.CQ(objBV6);
            }
            h9.j.L(bfVar, bc_Var, (p69.j) objBV6);
            bfVar.CD(1560591843);
            d47.db dbVar = (d47.db) g17.b.C(d47.db.class, bfVar);
            boolean zL4 = bfVar.L(wVar2) | bfVar.L(mVar2) | bfVar.L(b9Var) | bfVar.L(dVar) | bfVar.L(nVar) | bfVar.L(clVar) | bfVar.L(dbVar) | bfVar.L(list) | bfVar.L(b1Var2) | bfVar.L(bc_Var);
            Object objBV7 = bfVar.BV();
            if (zL4 || objBV7 == bsVar) {
                objBV7 = new d47.l(wVar2, mVar2, b9Var, dVar, nVar, clVar, dbVar, list, bc_Var, new bh(b9Var, b1Var2, (byte) 2));
                bfVar.CQ(objBV7);
            }
            final d47.l lVar = (d47.l) objBV7;
            bfVar.Z(false);
            final c6 c6VarV = h9.j.V(b1Var2.F, bfVar, 0, 3);
            Object objBV8 = bfVar.BV();
            if (objBV8 == bsVar) {
                objBV8 = h9.j.B0(bfVar);
                bfVar.CQ(objBV8);
            }
            final b8 b8Var = (b8) objBV8;
            final z9.x lifecycle = ((b4) bfVar.Q(b00.b1.B)).getLifecycle();
            Object objBV9 = bfVar.BV();
            if (objBV9 == bsVar) {
                objBV9 = h9.j.BH(null);
                bfVar.CQ(objBV9);
            }
            final c6 c6Var = (c6) objBV9;
            Object objBV10 = bfVar.BV();
            if (objBV10 == bsVar) {
                objBV10 = new bq(c6Var, (byte) 5);
                bfVar.CQ(objBV10);
            }
            h9.j.J(b2.B, (p69.g) objBV10, bfVar);
            int i101 = i24 & 14;
            p69.g gVarC = g06.x.C(jVar, null, bfVar, i101 | 384, 2);
            boolean zN3 = bfVar.N(jVar3);
            Object objBV11 = bfVar.BV();
            if (zN3 || objBV11 == bsVar) {
                objBV11 = new b90.b(jVar3, (byte) 1);
                bfVar.CQ(objBV11);
            }
            final Object obj = objBV;
            k26.b4.F(jVar, wVar, s.G(gVarC, (p69.l) objBV11, 1), i9.k.G(1231225836, new p69.l() { // from class: d47.bz
                /* JADX WARN: Code duplicated, block: B:163:0x040a  */
                /* JADX WARN: Code duplicated, block: B:195:0x046a  */
                /* JADX WARN: Code duplicated, block: B:204:0x04b1  */
                /* JADX WARN: Code duplicated, block: B:266:0x05a8  */
                /* JADX WARN: Code duplicated, block: B:318:0x0695  */
                /* JADX WARN: Code duplicated, block: B:326:0x06c1  */
                /* JADX WARN: Code duplicated, block: B:356:0x0773  */
                /* JADX WARN: Code duplicated, block: B:361:0x077f  */
                /* JADX WARN: Code duplicated, block: B:378:0x07ed  */
                /* JADX WARN: Code duplicated, block: B:410:0x0943  */
                /* JADX WARN: Code duplicated, block: B:415:0x0970  */
                /* JADX WARN: Code duplicated, block: B:420:0x09d0  */
                /* JADX WARN: Code duplicated, block: B:431:0x0a6d  */
                /* JADX WARN: Code duplicated, block: B:57:0x01ca  */
                /* JADX WARN: Code duplicated, block: B:95:0x0281  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte] */
                /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r2v6 */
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
                @Override // p69.l
                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    Object obj6;
                    Object obj7;
                    Object obj8;
                    boolean z10;
                    Object obj9;
                    boolean zP;
                    boolean z11;
                    boolean z12;
                    Object obj10;
                    Object objPrevious;
                    Object obj11;
                    g53.f fVar2;
                    g53.f fVar3;
                    boolean zP2;
                    Object obj12;
                    Object objPrevious2;
                    Object obj13;
                    boolean z13;
                    Object obj14;
                    Object objPrevious3;
                    g53.f fVar4;
                    boolean z14;
                    boolean z15;
                    p51.b2 b2Var3 = p51.b2.B;
                    final g67.w wVar3 = wVar2;
                    final p69.b bVar3 = bVar;
                    final j6.w wVar4 = wVar;
                    final g56.b9 b9Var2 = b9Var;
                    final l08.j jVar4 = jVar;
                    final g56.d dVar2 = dVar;
                    final d45.g gVar2 = gVar;
                    dq dqVar = c6VarV;
                    final ct ctVar2 = ctVar;
                    final g53.m mVar3 = mVar2;
                    final h80.b1 b1Var3 = b1Var2;
                    final Object obj15 = obj;
                    final l lVar2 = lVar;
                    final d48.x xVar2 = xVar;
                    dp dpVar2 = dpVar;
                    final p69.b bVar4 = bVar2;
                    final g9 g9Var2 = g9Var;
                    g0 g0Var2 = g0Var;
                    final p90.b8 b8Var2 = b8Var;
                    final z9.x xVar3 = lifecycle;
                    final List list3 = list2;
                    final h9.c6 c6Var2 = c6Var;
                    final p69.j jVar5 = jVar2;
                    g74.b1 b1Var4 = b1Var;
                    d37.cf cfVar2 = cfVar;
                    final MainAppScreens mainAppScreens = (MainAppScreens) obj3;
                    h9.m mVar4 = (h9.m) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    if ((iIntValue & 48) == 0) {
                        h9.bf bfVar2 = (h9.bf) mVar4;
                        iIntValue |= (iIntValue & 64) == 0 ? bfVar2.L(mainAppScreens) : bfVar2.N(mainAppScreens) ? 32 : 16;
                    }
                    h9.bf bfVar3 = (h9.bf) mVar4;
                    if (!bfVar3.C1((iIntValue & 145) != 144, iIntValue & 1)) {
                        bfVar3.C4();
                        return b2Var3;
                    }
                    Object objBV12 = bfVar3.BV();
                    h9.bs bsVar2 = h9.l.B;
                    Object obj16 = objBV12;
                    if (objBV12 == bsVar2) {
                        d45.f fVar5 = new d45.f((byte) 21);
                        bfVar3.CQ(fVar5);
                        obj16 = fVar5;
                    }
                    final cz czVar = (cz) l01.b.Q(p70.b8.B(cz.class), l01.b.L(p70.b8.B(cz.class)), null, (p69.g) obj16, bfVar3, 4);
                    boolean z16 = mainAppScreens instanceof MainAppScreens.LoggedIn;
                    String str = 0;
                    str = 0;
                    if (z16) {
                        bfVar3.CD(428495458);
                        MainAppScreens.LoggedIn loggedIn = (MainAppScreens.LoggedIn) mainAppScreens;
                        g66.b4 b4VarD = wVar3.D(loggedIn.G);
                        if (b4VarD != null) {
                            bfVar3.CD(428513407);
                            if (!p70.q.H(((k32.c) b4VarD.C).B, loggedIn.B) && ((Set) dqVar.getValue()).contains(b4VarD.C)) {
                                bfVar3.CD(428867706);
                                boolean zL5 = bfVar3.L(bVar3);
                                Object objBV13 = bfVar3.BV();
                                Object obj17 = objBV13;
                                if (zL5 || objBV13 == bsVar2) {
                                    d37.b6 b6Var = new d37.b6(bVar3, (byte) 8);
                                    bfVar3.CQ(b6Var);
                                    obj17 = b6Var;
                                }
                                h9.j.L(bfVar3, b2Var3, (p69.j) obj17);
                                d45.cf.N(wVar4, 0, bfVar3, 0);
                                h0.ct.B5(bfVar3, false, false, false);
                                return b2Var3;
                            }
                            bfVar3.CD(429048374);
                            bfVar3.Z(false);
                            String str2 = loggedIn.B;
                            LinkedHashSet linkedHashSetW = b9Var2.W();
                            if (!p70.q.H(((k32.c) b4VarD.C).B, str2) && linkedHashSetW.contains(b4VarD.C)) {
                                bfVar3.CD(429156440);
                                boolean z17 = wVar3.C() != null;
                                boolean zN4 = bfVar3.N(b9Var2) | bfVar3.L(dqVar) | bfVar3.N(b4VarD);
                                Object objBV14 = bfVar3.BV();
                                Object obj18 = objBV14;
                                if (zN4 || objBV14 == bsVar2) {
                                    c72.bg bgVar = new c72.bg(b4VarD, b9Var2, dqVar, (byte) 6);
                                    bfVar3.CQ(bgVar);
                                    obj18 = bgVar;
                                }
                                p69.b bVar5 = (p69.b) obj18;
                                boolean zN5 = bfVar3.N(ctVar2);
                                Object objBV15 = bfVar3.BV();
                                Object obj19 = objBV15;
                                if (zN5 || objBV15 == bsVar2) {
                                    cc ccVar = new cc(ctVar2, (byte) 0);
                                    bfVar3.CQ(ccVar);
                                    obj19 = ccVar;
                                }
                                com.anthropic.claude.app.main.h.B(loggedIn, b4VarD, jVar4, dVar2, gVar2, z17, bVar5, (p69.g) obj19, bfVar3, ((iIntValue >> 3) & 14) | 32768);
                                h0.ct.B5(bfVar3, false, false, false);
                                return b2Var3;
                            }
                            bfVar3.CD(429708054);
                            bfVar3.Z(false);
                            if ((iIntValue & 112) != 32) {
                                z15 = false;
                                if ((iIntValue & 64) != 0 && bfVar3.N(mainAppScreens)) {
                                    z15 = true;
                                }
                            } else {
                                z15 = true;
                            }
                            boolean zN6 = z15 | bfVar3.N(b4VarD);
                            Object objBV16 = bfVar3.BV();
                            Object obj20 = objBV16;
                            if (zN6 || objBV16 == bsVar2) {
                                bh bhVar = new bh(mainAppScreens, b4VarD, str, (byte) 1);
                                bfVar3.CQ(bhVar);
                                obj20 = bhVar;
                            }
                            h9.j.R((p69.b) obj20, bfVar3);
                            bfVar3.Z(false);
                        } else {
                            bfVar3.CD(429950102);
                            bfVar3.Z(false);
                        }
                        String str3 = loggedIn.B;
                        g16.b bVar6 = g16.b.H;
                        bVar6.getClass();
                        String strConcat = "AccountScope:".concat(str3);
                        synchronized (mVar3.V) {
                            g16.b4 b4VarN = mVar3.B.N(bVar6, strConcat);
                            if (b4VarN == null) {
                                b4VarN = null;
                            }
                            fVar4 = b4VarN != null ? new g53.f(b4VarN) : null;
                        }
                        g16.b2 b2Var4 = fVar4 != null ? fVar4.B : null;
                        if (b2Var4 == null) {
                            b2Var4 = null;
                        }
                        boolean z18 = b1Var3.D(loggedIn.B).C;
                        if (czVar.CF != null && !z7.d.B6(b9Var2.W(), loggedIn.B) && b2Var4 == null && !z18 && !czVar.CG) {
                            bfVar3.CD(430535475);
                            g33.h hVarC = b1Var3.C(loggedIn.B);
                            com.anthropic.claude.app.main.h.C(loggedIn, jVar4, hVarC != null ? h45.b7.B9(hVarC) : null, wVar4, bfVar3, (iIntValue >> 3) & 14);
                            bfVar3.Z(false);
                            bfVar3.Z(false);
                            return b2Var3;
                        }
                        bfVar3.CD(430753622);
                        bfVar3.Z(false);
                        if (!z7.d.B5(loggedIn.B, (Set) dqVar.getValue())) {
                            z14 = z18;
                        }
                        if ((czVar.CF == null || b2Var4 == null) && (z14 || (czVar.CG && !z7.d.B6(b9Var2.W(), loggedIn.B)))) {
                            bfVar3.CD(431360664);
                            boolean zN7 = bfVar3.N(czVar);
                            Object objBV17 = bfVar3.BV();
                            Object obj21 = objBV17;
                            if (zN7 || objBV17 == bsVar2) {
                                d44.dm dmVar = new d44.dm(czVar, (byte) 2);
                                bfVar3.CQ(dmVar);
                                obj21 = dmVar;
                            }
                            h9.j.R((p69.b) obj21, bfVar3);
                            k64.n nVar2 = (k64.n) g17.b.C(k64.n.class, bfVar3);
                            boolean zN8 = bfVar3.N(ctVar2);
                            Object objBV18 = bfVar3.BV();
                            Object obj22 = objBV18;
                            if (zN8 || objBV18 == bsVar2) {
                                cc ccVar2 = new cc(ctVar2, (byte) 1);
                                bfVar3.CQ(ccVar2);
                                obj22 = ccVar2;
                            }
                            com.anthropic.claude.app.main.h.F(loggedIn, z14, jVar4, wVar3, mVar3, obj15, b9Var2, dVar2, b1Var3, gVar2, lVar2, nVar2, xVar2, bVar3, (p69.g) obj22, wVar4, bfVar3, ((iIntValue >> 3) & 14) | 1073778688, 8);
                            bfVar3.Z(false);
                            bfVar3.Z(false);
                            return b2Var3;
                        }
                        bfVar3.CD(432281302);
                        bfVar3.Z(false);
                        g16.b2 b2Var5 = czVar.CF;
                        if (b2Var5 != null && b2Var5 != b2Var4) {
                            bfVar3.CD(432584203);
                            g66.b4 b4VarB = wVar3.B();
                            boolean zN9 = bfVar3.N(ctVar2);
                            Object objBV19 = bfVar3.BV();
                            Object obj23 = objBV19;
                            if (zN9 || objBV19 == bsVar2) {
                                cc ccVar3 = new cc(ctVar2, (byte) 2);
                                bfVar3.CQ(ccVar3);
                                obj23 = ccVar3;
                            }
                            com.anthropic.claude.app.main.h.D(loggedIn, b4VarB, jVar4, dVar2, gVar2, (p69.g) obj23, wVar4, bfVar3, ((iIntValue >> 3) & 14) | 32768);
                            bfVar3.Z(false);
                            bfVar3.Z(false);
                            return b2Var3;
                        }
                        h0.ct.B4(bfVar3, 432810038, false, false);
                    } else {
                        bfVar3.CD(432819958);
                        bfVar3.Z(false);
                    }
                    MainAppScreens.LoggedIn loggedIn2 = z16 ? (MainAppScreens.LoggedIn) mainAppScreens : null;
                    if (loggedIn2 == null) {
                        bfVar3.CD(432976043);
                        Object objBV20 = bfVar3.BV();
                        if (objBV20 == bsVar2) {
                            j06.j jVar6 = ((l51.b) jVar4.CG.getValue()).D;
                            ListIterator listIterator = jVar6.listIterator(jVar6.B());
                            do {
                                objPrevious3 = null;
                                if (!listIterator.hasPrevious()) {
                                    break;
                                }
                                objPrevious3 = listIterator.previous();
                            } while (!(((l39.b) objPrevious3).B instanceof MainAppScreens.LoggedIn));
                            l39.b bVar7 = (l39.b) objPrevious3;
                            MainAppScreens mainAppScreens2 = bVar7 != null ? (MainAppScreens) bVar7.B : null;
                            objBV20 = mainAppScreens2 instanceof MainAppScreens.LoggedIn ? (MainAppScreens.LoggedIn) mainAppScreens2 : null;
                            bfVar3.CQ(objBV20);
                        }
                        loggedIn2 = (MainAppScreens.LoggedIn) objBV20;
                    } else {
                        bfVar3.CD(2092175401);
                    }
                    bfVar3.Z(false);
                    if (loggedIn2 == null || !z7.d.B5(loggedIn2.B, (Set) dpVar2.M.getValue())) {
                        bfVar3.CD(433227670);
                    } else {
                        bfVar3.CD(2092184262);
                        k56.q.C(0, 1, false, bfVar3);
                    }
                    bfVar3.Z(false);
                    final d59.h hVar = (d59.h) g17.b.C(d59.h.class, bfVar3);
                    if (loggedIn2 != null) {
                        bfVar3.CD(2092190948);
                        boolean zL6 = bfVar3.L(loggedIn2);
                        Object objBV21 = bfVar3.BV();
                        if (zL6) {
                            z13 = false;
                            if (hVar.B()) {
                                z13 = true;
                            }
                            Boolean boolValueOf = Boolean.valueOf(z13);
                            bfVar3.CQ(boolValueOf);
                            obj14 = boolValueOf;
                        } else {
                            obj14 = objBV21;
                            if (objBV21 == h9.l.B) {
                                z13 = false;
                                if (hVar.B() && hVar.G(true)) {
                                    z13 = true;
                                }
                                Boolean boolValueOf2 = Boolean.valueOf(z13);
                                bfVar3.CQ(boolValueOf2);
                                obj14 = boolValueOf2;
                            }
                        }
                        ((Boolean) obj14).getClass();
                    } else {
                        bfVar3.CD(433463766);
                    }
                    bfVar3.Z(false);
                    byte b = 0;
                    if (!(mainAppScreens instanceof MainAppScreens.LoggedOut)) {
                        b = 1;
                        if (!z16) {
                            b = 2;
                            if (!(mainAppScreens instanceof MainAppScreens.AddAccount)) {
                                b = 3;
                                if (!(mainAppScreens instanceof MainAppScreens.InternalSettings)) {
                                    b = -2;
                                    if (mainAppScreens instanceof MainAppScreens.RequiredUpdate) {
                                        b = 4;
                                    }
                                }
                            }
                        }
                    }
                    if (b == 0) {
                        bfVar3.CD(433728692);
                        com.anthropic.claude.app.main.loggedin.m.J(null, bfVar3, 0);
                        xVar2.J(bfVar3, 0);
                        Object objBV22 = bfVar3.BV();
                        h9.bs bsVar3 = h9.l.B;
                        Object obj24 = objBV22;
                        if (objBV22 == bsVar3) {
                            d45.f fVar6 = new d45.f((byte) 20);
                            bfVar3.CQ(fVar6);
                            obj24 = fVar6;
                        }
                        d0 d0Var = (d0) l01.b.Q(p70.b8.B(d0.class), l01.b.L(p70.b8.B(d0.class)), null, (p69.g) obj24, bfVar3, 4);
                        final d8 d8Var = (d8) g17.b.C(d8.class, bfVar3);
                        final k64.n nVar3 = (k64.n) g17.b.C(k64.n.class, bfVar3);
                        t tVar = (t) g17.b.C(t.class, bfVar3);
                        fj fjVar = xVar2.B;
                        boolean zN10 = bfVar3.N(d0Var);
                        Object objBV23 = bfVar3.BV();
                        if (zN10) {
                            b70.b6 b6Var2 = new b70.b6(2, d0Var, null, "", "c8f772fc5c41", 0, (byte) 8);
                            bfVar3.CQ(b6Var2);
                            obj6 = b6Var2;
                        } else {
                            obj6 = objBV23;
                            if (objBV23 == bsVar3) {
                                b70.b6 b6Var3 = new b70.b6(2, d0Var, null, "", "c8f772fc5c41", 0, (byte) 8);
                                bfVar3.CQ(b6Var3);
                                obj6 = b6Var3;
                            }
                        }
                        p77.b bVar8 = (p70.m) obj6;
                        lp lpVar = ((MainAppScreens.LoggedOut) mainAppScreens).B;
                        boolean zN11 = bfVar3.N(tVar);
                        Object objBV24 = bfVar3.BV();
                        if (zN11) {
                            b7.b5 b5Var = new b7.b5(1, tVar, null, "", "662f5d36d37a", 0, (byte) 16);
                            bfVar3.CQ(b5Var);
                            obj7 = b5Var;
                        } else {
                            obj7 = objBV24;
                            if (objBV24 == bsVar3) {
                                b7.b5 b5Var2 = new b7.b5(1, tVar, null, "", "662f5d36d37a", 0, (byte) 16);
                                bfVar3.CQ(b5Var2);
                                obj7 = b5Var2;
                            }
                        }
                        p77.b bVar9 = (p70.m) obj7;
                        boolean zN12 = bfVar3.N(gVar2) | bfVar3.N(ctVar2) | bfVar3.N(dVar2) | bfVar3.N(g9Var2) | bfVar3.N(d0Var) | bfVar3.N(b1Var3) | bfVar3.N(g0Var2) | bfVar3.N(mVar3) | bfVar3.N(lVar2) | bfVar3.N(b8Var2) | bfVar3.N(jVar4);
                        Object objBV25 = bfVar3.BV();
                        if (zN12) {
                            c4 c4Var = new c4(gVar2, ctVar2, dVar2, g9Var2, d0Var, b1Var3, g0Var2, lVar2, mVar3, b8Var2, jVar4);
                            bfVar3.CQ(c4Var);
                            obj8 = c4Var;
                        } else {
                            obj8 = objBV25;
                            if (objBV25 == bsVar3) {
                                c4 c4Var2 = new c4(gVar2, ctVar2, dVar2, g9Var2, d0Var, b1Var3, g0Var2, lVar2, mVar3, b8Var2, jVar4);
                                bfVar3.CQ(c4Var2);
                                obj8 = c4Var2;
                            }
                        }
                        p69.k kVar = (p69.k) obj8;
                        boolean zN13 = bfVar3.N(jVar4) | bfVar3.N(gVar2) | bfVar3.N(ctVar2) | bfVar3.N(dVar2) | bfVar3.N(g9Var2) | bfVar3.N(d0Var) | bfVar3.N(b1Var3) | bfVar3.N(g0Var2) | bfVar3.N(mVar3) | bfVar3.N(lVar2) | bfVar3.N(b8Var2);
                        Object objBV26 = bfVar3.BV();
                        Object obj25 = objBV26;
                        if (zN13 || objBV26 == bsVar3) {
                            c5 c5Var = new c5(gVar2, ctVar2, dVar2, g9Var2, d0Var, b1Var3, g0Var2, lVar2, mVar3, b8Var2, jVar4);
                            bfVar3.CQ(c5Var);
                            obj25 = c5Var;
                        }
                        p69.j jVar7 = (p69.j) obj25;
                        boolean zN14 = bfVar3.N(jVar4);
                        int i102 = iIntValue & 112;
                        if (i102 != 32) {
                            z10 = false;
                            if ((iIntValue & 64) != 0 && bfVar3.N(mainAppScreens)) {
                                z10 = true;
                            }
                        } else {
                            z10 = true;
                        }
                        boolean zN15 = bfVar3.N(ctVar2) | zN14 | z10 | bfVar3.N(b9Var2) | bfVar3.N(d8Var) | bfVar3.N(gVar2) | bfVar3.N(dVar2) | bfVar3.N(g9Var2) | bfVar3.N(b8Var2) | bfVar3.N(xVar3) | bfVar3.N(hVar) | bfVar3.N(nVar3);
                        Object objBV27 = bfVar3.BV();
                        Object obj26 = objBV27;
                        if (zN15 || objBV27 == bsVar3) {
                            final byte b44 = 0;
                            p69.b bVar10 = new p69.b() { // from class: d47.bk
                                @Override // p69.b
                                public final Object invoke() {
                                    byte b56 = b44;
                                    p51.b2 b2Var6 = p51.b2.B;
                                    switch (b56) {
                                        case 0:
                                            com.anthropic.claude.app.main.r.L(jVar4, mainAppScreens, gVar2, dVar2, g9Var2, ctVar2, b8Var2, xVar3, hVar, nVar3, b9Var2, d8Var, false);
                                            break;
                                        default:
                                            com.anthropic.claude.app.main.r.L(jVar4, mainAppScreens, gVar2, dVar2, g9Var2, ctVar2, b8Var2, xVar3, hVar, nVar3, b9Var2, d8Var, true);
                                            break;
                                    }
                                    return b2Var6;
                                }
                            };
                            bfVar3.CQ(bVar10);
                            obj26 = bVar10;
                        }
                        p69.b bVar11 = (p69.b) obj26;
                        boolean zN16 = (i102 == 32 || ((iIntValue & 64) != 0 && bfVar3.N(mainAppScreens))) | bfVar3.N(ctVar2) | bfVar3.N(b9Var2) | bfVar3.N(d8Var);
                        Object objBV28 = bfVar3.BV();
                        Object obj27 = objBV28;
                        if (zN16 || objBV28 == bsVar3) {
                            d3.br brVar = new d3.br(ctVar2, mainAppScreens, b9Var2, d8Var, (byte) 5);
                            bfVar3.CQ(brVar);
                            obj27 = brVar;
                        }
                        p69.b bVar12 = (p69.b) obj27;
                        boolean zN17 = bfVar3.N(jVar4);
                        boolean z19 = true;
                        if (i102 != 32 && ((iIntValue & 64) == 0 || !bfVar3.N(mainAppScreens))) {
                            z19 = false;
                        }
                        boolean zN18 = bfVar3.N(nVar3) | bfVar3.N(ctVar2) | zN17 | z19 | bfVar3.N(b9Var2) | bfVar3.N(d8Var) | bfVar3.N(gVar2) | bfVar3.N(dVar2) | bfVar3.N(g9Var2) | bfVar3.N(b8Var2) | bfVar3.N(xVar3) | bfVar3.N(hVar);
                        Object objBV29 = bfVar3.BV();
                        Object obj28 = objBV29;
                        if (zN18 || objBV29 == bsVar3) {
                            final byte b56 = 1;
                            p69.b bVar13 = new p69.b() { // from class: d47.bk
                                @Override // p69.b
                                public final Object invoke() {
                                    byte b510 = b56;
                                    p51.b2 b2Var6 = p51.b2.B;
                                    switch (b510) {
                                        case 0:
                                            com.anthropic.claude.app.main.r.L(jVar4, mainAppScreens, gVar2, dVar2, g9Var2, ctVar2, b8Var2, xVar3, hVar, nVar3, b9Var2, d8Var, false);
                                            break;
                                        default:
                                            com.anthropic.claude.app.main.r.L(jVar4, mainAppScreens, gVar2, dVar2, g9Var2, ctVar2, b8Var2, xVar3, hVar, nVar3, b9Var2, d8Var, true);
                                            break;
                                    }
                                    return b2Var6;
                                }
                            };
                            bfVar3.CQ(bVar13);
                            obj28 = bVar13;
                        }
                        com.anthropic.claude.app.main.loggedout.b.B(fjVar, bVar3, bVar4, kVar, jVar7, bVar11, bVar12, (p69.b) obj28, (p69.j) bVar8, lpVar, new d45.bx((Object) xVar2, (byte) 3), (p69.g) bVar9, bfVar3, 0, 0);
                        bfVar3.Z(false);
                        return b2Var3;
                    }
                    if (b == 1) {
                        bfVar3.CD(440623340);
                        final g67.l lVar3 = (g67.l) g17.b.C(g67.l.class, bfVar3);
                        final k64.n nVar4 = (k64.n) g17.b.C(k64.n.class, bfVar3);
                        final jw jwVarC = jx.C(bfVar3);
                        g53.n nVar5 = new g53.n(((MainAppScreens.LoggedIn) mainAppScreens).B);
                        Object objBV30 = bfVar3.BV();
                        Object obj29 = objBV30;
                        if (objBV30 == h9.l.B) {
                            d45.f fVar7 = new d45.f((byte) 22);
                            bfVar3.CQ(fVar7);
                            obj29 = fVar7;
                        }
                        g53.t.F(nVar5, mVar3, (p69.g) obj29, obj15, i9.k.G(-1205222553, new p69.k() { // from class: d47.bg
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
                            @Override // p69.k
                            public final Object invoke(Object obj30, Object obj31, Object obj32) {
                                final p69.g gVar3 = (p69.g) obj30;
                                h9.m mVar5 = (h9.m) obj31;
                                int iIntValue2 = ((Integer) obj32).intValue();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((h9.bf) mVar5).N(gVar3) ? 4 : 2;
                                }
                                h9.bf bfVar4 = (h9.bf) mVar5;
                                if (bfVar4.C1((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                                    Object obj33 = (g16.b2) bfVar4.Q(g17.b.B);
                                    Object obj34 = czVar;
                                    boolean zN19 = bfVar4.N(obj34) | bfVar4.N(obj33);
                                    Object objBV31 = bfVar4.BV();
                                    Object obj35 = h9.l.B;
                                    if (zN19 || objBV31 == obj35) {
                                        objBV31 = new bh(obj34, obj33, (byte) 2);
                                        bfVar4.CQ(objBV31);
                                    }
                                    h9.j.R((p69.b) objBV31, bfVar4);
                                    d45.d dVar3 = (d45.d) g17.b.C(d45.d.class, bfVar4);
                                    g62.c cVar = (g62.c) g17.b.C(g62.c.class, bfVar4);
                                    i36.b7 b7Var = (i36.b7) g17.b.C(i36.b7.class, bfVar4);
                                    f9 f9Var = (f9) g17.b.C(f9.class, bfVar4);
                                    final l08.j jVar8 = jVar4;
                                    boolean zL7 = bfVar4.L(jVar8);
                                    final jw jwVar = jwVarC;
                                    boolean zL8 = bfVar4.L(jwVar) | zL7;
                                    Object objBV32 = bfVar4.BV();
                                    final g67.l lVar4 = lVar3;
                                    final ct ctVar3 = ctVar2;
                                    if (zL8 || objBV32 == obj35) {
                                        final byte b78 = 0;
                                        objBV32 = new p69.b() { // from class: d47.bm
                                            @Override // p69.b
                                            public final Object invoke() {
                                                byte b88 = b78;
                                                p51.b2 b2Var6 = p51.b2.B;
                                                switch (b88) {
                                                    case 0:
                                                        com.anthropic.claude.app.main.r.J(lVar4, ctVar3, jwVar, jVar8, false, null, 96);
                                                        break;
                                                    default:
                                                        com.anthropic.claude.app.main.r.J(lVar4, ctVar3, jwVar, jVar8, true, null, 96);
                                                        break;
                                                }
                                                return b2Var6;
                                            }
                                        };
                                        bfVar4.CQ(objBV32);
                                    }
                                    p69.b bVar14 = (p69.b) objBV32;
                                    boolean zL9 = bfVar4.L(jVar8) | bfVar4.L(jwVar);
                                    Object objBV33 = bfVar4.BV();
                                    if (zL9 || objBV33 == obj35) {
                                        final byte b88 = 1;
                                        objBV33 = new p69.b() { // from class: d47.bm
                                            @Override // p69.b
                                            public final Object invoke() {
                                                byte b810 = b88;
                                                p51.b2 b2Var6 = p51.b2.B;
                                                switch (b810) {
                                                    case 0:
                                                        com.anthropic.claude.app.main.r.J(lVar4, ctVar3, jwVar, jVar8, false, null, 96);
                                                        break;
                                                    default:
                                                        com.anthropic.claude.app.main.r.J(lVar4, ctVar3, jwVar, jVar8, true, null, 96);
                                                        break;
                                                }
                                                return b2Var6;
                                            }
                                        };
                                        bfVar4.CQ(objBV33);
                                    }
                                    p69.b bVar15 = (p69.b) objBV33;
                                    boolean zL10 = bfVar4.L(jVar8) | bfVar4.L(jwVar);
                                    Object objBV34 = bfVar4.BV();
                                    if (zL10 || objBV34 == obj35) {
                                        objBV34 = new c8(lVar4, ctVar3, jwVar, jVar8, (byte) 0);
                                        bfVar4.CQ(objBV34);
                                    }
                                    p69.g gVar4 = (p69.g) objBV34;
                                    p92.k kVar2 = lVar4.C;
                                    boolean zN20 = bfVar4.N(ctVar3);
                                    final MainAppScreens mainAppScreens3 = mainAppScreens;
                                    boolean zN21 = zN20 | bfVar4.N(mainAppScreens3);
                                    final g56.d dVar4 = dVar2;
                                    boolean zN22 = zN21 | bfVar4.N(dVar4);
                                    final h80.b1 b1Var5 = b1Var3;
                                    boolean zN23 = zN22 | bfVar4.N(b1Var5);
                                    final g56.b9 b9Var3 = b9Var2;
                                    boolean zN24 = zN23 | bfVar4.N(b9Var3);
                                    final k64.n nVar6 = nVar4;
                                    boolean zN25 = bfVar4.N(lVar4) | zN24 | bfVar4.N(nVar6) | bfVar4.N(cVar);
                                    List list4 = list3;
                                    boolean zN26 = zN25 | bfVar4.N(list4);
                                    final g53.m mVar6 = mVar3;
                                    boolean zN27 = zN26 | bfVar4.N(mVar6) | bfVar4.N(b7Var) | bfVar4.N(dVar3) | bfVar4.N(jVar8) | bfVar4.L(jwVar) | bfVar4.N(f9Var);
                                    final d48.x xVar4 = xVar2;
                                    boolean zN28 = zN27 | bfVar4.N(xVar4);
                                    final g9 g9Var3 = g9Var2;
                                    boolean zN29 = zN28 | bfVar4.N(g9Var3);
                                    final l lVar5 = lVar2;
                                    boolean zN30 = zN29 | bfVar4.N(lVar5);
                                    int i103 = iIntValue2 & 14;
                                    boolean z20 = i103 == 4;
                                    final d45.g gVar5 = gVar2;
                                    boolean zN31 = zN30 | z20 | bfVar4.N(gVar5);
                                    final g67.w wVar5 = wVar3;
                                    boolean zN32 = zN31 | bfVar4.N(wVar5);
                                    Object objBV35 = bfVar4.BV();
                                    if (zN32 || objBV35 == obj35) {
                                        objBV35 = new com.anthropic.claude.app.main.l(ctVar3, mainAppScreens3, cVar, lVar4, nVar6, list4, dVar4, mVar6, dVar3, f9Var, xVar4, g9Var3, lVar5, gVar3, b1Var5, b9Var3, jVar8, b7Var, jwVar, gVar5, wVar5);
                                        bfVar4.CQ(objBV35);
                                    }
                                    i3.b.K(kVar2, (p69.j) objBV35, bfVar4, 0);
                                    com.anthropic.claude.logout.c cVar2 = (com.anthropic.claude.logout.c) g17.b.C(com.anthropic.claude.logout.c.class, bfVar4);
                                    g33.h hVarH = cVar2.H();
                                    boolean zN33 = bfVar4.N(cVar2) | bfVar4.N(gVar5) | bfVar4.N(mainAppScreens3) | bfVar4.N(b9Var3) | bfVar4.N(wVar5) | bfVar4.N(b1Var5) | bfVar4.N(mVar6);
                                    final Object obj36 = obj15;
                                    boolean zN34 = zN33 | bfVar4.N(obj36) | bfVar4.N(xVar4) | bfVar4.N(nVar6) | bfVar4.N(lVar5) | (i103 == 4) | bfVar4.L(jwVar) | bfVar4.N(ctVar3) | bfVar4.N(jVar8) | bfVar4.N(dVar4) | bfVar4.N(g9Var3);
                                    Object objBV36 = bfVar4.BV();
                                    if (zN34 || objBV36 == obj35) {
                                        objBV36 = new c7(cVar2, xVar4, gVar5, mainAppScreens3, b9Var3, wVar5, b1Var5, mVar6, obj36, lVar5, gVar3, jwVar, ctVar3, jVar8, dVar4, g9Var3, nVar6, null);
                                        bfVar4.CQ(objBV36);
                                    }
                                    h9.j.L(bfVar4, hVarH, (p69.j) objBV36);
                                    MainAppScreens.LoggedIn loggedIn3 = (MainAppScreens.LoggedIn) mainAppScreens3;
                                    boolean zL11 = bfVar4.L(loggedIn3);
                                    Object objBV37 = bfVar4.BV();
                                    if (zL11 || objBV37 == obj35) {
                                        objBV37 = h9.j.BH(Boolean.FALSE);
                                        bfVar4.CQ(objBV37);
                                    }
                                    final h9.c6 c6Var3 = (h9.c6) objBV37;
                                    h9.c6 c6Var4 = c6Var2;
                                    com.anthropic.claude.app.main.j jVar9 = (com.anthropic.claude.app.main.j) c6Var4.getValue();
                                    Boolean bool = (Boolean) c6Var3.getValue();
                                    bool.getClass();
                                    boolean zN35 = bfVar4.N(mainAppScreens3) | bfVar4.L(c6Var3);
                                    p90.b8 b8Var3 = b8Var2;
                                    boolean zN36 = zN35 | bfVar4.N(b8Var3);
                                    Object objBV38 = bfVar4.BV();
                                    if (zN36 || objBV38 == obj35) {
                                        objBV38 = new com.anthropic.claude.app.main.m(c6Var4, mainAppScreens3, b8Var3, c6Var3, null);
                                        bfVar4.CQ(objBV38);
                                    }
                                    h9.j.P(bool, jVar9, (p69.j) objBV38, bfVar4);
                                    final db dbVar2 = (db) g17.b.C(db.class, bfVar4);
                                    h9.cs csVarB = c65.d.B.B(loggedIn3.CF);
                                    h9.cs csVarB2 = g67.b5.B.B(bVar14);
                                    h9.cs csVarB3 = g67.b5.C.B(gVar4);
                                    h9.cs csVarB4 = d45.cf.D.B(bVar15);
                                    h9.b7 b7Var2 = d45.cf.C;
                                    boolean zL12 = bfVar4.L(loggedIn3);
                                    Object objBV39 = bfVar4.BV();
                                    if (zL12 || objBV39 == obj35) {
                                        objBV39 = new d37.r(c6Var3, (byte) 9);
                                        bfVar4.CQ(objBV39);
                                    }
                                    h9.cs[] csVarArr = {csVarB, csVarB2, csVarB3, csVarB4, b7Var2.B((p69.b) objBV39)};
                                    final p69.b bVar16 = bVar3;
                                    final p69.b bVar17 = bVar4;
                                    final p69.j jVar10 = jVar5;
                                    final j6.w wVar6 = wVar4;
                                    h9.j.D(csVarArr, i9.k.G(-2098825177, new p69.j() { // from class: d47.bn
                                        @Override // p69.j
                                        public final Object invoke(Object obj37, Object obj38) {
                                            h9.m mVar7 = (h9.m) obj37;
                                            int iIntValue3 = ((Integer) obj38).intValue();
                                            h9.bf bfVar5 = (h9.bf) mVar7;
                                            if (bfVar5.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                                                final MainAppScreens mainAppScreens4 = mainAppScreens3;
                                                MainAppScreens.LoggedIn loggedIn4 = (MainAppScreens.LoggedIn) mainAppScreens4;
                                                String str4 = loggedIn4.C;
                                                c67.p pVar = loggedIn4.D;
                                                final d45.g gVar6 = gVar5;
                                                boolean zN37 = bfVar5.N(gVar6) | bfVar5.N(mainAppScreens4);
                                                final g56.b9 b9Var4 = b9Var3;
                                                boolean zN38 = zN37 | bfVar5.N(b9Var4);
                                                final g67.w wVar7 = wVar5;
                                                boolean zN39 = zN38 | bfVar5.N(wVar7);
                                                final h80.b1 b1Var6 = b1Var5;
                                                boolean zN40 = zN39 | bfVar5.N(b1Var6);
                                                final g53.m mVar8 = mVar6;
                                                boolean zN41 = zN40 | bfVar5.N(mVar8);
                                                final Object obj39 = obj36;
                                                boolean zN42 = zN41 | bfVar5.N(obj39);
                                                final d48.x xVar5 = xVar4;
                                                boolean zN43 = bfVar5.N(xVar5) | zN42;
                                                final k64.n nVar7 = nVar6;
                                                boolean zN44 = bfVar5.N(nVar7) | zN43;
                                                final l lVar6 = lVar5;
                                                boolean zN45 = zN44 | bfVar5.N(lVar6);
                                                final p69.g gVar7 = gVar3;
                                                boolean zL13 = zN45 | bfVar5.L(gVar7);
                                                final jw jwVar2 = jwVar;
                                                boolean zL14 = bfVar5.L(jwVar2) | zL13;
                                                final ct ctVar4 = ctVar3;
                                                boolean zN46 = zL14 | bfVar5.N(ctVar4);
                                                final l08.j jVar11 = jVar8;
                                                boolean zN47 = zN46 | bfVar5.N(jVar11);
                                                final g56.d dVar5 = dVar4;
                                                boolean zN48 = zN47 | bfVar5.N(dVar5);
                                                final g9 g9Var4 = g9Var3;
                                                boolean zN49 = zN48 | bfVar5.N(g9Var4);
                                                Object objBV40 = bfVar5.BV();
                                                h9.bs bsVar4 = h9.l.B;
                                                if (zN49 || objBV40 == bsVar4) {
                                                    objBV40 = new p69.b() { // from class: d47.bq
                                                        @Override // p69.b
                                                        public final Object invoke() {
                                                            MainAppScreens mainAppScreens5 = mainAppScreens4;
                                                            com.anthropic.claude.app.main.r.G(gVar6, mainAppScreens5, b9Var4, wVar7, b1Var6, mVar8, obj39, xVar5, lVar6, gVar7, jwVar2, ctVar4, jVar11, dVar5, g9Var4, nVar7, null, null, ((MainAppScreens.LoggedIn) mainAppScreens5).B, 1179648);
                                                            return p51.b2.B;
                                                        }
                                                    };
                                                    bfVar5.CQ(objBV40);
                                                }
                                                p69.b bVar18 = (p69.b) objBV40;
                                                boolean zN50 = bfVar5.N(ctVar4) | bfVar5.N(mainAppScreens4);
                                                h9.c6 c6Var5 = c6Var3;
                                                boolean zL15 = zN50 | bfVar5.L(c6Var5);
                                                Object objBV41 = bfVar5.BV();
                                                if (zL15 || objBV41 == bsVar4) {
                                                    objBV41 = new c72.bg(ctVar4, mainAppScreens4, c6Var5, (byte) 7);
                                                    bfVar5.CQ(objBV41);
                                                }
                                                p69.b bVar19 = (p69.b) objBV41;
                                                db dbVar3 = dbVar2;
                                                boolean zN51 = bfVar5.N(dbVar3) | bfVar5.N(mainAppScreens4);
                                                Object objBV42 = bfVar5.BV();
                                                if (zN51 || objBV42 == bsVar4) {
                                                    objBV42 = new bh(dbVar3, mainAppScreens4, (byte) 3);
                                                    bfVar5.CQ(objBV42);
                                                }
                                                p69.b bVar20 = (p69.b) objBV42;
                                                boolean zN52 = bfVar5.N(ctVar4) | bfVar5.N(mainAppScreens4);
                                                Object objBV43 = bfVar5.BV();
                                                if (zN52 || objBV43 == bsVar4) {
                                                    objBV43 = new bh(ctVar4, mainAppScreens4, (byte) 4);
                                                    bfVar5.CQ(objBV43);
                                                }
                                                p69.b bVar21 = (p69.b) objBV43;
                                                p69.j jVar12 = jVar10;
                                                boolean zL16 = bfVar5.L(jVar12) | bfVar5.N(mainAppScreens4);
                                                Object objBV44 = bfVar5.BV();
                                                if (zL16 || objBV44 == bsVar4) {
                                                    objBV44 = new com.anthropic.claude.app.main.n(jVar12, mainAppScreens4);
                                                    bfVar5.CQ(objBV44);
                                                }
                                                p69.g gVar8 = (p69.g) objBV44;
                                                boolean zL17 = bfVar5.L(jwVar2);
                                                Object objBV45 = bfVar5.BV();
                                                if (zL17 || objBV45 == bsVar4) {
                                                    objBV45 = new br(jwVar2, (byte) 0);
                                                    bfVar5.CQ(objBV45);
                                                }
                                                com.anthropic.claude.app.main.loggedin.m.G(str4, pVar, bVar16, bVar18, bVar17, bVar19, bVar20, bVar21, gVar8, (p69.b) objBV45, wVar6, bfVar5, 0, 0);
                                            } else {
                                                bfVar5.C4();
                                            }
                                            return p51.b2.B;
                                        }
                                    }, bfVar4), bfVar4, 48);
                                    jwVar.B(xVar4.B, com.anthropic.claude.app.main.r.Q(hVar, bfVar4), bfVar4, 0);
                                    bfVar4.CD(-502391033);
                                    d48.cz.C(null, bfVar4, 0);
                                    bfVar4.Z(false);
                                } else {
                                    bfVar4.C4();
                                }
                                return p51.b2.B;
                            }
                        }, bfVar3), bfVar3, 25024, 0);
                        bfVar3.Z(false);
                        return b2Var3;
                    }
                    byte b78 = 2;
                    if (b == 2) {
                        bfVar3.CD(463606957);
                        p51.b2 b2Var6 = p51.b2.B;
                        boolean zL7 = bfVar3.L(bVar3);
                        Object objBV31 = bfVar3.BV();
                        byte b88 = 9;
                        if (zL7) {
                            d37.b6 b6Var4 = new d37.b6(bVar3, (byte) 9);
                            bfVar3.CQ(b6Var4);
                            obj9 = b6Var4;
                        } else {
                            obj9 = objBV31;
                            if (objBV31 == h9.l.B) {
                                d37.b6 b6Var5 = new d37.b6(bVar3, (byte) 9);
                                bfVar3.CQ(b6Var5);
                                obj9 = b6Var5;
                            }
                        }
                        h9.j.L(bfVar3, b2Var6, (p69.j) obj9);
                        g67.l lVar4 = (g67.l) g17.b.C(g67.l.class, bfVar3);
                        k64.n nVar6 = (k64.n) g17.b.C(k64.n.class, bfVar3);
                        t tVar2 = (t) g17.b.C(t.class, bfVar3);
                        Object objBV32 = bfVar3.BV();
                        if (objBV32 == h9.l.B) {
                            j06.j jVar8 = ((l51.b) jVar4.CG.getValue()).D;
                            ListIterator listIterator2 = jVar8.listIterator(jVar8.B());
                            do {
                                objPrevious = null;
                                if (!listIterator2.hasPrevious()) {
                                    break;
                                }
                                objPrevious = listIterator2.previous();
                            } while (!(((l39.b) objPrevious).B instanceof MainAppScreens.LoggedIn));
                            l39.b bVar14 = (l39.b) objPrevious;
                            MainAppScreens mainAppScreens3 = bVar14 != null ? (MainAppScreens) bVar14.B : null;
                            objBV32 = mainAppScreens3 instanceof MainAppScreens.LoggedIn ? (MainAppScreens.LoggedIn) mainAppScreens3 : null;
                            bfVar3.CQ(objBV32);
                        }
                        MainAppScreens.LoggedIn loggedIn3 = (MainAppScreens.LoggedIn) objBV32;
                        if (loggedIn3 == null || ((MainAppScreens.AddAccount) mainAppScreens).B) {
                            bfVar3.CD(463990918);
                            bfVar3.Z(false);
                            zP = false;
                        } else {
                            bfVar3.CD(2093177391);
                            zP = com.anthropic.claude.app.main.r.P((d48.x) g17.b.C(d48.x.class, bfVar3), bfVar3);
                            bfVar3.Z(false);
                        }
                        if (zP) {
                            bfVar3.CD(464035067);
                            p51.b2 b2Var7 = p51.b2.B;
                            boolean zN19 = bfVar3.N(jVar4);
                            if ((iIntValue & 112) != 32) {
                                z12 = false;
                                if ((iIntValue & 64) != 0 && bfVar3.N(mainAppScreens)) {
                                    z12 = true;
                                }
                            } else {
                                z12 = true;
                            }
                            boolean z20 = z12 | zN19;
                            Object objBV33 = bfVar3.BV();
                            if (z20) {
                                c67.t tVar3 = new c67.t(jVar4, mainAppScreens, (byte) 11);
                                bfVar3.CQ(tVar3);
                                obj10 = tVar3;
                            } else {
                                obj10 = objBV33;
                                if (objBV33 == h9.l.B) {
                                    c67.t tVar4 = new c67.t(jVar4, mainAppScreens, (byte) 11);
                                    bfVar3.CQ(tVar4);
                                    obj10 = tVar4;
                                }
                            }
                            h9.j.L(bfVar3, b2Var7, (p69.j) obj10);
                            bfVar3.Z(false);
                        } else {
                            bfVar3.CD(464337782);
                            bfVar3.Z(false);
                        }
                        Object objBV34 = bfVar3.BV();
                        h9.bs bsVar4 = h9.l.B;
                        Object objG = objBV34;
                        if (objBV34 == bsVar4) {
                            Iterable iterable = (Iterable) b1Var3.F.CF.getValue();
                            String str4 = ((MainAppScreens.AddAccount) mainAppScreens).D;
                            objG = d37.b5.G(!p52.b2.BQ(iterable, str4 != null ? new k32.c(str4) : null), bfVar3);
                        }
                        h9.c6 c6Var3 = (h9.c6) objG;
                        if (((Boolean) c6Var3.getValue()).booleanValue()) {
                            bfVar3.CD(464901238);
                            bfVar3.Z(false);
                            boolean zN20 = bfVar3.N(jVar4);
                            boolean z21 = true;
                            if ((iIntValue & 112) != 32 && ((iIntValue & 64) == 0 || !bfVar3.N(mainAppScreens))) {
                                z21 = false;
                            }
                            boolean z22 = z21 | zN20;
                            Object objBV35 = bfVar3.BV();
                            Object obj30 = objBV35;
                            if (z22 || objBV35 == bsVar4) {
                                bh bhVar2 = new bh(jVar4, mainAppScreens, str);
                                bfVar3.CQ(bhVar2);
                                obj30 = bhVar2;
                            }
                            io.sentry.config.b.Q((p69.b) obj30, null, i9.k.G(-626270689, new bj(mainAppScreens, hVar, xVar2, tVar2, jVar4, loggedIn3, ctVar2, lVar4, b9Var2, dVar2, mVar3, b1Var4, xVar3, nVar6, c6Var2), bfVar3), bfVar3, 3078);
                            bfVar3.Z(false);
                            return b2Var3;
                        }
                        bfVar3.CD(464606211);
                        p51.b2 b2Var8 = p51.b2.B;
                        boolean zN21 = bfVar3.N(b1Var3);
                        if ((iIntValue & 112) != 32) {
                            z11 = false;
                            if ((iIntValue & 64) != 0 && bfVar3.N(mainAppScreens)) {
                                z11 = true;
                            }
                        } else {
                            z11 = true;
                        }
                        boolean z23 = z11 | zN21;
                        Object objBV36 = bfVar3.BV();
                        Object obj31 = objBV36;
                        if (z23 || objBV36 == bsVar4) {
                            fh fhVar = new fh(b1Var3, mainAppScreens, c6Var3, b88);
                            bfVar3.CQ(fhVar);
                            obj31 = fhVar;
                        }
                        h9.j.L(bfVar3, b2Var8, (p69.j) obj31);
                        d45.cf.N(wVar4, 0, bfVar3, 0);
                        bfVar3.Z(false);
                        bfVar3.Z(false);
                        return b2Var3;
                    }
                    if (b != 3) {
                        if (b != 4) {
                            throw d37.b5.W(2092237188, false, bfVar3);
                        }
                        bfVar3.CD(477100172);
                        p51.b2 b2Var9 = p51.b2.B;
                        boolean zL8 = bfVar3.L(bVar3);
                        Object objBV37 = bfVar3.BV();
                        if (zL8) {
                            d37.b6 b6Var6 = new d37.b6(bVar3, (byte) 11);
                            bfVar3.CQ(b6Var6);
                            obj13 = b6Var6;
                        } else {
                            obj13 = objBV37;
                            if (objBV37 == h9.l.B) {
                                d37.b6 b6Var7 = new d37.b6(bVar3, (byte) 11);
                                bfVar3.CQ(b6Var7);
                                obj13 = b6Var7;
                            }
                        }
                        h9.j.L(bfVar3, b2Var9, (p69.j) obj13);
                        j93.d8.B(false, null, i9.k.G(468165904, new d45.bx(wVar4, b78), bfVar3), bfVar3, 384, 3);
                        bfVar3.Z(false);
                        return b2Var3;
                    }
                    bfVar3.CD(473856642);
                    p51.b2 b2Var10 = p51.b2.B;
                    boolean zL9 = bfVar3.L(bVar3);
                    Object objBV38 = bfVar3.BV();
                    if (zL9) {
                        d37.b6 b6Var8 = new d37.b6(bVar3, (byte) 10);
                        bfVar3.CQ(b6Var8);
                        obj11 = b6Var8;
                    } else {
                        obj11 = objBV38;
                        if (objBV38 == h9.l.B) {
                            d37.b6 b6Var9 = new d37.b6(bVar3, (byte) 10);
                            bfVar3.CQ(b6Var9);
                            obj11 = b6Var9;
                        }
                    }
                    h9.j.L(bfVar3, b2Var10, (p69.j) obj11);
                    Object objBV39 = bfVar3.BV();
                    if (objBV39 == h9.l.B) {
                        j06.j jVar9 = ((l51.b) jVar4.CG.getValue()).D;
                        ListIterator listIterator3 = jVar9.listIterator(jVar9.B());
                        do {
                            objPrevious2 = null;
                            if (!listIterator3.hasPrevious()) {
                                break;
                            }
                            objPrevious2 = listIterator3.previous();
                        } while (!(((l39.b) objPrevious2).B instanceof MainAppScreens.LoggedIn));
                        l39.b bVar15 = (l39.b) objPrevious2;
                        MainAppScreens mainAppScreens4 = bVar15 != null ? (MainAppScreens) bVar15.B : null;
                        objBV39 = mainAppScreens4 instanceof MainAppScreens.LoggedIn ? (MainAppScreens.LoggedIn) mainAppScreens4 : null;
                        bfVar3.CQ(objBV39);
                    }
                    MainAppScreens.LoggedIn loggedIn4 = (MainAppScreens.LoggedIn) objBV39;
                    boolean zL10 = bfVar3.L(loggedIn4);
                    Object objBV40 = bfVar3.BV();
                    if (zL10 || objBV40 == h9.l.B) {
                        if (loggedIn4 != null) {
                            String strD = ((g56.bb) dVar2).B(loggedIn4.B).D();
                            k32.dg dgVar = strD != null ? new k32.dg(strD) : null;
                            if (dgVar != null) {
                                str = dgVar.B;
                            }
                        }
                        objBV40 = str != 0 ? new k32.dg(str) : null;
                        bfVar3.CQ(objBV40);
                    }
                    k32.dg dgVar2 = (k32.dg) objBV40;
                    String str5 = dgVar2 != null ? dgVar2.B : null;
                    boolean zL11 = bfVar3.L(str5 != null ? new k32.dg(str5) : null) | bfVar3.L(mVar3) | bfVar3.L(loggedIn4);
                    Object objBV41 = bfVar3.BV();
                    if (zL11 || objBV41 == h9.l.B) {
                        String str6 = loggedIn4 != null ? loggedIn4.B : null;
                        if (str6 == null || str5 == null) {
                            fVar2 = null;
                        } else {
                            g16.b9 b9Var3 = g16.b9.H;
                            b9Var3.getClass();
                            String str7 = "UserScope:" + str6 + ":" + str5;
                            synchronized (mVar3.V) {
                                g16.b4 b4VarN2 = mVar3.B.N(b9Var3, str7);
                                if (b4VarN2 == null) {
                                    b4VarN2 = null;
                                }
                                fVar3 = b4VarN2 != null ? new g53.f(b4VarN2) : null;
                            }
                            g16.b2 b2Var11 = fVar3 != null ? fVar3.B : null;
                            if (b2Var11 != null) {
                                fVar2 = new g53.f(b2Var11);
                            } else {
                                fVar2 = null;
                            }
                        }
                        g16.b2 b2Var12 = fVar2 != null ? fVar2.B : null;
                        objBV41 = b2Var12 != null ? new g53.f(b2Var12) : null;
                        bfVar3.CQ(objBV41);
                    }
                    g53.f fVar8 = (g53.f) objBV41;
                    g16.b2 b2Var13 = fVar8 != null ? fVar8.B : null;
                    com.anthropic.claude.app.main.r.C(b2Var13, bfVar3, 0);
                    boolean zL12 = bfVar3.L(b2Var13 != null ? new g53.f(b2Var13) : null);
                    Object objBV42 = bfVar3.BV();
                    if (zL12 || objBV42 == h9.l.B) {
                        objBV42 = b2Var13 != null ? (g69.j) b2Var13.L(g69.j.class, null) : null;
                        bfVar3.CQ(objBV42);
                    }
                    g69.j jVar10 = (g69.j) objBV42;
                    boolean z24 = false;
                    if (loggedIn4 != null && str5 != null) {
                        String str8 = loggedIn4.B;
                        g16.b9.H.getClass();
                        String str9 = loggedIn4.G;
                        boolean z25 = b2Var13 != null;
                        g66.b4 b4VarD2 = wVar3.D(str9);
                        g66.b4 b4VarC = jVar10 != null ? jVar10.C() : null;
                        if ((b4VarD2 != null && !p70.q.H(((k32.c) b4VarD2.C).B, str8)) || (z25 && b4VarC != null && !p70.q.H(((k32.dg) b4VarC.C).B, str5))) {
                            z24 = true;
                        }
                    }
                    i9.d dVarG = i9.k.G(275875409, new d37.bp(cfVar2, jVar4, (byte) 3), bfVar3);
                    if (loggedIn4 != null) {
                        bfVar3.CD(2093572463);
                        zP2 = com.anthropic.claude.app.main.r.P((d48.x) g17.b.C(d48.x.class, bfVar3), bfVar3);
                        bfVar3.Z(false);
                    } else {
                        bfVar3.CD(476238150);
                        bfVar3.Z(false);
                        zP2 = false;
                    }
                    if (z24 || zP2) {
                        bfVar3.CD(476333976);
                        p51.b2 b2Var14 = p51.b2.B;
                        boolean zM = bfVar3.M(zP2) | bfVar3.N(jVar4);
                        Object objBV43 = bfVar3.BV();
                        if (zM) {
                            h4 h4Var = new h4(zP2, jVar4);
                            bfVar3.CQ(h4Var);
                            obj12 = h4Var;
                        } else {
                            obj12 = objBV43;
                            if (objBV43 == h9.l.B) {
                                h4 h4Var2 = new h4(zP2, jVar4);
                                bfVar3.CQ(h4Var2);
                                obj12 = h4Var2;
                            }
                        }
                        h9.j.L(bfVar3, b2Var14, (p69.j) obj12);
                        bfVar3.Z(false);
                    } else if (b2Var13 != null) {
                        bfVar3.CD(476651106);
                        q.B(b2Var13, mVar3, obj15, dVarG, bfVar3, 3136);
                        bfVar3.Z(false);
                    } else {
                        e8.l.B5(bfVar3, 476985224, 6, dVarG, bfVar3);
                        bfVar3.Z(false);
                    }
                    bfVar3.Z(false);
                    return b2Var3;
                }
            }, bfVar), bfVar, i101 | 3072 | ((i24 >> 21) & 112), 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jh(jVar, ctVar, gVar, xVar, cfVar, bVar, jVar2, bVar2, wVar, i);
        }
    }

    public static void G(d45.g gVar, MainAppScreens mainAppScreens, b9 b9Var, g67.w wVar, h80.b1 b1Var, g53.m mVar, Object obj, x xVar, d47.l lVar, p69.g gVar2, jw jwVar, d47.ct ctVar, l08.j jVar, g56.d dVar, g9 g9Var, k64.n nVar, lp lpVar, g35.h hVar, String str, int i) {
        g35.h hVarP;
        if ((i & 131072) != 0) {
            hVar = null;
        }
        if ((i & 262144) != 0) {
            str = null;
        }
        boolean z = (i & 524288) == 0;
        boolean z8 = (i & 1048576) == 0;
        gVar.B();
        g59.b1 b1Var2 = g59.b1.B;
        g59.b1.C("Closing account scope", new g59.b2[0], "Log");
        MainAppScreens.LoggedIn loggedIn = (MainAppScreens.LoggedIn) mainAppScreens;
        String strM = h.M(loggedIn.B, b9Var.R(), wVar.C(), b9Var.W(), new c38.q(b1Var, (byte) 22));
        boolean zL = mVar.L(new g53.n(loggedIn.B), obj);
        k64.k kVar = k64.k.CG;
        if (z8 && (hVarP = h.P(xVar, strM)) != null) {
            j78.cf.CK(nVar.F(), hVarP.B, null, kVar, null, false, 26);
        }
        if (strM == null) {
            String str2 = loggedIn.B;
            lVar.getClass();
            if (!z || !zL) {
                lVar.B(str2);
            }
        }
        gVar2.invoke(z ? g53.d.CF : g53.d.CG);
        g66.b4 b4VarD = null;
        if (strM != null && ((b4VarD = wVar.D(loggedIn.G)) == null || !p70.q.H(((k32.c) b4VarD.C).B, strM))) {
            b4VarD = null;
        }
        if (strM != null && b4VarD != null) {
            jwVar.C();
            d47.ct.C(ctVar, strM);
            MainAppScreens.LoggedIn loggedInN = h.N(dVar, strM, g9Var);
            loggedInN.C(b4VarD);
            jVar.H(new d47.c((byte) 8), new c08.g(new MainAppScreens[]{loggedInN}, (byte) 7));
            return;
        }
        if (strM != null) {
            String strH = h.H(dVar, strM, g9Var);
            lVar.C(strM, new d47.g(loggedIn.B, lpVar, strH, 0));
            K(gVar, jwVar, ctVar, jVar, wVar, strM, strH, g67.k.CJ, false);
        } else {
            jwVar.C();
            jVar.H(new d47.c((byte) 9), new c08.g(new MainAppScreens[]{new MainAppScreens.LoggedOut(lpVar, str, 2)}, (byte) 8));
            if (hVar != null) {
                j78.cf.CK(nVar.F(), hVar.B, null, kVar, null, false, 26);
            }
        }
    }

    public static final void H(g67.l lVar, d47.ct ctVar, jw jwVar, l08.j jVar, boolean z, String str, String str2) {
        g59.b1 b1Var = g59.b1.B;
        g59.b1.C("Requesting add-account flow", new g59.b2[0], "Log");
        lVar.C.L();
        ctVar.D(null);
        b7 b7Var = com.anthropic.claude.login.f.B;
        gt.JX.L();
        jm.JX.L();
        jwVar.C();
        jVar.H(new d47.c((byte) 10), new fs(new MainAppScreens.AddAccount(z, str, str2), (byte) 4));
    }

    public static /* synthetic */ void J(g67.l lVar, d47.ct ctVar, jw jwVar, l08.j jVar, boolean z, String str, int i) {
        if ((i & 32) != 0) {
            str = null;
        }
        H(lVar, ctVar, jwVar, jVar, z, str, null);
    }

    public static final void K(d45.g gVar, jw jwVar, d47.ct ctVar, l08.j jVar, g67.w wVar, String str, String str2, g67.k kVar, boolean z) {
        gVar.B();
        jwVar.C();
        d47.ct.C(ctVar, str);
        c65.b bVar = null;
        if (kVar == g67.k.CG && !z) {
            bVar = new c65.b();
        }
        MainAppScreens.LoggedIn loggedIn = new MainAppScreens.LoggedIn(str, str2, c67.p.CP, 0);
        loggedIn.CF = bVar;
        loggedIn.C(wVar.C());
        jVar.H(new d47.c((byte) 11), new c08.g(new MainAppScreens[]{loggedIn}, (byte) 9));
    }

    public static final void L(l08.j jVar, MainAppScreens mainAppScreens, d45.g gVar, g56.d dVar, g9 g9Var, d47.ct ctVar, b8 b8Var, z9.x xVar, d59.h hVar, k64.n nVar, b9 b9Var, d8 d8Var, boolean z) {
        if (p70.q.H(l01.b.K(jVar), mainAppScreens)) {
            MainAppScreens.LoggedOut loggedOut = (MainAppScreens.LoggedOut) mainAppScreens;
            d7 d7VarB2 = i13.t.B2(ctVar.B(), loggedOut.D, b9Var.R(), new b72.h(d8Var, (byte) 21));
            byte b = 0;
            if (d7VarB2 == null) {
                if (z) {
                    return;
                }
                jVar.H(new d47.c((byte) 21), new c08.g(new MainAppScreens[]{new MainAppScreens.LoggedOut(loggedOut.B, loggedOut.C + 1, loggedOut.D)}, (byte) 10));
                return;
            }
            String str = d7VarB2.JX;
            gVar.B();
            g56.bb bbVar = (g56.bb) dVar;
            g56.c cVarB = bbVar.B(str);
            String strH = h.H(bbVar, str, g9Var);
            if (strH == null) {
                strH = d7VarB2.JZ;
            }
            d47.ct.C(ctVar, str);
            MainAppScreens.LoggedIn loggedIn = new MainAppScreens.LoggedIn(str, strH, d7VarB2.K0, 0);
            jVar.H(new d47.c((byte) 22), new c08.g(new MainAppScreens[]{loggedIn}, (byte) 11));
            if (z) {
                p90.b9.BF(b8Var, null, 0, new d47.cf(new b00.b((Object) jVar, (Object) loggedIn, (byte) 27), xVar, cVarB.B(), nVar, hVar, b), 3);
            }
            p51.k kVar = z ? new p51.k("sign_in_dropped", "A signed-out window did not send a sign-in attempt and opened the account that another window of the app shows instead.") : new p51.k("login_scope_closed_elsewhere", "A signed-out window opened the account that another window of the app shows, after another sign-in screen closed the login scope that this window was using.");
            SilentException.B(new SilentException(e8.l.B8((String) kVar.CG, " Expected when a person uses two windows; nothing to fix.")), z.CF, v.T("signed_out_window", "opened_shown_account", (String) kVar.CF), 2);
        }
    }

    public static final void M(d45.g gVar, d47.ct ctVar, g56.d dVar, g9 g9Var, d0 d0Var, h80.b1 b1Var, g0 g0Var, d47.l lVar, g53.m mVar, b8 b8Var, l08.j jVar, String str, String str2, c67.p pVar) {
        d5 d5VarZ;
        gVar.B();
        cx cxVar = ctVar.B;
        ctVar.D = new cw(str, (g33.n) cxVar.B.invoke(new k32.c(str)), cxVar.B(str), true);
        g56.c cVarB = ((g56.bb) dVar).B(str);
        if (str2 == null) {
            g9Var.B(str);
            d5VarZ = null;
        } else {
            t tVar = g0Var.B;
            d38.t.C.getClass();
            d5VarZ = i45.c.Z(str, str2, d0Var, cVarB, b1Var, g9Var, g21.p.N(tVar, d38.t.K()), new hz(mVar, str, (byte) 1));
        }
        g66.b4 b4VarC = lVar.C(str, new d47.j(d5VarZ));
        String strN = d5VarZ != null ? i45.c.N(d5VarZ) : null;
        if (strN != null && !mVar.R(str) && !b1Var.D(str).C) {
            g16.b4 b4VarK = mVar.K(new g53.n(str));
            p90.b9.B5(b8Var.CG()).BM(new b63.b(((d45.r) b4VarK.G(d45.r.class, null)).B(strN, ((g12.j) b4VarK.G(g12.j.class, null)).B(), false, true), (byte) 23));
        }
        MainAppScreens.LoggedIn loggedIn = new MainAppScreens.LoggedIn(str, strN, pVar, 0);
        loggedIn.C(b4VarC);
        jVar.H(new d47.c((byte) 23), new c08.g(new MainAppScreens[]{loggedIn}, (byte) 12));
    }

    public static final boolean N(MainAppScreens.LoggedIn loggedIn, MainAppScreens.LoggedIn loggedIn2) {
        if (loggedIn != loggedIn2) {
            return p70.q.H(loggedIn.B, loggedIn2.B) && loggedIn.F > loggedIn2.F;
        }
        return true;
    }

    public static final boolean P(x xVar, bf bfVar) {
        xVar.getClass();
        final int iN = xVar.K().S.N();
        bfVar.CD(-206265016);
        g74.b0 b0VarD = g74.q.D(bfVar);
        boolean z = false;
        if (b0VarD == null) {
            bfVar.Z(false);
        } else {
            boolean zL = bfVar.L(b0VarD);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new fp(b0VarD.B, b0VarD.C);
                bfVar.CQ(objBV);
            }
            fp fpVar = (fp) objBV;
            List listB = tl.B(bfVar);
            if (b0.c.BD(b0VarD, fpVar, bfVar) != null) {
                z = true;
                break;
            }
            if (b0VarD.B() && (listB == null || !listB.isEmpty())) {
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    if (((h53.g) it.next()).F(fpVar.D)) {
                        z = true;
                        break;
                    }
                }
            }
            bfVar.Z(false);
        }
        final long j = ((g48.k) g17.b.C(g48.k.class, bfVar)).B;
        long[] jArr = (long[]) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, bfVar.K(j) | bfVar.J(iN), new p69.b() { // from class: d47.bp
            @Override // p69.b
            public final Object invoke() {
                return new long[]{j, iN};
            }
        }), bfVar, 0);
        if (z) {
            long j30 = iN;
            long j60 = jArr[0];
            long j68 = jArr[1];
            if (j60 != j) {
                j68 = 0;
            }
            if (j30 > j68) {
                return true;
            }
        }
        return false;
    }

    public static final p69.b Q(d59.h hVar, h9.m mVar) {
        boolean zF = hVar.F();
        boolean zL = ((bf) mVar).L(hVar);
        bf bfVar = (bf) mVar;
        boolean zM = bfVar.M(zF) | zL;
        Object objBV = bfVar.BV();
        if (zM || objBV == h9.l.B) {
            objBV = new dm(hVar, (byte) 3);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0048  */
    public static final MainAppScreens.LoggedIn R(g16.b2 b2Var) {
        g66.b4 b4Var;
        b9 b9Var = (b9) b2Var.G(b9.class, null);
        g67.w wVar = (g67.w) b2Var.G(g67.w.class, null);
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            g66.b4 b4VarC = wVar.C();
            g66.b4 b4VarB = wVar.B();
            j4.k.F(lVarB, lVarC, gVarG);
            if (b4VarC == null) {
                b4VarC = wVar.G;
            }
            if (b4VarC != null) {
                b4Var = b4VarC;
                if (((h80.b1) b2Var.G(h80.b1.class, null)).D(((k32.c) b4VarC.C).B).C) {
                    b4Var = null;
                }
            } else {
                b4Var = null;
            }
            j4.l lVarB2 = j4.k.B();
            p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
            j4.l lVarC2 = j4.k.C(lVarB2);
            String str = null;
            if (b4Var != null) {
                try {
                    k32.c cVar = new k32.c(((k32.c) b4Var.C).B);
                    if (!b9Var.W().contains(new k32.c(cVar.B))) {
                        cVar = null;
                    }
                    if (cVar != null) {
                        str = cVar.B;
                    }
                } catch (Throwable th) {
                    j4.k.F(lVarB2, lVarC2, gVarG2);
                    throw th;
                }
            }
            k32.c cVar2 = str != null ? new k32.c(str) : null;
            j4.k.F(lVarB2, lVarC2, gVarG2);
            String strR = cVar2 != null ? cVar2.B : null;
            if (strR == null && (strR = b9Var.R()) == null) {
                return null;
            }
            MainAppScreens.LoggedIn loggedInN = h.N((g56.d) b2Var.G(g56.d.class, null), strR, (g9) b2Var.G(g9.class, null));
            if (b4VarC != null) {
                b4VarB = b4Var;
            }
            loggedInN.C(b4VarB);
            return loggedInN;
        } catch (Throwable th2) {
            j4.k.F(lVarB, lVarC, gVarG);
            throw th2;
        }
    }
}
