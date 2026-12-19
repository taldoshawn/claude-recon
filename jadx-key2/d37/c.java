package d37;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g12.j CG;
    public final /* synthetic */ int CH;

    public /* synthetic */ c(g12.j jVar, int i, byte b) {
        this.CF = b;
        this.CG = jVar;
        this.CH = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        g12.j jVar = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                gm.J(jVar, mVar, h9.j.C2(i | 1));
                break;
            case 1:
                gm.B2(jVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                com.anthropic.claude.app.main.loggedin.m.J(jVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
