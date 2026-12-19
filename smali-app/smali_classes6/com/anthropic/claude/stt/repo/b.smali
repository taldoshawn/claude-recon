.class public abstract Lcom/anthropic/claude/stt/repo/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ll35/cf;)Lj73/b7;
    .locals 20

    move-object/from16 v4, p0

    iget-object v8, v4, Ll35/cf;->JX:Ljava/lang/Integer;

    iget v0, v4, Ll35/cf;->JZ:I

    const/4 v1, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_0

    invoke-static {v0}, Ld2/fn;->X(I)I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v1, 0x2

    if-eq v0, v3, :cond_0

    const/4 v1, 0x3

    :cond_0
    iget-object v0, v4, Ll35/cf;->K0:Ljava/lang/String;

    move-object/from16 v16, v0

    iget-object v9, v4, Ll35/cf;->KB:Ljava/lang/Integer;

    iget-object v10, v4, Ll35/cf;->KC:Ljava/lang/Integer;

    iget-object v11, v4, Ll35/cf;->K1:Ljava/lang/Integer;

    iget-object v12, v4, Ll35/cf;->K2:Ljava/lang/Integer;

    iget-object v5, v4, Ll35/cf;->K3:Ljava/lang/Boolean;

    iget v0, v4, Ll35/cf;->K4:I

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-static {v0}, Ld2/fn;->X(I)I

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    const/4 v2, 0x2

    if-eq v0, v3, :cond_1

    const/4 v2, 0x3

    const/4 v3, 0x2

    if-eq v0, v3, :cond_1

    const/4 v2, 0x4

    const/4 v3, 0x3

    if-eq v0, v3, :cond_1

    const/4 v2, 0x5

    const/4 v3, 0x4

    if-eq v0, v3, :cond_1

    const/4 v2, 0x6

    :cond_1
    iget-object v0, v4, Ll35/cf;->K5:Ljava/lang/Boolean;

    const/4 v3, 0x3

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_2

    const/4 v3, 0x1

    :cond_2
    iget-boolean v0, v4, Ll35/cf;->K6:Z

    move/from16 v17, v0

    iget-object v13, v4, Ll35/cf;->K7:Ljava/lang/Integer;

    iget-boolean v0, v4, Ll35/cf;->K8:Z

    move/from16 v18, v0

    iget-boolean v0, v4, Ll35/cf;->K9:Z

    move/from16 v19, v0

    iget-object v7, v4, Ll35/cf;->KD:Ljava/lang/Boolean;

    iget-object v14, v4, Ll35/cf;->KF:Ljava/lang/Long;

    iget-object v15, v4, Ll35/cf;->KG:Ljava/lang/Long;

    iget-object v6, v4, Ll35/cf;->KH:Ljava/lang/Boolean;

    new-instance v0, Lj73/b7;

    const v4, 0x8d8100

    invoke-direct/range {v0 .. v19}, Lj73/b7;-><init>(IIIILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZZZ)V

    return-object v0
.end method

.method public static final C(Lc34/n;)Ljava/lang/Exception;
    .locals 14

    iget v6, p0, Lc34/n;->B:I

    iget-object v3, p0, Lc34/n;->H:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    iget-object v5, p0, Lc34/n;->D:Ljava/lang/Object;

    check-cast v5, Lcom/anthropic/voice/VoiceError;

    iget-object v4, p0, Lc34/n;->F:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Throwable;

    invoke-static {v6}, Ld2/fn;->X(I)I

    move-result v0

    const/4 v1, 0x3

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    if-eqz v3, :cond_3

    if-eqz v4, :cond_1

    sget-object v0, Lg59/q;->B:Lp51/p;

    instance-of v0, v4, Lcom/anthropic/claude/core/telemetry/ClaudeRegionUnavailableException;

    if-nez v0, :cond_0

    const/4 v4, 0x0

    :cond_0
    if-eqz v4, :cond_1

    check-cast v4, Ljava/lang/Exception;

    return-object v4

    :cond_1
    new-instance v13, Lcom/anthropic/claude/api/errors/ClaudeApiErrorException;

    iget-boolean p0, p0, Lc34/n;->C:Z

    if-eqz p0, :cond_2

    new-instance v0, Lcom/anthropic/claude/api/errors/ClaudeApiError$CloudflareChallengeError;

    const-string v1, ""

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-direct {v0, v1, v2}, Lcom/anthropic/claude/api/errors/ClaudeApiError$CloudflareChallengeError;-><init>(Ljava/lang/String;I)V

    goto :goto_0

    :cond_2
    new-instance v0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OtherApiError;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "stt_connect_failed_"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v12, 0x1ff8

    invoke-direct/range {v0 .. v12}, Lcom/anthropic/claude/api/errors/ClaudeApiError$OtherApiError;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    :goto_0
    const-string v1, "Speech-to-text upgrade rejected"

    const/4 v2, 0x4

    invoke-direct {v13, v0, v1, v2}, Lcom/anthropic/claude/api/errors/ClaudeApiErrorException;-><init>(Lcom/anthropic/claude/api/errors/b;Ljava/lang/String;I)V

    return-object v13

    :cond_3
    iget-object v0, p0, Lc34/n;->G:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_4

    new-instance v1, Lcom/anthropic/claude/stt/repo/SpeechToTextServerClosedException;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-direct {v1, v0}, Lcom/anthropic/claude/stt/repo/SpeechToTextServerClosedException;-><init>(I)V

    return-object v1

    :cond_4
    iget-object v0, p0, Lc34/n;->J:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_5

    new-instance v1, Lcom/anthropic/claude/stt/repo/SpeechToTextServerFailuresException;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-direct {v1, v0}, Lcom/anthropic/claude/stt/repo/SpeechToTextServerFailuresException;-><init>(I)V

    return-object v1

    :cond_5
    instance-of v0, v4, Ljava/io/IOException;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    move-object v1, v4

    check-cast v1, Ljava/io/IOException;

    :cond_6
    if-eqz v1, :cond_7

    return-object v1

    :cond_7
    if-nez v4, :cond_8

    new-instance v3, Ljava/io/IOException;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-virtual {v0}, Lp70/h;->D()Ljava/lang/String;

    move-result-object v0

    const-string v1, "The dictation ended with "

    invoke-static {v1, v0}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    return-object v3

    :cond_8
    new-instance v0, Lcom/anthropic/claude/stt/repo/VoiceSdkDictationException;

    if-eqz v4, :cond_9

    move-object v5, v4

    :cond_9
    invoke-static {v5}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    return-object v0

    :pswitch_1
    new-instance v0, Lcom/anthropic/claude/stt/repo/SpeechToTextMessageUnreadableException;

    invoke-static {v5}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Speech-to-text server sent a message the app could not read ("

    const-string v3, ")"

    invoke-static {v2, v1, v3}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    return-object v0

    :pswitch_2
    new-instance v0, Lcom/anthropic/claude/stt/repo/SpeechToTextConnectionStalledException;

    const-string v1, "Speech-to-text server sent nothing for too long, so the app gave the connection up"

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    return-object v0

    :pswitch_3
    new-instance v0, Lcom/anthropic/claude/stt/repo/MicrophoneInputLostException;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/stt/repo/MicrophoneInputLostException;-><init>(I)V

    return-object v0

    :pswitch_4
    new-instance v0, Lcom/anthropic/claude/stt/repo/MicrophoneInputLostException;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lcom/anthropic/claude/stt/repo/MicrophoneInputLostException;-><init>(I)V

    return-object v0

    :pswitch_5
    new-instance v0, Lcom/anthropic/claude/stt/repo/MicrophoneInputLostException;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/anthropic/claude/stt/repo/MicrophoneInputLostException;-><init>(I)V

    return-object v0

    :pswitch_6
    new-instance v3, Lcom/anthropic/claude/audio/input/MicrophoneAudioException;

    instance-of v0, v4, Ljava/lang/Exception;

    if-nez v0, :cond_a

    const/4 v4, 0x0

    goto :goto_1

    :cond_a
    check-cast v4, Ljava/lang/Exception;

    :goto_1
    if-eqz v4, :cond_b

    move-object v5, v4

    :cond_b
    const/4 v0, 0x1

    if-eq v6, v1, :cond_c

    const/4 v0, 0x0

    :cond_c
    invoke-direct {v3, v5, v0}, Lcom/anthropic/claude/audio/input/MicrophoneAudioException;-><init>(Ljava/lang/Exception;Z)V

    return-object v3

    :pswitch_7
    new-instance v3, Lcom/anthropic/claude/stt/repo/SpeechToTextEncoderUnavailableException;

    new-instance v0, Lcom/anthropic/claude/stt/repo/VoiceSdkDictationException;

    if-eqz v4, :cond_d

    move-object v5, v4

    :cond_d
    invoke-static {v5}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    return-object v3

    :pswitch_8
    new-instance v0, Lcom/anthropic/claude/stt/repo/SpeechToTextRecorderBusyException;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
