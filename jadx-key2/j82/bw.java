package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class bw extends g51.c {
    public static final bv M = null;
    public static final String a = "com.anthropic.claude.sunnypuddle.link.ConsentRecords.Stored\nserver\nunderWay\nkeptAtEpochMillis\nkeptAtBootMillis\nkeptInBoot\ntheScreensOpened\nruns\nnothingMoreIsSent\ntheAppStopped\nc:VÙ×:Vm9#0:J:Jn?TzZzIzZzZ";
    public final String B;
    public final String C;
    public final long D;
    public final long F;
    public final String G;
    public final boolean H;
    public final int J;
    public final boolean K;
    public final boolean L;

    public bw(String str, String str2, long j, long j30, String str3, boolean z, int i, boolean z8, boolean z10) {
        this.B = str;
        this.C = str2;
        this.D = j;
        this.F = j30;
        this.G = str3;
        this.H = z;
        this.J = i;
        this.K = z8;
        this.L = z10;
    }

    public static bw B38(bw bwVar, int i, boolean z, int i24) {
        String str = bwVar.B;
        String str2 = bwVar.C;
        long j = bwVar.D;
        long j30 = bwVar.F;
        String str3 = bwVar.G;
        boolean z8 = (i24 & 32) != 0 ? bwVar.H : true;
        if ((i24 & 64) != 0) {
            i = bwVar.J;
        }
        boolean z10 = (i24 & 128) != 0 ? bwVar.K : true;
        if ((i24 & 256) != 0) {
            z = bwVar.L;
        }
        return new bw(str, str2, j, j30, str3, z8, i, z10, z);
    }

    public static Object a(int i, Object obj) {
        return bt.B;
    }

    public final long B39() {
        return this.F;
    }

    public final long B40() {
        return this.D;
    }

    public final String B41() {
        return this.G;
    }

    public final boolean B42() {
        return this.K;
    }

    public final int B43() {
        return this.J;
    }

    public final String B44() {
        return this.B;
    }

    public final boolean B45() {
        return this.L;
    }

    public final boolean B46() {
        return this.H;
    }

    public final String B47() {
        return this.C;
    }

    public final String toString() {
        return "ConsentRecords.Stored";
    }
}
