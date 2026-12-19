package h29;

import p93.cg;

/* JADX INFO: loaded from: classes3.dex */
public final class bv {
    public final b7 B;
    public final g12.z C;
    public final p69.g D;

    public bv(b7 b7Var, g12.z zVar, p69.g gVar) {
        this.B = b7Var;
        this.C = zVar;
        this.D = gVar;
        p90.b9.BF(zVar, null, 0, new c73.k(this, null, (byte) 28), 3);
    }

    public final Object B(d00.b5 b5Var, p69.b bVar, f98.j jVar) {
        p51.j.F(jVar.CG);
        p58.f fVar = null;
        byte b = 1;
        if (jVar.CH) {
            b5Var = (d00.b5) jVar.CJ;
        } else {
            cg cgVarBX = h9.j.BX(bVar);
            h14.bs bsVar = new h14.bs((byte) 15, 2, fVar);
            jVar.CJ = b5Var;
            jVar.CH = true;
            Object objB7 = p93.v.B7(cgVarBX, bsVar, jVar);
            p59.b bVar2 = p59.b.CF;
            if (objB7 == bVar2) {
                return bVar2;
            }
        }
        p69.g gVar = this.D;
        b7 b7Var = this.B;
        if (b5Var.equals((d00.b5) gVar.invoke(b7Var)) && !b7Var.B4(b5Var)) {
            p90.b9.BF(this.C, null, 4, new bt(this, b5Var, b), 1);
        }
        return p51.b2.B;
    }
}
