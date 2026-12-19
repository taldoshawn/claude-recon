package b23;

import android.view.Surface;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import b05.d2;
import b05.fs;
import b08.bn;
import b08.bs;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements bh {
    public final b4 B;
    public final b5 C;
    public final bb D;
    public final ArrayDeque F;
    public final j G;
    public Surface H;
    public b05.bb J;
    public long K;
    public bf L;
    public Executor M;
    public b2 N;

    public g(b4 b4Var, b5 b5Var, bn bnVar) {
        this.B = b4Var;
        this.C = b5Var;
        b4Var.N = bnVar;
        j jVar = new j(new d2((Object) b4Var, (byte) 7));
        this.G = jVar;
        io.sentry.internal.debugmeta.d dVar = new io.sentry.internal.debugmeta.d();
        dVar.CG = this;
        this.D = new bb(dVar, b4Var, b5Var, jVar);
        this.F = new ArrayDeque();
        this.J = new b05.bb(new b05.b9());
        this.K = -9223372036854775807L;
        this.L = bf.B;
        this.M = new c((byte) 0);
        this.N = new d();
    }

    @Override // b23.bh
    public final void B() {
    }

    @Override // b23.bh
    public final void B0(boolean z) {
        if (z) {
            b4 b4Var = this.B;
            b4Var.C.C();
            b4Var.H = -9223372036854775807L;
            b4Var.G = Math.min(b4Var.G, 1);
            b4Var.K = -9223372036854775807L;
            b4Var.Q = false;
        }
        this.C.C();
        bb bbVar = this.D;
        bs bsVar = bbVar.F;
        b08.b4 b4Var2 = bbVar.H;
        b4Var2.C = 0;
        b4Var2.D = -1;
        b4Var2.F = 0;
        bbVar.L = -9223372036854775807L;
        bbVar.M = -9223372036854775807L;
        bbVar.N = -9223372036854775807L;
        bs bsVar2 = bbVar.G;
        if (bsVar2.BP() > 0) {
            l58.m.N(bsVar2.BP() > 0);
            while (bsVar2.BP() > 1) {
                bsVar2.BG();
            }
            Object objBG = bsVar2.BG();
            objBG.getClass();
            bbVar.Q = ((Long) objBG).longValue();
        }
        if (bsVar.BP() > 0) {
            l58.m.N(bsVar.BP() > 0);
            while (bsVar.BP() > 1) {
                bsVar.BG();
            }
            Object objBG2 = bsVar.BG();
            objBG2.getClass();
            bsVar.H(0L, (fs) objBG2);
        }
        this.F.clear();
    }

    @Override // b23.bh
    public final void B1(long j, long j30) throws VideoSink$VideoSinkException {
        try {
            this.D.B(j, j30);
        } catch (ExoPlaybackException e) {
            throw new VideoSink$VideoSinkException(e, this.J);
        }
    }

    @Override // b23.bh
    public final void B2(boolean z) {
        this.B.D(z);
    }

    @Override // b23.bh
    public final boolean B3(long j, bg bgVar) {
        this.F.add(bgVar);
        bb bbVar = this.D;
        bbVar.H.B(j);
        bbVar.L = j;
        bbVar.N = -9223372036854775807L;
        this.M.execute(new b06.c((Object) this, (byte) 19));
        return true;
    }

    @Override // b23.bh
    public final boolean C() {
        return true;
    }

    @Override // b23.bh
    public final void D() {
        bb bbVar = this.D;
        long j = bbVar.L;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            bbVar.L = Long.MIN_VALUE;
            bbVar.M = Long.MIN_VALUE;
        }
        bbVar.N = j;
    }

    @Override // b23.bh
    public final void F() {
        throw new UnsupportedOperationException();
    }

    @Override // b23.bh
    public final Surface G() {
        Surface surface = this.H;
        surface.getClass();
        return surface;
    }

    @Override // b23.bh
    public final boolean H() {
        bb bbVar = this.D;
        long j = bbVar.N;
        return j != -9223372036854775807L && bbVar.M == j;
    }

    @Override // b23.bh
    public final void J(b2 b2Var) {
        this.N = b2Var;
    }

    @Override // b23.bh
    public final void K(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // b23.bh
    public final void L(int i, long j, b05.bb bbVar, List list) {
        l58.m.B2(list.isEmpty());
        int i24 = bbVar.B2;
        int i39 = bbVar.B3;
        b05.bb bbVar2 = this.J;
        int i100 = bbVar2.B2;
        bb bbVar3 = this.D;
        if (i24 != i100 || i39 != bbVar2.B3) {
            bs bsVar = bbVar3.F;
            long j30 = bbVar3.L;
            bsVar.H(j30 == -9223372036854775807L ? 0L : j30 + 1, new fs(i24, i39));
        }
        float f = bbVar.B7;
        if (f != this.J.B7) {
            j jVar = this.G;
            jVar.H = f;
            jVar.B.D();
            jVar.C.D();
            jVar.D = false;
            jVar.F = -9223372036854775807L;
            jVar.G = 0;
            jVar.D();
        }
        this.J = bbVar;
        if (j != this.K) {
            if (bbVar3.H.F == 0) {
                bbVar3.C.G(i);
                bbVar3.Q = j;
            } else {
                bs bsVar2 = bbVar3.G;
                long j60 = bbVar3.L;
                bsVar2.H(j60 == -9223372036854775807L ? -4611686018427387904L : j60 + 1, Long.valueOf(j));
            }
            this.K = j;
        }
    }

    @Override // b23.bh
    public final void M(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // b23.bh
    public final boolean N(boolean z) {
        return this.B.C(z);
    }

    @Override // b23.bh
    public final void P() {
        b4 b4Var = this.B;
        if (b4Var.G == 0) {
            b4Var.G = 1;
        }
    }

    @Override // b23.bh
    public final boolean Q(b05.bb bbVar) {
        return true;
    }

    @Override // b23.bh
    public final void R() {
        this.C.C();
        b4 b4Var = this.B;
        b4Var.F = false;
        b4Var.K = -9223372036854775807L;
        b9 b9Var = b4Var.C;
        b9Var.F = false;
        b6 b6Var = b9Var.D;
        if (b6Var != null) {
            b6Var.C();
        }
        b9Var.B();
    }

    @Override // b23.bh
    public final void S(bf bfVar) {
        this.L = bfVar;
        this.M = o56.b2.CF;
    }

    @Override // b23.bh
    public final void T() {
        this.C.C();
        this.B.F();
    }

    @Override // b23.bh
    public final void V(Surface surface, b08.bf bfVar) {
        this.H = surface;
        this.B.H(surface);
    }

    @Override // b23.bh
    public final void W(float f) {
        this.B.J(f);
    }

    @Override // b23.bh
    public final void X(int i) {
        b9 b9Var = this.B.C;
        if (b9Var.L == i) {
            return;
        }
        b9Var.L = i;
        b9Var.D(true);
    }

    @Override // b23.bh
    public final void Z() {
        this.H = null;
        this.B.H(null);
    }
}
