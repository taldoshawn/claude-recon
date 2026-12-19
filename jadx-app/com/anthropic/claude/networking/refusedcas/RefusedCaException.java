package com.anthropic.claude.networking.refusedcas;

import d54.ss;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes6.dex */
final class RefusedCaException extends SSLPeerUnverifiedException {
    public RefusedCaException(String str) {
        super(ss.N("Gave up the connection: the server's certificate chain includes a certificate of, or issued by, ", str, ", a certificate authority that this app refuses"));
    }
}
