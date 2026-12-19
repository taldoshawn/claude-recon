package com.anthropic.claude.project.knowledge;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class s {
    public static final s CF;
    public static final s CG;
    public static final /* synthetic */ s[] CH;
    public static final String a = "com.anthropic.claude.project.knowledge.ProjectKnowledgePreviewDestination.Preview.Kind\ne";

    static {
        s sVar = new s("File", 0);
        CF = sVar;
        s sVar2 = new s("Doc", 1);
        CG = sVar2;
        CH = new s[]{sVar, sVar2};
    }

    public static s[] values() {
        return (s[]) CH.clone();
    }
}
