package d71;

import android.content.Context;
import android.content.Intent;
import c70.vh;
import d72.rz;
import d98.b79;
import f16.b00;
import f16.bm2;
import f16.c42;
import f33.cx1;
import f33.db5;
import f36.tg;
import f36.xw;
import j18.dp7;
import j18.dv3;
import j84.bn0;
import j84.cq7;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hk implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    public /* synthetic */ hk(f44.l2 l2Var, boolean z, p69.b bVar, p69.b bVar2, h9.c6 c6Var, h9.c6 c6Var2) {
        this.CF = (byte) 11;
        this.CJ = l2Var;
        this.CG = z;
        this.CH = bVar;
        this.CK = bVar2;
        this.CL = c6Var;
        this.CM = c6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x038b  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        String str;
        n9.b9 b9Var;
        m1.bh bhVar;
        m1.bh bhVar2;
        f44.fd fdVar;
        p69.g gVar;
        boolean z;
        byte b = 19;
        Class cls = null;
        boolean z8 = false;
        byte b44 = 3;
        byte b56 = 2;
        byte b78 = 1;
        byte b88 = 0;
        switch (this.CF) {
            case 0:
                d69.fq fqVar = (d69.fq) this.CJ;
                boolean z10 = this.CG;
                h9.cj cjVar = (h9.cj) this.CK;
                p69.b bVar = (p69.b) this.CH;
                k51.bk bkVar = (k51.bk) this.CL;
                l4.c cVar = (l4.c) this.CM;
                fqVar.Z = new d38.x(z10, (Object) cjVar, (Object) bVar, (byte) 11);
                fqVar.B0 = new d67.l(fqVar, bkVar, cVar, b);
                return new dq(fqVar, b78);
            case 1:
                boolean z11 = this.CG;
                p69.k kVar = (p69.k) this.CJ;
                d72.m3 m3Var = (d72.m3) this.CK;
                p69.b bVar2 = (p69.b) this.CH;
                j6.w wVar = (j6.w) this.CL;
                d72.jg jgVar = (d72.jg) this.CM;
                e6.b1 b1Var = (e6.b1) obj;
                p51.b2 b2Var = p51.b2.B;
                lv lvVar = new lv(kVar, b56);
                if (z11) {
                    e6.b1.D(b1Var, "empty-words", null, new i9.d(-830469112, new d47.bd((Object) lvVar, (Object) m3Var, (Object) bVar2, (Object) wVar, (byte) 12), true), 2);
                } else {
                    if (kVar != null) {
                        e6.b1.D(b1Var, "banner", null, new i9.d(-1908408001, new d48.f(lvVar, (byte) 8), true), 2);
                    }
                    e6.b1.D(b1Var, "empty-words", null, new i9.d(-2008046355, new c27.b2(kVar, jgVar, wVar, (byte) 15), true), 2);
                }
                return b2Var;
            case 2:
                boolean z12 = this.CG;
                p69.g gVar2 = (p69.g) this.CJ;
                f04.f7 f7Var = (f04.f7) this.CK;
                b79 b79Var = (b79) this.CH;
                h70.b6 b6Var = (h70.b6) this.CL;
                h9.c6 c6Var = (h9.c6) this.CM;
                if (z12) {
                    gVar2.invoke(f7Var);
                } else if (((p80.t) c6Var.getValue()) == null) {
                    d98.mm mmVar = b79Var.B;
                    if (!mmVar.W0() || mmVar.PS()) {
                        gVar2.invoke(f7Var);
                    } else if (g36.s.H(mmVar.M4)) {
                        rz.C7(mmVar.X3.G.B, b6Var, d89.m7.Offline);
                        mmVar.QR.G(d98.rk.CH);
                    } else {
                        c6Var.setValue(new p80.v(p80.s.C()));
                    }
                }
                return p51.b2.B;
            case 3:
                p69.b bVar3 = (p69.b) this.CH;
                boolean z13 = this.CG;
                c68.b1 b1Var2 = (c68.b1) this.CJ;
                vh vhVar = (vh) this.CK;
                p69.g gVar3 = (p69.g) this.CL;
                h9.c6 c6Var2 = (h9.c6) this.CM;
                int iOrdinal = ((d14.f) obj).ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        return null;
                    }
                    return bVar3;
                }
                e04.q qVar = z13 ? new e04.q(b1Var2, vhVar, new e36.b1(gVar3, vhVar, (byte) 0), z8, (byte) 29) : null;
                if (qVar != null) {
                    return new e32.gf(qVar, c6Var2, (byte) 9);
                }
                return null;
            case 4:
                e81.f7 f7Var2 = (e81.f7) this.CJ;
                String str2 = (String) this.CK;
                boolean z14 = this.CG;
                Object obj2 = this.CL;
                p69.g gVar4 = (p69.g) this.CM;
                p69.b bVar4 = (p69.b) this.CH;
                Boolean bool = (Boolean) obj;
                f7Var2.CS.C(new e81.l(obj2, str2, z14));
                if (gVar4 == null && z14 && !p70.q.H(bool, Boolean.TRUE)) {
                    p90.b9.BF(f7Var2.X, null, 0, new e81.cs(f7Var2, (byte) 5), 3);
                }
                bVar4.invoke();
                return p51.b2.B;
            case 5:
                boolean z15 = this.CG;
                f15.j7 j7Var = (f15.j7) this.CJ;
                boolean[] zArr = (boolean[]) this.CK;
                db5 db5Var = (db5) this.CH;
                p92.p pVar = (p92.p) this.CL;
                p69.g gVar5 = (p69.g) this.CM;
                d27.g gVar6 = (d27.g) obj;
                if (z15) {
                    j7Var.D().L().L();
                }
                byte b100 = 0;
                if (!(gVar6 instanceof d27.f)) {
                    b100 = -2;
                    if (gVar6 instanceof d27.d) {
                        b100 = 1;
                    }
                }
                if (b100 == -1) {
                    o80.k.X();
                    return null;
                }
                if (b100 != 0) {
                    d27.d dVar = (d27.d) gVar6;
                    i93.m.BK(dVar, "Decision answer failed", null, 14);
                    if (pVar != null) {
                        pVar.G(new k42.g(new g35.h(f33.l5.B(dVar, db5Var.B.B1)), null, null, null, 0, 30));
                    }
                } else if (((d27.f) gVar6).CG == null && z15 && zArr[0] && (str = db5Var.R) != null) {
                    gVar5.invoke(new c42(str, null));
                }
                return p51.b2.B;
            case 6:
                boolean z16 = this.CG;
                m3.cf cfVar = (m3.cf) this.CJ;
                f43.r rVar = (f43.r) this.CK;
                i35.f fVar = (i35.f) this.CH;
                j6.w wVar2 = (j6.w) this.CL;
                m3.cf cfVar2 = (m3.cf) this.CM;
                e6.b1 b1Var3 = (e6.b1) obj;
                if (z16) {
                    e6.b1.D(b1Var3, "thread_notify_card", null, new i9.d(-358070501, new d65.b1((Object) cfVar, (Object) rVar, (Object) fVar, wVar2, (Object) cfVar2, (byte) 26), true), 2);
                }
                return p51.b2.B;
            case 7:
                List list = (List) this.CJ;
                e6.b1.G((e6.b1) obj, list.size(), new d06.v(list, (byte) 17), new i9.d(1137706521, new f09.bx(list, (p69.g) this.CK, this.CG, (Map) this.CH, (p69.g) this.CL, (p69.g) this.CM), true), 4);
                return p51.b2.B;
            case 8:
                String str3 = (String) this.CJ;
                List list2 = (List) this.CK;
                i9.d dVar2 = (i9.d) this.CH;
                dv3 dv3Var = (dv3) this.CL;
                boolean z17 = this.CG;
                String str4 = (String) this.CM;
                e6.b1 b1Var4 = (e6.b1) obj;
                if (str3 != null) {
                    e6.b1.D(b1Var4, null, null, new i9.d(-1822460940, new d51.bx(str3, (byte) 22), true), 3);
                }
                f07.bb.BQ(b1Var4, list2, dVar2);
                dp7 dp7VarC5 = f07.bb.C5(dv3Var);
                if (dp7VarC5 != null) {
                    e6.b1.D(b1Var4, null, null, new i9.d(-1037624590, new d52.c((Object) dp7VarC5, z17, (Object) str4, (Object) dv3Var, (byte) 20), true), 3);
                }
                j18.cp cpVar = dv3Var.K4;
                if (cpVar != null) {
                    e6.b1.D(b1Var4, null, null, new i9.d(-1726486475, new bm2(cpVar, (byte) 24), true), 3);
                }
                if (dv3Var.F()) {
                    i9.d dVar3 = f07.l.B;
                    if (dVar3 == null) {
                        dVar3 = new i9.d(-1369070417, new b00((byte) 25), false);
                        f07.l.B = dVar3;
                    }
                    e6.b1.D(b1Var4, null, null, dVar3, 3);
                }
                return p51.b2.B;
            case 9:
                List list3 = (List) this.CJ;
                f19.b bVar5 = (f19.b) this.CK;
                String str5 = (String) this.CH;
                dv3 dv3Var2 = (dv3) this.CL;
                boolean z18 = this.CG;
                String str6 = (String) this.CM;
                e6.b1 b1Var5 = (e6.b1) obj;
                e6.b1.G(b1Var5, list3.size(), new d06.v(list3, (byte) 20), new i9.d(774694753, new d68.gc(bVar5, list3, str5, b), true), 4);
                e6.b1.D(b1Var5, null, null, new i9.d(1816651352, new d7((Object) dv3Var2, z18, (Object) str6, (byte) 21), true), 3);
                return p51.b2.B;
            case 10:
                f4.cf cfVar3 = (f4.cf) this.CJ;
                h9.cj cjVar2 = cfVar3.S;
                boolean z19 = this.CG;
                m4.dt dtVar = (m4.dt) this.CK;
                g8.cq cqVar = (g8.cq) this.CH;
                n9.b4 b4Var = (n9.b4) this.CL;
                n9.w wVar3 = (n9.w) this.CM;
                m1.bh bhVar3 = (m1.bh) obj;
                cfVar3.K = bhVar3;
                f4.d6 d6VarG = cfVar3.G();
                if (d6VarG != null) {
                    d6VarG.C = bhVar3;
                }
                if (z19) {
                    if (cfVar3.C() == f4.c0.CG) {
                        if (((Boolean) cfVar3.P.getValue()).booleanValue() && dtVar.C()) {
                            cqVar.B6();
                        } else {
                            cqVar.Z();
                        }
                        cfVar3.Q.setValue(Boolean.valueOf(f07.bb.CB(cqVar, true)));
                        cfVar3.R.setValue(Boolean.valueOf(f07.bb.CB(cqVar, false)));
                        cjVar2.setValue(Boolean.valueOf(n4.br.F(b4Var.C)));
                    } else if (cfVar3.C() == f4.c0.CH) {
                        cjVar2.setValue(Boolean.valueOf(f07.bb.CB(cqVar, true)));
                    }
                    f4.c6.B2(cfVar3, b4Var, wVar3);
                    f4.d6 d6VarG2 = cfVar3.G();
                    if (d6VarG2 != null && (b9Var = cfVar3.G) != null && cfVar3.D() && (bhVar = d6VarG2.C) != null && bhVar.H() && (bhVar2 = d6VarG2.D) != null) {
                        n4.bn bnVar = d6VarG2.B;
                        cx1 cx1Var = new cx1(bhVar, b56);
                        k2.f fVarD = g8.c0.D(bhVar);
                        k2.f fVarBV = bhVar.BV(bhVar2, false);
                        if (p70.q.H((n9.b9) b9Var.B.C.get(), b9Var)) {
                            b9Var.C.H(b4Var, wVar3, bnVar, cx1Var, fVarD, fVarBV);
                        }
                    }
                }
                return p51.b2.B;
            case 11:
                f44.l2 l2Var = (f44.l2) this.CJ;
                boolean z20 = this.CG;
                p69.b bVar6 = (p69.b) this.CH;
                p69.b bVar7 = (p69.b) this.CK;
                h9.c6 c6Var3 = (h9.c6) this.CL;
                h9.c6 c6Var4 = (h9.c6) this.CM;
                k1.b6 b6Var2 = (k1.b6) obj;
                boolean zB = l2Var.B();
                l2Var.L.setValue(Boolean.valueOf(b6Var2.B()));
                if (zB && !b6Var2.B() && ((fdVar = (f44.fd) c6Var3.getValue()) == null || !fdVar.B(l2Var))) {
                    if (!z20 || (!(l2Var.C() || (l2Var.G() && p79.x.D1(l2Var.F()))) || ((Boolean) c6Var4.getValue()).booleanValue())) {
                        bVar7.invoke();
                    } else {
                        l2Var.G = true;
                        bVar6.invoke();
                        l2Var.G = false;
                    }
                }
                return p51.b2.B;
            case 12:
                return ((f72.c0) obj).K((String) this.CJ, this.CG, ((Boolean) ((f72.b6) this.CK).C.get()).booleanValue(), (String) this.CH, (String) this.CL, (Set) this.CM);
            case 13:
                String str7 = (String) this.CJ;
                g39.s sVar = (g39.s) this.CK;
                boolean z21 = this.CG;
                Context context = (Context) this.CH;
                String str8 = (String) this.CL;
                String str9 = (String) this.CM;
                Intent intent = (Intent) obj;
                if (str7 != null) {
                    intent.putExtras(new g42.s(sVar.CF, z21, null, null, null, null, null, null, null, null, null, null, null).B38(context, str7, str8, str9, null));
                    intent.putExtra("com.anthropic.claude.intent.extra.FAILED_ANSWER_NOTICE", true);
                }
                return p51.b2.B;
            case 14:
                p90.c7[] c7VarArr = (p90.c7[]) this.CJ;
                h14.b bVar8 = (h14.b) this.CK;
                k65.w wVar4 = (k65.w) this.CL;
                p69.b bVar9 = (p69.b) this.CH;
                boolean z22 = this.CG;
                h14.c1 c1Var = (h14.c1) this.CM;
                b65.c cVar2 = (b65.c) obj;
                float f = cVar2.C;
                p90.c7 c7Var = c7VarArr[0];
                if (c7Var != null) {
                    c7Var.J(null);
                }
                if (bVar8 != null && (gVar = bVar8.CG) != null) {
                    gVar.invoke(cVar2);
                }
                if (wVar4 != null) {
                    Boolean boolValueOf = Boolean.valueOf(cVar2.B == 1);
                    float f22 = cVar2.F;
                    d3.ck ckVar = k65.w.BT;
                    wVar4.D(f, boolValueOf, f22, Float.NaN);
                } else if (((Boolean) bVar9.invoke()).booleanValue() && !z22) {
                    c1Var.G.F(j93.cp.V.B(f));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                boolean z23 = this.CG;
                String str10 = (String) this.CJ;
                String str11 = (String) this.CK;
                h75.l7 l7Var = (h75.l7) this.CH;
                h9.c6 c6Var5 = (h9.c6) this.CL;
                h9.c6 c6Var6 = (h9.c6) this.CM;
                n1.b9 b9Var2 = (n1.b9) obj;
                if (z23) {
                    n1.b6.BQ(str10, b9Var2);
                } else {
                    n1.b6.B6(b9Var2, p52.v.S(new n1.k(str11, new h38.g((Object) l7Var, (Object) c6Var5, (Object) c6Var6, (byte) 24))));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                boolean z24 = this.CG;
                b05.cp cpVar2 = (b05.cp) this.CJ;
                i05.cn cnVar = (i05.cn) this.CK;
                String str12 = (String) this.CH;
                List list4 = (List) this.CL;
                p69.j jVar = (p69.j) this.CM;
                p70.b2 b2Var2 = new p70.b2();
                if (z24) {
                    z = cpVar2.BQ() != null;
                }
                b2Var2.CF = z;
                i05.b7 b7Var = new i05.b7(b2Var2);
                cpVar2.CD(b7Var);
                i05.dr drVar = null;
                if (cnVar != null) {
                    h93.c0 c0Var = new h93.c0(jVar, b2Var2, (byte) 25);
                    int i = cnVar.G + 1;
                    cnVar.G = i;
                    drVar = new i05.dr(str12, i, c0Var);
                    cnVar.F.add(drVar);
                }
                h85.bw bwVar = new h85.bw((Object) jVar, (Object) b2Var2, (Object) cpVar2, (byte) 22);
                if (list4 != null) {
                    list4.add(bwVar);
                }
                return new xw(cpVar2, b7Var, drVar, cnVar, list4, bwVar, (byte) 3);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                String str13 = (String) this.CJ;
                boolean z25 = this.CG;
                String str14 = (String) this.CK;
                i50.fh fhVar = (i50.fh) this.CH;
                i50.x xVar = (i50.x) this.CL;
                i50.w wVar5 = (i50.w) this.CM;
                n1.b9 b9Var3 = (n1.b9) obj;
                if (str13 != null) {
                    n1.b6.BQ(str13, b9Var3);
                }
                if (z25) {
                    n1.b6.B6(b9Var3, p52.v.S(new n1.k(str14, new i50.b1(fhVar, xVar, wVar5, (byte) 1))));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                j93.x xVar2 = (j93.x) this.CJ;
                boolean z26 = this.CG;
                d3.g gVar7 = (d3.g) this.CK;
                h9.dq dqVar = (h9.dq) this.CH;
                h9.dq dqVar2 = (h9.dq) this.CL;
                h9.dq dqVar3 = (h9.dq) this.CM;
                k6.f fVar2 = (k6.f) obj;
                long J = fVar2.J();
                float fD9 = fVar2.D9(24.0f);
                float fB = d98.fq.B((Number) dqVar.getValue(), fVar2.D9(8.0f), m90.jk.C4(Math.max(fD9, k2.h.H(J) / 2.0f), fD9, p76.v.J(((Number) gVar7.G()).floatValue(), 0.0f, 1.0f)));
                j93.s sVar2 = xVar2.B;
                k6.h.BZ(fVar2, sVar2.BK(), 0L, 0L, (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L), null, 0.0f, 246);
                fVar2.F1();
                i50.c5.BJ(fVar2.D9(0.5f), fB, 1.0f, xVar2.DH, fVar2);
                float fJ = p76.v.J(((Number) dqVar2.getValue()).floatValue(), 0.0f, 1.0f);
                if (fJ > 0.0f) {
                    i50.c5.BJ(fVar2.D9(1.5f), fB, fJ, sVar2.DR(), fVar2);
                    long jDR = sVar2.DR();
                    long jBC = sVar2.BC();
                    float fJ2 = p76.v.J(1.0f - ((Number) dqVar.getValue()).floatValue(), 0.0f, 1.0f) * (fVar2.D9(5.0f) + (fVar2.D9(2.0f) * ((Number) dqVar3.getValue()).floatValue())) * fJ;
                    if (fJ2 >= 0.5f) {
                        float f59 = 2.0f * fB;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(z26 ? 0.0f : Float.intBitsToFloat((int) (fVar2.J() >> 32)) - (2.0f * fB))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.J() & 4294967295L)) - f59)) & 4294967295L);
                        float f83 = z26 ? 102.0f : 12.0f;
                        k6.h.CZ(fVar2, jBC, f83, 66.0f, false, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f59)) << 32) | (((long) Float.floatToRawIntBits(f59)) & 4294967295L), 0.0f, new k6.m(1.8f * fJ2, 0.0f, 1, 0, null, 26), 832);
                        k6.h.CZ(fVar2, jDR, f83, 66.0f, false, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f59)) << 32) | (((long) Float.floatToRawIntBits(f59)) & 4294967295L), 0.0f, new k6.m(fJ2, 0.0f, 1, 0, null, 26), 832);
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j26.b bVar10 = (j26.b) this.CJ;
                j20.c7 c7Var2 = (j20.c7) this.CK;
                j21.c cVar3 = (j21.c) this.CH;
                j24.d4 d4Var = (j24.d4) this.CL;
                boolean z27 = this.CG;
                p90.b8 b8Var = (p90.b8) this.CM;
                h12.x xVar3 = (h12.x) obj;
                xVar3.B(true, new i9.d(-2003063139, new j22.b(c7Var2, bVar10, b88), true));
                if (bVar10 != null && c7Var2.P0()) {
                    xVar3.B(true, new i9.d(-2079500062, new j20.j(c7Var2, b44), true));
                }
                if (bVar10 != null) {
                    xVar3.B(true, new i9.d(594346123, new j22.b(c7Var2, bVar10, b78), true));
                }
                if (cVar3 != null) {
                    xVar3.B(true, new i9.d(1007252330, new tg((Object) c7Var2, (Object) d4Var, (Object) cVar3, z27, (Object) b8Var, (byte) 14), true));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                j83.f3 f3Var = (j83.f3) this.CJ;
                boolean z28 = this.CG;
                j83.dh dhVar = (j83.dh) this.CK;
                String str15 = (String) this.CH;
                j83.f4 f4Var = (j83.f4) this.CL;
                j83.gz gzVar = ((j83.f4) this.CM).D;
                j83.jm jmVar = (j83.jm) obj;
                j83.f3 f3VarB38 = j83.f3.B38(f3Var, null, null, null, null, 0, false, false, false, null, f3Var.W + 1, null, false, null, null, 4063231);
                if (z28 && (jmVar == null || !jmVar.G || !jmVar.K || j83.f3.B38(f3Var.B39(jmVar), null, null, null, f3Var.P, 0, false, false, false, null, 0, null, false, null, null, 4192255).B40(dhVar.G(jmVar.B), str15))) {
                    return f4Var;
                }
                if (jmVar == null) {
                    return j83.f3.B38(f3VarB38, null, null, null, null, 0, false, false, false, str15, 0, null, false, null, null, 4128767).B41(j83.fh.CM, dhVar.H(), gzVar, null);
                }
                return !jmVar.G ? f3VarB38.B41(j83.fj.CM, dhVar.H(), gzVar, null) : f3Var.B39(jmVar).B41(j83.fk.CM, dhVar.G(jmVar.B), gzVar, null);
            case 21:
                cq7 cq7Var = (cq7) this.CJ;
                k1.p pVar2 = (k1.p) this.CK;
                l4.c cVar4 = (l4.c) this.CM;
                k61.cc ccVar = (k61.cc) this.CH;
                return new j84.p6(cq7Var, pVar2, cVar4, ccVar, new j80.bb(0, ccVar, cls, "", "0a4e8c556022", 0, (byte) 28), (j84.b3) obj, this.CG, (j84.kr) this.CL, new d54.pb(ccVar, (byte) 5));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p90.z zVar = (p90.z) this.CJ;
                boolean z29 = this.CG;
                p90.z zVar2 = (p90.z) this.CK;
                f36.hj hjVar = (f36.hj) this.CH;
                bn0 bn0Var = (bn0) this.CL;
                p90.cx cxVar = (p90.cx) this.CM;
                if (zVar != null) {
                    ((p90.b0) zVar).C5(Boolean.valueOf(z29));
                }
                if (zVar2 != null) {
                    ((p90.b0) zVar2).C5(Boolean.FALSE);
                }
                if (hjVar != null) {
                    hjVar.B(false);
                }
                if (bn0Var.BM == cxVar) {
                    bn0Var.B1(j84.b.CF);
                }
                if (bn0Var.BM == cxVar) {
                    bn0Var.BM();
                }
                if (bn0Var.BM == cxVar && !bn0Var.W) {
                    bn0Var.BD(null);
                    bn0Var.N = null;
                }
                return p51.b2.B;
            default:
                p51.k kVar2 = (p51.k) obj;
                return new p34.b2(this.CG, (p34.w) this.CJ, (p34.w) this.CK, (o58.b4) this.CH, (d3.p) this.CL, (d3.p) this.CM, ((Number) kVar2.CF).floatValue(), ((Boolean) kVar2.CG).booleanValue());
        }
    }

    public /* synthetic */ hk(cq7 cq7Var, k1.p pVar, l4.c cVar, k61.h hVar, boolean z, j84.kr krVar) {
        this.CF = (byte) 21;
        this.CJ = cq7Var;
        this.CK = pVar;
        this.CM = cVar;
        this.CH = hVar;
        this.CG = z;
        this.CL = krVar;
    }

    public /* synthetic */ hk(p90.c7[] c7VarArr, h14.b bVar, k65.w wVar, p69.b bVar2, boolean z, h14.c1 c1Var) {
        this.CF = (byte) 14;
        this.CJ = c7VarArr;
        this.CK = bVar;
        this.CL = wVar;
        this.CH = bVar2;
        this.CG = z;
        this.CM = c1Var;
    }

    public /* synthetic */ hk(e81.f7 f7Var, String str, boolean z, Object obj, p69.g gVar, p69.b bVar) {
        this.CF = (byte) 4;
        this.CJ = f7Var;
        this.CK = str;
        this.CG = z;
        this.CL = obj;
        this.CM = gVar;
        this.CH = bVar;
    }

    public /* synthetic */ hk(p69.b bVar, boolean z, c68.b1 b1Var, vh vhVar, p69.g gVar, h9.c6 c6Var) {
        this.CF = (byte) 3;
        this.CH = bVar;
        this.CG = z;
        this.CJ = b1Var;
        this.CK = vhVar;
        this.CL = gVar;
        this.CM = c6Var;
    }

    public /* synthetic */ hk(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CH = obj3;
        this.CL = obj4;
        this.CG = z;
        this.CM = obj5;
    }

    public /* synthetic */ hk(Object obj, Object obj2, boolean z, Object obj3, Object obj4, Object obj5, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CG = z;
        this.CH = obj3;
        this.CL = obj4;
        this.CM = obj5;
    }

    public /* synthetic */ hk(Object obj, boolean z, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CG = z;
        this.CK = obj2;
        this.CH = obj3;
        this.CL = obj4;
        this.CM = obj5;
    }

    public /* synthetic */ hk(boolean z, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.CF = b;
        this.CG = z;
        this.CJ = obj;
        this.CK = obj2;
        this.CH = obj3;
        this.CL = obj4;
        this.CM = obj5;
    }
}
