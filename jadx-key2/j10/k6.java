package j10;

import j18.cl3;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k6 implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ Exception CG;

    public /* synthetic */ k6(l6 l6Var, Exception exc) {
        this.CG = exc;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        Exception exc = this.CG;
        switch (b) {
            case 0:
                g31.c cVar = g31.c.CG;
                c48.m mVar = g31.l.B;
                if (mVar != null && mVar.H(cVar)) {
                    mVar.J(cVar, "Claude", "Failed to send message: " + c68.p.N(exc));
                }
                return new cl3(exc, null);
            default:
                return String.format(Locale.US, "Quota check unexpected error: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
        }
    }
}
