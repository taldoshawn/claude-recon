package com.anthropic.claude.code.sessionpicturesonchatscreen.ui;

import c27.g;
import c27.l;
import f16.gk;
import f38.k;
import f38.m;
import f88.mz;
import g51.f;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p51.b2;
import p52.bs;
import p69.j;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends f implements j {
    public boolean CH;
    public final /* synthetic */ g CJ;
    public final /* synthetic */ k CK;
    public final /* synthetic */ mz CL;
    public final /* synthetic */ l CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, k kVar, mz mzVar, l lVar) {
        super(2, null);
        this.CJ = gVar;
        this.CK = kVar;
        this.CL = mzVar;
        this.CM = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        k kVar = this.CK;
        m mVar = kVar.CL;
        p51.j.F(obj);
        if (!this.CH) {
            Throwable th = this.CJ.C.D;
            boolean z = th instanceof CodeSessionImages$NotRead;
            mz mzVar = this.CL;
            if (z) {
                this.CH = true;
                obj = mVar.B(mzVar, new gk(mVar, this, (byte) 27));
                p59.b bVar = p59.b.CF;
                if (obj == bVar) {
                    return bVar;
                }
                if (((Boolean) obj).booleanValue()) {
                    this.CM.P();
                }
            } else if (th instanceof Exception) {
                AtomicReference atomicReference = mVar.H;
                loop0: while (true) {
                    Object obj2 = atomicReference.get();
                    LinkedHashSet linkedHashSetB9 = bs.B9((Set) obj2, mzVar);
                    do {
                        if (atomicReference.compareAndSet(obj2, linkedHashSetB9)) {
                            break loop0;
                        }
                    } while (atomicReference.get() == obj2);
                }
                kVar.CM.H(mzVar);
            }
        } else if (((Boolean) obj).booleanValue()) {
            this.CM.P();
        }
        return b2.B;
    }
}
