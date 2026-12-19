.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;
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
    name = "UpgradeToProBottomSheet"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.ClaudeAppOverlay.UpgradeToProBottomSheet\nsubtitle\ninitialPromptAfterUpgrade\nmodelIdToSelectAfterUpgrade\nsavesModelAsDefaultAfterUpgrade\nisFromAnAddedOffer\nstartsOn\nrecordsItsDismissal\nreason\nentryPoint\nopensFromCodeTab\nCk0Mn?TnV\u00da?\u00dbzZzZn?MtZn?Mn?MzZ"


# instance fields
.field public final B:Li70/d4;

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;

.field public final F:Z

.field public G:Z

.field public H:Lk26/b6;

.field public J:Z

.field public JX:Lp69/b;

.field public K:Lc70/vc;

.field public L:Lc70/s9;

.field public M:Z


# direct methods
.method public constructor <init>(Li70/d4;Ljava/lang/String;Ljava/lang/String;ZI)V
    .locals 1

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    sget-object p1, Li70/d4;->CF:Li70/d4;

    :cond_0
    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_1

    const/4 p2, 0x0

    :cond_1
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_2

    const/4 p3, 0x0

    :cond_2
    and-int/lit8 v0, p5, 0x8

    if-eqz v0, :cond_3

    const/4 p4, 0x0

    :cond_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->B:Li70/d4;

    iput-object p2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->D:Ljava/lang/String;

    iput-boolean p4, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->F:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->J:Z

    return-void
.end method

.method public constructor <init>(Lk26/b6;)V
    .locals 6

    .line 64
    move-object v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xf

    .line 65
    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;-><init>(Li70/d4;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 66
    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->H:Lk26/b6;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    const/4 v0, -0x1

    if-eq p0, v0, :cond_0

    check-cast p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;

    sget-object v0, Li70/d4;->CF:Li70/d4;

    return-object v0

    :cond_0
    check-cast p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;

    const/4 v0, 0x0

    iput-object v0, p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->JX:Lp69/b;

    return-object v0
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->B:Li70/d4;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    :cond_0
    iget-object v3, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->C:Ljava/lang/String;

    iget-object v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->D:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    new-instance v1, Lk32/d7;

    invoke-direct {v1, v0}, Lk32/d7;-><init>(Ljava/lang/String;)V

    :cond_1
    iget-boolean p0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->F:Z

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    filled-new-array {v2, v3, v1, v0}, [Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final JV()Z
    .locals 2

    iget-boolean v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->G:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$UpgradeToProBottomSheet;->B:Li70/d4;

    sget-object v1, Li70/d4;->CH:Li70/d4;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method
