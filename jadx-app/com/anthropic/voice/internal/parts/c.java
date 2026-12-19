package com.anthropic.voice.internal.parts;

import g51.g;
import j77.f5;
import p51.b2;
import p69.j;
import p90.b8;
import p90.b9;
import p92.b0;
import p92.z;
import p93.p;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends g implements j {
    public boolean CJ;
    public final /* synthetic */ p69.b CK;
    public final /* synthetic */ String CL;
    public final /* synthetic */ b0 CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p69.b bVar, String str, b0 b0Var) {
        super(2, null);
        this.CK = bVar;
        this.CL = str;
        this.CM = b0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        b8 b8Var = (b8) this.CH;
        boolean z = this.CJ;
        b0 b0Var = this.CM;
        try {
            if (z) {
                p51.j.F(obj);
                this = this;
            } else {
                p51.j.F(obj);
                p pVar = (p) this.CK.invoke();
                b bVar = new b(b0Var);
                this.CH = b8Var;
                this.CJ = true;
                Object objB = pVar.B(bVar, this);
                p59.b bVar2 = p59.b.CF;
                this = objB;
                if (objB == bVar2) {
                    return bVar2;
                }
            }
        } catch (CollectorGone unused) {
        } catch (Throwable th) {
            b9.Z(b8Var);
            f5.C5(th, this.CL, 0, null, null, 124);
        }
        ((z) b0Var).M(null);
        return b2.B;
    }
}
