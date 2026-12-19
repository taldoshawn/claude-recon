package q28;

import b05.dh;
import j4.b5;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.util.Arrays;
import m90.jk;
import m90.kb;
import okhttp3.OkHttpClient;
import p79.x;
import q20.bb;
import q20.bc_;
import q20.bf;
import q20.bp;
import q20.br;
import q20.bw;
import q20.bx;
import q21.l;
import q41.bh;
import q41.bj;
import q41.bn;
import q41.bq;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements q27.g {
    public static final bc_ H;
    public final OkHttpClient B;
    public final q27.f C;
    public final j7.c D;
    public byte F;
    public final dh G;

    static {
        String[] strArr = (String[]) Arrays.copyOf(new String[]{"OkHttp-Response-Body", "Truncated"}, 2);
        if (strArr.length % 2 != 0) {
            p99.d.B3("Expected alternating header names and values");
            return;
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        int length = strArr2.length;
        int i = 0;
        for (int i24 = 0; i24 < length; i24++) {
            if (strArr2[i24] == null) {
                p99.d.B3("Headers cannot be null");
                return;
            }
            strArr2[i24] = x.FG(strArr[i24]).toString();
        }
        int iBW = jk.BW(0, strArr2.length - 1, 2);
        if (iBW >= 0) {
            while (true) {
                String str = strArr2[i];
                String str2 = strArr2[i + 1];
                q21.g.H(str);
                q21.g.J(str2, str);
                if (i == iBW) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        H = new bc_(strArr2);
    }

    public h(OkHttpClient okHttpClient, q27.f fVar, j7.c cVar) {
        this.B = okHttpClient;
        this.C = fVar;
        this.D = cVar;
        this.G = new dh((bj) cVar.CH);
    }

    @Override // q27.g
    public final void B() {
        ((bh) this.D.CJ).flush();
    }

    @Override // q27.g
    public final bq C(bx bxVar) {
        br brVar = bxVar.CF;
        if (!q27.h.B(bxVar)) {
            return M(brVar.B, 0L);
        }
        String strB = bxVar.CL.B("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        if ("chunked".equalsIgnoreCase(strB)) {
            bf bfVar = brVar.B;
            if (this.F == 4) {
                this.F = (byte) 5;
                return new d(this, bfVar);
            }
            p99.d.J(this.F, "state: ");
            return null;
        }
        long jH = l.H(bxVar);
        if (jH != -1) {
            return M(brVar.B, jH);
        }
        bf bfVar2 = brVar.B;
        if (this.F != 4) {
            p99.d.J(this.F, "state: ");
            return null;
        }
        this.F = (byte) 5;
        this.C.D();
        return new g(this, bfVar2);
    }

    @Override // q27.g
    public final boolean D() {
        return this.F == 6;
    }

    @Override // q27.g
    public final bw F(boolean z) {
        dh dhVar = this.G;
        bj bjVar = (bj) dhVar.CH;
        byte b = this.F;
        if (b != 0 && b != 1 && b != 2 && b != 3) {
            p99.d.J(this.F, "state: ");
            return null;
        }
        try {
            String strC5 = bjVar.C5(dhVar.CG);
            dhVar.CG -= (long) strC5.length();
            b5 b5VarB3 = kb.B3(strC5);
            int i = b5VarB3.C;
            bw bwVar = new bw();
            bwVar.C = (bp) b5VarB3.D;
            bwVar.D = i;
            bwVar.F = (String) b5VarB3.F;
            bb bbVar = new bb();
            while (true) {
                String strC6 = bjVar.C5(dhVar.CG);
                dhVar.CG -= (long) strC6.length();
                if (strC6.length() == 0) {
                    break;
                }
                bbVar.C(strC6);
            }
            bwVar.H = q21.g.F(q21.g.C(bbVar));
            if (z && i == 100) {
                return null;
            }
            if (i == 100) {
                this.F = (byte) 3;
                return bwVar;
            }
            if (102 > i || i >= 200) {
                this.F = (byte) 4;
                return bwVar;
            }
            this.F = (byte) 3;
            return bwVar;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.C.F().B.L.L()), e);
        }
    }

    @Override // q27.g
    public final long G(bx bxVar) {
        if (!q27.h.B(bxVar)) {
            return 0L;
        }
        String strB = bxVar.CL.B("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        if ("chunked".equalsIgnoreCase(strB)) {
            return -1L;
        }
        return l.H(bxVar);
    }

    @Override // q27.g
    public final bn H(br brVar, long j) {
        if ("chunked".equalsIgnoreCase(brVar.D.B("Transfer-Encoding"))) {
            if (this.F == 1) {
                this.F = (byte) 2;
                return new c(this);
            }
            p99.d.J(this.F, "state: ");
            return null;
        }
        if (j == -1) {
            p99.d.Q("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.F == 1) {
            this.F = (byte) 2;
            return new c30.l(this);
        }
        p99.d.J(this.F, "state: ");
        return null;
    }

    @Override // q27.g
    public final void J() {
        ((bh) this.D.CJ).flush();
    }

    @Override // q27.g
    public final q27.f K() {
        return this.C;
    }

    @Override // q27.g
    public final void L(br brVar) {
        Proxy.Type type = this.C.F().C.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(brVar.C);
        sb.append(' ');
        bf bfVar = brVar.B;
        if (bfVar.H() || type != Proxy.Type.HTTP) {
            String strC = bfVar.C();
            String strF = bfVar.F();
            if (strF != null) {
                strC = strC + '?' + strF;
            }
            sb.append(strC);
        } else {
            sb.append(bfVar);
        }
        sb.append(" HTTP/1.1");
        P(brVar.D, sb.toString());
    }

    public final f M(bf bfVar, long j) {
        if (this.F == 4) {
            this.F = (byte) 5;
            return new f(this, bfVar, j);
        }
        p99.d.J(this.F, "state: ");
        return null;
    }

    public final void N(bx bxVar) {
        long jH = l.H(bxVar);
        if (jH == -1) {
            return;
        }
        f fVarM = M(bxVar.CF.B, jH);
        l.K(fVarM, Integer.MAX_VALUE);
        fVarM.close();
    }

    public final void P(bc_ bc_Var, String str) {
        if (this.F != 0) {
            p99.d.J(this.F, "state: ");
            return;
        }
        j7.c cVar = this.D;
        bh bhVar = (bh) cVar.CJ;
        bhVar.CF(str);
        bhVar.CF("\r\n");
        int size = bc_Var.size();
        int i = 0;
        while (true) {
            bh bhVar2 = (bh) cVar.CJ;
            if (i >= size) {
                bhVar2.CF("\r\n");
                this.F = (byte) 1;
                return;
            } else {
                bhVar2.CF(q21.g.D(bc_Var, i));
                bhVar2.CF(": ");
                bhVar2.CF(q21.g.G(bc_Var, i));
                bhVar2.CF("\r\n");
                i++;
            }
        }
    }

    @Override // q27.g
    public final q41.bp S() {
        return this.D;
    }

    @Override // q27.g
    public final void cancel() {
        this.C.cancel();
    }
}
