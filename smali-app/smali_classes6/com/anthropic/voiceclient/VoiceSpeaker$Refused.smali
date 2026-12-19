.class public final Lcom/anthropic/voiceclient/VoiceSpeaker$Refused;
.super Ljava/lang/Exception;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/voiceclient/VoiceSpeaker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Refused"
.end annotation


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const-string v0, "code "

    invoke-static {v0, p1}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput p1, p0, Lcom/anthropic/voiceclient/VoiceSpeaker$Refused;->CF:I

    return-void
.end method
