.class public final Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Archive;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Archive"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Archive;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.menu.ProjectItemMenuDialogDestination.Archive\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Archive;

    const-string v1, "Archive"

    const v2, 0x417de108

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Archive;->INSTANCE:Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Archive;

    return-void
.end method
