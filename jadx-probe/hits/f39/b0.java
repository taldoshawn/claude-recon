package f39;

import d54.rw;
import d89.h5;
import d89.l1;
import d89.ln;
import d98.dq5;
import f16.fs;
import f36.b10;
import f36.b48;
import f44.dw;
import f44.mh;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements dw {
    public final /* synthetic */ g16.b2 B;

    public /* synthetic */ b0(g16.b2 b2Var) {
        this.B = b2Var;
    }

    public final z B(mh mhVar, p90.b8 b8Var) {
        g16.b2 b2Var = this.B;
        f04.bl blVar = (f04.bl) b2Var.G(f04.bl.class, null);
        if (!blVar.B()) {
            blVar = null;
        }
        if (blVar == null) {
            return null;
        }
        f17.f fVar = new f17.f((ln) b2Var.G(ln.class, null), ln.class, "liveCallPage", "getLiveCallPage()Lcom/anthropic/claude/types/ChatSubject;", 0, (byte) 23);
        f11.bq bqVar = (f11.bq) b2Var.G(f11.bq.class, null);
        rw rwVar = new rw((l1) b2Var.G(l1.class, null), l1.class, "notificationPermissionPromptShown", "getNotificationPermissionPromptShown()Z", 0, (byte) 17);
        j19.b1 b1Var = (j19.b1) b2Var.J(j19.b1.class, null);
        b10 b10Var = b1Var != null ? new b10(b1Var, b2Var, (byte) 18) : null;
        fs fsVar = new fs(b2Var, (byte) 21);
        fs fsVar2 = new fs(b2Var, (byte) 22);
        g12.z zVar = (g12.z) b2Var.G(g12.z.class, null);
        c68.b1 b1Var2 = (c68.b1) b2Var.G(c68.b1.class, null);
        c72.bb bbVar = (c72.bb) b2Var.G(c72.bb.class, null);
        h5 h5Var = (h5) b2Var.G(h5.class, null);
        dq5 dq5Var = new dq5((c68.b1) b2Var.G(c68.b1.class, null), new c68.b9(((g66.bg) b2Var.G(g66.bg.class, null)).D, null), new b48((h32.f) b2Var.G(h32.f.class, null), (byte) 5));
        bs bsVarG = ((k) b2Var.G(k.class, null)).G();
        if (bsVarG != null) {
            return new z(blVar, fVar, bqVar, rwVar, b10Var, fsVar, fsVar2, zVar, b1Var2, bbVar, h5Var, dq5Var, b8Var, mhVar, bsVarG);
        }
        p99.d.Q("Required value was null.");
        return null;
    }
}
