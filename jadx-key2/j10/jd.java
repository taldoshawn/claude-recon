package j10;

import j18.b09;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class jd implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ js CG;

    public /* synthetic */ jd(js jsVar, byte b) {
        this.CF = b;
        this.CG = jsVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean zBB;
        byte b = this.CF;
        js jsVar = this.CG;
        b09 b09Var = (b09) obj;
        switch (b) {
            case 0:
                zBB = jsVar.BB(b09Var);
                break;
            default:
                zBB = jsVar.B4.contains(b09Var.B.JX);
                break;
        }
        return Boolean.valueOf(zBB);
    }
}
