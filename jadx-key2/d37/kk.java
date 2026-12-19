package d37;

import com.anthropic.claude.mainactivity.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kk implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g74.n CG;

    public /* synthetic */ kk(g74.n nVar, byte b) {
        this.CF = b;
        this.CG = nVar;
    }

    @Override // p69.b
    public final Object invoke() {
        int size;
        byte b = this.CF;
        g74.n nVar = this.CG;
        switch (b) {
            case 0:
                size = nVar.N().size();
                break;
            case 1:
                size = ((Number) nVar.M.getValue()).intValue();
                break;
            case 2:
                size = nVar.N().size();
                break;
            case 3:
                return nVar.M();
            case 4:
                size = nVar.N().size();
                break;
            case 5:
                int i = MainActivity.LM;
                return Boolean.valueOf(nVar.M().size() <= 1);
            default:
                size = nVar.M().size();
                break;
        }
        return Integer.valueOf(size);
    }
}
