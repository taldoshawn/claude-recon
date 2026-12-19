package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class qn implements h9.b5 {
    public final /* synthetic */ qk B;
    public final /* synthetic */ k51.bz C;
    public final /* synthetic */ k51.bz D;

    public qn(qk qkVar, k51.bz bzVar, k51.bz bzVar2) {
        this.B = qkVar;
        this.C = bzVar;
        this.D = bzVar2;
    }

    @Override // h9.b5
    public final void B() {
        qk qkVar = this.B;
        h9.cj cjVar = qkVar.D;
        if (qkVar.B() == this.C) {
            qkVar.C.setValue(null);
        }
        if (((k51.bz) cjVar.getValue()) == this.D) {
            cjVar.setValue(null);
        }
    }
}
