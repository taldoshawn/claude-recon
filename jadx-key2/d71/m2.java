package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class m2 implements p69.g {
    public final /* synthetic */ h9.c6 CF;
    public final /* synthetic */ h14.gw CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ boolean CJ;

    public m2(h9.c6 c6Var, h14.gw gwVar, boolean z, boolean z8) {
        this.CF = c6Var;
        this.CG = gwVar;
        this.CH = z;
        this.CJ = z8;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        n6 n6Var = (n6) obj;
        k3.b1 b1VarG = (k3.b1) this.CF.getValue();
        if (b1VarG == null) {
            b1VarG = n6Var.G();
        }
        if (this.CG == h14.gw.CF && this.CH && this.CJ) {
            return b1VarG;
        }
        return null;
    }
}
