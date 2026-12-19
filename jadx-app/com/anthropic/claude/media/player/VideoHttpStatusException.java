package com.anthropic.claude.media.player;

import java.io.IOException;
import z7.d;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoHttpStatusException extends IOException {
    public final int CF;

    public VideoHttpStatusException(int i) {
        super(d.R("video download answered HTTP ", i));
        this.CF = i;
    }
}
