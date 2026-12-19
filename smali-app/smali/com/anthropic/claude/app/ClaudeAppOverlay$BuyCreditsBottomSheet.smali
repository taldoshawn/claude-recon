.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay$StaysUpOverLinks;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "BuyCreditsBottomSheet"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.BuyCreditsBottomSheet\nsourceSurface\nmodel\nisFromAnAddedOffer\nrecordsItsDismissal\nC:MnV\u00da?\u00dbzZtZ"


# instance fields
.field public final B:Lc70/vh;

.field public final C:Ljava/lang/String;

.field public D:Z

.field public F:Z

.field public JX:Lp69/b;


# direct methods
.method public constructor <init>(Lc70/vh;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;->B:Lc70/vh;

    iput-object p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;->C:Ljava/lang/String;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;->F:Z

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;

    const/4 v0, 0x0

    iput-object v0, p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;->JX:Lp69/b;

    return-object v0
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;->B:Lc70/vh;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;->C:Ljava/lang/String;

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    new-instance v0, Lk32/d7;

    invoke-direct {v0, p0}, Lk32/d7;-><init>(Ljava/lang/String;)V

    :cond_1
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final JV()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$BuyCreditsBottomSheet;->D:Z

    return v0
.end method
