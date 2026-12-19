package f92;

import f88.hp;
import f88.jl;
import f88.jm;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class cs extends g51.f implements p69.j {
    public p70.b2 CH;
    public p70.b2 CJ;
    public boolean CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ ct CM;
    public final /* synthetic */ boolean CN;
    public final /* synthetic */ jl CP;
    public final /* synthetic */ hp JX;
    public final /* synthetic */ h5 JZ;
    public final /* synthetic */ boolean K0;
    public final /* synthetic */ String K1;
    public final /* synthetic */ jm K2;
    public final /* synthetic */ boolean K3;
    public final /* synthetic */ k K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs(boolean z, ct ctVar, boolean z8, jl jlVar, hp hpVar, h5 h5Var, boolean z10, String str, jm jmVar, boolean z11, k kVar) {
        super(2, null);
        this.CL = z;
        this.CM = ctVar;
        this.CN = z8;
        this.CP = jlVar;
        this.JX = hpVar;
        this.JZ = h5Var;
        this.K0 = z10;
        this.K1 = str;
        this.K2 = jmVar;
        this.K3 = z11;
        this.K4 = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
    
        if (r3 == r2) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object K(java.lang.String r6, f92.ct r7, f92.h5 r8, f88.jm r9, boolean r10, boolean r11, p70.b2 r12, p70.b2 r13, f92.k r14, d38.gw r15) {
        /*
            java.lang.Object r3 = r15.CJ
            p51.j.F(r3)
            byte r0 = r15.CK
            r1 = 1
            if (r0 == 0) goto L20
            boolean r11 = r15.CG
            java.lang.Object r14 = r15.CN
            f92.k r14 = (f92.k) r14
            if (r0 == r1) goto L1f
            java.lang.Object r13 = r15.CH
            p70.b2 r13 = (p70.b2) r13
            java.lang.Object r12 = r15.CM
            p70.b2 r12 = (p70.b2) r12
            java.lang.Object r7 = r15.CL
            f92.ct r7 = (f92.ct) r7
            goto L8a
        L1f:
            return r3
        L20:
            p59.b r2 = p59.b.CF
            if (r6 == 0) goto L45
            long r4 = r8.B
            r0 = 0
            r15.CL = r0
            r15.CM = r0
            r15.CH = r0
            r15.CN = r0
            r15.CG = r11
            r15.CK = r1
            r7.getClass()
            d67.z r8 = new d67.z
            r0 = 2
            r8.<init>(r7, r15, r0)
            r3 = r7
            r7 = r9
            java.lang.Object r6 = r3.B1(r4, r6, r7, r8)
            if (r6 == r2) goto L89
            return r6
        L45:
            if (r10 == 0) goto L60
            java.lang.Object r0 = r7.CF
            f92.cj r0 = (f92.cj) r0
            f92.f3 r0 = r0.B8
            f92.f9 r0 = r0.CK
            f78.b2 r1 = r7.CH
            d37.bd r4 = new d37.bd
            r3 = 5
            r4.<init>(r13, r3)
            r0.getClass()
            f92.f8 r3 = new f92.f8
            r3.<init>(r0, r4, r1)
            goto L62
        L60:
            f78.b2 r3 = r7.CH
        L62:
            if (r11 != 0) goto L6e
            int r0 = r8.G
            r1 = 4
            if (r0 == r1) goto L6e
            boolean r8 = r8.C
            r4 = 0
            if (r8 != 0) goto L6f
        L6e:
            r4 = 1
        L6f:
            r15.CL = r7
            r15.CM = r12
            r15.CH = r13
            r15.CN = r14
            r15.CG = r11
            r0 = 2
            r15.CK = r0
            d38.gr r0 = new d38.gr
            r1 = 12
            r0.<init>(r15, r1)
            java.lang.Enum r3 = f04.fs.X(r3, r9, r4, r0)
            if (r3 != r2) goto L8a
        L89:
            return r2
        L8a:
            f78.bm r3 = (f78.bm) r3
            f78.bm r4 = f78.bm.CG
            if (r11 == 0) goto L9f
            java.lang.Object r0 = r7.CF
            f92.cj r0 = (f92.cj) r0
            f91.bv r1 = new f91.bv
            r2 = 14
            r1.<init>(r7, r3, r2)
            r0.L(r1)
            goto La9
        L9f:
            boolean r0 = r13.CF
            r1 = 0
            if (r0 == 0) goto La7
            if (r3 == r4) goto La7
            r1 = 1
        La7:
            r12.CF = r1
        La9:
            if (r3 != r4) goto Lb9
            java.lang.Object r0 = r7.CF
            f92.cj r0 = (f92.cj) r0
            f67.v r1 = new f67.v
            r2 = 21
            r1.<init>(r14, r2)
            r0.L(r1)
        Lb9:
            f78.bm r0 = f78.bm.CF
            r1 = 0
            if (r3 != r0) goto Lbf
            r1 = 1
        Lbf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.cs.K(java.lang.String, f92.ct, f92.h5, f88.jm, boolean, boolean, p70.b2, p70.b2, f92.k, d38.gw):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[PHI: r13 r14
      0x0094: PHI (r13v1 p70.b2) = (r13v0 p70.b2), (r13v3 p70.b2) binds: [B:11:0x003e, B:25:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r14v1 p70.b2) = (r14v0 p70.b2), (r14v3 p70.b2) binds: [B:11:0x003e, B:25:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x009b A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:5:0x0020, B:24:0x0084, B:32:0x009b, B:33:0x00b5, B:35:0x00e6, B:37:0x00ea, B:39:0x00fe, B:41:0x0102, B:43:0x0106, B:45:0x0120, B:48:0x0126, B:51:0x013d, B:54:0x0143, B:60:0x014d, B:62:0x015c, B:63:0x0167, B:65:0x0176, B:66:0x0180, B:10:0x002a, B:20:0x0053), top: B:73:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x013d A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:5:0x0020, B:24:0x0084, B:32:0x009b, B:33:0x00b5, B:35:0x00e6, B:37:0x00ea, B:39:0x00fe, B:41:0x0102, B:43:0x0106, B:45:0x0120, B:48:0x0126, B:51:0x013d, B:54:0x0143, B:60:0x014d, B:62:0x015c, B:63:0x0167, B:65:0x0176, B:66:0x0180, B:10:0x002a, B:20:0x0053), top: B:73:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x014c  */
    /* JADX WARN: Code duplicated, block: B:62:0x015c A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:5:0x0020, B:24:0x0084, B:32:0x009b, B:33:0x00b5, B:35:0x00e6, B:37:0x00ea, B:39:0x00fe, B:41:0x0102, B:43:0x0106, B:45:0x0120, B:48:0x0126, B:51:0x013d, B:54:0x0143, B:60:0x014d, B:62:0x015c, B:63:0x0167, B:65:0x0176, B:66:0x0180, B:10:0x002a, B:20:0x0053), top: B:73:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0176 A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:5:0x0020, B:24:0x0084, B:32:0x009b, B:33:0x00b5, B:35:0x00e6, B:37:0x00ea, B:39:0x00fe, B:41:0x0102, B:43:0x0106, B:45:0x0120, B:48:0x0126, B:51:0x013d, B:54:0x0143, B:60:0x014d, B:62:0x015c, B:63:0x0167, B:65:0x0176, B:66:0x0180, B:10:0x002a, B:20:0x0053), top: B:73:0x001a }] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        p70.b2 b2Var;
        p70.b2 b2Var2;
        boolean z;
        int i;
        byte[] bArrCopyOf;
        int i24;
        int i39;
        String str = this.K1;
        boolean z8 = this.K0;
        hp hpVar = this.JX;
        boolean z10 = this.CN;
        boolean z11 = this.CL;
        h5 h5Var = this.JZ;
        ct ctVar = this.CM;
        p59.b bVar = p59.b.CF;
        try {
            if (!this.CK) {
                p51.j.F(obj);
                b2Var = new p70.b2();
                p70.b2 b2Var3 = new p70.b2();
                b2Var3.CF = true;
                b2Var2 = new p70.b2();
                if (z11) {
                    try {
                        ct ctVar2 = this.CM;
                        boolean z12 = this.CN;
                        String str2 = z12 ? "step-up for a refused page read" : "a step-up";
                        d40.g gVar = new d40.g(this.K1, ctVar2, this.JZ, this.K2, z12, this.K3, b2Var2, b2Var3, this.K4, b2Var);
                        this.CH = b2Var;
                        this.CJ = b2Var2;
                        this.CK = true;
                        ctVar2.getClass();
                        obj = ct.Z(str2, gVar, new e82.b(ctVar2, this, (byte) 4));
                        if (obj == bVar) {
                            return bVar;
                        }
                    } catch (Throwable th) {
                        th = th;
                        ((cj) ctVar.CF).L(new c9(str, ctVar, h5Var, (byte) 2));
                        throw th;
                    }
                } else {
                    z = false;
                }
                if (z10) {
                    ((cj) ctVar.CF).L(new f53.cz(0, ((cj) ctVar.CF).B8.CK, null, "", "9f471f7cad3d", 0, (byte) 21));
                }
                f60.b1.D("hub step-up ended", g04.b.BF("call", this.CP), g04.b.BF("step_up", hpVar), new g59.b2("asked", Boolean.valueOf(z11)), new g59.b2("passed", Boolean.valueOf(z)));
                if (z && h5Var.C) {
                    i17.h hVar = ((cj) ctVar.CF).H.T;
                    hVar.C = (Long) hVar.B.invoke();
                }
                if (z && h5Var.F && hpVar == hp.CF) {
                    ((cj) ctVar.CF).L(new f53.cz(0, ((cj) ctVar.CF).B8, null, "", "e1218a3372e4", 0, (byte) 22));
                }
                if (!z && h5Var.C && !z8) {
                    ((cj) ctVar.CF).L(new f53.cz(0, this.CM, null, "", "25860a8eea89", 0, (byte) 23));
                }
                i = 2;
                if (!z) {
                    if (!b2Var.CF || (z10 && !b2Var2.CF)) {
                        i = 3;
                    } else {
                        i = 4;
                        if (!z8) {
                            i = 1;
                        }
                    }
                }
                cj cjVar = (cj) ctVar.CF;
                long j = h5Var.B;
                bArrCopyOf = new byte[128];
                i24 = 0 + 1;
                if (i24 > bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, Math.max(i24, bArrCopyOf.length * 2));
                }
                int i100 = 0 + 1;
                bArrCopyOf[0] = (byte) 2;
                int iX = d2.fn.X(i);
                i39 = i100 + 1;
                if (i39 > bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, Math.max(i39, bArrCopyOf.length * 2));
                }
                bArrCopyOf[i100] = (byte) iX;
                s sVar = new s(j, 40, Arrays.copyOf(bArrCopyOf, i100 + 1));
                cjVar.getClass();
                cjVar.L(new f91.bv(cjVar, sVar, (byte) 13));
                ((cj) ctVar.CF).L(new c9(str, ctVar, h5Var, (byte) 2));
                return p51.b2.B;
            }
            b2Var2 = this.CJ;
            b2Var = this.CH;
            p51.j.F(obj);
            z = true;
            if (!p70.q.H(obj, Boolean.TRUE)) {
                z = false;
            }
            if (z10) {
                ((cj) ctVar.CF).L(new f53.cz(0, ((cj) ctVar.CF).B8.CK, null, "", "9f471f7cad3d", 0, (byte) 21));
            }
            f60.b1.D("hub step-up ended", g04.b.BF("call", this.CP), g04.b.BF("step_up", hpVar), new g59.b2("asked", Boolean.valueOf(z11)), new g59.b2("passed", Boolean.valueOf(z)));
            if (z) {
                i17.h hVar2 = ((cj) ctVar.CF).H.T;
                hVar2.C = (Long) hVar2.B.invoke();
            }
            if (z) {
                ((cj) ctVar.CF).L(new f53.cz(0, ((cj) ctVar.CF).B8, null, "", "e1218a3372e4", 0, (byte) 22));
            }
            if (!z) {
                ((cj) ctVar.CF).L(new f53.cz(0, this.CM, null, "", "25860a8eea89", 0, (byte) 23));
            }
            i = 2;
            if (!z) {
                if (b2Var.CF) {
                    i = 3;
                } else {
                    i = 3;
                }
            }
            cj cjVar2 = (cj) ctVar.CF;
            long j30 = h5Var.B;
            bArrCopyOf = new byte[128];
            i24 = 0 + 1;
            if (i24 > bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, Math.max(i24, bArrCopyOf.length * 2));
            }
            int i101 = 0 + 1;
            bArrCopyOf[0] = (byte) 2;
            int iX2 = d2.fn.X(i);
            i39 = i101 + 1;
            if (i39 > bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, Math.max(i39, bArrCopyOf.length * 2));
            }
            bArrCopyOf[i101] = (byte) iX2;
            s sVar2 = new s(j30, 40, Arrays.copyOf(bArrCopyOf, i101 + 1));
            cjVar2.getClass();
            cjVar2.L(new f91.bv(cjVar2, sVar2, (byte) 13));
            ((cj) ctVar.CF).L(new c9(str, ctVar, h5Var, (byte) 2));
            return p51.b2.B;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
