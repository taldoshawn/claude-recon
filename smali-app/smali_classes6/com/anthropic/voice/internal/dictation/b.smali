.class public final Lcom/anthropic/voice/internal/dictation/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Ll21/b4;

.field public final synthetic CK:Ll21/d;

.field public final synthetic CL:Ll21/n;

.field public final synthetic CM:Ll21/d;


# direct methods
.method public constructor <init>(Ll21/b4;Ll21/d;Ll21/n;Ll21/d;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/voice/internal/dictation/b;->CJ:Ll21/b4;

    iput-object p2, p0, Lcom/anthropic/voice/internal/dictation/b;->CK:Ll21/d;

    iput-object p3, p0, Lcom/anthropic/voice/internal/dictation/b;->CL:Ll21/n;

    iput-object p4, p0, Lcom/anthropic/voice/internal/dictation/b;->CM:Ll21/d;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/dictation/b;->CH:Z

    iget-object v4, p0, Lcom/anthropic/voice/internal/dictation/b;->CK:Ll21/d;

    iget-object v3, p0, Lcom/anthropic/voice/internal/dictation/b;->CM:Ll21/d;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/voice/VoiceError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v1, p0, Lcom/anthropic/voice/internal/dictation/b;->CJ:Ll21/b4;

    iget-object v0, v1, Ll21/b4;->T:Ll21/bc_;

    iget-wide v6, v0, Ll21/bc_;->B:J

    new-instance v0, Lk67/fh;

    iget-object v2, p0, Lcom/anthropic/voice/internal/dictation/b;->CL:Ll21/n;

    const/16 v5, 0xb

    invoke-direct/range {v0 .. v5}, Lk67/fh;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/voice/internal/dictation/b;->CH:Z

    invoke-static {v6, v7, v0, p0}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lcom/anthropic/voice/VoiceError; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p1, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast p1, Ljava/util/Map;
    :try_end_2
    .catch Lcom/anthropic/voice/VoiceError; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :goto_1
    iget-boolean v1, v0, Lcom/anthropic/voice/VoiceError;->CG:Z

    const/4 p1, 0x0

    if-eqz v1, :cond_5

    :goto_2
    invoke-virtual {v4}, Ll21/d;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    if-eqz p1, :cond_3

    invoke-virtual {v3}, Ll21/d;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    const/4 p1, 0x0

    :cond_2
    if-eqz p1, :cond_3

    return-object p1

    :cond_3
    new-instance v0, Lcom/anthropic/voice/internal/dictation/DictationImplementation$NothingToDialWith;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    throw v0

    :cond_4
    new-instance v0, Lcom/anthropic/voice/internal/dictation/SpeakerHasLeft;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    throw v0

    :cond_5
    throw v0
.end method
