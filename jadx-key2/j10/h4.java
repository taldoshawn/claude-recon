package j10;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h4 {
    public static final Set B = p52.t.D9(new String[]{"channel_archived", "channel_disabled", "channel_disabled_by_plan"});

    public static final boolean B(d27.d dVar) {
        com.anthropic.claude.api.errors.b bVar;
        Set set = B;
        d27.b bVar2 = dVar instanceof d27.b ? (d27.b) dVar : null;
        String strR = null;
        if (bVar2 != null && (bVar = bVar2.CG) != null) {
            strR = bVar.R();
        }
        return p52.b2.BQ(set, strR);
    }

    public static final boolean C(d27.d dVar) {
        com.anthropic.claude.api.errors.b bVar;
        d27.b bVar2 = dVar instanceof d27.b ? (d27.b) dVar : null;
        String strR = null;
        if (bVar2 != null && (bVar = bVar2.CG) != null) {
            strR = bVar.R();
        }
        return p70.q.H(strR, "project_not_private");
    }
}
