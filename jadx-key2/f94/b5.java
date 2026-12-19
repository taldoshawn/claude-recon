package f94;

import com.anthropic.claude.madewidget.ui.WidgetShareActivity;
import d37.k5;
import d38.gn;
import d54.ss;
import h82.dl;
import h88.cr;
import h88.d3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import k32.cz;

/* JADX INFO: loaded from: classes5.dex */
public final class b5 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public Object CJ;
    public byte CK;
    public Object CL;
    public final /* synthetic */ Object CM;
    public Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = obj;
        this.CN = obj2;
        this.CL = obj3;
        this.CM = obj4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r2.P0(new j25.cj(r2, r4, 17)) == r3) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B0(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r2 = r4.CN
            j38.n r2 = (j38.n) r2
            p51.j.F(r5)
            byte r0 = r4.CK
            p59.b r3 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L11
            if (r0 == r1) goto L1d
            goto L36
        L11:
            java.lang.Object r0 = r4.CJ
            p69.g r0 = (p69.g) r0
            r4.CK = r1
            java.lang.Object r5 = r0.invoke(r4)
            if (r5 == r3) goto L35
        L1d:
            d27.g r5 = (d27.g) r5
            if (r5 == 0) goto L52
            boolean r0 = r5 instanceof d27.f
            if (r0 == 0) goto L3b
            r0 = 2
            r4.CK = r0
            j25.cj r0 = new j25.cj
            r1 = 17
            r0.<init>(r2, r4, r1)
            java.lang.Object r0 = r2.P0(r0)
            if (r0 != r3) goto L36
        L35:
            return r3
        L36:
            java.lang.Object r3 = r4.CL
            j38.h r3 = (j38.h) r3
            goto L41
        L3b:
            d27.d r5 = (d27.d) r5
            j38.j r3 = r2.NZ(r5)
        L41:
            h9.cj r0 = r2.K0
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            java.lang.Object r0 = r4.CM
            p69.g r0 = (p69.g) r0
            r0.invoke(r3)
            p51.b2 r0 = p51.b2.B
            return r0
        L52:
            o80.k.X()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.B0(java.lang.Object):java.lang.Object");
    }

    private final Object B1(Object obj) {
        j73.bg bgVar;
        String str;
        p51.j.F(obj);
        byte b = this.CK;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b != 0) {
            if (b == 1) {
                str = (String) this.CJ;
                bgVar = (j73.bg) this.CN;
            }
        }
        j73.bf bfVar = (j73.bf) this.CL;
        bgVar = bfVar.B;
        str = (String) this.CM;
        g67.v vVar = bfVar.C;
        this.CN = bgVar;
        this.CJ = str;
        this.CK = (byte) 1;
        obj = vVar.N(str, this);
        if (obj != bVar) {
        }
        this.CN = null;
        this.CJ = null;
        this.CK = (byte) 2;
        i93.c4.BX(bgVar, str, (d27.g) obj);
        return b2Var == bVar ? bVar : b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if (k61.ch.B(r4, false, r8) != r9) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        if (h9.j.B7(r1).BT(r0, r8) == r9) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r0 != 2) goto L18;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003f -> B:13:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B2(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r3 = r8.CN
            m4.dt r3 = (m4.dt) r3
            java.lang.Object r4 = r8.CJ
            k61.cc r4 = (k61.cc) r4
            p51.j.F(r9)
            byte r0 = r8.CK
            p59.b r9 = p59.b.CF
            r2 = 1
            r5 = 2
            r6 = 0
            if (r0 == 0) goto L19
            if (r0 == r2) goto L39
            if (r0 == r5) goto L41
            goto L61
        L19:
            boolean r0 = r4.BD()
            if (r0 == 0) goto L47
        L1f:
            d71.m r0 = new d71.m
            r1 = 23
            r0.<init>(r3, r1)
            p93.cg r0 = h9.j.BX(r0)
            j46.z r1 = new j46.z
            r7 = 11
            r1.<init>(r7, r5, r6)
            r8.CK = r2
            java.lang.Object r0 = p93.v.B7(r0, r1, r8)
            if (r0 == r9) goto L60
        L39:
            r8.CK = r5
            java.lang.Object r0 = k61.ch.B(r4, r6, r8)
            if (r0 == r9) goto L60
        L41:
            boolean r0 = r3.C()
            if (r0 == 0) goto L1f
        L47:
            j62.v r0 = new j62.v
            r1 = 22
            r0.<init>(r1)
            r1 = 3
            r8.CK = r1
            p58.k r1 = r8.CG
            r1.getClass()
            h9.bt r1 = h9.j.B7(r1)
            java.lang.Object r0 = r1.BT(r0, r8)
            if (r0 != r9) goto L61
        L60:
            return r9
        L61:
            java.lang.Object r0 = r8.CM
            h9.c6 r0 = (h9.c6) r0
            java.lang.Object r1 = r8.CL
            n4.l r1 = (n4.l) r1
            r0.setValue(r1)
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.B2(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0050, code lost:
    
        if (p90.b9.W(r0, r8) == r5) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B3(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r4 = r8.CL
            j78.m3 r4 = (j78.m3) r4
            java.lang.Object r3 = r8.CN
            h34.gf r3 = (h34.gf) r3
            p51.j.F(r9)
            byte r0 = r8.CK
            p59.b r5 = p59.b.CF
            r2 = 0
            r6 = 2
            r7 = 1
            if (r0 == 0) goto L1b
            if (r0 != r7) goto L53
            java.lang.Object r0 = r8.CJ
            h34.gf r0 = (h34.gf) r0
            goto L38
        L1b:
            java.lang.Object r0 = r8.CM
            j82.fh r0 = (j82.fh) r0
            j78.jh r1 = new j78.jh
            r1.<init>(r4, r0)
            p93.cg r0 = h9.j.BX(r1)
            j78.cd r1 = new j78.cd
            r1.<init>(r7, r6, r2)
            r8.CJ = r3
            r8.CK = r7
            java.lang.Object r9 = p93.v.B7(r0, r1, r8)
            r0 = r3
            if (r9 == r5) goto L52
        L38:
            p51.k r9 = (p51.k) r9
            java.lang.Object r1 = r9.CF
            j78.l6 r1 = (j78.l6) r1
            r0.D = r1
            java.lang.Object r0 = r3.D
            j78.l6 r0 = (j78.l6) r0
            if (r0 == 0) goto L53
            long r0 = j78.m3.VV
            r8.CJ = r2
            r8.CK = r6
            java.lang.Object r0 = p90.b9.W(r0, r8)
            if (r0 != r5) goto L53
        L52:
            return r5
        L53:
            r4.Q9 = r2
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.B3(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        if (r8 == r5) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B4(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r4 = r7.CN
            j81.nx r4 = (j81.nx) r4
            p51.j.F(r8)
            byte r0 = r7.CK
            p59.b r5 = p59.b.CF
            r1 = 1
            r2 = 26
            if (r0 == 0) goto L19
            if (r0 == r1) goto L2a
            java.lang.Object r3 = r7.CJ
            java.util.Map r3 = (java.util.Map) r3
            java.util.Map r3 = (java.util.Map) r3
            goto L45
        L19:
            java.lang.Object r0 = r7.CL
            d09.w7 r0 = (d09.w7) r0
            r7.CK = r1
            d38.d9 r1 = new d38.d9
            r1.<init>(r4, r7, r2)
            java.lang.Object r8 = r4.B(r0, r1)
            if (r8 == r5) goto L44
        L2a:
            r3 = r8
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r6 = r7.CM
            d09.w7 r6 = (d09.w7) r6
            r0 = r3
            java.util.Map r0 = (java.util.Map) r0
            r7.CJ = r0
            r0 = 2
            r7.CK = r0
            d38.d9 r0 = new d38.d9
            r0.<init>(r4, r7, r2)
            java.lang.Object r8 = r4.B(r6, r0)
            if (r8 != r5) goto L45
        L44:
            return r5
        L45:
            java.util.Map r8 = (java.util.Map) r8
            j81.nl r0 = new j81.nl
            r0.<init>(r3, r8)
            j81.nr r1 = new j81.nr
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.B4(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r0.F(r3, r5) == r4) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B5(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r3 = r5.CN
            j82.fj r3 = (j82.fj) r3
            p51.j.F(r6)
            byte r0 = r5.CK
            p59.b r4 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L11
            if (r0 == r2) goto L1f
            goto L40
        L11:
            java.lang.Object r0 = r5.CJ
            p70.b6 r0 = (p70.b6) r0
            long r0 = r0.CF
            r5.CK = r2
            java.lang.Object r0 = p90.b9.W(r0, r5)
            if (r0 == r4) goto L3f
        L1f:
            r2 = 0
            r3.R = r2
            java.lang.Object r0 = r5.CL
            p80.t r0 = (p80.t) r0
            if (r0 == 0) goto L32
            p80.t r1 = r3.N
            boolean r0 = p70.q.H(r1, r0)
            if (r0 == 0) goto L32
            r3.N = r2
        L32:
            java.lang.Object r0 = r5.CM
            j82.fk r0 = (j82.fk) r0
            r1 = 2
            r5.CK = r1
            java.lang.Object r0 = r0.F(r3, r5)
            if (r0 != r4) goto L40
        L3f:
            return r4
        L40:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.B5(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:21:0x007d->B:33:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r12 != r4) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B6(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.CM
            j78.n1 r0 = (j78.n1) r0
            java.lang.String r6 = r0.B
            java.lang.Object r5 = r11.CJ
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r2 = r11.CL
            j83.qd r2 = (j83.qd) r2
            p51.j.F(r12)
            byte r0 = r11.CK
            p51.b2 r7 = p51.b2.B
            p59.b r4 = p59.b.CF
            r1 = 1
            r10 = 2
            if (r0 == 0) goto L25
            if (r0 == r1) goto L35
            if (r0 == r10) goto L20
            return r7
        L20:
            java.lang.Object r3 = r11.CN
            java.util.Iterator r3 = (java.util.Iterator) r3
            goto L7d
        L25:
            r11.CK = r1
            r2.getClass()
            j83.qc r0 = new j83.qc
            r0.<init>(r2, r11, r1)
            java.lang.Object r12 = r2.M(r5, r0)
            if (r12 == r4) goto Lae
        L35:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r0 = r12.booleanValue()
            if (r0 == 0) goto Laf
            java.util.HashSet r0 = r2.Q
            r0.add(r6)
            java.util.List r0 = r2.D()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r8 = r0.iterator()
        L4f:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r9 = r8.next()
            r0 = r9
            j83.q7 r0 = (j83.q7) r0
            boolean r1 = r0.F
            if (r1 == 0) goto L4f
            j83.q6 r0 = r0.B
            java.lang.String r0 = r0.C
            boolean r0 = p70.q.H(r0, r6)
            if (r0 == 0) goto L4f
            r3.add(r9)
            goto L4f
        L6e:
            java.util.List r0 = r2.D()
            java.util.List r0 = p52.b2.CX(r0, r3)
            r2.P(r0)
            java.util.Iterator r3 = r3.iterator()
        L7d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r3.next()
            j83.q7 r0 = (j83.q7) r0
            j81.p1 r1 = r2.B
            j83.q6 r0 = r0.B
            java.lang.String r0 = r0.B
            r11.CN = r3
            r11.CK = r10
            java.lang.Object r0 = r1.J(r0, r11)
            if (r0 != r4) goto L7d
            goto Lae
        L9a:
            r1 = 0
            r11.CN = r1
            r0 = 3
            r11.CK = r0
            r2.getClass()
            j83.qc r0 = new j83.qc
            r0.<init>(r2, r11, r1)
            java.lang.Object r0 = r2.L(r5, r0)
            if (r0 != r4) goto Laf
        Lae:
            return r4
        Laf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.B6(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b4 A[Catch: all -> 0x001f, PHI: r3
      0x00b4: PHI (r3v5 j81.qw) = (r3v4 j81.qw), (r3v7 j81.qw) binds: [B:39:0x008f, B:46:0x00b2] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x001f, blocks: (B:8:0x001a, B:45:0x00ac, B:47:0x00b4, B:13:0x0026, B:27:0x006a, B:29:0x0070, B:31:0x0075, B:37:0x0080, B:38:0x008d, B:40:0x0091, B:42:0x0097, B:43:0x009b, B:53:0x00e0, B:54:0x00e5, B:16:0x002d, B:19:0x003f, B:21:0x0044, B:22:0x0048, B:24:0x004f, B:25:0x0054), top: B:57:0x000b }] */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        if (r14 != r9) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00da, code lost:
    
        if (r7.T(new j08.r(r7, r13, 13)) == r9) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B7(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.B7(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (r0.B(null, r7) == r5) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B8(java.lang.Object r8) {
        /*
            r7 = this;
            p51.j.F(r8)
            byte r0 = r7.CK
            p59.b r5 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto Ld
            if (r0 == r1) goto L2f
            goto L7c
        Ld:
            java.lang.Object r0 = r7.CJ
            j83.dr r0 = (j83.dr) r0
            if (r0 == 0) goto L7c
            boolean r0 = r0.K
            if (r0 != 0) goto L7c
            j84.d2 r0 = new j84.d2
            r2 = 20
            r0.<init>(r2)
            r7.CK = r1
            p58.k r1 = r7.CG
            r1.getClass()
            h9.bt r1 = h9.j.B7(r1)
            java.lang.Object r0 = r1.BT(r0, r7)
            if (r0 == r5) goto L7b
        L2f:
            java.lang.Object r0 = r7.CN
            j84.mz r0 = (j84.mz) r0
            java.lang.Object r1 = r7.CL
            m1.bh[] r1 = (m1.bh[]) r1
            r2 = 0
            r4 = r1[r2]
            m1.bh r3 = r0.F
            if (r3 == 0) goto L7c
            boolean r0 = r3.H()
            if (r0 != 0) goto L45
            r3 = 0
        L45:
            if (r3 == 0) goto L7c
            m1.bh r6 = m1.x.M(r3)
            if (r4 == 0) goto L7c
            boolean r0 = r4.H()
            if (r0 != 0) goto L54
            r4 = 0
        L54:
            if (r4 == 0) goto L7c
            k2.f r0 = r6.BV(r4, r2)
            k2.f r1 = r6.BV(r3, r2)
            float r2 = r0.C
            float r3 = r1.F
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L7c
            float r0 = r0.F
            float r1 = r1.C
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L7c
            java.lang.Object r0 = r7.CM
            f1.d r0 = (f1.d) r0
            r1 = 2
            r7.CK = r1
            java.lang.Object r0 = f1.d.C(r0, r7)
            if (r0 != r5) goto L7c
        L7b:
            return r5
        L7c:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.B8(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050 A[PHI: r9
      0x0050: PHI (r9v2 java.lang.Object) = (r9v1 java.lang.Object), (r9v0 java.lang.Object) binds: [B:12:0x004e, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0058  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        if (p90.b9.V(800, r8) == r3) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object BB(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r4 = r8.CN
            m4.dt r4 = (m4.dt) r4
            p51.j.F(r9)
            byte r0 = r8.CK
            p59.b r3 = p59.b.CF
            r2 = 2
            r5 = 26
            r6 = 1
            if (r0 == 0) goto L16
            if (r0 == r6) goto L2f
            if (r0 == r2) goto L50
            goto L64
        L16:
            d71.m r0 = new d71.m
            r1 = 25
            r0.<init>(r4, r1)
            p93.cg r0 = h9.j.BX(r0)
            j46.z r1 = new j46.z
            r7 = 0
            r1.<init>(r5, r2, r7)
            r8.CK = r6
            java.lang.Object r0 = p93.v.B7(r0, r1, r8)
            if (r0 == r3) goto L63
        L2f:
            java.lang.Object r0 = r8.CL
            h9.c6 r0 = (h9.c6) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r8.CJ
            k61.cc r0 = (k61.cc) r0
            d71.m r1 = new d71.m
            r1.<init>(r4, r5)
            r8.CK = r2
            java.lang.Object r9 = k61.w.P(r0, r1, r8)
            if (r9 == r3) goto L63
        L50:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r0 = r9.booleanValue()
            if (r0 == 0) goto L64
            r0 = 3
            r8.CK = r0
            r0 = 800(0x320, double:3.953E-321)
            java.lang.Object r0 = p90.b9.V(r0, r8)
            if (r0 != r3) goto L64
        L63:
            return r3
        L64:
            java.lang.Object r0 = r8.CM
            h9.c6 r0 = (h9.c6) r0
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.BB(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (p93.v.B7(r5, r0, r9) == r6) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object BC(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r3 = r9.CL
            p90.cx r3 = (p90.cx) r3
            java.lang.Object r4 = r9.CN
            j84.bc9 r4 = (j84.bc9) r4
            java.lang.Object r5 = r9.CJ
            p93.cz r5 = (p93.cz) r5
            p51.j.F(r10)
            byte r0 = r9.CK
            p51.b2 r7 = p51.b2.B
            p59.b r6 = p59.b.CF
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1c
            if (r0 == r1) goto L2b
            goto L52
        L1c:
            i92.h r0 = new i92.h
            r8 = 9
            r0.<init>(r4, r8)
            r9.CK = r1
            java.lang.Object r10 = p93.v.B7(r5, r0, r9)
            if (r10 == r6) goto L51
        L2b:
            j84.bc9 r10 = (j84.bc9) r10
            int r0 = r10.C
            int r1 = r4.C
            if (r0 == r1) goto L55
            boolean r0 = r3.F()
            if (r0 != 0) goto L3a
            return r7
        L3a:
            java.lang.Object r0 = r9.CM
            p69.b r0 = (p69.b) r0
            r0.invoke()
            j78.cd r0 = new j78.cd
            r1 = 2
            r4 = 25
            r0.<init>(r4, r1, r2)
            r9.CK = r1
            java.lang.Object r9 = p93.v.B7(r5, r0, r9)
            if (r9 != r6) goto L52
        L51:
            return r6
        L52:
            r3.J(r2)
        L55:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.BC(java.lang.Object):java.lang.Object");
    }

    public static final LinkedHashSet BD(List list, p69.g gVar) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Boolean) gVar.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            linkedHashSet.add(new cz(((d08.c6) obj2).B));
        }
        return linkedHashSet;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007c A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002f, B:41:0x00e5, B:44:0x00ef, B:46:0x00f5, B:15:0x0037, B:36:0x00c6, B:38:0x00ce, B:16:0x003c, B:34:0x00b1, B:17:0x0040, B:32:0x009e, B:18:0x0044, B:28:0x0074, B:30:0x007c, B:19:0x0048, B:24:0x005b, B:26:0x0063, B:22:0x004f), top: B:53:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009e A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002f, B:41:0x00e5, B:44:0x00ef, B:46:0x00f5, B:15:0x0037, B:36:0x00c6, B:38:0x00ce, B:16:0x003c, B:34:0x00b1, B:17:0x0040, B:32:0x009e, B:18:0x0044, B:28:0x0074, B:30:0x007c, B:19:0x0048, B:24:0x005b, B:26:0x0063, B:22:0x004f), top: B:53:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002f, B:41:0x00e5, B:44:0x00ef, B:46:0x00f5, B:15:0x0037, B:36:0x00c6, B:38:0x00ce, B:16:0x003c, B:34:0x00b1, B:17:0x0040, B:32:0x009e, B:18:0x0044, B:28:0x0074, B:30:0x007c, B:19:0x0048, B:24:0x005b, B:26:0x0063, B:22:0x004f), top: B:53:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c6 A[Catch: all -> 0x0034, PHI: r3 r5
      0x00c6: PHI (r3v4 p70.b2) = (r3v3 p70.b2), (r3v9 p70.b2) binds: [B:35:0x00c4, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r5v9 java.lang.Object) = (r5v8 java.lang.Object), (r5v0 java.lang.Object) binds: [B:35:0x00c4, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002f, B:41:0x00e5, B:44:0x00ef, B:46:0x00f5, B:15:0x0037, B:36:0x00c6, B:38:0x00ce, B:16:0x003c, B:34:0x00b1, B:17:0x0040, B:32:0x009e, B:18:0x0044, B:28:0x0074, B:30:0x007c, B:19:0x0048, B:24:0x005b, B:26:0x0063, B:22:0x004f), top: B:53:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002f, B:41:0x00e5, B:44:0x00ef, B:46:0x00f5, B:15:0x0037, B:36:0x00c6, B:38:0x00ce, B:16:0x003c, B:34:0x00b1, B:17:0x0040, B:32:0x009e, B:18:0x0044, B:28:0x0074, B:30:0x007c, B:19:0x0048, B:24:0x005b, B:26:0x0063, B:22:0x004f), top: B:53:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee A[PHI: r3
      0x00ee: PHI (r3v6 p70.b2) = (r3v4 p70.b2), (r3v7 p70.b2) binds: [B:37:0x00cc, B:42:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002f, B:41:0x00e5, B:44:0x00ef, B:46:0x00f5, B:15:0x0037, B:36:0x00c6, B:38:0x00ce, B:16:0x003c, B:34:0x00b1, B:17:0x0040, B:32:0x009e, B:18:0x0044, B:28:0x0074, B:30:0x007c, B:19:0x0048, B:24:0x005b, B:26:0x0063, B:22:0x004f), top: B:53:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e2, code lost:
    
        if (r5 == r10) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object K(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.K(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x009e A[EDGE_INSN: B:60:0x009e->B:33:0x009e BREAK  A[LOOP:0: B:29:0x0084->B:61:?], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x006d, please report this as an issue */
    private final Object L(Object obj) {
        h88.bv bvVar;
        p51.k kVar;
        List list;
        String str;
        String string;
        Iterator it;
        Object next;
        h82.bz bzVar;
        h82.bz bzVar2;
        dl dlVar;
        d3 d3Var;
        cr crVar;
        WidgetShareActivity widgetShareActivity = (WidgetShareActivity) this.CL;
        p51.j.F(obj);
        byte b = this.CK;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            h88.bq bqVar = (h88.bq) ss.H(h88.bq.class, null);
            this.CK = (byte) 1;
            obj = ((h81.v) bqVar).Z(false, this);
            if (obj != bVar) {
            }
            return bVar;
        }
        if (b != 1) {
            bvVar = (h88.bv) this.CN;
            if (b != 2) {
                return b2Var;
            }
        }
        kVar = (p51.k) obj;
        if (kVar != null) {
            if (((Collection) kVar.CF).isEmpty()) {
                kVar = null;
            }
            if (kVar != null) {
                list = (List) kVar.CF;
                str = (String) kVar.CG;
                CharSequence charSequence = (CharSequence) this.CM;
                string = charSequence != null ? charSequence.toString() : null;
                it = list.iterator();
                do {
                    next = null;
                    if (it.hasNext()) {
                        break;
                    }
                    next = it.next();
                } while (!p70.q.H(((h82.bz) next).C.C.B, str));
                bzVar = (h82.bz) next;
                bzVar2 = (h82.bz) p52.b2.D9(list);
                if (bzVar2 != null || bzVar2.C.C.H.B53()) {
                    bzVar2 = null;
                }
                if (bzVar != null) {
                    bzVar2 = bzVar;
                }
                if (string == null) {
                    if (bzVar != null || (dlVar = bzVar.C) == null || (d3Var = dlVar.C) == null || (crVar = d3Var.H) == null) {
                        string = "";
                    } else {
                        boolean zB53 = crVar.B53();
                        string = null;
                        if (zB53) {
                            string = "";
                        }
                    }
                }
                this.CN = null;
                this.CK = (byte) 3;
                if (h01.bs.CJ(widgetShareActivity, bvVar, list, bzVar2, string, false, null, new gn(this)) != bVar) {
                    return bVar;
                }
                return b2Var;
            }
        }
        widgetShareActivity.finish();
        return b2Var;
        h88.x xVar = obj instanceof h88.x ? (h88.x) obj : null;
        if (xVar == null || (bvVar = xVar.B) == null) {
            widgetShareActivity.finish();
            return b2Var;
        }
        p90.b4 b4VarC = ((g12.j) ss.H(g12.j.class, null)).C();
        k5 k5Var = new k5(widgetShareActivity, bvVar, (String) this.CJ, (byte) 28);
        this.CN = bvVar;
        this.CK = (byte) 2;
        obj = p90.b9.BX(b4VarC, k5Var, this);
        if (obj != bVar) {
            kVar = (p51.k) obj;
            if (kVar != null) {
                if (((Collection) kVar.CF).isEmpty()) {
                    kVar = null;
                }
                if (kVar != null) {
                    list = (List) kVar.CF;
                    str = (String) kVar.CG;
                    CharSequence charSequence2 = (CharSequence) this.CM;
                    if (charSequence2 != null) {
                    }
                    it = list.iterator();
                    do {
                        next = null;
                        if (it.hasNext()) {
                            break;
                            break;
                        }
                        next = it.next();
                    } while (!p70.q.H(((h82.bz) next).C.C.B, str));
                    bzVar = (h82.bz) next;
                    bzVar2 = (h82.bz) p52.b2.D9(list);
                    if (bzVar2 != null) {
                        bzVar2 = null;
                    } else {
                        bzVar2 = null;
                    }
                    if (bzVar != null) {
                        bzVar2 = bzVar;
                    }
                    if (string == null) {
                        if (bzVar != null) {
                            string = "";
                        } else {
                            string = "";
                        }
                    }
                    this.CN = null;
                    this.CK = (byte) 3;
                    if (h01.bs.CJ(widgetShareActivity, bvVar, list, bzVar2, string, false, null, new gn(this)) != bVar) {
                        return b2Var;
                    }
                }
            }
            widgetShareActivity.finish();
            return b2Var;
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0132  */
    /* JADX WARN: Code duplicated, block: B:34:0x0136  */
    /* JADX WARN: Code duplicated, block: B:36:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0140  */
    /* JADX WARN: Code duplicated, block: B:39:0x0151  */
    /* JADX WARN: Code duplicated, block: B:43:0x0165  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x012b, code lost:
    
        if (r0.N(i78.h.CH, r28) == r23) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object M(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.M(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (i97.sq.G(r0, r7) == r6) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r8 == r6) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object N(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r4 = r7.CM
            i97.p3 r4 = (i97.p3) r4
            java.lang.Object r3 = r7.CJ
            i97.xl r3 = (i97.xl) r3
            p51.j.F(r8)
            byte r0 = r7.CK
            r2 = 1
            if (r0 == 0) goto L13
            if (r0 == r2) goto L57
            goto L46
        L13:
            i97.j7 r0 = r3.N
            r1 = 0
            if (r0 == 0) goto L1c
            java.lang.Boolean r1 = r0.F()
        L1c:
            r0 = 0
            if (r1 == 0) goto L20
            r0 = 1
        L20:
            java.lang.Object r5 = r7.CL
            i97.vc r5 = (i97.vc) r5
            p59.b r6 = p59.b.CF
            if (r0 != 0) goto L37
            i97.xf r0 = new i97.xf
            r1 = 0
            r0.<init>(r5, r3, r4, r1)
            r7.CK = r2
            java.lang.Object r7 = i97.sq.G(r0, r7)
            if (r7 != r6) goto L57
            goto L45
        L37:
            i97.xf r0 = new i97.xf
            r0.<init>(r5, r3, r4, r2)
            r1 = 2
            r7.CK = r1
            java.lang.Object r8 = i97.sq.G(r0, r7)
            if (r8 != r6) goto L46
        L45:
            return r6
        L46:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = p70.q.H(r8, r0)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r7.CN
            i97.kl r0 = (i97.kl) r0
            r0.B6 = r2
            r3.C8()
        L57:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.N(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r3.G(r6, new i97.vh(r3, r7, (byte) 4)) == r5) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object P(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r4 = r7.CM
            i99.dn r4 = (i99.dn) r4
            java.lang.Object r3 = r7.CN
            j00.b5 r3 = (j00.b5) r3
            byte r0 = r7.CK
            p59.b r5 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L1b
            if (r0 == r1) goto L17
            p51.j.F(r8)     // Catch: java.lang.RuntimeException -> L15 java.util.concurrent.CancellationException -> L5d
            goto L5a
        L15:
            r0 = move-exception
            goto L43
        L17:
            p51.j.F(r8)
            goto L2c
        L1b:
            p51.j.F(r8)
            java.lang.Object r0 = r7.CJ
            p90.c7 r0 = (p90.c7) r0
            if (r0 == 0) goto L2c
            r7.CK = r1
            java.lang.Object r0 = r0.C6(r7)
            if (r0 == r5) goto L42
        L2c:
            g80.m r6 = new g80.m     // Catch: java.lang.RuntimeException -> L15 java.util.concurrent.CancellationException -> L5d
            r0 = 20
            r6.<init>(r4, r3, r0)     // Catch: java.lang.RuntimeException -> L15 java.util.concurrent.CancellationException -> L5d
            r0 = 2
            r7.CK = r0     // Catch: java.lang.RuntimeException -> L15 java.util.concurrent.CancellationException -> L5d
            i97.vh r0 = new i97.vh     // Catch: java.lang.RuntimeException -> L15 java.util.concurrent.CancellationException -> L5d
            r1 = 4
            r0.<init>(r3, r7, r1)     // Catch: java.lang.RuntimeException -> L15 java.util.concurrent.CancellationException -> L5d
            java.lang.Object r0 = r3.G(r6, r0)     // Catch: java.lang.RuntimeException -> L15 java.util.concurrent.CancellationException -> L5d
            if (r0 != r5) goto L5a
        L42:
            return r5
        L43:
            java.lang.Object r1 = r7.CL
            i99.dr r1 = (i99.dr) r1
            e71.cg r1 = r1.KF
            i99.c2 r2 = new i99.c2
            java.lang.String r0 = i3.b.B4(r0)
            r2.<init>(r0)
            r1.invoke(r2)
            j00.r r0 = j00.r.CH
            r4.CD(r3, r0)
        L5a:
            p51.b2 r0 = p51.b2.B
            return r0
        L5d:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.P(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b A[PHI: r10
      0x003b: PHI (r10v2 java.lang.Object) = (r10v1 java.lang.Object), (r10v0 java.lang.Object) binds: [B:9:0x0039, B:4:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0066, code lost:
    
        if (r4.B(r8, r9) == r5) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object R(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r3 = r9.CN
            j20.c1 r3 = (j20.c1) r3
            java.lang.Object r4 = r9.CJ
            j20.p r4 = (j20.p) r4
            p51.j.F(r10)
            byte r0 = r9.CK
            p59.b r5 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L3b
            goto L69
        L15:
            h9.c6 r0 = r4.B
            java.lang.Object r0 = r0.getValue()
            if (r0 == r3) goto L69
            java.lang.Object r0 = r9.CM
            h9.c6 r0 = (h9.c6) r0
            i87.b5 r1 = new i87.b5
            r6 = 24
            r1.<init>(r0, r6)
            p93.cg r0 = h9.j.BX(r1)
            i33.b5 r1 = new i33.b5
            r6 = 17
            r1.<init>(r0, r6)
            r9.CK = r2
            java.lang.Object r10 = p93.v.B6(r1, r9)
            if (r10 == r5) goto L68
        L3b:
            o6.q r10 = (o6.q) r10
            long r6 = r10.B
            h9.c6 r0 = r4.B
            r0.setValue(r3)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r6
            int r0 = (int) r0
            float r3 = (float) r0
            java.lang.Object r4 = r9.CL
            f1.d r4 = (f1.d) r4
            k2.f r8 = new k2.f
            float r0 = -r3
            r1 = 32
            long r6 = r6 >> r1
            int r1 = (int) r6
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 * r2
            r2 = 0
            r8.<init>(r2, r0, r1, r3)
            r0 = 2
            r9.CK = r0
            java.lang.Object r0 = r4.B(r8, r9)
            if (r0 != r5) goto L69
        L68:
            return r5
        L69:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.R(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r3.invoke(r7) == r5) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [p69.g] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object S(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r2 = r7.CL
            j34.n r2 = (j34.n) r2
            h9.cf r4 = r2.K7
            byte r0 = r7.CK
            p59.b r5 = p59.b.CF
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L2e
            if (r0 == r1) goto L1a
            java.lang.Object r2 = r7.CJ
            q00.b r2 = (q00.b) r2
            p51.j.F(r8)     // Catch: java.lang.Throwable -> L18
            goto L54
        L18:
            r0 = move-exception
            goto L62
        L1a:
            java.lang.Object r3 = r7.CN
            g51.f r3 = (g51.f) r3
            p69.g r3 = (p69.g) r3
            java.lang.Object r2 = r7.CJ
            q00.b r2 = (q00.b) r2
            p51.j.F(r8)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            goto L46
        L28:
            r0 = move-exception
            goto L78
        L2a:
            r0 = move-exception
            goto L66
        L2c:
            r0 = move-exception
            goto L77
        L2e:
            p51.j.F(r8)
            q00.d r2 = r2.K8     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            java.lang.Object r3 = r7.CM     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            p69.g r3 = (p69.g) r3     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            r7.CJ = r2     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            r0 = r3
            g51.f r0 = (g51.f) r0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            r7.CN = r0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            r7.CK = r1     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            java.lang.Object r0 = r2.B(r6, r7)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            if (r0 == r5) goto L53
        L46:
            r7.CJ = r2     // Catch: java.lang.Throwable -> L61
            r7.CN = r6     // Catch: java.lang.Throwable -> L61
            r0 = 2
            r7.CK = r0     // Catch: java.lang.Throwable -> L61
            java.lang.Object r7 = r3.invoke(r7)     // Catch: java.lang.Throwable -> L61
            if (r7 != r5) goto L54
        L53:
            return r5
        L54:
            r2.S(r6)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
        L57:
            int r0 = r4.N()
            int r0 = r0 + (-1)
            r4.P(r0)
            goto L74
        L61:
            r0 = move-exception
        L62:
            r2.S(r6)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
            throw r0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L2c
        L66:
            com.anthropic.claude.core.telemetry.SilentException r2 = new com.anthropic.claude.core.telemetry.SilentException     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = "GrowthBook override mutation failed"
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L28
            g59.z r0 = g59.z.CG     // Catch: java.lang.Throwable -> L28
            r1 = 6
            com.anthropic.claude.core.telemetry.SilentException.B(r2, r0, r6, r1)     // Catch: java.lang.Throwable -> L28
            goto L57
        L74:
            p51.b2 r0 = p51.b2.B
            return r0
        L77:
            throw r0     // Catch: java.lang.Throwable -> L28
        L78:
            int r1 = r4.N()
            int r1 = r1 + (-1)
            r4.P(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.S(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        if (h0.jh.D(r3, r4, null, null, r7, 14) == r2) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object V(java.lang.Object r8) {
        /*
            r7 = this;
            p51.j.F(r8)
            byte r0 = r7.CK
            p59.b r2 = p59.b.CF
            r1 = 1
            r6 = 0
            if (r0 == 0) goto Le
            if (r0 == r1) goto L20
            goto L3b
        Le:
            java.lang.Object r3 = r7.CN
            m4.cg r3 = (m4.cg) r3
            java.lang.Object r4 = r7.CJ
            java.lang.String r4 = (java.lang.String) r4
            r7.CK = r1
            r5 = 1
            r8 = 4
            java.lang.Object r8 = k38.g.D(r3, r4, r5, r6, r7, r8)
            if (r8 == r2) goto L3a
        L20:
            k38.m r8 = (k38.m) r8
            boolean r0 = r8 instanceof k38.k
            if (r0 == 0) goto L3b
            java.lang.Object r3 = r7.CL
            h0.jh r3 = (h0.jh) r3
            java.lang.Object r4 = r7.CM
            java.lang.String r4 = (java.lang.String) r4
            r0 = 2
            r7.CK = r0
            r5 = 0
            r8 = 14
            java.lang.Object r0 = h0.jh.D(r3, r4, r5, r6, r7, r8)
            if (r0 != r2) goto L3b
        L3a:
            return r2
        L3b:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.V(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:389:0x085c A[PHI: r4
      0x085c: PHI (r4v20 p92.q) = (r4v72 p92.q), (r4v73 p92.q), (r4v74 p92.q) binds: [B:388:0x0853, B:394:0x088e, B:386:0x0850] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:391:0x0868 A[PHI: r3 r4
      0x0868: PHI (r3v18 java.lang.Object) = (r3v17 java.lang.Object), (r3v0 java.lang.Object) binds: [B:390:0x0866, B:386:0x0850] A[DONT_GENERATE, DONT_INLINE]
      0x0868: PHI (r4v22 p92.q) = (r4v70 p92.q), (r4v71 p92.q) binds: [B:390:0x0866, B:386:0x0850] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:393:0x0870  */
    /* JADX WARN: Code duplicated, block: B:420:0x0917  */
    /* JADX WARN: Code duplicated, block: B:463:0x09ca  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Object, java.lang.String, p58.f] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:390:0x0866 -> B:391:0x0868). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:404:0x08b3 -> B:405:0x08b5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 2576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.b5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5(Object obj, String str, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CH = b;
        this.CN = obj;
        this.CJ = str;
        this.CL = obj2;
        this.CM = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5(Object obj, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CH = b;
        this.CN = obj;
        this.CL = obj2;
        this.CM = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5(Object obj, Object obj2, String str, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CM = obj2;
        this.CJ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5(Object obj, String str, Object obj2, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CJ = str;
        this.CM = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5(byte b, Object obj, String str) {
        super(2, null);
        this.CH = b;
        this.CM = obj;
        this.CJ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5(Object obj, Object obj2, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CM = obj2;
    }
}
