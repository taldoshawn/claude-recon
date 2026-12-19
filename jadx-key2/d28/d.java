package d28;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d CF;
    public static final /* synthetic */ d[] CG;
    public static final String a = "com.anthropic.claude.api.share.ChatShareAccessRequestOutcome\n^\n^\n^\n^\nE";

    /* JADX INFO: Fake field, exist only in values array */
    d EF3;

    static {
        d dVar = new d("CREATED", 0);
        d dVar2 = new d("ALREADY_PENDING", 1);
        d dVar3 = new d("ALREADY_GRANTED", 2);
        d dVar4 = new d("UNKNOWN", 3);
        CF = dVar4;
        CG = new d[]{dVar, dVar2, dVar3, dVar4};
    }

    public static d[] values() {
        return (d[]) CG.clone();
    }
}
