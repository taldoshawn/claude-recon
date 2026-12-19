package d06;

import d54.ss;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends g51.c {
    public static final String a = "com.anthropic.claude.api.login.ClientAttestation\nplay_integrity_token\nplay_integrity_mint_error\nplay_integrity_standard_token\nplay_integrity_standard_mint_error\ncn?Tn?Tn?Tn?T";
    public final String B;
    public final String C;
    public final String D;
    public final String F;

    public /* synthetic */ h(String str, String str2, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, null, null);
    }

    public static h B38(h hVar, String str, String str2, int i) {
        String str3 = hVar.B;
        String str4 = hVar.C;
        if ((i & 4) != 0) {
            str = hVar.D;
        }
        if ((i & 8) != 0) {
            str2 = hVar.F;
        }
        return new h(str3, str4, str, str2);
    }

    public final String B39() {
        return this.C;
    }

    public final String toString() {
        return ss.N("ClientAttestation(play_integrity_mint_error=", this.C, ")");
    }

    public h(String str, String str2, String str3, String str4) {
        this.B = str;
        this.C = str2;
        this.D = str3;
        this.F = str4;
    }
}
