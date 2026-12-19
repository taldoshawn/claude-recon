package f4;

import android.R;

/* JADX INFO: loaded from: classes.dex */
public enum cq {
    CJ(R.attr.actionModeCutDrawable, f7.g.B, "Cut"),
    CK(R.attr.actionModeCopyDrawable, f7.g.C, "Copy"),
    CL(R.attr.actionModePasteDrawable, f7.g.D, "Paste"),
    CM(R.attr.actionModeSelectAllDrawable, f7.g.F, "SelectAll"),
    CN(0, f7.g.G, "Autofill");

    public final Object CF;
    public final int CG;
    public final int CH;

    cq(int i, Object obj, String str) {
        this.CF = obj;
        this.CG = i;
        this.CH = i;
    }

    public final int B() {
        return this.CH;
    }

    public final Object D() {
        return this.CF;
    }

    public final int F() {
        return this.CG;
    }
}
