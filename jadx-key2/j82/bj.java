package j82;

import j84.c98;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class bj implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ long CG;
    public final /* synthetic */ int CH;

    public /* synthetic */ bj(long j, int i, byte b) {
        this.CF = b;
        this.CG = j;
        this.CH = i;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        int i = this.CH;
        long j = this.CG;
        switch (b) {
            case 0:
                t5.b bVar = (t5.b) obj;
                bVar.J(bl.K, Long.valueOf(j));
                bVar.J(bl.L, Integer.valueOf(i));
                return p51.b2.B;
            default:
                return ((k0.k) obj).G(new j77.f(i, (Object) c98.C3(j, i), (byte) 13));
        }
    }
}
