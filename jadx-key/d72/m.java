package d72;

import d98.b31;
import d98.d03;
import d98.d07;
import f33.b06;
import f33.bk1;
import j18.d22;
import j18.dg8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, p69.b bVar, String str2, p69.j jVar) {
        super(1, null);
        this.CH = (byte) 13;
        this.CN = str;
        this.CK = bVar;
        this.CL = str2;
        this.CM = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:158:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:192:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:193:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:206:0x0527  */
    /* JADX WARN: Code duplicated, block: B:44:0x0119 A[PHI: r12
      0x0119: PHI (r12v40 java.lang.Object) = (r12v0 java.lang.Object), (r12v42 java.lang.Object) binds: [B:41:0x0100, B:43:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0123  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        q qVar;
        d27.d dVar;
        Object next;
        d03 d03Var;
        boolean z;
        List list;
        e58.cl clVar;
        c70.n1 n1Var;
        Object objV = obj;
        byte b = this.CH;
        i22.bh bhVar = i22.bh.CG;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CM;
        Object obj3 = this.CL;
        Object obj4 = p59.b.CF;
        Object obj5 = this.CN;
        byte b44 = 0;
        byte b56 = 1;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    qVar = (q) this.CK;
                } else {
                    qVar = (q) obj3;
                    this.CK = qVar;
                    this.CJ = true;
                    objV = ((p90.bf) obj2).V(this);
                    if (objV == obj4) {
                        return obj4;
                    }
                }
                d27.g gVar = (d27.g) objV;
                String str = (String) obj5;
                qVar.getClass();
                byte b78 = -1;
                if (gVar != null) {
                    b78 = 0;
                    if (!(gVar instanceof d27.f)) {
                        b78 = -2;
                        if (gVar instanceof d27.d) {
                            b78 = 1;
                        }
                    }
                }
                if (b78 == -1) {
                    o80.k.X();
                    return null;
                }
                if (b78 != 0) {
                    return gVar;
                }
                d27.f fVar = (d27.f) gVar;
                if (!((Set) fVar.CG).contains(str)) {
                    return new d27.c(new IllegalStateException("The server didn't report this artifact's pin as done"));
                }
                byte b88 = -1;
                if (gVar != null) {
                    b88 = 0;
                    if (!(gVar instanceof d27.f)) {
                        b88 = -2;
                        if (gVar instanceof d27.d) {
                            b88 = 1;
                        }
                    }
                }
                if (b88 == -1) {
                    o80.k.X();
                    return null;
                }
                if (b88 != 0) {
                    return gVar;
                }
                int i = fVar.CF;
                return new d27.f(i, b2Var);
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                cj cjVar = ((d3) this.CK).G;
                k32.w wVar = new k32.w(((d5) obj3).JX);
                String str2 = ((d5) obj2).K0;
                k32.w wVar2 = str2 != null ? new k32.w(str2) : null;
                k32.w wVar3 = new k32.w(((d5) obj5).JX);
                this.CJ = true;
                Object objInvoke = cjVar.invoke(wVar, wVar2, wVar3, this);
                return objInvoke == obj4 ? obj4 : objInvoke;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                gl glVar = ((d3) this.CK).H;
                ArrayList arrayList = (ArrayList) obj3;
                String str3 = ((d5) obj2).K0;
                k32.w wVar4 = str3 != null ? new k32.w(str3) : null;
                k32.w wVar5 = new k32.w(((d5) obj5).JX);
                this.CJ = true;
                Object objInvoke2 = glVar.invoke(arrayList, wVar4, wVar5, this);
                return objInvoke2 == obj4 ? obj4 : objInvoke2;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                this.CJ = true;
                Object objQ = ((d89.mz) this.CK).CK.Q((String) obj5, (String) obj3, (k09.p7) obj2, this);
                return objQ == obj4 ? obj4 : objQ;
            case 4:
                com.anthropic.voice.c cVar = (com.anthropic.voice.c) obj3;
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                d37.km kmVar = new d37.km((d94.c2) this.CK, cVar, (d94.h) obj2, (byte) 18);
                c62.b6 b6Var = new c62.b6((Object) cVar, obj5, (byte) 28);
                this.CJ = true;
                Object objP = f07.b.P(kmVar, b6Var, this);
                return objP == obj4 ? obj4 : objP;
            case 5:
                h9.c6 c6Var = (h9.c6) obj3;
                d98.mm mmVar = (d98.mm) this.CK;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d54.d1 d1VarF = g10.b.F(new b31(mmVar, c6Var, b44));
                d5.bd bdVar = new d5.bd(obj2, (Object) mmVar, (Object) c6Var, obj5, (byte) 8);
                this.CJ = true;
                return d1VarF.B(bdVar, this) == obj4 ? obj4 : b2Var;
            case 6:
                c84.p pVar = (c84.p) obj3;
                e25.m mVar = (e25.m) this.CK;
                p51.j.F(obj);
                boolean z8 = this.CJ;
                c84.r rVar = c84.r.FLAG_SAFETY_CLASSIFIER_FALSE_POSITIVE;
                if (!z8) {
                    c84.r rVar2 = pVar.B;
                    e25.k kVar = new e25.k(mVar, (String) obj5, pVar);
                    this.CJ = true;
                    mVar.getClass();
                    objV = (rVar2 == null || rVar2 == rVar) ? kVar.invoke(this) : mVar.F.P(c72.h.FEEDBACK_SEND, c72.bn.RATE, new e15.f((byte) 23), kVar, this);
                    if (objV == obj4) {
                        return obj4;
                    }
                }
                String str4 = (String) obj5;
                p90.c7 c7Var = (p90.c7) obj2;
                f60.dj djVar = (f60.dj) objV;
                if (djVar instanceof f60.df) {
                    c09.b6 b6Var2 = mVar.B;
                    c84.r rVar3 = pVar.B;
                    if (rVar3 != null) {
                        Iterator<E> it = mVar.L.CG.S8.iterator();
                        do {
                            next = null;
                            if (it.hasNext()) {
                                next = it.next();
                            }
                            if (next instanceof d03) {
                                d03Var = (d03) next;
                            } else {
                                d03Var = null;
                            }
                            c68.b1 b1Var = mVar.D;
                            String str5 = (String) b6Var2.CM;
                            boolean zBooleanValue = ((Boolean) mVar.H.L.getValue()).booleanValue();
                            if (d03Var != null || (list = d03Var.J) == null || list.isEmpty()) {
                                z = false;
                            } else {
                                Iterator it2 = list.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } while (!(((e65.c5) it2.next()) instanceof e65.bb));
                            }
                            c68.m.H(b1Var, new c70.ds(str4, str5, zBooleanValue, z, rVar3.CF, b6Var2.R(), b6Var2.M()));
                        } while (!p70.q.H(((d07) next).CK(), str4));
                        if (next instanceof d03) {
                            d03Var = null;
                        } else {
                            d03Var = (d03) next;
                        }
                        c68.b1 b1Var2 = mVar.D;
                        String str6 = (String) b6Var2.CM;
                        boolean zBooleanValue2 = ((Boolean) mVar.H.L.getValue()).booleanValue();
                        if (d03Var != null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        c68.m.H(b1Var2, new c70.ds(str4, str6, zBooleanValue2, z, rVar3.CF, b6Var2.R(), b6Var2.M()));
                    }
                    if (pVar.B == rVar) {
                        mVar.J.G(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14229b), k42.p.CG, null, null, 0, 28));
                    }
                }
                if ((djVar instanceof f60.dg) && !c7Var.F() && (dVar = ((f60.dg) djVar).B) != null) {
                    mVar.getClass();
                    com.anthropic.claude.ui.components.error.b.G(new k42.q(R.string._0_resource_name_obfuscated_res_0x7f140b36, p52.b9.CF, com.anthropic.claude.ui.components.error.b.H(dVar), 0, null, 24), mVar.J);
                }
                return objV;
            case 7:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                this.CJ = true;
                Object objB1 = e38.cm.B1((e38.cm) this.CK, (e38.bj) obj3, (e38.hl) obj2, (e38.g9) obj5, new c67.bg(this, (byte) 25));
                return objB1 == obj4 ? obj4 : objB1;
            case 8:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                e38.dl dlVar = (e38.dl) this.CK;
                d36.g gVar2 = dlVar.D;
                String str7 = dlVar.G;
                d36.l lVar = new d36.l(p52.v.S(new d36.k(((e39.r) obj3).JX, (String) obj2)));
                this.CJ = true;
                i22.k kVar2 = ((d36.j) gVar2).B;
                i22.m mVar2 = new i22.m(bhVar, "organizations/{organization_uuid}/conversations/{conversation_uuid}/files/prepare-upload");
                mVar2.N("organization_uuid", str7);
                mVar2.N("conversation_uuid", (String) obj5);
                mVar2.K(lVar, g51.p.B(d36.l.class));
                Object objC = kVar2.C(mVar2.C(), g51.p.B(d36.m.class), this);
                return objC == obj4 ? obj4 : objC;
            case 9:
                p51.j.F(obj);
                if (this.CJ) {
                    clVar = (e58.cl) this.CK;
                    n1Var = (c70.n1) obj3;
                    obj4 = b2Var;
                    if (clVar.C.add(new p51.k(n1Var, (g74.b1) obj2))) {
                        c68.m.H(clVar.B, new c70.n0(n1Var, b56));
                    }
                } else {
                    p93.cg cgVarBX = h9.j.BX(new d55.d((k47.df) obj5, (byte) 2));
                    e51.d dVar2 = new e51.d((byte) 14, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(cgVarBX, dVar2, this) != obj4) {
                        clVar = (e58.cl) this.CK;
                        n1Var = (c70.n1) obj3;
                        obj4 = b2Var;
                        if (clVar.C.add(new p51.k(n1Var, (g74.b1) obj2))) {
                            c68.m.H(clVar.B, new c70.n0(n1Var, b56));
                        }
                    }
                }
                return obj4;
            case 10:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                p69.j jVar = (p69.j) this.CK;
                e81.d0 d0Var = new e81.d0((e81.f7) obj3, (String) obj5, (p70.b2) obj2, b56);
                this.CJ = true;
                Object objInvoke3 = jVar.invoke(d0Var, this);
                return objInvoke3 == obj4 ? obj4 : objInvoke3;
            case 11:
                e81.f7 f7Var = (e81.f7) obj3;
                p70.b7 b7Var = (p70.b7) this.CK;
                p51.j.F(obj);
                if (!this.CJ) {
                    d27.d dVar3 = (d27.d) b7Var.CF;
                    if (dVar3 != null) {
                        if (!f7Var.Z.C()) {
                            dVar3 = null;
                        }
                        if (dVar3 != null) {
                            return dVar3;
                        }
                    }
                    c84.c cVar2 = f7Var.B;
                    String str8 = f7Var.N.F;
                    c84.c3 c3Var = new c84.c3((List) obj2);
                    this.CJ = true;
                    i22.k kVar3 = ((c84.f) cVar2).B;
                    i22.m mVar3 = new i22.m(bhVar, "organizations/{organization}/chat_conversations/delete_many");
                    mVar3.N("organization", str8);
                    mVar3.K(c3Var, g51.p.B(c84.c3.class));
                    objV = kVar3.C(mVar3.C(), g51.p.B(c84.c4.class), this);
                    if (objV == obj4) {
                        return obj4;
                    }
                }
                d27.g gVar3 = (d27.g) objV;
                if (gVar3 == null) {
                    o80.k.X();
                    return null;
                }
                boolean z10 = gVar3 instanceof d27.f;
                if (!z10) {
                    b7Var.CF = (d27.d) gVar3;
                }
                p69.g gVar4 = (p69.g) obj5;
                if (z10) {
                    return gVar3;
                }
                gVar4.invoke(gVar3);
                return gVar3;
            case 12:
                p51.j.F(obj);
                if (!this.CJ) {
                    e81.f7 f7Var2 = (e81.f7) this.CK;
                    c84.c cVar3 = f7Var2.B;
                    d09.d1 d1Var = new d09.d1((LinkedHashSet) obj2, (byte) 3);
                    this.CJ = true;
                    c84.f fVar2 = (c84.f) cVar3;
                    objV = fVar2.F(f7Var2.N.F, (String) obj5, d1Var, new c72.b9(fVar2, this, b56));
                    if (objV == obj4) {
                        return obj4;
                    }
                }
                d27.g gVar5 = (d27.g) objV;
                p69.g gVar6 = (p69.g) obj3;
                if (gVar5 == null) {
                    o80.k.X();
                    return null;
                }
                if (gVar5 instanceof d27.f) {
                    return gVar5;
                }
                gVar6.invoke(gVar5);
                return gVar5;
            case 13:
                String str9 = (String) obj5;
                p51.j.F(obj);
                if (this.CJ || str9 == null || !p70.q.H(((p69.b) this.CK).invoke(), (String) obj3)) {
                    return b2Var;
                }
                this.CJ = true;
                return ((p69.j) obj2).invoke(str9, this) == obj4 ? obj4 : b2Var;
            case 14:
                p51.j.F(obj);
                if (this.CJ) {
                    return this.CK;
                }
                Object objInvoke4 = ((p69.b) obj3).invoke();
                this.CK = objInvoke4;
                this.CJ = true;
                return ((p69.j) obj2).invoke((String) obj5, this) != obj4 ? objInvoke4 : obj4;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                g80.n nVarR = ((e81.fk) this.CK).B.R();
                List listS = p52.v.S(new g80.p((g80.z) obj3, (String) obj5, -((e81.gl) obj2).C.D(), 4));
                this.CJ = true;
                return nVarR.F(listS, this) == obj4 ? obj4 : b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                g80.d dVarM = ((e81.fk) this.CK).B.M();
                List listS2 = p52.v.S(e81.bv.K(d23.v.B((d23.v) obj3, (String) obj5, false, 125), ((e81.gl) obj2).B));
                this.CJ = true;
                return dVarM.C(listS2, this) == obj4 ? obj4 : b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                g80.l lVarQ = ((e81.fk) this.CK).B.Q();
                List listS3 = p52.v.S(e81.bv.L(d23.x.B((d23.x) obj3, (String) obj5, false, null, 65531), ((e81.gl) obj2).B));
                this.CJ = true;
                return lVarQ.C(listS3, this) == obj4 ? obj4 : b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                f11.c8 c8Var = (f11.c8) this.CK;
                String str10 = ((c61.mb) obj2).CK;
                this.CJ = true;
                Object objC2 = c8Var.C((String) obj5, (String) obj3, str10, new e73.c(c8Var, this, (byte) 27));
                return objC2 == obj4 ? obj4 : objC2;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                this.CJ = true;
                Object objT = ((f14.d6) this.CK).C.T((String) obj5, (String) obj3, (String) obj2, this);
                return objT == obj4 ? obj4 : objT;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                this.CJ = true;
                Object objCS = ((j10.nw) ((f15.gj) this.CK).B.getValue()).CS((String) obj5, (String) obj3, (j18.kn) obj2, this);
                return objCS == obj4 ? obj4 : objCS;
            case 21:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                b06 b06Var = (b06) this.CK;
                f15.gz gzVar = (f15.gz) obj3;
                p93.k kVarC = p93.br.C(new c67.bf(gzVar.D.B, (f15.j7) obj2, (byte) 14), p93.v.B2(g10.b.F(new f09.v((Object) gzVar, obj5, (byte) 29)), 1));
                this.CJ = true;
                Object objT2 = p90.b9.T(new f33.qc(b06Var, kVarC, (byte) 5), this);
                if (objT2 != obj4) {
                    objT2 = b2Var;
                }
                return objT2 == obj4 ? obj4 : b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                this.CJ = true;
                Object objDR = ((j10.nw) ((f15.kn) this.CK).B.getValue()).DR(((f15.kl) obj3).B, (String) obj5, "draft-not-now-1", (String) obj2, null, null, this);
                return objDR == obj4 ? obj4 : objDR;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                if (this.CJ) {
                    obj4 = b2Var;
                    if (((Boolean) objV).booleanValue()) {
                        ((p69.b) obj5).invoke();
                    }
                } else {
                    String str11 = ((g66.bg) obj2).D;
                    this.CJ = true;
                    objV = f15.gt.B((f34.d0) this.CK, (f15.jk) obj3, str11, new e82.b(this, b56));
                    if (objV != obj4) {
                        obj4 = b2Var;
                        if (((Boolean) objV).booleanValue()) {
                            ((p69.b) obj5).invoke();
                        }
                    }
                }
                return obj4;
            case 24:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                f14.cd cdVar = (f14.cd) this.CK;
                f15.mp mpVar = new f15.mp((bk1) obj3, (String) obj5, (String) obj2, b44);
                this.CJ = true;
                Object objB = cdVar.B(mpVar, this);
                return objB == obj4 ? obj4 : objB;
            case 25:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                f14.cd cdVar2 = (f14.cd) this.CK;
                e56.bj bjVar = new e56.bj(obj3, obj5, obj2, (byte) 22);
                this.CJ = true;
                Object objB2 = cdVar2.B(bjVar, this);
                return objB2 == obj4 ? obj4 : objB2;
            case 26:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                Integer num = new Integer(200);
                String str12 = (String) ((p70.b7) obj2).CF;
                this.CJ = true;
                Object objDJ = j10.b6.DJ(((f15.qm) this.CK).F, (String) obj5, (String) obj3, num, str12, false, false, this, 112);
                return objDJ == obj4 ? obj4 : objDJ;
            case 27:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                this.CJ = true;
                Object objCR = ((f16.p6) this.CK).K6.CR((String) obj5, (String) obj3, (String) obj2, this);
                return objCR == obj4 ? obj4 : objCR;
            case 28:
                p51.j.F(obj);
                if (this.CJ) {
                    return objV;
                }
                dg8 dg8Var = (dg8) obj3;
                this.CJ = true;
                Object objL = f34.d0.L((f34.d0) this.CK, dg8Var.C.B, d22.CH, ((com.anthropic.claude.code.remote.state.c) obj2).B, null, null, null, null, null, 0, null, null, dg8Var.B, (p69.j) obj5, null, this, 18424);
                return objL == obj4 ? obj4 : objL;
            default:
                p70.b2 b2Var2 = (p70.b2) this.CK;
                p51.j.F(obj);
                if (!this.CJ) {
                    b2Var2.CF = true;
                    this.CJ = true;
                    objV = ((j11.w) obj3).B((d39.l) obj2, this);
                    if (objV == obj4) {
                        return obj4;
                    }
                }
                d27.g gVar7 = (d27.g) objV;
                b2Var2.CF = false;
                ((p70.b2) obj5).CF = true;
                return gVar7;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
        this.CN = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(Object obj, Object obj2, String str, Object obj3, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
        this.CN = str;
        this.CM = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(Object obj, String str, Object obj2, Object obj3, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = obj;
        this.CN = str;
        this.CL = obj2;
        this.CM = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(Object obj, Object obj2, String str, byte b) {
        super(1, null);
        this.CH = b;
        this.CL = obj;
        this.CM = obj2;
        this.CN = str;
    }
}
