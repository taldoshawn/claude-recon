package d08;

import d54.mm;
import e81.f7;
import e81.g8;
import f15.fc;
import f33.db5;
import f33.xj;
import f34.pk;
import f34.qv;
import f44.ln;
import j10.k3;
import j18.bn9;
import j18.r3;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bd extends g51.f implements p69.g {
    public final /* synthetic */ byte CH = 2;
    public boolean CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ Object CL;
    public Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(f15.bz bzVar, String str, db5 db5Var, boolean z, g73.b bVar, String str2) {
        super(1, null);
        this.CM = bzVar;
        this.CL = str;
        this.CN = db5Var;
        this.CK = z;
        this.JX = bVar;
        this.CP = str2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p70.b7 b7Var;
        Object objC = obj;
        byte b = this.CH;
        boolean z = this.CK;
        Object obj2 = this.CP;
        Object obj3 = this.CL;
        Object obj4 = this.CN;
        p59.b bVar = p59.b.CF;
        Object obj5 = this.JX;
        byte b44 = 0;
        switch (b) {
            case 0:
                p51.j.F(objC);
                if (!this.CJ) {
                    d27.d dVar = (d27.d) ((p70.b7) this.CM).CF;
                    if (dVar != null) {
                        if (Boolean.TRUE.booleanValue()) {
                            dVar = null;
                        }
                        if (dVar != null) {
                            return dVar;
                        }
                    }
                    String str = (String) obj3;
                    String str2 = (String) obj2;
                    List list = (List) obj5;
                    this.CJ = true;
                    i22.k kVar = ((bb) obj4).B;
                    i22.m mVar = new i22.m(i22.bh.CF, "mcp/auth_callback");
                    if (z) {
                        mVar.R = true;
                    }
                    mVar.S("code", str);
                    mVar.S("state", str2);
                    mVar.S("response_format", "json");
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        mVar.S("iss", (String) it.next());
                    }
                    mVar.P = true;
                    objC = kVar.C(mVar.C(), g51.p.B(m.class), this);
                    if (objC == bVar) {
                        return bVar;
                    }
                }
                return (d27.g) objC;
            case 1:
                p51.j.F(objC);
                if (this.CJ) {
                    return objC;
                }
                p69.j jVar = (p69.j) this.CM;
                e81.d7 d7Var = new e81.d7(this.CK, (f7) obj4, (String) obj3, (p69.g) obj2, (LinkedHashSet) obj5);
                this.CJ = true;
                Object objInvoke = jVar.invoke(d7Var, this);
                return objInvoke == bVar ? bVar : objInvoke;
            case 2:
                p51.j.F(objC);
                if (this.CJ) {
                    return objC;
                }
                f15.bz bzVar = (f15.bz) this.CM;
                fc fcVar = bzVar.J;
                this.CJ = true;
                Object objC8 = fcVar.C8((String) obj3, (db5) obj4, this.CK, bzVar.C, (j10.b6) bzVar.D.getValue(), (g73.b) obj5, (String) obj2, new e37.b1(fcVar, this, (byte) 4));
                return objC8 == bVar ? bVar : objC8;
            case 3:
                ln lnVar = (ln) obj4;
                String str3 = lnVar.K1;
                xj xjVar = (xj) this.CM;
                p51.j.F(objC);
                if (this.CJ) {
                    return objC;
                }
                k3 k3Var = xjVar.F;
                bn9 bn9Var = (bn9) obj5;
                if (!z) {
                    str3 = null;
                } else if (lnVar.L4 == null) {
                    if (lnVar.B58()) {
                        Set set = k27.b.B;
                        if (!str3.equals(k27.c.B.C)) {
                            if (bn9Var == null) {
                                str3 = null;
                            }
                        }
                    } else if (bn9Var == null) {
                        str3 = null;
                    }
                }
                String str4 = lnVar.JX;
                String str5 = str4;
                if (lnVar.L9 == null) {
                    str5 = null;
                }
                boolean z8 = str5 != null;
                this.CJ = true;
                Object objB = k3.B(k3Var, (String) obj3, false, null, false, str3, str4, false, xjVar.BM(lnVar), z8, null, null, (String) obj2, (bn9) obj5, this, 1612);
                return objB == bVar ? bVar : objB;
            case 4:
                p51.j.F(objC);
                if (this.CJ) {
                    return objC;
                }
                qv qvVar = (qv) obj4;
                p90.bf bfVarM = p90.b9.M(qvVar.C, null, 0, new mm((Object) qvVar, obj3, obj2, obj5, this.CK, (byte) 12), 3);
                ((p70.b7) this.CM).CF = bfVarM;
                this.CJ = true;
                Object objV = bfVarM.V(this);
                return objV == bVar ? bVar : objV;
            case 5:
                p51.j.F(objC);
                if (this.CJ) {
                    return objC;
                }
                j16.c7 c7Var = (j16.c7) this.CM;
                j16.c6 c6Var = new j16.c6(b44);
                g8 g8Var = new g8((Object) c7Var, obj3, obj5, this.CK, (byte) 9);
                this.CJ = true;
                Object objD8 = c7Var.G.C.D8((i22.cb) obj4, true, (p69.g) obj2, c6Var, g8Var, this);
                return objD8 == bVar ? bVar : objD8;
            default:
                p51.j.F(objC);
                if (this.CJ) {
                    b7Var = (p70.b7) this.CM;
                } else {
                    b7Var = (p70.b7) obj4;
                    l21.bg bgVar = (l21.bg) obj3;
                    l21.bs brVar = (l21.bs) obj2;
                    if (brVar == null) {
                        brVar = z ? new l21.br(p80.j.P(((l21.b4) obj5).T.D), false) : l21.bq.CH;
                    }
                    this.CM = b7Var;
                    this.CJ = true;
                    objC = l21.bg.G(bgVar, brVar, this);
                    if (objC == bVar) {
                        return bVar;
                    }
                }
                b7Var.CF = objC;
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(xj xjVar, ln lnVar, String str, String str2, bn9 bn9Var, boolean z) {
        super(1, null);
        this.CM = xjVar;
        this.CN = lnVar;
        this.CL = str;
        this.CP = str2;
        this.JX = bn9Var;
        this.CK = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(qv qvVar, pk pkVar, r3 r3Var, p80.n nVar, boolean z, p70.b7 b7Var) {
        super(1, null);
        this.CN = qvVar;
        this.CL = pkVar;
        this.CP = r3Var;
        this.JX = nVar;
        this.CK = z;
        this.CM = b7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(j16.c7 c7Var, i22.cb cbVar, p69.g gVar, String str, i22.cc ccVar, boolean z) {
        super(1, null);
        this.CM = c7Var;
        this.CN = cbVar;
        this.CP = gVar;
        this.CL = str;
        this.JX = ccVar;
        this.CK = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(p69.j jVar, boolean z, f7 f7Var, String str, p69.g gVar, LinkedHashSet linkedHashSet) {
        super(1, null);
        this.CM = jVar;
        this.CK = z;
        this.CN = f7Var;
        this.CL = str;
        this.CP = gVar;
        this.JX = linkedHashSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(p70.b7 b7Var, bb bbVar, String str, String str2, List list, boolean z, b7.m mVar) {
        super(1, null);
        this.CM = b7Var;
        this.CN = bbVar;
        this.CL = str;
        this.CP = str2;
        this.JX = list;
        this.CK = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(p70.b7 b7Var, l21.bg bgVar, l21.bs bsVar, boolean z, l21.b4 b4Var, boolean z8) {
        super(1, null);
        this.CN = b7Var;
        this.CL = bgVar;
        this.CP = bsVar;
        this.CK = z;
        this.JX = b4Var;
    }
}
