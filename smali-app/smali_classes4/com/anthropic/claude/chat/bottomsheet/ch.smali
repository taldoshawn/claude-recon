.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/ch;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# static fields
.field public static final CF:Lcom/anthropic/claude/chat/bottomsheet/ch;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ch;

    const-string v4, "b2b6f7cab24a"

    const-string v3, ""

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lp70/n;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/ch;->CF:Lcom/anthropic/claude/chat/bottomsheet/ch;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Ljava/lang/String;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ProductPage;

    invoke-direct {v0, p1}, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ProductPage;-><init>(Ljava/lang/String;)V

    return-object v0
.end method
