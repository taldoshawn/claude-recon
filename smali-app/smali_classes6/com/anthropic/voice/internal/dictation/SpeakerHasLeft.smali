.class public final Lcom/anthropic/voice/internal/dictation/SpeakerHasLeft;
.super Ljava/lang/Exception;
.source "SourceFile"

# interfaces
.implements Ll11/t;


# virtual methods
.method public final B()Lcom/anthropic/voice/VoiceError;
    .locals 4

    new-instance v0, Lcom/anthropic/voice/VoiceError$AuthFailed;

    sget-object v1, Ll09/q;->G:Ll09/q;

    const-string v2, "Whoever spoke has signed out."

    const/4 v3, 0x0

    invoke-direct {v0, v2, v1, v3}, Lcom/anthropic/voice/VoiceError$AuthFailed;-><init>(Ljava/lang/String;Ll09/q;Z)V

    return-object v0
.end method
