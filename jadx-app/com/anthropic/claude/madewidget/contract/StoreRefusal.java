package com.anthropic.claude.madewidget.contract;

/* JADX INFO: loaded from: classes5.dex */
public final class StoreRefusal extends Exception {
    public final int CF;

    /* JADX WARN: Illegal instructions before constructor call */
    public StoreRefusal(int i) {
        String str;
        if (i == 1) {
            str = "AccountIsGone";
        } else if (i == 2) {
            str = "WidgetIsGone";
        } else if (i == 3) {
            str = "VersionIsGone";
        } else {
            if (i != 4) {
                throw null;
            }
            str = "TooLarge";
        }
        super(str);
        this.CF = i;
    }
}
