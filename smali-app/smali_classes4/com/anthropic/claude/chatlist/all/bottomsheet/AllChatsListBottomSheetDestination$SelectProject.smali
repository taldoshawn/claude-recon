.class public final Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination$SelectProject;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SelectProject"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chatlist.all.bottomsheet.AllChatsListBottomSheetDestination.SelectProject\nchatIds\nsessions\nc:(\u00c9zI"


# instance fields
.field public final B:Ljava/util/Set;

.field public final C:I


# direct methods
.method public constructor <init>(ILjava/util/Set;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination$SelectProject;->B:Ljava/util/Set;

    iput p1, p0, Lcom/anthropic/claude/chatlist/all/bottomsheet/AllChatsListBottomSheetDestination$SelectProject;->C:I

    return-void
.end method
