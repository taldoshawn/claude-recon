package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class mx extends g51.c {
    public final w JX;
    public final Integer JZ;

    public mx(w wVar, Integer num) {
        this.JX = wVar;
        this.JZ = num;
    }

    @Override // g51.c
    public final Object B37() {
        w wVar = this.JX;
        return new Object[]{wVar != null ? Integer.valueOf(wVar.ordinal() + 1) : null, this.JZ};
    }
}
