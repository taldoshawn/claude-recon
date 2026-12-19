package f4;

import e0.ds;
import f36.bj2;
import f36.hp;

/* JADX INFO: loaded from: classes2.dex */
public final class d3 {
    public static final j3.n J = j3.b.C(new hp(29), new bj2(15));
    public final h9.cd B;
    public final h9.cd C = new h9.cd(0.0f);
    public final h9.cf D = new h9.cf(0);
    public k2.f F = k2.f.G;
    public long G = n4.br.C;
    public final h9.cj H;

    public d3(ds dsVar, float f) {
        this.B = new h9.cd(f);
        this.H = new h9.cj(dsVar, h9.bs.CL);
    }

    public final void B(ds dsVar, k2.f fVar, int i, int i24) {
        float f;
        float f22 = i24 - i;
        this.C.F(f22);
        float f59 = fVar.B;
        float f83 = fVar.C;
        k2.f fVar2 = this.F;
        float f100 = fVar2.B;
        h9.cd cdVar = this.B;
        if (f59 != f100 || f83 != fVar2.C) {
            boolean z = dsVar == ds.CF;
            if (z) {
                f59 = f83;
            }
            float f101 = z ? fVar.F : fVar.D;
            float fC = cdVar.C();
            float f102 = i;
            float f103 = fC + f102;
            if (f101 <= f103 && (f59 >= fC || f101 - f59 <= f102)) {
                f = (f59 >= fC || f101 - f59 > f102) ? 0.0f : f59 - fC;
            } else {
                f = f101 - f103;
            }
            cdVar.F(cdVar.C() + f);
            this.F = fVar;
        }
        cdVar.F(p76.v.J(cdVar.C(), 0.0f, f22));
        this.D.P(i);
    }
}
