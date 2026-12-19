package com.anthropic.claude.bardhub;

import d85.q;
import d85.x;

/* JADX INFO: loaded from: classes3.dex */
public final class DeviceSigningGaveUp extends IllegalStateException implements x {
    public final q CF;

    public DeviceSigningGaveUp(q qVar) {
        super("action given up: ".concat(qVar.getDescription()));
        this.CF = qVar;
    }
}
