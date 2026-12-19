package d28;

import java.util.List;
import k32.ck;
import k32.f9;

/* JADX INFO: loaded from: classes4.dex */
public final class b2 extends g51.c {
    public static final String a = "com.anthropic.claude.api.share.CreateChatSnapshotRequest\nvisibility\nemails\naccount_uuids\ngroup_uuids\nupdate_only\ncn?#0n?[#1n?[Ín?[#2zZ";
    public final l B;
    public final List C;
    public final List D;
    public final List F;
    public final boolean G;

    public /* synthetic */ b2(l lVar, List list, List list2, List list3, int i) {
        this((i & 1) != 0 ? null : lVar, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : list3, (i & 16) == 0);
    }

    public static Object a(int i, Object obj) {
        if (i != 0) {
            return i != 1 ? f9.B : ck.B;
        }
        return m.G;
    }

    public b2(l lVar, List list, List list2, List list3, boolean z) {
        this.B = lVar;
        this.C = list;
        this.D = list2;
        this.F = list3;
        this.G = z;
    }
}
