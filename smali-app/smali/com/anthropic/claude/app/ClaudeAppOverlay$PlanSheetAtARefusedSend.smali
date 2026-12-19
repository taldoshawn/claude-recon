.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$PlanSheetAtARefusedSend;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay$StaysUpOverLinks;
.implements Lcom/anthropic/claude/core/logging/UntrackedDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PlanSheetAtARefusedSend"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.PlanSheetAtARefusedSend\nusageLimitResetsAt\nc:\u00c6"


# instance fields
.field public final B:Lp80/n;


# direct methods
.method public constructor <init>(Lp80/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$PlanSheetAtARefusedSend;->B:Lp80/n;

    return-void
.end method


# virtual methods
.method public final C4()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
