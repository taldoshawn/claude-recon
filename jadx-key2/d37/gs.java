package d37;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class gs implements d38.v {
    public final i58.q CF;
    public final boolean CG;

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    public gs(i58.q qVar) {
        boolean z;
        this.CF = qVar;
        int i = Build.VERSION.SDK_INT;
        if (30 <= i) {
            z = i < 34;
        }
        this.CG = z;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    @Override // d38.v
    public final void C(g21.k kVar) {
        boolean z;
        boolean z8 = this.CG;
        if (z8 && kVar.J()) {
            q.C.getClass();
            boolean zC = g21.p.C(kVar, q.BD());
            i58.q qVar = this.CF;
            if (z8) {
                z = qVar.B.getBoolean("push_before_start_up_next_start", false);
            }
            if (zC != z) {
                b5.B0(qVar, "push_before_start_up_next_start", zC);
            }
        }
    }
}
