.class public abstract Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/state/ProjectSettingsSheetPage;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$AddPeople;,
        Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$BuyUsageCredits;,
        Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$CodeProjectMemory;,
        Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$Members;,
        Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$Notifications;,
        Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$ProjectUsage;,
        Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage$ReportProblem;
    }
.end annotation


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage;->CF:I

    return-void
.end method


# virtual methods
.method public final DC()I
    .locals 1

    iget v0, p0, Lcom/anthropic/claude/code/remote/state/ProjectSettingsPage;->CF:I

    return v0
.end method
