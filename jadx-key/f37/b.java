package f37;

import c68.c4;
import c68.m;
import com.anthropic.claude.networking.sse.SseStreamException;
import d27.c;
import d27.d;
import f04.dp;
import g59.q;
import g59.z;
import j10.qz;
import j77.f5;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import p51.b2;
import p51.j;
import p52.v;
import p58.f;
import p60.l;
import p69.k;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends l implements k {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Throwable CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(byte b, int i, f fVar) {
        super(i, fVar);
        this.CF = b;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        byte b = this.CF;
        b2 b2Var = b2.B;
        Throwable th = (Throwable) obj2;
        f fVar = (f) obj3;
        byte b44 = 3;
        byte b56 = 0;
        switch (b) {
            case 0:
                b bVar = new b(b56, b44, fVar);
                bVar.CG = th;
                bVar.invokeSuspend(b2Var);
                return b2Var;
            case 1:
                b bVar2 = new b((byte) 1, b44, fVar);
                bVar2.CG = th;
                bVar2.invokeSuspend(b2Var);
                throw null;
            case 2:
                b bVar3 = new b((byte) 2, b44, fVar);
                bVar3.CG = th;
                bVar3.invokeSuspend(b2Var);
                return b2Var;
            case 3:
                b bVar4 = new b(b44, b44, fVar);
                bVar4.CG = th;
                bVar4.invokeSuspend(b2Var);
                return b2Var;
            default:
                b bVar5 = new b((byte) 4, b44, fVar);
                bVar5.CG = th;
                bVar5.invokeSuspend(b2Var);
                return b2Var;
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.CF;
        b2 b2Var = b2.B;
        switch (b) {
            case 0:
                Throwable th = this.CG;
                j.F(obj);
                if (!(th instanceof Exception)) {
                    throw th;
                }
                f07.l.BW((Exception) th);
                return b2Var;
            case 1:
                Throwable th2 = this.CG;
                j.F(obj);
                if (th2 instanceof CancellationException) {
                    throw th2;
                }
                boolean z = th2 instanceof SseStreamException;
                z zVar = z.CG;
                qz qzVar = null;
                if (z) {
                    d dVar = ((SseStreamException) th2).CF;
                    if (dVar == null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (dVar instanceof d27.b) {
                        d27.b bVar = (d27.b) dVar;
                        String strP = e8.l.P(bVar.CF / 100, "http_", "xx");
                        String strC = c4.C(dVar);
                        z zVarM = j69.l.M(bVar.CG);
                        if (zVarM != null) {
                            zVar = zVarM;
                        }
                        qzVar = new qz(strP, strC, zVar);
                    } else {
                        c cVar = (c) dVar;
                        if (!q.J(cVar.B)) {
                            qzVar = new qz(m.D(cVar.B), c4.C(dVar), zVar);
                        }
                    }
                } else if (!q.J(th2)) {
                    qzVar = new qz(m.D(th2), m.D(th2), zVar);
                }
                if (qzVar == null) {
                    throw th2;
                }
                dp.C8(v.T("sessions_watch", "failed", qzVar.JX), qzVar.K0, "sessions/watch failed: ".concat(qzVar.JZ), null, false, null, null, 248);
                throw th2;
            case 2:
                Throwable th3 = this.CG;
                j.F(obj);
                f5.C5(th3, "AttachmentHost.failures threw", 0, null, null, 124);
                return b2Var;
            case 3:
                Throwable th4 = this.CG;
                j.F(obj);
                f5.C5(th4, "ToolHost.prompt.changes threw", 0, null, null, 124);
                return b2Var;
            default:
                Throwable th5 = this.CG;
                j.F(obj);
                f5.C5(th5, "A flow that a reading collects from the app threw", 0, null, null, 124);
                return b2Var;
        }
    }
}
