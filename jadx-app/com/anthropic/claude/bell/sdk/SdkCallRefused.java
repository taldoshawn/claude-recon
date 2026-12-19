package com.anthropic.claude.bell.sdk;

import e8.l;

/* JADX INFO: loaded from: classes4.dex */
public final class SdkCallRefused extends Exception {
    public final boolean CF;

    public SdkCallRefused(String str, boolean z) {
        super(l.W("The Voice SDK refused to make a voice call: ", str));
        this.CF = z;
    }
}
