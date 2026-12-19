package f4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g5.b7 CG;

    public /* synthetic */ k(g5.b7 b7Var, byte b) {
        this.CF = b;
        this.CG = b7Var;
    }

    @Override // p69.b
    public final Object invoke() {
        m1.bh bhVarB2;
        k2.f fVar;
        byte b = this.CF;
        g5.b7 b7Var = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(b7Var.T(false).B);
            case 1:
                return b7Var.B1(true, false);
            case 2:
                return b7Var.B1(false, false);
            case 3:
                h9.cj cjVar = b7Var.B0;
                g4.d1 d1Var = b7Var.B;
                boolean zF = n4.br.F(d1Var.H().CJ);
                if (((zF && ((g5.bd) cjVar.getValue()) == g5.bd.CG) || (!zF && ((g5.bd) cjVar.getValue()) == g5.bd.CH)) && b7Var.W() == null && ((Boolean) b7Var.Q.getValue()).booleanValue() && (bhVarB2 = b7Var.B2()) != null) {
                    k2.f fVarD = g8.c0.D(bhVarB2);
                    k2.f fVarQ = i3.b.Q(bhVarB2.BT(fVarD.M()), fVarD.L());
                    m1.bh bhVarB3 = b7Var.B2();
                    if (bhVarB3 != null) {
                        long j = d1Var.H().CJ;
                        if (n4.br.F(j)) {
                            k2.f fVarV = b7Var.V();
                            fVar = i3.b.Q(bhVarB3.BT(fVarV.M()), fVarV.L());
                        } else {
                            long jBT = bhVarB3.BT(b7Var.B0(true));
                            long jBT2 = bhVarB3.BT(b7Var.B0(false));
                            n4.bn bnVarF = b7Var.C.F();
                            if (bnVarF == null) {
                                fVar = k2.f.G;
                            } else {
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (bhVarB3.BT((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(bnVarF.D((int) (j >> 32)).C)) & 4294967295L)) & 4294967295L));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (bhVarB3.BT((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(bnVarF.D((int) (j & 4294967295L)).C)) & 4294967295L)) & 4294967295L));
                                int i = (int) (jBT >> 32);
                                int i24 = (int) (jBT2 >> 32);
                                float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i24));
                                float fMax = Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i24));
                                if (fMin == fMax) {
                                    fMax += 1.0f;
                                }
                                fVar = new k2.f(fMin, Math.min(fIntBitsToFloat, fIntBitsToFloat2), fMax, Math.max(Float.intBitsToFloat((int) (jBT & 4294967295L)), Float.intBitsToFloat((int) (jBT2 & 4294967295L))));
                            }
                        }
                        if (fVar.T(fVarQ)) {
                            return fVar.Q(fVarQ);
                        }
                    } else {
                        e3.c.F("textLayoutCoordinates should not be null.");
                        o80.k.N();
                    }
                }
                return null;
            case 4:
                return (k2.f) b7Var.B5.getValue();
            default:
                return b7Var.B.H();
        }
    }
}
