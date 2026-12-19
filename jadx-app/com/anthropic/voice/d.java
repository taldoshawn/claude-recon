package com.anthropic.voice;

import l09.cd;
import p93.cg;
import p93.p;

/* JADX INFO: loaded from: classes6.dex */
public interface d {
    AutoCloseable B(cd cdVar);

    String C();

    default p D() {
        return new cg(new k38.f(this, (byte) 4));
    }
}
