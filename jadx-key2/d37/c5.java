package d37;

import f16.bm1;
import f16.df1;
import f33.d35;
import f33.z8;
import java.util.Collections;
import java.util.Map;
import l19.lx;
import l19.mt;
import l19.mv;

/* JADX INFO: loaded from: classes3.dex */
public final class c5 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public long CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c5(long j, Object obj, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = j;
        this.CL = obj;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p80.n nVarF;
        long jK;
        Map map;
        String str;
        Long l;
        j01.c8 c8Var;
        byte b = this.CH;
        p80.m mVar = p80.m.MILLISECONDS;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = p59.b.CF;
        Object obj3 = this.CL;
        byte b44 = 0;
        byte b56 = 2;
        byte b78 = 1;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d38.cl clVar = ((c6) obj3).CG;
                long j = this.CK;
                this.CJ = true;
                clVar.getClass();
                return clVar.J(j, new d38.cg(clVar, this, b78)) == obj2 ? obj2 : b2Var;
            case 1:
                p51.j.F(obj);
                if (!this.CJ) {
                    long j30 = this.CK;
                    this.CJ = true;
                    if (p90.b9.V(j30, this) == obj2) {
                        return obj2;
                    }
                }
                d69.g1 g1Var = (d69.g1) obj3;
                if (g1Var.R() != d69.fs.CF || g1Var.Z()) {
                    return b2Var;
                }
                d69.g1.L(g1Var, c70.hj.TIMEOUT, null, d69.fs.CJ, null, 24);
                return b2Var;
            case 2:
                p51.j.F(obj);
                if (!this.CJ) {
                    long j60 = this.CK;
                    this.CJ = true;
                    if (p90.b9.W(j60, this) == obj2) {
                        return obj2;
                    }
                }
                ((e37.d2) obj3).B();
                return b2Var;
            case 3:
                e76.f fVar = (e76.f) obj3;
                p51.j.F(obj);
                if (this.CJ) {
                    jK = this.CK;
                } else {
                    g55.c cVar = fVar.C;
                    if (cVar != null) {
                        p80.n nVar = p80.n.CH;
                        nVarF = p80.h.B(cVar.B());
                        if (nVarF == null) {
                            nVarF = fVar.D.F();
                        }
                    } else {
                        nVarF = fVar.D.F();
                    }
                    p80.h hVar = p80.j.CG;
                    jK = nVarF.D(p80.l.W(5, p80.m.MINUTES)).D(p80.l.W(p74.f.CG.K(60000), mVar)).K();
                    p80.n nVar2 = p80.n.CH;
                    long j68 = jK / 1000;
                    if ((jK ^ 1000) < 0 && j68 * 1000 != jK) {
                        j68--;
                    }
                    String strDH = p79.x.DH(p80.h.C(j68, 0L).toString(), "Z");
                    long j90 = jK % 1000;
                    String strV = j7.b.V(strDH, ".", p79.x.DB(String.valueOf((int) (((((j90 ^ 1000) & ((-j90) | j90)) >> 63) & 1000) + j90)), 3, '0'), "Z");
                    c78.l lVar = fVar.B;
                    this.CK = jK;
                    this.CJ = true;
                    i22.k kVar = ((c78.n) lVar).B;
                    i22.m mVar2 = new i22.m(i22.bh.CJ, "account/settings");
                    mVar2.R = true;
                    Map mapSingletonMap = Collections.singletonMap("refused-send-plan-sheet", strV);
                    mapSingletonMap.getClass();
                    mVar2.K(new c78.gb(mapSingletonMap), g51.p.B(c78.gb.class));
                    obj = kVar.C(mVar2.C(), q10.b.C(g51.p.B(c78.gb.class)), this);
                    if (obj == obj2) {
                        return obj2;
                    }
                }
                d27.g gVar = (d27.g) obj;
                if (gVar == null) {
                    o80.k.X();
                    return null;
                }
                if (!(gVar instanceof d27.f)) {
                    return gVar;
                }
                d27.f fVar2 = (d27.f) gVar;
                int i = fVar2.CF;
                c78.gb gbVar = (c78.gb) fVar2.CG;
                p80.n nVarG = null;
                if (gbVar != null && (map = gbVar.B) != null && (str = (String) map.get("refused-send-plan-sheet")) != null) {
                    p80.n nVar3 = p80.n.CH;
                    nVarG = p80.h.G(str);
                }
                p80.n nVar4 = p80.n.CH;
                return new d27.f(i, Boolean.valueOf(p70.q.H(nVarG, p80.h.B(jK))));
            case 4:
                df1 df1Var = (df1) obj3;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                z8 z8VarPC = df1Var.PC();
                Long l52 = new Long(this.CK);
                bm1 bm1Var = new bm1(df1Var, (byte) 24);
                this.CJ = true;
                z8VarPC.getClass();
                return z8VarPC.B(l52, bm1Var, new d58.s(z8VarPC, this, (byte) 3)) == obj2 ? obj2 : b2Var;
            case 5:
                f33.gv gvVar = (f33.gv) obj3;
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    obj = gvVar.C(new f33.gt(gvVar, this, b44));
                    if (obj == obj2) {
                        return obj2;
                    }
                }
                long j100 = this.CK;
                if (!((Boolean) obj).booleanValue() && (l = gvVar.N) != null && l.longValue() == j100) {
                    gvVar.N = null;
                }
                return obj;
            case 6:
                p51.j.F(obj);
                if (!this.CJ) {
                    long j101 = this.CK;
                    this.CJ = true;
                    if (p90.b9.V(j101, this) == obj2) {
                        return obj2;
                    }
                }
                ((d35) obj3).P();
                return b2Var;
            case 7:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j102 = this.CK;
                this.CJ = true;
                return ((f34.kl) obj3).K(j102, this) == obj2 ? obj2 : b2Var;
            case 8:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.d1 d1Var = ((f61.x) obj3).M;
                f61.v vVar = new f61.v(this.CK, null, (byte) 0);
                this.CJ = true;
                Object objB7 = p93.v.B7(d1Var, vVar, this);
                return objB7 == obj2 ? obj2 : objB7;
            case 9:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                g64.b bVar = ((g64.w) obj3).J;
                long j103 = this.CK;
                this.CJ = true;
                return bVar.F(j103, new g36.q(bVar, this, b56)) == obj2 ? obj2 : b2Var;
            case 10:
                p51.j.F(obj);
                if (!this.CJ) {
                    long j104 = this.CK;
                    this.CJ = true;
                    if (p90.b9.W(j104, this) == obj2) {
                        return obj2;
                    }
                }
                i02.cl clVar2 = (i02.cl) obj3;
                clVar2.J(i02.cj.CF, false, new h40.c2(clVar2, (byte) 21));
                return b2Var;
            case 11:
                p51.j.F(obj);
                if (!this.CJ) {
                    long j105 = this.CK;
                    this.CJ = true;
                    if (p90.b9.W(j105, this) == obj2) {
                        return obj2;
                    }
                }
                ((p69.b) obj3).invoke();
                return b2Var;
            case 12:
                p51.j.F(obj);
                if (this.CJ) {
                    c8Var = (j01.c8) obj3;
                    obj2 = b2Var;
                    if (!c8Var.F()) {
                        c8Var.M(null);
                    }
                } else {
                    long j106 = this.CK;
                    this.CJ = true;
                    if (p90.b9.W(j106, this) != obj2) {
                        c8Var = (j01.c8) obj3;
                        obj2 = b2Var;
                        if (!c8Var.F()) {
                            c8Var.M(null);
                        }
                    }
                }
                return obj2;
            case 13:
                p51.j.F(obj);
                if (!this.CJ) {
                    long j107 = this.CK;
                    k87.cz czVar = new k87.cz((l14.b) obj3, (byte) 12);
                    this.CJ = true;
                    obj = p90.b9.C2(j107, czVar, this);
                    if (obj == obj2) {
                        return obj2;
                    }
                }
                return Boolean.valueOf(obj != null);
            case 14:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.d1 d1Var2 = ((l19.b2) obj3).H;
                f61.v vVar2 = new f61.v(this.CK, null, (byte) 2);
                this.CJ = true;
                Object objB8 = p93.v.B7(d1Var2, vVar2, this);
                return objB8 == obj2 ? obj2 : objB8;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p80.j jVar = new p80.j(p80.j.B2(this.CK, l19.h2.B));
                this.CJ = true;
                return l19.h1.L((l19.h1) obj3, jVar, this) == obj2 ? obj2 : b2Var;
            default:
                mt mtVar = (mt) obj3;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long j108 = mv.B;
                p80.h hVar2 = p80.j.CG;
                long jB1 = p80.j.B1(j108, p80.l.X(mtVar.B8() - this.CK, mVar));
                lx lxVar = new lx(mtVar, b56);
                this.CJ = true;
                return p90.b9.C2(jB1, lxVar, this) == obj2 ? obj2 : b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c5(Object obj, long j, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CK = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(e76.f fVar) {
        super(2, null);
        this.CH = (byte) 3;
        this.CL = fVar;
    }
}
