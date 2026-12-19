package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public static final c CF;
    public static final c CG;
    public static final c CH;
    public static final /* synthetic */ c[] CJ;
    public static final String a = "com.anthropic.claude.sunnypuddle.link.BankAction\n^\n^\n^\n^\nE";

    static {
        c cVar = new c("LINK", 0);
        CF = cVar;
        c cVar2 = new c("SKIP", 1);
        c cVar3 = new c("ADD", 2);
        CG = cVar3;
        c cVar4 = new c("REPLACE", 3);
        CH = cVar4;
        CJ = new c[]{cVar, cVar2, cVar3, cVar4};
    }

    public static c[] values() {
        return (c[]) CJ.clone();
    }
}
