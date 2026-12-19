package f92;

import f16.db4;
import f33.dj9;
import f34.tv;
import f44.pw;
import f88.lg;
import j83.qb;

/* JADX INFO: loaded from: classes5.dex */
public final class gc extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(p69.g gVar, p90.c7 c7Var) {
        super(2, null);
        this.CH = (byte) 8;
        this.CL = gVar;
        this.CK = c7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        k61.cm cmVarB9;
        g00.c3 c3VarF;
        k61.cm cmVarB10;
        g33.g gVar;
        byte b = this.CH;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CL;
        Object obj3 = this.CK;
        byte b44 = 2;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b56 = 3;
        byte b78 = 22;
        byte b88 = 1;
        switch (b) {
            case 0:
                gd gdVar = (gd) obj3;
                p51.j.F(obj);
                if (!this.CJ) {
                    f15.gb gbVar = gdVar.C;
                    this.CJ = true;
                    obj = gbVar.BB(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                if (((Boolean) obj).booleanValue()) {
                    gdVar.B.L(new f91.bv(gdVar, (p69.g) obj2, (byte) 26));
                }
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (p90.b9.V(5000L, this) == bVar) {
                        return bVar;
                    }
                }
                gm gmVar = (gm) obj3;
                ((cj) gmVar.CF).L(new f91.bv(gmVar, (String) obj2, (byte) 27));
                return b2Var;
            case 2:
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.j jVarT = p93.v.T((p92.k) obj3);
                    tv tvVar = new tv(2, (gn) obj2, objArr == true ? 1 : 0, "", "8e115a75af6f", 0, (byte) 20);
                    this.CJ = true;
                    if (p93.v.P(jVarT, tvVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.d1 d1Var = (p93.d1) ((f95.p) obj3).N;
                c73.k kVar = new c73.k((lg) obj2, objArr2 == true ? 1 : 0, (byte) 24);
                this.CJ = true;
                Object objB7 = p93.v.B7(d1Var, kVar, this);
                return objB7 == bVar ? bVar : objB7;
            case 4:
                g00.c9 c9Var = (g00.c9) obj3;
                k61.h hVar = c9Var.B;
                p51.j.F(obj);
                boolean z8 = this.CJ;
                while (c9Var.B() && hVar.BF() == null) {
                    k61.cp cpVar = (k61.cp) ((p69.b) obj2).invoke();
                    if (cpVar != null && (cmVarB9 = hVar.B9(cpVar)) != null) {
                        hVar.L(cmVarB9);
                    }
                    g00.c7 c7Var = new g00.c7(b88);
                    this.CJ = true;
                    p58.k kVar2 = this.CG;
                    kVar2.getClass();
                    if (h9.j.B7(kVar2).BT(c7Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 5:
                g00.c9 c9Var2 = (g00.c9) obj3;
                p51.j.F(obj);
                if (!this.CJ) {
                    g00.c7 c7Var2 = new g00.c7((byte) 6);
                    this.CJ = true;
                    p58.k kVar3 = this.CG;
                    kVar3.getClass();
                    if (h9.j.B7(kVar3).BT(c7Var2, this) == bVar) {
                        return bVar;
                    }
                }
                pw pwVar = c9Var2.D;
                k61.h hVar2 = c9Var2.B;
                if (((m4.dt) pwVar.invoke()).C() && !hVar2.F() && (c3VarF = c9Var2.C.F.F((String) obj2)) != null && (cmVarB10 = hVar2.B9(c3VarF.D())) != null) {
                    if (hVar2.M()) {
                        hVar2.L(cmVarB10);
                    } else {
                        hVar2.BJ(cmVarB10);
                    }
                }
                return b2Var;
            case 6:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (g02.b8.K((g02.bh) ((g02.cr) obj3).C, (db4) obj2, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 7:
                p51.j.F(obj);
                if (!this.CJ) {
                    p90.cx cxVarC = ((g04.b2) obj3).C((p69.g) obj2);
                    this.CJ = true;
                    if (cxVarC.C6(this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 8:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (((p69.g) obj2).invoke(this) == bVar) {
                        return bVar;
                    }
                }
                ((p90.c7) obj3).J(null);
                return b2Var;
            case 9:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objBX = p90.b9.BX((p90.b4) obj3, (p69.j) obj2, this);
                return objBX == bVar ? bVar : objBX;
            case 10:
                p51.j.F(obj);
                if (!this.CJ) {
                    p69.j jVar = ((g12.k) obj3).F;
                    this.CJ = true;
                    if (jVar.invoke(obj2, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 11:
                g36.h hVar3 = (g36.h) obj3;
                h9.cf cfVar = hVar3.C;
                h9.cf cfVar2 = hVar3.D;
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        cfVar.P(cfVar.N() + 1);
                        cfVar2.P(cfVar2.N() + 1);
                        c5 c5Var = new c5((p69.g) obj2, hVar3, b88);
                        this.CJ = true;
                        if (p90.b9.T(c5Var, this) == bVar) {
                            return bVar;
                        }
                    }
                    cfVar2.P(cfVar2.N() - 1);
                    return b2Var;
                } catch (Throwable th) {
                    cfVar2.P(cfVar2.N() - 1);
                    throw th;
                }
            case 12:
                p51.j.F(obj);
                if (!this.CJ) {
                    g67.m mVar = ((g67.v) obj3).D;
                    if (mVar == null) {
                        return null;
                    }
                    this.CJ = true;
                    d38.h hVar4 = (d38.h) mVar;
                    d38.br brVar = hVar4.C;
                    String str = hVar4.B.F;
                    d38.r rVar = brVar.B;
                    Object objM = rVar.M(str, new b7.j((c78.j) obj2, rVar, (byte) 13), new c67.bg(rVar, this, b56));
                    if (objM != bVar) {
                        objM = b2Var;
                    }
                    if (objM != bVar) {
                        objM = b2Var;
                    }
                    if (objM != bVar) {
                        objM = b2Var;
                    }
                    if (objM == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 13:
                p51.j.F(obj);
                if (!this.CJ) {
                    g67.m mVar2 = ((g67.v) obj3).D;
                    if (mVar2 == null) {
                        return null;
                    }
                    this.CJ = true;
                    d38.h hVar5 = (d38.h) mVar2;
                    d38.br brVar2 = hVar5.C;
                    String str2 = hVar5.B.F;
                    d38.r rVar2 = brVar2.B;
                    Object objM2 = rVar2.M(str2, new d03.b0(z, rVar2, (c78.b8) obj2, b88), new c67.bg(rVar2, this, b56));
                    if (objM2 != bVar) {
                        objM2 = b2Var;
                    }
                    if (objM2 != bVar) {
                        objM2 = b2Var;
                    }
                    if (objM2 != bVar) {
                        objM2 = b2Var;
                    }
                    if (objM2 == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 14:
                g67.bc_ bc_Var = (g67.bc_) obj3;
                p51.j.F(obj);
                if (!this.CJ && (gVar = (g33.g) bc_Var.N.invoke()) != null) {
                    this.CJ = true;
                    if (gVar.B(bc_Var.B, (String) obj2, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (g67.bc_.G((g67.bc_) obj3, (g29.j) obj2, false, this, 6) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (d3.g.C(((g82.ff) obj3).F, new Float(0.0f), (d3.p) obj2, null, null, this, 12) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    g86.bw bwVar = new g86.bw((g86.cr) obj2, (byte) 1);
                    this.CJ = true;
                    if (((g86.dh) obj3).B(bwVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                g89.c cVar = (g89.c) obj3;
                p51.j.F(obj);
                if (!this.CJ) {
                    p80.h hVar6 = p80.j.CG;
                    long jX = p80.l.X(2000L, p80.m.MILLISECONDS);
                    this.CJ = true;
                    if (p90.b9.W(jX, this) == bVar) {
                        return bVar;
                    }
                }
                if (cVar.C() == ((g89.j) obj2)) {
                    cVar.F.setValue(g89.k.CH);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g90.b9 b9Var = (g90.b9) obj2;
                g90.b4 b4Var = (g90.b4) obj3;
                p51.j.F(obj);
                if (!this.CJ) {
                    p70.b7 b7Var = new p70.b7();
                    b7Var.CF = b4Var.F;
                    d3.d9 d9VarB7 = d3.h.B7(200, 0, j93.cp.R, 2);
                    f53.l lVar = new f53.l((Object) b7Var, (Object) b9Var, (Object) b4Var, (byte) 10);
                    this.CJ = true;
                    if (d3.h.J(1.0f, 0.0f, d9VarB7, lVar, this, 4) == bVar) {
                        return bVar;
                    }
                }
                b9Var.G(g90.b3.CH);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                m3.cf cfVar3 = (m3.cf) obj3;
                p51.j.F(obj);
                if (this.CJ && p70.q.H(cfVar3.B, Boolean.TRUE)) {
                    Boolean bool = Boolean.FALSE;
                    cfVar3.B = bool;
                    ((h9.c6) obj2).setValue(bool);
                }
                return b2Var;
            case 21:
                p51.j.F(obj);
                if (!this.CJ) {
                    d45.cw cwVar = new d45.cw(p93.v.B2(h9.j.BX(new d64.p((g3.w) obj3, (byte) 20)), 1), (byte) 8);
                    dj9 dj9Var = new dj9(obj2, (byte) 21);
                    this.CJ = true;
                    if (cwVar.B(dj9Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX = h9.j.BX(new g90.c5((g90.c7) obj3, b44));
                    dj9 dj9Var2 = new dj9((g90.gh) obj2, b78);
                    this.CJ = true;
                    if (cgVarBX.B(dj9Var2, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                h07.c6 c6Var = (h07.c6) obj3;
                p51.j.F(obj);
                if (!this.CJ) {
                    float fC = c6Var.B.C();
                    d3.ck ckVarB6 = d3.h.B6(0.0f, 1500.0f, null, 5);
                    g78.d dVar = new g78.d(c6Var, (byte) 15);
                    this.CJ = true;
                    if (d3.h.J(fC, 0.0f, ckVarB6, dVar, this, 4) == bVar) {
                        return bVar;
                    }
                }
                ((k02.j) obj2).B.G.setValue(Boolean.FALSE);
                return b2Var;
            case 24:
                p51.j.F(obj);
                if (!this.CJ && ((Boolean) ((h9.c6) obj2).getValue()).booleanValue()) {
                    Float f = new Float(0.0f);
                    d3.d9 d9VarQ = h07.bk.Q(h07.c4.D);
                    this.CJ = true;
                    if (d3.g.C((d3.g) obj3, f, d9VarQ, null, null, this, 12) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 25:
                p51.j.F(obj);
                if (!this.CJ && ((k51.c5) obj3).B()) {
                    ((k1.b2) obj2).B(7);
                }
                return b2Var;
            case 26:
                p51.j.F(obj);
                if (!this.CJ) {
                    h07.cw cwVar2 = (h07.cw) obj3;
                    this.CJ = true;
                    cwVar2.getClass();
                    Object objB = h9.j.BX(new e31.c((h07.c9) obj2, (byte) 7)).B(new dj9((Object) cwVar2, (byte) 24), this);
                    if (objB != bVar) {
                        objB = b2Var;
                    }
                    if (objB == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 27:
                p51.j.F(obj);
                boolean z10 = this.CJ;
                while (!((Boolean) ((h02.w) obj3).invoke()).booleanValue()) {
                    b19.bd bdVar = (b19.bd) obj2;
                    long j = h09.c.B;
                    this.CJ = true;
                    if (bdVar.B9(j, new g36.q(bdVar, this, b78)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 28:
                p51.j.F(obj);
                if (!this.CJ) {
                    k65.w wVar = (k65.w) obj3;
                    f84.cm cmVar = new f84.cm((h14.c1) obj2, (byte) 5);
                    this.CJ = true;
                    wVar.getClass();
                    if (wVar.K(cmVar, new qb(wVar, this, (byte) 9)) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    h14.gb gbVar2 = (h14.gb) obj3;
                    this.CJ = true;
                    gbVar2.getClass();
                    Object objP = p93.v.P(h9.j.BX(new h0.dq(gbVar2, (byte) 14)), new h14.g9(gbVar2, (d3.d9) obj2, null), this);
                    if (objP != bVar) {
                        objP = b2Var;
                    }
                    if (objP == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc(boolean z, Object obj, Object obj2, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = z;
        this.CK = obj;
        this.CL = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc(Object obj, Object obj2, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
    }
}
