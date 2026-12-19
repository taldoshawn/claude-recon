package k67;

import j84.bs2;

/* JADX INFO: loaded from: classes6.dex */
public final class cg {
    public final fb B;
    public final e6.b8 C;
    public final d5.dl D;
    public final h9.cj F = h9.j.BH(bl.CH);
    public final h9.cj G;

    public cg(fb fbVar) {
        this.B = fbVar;
        this.C = new e6.b8((e6.z) null, cd.C(fbVar), cd.B(fbVar));
        this.D = new d5.dl(fbVar.V8());
        this.G = h9.j.BH(fbVar);
    }

    public final fb B() {
        e6.b8 b8Var = this.C;
        c48.d dVar = b8Var.G;
        Integer numValueOf = Integer.valueOf(((h9.cf) dVar.C).N());
        Integer numValueOf2 = Integer.valueOf(((h9.cf) dVar.D).N());
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        boolean z = false;
        if (!b8Var.P()) {
            z = true;
            if (!b8Var.N()) {
                z = this.B instanceof f8;
            }
        }
        h9.cf cfVar = this.D.B;
        return z ? new f8(iIntValue, iIntValue2, cfVar.N()) : new f9(iIntValue, iIntValue2, cfVar.N());
    }

    public final fb C() {
        fb fbVar = p70.q.H((bm) this.F.getValue(), bj.CH) ? (fb) this.G.getValue() : this.B;
        int iN = this.D.B.N();
        if (fbVar == null) {
            o80.k.X();
            return null;
        }
        if (fbVar instanceof f9) {
            f9 f9Var = (f9) fbVar;
            return new f9(f9Var.B, f9Var.C, iN);
        }
        f8 f8Var = (f8) fbVar;
        return new f8(f8Var.B, f8Var.C, iN);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026b  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:31:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x0140 A[PHI: r3 r4 r7
      0x0140: PHI (r3v5 p70.b7) = (r3v6 p70.b7), (r3v21 p70.b7) binds: [B:43:0x013e, B:14:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r4v3 p70.b7) = (r4v4 p70.b7), (r4v17 p70.b7) binds: [B:43:0x013e, B:14:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r7v3 java.lang.Object) = (r7v13 java.lang.Object), (r7v0 java.lang.Object) binds: [B:43:0x013e, B:14:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0148  */
    /* JADX WARN: Code duplicated, block: B:51:0x016d  */
    /* JADX WARN: Code duplicated, block: B:53:0x017b  */
    /* JADX WARN: Code duplicated, block: B:55:0x018a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0195 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x01bf A[Catch: CancellationException -> 0x01d8, TRY_ENTER, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x01d8, blocks: (B:68:0x01bf, B:11:0x0049), top: B:107:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x020b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0211  */
    /* JADX WARN: Code duplicated, block: B:82:0x0213  */
    /* JADX WARN: Code duplicated, block: B:92:0x0247  */
    /* JADX WARN: Path cross not found for [B:58:0x0195, B:59:0x0197], limit reached: 110 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0169 -> B:42:0x0121). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01b1 -> B:96:0x0252). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0234 -> B:87:0x0237). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0245 -> B:95:0x0250). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:71:0x01d8
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final java.lang.Object D(d98.f7 r15) {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k67.cg.D(d98.f7):java.lang.Object");
    }

    public final Object F(bs2 bs2Var) {
        p51.j.F(bs2Var.CG);
        byte b = bs2Var.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b != 0) {
            if (b == 1) {
            }
        }
        bs2Var.CH = (byte) 1;
        if (D(new d98.f7(this, bs2Var, (byte) 13)) != bVar) {
        }
        this.F.setValue(bj.CH);
        bs2Var.CH = (byte) 2;
        p70.b7 b7Var = new p70.b7();
        b7Var.CF = this.C.Z();
        Object objB = p93.v.Z(h9.j.BX(new cc(this, (byte) 3)), new k51.c7((byte) 8)).B(new j24.cx(b7Var, this, (byte) 29), bs2Var);
        if (objB != bVar) {
            objB = b2Var;
        }
        return objB == bVar ? bVar : b2Var;
    }

    public final Object G(fb fbVar, k58.bf bfVar) {
        Object objB7 = bfVar.CG;
        p51.j.F(objB7);
        if (!bfVar.CH) {
            byte b = 11;
            p93.cg cgVarBX = h9.j.BX(new k59.bg(this, fbVar, b));
            j88.r rVar = new j88.r(b, 2, null);
            bfVar.CH = true;
            objB7 = p93.v.B7(cgVarBX, rVar, bfVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        Boolean bool = (Boolean) ((p51.k) objB7).CF;
        bool.booleanValue();
        return bool;
    }
}
