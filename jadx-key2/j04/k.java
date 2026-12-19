package j04;

import c70.wq;
import c91.b7;
import c91.b8;
import i22.bh;
import i94.bw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final c84.c B;

    public k(c84.c cVar) {
        this.B = cVar;
    }

    public final Object B(String str, String str2, String str3, i87.j jVar) {
        Object objC = jVar.CG;
        p51.j.F(objC);
        if (!jVar.CH) {
            jVar.CH = true;
            i22.k kVar = ((c84.f) this.B).B;
            i22.m mVar = new i22.m(bh.CF, "organizations/{organization_uuid}/chat_conversations/{chat_conversation_uuid}/task/{task_id}/status");
            mVar.N("organization_uuid", str);
            objC = kVar.C(wq.K(mVar, "chat_conversation_uuid", str2, "task_id", str3), io.sentry.config.b.BK(), jVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iP = d26.g.P(gVar);
        if (iP == -1) {
            o80.k.X();
            return null;
        }
        if (iP == 0) {
            return l.CH;
        }
        d27.f fVar = (d27.f) gVar;
        int iB39 = ((b8) fVar.CG).B39();
        List listB38 = ((b8) fVar.CG).B38();
        ArrayList arrayList = new ArrayList();
        Iterator it = listB38.iterator();
        while (it.hasNext()) {
            b bVarZ = bw.Z((b7) it.next());
            if (bVarZ != null) {
                arrayList.add(bVarZ);
            }
        }
        return new m(arrayList, iB39);
    }
}
