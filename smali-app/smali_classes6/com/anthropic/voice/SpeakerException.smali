.class public final Lcom/anthropic/voice/SpeakerException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(ILjava/lang/Throwable;)V
    .locals 2

    packed-switch p1, :pswitch_data_0

    const/4 v0, 0x0

    throw v0

    :pswitch_0
    const-string v1, "NotThePhonesMicrophone"

    goto :goto_0

    :pswitch_1
    const-string v1, "NoSoftwareProcessing"

    goto :goto_0

    :pswitch_2
    const-string v1, "MicrophoneFailed"

    goto :goto_0

    :pswitch_3
    const-string v1, "Unavailable"

    goto :goto_0

    :pswitch_4
    const-string v1, "NoMemory"

    goto :goto_0

    :pswitch_5
    const-string v1, "TooLittleSpeech"

    goto :goto_0

    :pswitch_6
    const-string v1, "BadOptions"

    goto :goto_0

    :pswitch_7
    const-string v1, "OtherModel"

    goto :goto_0

    :pswitch_8
    const-string v1, "TooNew"

    goto :goto_0

    :pswitch_9
    const-string v1, "NotAProfile"

    goto :goto_0

    :pswitch_a
    const-string v1, "NotAModel"

    :goto_0
    invoke-direct {p0, v1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput p1, p0, Lcom/anthropic/voice/SpeakerException;->CF:I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
