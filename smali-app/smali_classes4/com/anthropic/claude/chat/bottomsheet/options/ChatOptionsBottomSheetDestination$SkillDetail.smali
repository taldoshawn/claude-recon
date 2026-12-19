.class public final Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$SkillDetail;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SkillDetail"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.SkillDetail\nskillId\nc:T"


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$SkillDetail;->B:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final B38()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$SkillDetail;->B:Ljava/lang/String;

    return-object v0
.end method
