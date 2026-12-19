.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PreviewProjectDocument"
.end annotation


# static fields
.field public static final F:Lk32/dl; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewProjectDocument\nprojectId\ndocId\ntitle\nc:V\u00cf\u00d0:Vm3#0:T"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;->D:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lk32/dk;->B:Lk32/dk;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    invoke-static {p0}, Lg32/k;->C(Lg32/j;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
