package f89;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p60.d {
    public f90.j CF;
    public w CG;
    public f90.k CH;
    public p83.l CJ;
    public Collection CK;
    public Iterator CL;
    public w CM;
    public List CN;
    public z CP;
    public Collection JX;
    public /* synthetic */ Object JZ;
    public final /* synthetic */ m K0;
    public byte K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, p58.f fVar) {
        super(fVar);
        this.K0 = mVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.JZ = obj;
        return this.K0.M(null, this);
    }
}
