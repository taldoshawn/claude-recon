package d37;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bd implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p70.b2 CG;

    public /* synthetic */ bd(p70.b2 b2Var, byte b) {
        this.CF = b;
        this.CG = b2Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p70.b2 b2Var2 = this.CG;
        switch (b) {
            case 0:
                b2Var2.CF = true;
                return b2Var;
            case 1:
                b2Var2.CF = true;
                return b2Var;
            case 2:
                boolean z = b2Var2.CF;
                b2Var2.CF = true;
                return Boolean.valueOf(!z);
            case 3:
                b2Var2.CF = true;
                return b2Var;
            case 4:
                return Boolean.valueOf(b2Var2.CF);
            case 5:
                b2Var2.CF = false;
                return b2Var;
            case 6:
                b2Var2.CF = true;
                return b2Var;
            case 7:
                b2Var2.CF = true;
                return b2Var;
            case 8:
                b2Var2.CF = true;
                return b2Var;
            case 9:
                b2Var2.CF = true;
                return b2Var;
            case 10:
                b2Var2.CF = true;
                return b2Var;
            case 11:
                b2Var2.CF = true;
                return b2Var;
            case 12:
                return Boolean.valueOf(b2Var2.CF);
            case 13:
                return Boolean.valueOf(b2Var2.CF);
            case 14:
                b2Var2.CF = true;
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return Boolean.valueOf(b2Var2.CF);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                b2Var2.CF = true;
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                b2Var2.CF = true;
                return b2Var;
            default:
                b2Var2.CF = true;
                return b2Var;
        }
    }
}
