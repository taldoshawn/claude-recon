package d71;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class cl implements d0 {
    public static final String a = "resident\nuuid\nop\nid\nnews\ncares\ntext\nhidden\npressed\nrecent\nc@Î:T:Te#0n?#0k1Üe#0l[#0n?#0n?[?#2";
    public final String B;
    public final String C;
    public final String D;
    public final String F;
    public final boolean G;
    public final String H;
    public final List J;
    public final String K;
    public final List L;

    public static final class b {
        public static final String a = "com.anthropic.claude.artifact.frame.ui.ArtifactChromeState.WireEcho.PageClaude.Ask\nid\nat\nasked\nsaid\noutcome\nc:T:J:T:T:M";
        public final String B;
        public final long C;
        public final String D;
        public final String F;
        public final d68.jl G;
    }

    public static Object a(int i, Object obj) {
        if (i == 0) {
            return bm.B;
        }
        if (i != 1) {
            return b8.F;
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final d69.cq B() {
        ArrayList arrayList;
        String str = this.C;
        switch (str.hashCode()) {
            case 3198960:
                if (!str.equals("here")) {
                    return null;
                }
                String str2 = this.F;
                if (str2 == null || (str2.length() != 0 && !C(str2))) {
                    str2 = null;
                }
                boolean z = this.G;
                List list = this.L;
                if (list != null) {
                    List listBX = p52.b2.BX(p52.b2.DK(list, 20));
                    arrayList = new ArrayList(p52.b3.B5(listBX, 10));
                    ArrayList arrayList2 = (ArrayList) listBX;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        b bVar = (b) obj;
                        arrayList.add(new d68.jm(bVar.B, bVar.C, p79.x.F8(bVar.D, 4096), p79.x.F8(bVar.F, 4096), bVar.G));
                    }
                    if (arrayList.isEmpty() && !this.L.isEmpty()) {
                        arrayList = null;
                    }
                } else {
                    arrayList = null;
                }
                return new d69.cm(str2, arrayList, z);
            case 3641989:
                if (str.equals("warm")) {
                    return new d69.cp(this.D);
                }
                return null;
            case 108386723:
                if (str.equals("ready")) {
                    return d69.cn.CH;
                }
                return null;
            case 692806304:
                if (!str.equals("handoff")) {
                    return null;
                }
                String str3 = this.D;
                String str4 = this.H;
                List listDJ = p52.b2.DJ(this.J, 1);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listDJ) {
                    if (C((String) obj2)) {
                        arrayList3.add(obj2);
                    }
                }
                return new d69.cl(str3, str4, arrayList3, this.K != null);
            default:
                return null;
        }
    }

    public final boolean C(String str) {
        int i = 0;
        if (str.length() <= 4096) {
            for (int i24 = 0; i24 < str.length(); i24++) {
                if (str.charAt(i24) == '\n') {
                    i++;
                }
            }
            int i39 = 0;
            if (i == 4) {
                for (int i100 = 0; i100 < str.length(); i100++) {
                    if (str.charAt(i100) == '<') {
                        i39++;
                    }
                }
                if (i39 == 3) {
                    if (p79.b5.C5(str, "<artifact-view-context artifact=\"" + this.B + "\">\n", false) && p79.b5.BW(str, "\n<artifact-content-authored-by-others/>\n</artifact-view-context>", false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
