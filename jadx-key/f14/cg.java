package f14;

import com.anthropic.claude.networking.sse.SseStreamException;

/* JADX INFO: loaded from: classes4.dex */
public final class cg extends p60.l implements p69.k {
    public /* synthetic */ Throwable CF;
    public final /* synthetic */ cl CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ int CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(cl clVar, String str, int i, p58.f fVar) {
        super(3, fVar);
        this.CG = clVar;
        this.CH = str;
        this.CJ = i;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str = this.CH;
        int i = this.CJ;
        cg cgVar = new cg(this.CG, str, i, (p58.f) obj3);
        cgVar.CF = (Throwable) obj2;
        cgVar.invokeSuspend(p51.b2.B);
        throw null;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        d27.d dVar;
        Throwable th = this.CF;
        p51.j.F(obj);
        SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
        d32.b bVarP = null;
        if (sseStreamException != null && (dVar = sseStreamException.CF) != null) {
            bVarP = j69.h.P(dVar);
        }
        if (bVarP == null) {
            throw th;
        }
        ((bj) this.CG.D.getValue()).H(this.CJ, this.CH);
        throw th;
    }
}
