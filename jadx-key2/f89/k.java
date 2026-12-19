package f89;

import f88.k3;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends p60.d {
    public List CF;
    public f90.k CG;
    public k3 CH;
    public k3 CJ;
    public List CK;
    public Collection CL;
    public Iterator CM;
    public Collection CN;
    public boolean CP;
    public /* synthetic */ Object JX;
    public final /* synthetic */ m JZ;
    public boolean K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, p58.f fVar) {
        super(fVar);
        this.JZ = mVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.JX = obj;
        return this.JZ.T(null, null, false, this);
    }
}
