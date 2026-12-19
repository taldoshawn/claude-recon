package f92;

import j83.s6;

/* JADX INFO: loaded from: classes5.dex */
public final class h8 extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public final /* synthetic */ long CL;
    public Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h8(Object obj, Object obj2, Object obj3, long j, byte b) {
        super(2, null);
        this.CJ = b;
        this.CM = obj;
        this.CN = obj2;
        this.CP = obj3;
        this.CL = j;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p90.c7 c7Var;
        p90.cx cxVarBF;
        p90.bf bfVarM;
        byte b = this.CJ;
        long j = this.CL;
        Object obj2 = this.CP;
        p59.b bVar = p59.b.CF;
        Object obj3 = this.CN;
        byte b44 = 11;
        p58.f fVar = null;
        byte b56 = 1;
        switch (b) {
            case 0:
                p90.b8 b8Var = (p90.b8) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    c7Var = (p90.c7) this.CM;
                } else {
                    c7Var = (p90.c7) b8Var.CG().F0(p90.b5.CG);
                    this.CH = null;
                    this.CM = c7Var;
                    this.CK = true;
                    if (p90.b9.V(j, this) == bVar) {
                        return bVar;
                    }
                }
                e98.bn bnVar = (e98.bn) obj3;
                ((cj) bnVar.CG).L(new c9(bnVar, c7Var, (p69.b) obj2, b44));
                return p51.b2.B;
            case 1:
                com.anthropic.claude.filedownload.h hVar = (com.anthropic.claude.filedownload.h) obj2;
                c72.bf bfVar = (c72.bf) obj3;
                p90.b8 b8Var2 = (p90.b8) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    cxVarBF = (p90.cx) this.CM;
                } else {
                    if (bfVar != null) {
                        p93.d1 d1Var = bfVar.S;
                        Boolean bool = Boolean.TRUE;
                        d1Var.getClass();
                        d1Var.R(null, bool);
                    }
                    cxVarBF = bfVar != null ? p90.b9.BF(b8Var2, null, 0, new c86.r((Object) hVar, this.CL, (Object) bfVar, (byte) 12), 3) : null;
                    h34.fz fzVar = hVar.B;
                    this.CH = null;
                    this.CM = cxVarBF;
                    this.CK = true;
                    obj = ((h34.m) fzVar).C.C(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                ((Boolean) obj).getClass();
                if (cxVarBF != null) {
                    cxVarBF.J(null);
                }
                return obj;
            case 2:
                h88.ds dsVar = (h88.ds) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                h88.cf cfVarB = h91.w.B((h88.d3) obj3);
                d39.b7 b7Var = new d39.b7((p70.b7) obj2, (h91.b6) this.CM, (h88.d3) obj3, this.CL);
                this.CH = null;
                this.CK = true;
                Object objC1 = ((h90.s) dsVar).C1(cfVarB, b7Var, this);
                return objC1 == bVar ? bVar : objC1;
            case 3:
                j73.z zVar = (j73.z) obj2;
                j73.v vVar = (j73.v) obj3;
                p90.b8 b8Var3 = (p90.b8) this.CH;
                p51.j.F(obj);
                if (!this.CK) {
                    p90.b9.BF(b8Var3, null, 0, new j49.g1(vVar, zVar, b44), 3);
                    p90.b9.BF(b8Var3, null, 0, new f69.r(this.CL, vVar, zVar, (s6) this.CM), 3);
                    p93.cf cfVar = (p93.cf) ((s6) this.CM).CG;
                    j73.x xVar = new j73.x(zVar, vVar, b56);
                    this.CH = null;
                    this.CK = true;
                    if (cfVar.CF.B(xVar, this) == bVar) {
                        return bVar;
                    }
                }
                o80.k.N();
                return null;
            default:
                p90.b8 b8Var4 = (p90.b8) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    bfVarM = (p90.bf) this.CM;
                } else {
                    bfVarM = p90.b9.M(b8Var4, null, 0, new k86.g(j, (p90.z) obj3), 3);
                    k86.j jVar = (k86.j) obj2;
                    p58.k kVar = this.CG;
                    kVar.getClass();
                    p99.h hVar2 = new p99.h(kVar);
                    int i = 2;
                    hVar2.J(bfVarM.BL(), new j88.r((byte) 23, i, fVar));
                    hVar2.J(jVar.P.BL(), new j88.r((byte) 24, i, fVar));
                    hVar2.J(jVar.Q.BL(), new j88.r((byte) 25, i, fVar));
                    this.CH = null;
                    this.CM = bfVarM;
                    this.CK = true;
                    obj = p99.h.F(hVar2, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                bfVarM.J(null);
                return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(c72.bf bfVar, com.anthropic.claude.filedownload.h hVar, long j) {
        super(2, null);
        this.CJ = (byte) 1;
        this.CN = bfVar;
        this.CP = hVar;
        this.CL = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h8(long j, Object obj, Object obj2, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = j;
        this.CN = obj;
        this.CP = obj2;
    }
}
