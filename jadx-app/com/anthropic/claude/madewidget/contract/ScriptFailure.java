package com.anthropic.claude.madewidget.contract;

import d98.fq;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ScriptFailure extends Exception {
    public final String CF;

    public static final class Host extends ScriptFailure {
    }

    public static final class NoEngine extends ScriptFailure {
        public final boolean CG;
        public final boolean CH;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoEngine(String str, boolean z, int i) {
            super(str);
            boolean z8 = (i & 2) == 0;
            z = (i & 4) != 0 ? false : z;
            this.CG = z8;
            this.CH = z;
        }
    }

    public static final class OutOfMemory extends ScriptFailure {
    }

    public static final class Thrown extends ScriptFailure {
        public final String CG;

        public Thrown(String str, String str2) {
            super(str);
            this.CG = str2;
        }
    }

    public static final class TimedOut extends ScriptFailure {
        public TimedOut(long j) {
            super(fq.K(j, "timed out after ", " s"));
        }
    }

    public ScriptFailure(String str) {
        this.CF = str;
    }
}
