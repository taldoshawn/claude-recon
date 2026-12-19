package com.anthropic.claude.ui.coil;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import k40.b0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements ImageDecoder$OnHeaderDecodedListener {
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        throw new HeaderRead(new b0(imageInfo.getSize().getWidth(), imageInfo.getSize().getHeight(), imageInfo.isAnimated()));
    }
}
