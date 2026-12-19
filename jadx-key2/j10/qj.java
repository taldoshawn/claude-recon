package j10;

import j18.dq2;
import j18.dq5;
import j18.dq6;
import j18.dq7;

/* JADX INFO: loaded from: classes5.dex */
public final class qj implements qh {
    public final i22.k B;
    public final i13.c5 C;

    public qj(i22.k kVar, i13.c5 c5Var) {
        this.B = kVar;
        this.C = c5Var;
    }

    public static qk.b C(dq7 dq7Var) {
        if (dq7Var != null) {
            return dq7Var instanceof dq5 ? new qk.b(4, "chat", ((dq5) dq7Var).B, null) : new qk.b(2, "cloud_session", null, j77.z.C1(((dq6) dq7Var).B));
        }
        o80.k.X();
        return null;
    }

    public final Object B(dq7 dq7Var, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/channels/thread_import_check");
        mVar.K(new qk(C(dq7Var), null), g51.p.B(qk.class));
        mVar.R = true;
        return b1.B(this.B, mVar.C(), g51.p.B(dq2.class), fVar);
    }
}
