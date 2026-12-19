package d37;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cv implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ e59.h CG;
    public final /* synthetic */ e59.j CH;

    public /* synthetic */ cv(e59.h hVar, e59.j jVar, byte b) {
        this.CF = b;
        this.CG = hVar;
        this.CH = jVar;
    }

    @Override // p69.b
    public final Object invoke() {
        switch (this.CF) {
            case 0:
                e59.h hVar = this.CG;
                e59.j jVar = this.CH;
                boolean z = true;
                if (!hVar.P() && !jVar.C) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                e59.h hVar2 = this.CG;
                e59.j jVar2 = this.CH;
                boolean z8 = true;
                if (!hVar2.P() && !jVar2.C) {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
        }
    }
}
