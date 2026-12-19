package d08;

import c70.wq;
import com.anthropic.claude.api.errors.ResponseJsonParseException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class d9 {
    public final i22.k B;
    public final q14.c C;
    public final String D;
    public final i22.bn F;
    public final p80.j G;
    public final boolean H;

    public d9(i22.k kVar, q14.c cVar, String str, i22.bn bnVar, p80.j jVar, boolean z) {
        this.B = kVar;
        this.C = cVar;
        this.D = str;
        this.F = bnVar;
        this.G = jVar;
        this.H = z;
    }

    public final Object B(String str, String str2, String str3, q14.b4 b4Var, q14.b4 b4Var2, p69.g gVar, c63.c cVar) {
        Object objG = cVar.CG;
        p51.j.F(objG);
        if (!cVar.CH) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (b4Var2 != null) {
            }
            q14.b4 b4Var3 = new q14.b4(linkedHashMap);
            i22.m mVar = new i22.m(i22.bh.CG, "v1/toolbox/shttp/mcp/{server_id}");
            mVar.N("server_id", str);
            mVar.H("Accept", "application/json, text/event-stream");
            mVar.H("Cache-Control", "no-cache");
            mVar.H("X-Organization-UUID", this.D);
            mVar.H("X-Mcp-Client-Session-Id", str2);
            mVar.H("X-MCP-Client-Name", "ClaudeAndroid");
            p80.j jVar = this.G;
            if (jVar != null) {
                long j = jVar.CF;
                mVar.G(j);
                mVar.J(j);
            }
            if (this.H) {
                mVar.R = true;
            }
            mVar.K(new d7(b4Var3), j69.l.B5());
            mVar.B1 = true;
            i22.n nVarC = mVar.C();
            b7.j jVar2 = new b7.j(this, gVar, (byte) 5);
            cVar.CH = true;
            objG = this.B.G(nVarC, jVar2, cVar);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        d27.g gVar2 = (d27.g) objG;
        int iR = wq.R(gVar2);
        if (iR == -1) {
            o80.k.X();
            return null;
        }
        if (iR == 0) {
            return (cs) ((d27.f) gVar2).CG;
        }
        if (iR == 1) {
            return new cn(((d27.b) gVar2).CF);
        }
        Throwable th = ((d27.c) gVar2).B;
        if (g59.q.M(th)) {
            return cq.CH;
        }
        if (th instanceof ResponseJsonParseException) {
            Integer numD = d27.n.D((d27.d) gVar2);
            if (numD != null) {
                return new cn(numD.intValue());
            }
        } else if (th.getCause() instanceof StackOverflowError) {
            return cr.CH;
        }
        return cm.CH;
    }

    public final d9 C() {
        return new d9(this.B, this.C, this.D, this.F, this.G, true);
    }

    public final d9 D(long j) {
        return new d9(this.B, this.C, this.D, this.F, new p80.j(j), this.H);
    }
}
