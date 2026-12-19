package f92;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cw implements b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d0 CG;
    public final /* synthetic */ String CH;

    public /* synthetic */ cw(d0 d0Var, String str, byte b) {
        this.CF = b;
        this.CG = d0Var;
        this.CH = str;
    }

    @Override // f92.b
    public final void run() {
        byte b = this.CF;
        String str = this.CH;
        d0 d0Var = this.CG;
        switch (b) {
            case 0:
                Iterator it = d0Var.W().K(str).iterator();
                while (it.hasNext()) {
                    ((cj) d0Var.CF).L(new f91.bv(d0Var, ((k32.fm) it.next()).B, (byte) 15));
                }
                break;
            default:
                if (d0Var.W().N(str) != null) {
                    f60.b1.D("client tool ask withdrawn: the server closed the call before this device answered", new g59.b2[0]);
                }
                break;
        }
    }
}
