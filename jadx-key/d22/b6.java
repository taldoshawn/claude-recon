package d22;

/* JADX INFO: loaded from: classes5.dex */
public final class b6 extends g51.c {
    public static final String a = "com.anthropic.claude.api.purchase.PurchaseAttestation\nplay_integrity_token\nplay_integrity_mint_error\ncn?Tn?T";
    public final String B;
    public final String C;

    public b6(String str, String str2, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        this.B = str;
        this.C = str2;
    }

    public final String B38() {
        return this.C;
    }

    public final String B39() {
        return this.B;
    }
}
