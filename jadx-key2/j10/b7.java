package j10;

import j18.b19;
import j18.b21;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ bj CG;
    public final /* synthetic */ long CH;

    public /* synthetic */ b7(bj bjVar, long j, byte b) {
        this.CF = b;
        this.CG = bjVar;
        this.CH = j;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        long j = this.CH;
        bj bjVar = this.CG;
        i22.bl blVar = (i22.bl) obj;
        switch (b) {
            case 0:
                return (j18.c6) bjVar.B6(blVar, j, g51.p.B(j18.c6.class));
            case 1:
                return (j18.c6) bjVar.B6(blVar, j, g51.p.B(j18.c6.class));
            case 2:
                return (b19) bjVar.B6(blVar, j, g51.p.B(b19.class));
            default:
                return (b21) bjVar.B6(blVar, j, g51.p.B(b21.class));
        }
    }
}
