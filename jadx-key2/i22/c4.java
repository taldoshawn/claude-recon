package i22;

import com.anthropic.claude.networking.http.ServerSentEventTooLargeException;
import java.io.EOFException;
import m90.jk;

/* JADX INFO: loaded from: classes2.dex */
public final class c4 {
    public static final q41.p J;
    public static final q41.p K;
    public static final q41.p L;
    public static final q41.p M;
    public static final q41.p N;
    public final q41.n B;
    public final long C;
    public boolean D;
    public String F;
    public String G;
    public final q41.l H;

    static {
        q41.p pVar = new q41.p(jk.BJ("\ufeff"));
        pVar.CH = "\ufeff";
        J = pVar;
        q41.p pVar2 = new q41.p(jk.BJ("\r\n"));
        pVar2.CH = "\r\n";
        K = pVar2;
        q41.p pVar3 = new q41.p(jk.BJ("data"));
        pVar3.CH = "data";
        L = pVar3;
        q41.p pVar4 = new q41.p(jk.BJ("event"));
        pVar4.CH = "event";
        M = pVar4;
        q41.p pVar5 = new q41.p(jk.BJ("id"));
        pVar5.CH = "id";
        N = pVar5;
    }

    public c4(q41.n nVar, long j, boolean z) {
        this.B = nVar;
        this.C = Math.min(j, j);
        this.F = "";
        this.G = "";
        this.H = new q41.l();
    }

    public final c3 B() throws ServerSentEventTooLargeException, EOFException {
        long jBG;
        long j;
        c3 c3Var;
        boolean z = this.D;
        q41.n nVar = this.B;
        if (!z) {
            this.D = true;
            q41.p pVar = J;
            if (nVar.GM(0L, pVar)) {
                nVar.skip(pVar.CF.length);
            }
        }
        loop0: while (true) {
            long j30 = 0;
            do {
                jBG = nVar.B0().BG(K, j30);
                j = this.C;
                if (jBG <= j && (jBG >= 0 || nVar.B0().CG <= j)) {
                    if (jBG >= 0) {
                        break;
                    }
                    j30 = nVar.B0().CG;
                    jBG = -1;
                } else {
                    break loop0;
                }
            } while (nVar.CR(j30 + 1));
            if (jBG < 0) {
                if (nVar.CR(1L)) {
                    throw new EOFException("event stream ended inside a line");
                }
                return null;
            }
            q41.l lVar = this.H;
            if (jBG == 0) {
                C();
                long j60 = lVar.CG;
                if (j60 != 0) {
                    long j68 = j60 - 1;
                    String str = this.G;
                    if (j68 < 4096) {
                        if (str.length() == 0) {
                            str = null;
                        }
                        String strCS = lVar.CS(j68, p79.c.B);
                        String str2 = this.F;
                        if (str2.length() == 0) {
                            str2 = null;
                        }
                        c3Var = new c3(str, strCS, str2, null);
                    } else {
                        if (str.length() == 0) {
                            str = null;
                        }
                        q41.p pVarDM = lVar.DM(j68);
                        String str3 = this.F;
                        if (str3.length() == 0) {
                            str3 = null;
                        }
                        c3Var = new c3(str, null, str3, pVarDM);
                    }
                    lVar.skip(1L);
                    this.G = "";
                    return c3Var;
                }
                this.G = "";
            } else {
                long jBZ = this.B.BZ((byte) 58, 0L, jBG);
                long j90 = jBZ;
                if (jBZ < 0) {
                    j90 = jBG;
                }
                long j100 = jBG;
                if (jBZ >= 0) {
                    j100 = jBZ + 1;
                }
                if (j100 < jBG && nVar.B0().BC(j100) == 32) {
                    j100++;
                }
                long j101 = jBG - j100;
                if (j90 == 4 && nVar.GM(0L, L)) {
                    if (lVar.CG + j101 > j) {
                        throw new ServerSentEventTooLargeException(j);
                    }
                    nVar.skip(j100);
                    nVar.DH(lVar, j101);
                    lVar.FJ(10);
                } else if (j90 == 5 && nVar.GM(0L, M)) {
                    nVar.skip(j100);
                    this.G = nVar.DJ(j101);
                } else if (j90 == 2 && nVar.GM(0L, N)) {
                    nVar.skip(j100);
                    if (this.B.BZ((byte) 0, 0L, j101) < 0) {
                        this.F = nVar.DJ(j101);
                    } else {
                        nVar.skip(j101);
                    }
                } else {
                    nVar.skip(jBG);
                }
                C();
            }
        }
        throw new ServerSentEventTooLargeException(j);
    }

    public final void C() {
        q41.n nVar = this.B;
        if (nVar.readByte() == 13 && nVar.CR(1L) && nVar.B0().BC(0L) == 10) {
            nVar.skip(1L);
        }
    }

    public /* synthetic */ c4(q41.n nVar, long j, int i) {
        this(nVar, (i & 2) != 0 ? 16777216L : j, true);
    }
}
