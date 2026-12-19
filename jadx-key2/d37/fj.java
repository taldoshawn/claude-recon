package d37;

import android.content.Context;
import f33.c49;
import java.util.List;
import k09.m7;
import k09.pb;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public final class fj extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public byte CG;
    public Object CH;
    public Object CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj(Object obj, Object obj2, p58.f fVar, byte b) {
        super(3, fVar);
        this.CF = b;
        this.CK = obj;
        this.CL = obj2;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.CL;
        switch (b) {
            case 0:
                fj fjVar = new fj((p69.b) this.CK, (p69.g) obj4, (p58.f) obj3, (byte) 0);
                fjVar.CJ = (p93.q) obj;
                return fjVar.invokeSuspend(b2Var);
            case 1:
                String str = ((k32.c) obj).B;
                String str2 = ((k32.dg) obj2).B;
                fj fjVar2 = new fj((g16.b2) this.CK, (Context) obj4, (p58.f) obj3, (byte) 1);
                fjVar2.CH = str;
                fjVar2.CJ = str2;
                return fjVar2.invokeSuspend(b2Var);
            case 2:
                fj fjVar3 = new fj((c49) obj4, (p58.f) obj3, (byte) 2);
                fjVar3.CJ = (d27.g) obj;
                fjVar3.CK = (d21.h) obj2;
                return fjVar3.invokeSuspend(b2Var);
            case 3:
                fj fjVar4 = new fj((k00.c2) obj4, (p58.f) obj3, (byte) 3);
                fjVar4.CJ = (String) obj;
                fjVar4.CK = (String) obj2;
                return fjVar4.invokeSuspend(b2Var);
            default:
                fj fjVar5 = new fj((p58.f) obj3, (p69.n) obj4);
                fjVar5.CH = (p93.q) obj;
                fjVar5.CK = (Object[]) obj2;
                return fjVar5.invokeSuspend(b2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bc A[PHI: r4
      0x01bc: PHI (r4v1 p70.b7) = (r4v0 p70.b7), (r4v4 p70.b7) binds: [B:76:0x01ba, B:70:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d1 A[PHI: r4
      0x01d1: PHI (r4v2 p70.b7) = (r4v0 p70.b7), (r4v1 p70.b7), (r4v4 p70.b7) binds: [B:74:0x01ac, B:78:0x01cf, B:71:0x019e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p70.b7 b7Var;
        long j;
        fh fhVar;
        Boolean boolValueOf;
        String str;
        List list;
        List listS;
        int i;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CL;
        Object m7Var = p59.b.CF;
        byte b44 = 0;
        byte b56 = 3;
        switch (b) {
            case 0:
                p69.b bVar = (p69.b) this.CK;
                p93.q qVar = (p93.q) this.CJ;
                p51.j.F(obj);
                byte b78 = this.CG;
                if (b78 != 0) {
                    b7Var = (p70.b7) this.CH;
                    if (b78 == 1) {
                        j = fm.C;
                        fhVar = new fh(b7Var, (p69.g) obj2, bVar, b44);
                        this.CJ = qVar;
                        this.CH = b7Var;
                        this.CG = (byte) 2;
                        if (p90.b9.C2(j, fhVar, this) != m7Var) {
                        }
                    } else if (b78 != 2) {
                        return b2Var;
                    }
                    boolValueOf = Boolean.valueOf(p70.q.H(b7Var.CF, Boolean.TRUE));
                    this.CJ = null;
                    this.CH = null;
                    this.CG = (byte) 3;
                    if (qVar.emit(boolValueOf, this) != m7Var) {
                        return b2Var;
                    }
                } else {
                    b7Var = new p70.b7();
                    Object objInvoke = bVar.invoke();
                    b7Var.CF = objInvoke;
                    if (objInvoke == null) {
                        Boolean bool = Boolean.FALSE;
                        this.CJ = qVar;
                        this.CH = b7Var;
                        this.CG = (byte) 1;
                        if (qVar.emit(bool, this) != m7Var) {
                            j = fm.C;
                            fhVar = new fh(b7Var, (p69.g) obj2, bVar, b44);
                            this.CJ = qVar;
                            this.CH = b7Var;
                            this.CG = (byte) 2;
                            if (p90.b9.C2(j, fhVar, this) != m7Var) {
                                boolValueOf = Boolean.valueOf(p70.q.H(b7Var.CF, Boolean.TRUE));
                                this.CJ = null;
                                this.CH = null;
                                this.CG = (byte) 3;
                                if (qVar.emit(boolValueOf, this) != m7Var) {
                                    return b2Var;
                                }
                            }
                        }
                    } else {
                        boolValueOf = Boolean.valueOf(p70.q.H(b7Var.CF, Boolean.TRUE));
                        this.CJ = null;
                        this.CH = null;
                        this.CG = (byte) 3;
                        if (qVar.emit(boolValueOf, this) != m7Var) {
                            return b2Var;
                        }
                    }
                }
                return m7Var;
            case 1:
                String str2 = (String) this.CH;
                String str3 = (String) this.CJ;
                p51.j.F(obj);
                byte b88 = this.CG;
                if (b88 != 0) {
                    if (b88 != 1) {
                        return b2Var;
                    }
                } else if (((g16.b2) this.CK).J(g33.f.class, null) != null) {
                    o80.k.T();
                    return null;
                }
                p80.h hVar = p80.j.CG;
                long jW = p80.l.W(5, p80.m.SECONDS);
                h75.h9 h9Var = new h75.h9(obj2, (Object) str2, (Object) str3, (byte) 27);
                this.CH = null;
                this.CJ = null;
                this.CG = (byte) 2;
                return p90.b9.C0(jW, h9Var, this) == m7Var ? m7Var : b2Var;
            case 2:
                c49 c49Var = (c49) obj2;
                d27.g gVar = (d27.g) this.CJ;
                d21.h hVar2 = (d21.h) this.CK;
                p51.j.F(obj);
                byte b100 = this.CG;
                if (b100 == 0) {
                    if (hVar2 != null) {
                        p69.j jVar = (p69.j) c49Var.K;
                        this.CJ = gVar;
                        this.CK = null;
                        this.CH = null;
                        this.CG = (byte) 1;
                        if (jVar.invoke(hVar2, this) != m7Var) {
                        }
                    }
                    return m7Var;
                }
                Object obj3 = (d27.g) this.CH;
                if (b100 != 1) {
                    return b2Var;
                }
                if (gVar == null) {
                    o80.k.X();
                    return null;
                }
                if (gVar instanceof d27.f) {
                    return b2Var;
                }
                p69.j jVar2 = (p69.j) c49Var.J;
                this.CJ = null;
                this.CK = null;
                this.CH = gVar;
                this.CG = (byte) 2;
                if (jVar2.invoke((d27.d) gVar, this) != m7Var) {
                    return b2Var;
                }
                return m7Var;
            case 3:
                k00.c2 c2Var = (k00.c2) obj2;
                g35.j jVar3 = c2Var.K;
                String str4 = (String) this.CJ;
                String str5 = (String) this.CK;
                p51.j.F(obj);
                byte b101 = this.CG;
                if (b101 == 0) {
                    this.CJ = null;
                    this.CK = str5;
                    this.CG = (byte) 1;
                    obj = c2Var.BH(str4, this);
                    if (obj != m7Var) {
                    }
                    return m7Var;
                }
                if (b101 != 1) {
                    str = (String) this.CH;
                }
                list = (List) obj;
                List listS2 = p52.v.S(((g35.b) jVar3).C(R.string._0_resource_name_obfuscated_res_0x7f141119));
                listS = list;
                if (list == null) {
                    listS = p52.v.S(j77.cc.BQ(str, ""));
                }
                String strC9 = p52.b2.C9(p52.b2.CZ(listS2, listS), "\n", null, null, null, 62);
                i = R.string._0_resource_name_obfuscated_res_0x7f141112;
                if (list != null && list.size() > 1) {
                    i = R.string._0_resource_name_obfuscated_res_0x7f141113;
                }
                m7Var = new m7(pb.K8, strC9, ((g35.b) jVar3).C(i), null, false, 224);
                return m7Var;
                k09.cf cfVar = (k09.cf) obj;
                str = cfVar != null ? cfVar.B : null;
                if (str == null) {
                    str = "";
                }
                p90.b4 b4VarC = c2Var.L.C();
                j96.b bVar2 = new j96.b(str5, c2Var, str, b56);
                this.CJ = null;
                this.CK = null;
                this.CH = str;
                this.CG = (byte) 2;
                obj = p90.b9.BX(b4VarC, bVar2, this);
                if (obj != m7Var) {
                    list = (List) obj;
                    List listS3 = p52.v.S(((g35.b) jVar3).C(R.string._0_resource_name_obfuscated_res_0x7f141119));
                    listS = list;
                    if (list == null) {
                        listS = p52.v.S(j77.cc.BQ(str, ""));
                    }
                    String strC10 = p52.b2.C9(p52.b2.CZ(listS3, listS), "\n", null, null, null, 62);
                    i = R.string._0_resource_name_obfuscated_res_0x7f141112;
                    if (list != null) {
                        i = R.string._0_resource_name_obfuscated_res_0x7f141113;
                    }
                    m7Var = new m7(pb.K8, strC10, ((g35.b) jVar3).C(i), null, false, 224);
                }
                return m7Var;
            default:
                p93.q qVar2 = (p93.q) this.CH;
                Object[] objArr = (Object[]) this.CK;
                byte b102 = this.CG;
                if (b102 == 0) {
                    p51.j.F(obj);
                    Object obj4 = objArr[0];
                    Object obj5 = objArr[1];
                    Object obj6 = objArr[2];
                    Object obj7 = objArr[3];
                    Object obj8 = objArr[4];
                    this.CH = null;
                    this.CK = null;
                    this.CJ = qVar2;
                    this.CG = (byte) 1;
                    obj = ((p69.n) obj2).LN(obj4, obj5, obj6, obj7, obj8, this);
                    if (obj != m7Var) {
                    }
                    return m7Var;
                }
                if (b102 != 1) {
                    if (b102 == 2) {
                        p51.j.F(obj);
                        return b2Var;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qVar2 = (p93.q) this.CJ;
                p51.j.F(obj);
                this.CH = null;
                this.CK = null;
                this.CJ = null;
                this.CG = (byte) 2;
                if (qVar2.emit(obj, this) != m7Var) {
                    return b2Var;
                }
                return m7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(p58.f fVar, p69.n nVar) {
        super(3, fVar);
        this.CF = (byte) 4;
        this.CL = nVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj(Object obj, p58.f fVar, byte b) {
        super(3, fVar);
        this.CF = b;
        this.CL = obj;
    }
}
