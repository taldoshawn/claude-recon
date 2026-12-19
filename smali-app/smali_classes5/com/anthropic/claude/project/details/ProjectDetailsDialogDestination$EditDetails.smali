.class public final Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination$EditDetails;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "EditDetails"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination$EditDetails;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.details.ProjectDetailsDialogDestination.EditDetails\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination$EditDetails;

    const-string v1, "EditDetails"

    const v2, 0x10b21aa5

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination$EditDetails;->INSTANCE:Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination$EditDetails;

    return-void
.end method
