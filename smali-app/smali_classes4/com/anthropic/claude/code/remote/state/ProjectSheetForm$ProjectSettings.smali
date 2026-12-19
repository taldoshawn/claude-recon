.class public final Lcom/anthropic/claude/code/remote/state/ProjectSheetForm$ProjectSettings;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/state/ProjectSheetForm;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/state/ProjectSheetForm;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ProjectSettings"
.end annotation


# static fields
.field public static final CH:Lcom/anthropic/claude/code/remote/state/ProjectSheetForm$ProjectSettings;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/state/ProjectSheetForm$ProjectSettings;

    const-string v1, "ProjectSettings"

    const v2, 0x3ab0cc9d

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/state/ProjectSheetForm$ProjectSettings;->CH:Lcom/anthropic/claude/code/remote/state/ProjectSheetForm$ProjectSettings;

    return-void
.end method
