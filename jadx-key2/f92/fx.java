package f92;

import m90.jk;

/* JADX INFO: loaded from: classes5.dex */
public final class fx implements f72.bw {
    public final /* synthetic */ f75.q B;
    public final /* synthetic */ byte[] C;

    public fx(f75.q qVar, byte[] bArr) {
        this.B = qVar;
        this.C = bArr;
    }

    @Override // f72.bw
    public final Object B(i28.h hVar, p58.f fVar) {
        return C(hVar, new f72.x(this, fVar, (byte) 17));
    }

    public final Object C(i28.h hVar, f72.x xVar) {
        Object objJ = xVar.CG;
        p51.j.F(objJ);
        boolean z = xVar.CH;
        if (!z) {
            byte[] bArr = this.C;
            int length = bArr.length;
            jk.BL(bArr.length, 0L, length);
            f78.bn bnVar = new f78.bn(new q41.p(p52.t.BN(bArr, 0, length)));
            xVar.CH = true;
            objJ = hVar.J(bnVar, p52.bb.CF, this.B, xVar);
            p59.b bVar = p59.b.CF;
            if (objJ == bVar) {
                return bVar;
            }
        } else if (!z) {
            return (i28.g) objJ;
        }
        i28.g gVar = (i28.g) objJ;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof i28.d) {
            return gVar;
        }
        i28.f fVar = (i28.f) gVar;
        q41.p pVar = ((f78.bn) fVar.B).B;
        return new i28.f(fVar.C, p51.b2.B);
    }
}
