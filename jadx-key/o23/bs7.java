package o23;

import com.google.android.libraries.places.internal.zzbii;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes7.dex */
final class bs7 implements Runnable {
    final /* synthetic */ CountDownLatch CF;
    final /* synthetic */ CyclicBarrier CG;
    final /* synthetic */ bq9 CH;
    final /* synthetic */ CountDownLatch CJ;
    final /* synthetic */ bt2 CK;

    public bs7(bt2 bt2Var, CountDownLatch countDownLatch, CyclicBarrier cyclicBarrier, bq9 bq9Var, CountDownLatch countDownLatch2) {
        this.CF = countDownLatch;
        this.CG = cyclicBarrier;
        this.CH = bq9Var;
        this.CJ = countDownLatch2;
        Objects.requireNonNull(bt2Var);
        this.CK = bt2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        bt2 bt2Var;
        bt0 bt0Var;
        q41.bj bjVar = new q41.bj(new bs6(this));
        try {
            try {
                try {
                    this.CF.await();
                    this.CG.await(1000L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    th = th;
                    bt2 bt2Var2 = this.CK;
                    bt2Var2.X(new bt0(bt2Var2, bt2Var2.L().C(bjVar, true)));
                    this.CJ.countDown();
                    throw th;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (BrokenBarrierException | TimeoutException unused2) {
                bt2Var = this.CK;
                bt2Var.C2(0, bx5.INTERNAL_ERROR, v1.Q.G("Timed out waiting for second handshake thread. The transport executor pool may have run out of threads"));
                bt0Var = new bt0(bt2Var, bt2Var.L().C(bjVar, true));
                bt2Var.X(bt0Var);
                this.CJ.countDown();
            }
            bt2 bt2Var3 = this.CK;
            r2 r2Var = bt2Var3.BM;
            if (r2Var == null) {
                bt2Var3.C5(bt2Var3.B3().createSocket(bt2Var3.C8().getAddress(), bt2Var3.C8().getPort()));
            } else {
                if (!(r2Var.D() instanceof InetSocketAddress)) {
                    v1 v1Var = v1.P;
                    String strValueOf = String.valueOf(r2Var.D().getClass());
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 41);
                    sb.append("Unsupported SocketAddress implementation ");
                    sb.append(strValueOf);
                    throw new zzbii(v1Var.G(sb.toString()), null);
                }
                bt2Var3.C5(bt2Var3.C0(r2Var.F(), (InetSocketAddress) r2Var.D(), r2Var.C(), r2Var.B()));
            }
            if (bt2Var3.B4() != null) {
                bt2Var3.C4().setSoTimeout(bt2Var3.BN);
                SSLSocketFactory sSLSocketFactoryB4 = bt2Var3.B4();
                HostnameVerifier hostnameVerifierB5 = bt2Var3.B5();
                Socket socketC4 = bt2Var3.C4();
                String strBR = bt2Var3.BR();
                int iBS = bt2Var3.BS();
                bw0 bw0VarB9 = bt2Var3.B9();
                List list = bt9.B;
                l58.m.V(sSLSocketFactoryB4, "sslSocketFactory");
                l58.m.V(socketC4, "socket");
                l58.m.V(bw0VarB9, "spec");
                SSLSocket sSLSocket = (SSLSocket) sSLSocketFactoryB4.createSocket(socketC4, strBR, iBS, true);
                bw0VarB9.C(sSLSocket, false);
                String strB = bt7.F().B(sSLSocket, strBR, bw0VarB9.B() ? bt9.B : null);
                List list2 = bt9.B;
                boolean zContains = list2.contains(bx2.B(strB));
                String strValueOf2 = String.valueOf(list2);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 50);
                sb2.append("Only ");
                sb2.append(strValueOf2);
                sb2.append(" are supported, but negotiated protocol is %s");
                l58.m.B0(strB, sb2.toString(), zContains);
                if (!hostnameVerifierB5.verify((strBR.startsWith("[") && strBR.endsWith("]")) ? strBR.substring(1, strBR.length() - 1) : strBR, sSLSocket.getSession())) {
                    throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(strBR));
                }
                bt2Var3.C4().setSoTimeout(0);
                bt2Var3.C7(sSLSocket.getSession());
                bt2Var3.C5(sSLSocket);
            }
            bt2Var3.C4().setTcpNoDelay(true);
            Socket socketC5 = bt2Var3.C4();
            q42.l lVar = new q42.l(socketC5);
            InputStream inputStream = socketC5.getInputStream();
            inputStream.getClass();
            q41.bj bjVar2 = new q41.bj(new q41.d(lVar, new q41.b5(inputStream, lVar)));
            try {
                bq9 bq9Var = this.CH;
                Socket socketC6 = bt2Var3.C4();
                q42.l lVar2 = new q42.l(socketC6);
                OutputStream outputStream = socketC6.getOutputStream();
                outputStream.getClass();
                bq9Var.F(new q41.c(lVar2, new q41.bc_(outputStream, lVar2)), bt2Var3.C4());
                pc pcVarD = bt2Var3.Z().D();
                pcVarD.B(r0.B, bt2Var3.C4().getRemoteSocketAddress());
                pcVarD.B(r0.C, bt2Var3.C4().getLocalSocketAddress());
                pcVarD.B(r0.D, bt2Var3.C6());
                pcVarD.B(b13.B, bt2Var3.C6() == null ? ts.NONE : ts.PRIVACY_AND_INTEGRITY);
                bt2Var3.B0(pcVarD.D());
                bt2Var3.X(new bt0(bt2Var3, bt2Var3.L().C(bjVar2, true)));
                this.CJ.countDown();
                synchronized (bt2Var3.Q()) {
                    try {
                        Socket socketC7 = bt2Var3.C4();
                        l58.m.V(socketC7, "socket");
                        bt2Var3.B6(socketC7);
                        if (bt2Var3.C6() != null) {
                            new r6(bt2Var3.C6());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (zzbii e) {
                e = e;
                bjVar = bjVar2;
                this.CK.C2(0, bx5.INTERNAL_ERROR, e.B());
                bt2Var = this.CK;
                bt0Var = new bt0(bt2Var, bt2Var.L().C(bjVar, true));
                bt2Var.X(bt0Var);
                this.CJ.countDown();
            } catch (Exception e14) {
                e = e14;
                bjVar = bjVar2;
                bt2 bt2Var4 = this.CK;
                b21.K(bt2Var4.C4());
                bt2Var4.J(e);
                bt2Var = bt2Var4;
                bt0Var = new bt0(bt2Var, bt2Var.L().C(bjVar, true));
                bt2Var.X(bt0Var);
                this.CJ.countDown();
            } catch (Throwable th3) {
                th = th3;
                bjVar = bjVar2;
                bt2 bt2Var5 = this.CK;
                bt2Var5.X(new bt0(bt2Var5, bt2Var5.L().C(bjVar, true)));
                this.CJ.countDown();
                throw th;
            }
        } catch (zzbii e97) {
            e = e97;
            this.CK.C2(0, bx5.INTERNAL_ERROR, e.B());
            bt2Var = this.CK;
            bt0Var = new bt0(bt2Var, bt2Var.L().C(bjVar, true));
            bt2Var.X(bt0Var);
            this.CJ.countDown();
        } catch (Exception e100) {
            e = e100;
            bt2 bt2Var6 = this.CK;
            b21.K(bt2Var6.C4());
            bt2Var6.J(e);
            bt2Var = bt2Var6;
            bt0Var = new bt0(bt2Var, bt2Var.L().C(bjVar, true));
            bt2Var.X(bt0Var);
            this.CJ.countDown();
        }
    }
}
