package f60;

/* JADX INFO: loaded from: classes.dex */
public final class j extends g51.c {
    public final long JX;
    public final boolean JZ;
    public final Boolean K0;
    public final w K1;

    public /* synthetic */ j(long j, w wVar, int i) {
        this(j, false, null, (i & 8) != 0 ? null : wVar);
    }

    @Override // g51.c
    public final Object B37() {
        Long lValueOf = Long.valueOf(this.JX);
        Boolean boolValueOf = Boolean.valueOf(this.JZ);
        w wVar = this.K1;
        return new Object[]{lValueOf, boolValueOf, this.K0, wVar != null ? Integer.valueOf(wVar.ordinal() + 1) : null};
    }

    public j(long j, boolean z, Boolean bool, w wVar) {
        this.JX = j;
        this.JZ = z;
        this.K0 = bool;
        this.K1 = wVar;
    }
}
