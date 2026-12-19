package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dw implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.j CG;

    public /* synthetic */ dw(p69.j jVar, byte b) {
        this.CF = b;
        this.CG = jVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.j jVar = this.CG;
        switch (b) {
            case 0:
                jVar.invoke(m5.CF, (j77.dx) obj);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                jVar.invoke(null, bool);
                break;
            case 2:
                jVar.invoke((h70.b6) obj, Boolean.FALSE);
                break;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                jVar.invoke(h70.b6.CJ, bool2);
                break;
        }
        return b2Var;
    }
}
