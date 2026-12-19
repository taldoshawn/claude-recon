package j10;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class hv extends g51.c {
    public static final String a = "com.anthropic.claude.sessions.api.SendRetryConfig\nmax_attempts\ninitial_delay_ms\ndelay_multiplier\nmax_delay_ms\nretry_on_io_exception\nretry_on_http_codes\nretry_on_busy_container\nwait_for_network_ms\nsend_deadline_ms\nczIk0Jk1Dk2JzZl[ItZzJzJ";
    public final int B;
    public final long C;
    public final double D;
    public final long F;
    public final boolean G;
    public final List H;
    public final boolean J;
    public final long K;
    public final long L;

    public hv(int i, long j, double d, long j30, boolean z, List list, boolean z8, long j60, long j68) {
        this.B = i;
        this.C = j;
        this.D = d;
        this.F = j30;
        this.G = z;
        this.H = list;
        this.J = z8;
        this.K = j60;
        this.L = j68;
    }

    public static Object a(int i, Object obj) {
        if (i == 0) {
            return 500L;
        }
        if (i != 1) {
            return 10000L;
        }
        return Double.valueOf(2.0d);
    }
}
