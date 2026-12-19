package f84;

import com.anthropic.claude.api.errors.ClaudeApiError$ServerError;
import com.anthropic.claude.api.errors.ResponseJsonParseException;
import com.anthropic.claude.networking.sse.SseStreamException;
import d89.g5;
import d98.nv;
import j10.hj;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b6 {
    public static final Set B = p52.t.D9(new Integer[]{400, 401, 403, 404});
    public static final Set C = p52.t.D9(new Integer[]{404, 410});

    public static Object B(g gVar, String str, nv nvVar, g5 g5Var, String str2, boolean z, boolean z8, f14.c4 c4Var, c7 c7Var, f75.f fVar, f71.k kVar) {
        p70.b7 b7Var;
        p51.j.F(kVar.CH);
        if (kVar.CJ) {
            b7Var = kVar.CG;
        } else {
            p70.b7 b7Var2 = new p70.b7();
            b7Var2.CF = str2;
            b7Var = new p70.b7();
            f47.bp bpVar = new f47.bp(c4Var, c7Var, (byte) 19);
            f75.f fVar2 = new f75.f(c4Var, b7Var, (byte) 8);
            e19.c3 c3Var = new e19.c3(g5Var, b7Var2, gVar, str, z, z8, bpVar);
            f72.bj bjVar = new f72.bj(fVar, b7Var2, (byte) 1);
            kVar.CG = b7Var;
            kVar.CJ = true;
            Object objC = hj.C(nvVar, "channel stream", fVar2, null, null, c3Var, bjVar, kVar, 56);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        return b7Var.CF;
    }

    public static final Integer C(Throwable th) {
        Integer num;
        SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
        d27.d dVar = sseStreamException != null ? sseStreamException.CF : null;
        if (!(dVar instanceof d27.b)) {
            d27.c cVar = dVar instanceof d27.c ? (d27.c) dVar : null;
            Throwable th2 = cVar != null ? cVar.B : null;
            ResponseJsonParseException responseJsonParseException = th2 instanceof ResponseJsonParseException ? (ResponseJsonParseException) th2 : null;
            if (responseJsonParseException != null && (num = responseJsonParseException.CG) != null) {
                if (C.contains(Integer.valueOf(num.intValue()))) {
                    return num;
                }
            }
            return null;
        }
        d27.b bVar = (d27.b) dVar;
        com.anthropic.claude.api.errors.b bVar2 = bVar.CG;
        if (!B.contains(Integer.valueOf(bVar.CF)) || c98.n.H(bVar2) || (bVar2 instanceof ClaudeApiError$ServerError)) {
            dVar = null;
        }
        d27.b bVar3 = (d27.b) dVar;
        if (bVar3 != null) {
            return Integer.valueOf(bVar3.CF);
        }
        return null;
    }
}
