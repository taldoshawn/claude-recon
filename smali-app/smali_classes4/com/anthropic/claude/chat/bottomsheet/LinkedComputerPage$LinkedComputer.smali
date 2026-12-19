.class public final Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage$LinkedComputer;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LinkedComputer"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage$LinkedComputer;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.LinkedComputerPage.LinkedComputer\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage$LinkedComputer;

    const-string v1, "LinkedComputer"

    const v2, 0x4f455190

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage$LinkedComputer;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage$LinkedComputer;

    return-void
.end method
