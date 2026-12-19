package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class ff {
    public static final ff CF;
    public static final ff CG;
    public static final ff CH;
    public static final ff CJ;
    public static final /* synthetic */ ff[] CK;
    public static final /* synthetic */ p61.c CL;
    public static final String a = "com.anthropic.claude.api.chat.SessionChange\ne";

    static {
        ff ffVar = new ff("PIN", 0);
        CF = ffVar;
        ff ffVar2 = new ff("UNPIN", 1);
        CG = ffVar2;
        ff ffVar3 = new ff("ARCHIVE", 2);
        CH = ffVar3;
        ff ffVar4 = new ff("DELETE", 3);
        CJ = ffVar4;
        ff[] ffVarArr = {ffVar, ffVar2, ffVar3, ffVar4};
        CK = ffVarArr;
        CL = new p61.c(ffVarArr);
    }

    public static ff[] values() {
        return (ff[]) CK.clone();
    }
}
