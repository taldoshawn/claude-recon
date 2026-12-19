package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class dg {
    public static final dg CF;
    public static final dg CG;
    public static final dg CH;
    public static final dg CJ;
    public static final /* synthetic */ dg[] CK;
    public static final String a = "com.anthropic.claude.api.chat.ProxiedSessionState\n^\n^\n^\n=\nE";

    static {
        dg dgVar = new dg("ACTIVE", 0);
        CF = dgVar;
        dg dgVar2 = new dg("ENDED", 1);
        CG = dgVar2;
        dg dgVar3 = new dg("FAILED", 2);
        CH = dgVar3;
        dg dgVar4 = new dg("UNKNOWN", 3);
        CJ = dgVar4;
        CK = new dg[]{dgVar, dgVar2, dgVar3, dgVar4};
    }

    public static dg[] values() {
        return (dg[]) CK.clone();
    }
}
