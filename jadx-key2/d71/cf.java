package d71;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class cf extends g51.c implements d0 {
    public static final String a = "layout\nbackground\nextendedEdges\nc@În?Tl[T";
    public final String B;
    public final List C;

    public final d69.cz B38() {
        if (this.C.contains("top-checked")) {
            return d69.cz.CH;
        }
        return this.C.contains("top-probe") ? d69.cz.CG : d69.cz.CF;
    }
}
