package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static final d CF;
    public static final d CG;
    public static final d CH;
    public static final /* synthetic */ d[] CJ;
    public static final String a = "com.anthropic.claude.sunnypuddle.link.BankKind\n^\n^\n^\n^\n^\n=\nE";

    /* JADX INFO: Fake field, exist only in values array */
    d EF0;

    static {
        d dVar = new d("NEW", 0);
        d dVar2 = new d("ALREADY_LINKED", 1);
        d dVar3 = new d("REPLACEABLE", 2);
        d dVar4 = new d("REPLACE_ONLY", 3);
        CF = dVar4;
        d dVar5 = new d("SAME_ACCOUNTS", 4);
        CG = dVar5;
        d dVar6 = new d("UNKNOWN", 5);
        CH = dVar6;
        CJ = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
    }

    public static d[] values() {
        return (d[]) CJ.clone();
    }
}
