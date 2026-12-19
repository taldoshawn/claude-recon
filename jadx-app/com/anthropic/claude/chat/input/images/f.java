package com.anthropic.claude.chat.input.images;

import c72.bm;
import d51.bb;
import e32.c8;
import e32.jc;
import e38.d7;
import e38.f9;
import e38.fk;
import e39.b3;
import e39.bf;
import e39.bv;
import e39.t;
import e39.v;
import g12.j;
import g25.bd;
import g59.b1;
import g59.z;
import java.util.concurrent.CancellationException;
import p52.b2;
import p69.g;
import p90.b4;
import p90.b9;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final e39.b B;
    public final fk C;
    public final j D;
    public final t F;

    public f(e39.b bVar, fk fkVar, j jVar, t tVar) {
        this.B = bVar;
        this.C = fkVar;
        this.D = jVar;
        this.F = tVar;
    }

    public static boolean C(d7 d7Var, bf bfVar) {
        if (bfVar.BT() > 8000 || bfVar.B4() > 8000) {
            return false;
        }
        Long lB44 = d7Var.B44();
        return (lB44 != null ? lB44.longValue() : Long.MAX_VALUE) <= 10485760;
    }

    public final Object B(d7 d7Var, bf bfVar, b3 b3Var, f9 f9Var, g gVar, bb bbVar) {
        g gVar2 = gVar;
        b3 b3Var2 = b3Var;
        f9 f9Var2 = f9Var;
        Object objBX = bbVar.CG;
        byte b = bbVar.CH;
        p59.b bVar = p59.b.CF;
        try {
            if (b == 0) {
                p51.j.F(objBX);
                b4 b4VarC = this.D.C();
                c8 c8Var = new c8(this, d7Var, (byte) 14);
                bbVar.CJ = d7Var;
                bbVar.CK = bfVar;
                bbVar.CL = b3Var2;
                bbVar.CM = f9Var2;
                bbVar.CN = gVar2;
                bbVar.CH = (byte) 1;
                objBX = b9.BX(b4VarC, c8Var, bbVar);
                if (objBX != bVar) {
                }
            }
            gVar2 = (g) bbVar.CN;
            if (b != 1) {
                p51.j.F(objBX);
                return objBX;
            }
            f9Var2 = (f9) bbVar.CM;
            b3Var2 = (b3) bbVar.CL;
            bfVar = (bf) bbVar.CK;
            d7Var = (d7) bbVar.CJ;
            p51.j.F(objBX);
            boolean zBooleanValue = ((Boolean) objBX).booleanValue();
            if (zBooleanValue && !zBooleanValue && C(d7Var, bfVar)) {
                return null;
            }
            int iF = e39.f.F(bfVar.BT(), bfVar.B4());
            String strC = bd.C(d7Var.B42());
            boolean z = true;
            if (!zBooleanValue && !b2.BQ(v.C, strC)) {
                z = false;
            }
            b3 b3Var3 = z ? null : b3Var2;
            b19.bd bdVarK = b3Var3 != null ? e39.f.K(b3Var3, bfVar, iF) : null;
            gVar2.invoke(bm.CK);
            t tVar = this.F;
            bv bvVar = new bv(gVar2, this, d7Var, bdVarK, iF, strC, z, b3Var2, f9Var2, zBooleanValue, null);
            bbVar.CJ = null;
            bbVar.CK = null;
            bbVar.CL = null;
            bbVar.CM = null;
            bbVar.CN = null;
            bbVar.CH = (byte) 2;
            Object objB = tVar.B(bvVar, new jc(tVar, bbVar, (byte) 13));
            return objB == bVar ? bVar : objB;
        } catch (WebPImageCompressor$StagedWriteFailed e) {
            throw e;
        } catch (Exception e14) {
            b1 b1Var = b1.B;
            b1.L(e14, "Failed to compress image", null, 12);
            return null;
        } catch (OutOfMemoryError e97) {
            b1.M(b1.B, e97, "Out of memory compressing image", z.CG, null, null, 56);
            return null;
        } catch (CancellationException e100) {
            throw e100;
        }
    }
}
