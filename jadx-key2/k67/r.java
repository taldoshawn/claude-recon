package k67;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {
    public static final h9.b7 B = new h9.b7(new d37.db((byte) 26), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public static final h9.cs B(boolean z, h9.m mVar, int i) {
        boolean z8;
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean bool = Boolean.FALSE;
        if (((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).M(z)) {
            z8 = (i & 6) == 4;
        }
        return bc_.B2(B, boolValueOf, bool, (p69.g) g51.r.C(mVar, z8, new k14.c((byte) 6, z)), mVar, ((i << 3) & 112) | 390);
    }
}
