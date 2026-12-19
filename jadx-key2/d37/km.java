package d37;

import android.net.Uri;
import c70.ss;
import d54.lw;
import d54.wc;
import d71.q0;
import d72.m2;
import d72.mc;
import d98.b79;
import d98.dq3;
import d98.mm;
import d98.sn;
import f15.ms;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class km extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km(d71.q qVar, Object obj, d68.bm bmVar) {
        super(1, null);
        this.CH = (byte) 13;
        this.CK = qVar;
        this.CL = obj;
        this.CM = bmVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cb A[PHI: r3
      0x00cb: PHI (r3v74 java.lang.Object) = (r3v0 java.lang.Object), (r3v80 java.lang.Object) binds: [B:26:0x00b1, B:28:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        ss ssVar;
        d72.jg jgVar;
        h29.bv bvVar;
        p69.g gVar;
        e32.hm hmVarVV;
        e32.hm hmVarVV2;
        Object objBQ = obj;
        byte b = 4;
        byte b44 = 9;
        byte b56 = 15;
        byte b78 = 3;
        byte b88 = 1;
        byte b100 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        byte b101 = 20;
        switch (this.CH) {
            case 0:
                i35.f fVar = (i35.f) this.CK;
                p59.b bVar = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    boolean zD = fVar.D();
                    boolean zG = fVar.G();
                    if (zD) {
                        ssVar = ss.AUTHORIZED;
                    } else {
                        ssVar = zG ? ss.DENIED : ss.NOT_DETERMINED;
                    }
                    f43.g gVar2 = (f43.g) this.CL;
                    b00.b bVar2 = new b00.b(this.CM, (Object) ssVar, (byte) 14);
                    this.CJ = true;
                    gVar2.getClass();
                    if (gVar2.L(bVar2, new f41.d2(gVar2, this, b78)) == bVar) {
                        return bVar;
                    }
                }
                return p51.b2.B;
            case 1:
                p59.b bVar3 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                d44.db dbVar = ((d44.cs) this.CK).W;
                l04.fd fdVar = (l04.fd) this.CL;
                p69.g gVar3 = (p69.g) this.CM;
                this.CJ = true;
                Object objInvoke = dbVar.invoke(fdVar, gVar3, this);
                return objInvoke == bVar3 ? bVar3 : objInvoke;
            case 2:
                p59.b bVar4 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    b61.b bVar5 = new b61.b((h9.c6) this.CL, b);
                    long j = ((p80.j) ((b6.bd) this.CK).invoke()).CF;
                    g4 g4Var = new g4((h9.c6) this.CM, (byte) 2);
                    this.CJ = true;
                    int i = d44.z.D;
                    if (p90.b9.T(new d44.x(bVar5, j, g4Var), this) == bVar4) {
                        return bVar4;
                    }
                }
                return p51.b2.B;
            case 3:
                d51.b1 b1Var = (d51.b1) this.CM;
                com.anthropic.claude.app.onboarding.f fVar2 = (com.anthropic.claude.app.onboarding.f) this.CK;
                p59.b bVar6 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                d56.s sVar = fVar2.JX;
                ArrayList arrayListCZ = p52.b2.CZ((ArrayList) this.CL, d56.bp.C(b1Var.G));
                Boolean bool = b1Var.D;
                c78.d8 d8Var = null;
                if (bool != null) {
                    c78.d7 d7Var = bool.booleanValue() ? c78.d7.CF : c78.d7.CG;
                    fVar2.K7.getClass();
                    d8Var = new c78.d8(d7Var);
                }
                this.CJ = true;
                c78.n nVar = (c78.n) sVar.C;
                Object objC = nVar.C(new c78.c(arrayListCZ, d8Var), new c78.m(nVar, this, objArr == true ? 1 : 0));
                return objC == bVar6 ? bVar6 : objC;
            case 4:
                l08.j jVar = (l08.j) this.CK;
                p59.b bVar7 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX = h9.j.BX(new d45.cr(jVar, b44));
                    com.anthropic.claude.app.onboarding.m mVar = new com.anthropic.claude.app.onboarding.m((com.anthropic.claude.app.onboarding.b) this.CL, (com.anthropic.claude.app.onboarding.f) this.CM, jVar);
                    this.CJ = true;
                    if (cgVarBX.B(mVar, this) == bVar7) {
                        return bVar7;
                    }
                }
                return p51.b2.B;
            case 5:
                p59.b bVar8 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.q qVar = (p93.q) this.CK;
                    k32.f fVar3 = new k32.f(((j29.bd) this.CL).B);
                    this.CJ = true;
                    if (qVar.emit(fVar3, this) == bVar8) {
                        return bVar8;
                    }
                }
                ((j29.b3) this.CM).C(null);
                return p51.b2.B;
            case 6:
                p59.b bVar9 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                p90.b8 b8Var = ((wc) this.CK).T;
                d55.ct ctVar = new d55.ct((e81.f7) this.CL, (String) this.CM, objArr2 == true ? 1 : 0);
                this.CJ = true;
                Map map = d55.c4.B;
                Object objC2 = p90.b9.C2(d55.c4.C, new k6(p90.b9.M(b8Var, null, 0, new c86.s(ctVar, b44), 3), b88), this);
                return objC2 == bVar9 ? bVar9 : objC2;
            case 7:
                p59.b bVar10 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                d64.dm dmVar = (d64.dm) this.CK;
                d64.dc dcVar = dmVar.D;
                String str = dmVar.B;
                d64.bh bhVar = (d64.bh) this.CL;
                String str2 = bhVar.B;
                String str3 = bhVar.C;
                String str4 = (String) this.CM;
                boolean zBooleanValue = ((Boolean) dmVar.L.invoke()).booleanValue();
                this.CJ = true;
                dcVar.getClass();
                Object objF = dcVar.F(str, str2, str3, str4, zBooleanValue, new d64.d9(dcVar, this, (byte) 3));
                return objF == bVar10 ? bVar10 : objF;
            case 8:
                p59.b bVar11 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                p58.k kVarB4 = ((p90.b8) this.CK).CG().B4(p90.b5.CG);
                d68.z zVar = new d68.z((d70.x) this.CL, (String) this.CM, b88);
                this.CJ = true;
                Object objBX = p90.b9.BX(kVarB4, zVar, this);
                return objBX == bVar11 ? bVar11 : objBX;
            case 9:
                String str5 = (String) this.CM;
                d68.jk jkVar = (d68.jk) this.CL;
                p59.b bVar12 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    if (((d68.fr) this.CK).G.invoke() == d68.c9.CF) {
                        return Boolean.FALSE;
                    }
                    jkVar.B(p52.v.S(str5 != null ? new k32.c2(str5) : null));
                    long j30 = d68.b2.D;
                    lw lwVar = new lw(jkVar, str5, b101);
                    this.CJ = true;
                    if (p90.b9.C2(j30, lwVar, this) == bVar12) {
                        return bVar12;
                    }
                }
                return Boolean.valueOf(jkVar.F.get(k32.c2.B(str5)) instanceof d68.jf);
            case 10:
                p59.b bVar13 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                d68.j9 j9Var = (d68.j9) this.CK;
                c79.dd ddVar = j9Var.B;
                String str6 = j9Var.C;
                List list = (List) this.CL;
                Long l = (Long) this.CM;
                this.CJ = true;
                Object objP = ((c79.dg) ddVar).P(str6, list, null, null, false, l, this);
                return objP == bVar13 ? bVar13 : objP;
            case 11:
                p59.b bVar14 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    if (!((Boolean) ((d67.l) this.CK).invoke()).booleanValue()) {
                        return d68.fj.CH;
                    }
                    d70.x xVar = (d70.x) this.CL;
                    d68.bm bmVar = ((d68.gl) this.CM).B.C;
                    this.CJ = true;
                    objBQ = xVar.BQ(bmVar, new c67.bp(xVar, this, b56));
                    if (objBQ == bVar14) {
                        return bVar14;
                    }
                }
                return (d68.fj) objBQ;
            case 12:
                p59.b bVar15 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    d68.f3 f3Var = (d68.f3) this.CK;
                    if (f3Var == null) {
                        return new d68.f0(d68.dz.Unsupported, true, 4);
                    }
                    ms msVar = (ms) this.CL;
                    d68.dk dkVar = (d68.dk) this.CM;
                    this.CJ = true;
                    msVar.getClass();
                    objBQ = msVar.B(dkVar, f3Var, new d71.kb(msVar, this, b78));
                    if (objBQ == bVar15) {
                        return bVar15;
                    }
                }
                return (d68.f2) objBQ;
            case 13:
                p59.b bVar16 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    long j60 = q0.F;
                    d69.fp fpVar = new d69.fp((d71.q) this.CK, this.CL, (d68.bm) this.CM);
                    this.CJ = true;
                    objBQ = p90.b9.C2(j60, fpVar, this);
                    if (objBQ == bVar16) {
                        return bVar16;
                    }
                }
                return Boolean.valueOf(p70.q.H(objBQ, Boolean.TRUE));
            case 14:
                Object obj2 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                d72.gq gqVar = ((d72.d3) this.CK).F;
                Object wVar = new k32.w(((d72.d5) this.CL).JX);
                String str7 = (String) ((p70.b7) this.CM).CF;
                Object djVar = str7 != null ? new k32.dj(str7) : null;
                this.CJ = true;
                Object objInvoke2 = gqVar.invoke(wVar, djVar, this);
                return objInvoke2 == obj2 ? obj2 : objInvoke2;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p59.b bVar17 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ && (bvVar = (jgVar = (d72.jg) this.CK).KK) != null) {
                    d00.b5 b5Var = (d00.b5) this.CL;
                    m2 m2Var = new m2(jgVar, (h9.c6) this.CM, b88);
                    this.CJ = true;
                    if (bvVar.B(b5Var, m2Var, new f98.j(bvVar, this, (byte) 18)) == bVar17) {
                        return bVar17;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p59.b bVar18 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                d72.gv gvVar = ((mc) this.CK).J;
                k32.c2 c2Var = new k32.c2((String) this.CL);
                k32.dg dgVar = new k32.dg((String) this.CM);
                this.CJ = true;
                Object objInvoke3 = gvVar.invoke(c2Var, dgVar, this);
                return objInvoke3 == bVar18 ? bVar18 : objInvoke3;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p59.b bVar19 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                d77.fs fsVar = (d77.fs) this.CK;
                Uri uri = (Uri) this.CL;
                d77.fp fpVar2 = new d77.fp(fsVar, (d77.ff) this.CM, objArr3 == true ? 1 : 0, b88);
                this.CJ = true;
                fsVar.getClass();
                Object objP6 = fsVar.P6(uri, fpVar2, new c72.c7(fsVar, this, b101));
                return objP6 == bVar19 ? bVar19 : objP6;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p59.b bVar20 = p59.b.CF;
                p51.j.F(obj);
                byte b102 = 11;
                if (!this.CJ) {
                    d94.c2 c2Var2 = (d94.c2) this.CK;
                    com.anthropic.voice.c cVar = (com.anthropic.voice.c) this.CL;
                    this.CJ = true;
                    if (c2Var2.L(cVar, new c67.s(c2Var2, this, b102)) == bVar20) {
                        return bVar20;
                    }
                }
                ((d94.h) this.CM).P = new d89.h6(b102);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p59.b bVar21 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                mm mmVar = (mm) this.CK;
                j04.k kVar = mmVar.K4;
                String str8 = mmVar.CK.F;
                String str9 = ((k26.c) this.CL).B;
                String str10 = (String) this.CM;
                this.CJ = true;
                kVar.getClass();
                Object objB = kVar.B(str8, str9, str10, new i87.j(kVar, this, (byte) 19));
                return objB == bVar21 ? bVar21 : objB;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                mm mmVar2 = (mm) this.CK;
                p59.b bVar22 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p80.h hVar = p80.j.CG;
                    long jW = p80.l.W(1, p80.m.SECONDS);
                    d89.r rVar = new d89.r(mmVar2, (String) this.CL, (ArrayList) this.CM, b101);
                    this.CJ = true;
                    objBQ = p90.b9.C2(jW, rVar, this);
                    if (objBQ == bVar22) {
                        return bVar22;
                    }
                }
                p90.b9.Z(mmVar2.KH);
                return objBQ;
            case 21:
                k42.t tVar = (k42.t) this.CK;
                p59.b bVar23 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    b79 b79Var = (b79) this.CL;
                    e92.gt gtVar = b79Var.J;
                    p69.b bVar24 = b79Var.H;
                    h0.jh jhVar = (h0.jh) this.CM;
                    int i24 = sn.C;
                    k42.c cVar2 = tVar instanceof k42.c ? (k42.c) tVar : null;
                    String str11 = cVar2 != null ? cVar2.K0 : null;
                    Set setBC = p52.bs.BC(str11 != null ? new k32.d5(str11) : null);
                    h0.jh jhVar2 = gtVar.D;
                    if (!tVar.equals(e52.fj.B)) {
                        jhVar2 = null;
                    }
                    d77.bd bdVar = new d77.bd(bVar24, gtVar, jhVar, jhVar2, setBC, (byte) 9);
                    h16.b4 b4Var = new h16.b4(tVar, (h0.j9) null, 6);
                    this.CJ = true;
                    if (f89.p.CT(bdVar, b4Var, this) == bVar23) {
                        return bVar23;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p59.b bVar25 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    gVar = (p69.g) this.CK;
                } else {
                    gVar = (p69.g) this.CL;
                    e63.v vVar = (e63.v) this.CM;
                    this.CK = gVar;
                    this.CJ = true;
                    objBQ = vVar.JZ.V(this);
                    if (objBQ == bVar25) {
                        return bVar25;
                    }
                }
                gVar.invoke(objBQ);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p59.b bVar26 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    e32.c9 c9Var = (e32.c9) this.CK;
                    j63.n nVar2 = (j63.n) this.CL;
                    this.CJ = true;
                    objBQ = c9Var.P(nVar2, new c78.f1(c9Var, this, (byte) 10));
                    if (objBQ == bVar26) {
                        return bVar26;
                    }
                }
                p51.k kVar2 = (p51.k) objBQ;
                if (kVar2 == null) {
                    return null;
                }
                ((p70.b7) this.CM).CF = kVar2;
                return (e38.d7) kVar2.CG;
            case 24:
                p59.b bVar27 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    e37.bw bwVar = ((e32.k0) this.CK).KF;
                    e37.br brVar = (e37.br) this.CL;
                    e37.j jVar2 = (e37.j) this.CM;
                    this.CJ = true;
                    bwVar.getClass();
                    if (bwVar.B7(brVar, jVar2, new e37.bv(bwVar, this, (byte) 13)) == bVar27) {
                        return bVar27;
                    }
                }
                return p51.b2.B;
            case 25:
                p59.b bVar28 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    e37.bw bwVar2 = ((e32.k0) this.CK).KF;
                    String str12 = ((e32.hn) this.CL).B;
                    e37.j jVar3 = (e37.j) this.CM;
                    this.CJ = true;
                    if (bwVar2.P(str12, jVar3, this) == bVar28) {
                        return bVar28;
                    }
                }
                return p51.b2.B;
            case 26:
                p51.b2 b2Var = p51.b2.B;
                e32.hn hnVar = (e32.hn) this.CL;
                e32.k0 k0Var = (e32.k0) this.CK;
                Object obj3 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    obj3 = b2Var;
                    if (((Boolean) objBQ).booleanValue()) {
                        hmVarVV2 = k0Var.VV();
                        if (!p70.q.H(hmVarVV2 != null ? k0Var.PC(hmVarVV2) : null, hnVar)) {
                            hmVarVV = null;
                        }
                        if (hmVarVV != null) {
                            k0Var.B84(new e32.hm(e37.j.B(hmVarVV.B, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, null, false, null, 536868863), hmVarVV.C));
                        }
                    }
                } else {
                    String str13 = hnVar.C;
                    String str14 = (String) this.CM;
                    this.CJ = true;
                    k0Var.getClass();
                    objBQ = k0Var.B63(str13, str14, new dq3(k0Var, this, (byte) 12));
                    if (objBQ != obj3) {
                        obj3 = b2Var;
                        if (((Boolean) objBQ).booleanValue() && (hmVarVV = k0Var.VV()) != null) {
                            hmVarVV2 = k0Var.VV();
                            if (!p70.q.H(hmVarVV2 != null ? k0Var.PC(hmVarVV2) : null, hnVar)) {
                                hmVarVV = null;
                            }
                            if (hmVarVV != null) {
                                k0Var.B84(new e32.hm(e37.j.B(hmVarVV.B, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, null, false, null, 536868863), hmVarVV.C));
                            }
                        }
                    }
                }
                return obj3;
            case 27:
                p59.b bVar29 = p59.b.CF;
                p51.j.F(obj);
                if (this.CJ) {
                    return objBQ;
                }
                e38.hl hlVar = (e38.hl) this.CK;
                e38.cm cmVar = (e38.cm) this.CL;
                e38.g9 g9Var = (e38.g9) this.CM;
                this.CJ = true;
                if (hlVar != null) {
                    hlVar.G();
                }
                e38.k kVar3 = (e38.k) cmVar.H;
                Object objB2 = kVar3.B(g9Var.JX, false, new e38.bx(hlVar, b100), new dq3(kVar3, this, b56));
                return objB2 == bVar29 ? bVar29 : objB2;
            case 28:
                p59.b bVar30 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX2 = h9.j.BX(new e50.z((h9.c6) this.CK, (byte) 17));
                    c72.bd bdVar2 = new c72.bd((mm) this.CL, (k61.h) this.CM, (byte) 26);
                    this.CJ = true;
                    if (cgVarBX2.B(bdVar2, this) == bVar30) {
                        return bVar30;
                    }
                }
                return p51.b2.B;
            default:
                p59.b bVar31 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    e56.p pVar = (e56.p) this.CK;
                    String str15 = (String) this.CL;
                    d12.c1 c1Var = (d12.c1) this.CM;
                    this.CJ = true;
                    if (pVar.B7(str15, c1Var, new e32.jc(pVar, this, (byte) 16)) == bVar31) {
                        return bVar31;
                    }
                }
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ km(Object obj, Object obj2, Object obj3, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km(p69.g gVar, e63.v vVar) {
        super(1, null);
        this.CH = (byte) 22;
        this.CL = gVar;
        this.CM = vVar;
    }
}
