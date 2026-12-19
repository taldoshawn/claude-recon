package j82;

import i97.vh;

/* JADX INFO: loaded from: classes6.dex */
public final class bk extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ bl CJ;
    public final /* synthetic */ long CK;
    public final /* synthetic */ int CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(bl blVar, long j, int i) {
        super(2, null);
        this.CJ = blVar;
        this.CK = j;
        this.CL = i;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        p51.j.F(obj);
        if (!this.CH) {
            bj bjVar = new bj(this.CK, this.CL, (byte) 0);
            this.CH = true;
            bl blVar = this.CJ;
            Object objD = blVar.D(bjVar, new vh(blVar, this, (byte) 23));
            p59.b bVar = p59.b.CF;
            if (objD == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
