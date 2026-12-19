package com.anthropic.claude.conversation.bardhub.transport;

import d54.r3;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import q20.bg;
import q20.bh;
import q20.bp;
import q20.br;
import q20.bx;
import q24.r;
import q27.j;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements bh {
    public static final b B = new b();

    @Override // q20.bh
    public final bx intercept(bg bgVar) throws SocketException, InterruptedException, HeadersWaitTimeoutException {
        j jVar = (j) bgVar;
        br brVar = jVar.G;
        f78.bh bhVar = (f78.bh) brVar.C(f78.bh.class);
        if (bhVar == null) {
            return jVar.C(brVar);
        }
        int i = bhVar.B;
        r3 r3Var = jVar.F;
        r rVarJ = r3Var != null ? r3Var.J() : null;
        Socket socket = null;
        if (rVarJ != null) {
            if (rVarJ.J != bp.HTTP_1_1) {
                rVarJ = null;
            }
            if (rVarJ != null) {
                socket = rVarJ.G;
            }
        }
        try {
            bx bxVarC = jVar.C(((j) bgVar).G);
            bxVarC.CM.GR().T().L(i, TimeUnit.MILLISECONDS);
            if (socket != null) {
                socket.setSoTimeout(i);
            }
            return bxVarC;
        } catch (SocketTimeoutException e) {
            if (socket == null) {
                Thread.sleep(1200L);
            }
            HeadersWaitTimeoutException headersWaitTimeoutException = new HeadersWaitTimeoutException();
            headersWaitTimeoutException.initCause(e);
            throw headersWaitTimeoutException;
        }
    }
}
