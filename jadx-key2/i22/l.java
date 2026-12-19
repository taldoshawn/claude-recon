package i22;

import com.anthropic.claude.networking.http.ServerSentEventTooLargeException;
import java.io.EOFException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements c5 {
    public final k B;
    public final long C;

    public l(k kVar, long j) {
        this.B = kVar;
        this.C = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean D(p92.b0 b0Var, i29.g gVar) {
        boolean zBooleanValue;
        if (!(((p92.z) b0Var).CK.G(gVar) instanceof p92.s)) {
            return true;
        }
        try {
            zBooleanValue = ((Boolean) p90.b9.BM(p90.b9.B5(((p90.b) b0Var).CJ), new h93.c4(b0Var, gVar, (byte) 10))).booleanValue();
        } catch (CancellationException unused) {
            zBooleanValue = false;
        }
        return zBooleanValue;
    }

    public static Integer F(p92.b0 b0Var, c4 c4Var) throws ServerSentEventTooLargeException, EOFException {
        c3 c3VarB = c4Var.B();
        if (c3VarB != null) {
            String str = c3VarB.F;
            q41.p pVar = c3VarB.D;
            String str2 = c3VarB.B;
            if (D(b0Var, pVar != null ? new i29.g(str, str2, null, pVar) : new i29.g(str, str2, c3VarB.B(), null))) {
                long jL = pVar != null ? pVar.L() : c3VarB.B().length();
                int iMin = 65;
                if (jL <= 16777216) {
                    iMin = (int) Math.min(((((long) (str2 != null ? str2.length() : 0)) + jL) + ((long) (str != null ? str.length() : 0))) / 16384, 63L);
                }
                return Integer.valueOf(iMin);
            }
        }
        return null;
    }

    @Override // i22.c5
    public final p93.p C(n nVar, p69.g gVar, p69.b bVar) {
        return new i33.b5(p93.v.H(p93.v.M(new d38.bk((c5) this, nVar, gVar, bVar, (p58.f) null, (byte) 13)), 64), (byte) 17);
    }
}
