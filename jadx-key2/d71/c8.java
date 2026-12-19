package d71;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c8 extends g51.c implements d0 {
    public static final d J = null;
    public static final b5 K = null;
    public static final String a = "header\nuuid\nv\nabout\nnotice\nstatus\nmenu\nc@Î:T:#0n?Mn?Àl[m6l[m7";
    public final String B;
    public final int C;
    public final b D;
    public final q14.n F;
    public final List G;
    public final List H;

    public static final class b extends g51.c {
        public static final String a = "com.anthropic.claude.artifact.frame.ui.ArtifactChromeState.WireEcho.Header.About\nauthor\nwhen\ncn?Mn?M";
        public final c B;
        public final f C;
    }

    public static final class c extends g51.c {
        public static final String a = "com.anthropic.claude.artifact.frame.ui.ArtifactChromeState.WireEcho.Header.Author\nself\nname\nck0Ün?T";
        public final boolean B;
        public final String C;

        public static Object a(int i, Object obj) {
            return Boolean.FALSE;
        }
    }

    public static final class d extends g51.c {
        public static final String a = "com.anthropic.claude.artifact.frame.ui.ArtifactChromeState.WireEcho.Header.Status\nkind\nc:T";
        public final String B;
    }

    public static final class f extends g51.c {
        public static final String a = "com.anthropic.claude.artifact.frame.ui.ArtifactChromeState.WireEcho.Header.When\nkind\nat\nc:T:Æ";
        public final String B;
        public final p80.n C;
    }

    public static Object a(int i, Object obj) {
        return bk.B;
    }

    public final int B38() {
        b bVar;
        c cVar;
        List list;
        c cVar2;
        Object obj = this.F;
        if (obj == null) {
            obj = q14.b1.INSTANCE;
        }
        q14.b4 b4Var = obj instanceof q14.b4 ? (q14.b4) obj : null;
        q14.n nVar = b4Var != null ? (q14.n) b4Var.get("kind") : null;
        if (nVar == null) {
            q14.n nVar2 = this.F;
            if (nVar2 == null || nVar2.equals(q14.b1.INSTANCE)) {
                b bVar2 = this.D;
                if ((bVar2 == null || (cVar2 = bVar2.B) == null || !cVar2.B) && ((list = this.G) == null || !list.isEmpty())) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (p70.q.H(((d) it.next()).B, "storage")) {
                        }
                    }
                }
                return 0;
            }
        } else {
            if (nVar.equals(q14.p.D("unpublished"))) {
                return 2;
            }
            if (nVar.equals(q14.p.D("by_author")) && (bVar = this.D) != null && (cVar = bVar.B) != null && cVar.B) {
                return 0;
            }
        }
        return 1;
    }

    public final boolean B39(String str) {
        List<b5> list = this.H;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (b5 b5Var : list) {
            if (p70.q.H(b5Var.B, str) && !b5Var.C) {
                return true;
            }
        }
        return false;
    }
}
