package com.anthropic.claude.madewidget.contract;

import h88.cp;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HostError extends Exception {
    public static final /* synthetic */ int CG = 0;
    public final String CF;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Declined extends HostError {
        public final boolean CH;

        public Declined(boolean z) {
            super(z ? "this needs a second tap" : "the person said no, or this tap has had its one question");
            this.CH = z;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class InTrouble extends HostError {
        public final cp CH;

        public InTrouble(cp cpVar, String str) {
            super(str);
            this.CH = cpVar;
        }

        public final cp B() {
            return this.CH;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Refused extends HostError {
        public final String CH;
        public final String CJ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Refused(int i, String str, String str2, String str3) {
            super(str);
            str2 = (i & 2) != 0 ? null : str2;
            str3 = (i & 4) != 0 ? null : str3;
            this.CH = str2;
            this.CJ = str3;
        }
    }

    public static final class Unavailable extends HostError {
        public final String CH;

        public Unavailable(String str, String str2) {
            super(str);
            this.CH = str2;
        }
    }

    public HostError(String str) {
        this.CF = str;
    }
}
