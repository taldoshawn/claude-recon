package com.anthropic.claude.ui.coil;

import android.graphics.ImageDecoder;
import java.io.IOException;
import java.nio.ByteBuffer;
import k40.b0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    public static final b0 B(ByteBuffer byteBuffer) {
        try {
            ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBuffer), new b());
            return null;
        } catch (HeaderRead e) {
            return e.CF;
        } catch (IOException unused) {
            return null;
        }
    }
}
