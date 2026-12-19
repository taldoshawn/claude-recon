package f92;

import f60.jl;
import f60.js;
import f60.k0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class b3 implements js {
    public final jl B;
    public final f60.hb C;
    public final d44.w D;
    public final k0 F;
    public final byte[] G;
    public final /* synthetic */ b14.k H;

    public b3(b14.k kVar, jl jlVar, f60.hb hbVar, d44.w wVar) {
        byte[] bArrL;
        this.H = kVar;
        this.B = jlVar;
        this.C = hbVar;
        this.D = wVar;
        cj cjVar = (cj) kVar.CH;
        bb bbVar = cjVar.B4.CH;
        k0 k0VarT = bbVar.T(jlVar);
        k0VarT = (k0VarT.C() || bbVar.L(new k(k0VarT, null, null, null, 14))) ? null : k0VarT;
        this.F = k0VarT;
        l88.cr crVar = new l88.cr(cjVar, jlVar, hbVar, wVar, (List) null, (k26.b9) null, 48);
        bm bmVar = new bm();
        m.N(bmVar, crVar);
        byte[] bArrL2 = bmVar.L();
        if (k0VarT != null) {
            bm bmVar2 = new bm();
            m.B1(bmVar2, k0VarT);
            bArrL = bmVar2.L();
        } else {
            bArrL = m.B;
        }
        this.G = p52.t.CT(bArrL2, bArrL);
    }

    @Override // f60.js
    public final void B(List list) {
        b14.k kVar = this.H;
        ((cj) kVar.CH).L(new f41.f1(kVar, this, list, (byte) 26));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b3) && Arrays.equals(((b3) obj).G, this.G);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.G);
    }
}
