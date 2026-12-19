package l02;

import d37.k2;
import d71.jl;
import d98.w9;
import io.sentry.hl;
import j84.ch3;
import j84.cw3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k51.kf;
import k56.l7;
import k73.gn;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes2.dex */
public final class fv {
    public final h9.cj B;
    public final h9.c6 C;
    public final h9.cj D;
    public int F;
    public final h9.cj G;
    public final h9.cj H;
    public final h9.cj J;
    public final h9.cj K;
    public h6.b L;

    public fv(h9.cj cjVar, cq cqVar, h9.c6 c6Var, int i) {
        this.B = cjVar;
        this.C = c6Var;
        this.D = h9.j.BH(cqVar);
        if (i == 0) {
            i = 0;
            if (cqVar == null) {
                i = 1;
            }
        }
        this.F = i;
        this.G = h9.j.BH(null);
        this.H = h9.j.BH(null);
        this.J = h9.j.BH(Boolean.FALSE);
        this.K = h9.j.BH(null);
    }

    public static float B4(fv fvVar, int i, float f, float f22) {
        o6.h hVarB7 = fvVar.B7(f, f22);
        return fvVar.B3(i, f, f22, hVarB7 != null ? hVarB7.CF : fvVar.V(f, f22));
    }

    public static final void D(m4.dj djVar, h9.c6 c6Var, h9.dq dqVar, h9.c6 c6Var2, x xVar) {
        if (!((Boolean) c6Var.getValue()).booleanValue() || ((Boolean) dqVar.getValue()).booleanValue()) {
            return;
        }
        djVar.B();
        ((p69.g) c6Var2.getValue()).invoke(xVar);
    }

    public static void H(fv fvVar, cq cqVar, p69.b bVar, p69.b bVar2, o6.d dVar, p90.b8 b8Var, float f, kf kfVar, int i) {
        if ((i & 32) != 0) {
            f = 0.0f;
        }
        if ((i & 64) != 0) {
            kfVar = null;
        }
        fq fqVarM = fvVar.M();
        if ((fqVarM != null ? (cq) fqVarM.D() : null) == cqVar) {
            return;
        }
        fvVar.S(((o6.h) bVar.invoke()).CF, ((o6.h) bVar2.invoke()).CF);
        float fV = fvVar.V(((o6.h) bVar.invoke()).CF, ((o6.h) bVar2.invoke()).CF);
        p69.g gVarH = kfVar == null ? null : fw.H(fV, dVar, kfVar);
        p90.cx cxVarQ = Q(fV, new w9(fvVar.B6(cqVar, ((o6.h) bVar.invoke()).CF, ((o6.h) bVar2.invoke()).CF), (byte) 4), f, dVar, b8Var, new k87.bc_((byte) 26), new cw3(fvVar, bVar, bVar2, gVarH, (byte) 22));
        if (gVarH == null) {
            gVarH = new df((byte) 16);
        }
        fq fqVar = new fq(cqVar, cxVarQ, gVarH);
        fvVar.G.setValue(fqVar);
        fvVar.D.setValue(cqVar);
        cxVarQ.BM(new gn(fvVar, fqVar, bVar, bVar2));
        cxVarQ.C4();
    }

    public static void J(fv fvVar, int i, p69.b bVar, p69.b bVar2, o6.d dVar, p90.b8 b8Var, float f, kf kfVar, int i24) {
        if ((i24 & 32) != 0) {
            f = 0.0f;
        }
        if ((i24 & 64) != 0) {
            kfVar = null;
        }
        fq fqVarN = fvVar.N();
        g35.h hVar = fqVarN != null ? (g35.h) fqVarN.D() : null;
        if (hVar == null || hVar.B != i) {
            fvVar.B5(((o6.h) bVar.invoke()).CF, ((o6.h) bVar2.invoke()).CF);
            float fB0 = fvVar.B0(((o6.h) bVar.invoke()).CF, ((o6.h) bVar2.invoke()).CF);
            e0.p pVarH = kfVar != null ? fw.H(fB0, dVar, kfVar) : null;
            k2 k2Var = new k2((Object) fvVar, i, (Object) bVar, (Object) bVar2, (byte) 26);
            p70.b4 b4Var = new p70.b4();
            b4Var.CF = fB0;
            p70.b7 b7Var = new p70.b7();
            p90.cx cxVarQ = Q(fB0, k2Var, f, dVar, b8Var, new d44.fb((Object) fvVar, i, (Object) pVarH, (Object) bVar, (Object) bVar2, (byte) 18), new fs(fvVar, b7Var, b4Var, bVar, bVar2, pVarH));
            g35.h hVar2 = new g35.h(i);
            p69.g dfVar = pVarH;
            if (pVarH == null) {
                dfVar = new df((byte) 14);
            }
            fq fqVar = new fq(hVar2, cxVarQ, dfVar, o6.h.D(((o6.h) k2Var.invoke()).CF, fB0) > 0);
            b7Var.CF = fqVar;
            fvVar.H.setValue(fqVar);
            cxVarQ.BM(new k74.b(fvVar, b7Var, (byte) 27));
            cxVarQ.C4();
        }
    }

    public static p90.cx Q(float f, p69.b bVar, float f22, o6.d dVar, p90.b8 b8Var, p69.b bVar2, p69.j jVar) {
        float fD9 = dVar.D9((((o6.h) bVar.invoke()).CF - f) + 0.0f);
        return p90.b9.BF(b8Var, null, 2, new ft(Math.abs(fD9), fD9 * f22 > 0.0f ? Math.abs(f22) : 0.0f, bVar2, bVar, jVar, f), 1);
    }

    public final void B(p69.b bVar, final float f, boolean z, p69.g gVar, p69.b bVar2, p69.g gVar2, p69.b bVar3, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-186051474);
        int iGQ = g51.d.GQ(bfVar, bVar3, i, g51.d.GM(bfVar, gVar2, i, g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, gVar, i, g51.d.BC(bfVar, z, i, g51.d.R(bfVar, f, i, g51.d.G5(bfVar, bVar, i, i)))))));
        j6.s sVar = j6.s.CF;
        int iF9 = g51.d.F9(bfVar, this, i, g51.d.DS(bfVar, sVar, i, iGQ));
        if (g51.d.J7(bfVar, iF9)) {
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d37.b5.D(bfVar);
            }
            final e2.s sVar2 = (e2.s) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new dw();
                bfVar.CQ(objBV2);
            }
            final dw dwVar = (dw) objBV2;
            final boolean z8 = bfVar.Q(m4.cm.N) == o6.r.CF;
            p58.f fVar = null;
            final j6.w wVarC = e0.ct.C(sVar, e0.ct.F((p69.g) g51.r.C(bfVar, g51.r.D(iF9, 2048) | bfVar.L(dVar), new ch3(gVar, dVar, (byte) 1)), bfVar, 0), e0.ds.CG, false, sVar2, (p69.k) g51.r.C(bfVar, g51.r.D(iF9, 16384), new b7.q((Object) bVar2, fVar, (byte) 11)), (p69.k) g51.r.C(bfVar, g51.r.D(iF9, 131072), new f07.k(gVar2, fVar, (byte) 4)), !z8, 20);
            h9.c6 c6VarBS = h9.j.BS(bVar3, bfVar);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.dl.C(new k87.bq(c6VarBS, (byte) 18));
                bfVar.CQ(objBV3);
            }
            final h9.dq dqVar = (h9.dq) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = h9.dl.C(new j25.dg(dqVar, (byte) 22));
                bfVar.CQ(objBV4);
            }
            d6.B(z, sVar2, ((Boolean) ((h9.dq) objBV4).getValue()).booleanValue(), i9.k.G(475378762, new d71.df(f, z, dwVar, wVarC), bfVar), e4.dn.B2(e4.q.B1(sVar, (p69.g) g51.r.C(bfVar, g51.r.D(iF9, 4), new k56.c4(bVar, (byte) 15))), d6.C), 0L, i9.k.G(191560728, new p69.k() { // from class: l02.fk
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    p69.j jVar = (p69.j) obj;
                    h9.m mVar2 = (h9.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (g51.d.J6(mVar2, g51.d.G5(mVar2, jVar, iIntValue, iIntValue))) {
                        this.CF.C(f, sVar2, dwVar, z8, (p69.b) g51.r.C(mVar2, false, new j25.dg(dqVar, (byte) 23)), wVarC, i9.k.G(1598897251, new g94.n(jVar, (byte) 27), mVar2), mVar2, 1598000);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((iF9 >> 6) & 14) | 1575984, 32);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f25.b3(this, bVar, f, z, gVar, bVar2, gVar2, bVar3, i);
        }
    }

    public final float B0(float f, float f22) {
        g35.h hVarK = K();
        if (hVarK != null) {
            return B4(this, hVarK.B, f, f22);
        }
        return P() ? B3(R.string._0_resource_name_obfuscated_res_0x7f14186e, f, f22, V(f, f22)) : ((fz) this.B.getValue()).B38(f, f22).B39();
    }

    public final List B1(float f, float f22) {
        o6.h hVarB7 = B7(f, f22);
        float fV = hVarB7 != null ? hVarB7.CF : V(f, f22);
        fr frVar = new fr(R.string._0_resource_name_obfuscated_res_0x7f14186d, B3(R.string._0_resource_name_obfuscated_res_0x7f14186d, f, f22, fV), s.CF);
        boolean zBooleanValue = ((Boolean) this.C.getValue()).booleanValue();
        int i = R.string._0_resource_name_obfuscated_res_0x7f141866;
        if (zBooleanValue) {
            i = R.string._0_resource_name_obfuscated_res_0x7f14186e;
        }
        return fw.B(p52.v.T(frVar, new fr(i, B3(i, f, f22, fV), s.CG), new fr(R.string._0_resource_name_obfuscated_res_0x7f14186f, B3(R.string._0_resource_name_obfuscated_res_0x7f14186f, f, f22, fV), s.CH)), new df((byte) 19));
    }

    public final boolean B2(fq fqVar, float f, float f22) {
        cq cqVarL = L();
        return (cqVarL == cq.Even || cqVarL == cq.ListWidest) && fqVar.F(B0(f, f22), B4(this, ((g35.h) fqVar.D()).B, f, f22));
    }

    public final float B3(int i, float f, float f22, float f59) {
        float fMin = 0.0f;
        if (i != R.string._0_resource_name_obfuscated_res_0x7f14186d) {
            if (i == R.string._0_resource_name_obfuscated_res_0x7f141866) {
                fMin = (((((f - f59) + 0.0f) - ((f22 * 2.0f) + 0.0f)) + 0.0f) / 2.0f) + 0.0f;
            } else if (i == R.string._0_resource_name_obfuscated_res_0x7f14186e) {
                float fB = d37.b5.B(f22, 2.0f, 0.0f, (f - f59) + 0.0f, 0.0f);
                float f83 = fw.B;
                fMin = Math.min((f / 2.0f) + 0.0f, (fB - 400.0f) + 0.0f);
            } else {
                fMin = f;
                if (i != R.string._0_resource_name_obfuscated_res_0x7f14186f) {
                    hl.F("not a place of the side pane: ".concat("StringKey(native=" + i + ")"));
                    return 0.0f;
                }
            }
        }
        return B8(fMin, f, f22, f59).B38(f, f22).B39();
    }

    public final void B5(float f, float f22) {
        p90.c7 c7VarB;
        R(f, f22);
        if (P()) {
            this.B.setValue(B8(B0(f, f22), f, f22, V(f, f22)));
        }
        fq fqVarN = N();
        if (fqVarN != null && (c7VarB = fqVarN.B()) != null) {
            ((p90.cm) c7VarB).J(null);
        }
        this.H.setValue(null);
    }

    public final float B6(cq cqVar, float f, float f22) {
        int iOrdinal = cqVar.ordinal();
        float fB0 = 0.0f;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2 && iOrdinal != 4) {
                    fB0 = f;
                }
            } else if (P()) {
                float f59 = fw.B;
                fB0 = Math.max((((f / 4.0f) + 0.0f) - f22) + 0.0f, Math.min(400.0f, (((((f - 360.0f) + 0.0f) / 2.0f) + 0.0f) - f22) + 0.0f));
            } else {
                fB0 = 0.0f + (((((f - B0(f, f22)) + 0.0f) - ((f22 * 2.0f) + 0.0f)) + 0.0f) / 2.0f);
            }
        }
        return ((fz) this.B.getValue()).B40(fB0, f, f22).B38(f, f22).B38();
    }

    public final o6.h B7(float f, float f22) {
        cq cqVar;
        fq fqVarM = M();
        if (fqVarM == null || (cqVar = (cq) fqVarM.D()) == null) {
            return null;
        }
        if (cqVar != cq.Even && cqVar != cq.ListWidest) {
            cqVar = null;
        }
        if (cqVar != null) {
            return new o6.h(B6(cqVar, f, f22));
        }
        return null;
    }

    public final fz B8(float f, float f22, float f59, float f83) {
        return ((fz) this.B.getValue()).B40(f83, f22, f59).B41(f, f22, f59);
    }

    public final void C(final float f, final e2.s sVar, final dw dwVar, final boolean z, p69.b bVar, final j6.w wVar, final i9.d dVar, h9.m mVar, int i) {
        final String strS;
        final String strS2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1321874157);
        int iGQ = g51.d.GQ(bfVar, dVar, i, g51.d.CT(bfVar, wVar, i, g51.d.GJ(bfVar, bVar, i, g51.d.BV(bfVar, z, i, g51.d.HB(bfVar, dwVar, i, g51.d.V(bfVar, sVar, i, g51.d.B(bfVar, f, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            final fn fnVar = (fn) bVar.invoke();
            final h9.c6 c6VarS = b0.c.S(sVar, bfVar, (iGQ >> 3) & 14);
            g35.h hVarC = fnVar.C();
            if (hVarC == null) {
                bfVar.CD(-601403846);
                bfVar.Z(false);
                strS = null;
            } else {
                bfVar.CD(-601403845);
                strS = g35.f.S(hVarC.B, bfVar);
                bfVar.Z(false);
            }
            if (strS == null) {
                bfVar.CD(-989230491);
                strS = q.R(bfVar);
            } else {
                bfVar.CD(-989231855);
            }
            bfVar.Z(false);
            g35.h hVarH = fnVar.H();
            if (hVarH == null) {
                bfVar.CD(-601304646);
                bfVar.Z(false);
                strS2 = null;
            } else {
                bfVar.CD(-601304645);
                strS2 = g35.f.S(hVarH.B, bfVar);
                bfVar.Z(false);
            }
            final String strQ = q.Q(g35.f.S(fnVar.F(), bfVar), bfVar);
            final boolean zB = fnVar.B();
            bfVar.CD(-989217446);
            List<d7> listG = fnVar.G();
            if (!zB) {
                listG = null;
            }
            if (listG == null) {
                listG = p52.b9.CF;
            }
            final ArrayList arrayList = new ArrayList(p52.b3.B5(listG, 10));
            for (d7 d7Var : listG) {
                arrayList.add(new n1.k(g35.f.S(d7Var.B(), bfVar), (p69.b) g51.r.C(bfVar, bfVar.L(c6VarS) | bfVar.N(d7Var), new k87.cg((Object) d7Var, (Object) c6VarS, (byte) 25))));
            }
            bfVar.Z(false);
            final l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
            final h9.dq dqVar = (h9.dq) bfVar.Q(l7.F);
            final k56.cw cwVarBM = k56.q.BM(bfVar);
            final m4.dj djVar = (m4.dj) bfVar.Q(m4.cm.Z);
            final h9.c6 c6VarBS = h9.j.BS(fnVar.D(), bfVar);
            final h9.c6 c6VarBS2 = h9.j.BS(Boolean.valueOf(zB), bfVar);
            final p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.L(djVar), new fl(djVar, c6VarBS2, c6VarS, c6VarBS, (byte) 0));
            h9.j.C(m4.cm.W.B(cwVarBM), i9.k.G(-212191315, new p69.j() { // from class: l02.fm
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
                    h9.m mVar2 = (h9.m) obj;
                    if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                        j6.m mVar3 = j6.c.CK;
                        boolean z8 = true;
                        j6.w wVarS = k3.k.S(e4.dn.Z(j6.s.CF, d6.C, d6.F), new j47.c(z8, (Object) dqVar, (Object) new br(f), (byte) 20));
                        k56.cw cwVar = cwVarBM;
                        boolean z10 = zB;
                        j6.w wVarBH = k56.q.BH(wVarS, cwVar, z10);
                        dw dwVar2 = dwVar;
                        j6.w wVarC = l8.bd.C(wVarBH, dwVar2, new d81.bg(dwVar2, (byte) 23));
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        h9.dq dqVar2 = c6VarS;
                        boolean zL = bfVar2.L(dqVar2);
                        fn fnVar2 = fnVar;
                        j6.w wVarBJ = k56.q.BJ(wVarC.TS(b4.CF), new d3((p69.g) g51.r.C(bfVar2, zL | bfVar2.N(fnVar2), new k74.b(fnVar2, dqVar2, (byte) 28)), z));
                        h9.c6 c6Var = c6VarBS2;
                        p69.b bVar3 = (p69.b) g51.r.C(bfVar2, bfVar2.L(c6Var), new k87.bq(c6Var, (byte) 25));
                        boolean zL2 = bfVar2.L(c6Var) | bfVar2.L(dqVar2);
                        m4.dj djVar2 = djVar;
                        boolean zN = zL2 | bfVar2.N(djVar2);
                        h9.c6 c6Var2 = c6VarBS;
                        j6.w wVarTS = l8.v.B(q.P(wVarBJ, sVar, cVar, bVar3, bVar2, (p69.g) g51.r.C(bfVar2, zN | bfVar2.L(c6Var2), new gn(djVar2, c6Var, dqVar2, c6Var2, (byte) 10))), k56.b.G, false).TS(wVar);
                        String str = strS;
                        boolean zL3 = bfVar2.L(str);
                        String str2 = strS2;
                        boolean zL4 = zL3 | bfVar2.L(str2) | bfVar2.M(z10);
                        String str3 = strQ;
                        boolean zL5 = zL4 | bfVar2.L(str3) | bfVar2.L(c6Var) | bfVar2.L(dqVar2) | bfVar2.N(djVar2) | bfVar2.L(c6Var2);
                        ArrayList arrayList2 = arrayList;
                        dVar.invoke(bfVar2, d37.b5.L(mVar3, false, bfVar2, n1.x.B(wVarTS, (p69.g) g51.r.C(bfVar2, zL5 | bfVar2.N(arrayList2), new jl(str, str2, z10, str3, arrayList2, djVar2, c6Var, dqVar2, c6Var2))), 0));
                        bfVar2.Z(true);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f25.b3(this, f, sVar, dwVar, z, bVar, wVar, dVar, i);
        }
    }

    public final void F(float f, float f22, j6.w wVar, p69.g gVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(24230986);
        int iCT = g51.d.CT(bfVar, this, i, g51.d.GL(bfVar, bVar, i, 4, g51.d.GH(bfVar, gVar, i, 4, g51.d.BN(bfVar, wVar, i, 4, g51.d.R(bfVar, f22, i, g51.d.B(bfVar, f, i, i))))));
        if (g51.d.J5(bfVar, iCT)) {
            h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
            h9.c6 c6VarBS3 = h9.j.BS(new o6.h(f), bfVar);
            h9.c6 c6VarBS4 = h9.j.BS(new o6.h(f22), bfVar);
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iCT, 131076) | g51.r.D(iCT, 32), new e84.j(this, f, f22)), bfVar);
            h9.j.J(this, (p69.g) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4), new ff(this, c6VarBS3, c6VarBS4, (byte) 2)), bfVar);
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4) | bfVar.L(dVar) | bfVar.N(b8Var), new fg(this, dVar, b8Var, c6VarBS3, c6VarBS4, (byte) 2));
            p69.j jVar = (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS2) | g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4) | bfVar.L(dVar) | bfVar.N(b8Var) | bfVar.L(c6VarBS), new fh(this, dVar, b8Var, c6VarBS2, c6VarBS3, c6VarBS4, c6VarBS, (byte) 1));
            byte b = 4;
            B((p69.b) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4), new fj(this, c6VarBS3, c6VarBS4, b)), ((o6.h) c6VarBS4.getValue()).CF, false, (p69.g) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4), new ff(this, c6VarBS3, c6VarBS4, b)), (p69.b) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4), new fj(this, c6VarBS3, c6VarBS4, (byte) 5)), (p69.g) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4) | bfVar.L(dVar) | bfVar.N(b8Var), new fg(this, dVar, b8Var, c6VarBS3, c6VarBS4, (byte) 3)), (p69.b) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4) | bfVar.L(gVar2) | bfVar.L(jVar), new fc(this, c6VarBS3, c6VarBS4, gVar2, jVar, (byte) 0)), bfVar, ((iCT << 15) & 29360128) | 384 | ((iCT << 9) & 234881024));
            wVar = j6.s.CF;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fd(this, f, f22, wVar, gVar, bVar, i, (byte) 1);
        }
    }

    public final void G(float f, float f22, j6.w wVar, p69.g gVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-980530601);
        int iCT = g51.d.CT(bfVar, this, i, g51.d.GL(bfVar, bVar, i, 4, g51.d.GH(bfVar, gVar, i, 4, g51.d.BN(bfVar, wVar, i, 4, g51.d.R(bfVar, f22, i, g51.d.B(bfVar, f, i, i))))));
        if (g51.d.J5(bfVar, iCT)) {
            h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
            h9.c6 c6VarBS3 = h9.j.BS(new o6.h(f), bfVar);
            h9.c6 c6VarBS4 = h9.j.BS(new o6.h(f22), bfVar);
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            h9.j.J(this, (p69.g) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4), new ff(this, c6VarBS3, c6VarBS4, (byte) 0)), bfVar);
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4) | bfVar.L(dVar) | bfVar.N(b8Var), new fg(this, dVar, b8Var, c6VarBS3, c6VarBS4, (byte) 0));
            boolean zL = bfVar.L(c6VarBS2) | g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4) | bfVar.L(dVar) | bfVar.N(b8Var) | bfVar.L(c6VarBS);
            byte b = 0;
            p69.j jVar = (p69.j) g51.r.C(bfVar, zL, new fh(this, dVar, b8Var, c6VarBS2, c6VarBS3, c6VarBS4, c6VarBS, b));
            byte b44 = 1;
            byte b56 = 1;
            B((p69.b) g51.r.C(bfVar, bfVar.L(c6VarBS3) | g51.r.D(iCT, 131072) | bfVar.L(c6VarBS4), new fj(this, c6VarBS3, c6VarBS4, b)), ((o6.h) c6VarBS4.getValue()).CF, true, (p69.g) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4), new ff(this, c6VarBS3, c6VarBS4, b44)), (p69.b) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4), new fj(this, c6VarBS3, c6VarBS4, b44)), (p69.g) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4) | bfVar.L(dVar) | bfVar.N(b8Var), new fg(this, dVar, b8Var, c6VarBS3, c6VarBS4, b56)), (p69.b) g51.r.C(bfVar, g51.r.D(iCT, 131072) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS4) | bfVar.L(gVar2) | bfVar.L(jVar), new fc(this, c6VarBS3, c6VarBS4, gVar2, jVar, b56)), bfVar, ((iCT << 15) & 29360128) | 384 | ((iCT << 9) & 234881024));
            wVar = j6.s.CF;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fd(this, f, f22, wVar, gVar, bVar, i, (byte) 0);
        }
    }

    public final g35.h K() {
        cq cqVarL;
        g35.h hVar = (g35.h) this.K.getValue();
        if (hVar == null || L() == null || (cqVarL = L()) == cq.Even || cqVarL == cq.ListWidest) {
            return null;
        }
        return hVar;
    }

    public final cq L() {
        cq cqVar;
        fq fqVarM = M();
        return (fqVarM == null || (cqVar = (cq) fqVarM.D()) == null) ? (cq) this.D.getValue() : cqVar;
    }

    public final fq M() {
        return (fq) this.G.getValue();
    }

    public final fq N() {
        return (fq) this.H.getValue();
    }

    public final boolean P() {
        return ((Boolean) this.C.getValue()).booleanValue() && ((fz) this.B.getValue()).B39();
    }

    public final void R(float f, float f22) {
        g35.h hVarK = K();
        if (hVarK != null) {
            this.B.setValue(B8(B4(this, hVarK.B, f, f22), f, f22, V(f, f22)));
        }
        this.K.setValue(null);
    }

    public final void S(float f, float f22) {
        p90.c7 c7VarB;
        R(f, f22);
        this.F = 0;
        float fV = V(f, f22);
        fq fqVarM = M();
        if (fqVarM != null && (c7VarB = fqVarM.B()) != null) {
            ((p90.cm) c7VarB).J(null);
        }
        this.G.setValue(null);
        W(fV, f, f22);
        this.D.setValue(null);
    }

    public final float T(float f, float f22) {
        fq fqVarM = M();
        return fqVarM != null ? B6((cq) fqVarM.D(), f, f22) : V(f, f22);
    }

    public final float V(float f, float f22) {
        cq cqVar = (cq) this.D.getValue();
        return (cqVar == null || M() != null) ? ((fz) this.B.getValue()).B38(f, f22).B38() : B6(cqVar, f, f22);
    }

    public final void W(float f, float f22, float f59) {
        h9.cj cjVar = this.B;
        cjVar.setValue(((fz) cjVar.getValue()).B40(f, f22, f59));
    }

    public final void X(float f, float f22, float f59) {
        cq cqVarL;
        p69.g gVarC;
        o6.h hVarB7 = B7(f22, f59);
        float fB39 = B8(f, f22, f59, hVarB7 != null ? hVarB7.CF : V(f22, f59)).B38(f22, f59).B39();
        float fAbs = Math.abs((fB39 - B0(f22, f59)) + 0.0f);
        float f83 = fw.B;
        if (fAbs >= 0.01f && ((cqVarL = L()) == cq.Even || cqVarL == cq.ListWidest)) {
            fq fqVarM = M();
            o6.h hVarB8 = B7(f22, f59);
            S(f22, f59);
            if (hVarB8 != null) {
                W(hVarB8.CF, f22, f59);
                if (fqVarM != null && (gVarC = fqVarM.C()) != null) {
                    gVarC.invoke(new o6.h(V(f22, f59)));
                }
            }
            this.F = 2;
        }
        this.B.setValue(B8(fB39, f22, f59, V(f22, f59)));
    }

    public final cq Z(float f, float f22, float f59) {
        Iterator it = fw.B(fw.C, new k87.b2(this, f22, f59)).iterator();
        if (!it.hasNext()) {
            o80.k.B1();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            float fAbs = Math.abs((B6((cq) next, f22, f59) - f) + 0.0f);
            do {
                Object next2 = it.next();
                float fAbs2 = Math.abs((B6((cq) next2, f22, f59) - f) + 0.0f);
                if (Float.compare(fAbs, fAbs2) > 0) {
                    next = next2;
                    fAbs = fAbs2;
                }
            } while (it.hasNext());
        }
        return (cq) next;
    }
}
