package c17;

import c81.bj;
import d54.bg7;
import d54.bj1;
import d54.bl7;
import g82.c2;
import g82.dk;
import g82.f5;
import h9.cf;
import java.util.Arrays;
import k56.p9;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b6 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ long CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ b6(long j, Object obj, byte b) {
        this.CF = b;
        this.CG = j;
        this.CH = obj;
    }

    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        byte b = this.CF;
        long j = this.CG;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CH;
        switch (b) {
            case 0:
                String str = (String) obj2;
                b87.b bVar = (b87.b) obj;
                b87.d dVarGX = bVar.GX("UPDATE workspec SET schedule_requested_at=? WHERE id=?");
                try {
                    dVarGX.B6(1, j);
                    dVarGX.C2(2, str);
                    dVarGX.GS();
                    return Integer.valueOf(p6.f.BH(bVar));
                } finally {
                    dVarGX.close();
                }
            case 1:
                k6.h hVar = (k6.h) obj;
                bg7 bg7VarB = ((bj1) obj2).B();
                if (bg7VarB != null) {
                    if (!p70.q.H(bg7VarB.G(), Boolean.TRUE)) {
                        bg7VarB = null;
                    }
                    if (bg7VarB != null) {
                        k2.f fVarJ = bg7VarB.J();
                        float fD9 = (-(fVarJ.F - fVarJ.C)) - hVar.D9(bl7.D);
                        float fD10 = hVar.D9(bl7.F) - fD9;
                        k6.h.DB(hVar, bj.B4((p51.k[]) Arrays.copyOf(new p51.k[]{bl7.G(fD10, j, 0.0f, 0.0f), bl7.G(fD10, j, hVar.D9(22.0f), 0.3f), bl7.G(fD10, j, hVar.D9(56.0f), 0.8f), bl7.G(fD10, j, hVar.D9(80.0f), 0.86f), bl7.G(fD10, j, -fD9, 0.86f), bl7.G(fD10, j, fD10, 0.0f)}, 6), fD9, fD9 + fD10, 8), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fD9)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar.J() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fD10)) & 4294967295L), 0.0f, null, 0, 120);
                    }
                }
                return b2Var;
            case 2:
                k6.h hVar2 = (k6.h) obj;
                if (((cf) obj2).N() > 0) {
                    k6.h.DJ(hVar2, this.CG, 0L, 0L, 0.0f, null, null, 0, 126);
                }
                return b2Var;
            case 3:
                f5 f5Var = (f5) obj2;
                k0.k kVar = (k0.k) obj;
                float f = ((o6.h) f5Var.B.invoke()).CF;
                float f22 = dk.D;
                float fB = kVar.B() * (f + f22 + 0.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (kVar.CF.J() & 4294967295L)) - fB;
                return kVar.F(new c2((Object) bj.B3(p52.v.T(new k3.b1(k3.b1.D(j, 0.0f)), new k3.b1(j)), fIntBitsToFloat, (kVar.B() * f22) + fIntBitsToFloat, 8), fIntBitsToFloat, fB, (Object) f5Var, (byte) 1));
            case 4:
                k6.h.DJ((k6.h) obj, this.CG, 0L, 0L, p76.v.J(((Number) ((p69.b) obj2).invoke()).floatValue(), 0.0f, 1.0f), null, null, 0, 118);
                return b2Var;
            default:
                k0.k kVar2 = (k0.k) obj;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (kVar2.CF.J() & 4294967295L));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (kVar2.CF.J() & 4294967295L));
                Float fValueOf = Float.valueOf(0.0f);
                p51.k kVar3 = new p51.k(fValueOf, fValueOf);
                Float fValueOf2 = Float.valueOf(0.5f);
                long j30 = this.CG;
                return kVar2.F(new k19.c(((p9) obj2).B(j30, 0.0f, fIntBitsToFloat2, 0.0f, fIntBitsToFloat3, kVar3, new p51.k(fValueOf2, Float.valueOf(k3.b1.F(j30)))), (byte) 4));
        }
    }

    public /* synthetic */ b6(Object obj, long j, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = j;
    }
}
