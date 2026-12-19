package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class ck {
    public static final ck CF;
    public static final ck CG;
    public static final ck CH;
    public static final /* synthetic */ ck[] CJ;
    public static final String a = "com.anthropic.claude.api.chat.MessageBlobFile.StoredAs\ne";

    static {
        ck ckVar = new ck("UPLOADED", 0);
        CF = ckVar;
        ck ckVar2 = new ck("TEXT", 1);
        CG = ckVar2;
        ck ckVar3 = new ck("UNSTATED", 2);
        CH = ckVar3;
        CJ = new ck[]{ckVar, ckVar2, ckVar3};
    }

    public static ck[] values() {
        return (ck[]) CJ.clone();
    }
}
