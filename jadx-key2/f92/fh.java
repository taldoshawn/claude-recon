package f92;

/* JADX INFO: loaded from: classes5.dex */
public final class fh implements f72.bw {
    public final /* synthetic */ fw B;
    public final /* synthetic */ f75.q C;
    public final /* synthetic */ int D;
    public final /* synthetic */ byte[] F;
    public final /* synthetic */ p69.g G;

    public fh(fw fwVar, f75.q qVar, int i, byte[] bArr, p69.g gVar) {
        this.B = fwVar;
        this.C = qVar;
        this.D = i;
        this.F = bArr;
        this.G = gVar;
    }

    @Override // f72.bw
    public final Object B(i28.h hVar, p58.f fVar) {
        fw fwVar = this.B;
        return p90.b9.BX(fwVar.C, new e33.bd(hVar, this.C, fwVar, this.D, this.F, this.G), fVar);
    }
}
