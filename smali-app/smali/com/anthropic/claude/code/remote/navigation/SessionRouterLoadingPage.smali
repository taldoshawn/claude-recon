.class public final Lcom/anthropic/claude/code/remote/navigation/SessionRouterLoadingPage;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/CodePage;
.implements Lk58/cv;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.SessionRouterLoadingPage\nsessionId\nfromArtifact\nc:V\u00d2\u00d3zZ"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/SessionRouterLoadingPage;->B:Ljava/lang/String;

    iput-boolean p2, p0, Lcom/anthropic/claude/code/remote/navigation/SessionRouterLoadingPage;->C:Z

    return-void
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final XM(Lcom/anthropic/router/model/Destination;)Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
