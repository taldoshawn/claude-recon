package com.anthropic.claude.project.navigation;

import com.anthropic.router.model.Destination;

/* JADX INFO: loaded from: classes2.dex */
public interface ProjectPage extends Destination {
    public static final AllProjectsList B = null;
    public static final CreateTemplateProject C = null;
    public static final i86.d D = null;
    public static final ProjectAccountMemoryFiles F = null;
    public static final ProjectDetails G = null;
    public static final ProjectKnowledge H = null;
    public static final ProjectMemory J = null;
    public static final ProjectMemoryFile K = null;
    public static final ProjectTextForm L = null;
    public static final TemplateUploadMaterialScreen M = null;
    public static final String a = "com.anthropic.claude.project.navigation.ProjectPage\nsm0m1=m2m3m4m5m6m7m8m9";

    @Override // g32.j
    default int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    default l04.c CT() {
        return j67.c.CH;
    }
}
