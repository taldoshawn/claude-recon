package com.anthropic.voice.internal.readaloud;

import java.net.SocketException;
import l35.bw;

/* JADX INFO: loaded from: classes6.dex */
public class ReadAloudPieceFailure extends SocketException {
    public final bw CF;

    public ReadAloudPieceFailure(String str, bw bwVar) {
        super(str);
        this.CF = bwVar;
    }
}
