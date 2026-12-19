package j10;

import com.anthropic.claude.sessions.api.SessionSseClosedException;

/* JADX INFO: loaded from: classes6.dex */
public final class mh extends l6.g {
    public final p92.k B;
    public final p69.b C;
    public final p69.b D;
    public final h24.ch F;
    public d94.w G;

    public mh(q14.c cVar, p92.k kVar, g73.b bVar, p69.b bVar2, p69.b bVar3) {
        this.B = kVar;
        this.C = bVar2;
        this.D = bVar3;
        this.F = new h24.ch(cVar, bVar);
    }

    @Override // l6.g
    public final void B4() {
        this.D.invoke();
        this.B.M(null);
    }

    @Override // l6.g
    public final void B5(String str, String str2, String str3) {
        mg mgVarS = this.F.S(str, str2, str3);
        if (mgVarS == null) {
            return;
        }
        l6.g.BK(this.B, mgVarS);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    @Override // l6.g
    public final void B6(d94.w wVar, Throwable th, q20.bx bxVar) throws Throwable {
        String strJ;
        this.D.invoke();
        if (bxVar != null) {
            try {
                q20.c0 c0Var = bxVar.CM;
                if (c0Var != null) {
                    strJ = c0Var.J();
                } else {
                    strJ = null;
                }
            } catch (Exception unused) {
            }
        } else {
            strJ = null;
        }
        g31.j jVar = g31.j.CG;
        c48.m mVar = g31.l.B;
        if (mVar != null && mVar.H(jVar)) {
            mVar.J(jVar, "SessionSse", "SSE onFailure: http=" + (bxVar != null ? Integer.valueOf(bxVar.CJ) : null) + " bodyLen=" + (strJ != null ? Integer.valueOf(strJ.length()) : null) + " t=" + (th != null ? th.getClass().getSimpleName() : null));
        }
        this.B.D(new SessionSseClosedException(bxVar != null ? Integer.valueOf(bxVar.CJ) : null, strJ, th, null), false);
    }

    @Override // l6.g
    public final void B7(q20.bx bxVar) {
        this.C.invoke();
        l6.g.BK(this.B, md.CH);
    }
}
