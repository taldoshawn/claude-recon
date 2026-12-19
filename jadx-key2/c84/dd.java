package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class dd {
    public static final dd CF;
    public static final dd CG;
    public static final dd CH;
    public static final /* synthetic */ dd[] CJ;
    public static final String a = "com.anthropic.claude.api.chat.ProxiedSessionProduct\n^\n^\n=\nE";

    static {
        dd ddVar = new dd("COWORK", 0);
        CF = ddVar;
        dd ddVar2 = new dd("CHAT", 1);
        CG = ddVar2;
        dd ddVar3 = new dd("UNKNOWN", 2);
        CH = ddVar3;
        CJ = new dd[]{ddVar, ddVar2, ddVar3};
    }

    public static dd[] values() {
        return (dd[]) CJ.clone();
    }
}
