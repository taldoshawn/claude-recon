package p92;

import i13.cb;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {
    public static final v B = new v(-1, null, null, 0);
    public static final int C = p96.c.N("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 12);
    public static final int D = p96.c.N("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", y3.c.INVALID_OWNERSHIP, 12);
    public static final cb F;
    public static final cb G;
    public static final cb H;
    public static final cb J;
    public static final cb K;
    public static final cb L;
    public static final cb M;
    public static final cb N;
    public static final cb P;
    public static final cb Q;
    public static final cb R;
    public static final cb S;
    public static final cb T;
    public static final cb V;
    public static final cb W;
    public static final cb X;

    static {
        byte b = 28;
        F = new cb("BUFFERED", b);
        G = new cb("SHOULD_BUFFER", b);
        H = new cb("S_RESUMING_BY_RCV", b);
        J = new cb("RESUMING_BY_EB", b);
        K = new cb("POISONED", b);
        L = new cb("DONE_RCV", b);
        M = new cb("INTERRUPTED_SEND", b);
        N = new cb("INTERRUPTED_RCV", b);
        P = new cb("CHANNEL_CLOSED", b);
        Q = new cb("SUSPEND", b);
        R = new cb("SUSPEND_NO_WAITER", b);
        S = new cb("FAILED", b);
        T = new cb("NO_RECEIVE_RESULT", b);
        V = new cb("CLOSE_HANDLER_CLOSED", b);
        W = new cb("CLOSE_HANDLER_INVOKED", b);
        X = new cb("NO_CLOSE_CAUSE", b);
    }
}
