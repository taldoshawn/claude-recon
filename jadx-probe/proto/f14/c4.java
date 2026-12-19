package f14;

import com.anthropic.claude.networking.sse.SseStreamException;

/* JADX INFO: loaded from: classes4.dex */
public final class c4 {
    public final c72.bf B;
    public volatile c72.bv C;
    public volatile p90.cx D;
    public final /* synthetic */ c5 F;
    public final /* synthetic */ p90.b8 G;

    public c4(c5 c5Var, p90.b8 b8Var, boolean z) {
        this.F = c5Var;
        this.G = b8Var;
        c72.bb bbVar = (c72.bb) c5Var.B.getValue();
        int i = j17.h.C;
        this.B = c72.bb.L(bbVar, c72.h.CODE_CHANNEL_STREAM_OPEN, b8Var, z ? "thread" : "timeline", null, null, null, null, null, new f09.ch(0, this, null, "", "6a2e19ef7771", 0, (byte) 1), 248);
    }

    public final void B() {
        p90.cx cxVar = this.D;
        if (cxVar != null) {
            cxVar.J(null);
        }
        this.B.C(new c72.bt(this.C != null ? "left_during_retry" : "navigated_away"));
    }

    public final void C(Throwable th, boolean z) {
        SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
        c72.bv bvVar = sseStreamException != null ? new c72.bv(sseStreamException.CF) : new c72.bv(th);
        c72.bv bvVarB38 = c72.bv.B38(bvVar, null, ((c72.bb) this.F.B.getValue()).B(bvVar), null, 13);
        if (z) {
            this.B.C(bvVarB38);
            return;
        }
        this.C = bvVarB38;
        if (this.D == null) {
            this.D = p90.b9.BF(this.G, null, 0, new e77.db((Object) this, (byte) 19), 3);
        }
    }

    public final void D() {
        this.B.C(c72.c1.CH);
    }
}
