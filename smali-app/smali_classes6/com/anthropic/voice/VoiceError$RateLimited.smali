.class public final Lcom/anthropic/voice/VoiceError$RateLimited;
.super Lcom/anthropic/voice/VoiceError;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/voice/VoiceError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "RateLimited"
.end annotation


# instance fields
.field public final CJ:Ll09/fb;

.field public final CK:Lp80/n;

.field public final CL:Lp80/j;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ll09/fb;Lp80/n;Lp80/j;Z)V
    .locals 0

    .line 64
    invoke-direct {p0, p1, p5}, Lcom/anthropic/voice/VoiceError;-><init>(Ljava/lang/String;Z)V

    .line 65
    iput-object p2, p0, Lcom/anthropic/voice/VoiceError$RateLimited;->CJ:Ll09/fb;

    iput-object p3, p0, Lcom/anthropic/voice/VoiceError$RateLimited;->CK:Lp80/n;

    iput-object p4, p0, Lcom/anthropic/voice/VoiceError$RateLimited;->CL:Lp80/j;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ll09/fb;Lp80/n;Lp80/j;ZI)V
    .locals 1

    and-int/lit8 v0, p6, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p6, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_2

    const/4 p4, 0x0

    :cond_2
    and-int/lit8 v0, p6, 0x10

    if-eqz v0, :cond_3

    const/4 p5, 0x0

    :cond_3
    invoke-direct/range {p0 .. p5}, Lcom/anthropic/voice/VoiceError$RateLimited;-><init>(Ljava/lang/String;Ll09/fb;Lp80/n;Lp80/j;Z)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    instance-of v0, p1, Lcom/anthropic/voice/VoiceError$RateLimited;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/anthropic/voice/VoiceError;->CG:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/voice/VoiceError$RateLimited;->CK:Lp80/n;

    iget-object v2, p0, Lcom/anthropic/voice/VoiceError$RateLimited;->CL:Lp80/j;

    iget-object v3, p0, Lcom/anthropic/voice/VoiceError;->CF:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/voice/VoiceError$RateLimited;->CJ:Ll09/fb;

    filled-new-array {v3, v0, p0, v1, v2}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    check-cast p1, Lcom/anthropic/voice/VoiceError$RateLimited;

    iget-object v0, p1, Lcom/anthropic/voice/VoiceError;->CF:Ljava/lang/String;

    iget-boolean v1, p1, Lcom/anthropic/voice/VoiceError;->CG:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iget-object v2, p1, Lcom/anthropic/voice/VoiceError$RateLimited;->CJ:Ll09/fb;

    iget-object v4, p1, Lcom/anthropic/voice/VoiceError$RateLimited;->CK:Lp80/n;

    iget-object v5, p1, Lcom/anthropic/voice/VoiceError$RateLimited;->CL:Lp80/j;

    filled-new-array {v0, v1, v2, v4, v5}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final hashCode()I
    .locals 4

    iget-boolean v0, p0, Lcom/anthropic/voice/VoiceError;->CG:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/voice/VoiceError$RateLimited;->CK:Lp80/n;

    iget-object v2, p0, Lcom/anthropic/voice/VoiceError$RateLimited;->CL:Lp80/j;

    iget-object v3, p0, Lcom/anthropic/voice/VoiceError;->CF:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/voice/VoiceError$RateLimited;->CJ:Ll09/fb;

    filled-new-array {v3, v0, p0, v1, v2}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    const-string v0, "VoiceError.RateLimited(retryable="

    const-string v1, ")"

    iget-boolean p0, p0, Lcom/anthropic/voice/VoiceError;->CG:Z

    invoke-static {v0, v1, p0}, Lc70/wq;->M(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
