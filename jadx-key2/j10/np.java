package j10;

/* JADX INFO: loaded from: classes2.dex */
public final class np implements i22.b8 {
    public final String B;

    public np(String str) {
        this.B = str;
    }

    @Override // i22.b8
    public final void B(i22.n nVar, g19.d dVar) {
        dVar.invoke("X-Organization-Uuid", this.B);
        dVar.invoke("Anthropic-Version", "2023-06-01");
        String[] strArr = nVar.J;
        int length = strArr.length / 2;
        for (int i = 0; i < length; i++) {
            if (p79.b5.BX(strArr[i * 2], "Anthropic-Beta")) {
                return;
            }
        }
        dVar.invoke("Anthropic-Beta", "ccr-byoc-2025-07-29");
    }
}
