package d37;

/* JADX INFO: loaded from: classes5.dex */
public final class b7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k54.k CG;

    public /* synthetic */ b7(k54.k kVar, byte b) {
        this.CF = b;
        this.CG = kVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        k54.k kVar = this.CG;
        switch (b) {
            case 0:
                kVar.B(((g65.m) obj).B, "ArtifactInvitationPage");
                break;
            case 1:
                String str = ((g65.m) obj).B;
                if (g28.n.L(str) == null) {
                    kVar.B(str, "AddCustomConnectorWeb");
                }
                break;
            default:
                String str2 = ((g65.m) obj).B;
                if (g28.n.L(str2) == null) {
                    kVar.B(str2, "TrainingSettingWeb");
                }
                break;
        }
        return b2Var;
    }
}
