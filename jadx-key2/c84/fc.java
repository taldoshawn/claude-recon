package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class fc {
    public static final fc CF;
    public static final fc CG;
    public static final fc CH;
    public static final fc CJ;
    public static final /* synthetic */ fc[] CK;
    public static final String a = "com.anthropic.claude.api.chat.SendRefusalRecoveryAction\n^\nswitch_back\n^\n^\nupgrade\n^\nE";

    static {
        fc fcVar = new fc("REOPEN", 0);
        CF = fcVar;
        fc fcVar2 = new fc("SWITCH_HUB_BACK_ON", 1);
        fc fcVar3 = new fc("UPDATE_APP", 2);
        CG = fcVar3;
        fc fcVar4 = new fc("RESTART_APP", 3);
        CH = fcVar4;
        fc fcVar5 = new fc("UPGRADE_PLAN", 4);
        fc fcVar6 = new fc("UNAVAILABLE", 5);
        CJ = fcVar6;
        CK = new fc[]{fcVar, fcVar2, fcVar3, fcVar4, fcVar5, fcVar6};
    }

    public static fc[] values() {
        return (fc[]) CK.clone();
    }

    public final boolean B() {
        return this == CF || this == CH;
    }
}
