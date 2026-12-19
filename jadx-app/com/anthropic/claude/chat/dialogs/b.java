package com.anthropic.claude.chat.dialogs;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final b CF;
    public static final b CG;
    public static final b CH;
    public static final b CJ;
    public static final b CK;
    public static final b CL;
    public static final b CM;
    public static final /* synthetic */ b[] CN;
    public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.EndIncognitoChat.Via\ne";

    static {
        b bVar = new b("Back", 0);
        CF = bVar;
        b bVar2 = new b("NewChat", 1);
        CG = bVar2;
        b bVar3 = new b("HostNew", 2);
        CH = bVar3;
        b bVar4 = new b("StagedNewChat", 3);
        CJ = bVar4;
        b bVar5 = new b("Exit", 4);
        CK = bVar5;
        b bVar6 = new b("NoticeNewChat", 5);
        CL = bVar6;
        b bVar7 = new b("VoiceLimitNewChat", 6);
        CM = bVar7;
        CN = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7};
    }

    public static b[] values() {
        return (b[]) CN.clone();
    }
}
