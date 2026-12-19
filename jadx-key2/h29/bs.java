package h29;

import d37.gb;

/* JADX INFO: loaded from: classes5.dex */
public final class bs implements bq {
    public final /* synthetic */ b7 B;
    public final /* synthetic */ j08.g C;
    public final /* synthetic */ String D;
    public final /* synthetic */ g12.z F;

    public bs(b7 b7Var, j08.g gVar, String str, g12.z zVar) {
        this.B = b7Var;
        this.C = gVar;
        this.D = str;
        this.F = zVar;
    }

    @Override // h29.bq
    public final Object B(String str, String str2, d00.c8 c8Var, d00.bq bqVar, h hVar, p69.g gVar, gb gbVar) {
        return C(str, str2, c8Var, bqVar, hVar, gVar, new f67.x(this, gbVar, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    public final Object C(String str, String str2, d00.c8 c8Var, d00.bq bqVar, h hVar, p69.g gVar, f67.x xVar) {
        boolean z;
        Object objB = xVar.CG;
        p51.j.F(objB);
        boolean z8 = xVar.CH;
        g12.z zVar = this.F;
        if (z8) {
            bqVar = (d00.bq) xVar.CL;
            c8Var = (d00.c8) xVar.CK;
            str = (String) xVar.CJ;
        } else {
            if (!this.B.B(hVar)) {
                return Boolean.FALSE;
            }
            j08.k kVar = new j08.k(zVar);
            if (c8Var != d00.c8.CM) {
                z = c8Var == d00.c8.CN;
            }
            j08.q qVarBQ = h01.bs.BQ(this.B, str, str2, bqVar, this.D, kVar, null, z, gVar, 32);
            xVar.CJ = str;
            xVar.CK = c8Var;
            xVar.CL = bqVar;
            xVar.CH = true;
            objB = this.C.B(qVarBQ, xVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        j08.m mVar = (j08.m) objB;
        boolean z10 = true;
        if (!mVar.B && !mVar.C) {
            z10 = false;
        }
        if (z10) {
            p90.b9.BF(zVar, null, 0, new f29.g(this.B, c8Var, str, bqVar, mVar), 3);
        }
        return Boolean.valueOf(z10);
    }
}
