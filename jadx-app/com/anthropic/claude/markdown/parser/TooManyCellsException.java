package com.anthropic.claude.markdown.parser;

import e8.l;

/* JADX INFO: loaded from: classes5.dex */
public final class TooManyCellsException extends IllegalArgumentException {
    public final boolean CF;

    public TooManyCellsException(int i, boolean z) {
        super(l.P(i, "More than ", " table cells"));
        this.CF = z;
    }
}
