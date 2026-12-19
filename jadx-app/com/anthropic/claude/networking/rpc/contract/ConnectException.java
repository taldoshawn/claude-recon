package com.anthropic.claude.networking.rpc.contract;

import i28.b;
import java.util.List;
import java.util.Map;
import p52.b9;
import p52.bb;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectException extends Exception {
    public final b CF;
    public final Throwable CG;
    public final Map CH;
    public final List CJ;
    public final Integer CK;

    public /* synthetic */ ConnectException(b bVar, String str, Throwable th, Map map, List list, Integer num, int i) {
        this(bVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : th, (i & 8) != 0 ? bb.CF : map, (i & 16) != 0 ? b9.CF : list, (i & 32) != 0 ? null : num);
    }

    public final b B() {
        return this.CF;
    }

    public final List C() {
        return this.CJ;
    }

    public final Throwable D() {
        return this.CG;
    }

    public final Integer F() {
        return this.CK;
    }

    public final Map G() {
        return this.CH;
    }

    public ConnectException(b bVar, String str, Throwable th, Map map, List list, Integer num) {
        super(str, th);
        this.CF = bVar;
        this.CG = th;
        this.CH = map;
        this.CJ = list;
        this.CK = num;
    }
}
