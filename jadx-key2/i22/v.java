package i22;

import java.io.IOException;
import kotlinx.serialization.json.JsonDecodingException;
import m90.l2;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements bn {
    public static final v C = new v(0);
    public static final v D = new v(1);
    public final /* synthetic */ byte B;

    public /* synthetic */ v(byte b) {
        this.B = b;
    }

    @Override // i22.bn
    public final Object B(q14.c cVar, q09.c cVar2, q41.n nVar) throws IOException {
        IOException iOException;
        switch (this.B) {
            case 0:
                try {
                    return l2.P(cVar, cVar2, nVar.GZ());
                } catch (JsonDecodingException e) {
                    Throwable cause = e.getCause();
                    iOException = cause instanceof IOException ? (IOException) cause : null;
                    if (iOException != null) {
                        throw iOException;
                    }
                    throw e;
                }
            default:
                try {
                    return q15.b1.K(cVar, cVar2, new q17.b(nVar));
                } catch (JsonDecodingException e14) {
                    Throwable cause2 = e14.getCause();
                    iOException = cause2 instanceof IOException ? (IOException) cause2 : null;
                    if (iOException != null) {
                        throw iOException;
                    }
                    throw e14;
                }
        }
    }
}
