package com.anthropic.claude.artifact.frame.state;

import d51.b7;
import d54.b70;
import d54.vc;
import d69.b9;
import d69.bb;
import d69.bc_;
import d69.bg;
import d69.dd;
import d69.dn;
import d69.dp;
import d69.gj;
import d71.j0;
import d71.j1;
import g33.n;
import io.sentry.internal.debugmeta.d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;
import p52.b2;
import p52.s;
import p69.g;
import p90.b4;
import p90.bf;
import p90.cx;
import p92.k;
import p96.f;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public final b70 B;
    public final j0 C;
    public final f D;
    public final b4 F;
    public final vc G;
    public final d H;
    public final j1 J;
    public final n K;
    public final g L;
    public int N;
    public bb R;
    public final LinkedHashMap M = new LinkedHashMap();
    public final q00.d P = new q00.d();
    public final LinkedHashMap Q = new LinkedHashMap();
    public final s S = new s();

    public c(bg bgVar, b70 b70Var, j0 j0Var) {
        this.B = b70Var;
        this.C = j0Var;
        this.D = bgVar.B;
        this.F = bgVar.C;
        this.G = bgVar.D;
        this.H = bgVar.F;
        this.J = bgVar.G;
        this.K = bgVar.H;
        this.L = bgVar.J;
    }

    public final void B() {
        Iterator it = b2.DT(this.M.values()).iterator();
        while (it.hasNext()) {
            ((b9) it.next()).D.CP();
        }
        bb bbVar = this.R;
        if (bbVar != null) {
            F(bbVar, false);
        }
    }

    public final void C(bb bbVar, dd ddVar) {
        AtomicLong atomicLong = bbVar.M;
        k kVar = bbVar.L;
        if (atomicLong.addAndGet(ddVar.K.length()) > 33554432) {
            G(bbVar, "storage could not keep up with the page");
            return;
        }
        if (kVar.G(ddVar.K) instanceof p92.s) {
            G(bbVar, "a chunk arrived after the save was closed");
            return;
        }
        bbVar.K++;
        cx cxVar = bbVar.Q;
        byte b = 0;
        if (cxVar != null) {
            cxVar.J(null);
        }
        int i = bbVar.K;
        int i24 = bbVar.J;
        f fVar = this.D;
        if (i != i24) {
            bbVar.Q = p90.b9.BF(fVar, null, 0, new bc_(this, bbVar, b), 3);
            return;
        }
        bbVar.S = p90.b9.M(fVar, null, 0, new b7(bbVar.R, (byte) 2), 3);
        kVar.M(null);
        this.R = null;
    }

    public final void D(String str, dp dpVar) {
        gj gjVar = new gj(str);
        s sVar = this.S;
        sVar.addLast(gjVar);
        if (sVar.CH > 8) {
            sVar.removeFirst();
        }
        this.B.invoke(new gj(str), dpVar);
    }

    public final void F(bb bbVar, boolean z) {
        boolean z8 = bbVar.T;
        String str = bbVar.C;
        if (z8) {
            return;
        }
        bbVar.T = true;
        this.Q.remove(new gj(str));
        if (this.R == bbVar) {
            this.R = null;
        }
        b9 b9Var = bbVar.B;
        if (b9Var != null) {
            b9Var.B(false);
        }
        cx cxVar = bbVar.Q;
        if (cxVar != null) {
            cxVar.J(null);
        }
        bbVar.L.J(null);
        cx cxVar2 = bbVar.P;
        if (cxVar2 != null) {
            cxVar2.J(null);
        }
        bf bfVar = bbVar.R;
        if (bfVar != null) {
            bfVar.J(null);
        }
        bf bfVar2 = bbVar.S;
        if (bfVar2 != null) {
            bfVar2.J(null);
        }
        if (z) {
            D(str, dn.CH);
        }
    }

    public final void G(bb bbVar, String str) {
        if (bbVar.T) {
            return;
        }
        F(bbVar, true);
        if (bbVar.B == null) {
            this.C.invoke(str);
        }
    }

    public final void H(String str) {
        if (this.S.contains(new gj(str))) {
            return;
        }
        if (this.Q.containsKey(new gj(str))) {
            return;
        }
        D(str, dn.CH);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[Catch: all -> 0x002f, ArtifactFileSaver$SaveRejectedException -> 0x0078, IOException -> 0x007a, CancellationException -> 0x007c, ArtifactFileSaver$NotAllowedException -> 0x00a9, TRY_LEAVE, TryCatch #6 {ArtifactFileSaver$NotAllowedException -> 0x00a9, blocks: (B:7:0x002b, B:22:0x0060, B:24:0x0066, B:32:0x007f, B:18:0x0049, B:20:0x004d), top: B:71:0x000a, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007f A[Catch: all -> 0x002f, ArtifactFileSaver$SaveRejectedException -> 0x0078, IOException -> 0x007a, CancellationException -> 0x007c, ArtifactFileSaver$NotAllowedException -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #6 {ArtifactFileSaver$NotAllowedException -> 0x00a9, blocks: (B:7:0x002b, B:22:0x0060, B:24:0x0066, B:32:0x007f, B:18:0x0049, B:20:0x004d), top: B:71:0x000a, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5 A[Catch: all -> 0x002f, TryCatch #10 {all -> 0x002f, blocks: (B:7:0x002b, B:22:0x0060, B:24:0x0066, B:32:0x007f, B:49:0x00ca, B:54:0x00ed, B:56:0x00f5, B:57:0x00f9, B:63:0x0122, B:64:0x0125, B:44:0x00a9, B:18:0x0049, B:20:0x004d), top: B:71:0x000a, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #10 {all -> 0x002f, blocks: (B:7:0x002b, B:22:0x0060, B:24:0x0066, B:32:0x007f, B:49:0x00ca, B:54:0x00ed, B:56:0x00f5, B:57:0x00f9, B:63:0x0122, B:64:0x0125, B:44:0x00a9, B:18:0x0049, B:20:0x004d), top: B:71:0x000a, inners: #6 }] */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        if (p90.b9.BX(r4, r3, r13) == r6) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c6, code lost:
    
        if (p90.b9.BX(r4, r3, r13) == r6) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e9, code lost:
    
        if (p90.b9.BX(r4, r3, r13) == r6) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011c, code lost:
    
        if (p90.b9.BX(r4, r3, r13) != r6) goto L60;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00b4: INVOKE (r3v1 ?? I:d69.bd), (r2 I:p70.b7), (r9 I:byte) DIRECT call: d69.bd.<init>(p70.b7, byte):void A[MD:(p70.b7, byte):void (m)] (LINE:181), block:B:45:0x00ac */
    /* JADX WARN: Type inference failed for: r2v0, types: [p70.b7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object J(d69.bb r12, d51.bb r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.artifact.frame.state.c.J(d69.bb, d51.bb):java.lang.Object");
    }
}
