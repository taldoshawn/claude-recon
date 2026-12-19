package com.anthropic.voice.internal.readaloud;

import l35.bw;

/* JADX INFO: loaded from: classes6.dex */
public final class ReadAloudPieceUnavailable extends ReadAloudPieceFailure {
    public ReadAloudPieceUnavailable(bw bwVar) {
        super("a piece of the read could not be fetched (" + bwVar + ")", bwVar);
    }
}
