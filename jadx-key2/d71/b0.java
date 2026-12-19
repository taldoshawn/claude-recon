package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends g51.c {
    public final b1 JX;
    public final g98.d JZ;
    public final int K0;
    public final int K1;
    public final boolean K2;
    public final g35.h K3;
    public final Boolean K4;
    public final boolean K5;
    public final g35.h K6;
    public final int K7;
    public final k61.cp K8;
    public final p69.b K9;

    public /* synthetic */ b0(b1 b1Var, g98.d dVar, int i, int i24, boolean z, g35.h hVar, Boolean bool, g35.h hVar2, int i39, k61.cp cpVar, p69.b bVar, int i100) {
        this(b1Var, dVar, i, (i100 & 8) != 0 ? i : i24, (i100 & 16) != 0 ? true : z, (i100 & 32) != 0 ? null : hVar, (i100 & 64) != 0 ? null : bool, (i100 & 128) == 0, (i100 & 256) != 0 ? null : hVar2, (i100 & 512) != 0 ? 0 : i39, (i100 & 1024) != 0 ? null : cpVar, bVar);
    }

    @Override // g51.c
    public final Object B37() {
        b1 b1Var = this.JX;
        return new Object[]{b1Var != null ? Integer.valueOf(b1Var.ordinal() + 1) : null, this.JZ, new g35.h(this.K0), new g35.h(this.K1), Boolean.valueOf(this.K2), this.K3, this.K4, Boolean.valueOf(this.K5), this.K6, Integer.valueOf(this.K7), this.K8, this.K9};
    }

    public b0(b1 b1Var, g98.d dVar, int i, int i24, boolean z, g35.h hVar, Boolean bool, boolean z8, g35.h hVar2, int i39, k61.cp cpVar, p69.b bVar) {
        this.JX = b1Var;
        this.JZ = dVar;
        this.K0 = i;
        this.K1 = i24;
        this.K2 = z;
        this.K3 = hVar;
        this.K4 = bool;
        this.K5 = z8;
        this.K6 = hVar2;
        this.K7 = i39;
        this.K8 = cpVar;
        this.K9 = bVar;
    }
}
