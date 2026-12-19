package q29;

import d2.fn;
import j4.b5;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import m90.kb;
import okhttp3.OkHttpClient;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import p52.b7;
import q20.bb;
import q20.bc_;
import q20.bf;
import q20.bp;
import q20.br;
import q20.bw;
import q20.bx;
import q41.bn;
import q41.bq;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements q27.g {
    public static final List J = q21.l.P(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});
    public static final List K = q21.l.P(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});
    public final q24.r B;
    public final q27.j C;
    public final n D;
    public volatile x F;
    public final bp G;
    public volatile boolean H;

    public p(OkHttpClient okHttpClient, q27.f fVar, q27.j jVar, n nVar) {
        this.B = (q24.r) fVar;
        this.C = jVar;
        this.D = nVar;
        List list = okHttpClient.W;
        bp bpVar = bp.H2_PRIOR_KNOWLEDGE;
        this.G = list.contains(bpVar) ? bpVar : bp.HTTP_2;
    }

    @Override // q27.g
    public final void B() {
        x xVar = this.F;
        xVar.getClass();
        xVar.CP.close();
    }

    @Override // q27.g
    public final bq C(bx bxVar) {
        x xVar = this.F;
        xVar.getClass();
        return xVar.CN;
    }

    @Override // q27.g
    public final boolean D() {
        boolean z;
        x xVar = this.F;
        if (xVar == null) {
            return false;
        }
        synchronized (xVar) {
            v vVar = xVar.CN;
            z = false;
            if (vVar.CG && vVar.CJ.DZ()) {
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    @Override // q27.g
    public final bw F(boolean z) throws IOException {
        bc_ bc_Var;
        boolean z8;
        x xVar = this.F;
        if (xVar == null) {
            p99.d.B7("stream wasn't created");
            return null;
        }
        synchronized (xVar) {
            while (xVar.CL.isEmpty() && xVar.H() == 0) {
                boolean z10 = true;
                if (!z) {
                    xVar.CG.getClass();
                    t tVar = xVar.CP;
                    if (!tVar.CH) {
                        z8 = tVar.CF;
                    }
                    if (!z8) {
                        z10 = false;
                    }
                }
                if (z10) {
                    xVar.JX.N();
                }
                try {
                    try {
                        xVar.wait();
                        if (z10) {
                            xVar.JX.R();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    if (z10) {
                        xVar.JX.R();
                    }
                    throw th;
                }
            }
            if (xVar.CL.isEmpty()) {
                IOException iOException = xVar.K1;
                if (iOException != null) {
                    throw iOException;
                }
                int iH = xVar.H();
                fn.B(iH);
                throw new StreamResetException(iH);
            }
            Object objRemoveFirst = xVar.CL.removeFirst();
            objRemoveFirst.getClass();
            bc_Var = (bc_) objRemoveFirst;
        }
        bp bpVar = this.G;
        ArrayList arrayList = new ArrayList(20);
        int size = bc_Var.size();
        b5 b5VarB3 = null;
        for (int i = 0; i < size; i++) {
            String strD = q21.g.D(bc_Var, i);
            String strG = q21.g.G(bc_Var, i);
            if (strD.equals(":status")) {
                b5VarB3 = kb.B3("HTTP/1.1 ".concat(strG));
            } else if (!K.contains(strD)) {
                arrayList.add(strD);
                arrayList.add(p79.x.FG(strG).toString());
            }
        }
        if (b5VarB3 == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        bw bwVar = new bw();
        bwVar.C = bpVar;
        bwVar.D = b5VarB3.C;
        bwVar.F = (String) b5VarB3.F;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        bb bbVar = new bb();
        b7.BD((ArrayList) bbVar.B, strArr);
        bwVar.H = bbVar;
        if (z && bwVar.D == 100) {
            return null;
        }
        return bwVar;
    }

    @Override // q27.g
    public final long G(bx bxVar) {
        if (q27.h.B(bxVar)) {
            return q21.l.H(bxVar);
        }
        return 0L;
    }

    @Override // q27.g
    public final bn H(br brVar, long j) {
        x xVar = this.F;
        xVar.getClass();
        return xVar.CP;
    }

    @Override // q27.g
    public final void J() {
        this.D.KD.flush();
    }

    @Override // q27.g
    public final q27.f K() {
        return this.B;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e1  */
    @Override // q27.g
    public final void L(br brVar) throws IOException {
        int i;
        x xVar;
        boolean z;
        if (this.F != null) {
            return;
        }
        boolean z8 = brVar.F != null;
        bc_ bc_Var = brVar.D;
        ArrayList arrayList = new ArrayList(bc_Var.size() + 4);
        arrayList.add(new c(brVar.C, c.H));
        q41.p pVar = c.J;
        bf bfVar = brVar.B;
        String strC = bfVar.C();
        String strF = bfVar.F();
        if (strF != null) {
            strC = strC + '?' + strF;
        }
        arrayList.add(new c(strC, pVar));
        String strB = bc_Var.B("Host");
        if (strB != null) {
            arrayList.add(new c(strB, c.L));
        }
        arrayList.add(new c(bfVar.B, c.K));
        int size = bc_Var.size();
        for (int i24 = 0; i24 < size; i24++) {
            String strD = q21.g.D(bc_Var, i24);
            Locale locale = Locale.US;
            String strZ = e8.l.Z(locale, strD, locale);
            if (!J.contains(strZ) || (strZ.equals("te") && q21.g.G(bc_Var, i24).equals("trailers"))) {
                arrayList.add(new c(strZ, q21.g.G(bc_Var, i24)));
            }
        }
        n nVar = this.D;
        boolean z10 = !z8;
        synchronized (nVar.KD) {
            synchronized (nVar) {
                try {
                    if (nVar.CK > 1073741823) {
                        nVar.S(8);
                    }
                    if (nVar.CL) {
                        throw new ConnectionShutdownException();
                    }
                    i = nVar.CK;
                    nVar.CK = i + 2;
                    xVar = new x(i, nVar, z10, false, null);
                    if (z8 && nVar.K9 < nVar.KB) {
                        z = xVar.CJ >= xVar.CK;
                    }
                    if (xVar.K()) {
                        nVar.CG.put(Integer.valueOf(i), xVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            nVar.KD.W(i, arrayList, z10);
        }
        if (z) {
            nVar.KD.flush();
        }
        this.F = xVar;
        boolean z11 = this.H;
        x xVar2 = this.F;
        if (z11) {
            xVar2.getClass();
            xVar2.G(9);
            p99.d.B7("Canceled");
            return;
        }
        xVar2.getClass();
        w wVar = xVar2.JX;
        long j = this.C.J;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        wVar.L(j, timeUnit);
        x xVar3 = this.F;
        xVar3.getClass();
        xVar3.JZ.L(this.C.K, timeUnit);
    }

    @Override // q27.g
    public final q41.bp S() {
        x xVar = this.F;
        xVar.getClass();
        return xVar;
    }

    @Override // q27.g
    public final void cancel() {
        this.H = true;
        x xVar = this.F;
        if (xVar != null) {
            xVar.G(9);
        }
    }
}
