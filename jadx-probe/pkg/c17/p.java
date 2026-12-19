package c17;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements p69.g {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ int CG;
    public final /* synthetic */ String CH;

    public /* synthetic */ p(int i, String str) {
        this.CG = i;
        this.CH = str;
    }

    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        byte b = this.CF;
        String str = this.CH;
        int i = this.CG;
        switch (b) {
            case 0:
                b87.d dVarGX = ((b87.b) obj).GX("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
                try {
                    dVarGX.C2(1, str);
                    dVarGX.B6(2, i);
                    int iB3 = q33.k.B3(dVarGX, "work_spec_id");
                    int iB4 = q33.k.B3(dVarGX, "generation");
                    int iB5 = q33.k.B3(dVarGX, "system_id");
                    n nVar = null;
                    if (dVarGX.GS()) {
                        nVar = new n(dVarGX.FX(iB3), (int) dVarGX.getLong(iB4), (int) dVarGX.getLong(iB5));
                        break;
                    }
                    return nVar;
                } finally {
                    dVarGX.close();
                }
            default:
                b87.d dVarGX2 = ((b87.b) obj).GX("UPDATE workspec SET stop_reason=? WHERE id=?");
                try {
                    dVarGX2.B6(1, i);
                    dVarGX2.C2(2, str);
                    dVarGX2.GS();
                    return p51.b2.B;
                } finally {
                    dVarGX2.close();
                }
        }
    }

    public /* synthetic */ p(String str, int i) {
        this.CH = str;
        this.CG = i;
    }
}
