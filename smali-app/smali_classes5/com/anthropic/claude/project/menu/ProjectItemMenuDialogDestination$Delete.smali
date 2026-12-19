.class public final Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Delete;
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
    name = "Delete"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Delete;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.menu.ProjectItemMenuDialogDestination.Delete\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Delete;

    const-string v1, "Delete"

    const v2, -0x64d29b5b

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Delete;->INSTANCE:Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Delete;

    return-void
.end method
