package com.anthropic.voice.internal.parts;

import l19.px;
import p51.b2;
import p51.j;
import p58.f;
import p92.b0;
import p92.z;
import p93.q;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements q {
    public final /* synthetic */ b0 CF;

    public b(b0 b0Var) {
        this.CF = b0Var;
    }

    public final Object B(Object obj, px pxVar) {
        Object obj2 = pxVar.CG;
        try {
            if (pxVar.CH) {
                j.F(obj2);
            } else {
                j.F(obj2);
                b0 b0Var = this.CF;
                pxVar.CH = true;
                Object objN = ((z) b0Var).CK.N(obj, pxVar);
                p59.b bVar = p59.b.CF;
                if (objN == bVar) {
                    return bVar;
                }
            }
            return b2.B;
        } catch (Throwable unused) {
            throw CollectorGone.CF;
        }
    }

    @Override // p93.q
    public final Object emit(Object obj, f fVar) {
        return B(obj, new px(this, fVar, (byte) 18));
    }
}
