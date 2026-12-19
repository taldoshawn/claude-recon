package o23;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
final class bt0 implements Runnable, bx6 {
    private final bt5 CF;
    final bx7 CG;
    boolean CH;
    final /* synthetic */ bt2 CJ;

    public bt0(bt2 bt2Var, bx7 bx7Var) {
        Objects.requireNonNull(bt2Var);
        this.CJ = bt2Var;
        this.CF = new bt5(Level.FINE, bt2.class);
        this.CH = true;
        this.CG = bx7Var;
    }

    @Override // o23.bx6
    public final void B3(int i, bx5 bx5Var) {
        boolean z = true;
        this.CF.D(1, i, bx5Var);
        v1 v1VarH = bt2.BX(bx5Var).H("Rst Stream");
        if (v1VarH.J() != tx.CANCELLED && v1VarH.J() != tx.DEADLINE_EXCEEDED) {
            z = false;
        }
        boolean z8 = z;
        bt2 bt2Var = this.CJ;
        synchronized (bt2Var.Q()) {
            try {
                bs2 bs2Var = (bs2) bt2Var.R().get(Integer.valueOf(i));
                if (bs2Var != null) {
                    bs2Var.BH().BN();
                    int i24 = c34.B;
                    bt2Var.BT(i, v1VarH, bx5Var == bx5.REFUSED_STREAM ? wk.REFUSED : wk.PROCESSED, z8, null, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o23.bx6
    public final void B4(boolean z, boolean z8, int i, int i24, List list, int i39) {
        boolean z10 = true;
        this.CF.C(1, i, list, z8);
        bt2 bt2Var = this.CJ;
        v1 v1VarG = null;
        if (bt2Var.BD() != Integer.MAX_VALUE) {
            long jL = 0;
            for (int i100 = 0; i100 < list.size(); i100++) {
                bx9 bx9Var = (bx9) list.get(i100);
                jL += (long) (bx9Var.C.L() + bx9Var.B.L() + 32);
            }
            int iMin = (int) Math.min(jL, 2147483647L);
            if (iMin > bt2Var.BD()) {
                v1 v1Var = v1.M;
                Locale locale = Locale.US;
                StringBuilder sbX = j7.b.X(bt2Var.BD(), "Response ", true != z8 ? "header" : "trailer", " metadata larger than ", ": ");
                sbX.append(iMin);
                v1VarG = v1Var.G(sbX.toString());
            }
        }
        synchronized (bt2Var.Q()) {
            try {
                bs2 bs2Var = (bs2) bt2Var.R().get(Integer.valueOf(i));
                if (bs2Var == null) {
                    if (bt2Var.BV(i)) {
                        bt2Var.N().B3(i, bx5.STREAM_CLOSED);
                    }
                } else if (v1VarG == null) {
                    bs2Var.BH().BN();
                    int i101 = c34.B;
                    bs2Var.BH().BL(list, z8);
                } else {
                    if (!z8) {
                        bt2Var.N().B3(i, bx5.CANCEL);
                    }
                    bs2Var.BH().B5(v1VarG, wk.PROCESSED, false, new sr());
                }
                z10 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.CJ.C1(bx5.PROTOCOL_ERROR, b05.dg.J(new StringBuilder(String.valueOf(i).length() + 36), "Received header for unknown stream: ", i));
        }
    }

    @Override // o23.bx6
    public final void B5(boolean z, int i, int i24) {
        this.CF.H(1, (((long) i) << 32) | (((long) i24) & 4294967295L));
        bt2 bt2Var = this.CJ;
        if (!z) {
            synchronized (bt2Var.Q()) {
                bt2Var.N().CQ(true, i, i24);
            }
        } else {
            synchronized (bt2Var.Q()) {
                bt2Var.B2();
                bt2.BQ.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "ping", "Received unexpected ping ack. No ping outstanding");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // o23.bx6
    public final void B6(int i, long j) {
        boolean z = true;
        this.CF.M(1, i, j);
        bt2 bt2Var = this.CJ;
        synchronized (bt2Var.Q()) {
            try {
                if (i == 0) {
                    bt2Var.P().C(null, (int) j);
                    return;
                }
                bs2 bs2Var = (bs2) bt2Var.R().get(Integer.valueOf(i));
                if (bs2Var == null) {
                    if (bt2Var.BV(i)) {
                    }
                    if (z) {
                        this.CJ.C1(bx5.PROTOCOL_ERROR, b05.dg.J(new StringBuilder(String.valueOf(i).length() + 43), "Received window_update for unknown stream: ", i));
                    }
                }
                bt2Var.P().C(bs2Var.BH().BQ(), (int) j);
                z = false;
                if (z) {
                    this.CJ.C1(bx5.PROTOCOL_ERROR, b05.dg.J(new StringBuilder(String.valueOf(i).length() + 43), "Received window_update for unknown stream: ", i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o23.bx6
    public final void B7(boolean z, int i, q41.n nVar, int i24, int i39) {
        this.CF.B(1, i, nVar.B0(), i24, z);
        bt2 bt2Var = this.CJ;
        bs2 bs2VarBW = bt2Var.BW(i);
        if (bs2VarBW != null) {
            long j = i24;
            nVar.D7(j);
            q41.l lVar = new q41.l();
            lVar.GL(nVar.B0(), j);
            bs2VarBW.BH().BN();
            int i100 = c34.B;
            synchronized (this.CJ.Q()) {
                bs2VarBW.BH().BM(lVar, z, i39 - i24);
            }
        } else {
            if (!bt2Var.BV(i)) {
                this.CJ.C1(bx5.PROTOCOL_ERROR, b05.dg.J(new StringBuilder(String.valueOf(i).length() + 34), "Received data for unknown stream: ", i));
                return;
            }
            synchronized (bt2Var.Q()) {
                bt2Var.N().B3(i, bx5.STREAM_CLOSED);
            }
            nVar.skip(i24);
        }
        bt2 bt2Var2 = this.CJ;
        bt2Var2.V(bt2Var2.T() + i39);
        if (bt2Var2.T() >= bt2Var2.K() * 0.5f) {
            synchronized (bt2Var2.Q()) {
                bt2Var2.N().DW(0, bt2Var2.T());
            }
            this.CJ.V(0);
        }
    }

    @Override // o23.bx6
    public final void B8(boolean z, c01 c01Var) {
        boolean zB;
        this.CF.G(1, c01Var);
        bt2 bt2Var = this.CJ;
        synchronized (bt2Var.Q()) {
            try {
                if (c01Var.C(4)) {
                    bt2Var.B7(c01Var.D(4));
                }
                if (c01Var.C(7)) {
                    zB = bt2Var.P().B(c01Var.D(7));
                } else {
                    zB = false;
                }
                if (this.CH) {
                    b99 b99VarM = bt2Var.M();
                    pf pfVarZ = bt2Var.Z();
                    b99VarM.D(pfVarZ);
                    bt2Var.B0(pfVarZ);
                    bt2Var.M().zzb();
                    this.CH = false;
                }
                bt2Var.N().D1(c01Var);
                if (zB) {
                    bt2Var.P().H();
                }
                bt2Var.BZ();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o23.bx6
    public final void B9(int i, bx5 bx5Var, q41.p pVar) {
        this.CF.L(1, i, bx5Var, pVar);
        if (bx5Var == bx5.ENHANCE_YOUR_CALM) {
            String strB3 = pVar.B3();
            boolean z = bt2.BR;
            bt2.BQ.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "goAway", this + ": Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: " + strB3);
            if ("too_many_pings".equals(strB3)) {
                this.CJ.BC().run();
            }
        }
        v1 v1VarH = b19.D(bx5Var.CF).H("Received Goaway");
        if (pVar.L() > 0) {
            v1VarH = v1VarH.H(pVar.B3());
        }
        this.CJ.C2(i, null, v1VarH);
    }

    @Override // o23.bx6
    public final void BB(int i, int i24, List list) {
        this.CF.K(1, i, i24, list);
        bt2 bt2Var = this.CJ;
        synchronized (bt2Var.Q()) {
            bt2Var.N().B3(i, bx5.PROTOCOL_ERROR);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        bt2 bt2Var;
        v1 v1VarB1;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (true) {
            try {
                boolean zBN = this.CG.BN(this);
                bt2Var = this.CJ;
                if (!zBN) {
                    break;
                } else {
                    bt2Var.BB();
                }
            } catch (Throwable th) {
                try {
                    this.CJ.C2(0, bx5.PROTOCOL_ERROR, v1.P.G("error in frame handler").F(th));
                } catch (Throwable th2) {
                    try {
                        this.CG.close();
                    } catch (IOException e) {
                        bt2.BQ.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e);
                    } catch (RuntimeException e14) {
                        if (!"bio == null".equals(e14.getMessage())) {
                            throw e14;
                        }
                    }
                    this.CJ.M().H();
                    Thread.currentThread().setName(name);
                    throw th2;
                }
            }
        }
        synchronized (bt2Var.Q()) {
            v1VarB1 = bt2Var.B1();
        }
        if (v1VarB1 == null) {
            v1VarB1 = v1.Q.G("End of stream or IOException");
        }
        this.CJ.C2(0, bx5.INTERNAL_ERROR, v1VarB1);
        try {
            this.CG.close();
        } catch (IOException e97) {
            bt2.BQ.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e97);
        } catch (RuntimeException e100) {
            if (!"bio == null".equals(e100.getMessage())) {
                throw e100;
            }
        }
        this.CJ.M().H();
        Thread.currentThread().setName(name);
    }
}
