package c17;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b9 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ long CH;

    public /* synthetic */ b9(long j, String str) {
        this.CF = (byte) 0;
        this.CH = j;
        this.CG = str;
    }

    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        long j = this.CH;
        String str = this.CG;
        switch (b) {
            case 0:
                b87.d dVarGX = ((b87.b) obj).GX("UPDATE workspec SET last_enqueue_time=? WHERE id=?");
                try {
                    dVarGX.B6(1, j);
                    dVarGX.C2(2, str);
                    dVarGX.GS();
                    return b2Var;
                } finally {
                    dVarGX.close();
                }
            case 1:
                g04.bf bfVar = (g04.bf) obj;
                bfVar.B();
                g04.b8.B4((g04.h) bfVar.C, str, j);
                return b2Var;
            case 2:
                g04.bf bfVar2 = (g04.bf) obj;
                bfVar2.B();
                g04.b8.B5((g04.h) bfVar2.C, str, j);
                return b2Var;
            default:
                Object obj2 = g42.bd.B;
                return g42.bd.V((List) obj, str, j);
        }
    }

    public /* synthetic */ b9(byte b, long j, String str) {
        this.CF = b;
        this.CG = str;
        this.CH = j;
    }
}
