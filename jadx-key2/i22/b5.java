package i22;

import com.anthropic.claude.networking.http.TransportException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class b5 extends q41.b0 {
    public long CG;

    @Override // q41.b0, q41.bq
    public final long CC(q41.l lVar, long j) throws TransportException {
        long jCC = this.CF.CC(lVar, j);
        long j30 = this.CG - jCC;
        this.CG = j30;
        if (j30 >= 0) {
            return jCC;
        }
        throw new TransportException(8, 4, (IOException) null);
    }
}
