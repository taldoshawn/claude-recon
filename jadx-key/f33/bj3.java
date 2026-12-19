package f33;

import com.anthropic.claude.networking.sse.SseStreamException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
public final class bj3 extends p60.l implements p69.k {
    public /* synthetic */ Throwable CF;
    public final /* synthetic */ bj5 CG;
    public final /* synthetic */ p70.b2 CH;
    public final /* synthetic */ p70.b7 CJ;
    public final /* synthetic */ p70.b7 CK;
    public final /* synthetic */ p70.b7 CL;
    public final /* synthetic */ p90.b8 CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj3(bj5 bj5Var, p70.b2 b2Var, p70.b7 b7Var, p70.b7 b7Var2, p70.b7 b7Var3, p90.b8 b8Var, p58.f fVar) {
        super(3, fVar);
        this.CG = bj5Var;
        this.CH = b2Var;
        this.CJ = b7Var;
        this.CK = b7Var2;
        this.CL = b7Var3;
        this.CM = b8Var;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        p70.b7 b7Var = this.CL;
        p90.b8 b8Var = this.CM;
        bj3 bj3Var = new bj3(this.CG, this.CH, this.CJ, this.CK, b7Var, b8Var, (p58.f) obj3);
        bj3Var.CF = (Throwable) obj2;
        bj3Var.invokeSuspend(p51.b2.B);
        throw null;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        d27.d dVar;
        Throwable th = this.CF;
        p51.j.F(obj);
        if (th instanceof CancellationException) {
            throw th;
        }
        p55.b bVar = bj5.F3;
        bj5 bj5Var = this.CG;
        Map mapR = bj5Var.R();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapR.entrySet()) {
            if (!((bg2) entry.getValue()).H) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        bj5Var.C9.setValue(linkedHashMap);
        bj5Var.DB();
        String str = c9.B;
        SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
        c72.bv bvVar = sseStreamException != null ? new c72.bv(sseStreamException.CF) : new c72.bv(th);
        c72.bv bvVarB38 = c72.bv.B38(bvVar, null, bj5Var.S.B(bvVar), null, 13);
        boolean zBS = bj5.BS(th);
        p70.b7 b7Var = this.CL;
        p70.b7 b7Var2 = this.CK;
        p70.b7 b7Var3 = this.CJ;
        if (zBS) {
            SseStreamException sseStreamException2 = th instanceof SseStreamException ? (SseStreamException) th : null;
            d32.b bVarP = null;
            if (sseStreamException2 != null && (dVar = sseStreamException2.CF) != null) {
                bVarP = j69.h.P(dVar);
            }
            this.CH.CF = bVarP != null;
            c72.bk bkVar = (c72.bk) b7Var3.CF;
            if (bkVar != null) {
                bkVar.C(p6.f.BK(bvVarB38, ((g29.j) b7Var2.CF).J4()));
            }
        } else if (b7Var.CF == null) {
            p90.b9.BF(this.CM, null, 0, new f31.b4(b7Var, b7Var3, b7Var2, (byte) 21), 3);
        }
        b7Var.CF = bvVarB38;
        throw th;
    }
}
