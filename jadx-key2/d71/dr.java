package d71;

import android.content.MutableContextWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class dr implements p69.g {
    public static final dr CG = new dr(0);
    public static final dr CH = new dr(1);
    public static final dr CJ = new dr(2);
    public static final dr CK = new dr(3);
    public static final dr CL = new dr(4);
    public static final dr CM = new dr(5);
    public final /* synthetic */ byte CF;

    public /* synthetic */ dr(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        switch (this.CF) {
            case 0:
                return h14.f6.CH;
            case 1:
                return ((k32.c2) obj).B;
            case 2:
                ((Boolean) obj).getClass();
                return Boolean.FALSE;
            case 3:
                return Boolean.valueOf(obj instanceof MutableContextWrapper);
            case 4:
                String str = ((k32.c2) obj).B;
                return Boolean.FALSE;
            default:
                String str2 = ((k32.c2) obj).B;
                return Boolean.FALSE;
        }
    }
}
