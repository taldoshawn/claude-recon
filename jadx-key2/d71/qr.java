package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qr implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d3.j CG;

    public /* synthetic */ qr(d3.j jVar, byte b) {
        this.CF = b;
        this.CG = jVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        d3.j jVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(((Number) jVar.getValue()).floatValue() > 0.0f);
            default:
                return Boolean.valueOf(((Number) jVar.getValue()).floatValue() > 0.0f);
        }
    }
}
