package k67;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d8 {
    public static final m1.d4 B = new m1.d4(null);
    public static final h9.b7 C = new h9.b7(new k65.c5((byte) 24), (byte) 1);
    public static final h9.b7 D = new h9.b7(new k65.c5((byte) 25), (byte) 0);

    public static final j6.w B(j6.w wVar) {
        return wVar.TS(b3.CF);
    }

    public static final j6.w C(j6.w wVar, float f) {
        e4.cz.DD.getClass();
        return wVar.TS(new bp(f, e4.cx.D));
    }

    public static final int F(m1.d1 d1Var, m1.cc ccVar, p69.b bVar, int i, int i24, int i39) {
        if (ccVar.BP() || !((Boolean) bVar.invoke()).booleanValue()) {
            return 0;
        }
        m1.d4 d4Var = B;
        float f = i;
        float fC = d1Var.C(d4Var.C, Float.NaN) - f;
        if (Float.isNaN(fC)) {
            return 0;
        }
        float fC2 = (d1Var.C(d4Var.F, 0.0f) - f) - i24;
        boolean z = ccVar.getLayoutDirection() == o6.r.CF;
        p51.k kVar = z ? new p51.k(Float.valueOf(-fC), Float.valueOf(fC2)) : new p51.k(Float.valueOf(fC2), Float.valueOf(-fC));
        float fFloatValue = ((Number) kVar.CF).floatValue();
        float fFloatValue2 = ((Number) kVar.CG).floatValue();
        float f22 = i39;
        int iD = p72.c.D(Math.min((fFloatValue - fFloatValue2) / 2.0f, Math.min(f22 - fFloatValue2, Math.min(f22, fFloatValue))));
        if (iD < 0) {
            iD = 0;
        }
        return z ? -iD : iD;
    }
}
