package com.anthropic.claude.chat.input.images;

import c6.k;
import e39.br;
import e39.bs;
import e39.bt;
import g51.g;
import g59.b1;
import g59.b2;
import g59.z;
import java.io.IOException;
import p69.j;
import p90.b8;
import p90.b9;
import q41.l;
import q41.m;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends g implements j {
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ Integer CK;
    public final /* synthetic */ bs CL;
    public final /* synthetic */ boolean CM;
    public final /* synthetic */ e39.g CN;
    public final /* synthetic */ int CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z, Integer num, bs bsVar, boolean z8, f fVar, e39.g gVar, int i) {
        super(2, null);
        this.CJ = z;
        this.CK = num;
        this.CL = bsVar;
        this.CM = z8;
        this.CN = gVar;
        this.CP = i;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        Boolean boolValueOf;
        b8 b8Var = (b8) this.CH;
        p51.j.F(obj);
        Integer num = this.CK;
        int iIntValue = num != null ? num.intValue() : 80;
        boolean z = this.CJ;
        if (z) {
            iIntValue = 100;
        }
        bt kVar = this.CL;
        if (kVar == null) {
            kVar = new k(new l(), (byte) 12);
        }
        while (true) {
            b9.Z(b8Var);
            boolean z8 = this.CM;
            int i = 4;
            if (!z8) {
                i = 1;
                if (num == null) {
                    i = 2;
                    if (z) {
                        i = 3;
                    }
                }
            }
            try {
                m mVarQ = kVar.Q();
                e39.g gVar = this.CN;
                int i24 = this.CP;
                if (i != 3) {
                    i24 = iIntValue;
                }
                try {
                    boolValueOf = Boolean.valueOf(gVar.B(i, i24, mVarQ));
                    try {
                        mVarQ.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        mVarQ.close();
                    } catch (Throwable th3) {
                        l58.b.C(th, th3);
                    }
                    boolValueOf = null;
                }
                if (th != null) {
                    throw th;
                }
                if (!boolValueOf.booleanValue()) {
                    if (kVar instanceof bs) {
                        throw new WebPImageCompressor$StagedWriteFailed(new IOException("the encoder could not finish writing the staged file"));
                    }
                    b1 b1Var = b1.B;
                    b1.K(z.CG, "Encoder could not finish writing into memory; uploading without this encode", new b2[0], null, null, 56);
                    return null;
                }
                long jC = kVar.C();
                if (jC == 0 && (kVar instanceof bs)) {
                    throw new WebPImageCompressor$StagedWriteFailed(new IOException("the staged file is empty after the pass"));
                }
                int i39 = 7;
                if (jC > 10485760 && jC - 10485760 > 4000000) {
                    i39 = 15;
                }
                int i100 = iIntValue - i39;
                if (!z8 && jC > 10485760) {
                    z = false;
                    if (i100 > 10) {
                        iIntValue = i100;
                    }
                }
                return new br(kVar, iIntValue);
            } catch (IOException e) {
                if (kVar instanceof bs) {
                    throw new WebPImageCompressor$StagedWriteFailed(e);
                }
                throw e;
            }
        }
    }
}
