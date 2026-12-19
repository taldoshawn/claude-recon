.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceFeedback;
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
    name = "VoiceFeedback"
.end annotation


# static fields
.field public static final JX:B


# instance fields
.field public final B:Ld89/lq;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-byte v0, Ld89/lq;->JZ:B

    sput-byte v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceFeedback;->JX:B

    return-void
.end method

.method public constructor <init>(Ld89/lq;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceFeedback;->B:Ld89/lq;

    return-void
.end method


# virtual methods
.method public final B38()Ld89/lq;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceFeedback;->B:Ld89/lq;

    return-object v0
.end method
