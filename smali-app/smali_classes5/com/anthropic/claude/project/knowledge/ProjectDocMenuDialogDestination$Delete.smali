.class public final Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Delete;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Delete"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Delete;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.knowledge.ProjectDocMenuDialogDestination.Delete\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Delete;

    const-string v1, "Delete"

    const v2, 0x20478df7

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Delete;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Delete;

    return-void
.end method
