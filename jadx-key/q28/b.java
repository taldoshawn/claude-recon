package q28;

import java.io.IOException;
import java.util.List;
import java.util.regex.Pattern;
import m90.kq;
import okhttp3.OkHttpClient;
import q20.bc_;
import q20.bf;
import q20.w;
import q20.z;
import q41.b1;
import q41.bj;
import q41.bq;
import q41.bs;
import q41.l;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b implements bq {
    public final bf CF;
    public final b1 CG;
    public boolean CH;
    public final /* synthetic */ h CJ;

    public b(h hVar, bf bfVar) {
        this.CJ = hVar;
        this.CF = bfVar;
        this.CG = new b1(((bj) hVar.D.CH).CF.T());
    }

    public final void B(bc_ bc_Var) {
        OkHttpClient okHttpClient;
        z zVar;
        h hVar = this.CJ;
        byte b = hVar.F;
        if (b != 6) {
            if (b != 5) {
                p99.d.B4(hVar.F, "state: ");
                return;
            }
            b1 b1Var = this.CG;
            bs bsVar = b1Var.H;
            b1Var.H = bs.G;
            bsVar.D();
            bsVar.F();
            hVar.F = (byte) 6;
            if (bc_Var.size() <= 0 || (okHttpClient = hVar.B) == null || (zVar = okHttpClient.M) == null) {
                return;
            }
            int i = q27.h.B;
            if (zVar != z.JT) {
                Pattern pattern = w.N;
                bf bfVar = this.CF;
                List listB8 = kq.B8(bfVar, bc_Var);
                if (listB8.isEmpty()) {
                    return;
                }
                zVar.S(bfVar, listB8);
            }
        }
    }

    @Override // q41.bq
    public long CC(l lVar, long j) throws IOException {
        h hVar = this.CJ;
        try {
            return ((bj) hVar.D.CH).CC(lVar, j);
        } catch (IOException e) {
            hVar.C.D();
            B(h.H);
            throw e;
        }
    }

    @Override // q41.bq
    public final bs T() {
        return this.CG;
    }
}
