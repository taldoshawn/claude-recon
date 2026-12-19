.class public final synthetic Lcom/anthropic/voice/internal/conversation/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# instance fields
.field public final synthetic CF:Ll19/lb;


# direct methods
.method public synthetic constructor <init>(Ll19/lb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/conversation/b;->CF:Ll19/lb;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget-object p0, p0, Lcom/anthropic/voice/internal/conversation/b;->CF:Ll19/lb;

    iget-object v0, p0, Ll19/lb;->CR:Ll09/f;

    sget-object v4, Ll09/ks;->CF:Ll09/ks;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ll09/f;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll09/ks;

    if-nez v3, :cond_1

    :cond_0
    move-object v3, v4

    :cond_1
    sget-object v0, Ll19/l3;->CF:Ll19/l3;

    sget-object v6, Ll19/rm;->D:Ll19/rm;

    if-ne v3, v4, :cond_2

    return-object v6

    :cond_2
    invoke-virtual {v0}, Ll19/l3;->invoke()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ll19/b45;

    if-nez v4, :cond_3

    new-instance v0, Lcom/anthropic/voice/internal/conversation/TheLibraryHasNoTurnTiming;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    const-string v1, "turn_timing_missing"

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const-string v1, "voice: the media library was asked to time a call\'s turns, and is missing or cannot"

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/16 v5, 0x28

    invoke-static/range {v0 .. v5}, Lj77/f5;->C5(Ljava/lang/Throwable;Ljava/lang/String;ILjava/util/Map;Ljava/util/List;I)V

    return-object v6

    :cond_3
    sget-object v0, Ll28/v;->B:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v0, 0x2

    invoke-static {v0}, Ll28/v;->C(I)Z

    new-instance v0, Ll19/l2;

    sget-object v1, Ll09/ks;->CH:Ll09/ks;

    const/4 v2, 0x1

    if-eq v3, v1, :cond_4

    const/4 v2, 0x0

    :cond_4
    invoke-direct {v0, v2, v4}, Ll19/l2;-><init>(ZLl19/b45;)V

    return-object v0
.end method
