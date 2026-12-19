package e32;

import c70.tw;

/* JADX INFO: loaded from: classes2.dex */
public final class gz {
    public final p69.b B;
    public final p69.b C;
    public final p69.b D;
    public final p69.g F;
    public final p69.b G;

    public gz(p69.b bVar, p69.b bVar2, p69.b bVar3, p69.g gVar, p69.b bVar4) {
        this.B = bVar;
        this.C = bVar2;
        this.D = bVar3;
        this.F = gVar;
        this.G = bVar4;
    }

    public final void B(tw twVar) {
        if (twVar == null) {
            twVar = (tw) this.D.invoke();
        }
        this.F.invoke(new c70.n(twVar, (byte) 15));
    }
}
