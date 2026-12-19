.class public final Lcom/anthropic/claude/chat/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Ld98/dr;

.field public final synthetic CJ:Ljava/lang/String;

.field public final synthetic CK:Lf15/fc;


# direct methods
.method public constructor <init>(Ld98/dr;Ljava/lang/String;Lf15/fc;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/b;->CH:Ld98/dr;

    iput-object p2, p0, Lcom/anthropic/claude/chat/b;->CJ:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/chat/b;->CK:Lf15/fc;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/b;->CH:Ld98/dr;

    iget-object v6, v0, Ld98/dr;->C:Lj11/p;

    iget-object v0, p0, Lcom/anthropic/claude/chat/b;->CK:Lf15/fc;

    iget-object v2, v0, Lf15/fc;->CG:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v0, Lf15/fc;->CH:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    new-instance v4, Ld93/l;

    const/4 v1, 0x5

    invoke-direct {v4, v0, v1}, Ld93/l;-><init>(Ljava/lang/Object;B)V

    check-cast v6, Lj11/j;

    new-instance v0, Lh50/bj;

    iget-object v1, p0, Lcom/anthropic/claude/chat/b;->CJ:Ljava/lang/String;

    const/16 v5, 0x1a

    invoke-direct/range {v0 .. v5}, Lh50/bj;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v6, v0}, Lj11/j;->B(Lp69/g;)Lj11/n;

    move-result-object v3

    if-eqz v3, :cond_4

    instance-of v0, v3, Lj11/m;

    if-eqz v0, :cond_0

    new-instance v0, Lf78/b4;

    check-cast v3, Lj11/m;

    iget-object v1, v3, Lj11/m;->CF:Ljava/lang/String;

    iget-object v2, v3, Lj11/m;->CG:[B

    invoke-direct {v0, v1, v2}, Lf78/b4;-><init>(Ljava/lang/String;[B)V

    return-object v0

    :cond_0
    instance-of v0, v3, Lj11/l;

    if-eqz v0, :cond_3

    new-instance v4, Lf78/b3;

    check-cast v3, Lj11/l;

    iget v0, v3, Lj11/l;->JX:I

    invoke-static {v0}, Ld2/fn;->X(I)I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    new-instance v3, Lcom/anthropic/claude/chat/ChatHubDeviceSigner$NoDeviceBindingKey;

    const-string v0, "no device-binding key or key id on this device to sign with"

    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    new-instance v3, Lcom/anthropic/claude/chat/ChatHubDeviceSigner$DeviceBindingIdWithoutKey;

    const-string v0, "the device-binding key id is on file but the Android Keystore no longer holds the key"

    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    new-instance v3, Lcom/anthropic/claude/chat/ChatHubDeviceSigner$DeviceBindingKeyWithoutId;

    const-string v0, "the device-binding key is on this device but its server-assigned id is missing"

    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-direct {v4, v3}, Lf78/b3;-><init>(Ljava/lang/Throwable;)V

    return-object v4

    :cond_3
    new-instance v0, Lf78/b3;

    check-cast v3, Lj11/k;

    iget-object v1, v3, Lj11/k;->B:Ljava/lang/Throwable;

    invoke-direct {v0, v1}, Lf78/b3;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_4
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method
