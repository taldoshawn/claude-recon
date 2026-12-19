package j10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class fj {
    public static final fj CF;
    public static final fj CG;
    public static final fj CH;
    public static final fj CJ;
    public static final fj CK;
    public static final fj CL;
    public static final fj CM;
    public static final fj CN;
    public static final fj CP;
    public static final fj JX;
    public static final fj JZ;
    public static final /* synthetic */ fj[] K0;
    public static final /* synthetic */ p61.c K1;

    static {
        fj fjVar = new fj("USER_MESSAGE", 0);
        CF = fjVar;
        fj fjVar2 = new fj("ASSISTANT_MESSAGE", 1);
        CG = fjVar2;
        fj fjVar3 = new fj("SUBAGENT_MESSAGE", 2);
        CH = fjVar3;
        fj fjVar4 = new fj("INITIALIZE_REPLY", 3);
        CJ = fjVar4;
        fj fjVar5 = new fj("CONTROL_REPLY", 4);
        CK = fjVar5;
        fj fjVar6 = new fj("CONTROL_REQUEST", 5);
        CL = fjVar6;
        fj fjVar7 = new fj("TASK_PROGRESS", 6);
        CM = fjVar7;
        fj fjVar8 = new fj("SYSTEM_INIT", 7);
        CN = fjVar8;
        fj fjVar9 = new fj("SYSTEM", 8);
        CP = fjVar9;
        fj fjVar10 = new fj("ENVIRONMENT_LOG", 9);
        JX = fjVar10;
        fj fjVar11 = new fj("OTHER", 10);
        JZ = fjVar11;
        fj[] fjVarArr = {fjVar, fjVar2, fjVar3, fjVar4, fjVar5, fjVar6, fjVar7, fjVar8, fjVar9, fjVar10, fjVar11};
        K0 = fjVarArr;
        K1 = new p61.c(fjVarArr);
    }

    public static fj[] values() {
        return (fj[]) K0.clone();
    }
}
