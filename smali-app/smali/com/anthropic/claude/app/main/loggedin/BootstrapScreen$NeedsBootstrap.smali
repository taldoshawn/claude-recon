.class public final Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "NeedsBootstrap"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.main.loggedin.BootstrapScreen.NeedsBootstrap\norganizationId\nageSignalsResult\nC:V\u00de?\u00dd:M"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Lc67/p;

.field public CF:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc67/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->C:Lc67/p;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    const/4 v0, 0x0

    iput-object v0, p1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->CF:Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method public final GW()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->CF:Ljava/lang/String;

    return-object v0
.end method

.method public final KV()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->B:Ljava/lang/String;

    return-object v0
.end method

.method public final R1()Lc67/p;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->C:Lc67/p;

    return-object v0
.end method

.method public final WS(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->CF:Ljava/lang/String;

    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v2, 0x1

    if-ne p0, p1, :cond_0

    return v2

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    const/4 v3, 0x0

    if-nez v0, :cond_1

    return v3

    :cond_1
    check-cast p1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->B:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->B:Ljava/lang/String;

    if-nez v0, :cond_3

    const/4 v0, 0x1

    if-eqz v1, :cond_4

    :cond_2
    const/4 v0, 0x0

    goto :goto_0

    :cond_3
    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_4
    :goto_0
    if-nez v0, :cond_5

    return v3

    :cond_5
    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->C:Lc67/p;

    iget-object v1, p1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->C:Lc67/p;

    if-eq v0, v1, :cond_6

    return v3

    :cond_6
    return v2
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->B:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    :cond_0
    mul-int/lit8 v0, v1, 0x1f

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->C:Lc67/p;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method
