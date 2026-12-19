package g51;

import dalvik.annotation.optimization.NeverInline;
import h9.bf;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r {
    @NeverInline
    public static final Object B(h9.m mVar, Object obj) {
        return C(mVar, false, obj);
    }

    @NeverInline
    public static final Object C(h9.m mVar, boolean z, Object obj) {
        bf bfVar = (bf) mVar;
        Object objBV = bfVar.BV();
        if (!z && objBV != h9.l.B) {
            return objBV;
        }
        bfVar.CQ(obj);
        return obj;
    }

    public static final boolean D(int i, int i24) {
        return (((~(i >>> 1)) & ((~(i << 1)) & i)) & i24) != 0;
    }
}
