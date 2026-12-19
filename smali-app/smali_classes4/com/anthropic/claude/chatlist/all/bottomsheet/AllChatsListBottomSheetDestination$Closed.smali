.class public final Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination$Closed;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination;
.implements Lcom/anthropic/claude/core/logging/EmptyDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Closed"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination$Closed;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chatlist.all.bottomsheet.AllChatsListBottomSheetDestination.Closed\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination$Closed;

    const v1, -0x7203b2f6

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination$Closed;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Closed"

    return-object v0
.end method
