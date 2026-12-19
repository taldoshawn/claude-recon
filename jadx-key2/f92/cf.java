package f92;

/* JADX INFO: loaded from: classes5.dex */
public final class cf extends p58.b implements p90.b6 {
    public final /* synthetic */ byte CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cf(p58.j jVar, byte b) {
        super(jVar);
        this.CG = b;
    }

    @Override // p90.b6
    public final void DB(Throwable th, p58.k kVar) {
        switch (this.CG) {
            case 0:
                f75.h.L("a hub background job failed", th, p52.v.S("hub_background_job_fault"));
                break;
            case 1:
                g59.b1 b1Var = g59.b1.B;
                g59.b1.L(th, "The watch is told of sign-outs only", null, 12);
                break;
            case 2:
                j77.f5.C5(th, "Uncaught in the Voice SDK's scope", 0, null, null, 124);
                break;
            case 3:
                j77.f5.C5(th, "Uncaught where the Voice SDK empties stuck players", 0, null, null, 124);
                break;
            default:
                j77.f5.C5(th, "The server changed the voice, language or speed, and saving that to the app's settings threw. Part of it may be saved.", 2, null, null, 120);
                break;
        }
    }
}
