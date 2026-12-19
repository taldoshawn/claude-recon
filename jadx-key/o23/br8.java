package o23;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes7.dex */
final class br8 implements wq {
    private final bc3 CF;
    final Executor CG;
    private final bc3 CH;
    final ScheduledExecutorService CJ;
    final bp6 CK;
    final SSLSocketFactory CL;
    final bw0 CM;
    private final vv CN = new vv("keepalive time nanos", Long.MAX_VALUE);
    private boolean CP;

    public /* synthetic */ br8(bc3 bc3Var, bc3 bc3Var2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, bw0 bw0Var, int i, boolean z, long j, long j30, int i24, boolean z8, int i39, bp6 bp6Var, boolean z10, pp ppVar, byte[] bArr) {
        this.CF = bc3Var;
        this.CG = (Executor) bc3Var.zza();
        this.CH = bc3Var2;
        this.CJ = (ScheduledExecutorService) bc3Var2.zza();
        this.CL = sSLSocketFactory;
        this.CM = bw0Var;
        l58.m.V(bp6Var, "transportTracerFactory");
        this.CK = bp6Var;
    }

    @Override // o23.wq
    public final x1 BF(SocketAddress socketAddress, wp wpVar, pq pqVar) {
        if (this.CP) {
            p99.d.Q("The transport factory is closed.");
            return null;
        }
        return new bt2(this, (InetSocketAddress) socketAddress, wpVar.B(), wpVar.G(), wpVar.D(), wpVar.J(), new br7(this, this.CN.B()), null);
    }

    @Override // o23.wq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.CP) {
            return;
        }
        this.CP = true;
        this.CF.J(this.CG);
        this.CH.J(this.CJ);
    }

    @Override // o23.wq
    public final ScheduledExecutorService zzb() {
        return this.CJ;
    }
}
