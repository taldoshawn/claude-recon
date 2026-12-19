package c17;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public final WorkDatabase B;

    public m(WorkDatabase workDatabase) {
        this.B = workDatabase;
    }

    public final void B(b87.b bVar, d0.j jVar) {
        d0.d dVar = (d0.d) jVar.keySet();
        d0.j jVar2 = dVar.CF;
        if (jVar2.isEmpty()) {
            return;
        }
        if (jVar.CH > 999) {
            b4.b.B7(jVar, new l(this, bVar, (byte) 0));
            return;
        }
        StringBuilder sbV = z7.d.V("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        h47.d.BG(jVar2.CH, sbV);
        sbV.append(")");
        b87.d dVarGX = bVar.GX(sbV.toString());
        Iterator it = dVar.iterator();
        int i = 1;
        while (true) {
            d0.r rVar = (d0.r) it;
            if (!rVar.hasNext()) {
                try {
                    break;
                } catch (Throwable th) {
                    dVarGX.close();
                    throw th;
                }
            }
            dVarGX.C2(i, (String) rVar.next());
            i++;
        }
        int iT = b0.c.T(dVarGX, "work_spec_id");
        if (iT == -1) {
            dVarGX.close();
            return;
        }
        while (dVarGX.GS()) {
            List list = (List) jVar.get(dVarGX.FX(iT));
            if (list != null) {
                byte[] blob = dVarGX.getBlob(0);
                c08.h hVar = c08.h.C;
                list.add(q33.k.B0(blob));
            }
        }
        dVarGX.close();
    }

    public final void C(b87.b bVar, d0.j jVar) {
        d0.d dVar = (d0.d) jVar.keySet();
        d0.j jVar2 = dVar.CF;
        if (jVar2.isEmpty()) {
            return;
        }
        if (jVar.CH > 999) {
            b4.b.B7(jVar, new l(this, bVar, (byte) 1));
            return;
        }
        StringBuilder sbV = z7.d.V("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        h47.d.BG(jVar2.CH, sbV);
        sbV.append(")");
        b87.d dVarGX = bVar.GX(sbV.toString());
        Iterator it = dVar.iterator();
        int i = 1;
        while (true) {
            d0.r rVar = (d0.r) it;
            if (!rVar.hasNext()) {
                try {
                    break;
                } catch (Throwable th) {
                    dVarGX.close();
                    throw th;
                }
            }
            dVarGX.C2(i, (String) rVar.next());
            i++;
        }
        int iT = b0.c.T(dVarGX, "work_spec_id");
        if (iT == -1) {
            dVarGX.close();
            return;
        }
        while (dVarGX.GS()) {
            List list = (List) jVar.get(dVarGX.FX(iT));
            if (list != null) {
                list.add(dVarGX.FX(0));
            }
        }
        dVarGX.close();
    }
}
