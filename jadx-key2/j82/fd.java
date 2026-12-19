package j82;

import d71.px;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class fd extends p60.d {
    public dh CF;
    public p80.t CG;
    public dn CH;
    public Iterator CJ;
    public int CK;
    public int CL;
    public int CM;
    public long CN;
    public long CP;
    public /* synthetic */ Object JX;
    public final /* synthetic */ fh JZ;
    public byte K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(fh fhVar, px pxVar) {
        super(pxVar);
        this.JZ = fhVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.JX = obj;
        return this.JZ.BV(null, null, null, this);
    }
}
