.class public final Lcom/anthropic/claude/code/remote/navigation/CodeSharedSession;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/CodePage;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeSharedSession\nsessionId\nc:V\u00d2\u00d3"


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSharedSession;->B:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSharedSession;->B:Ljava/lang/String;

    invoke-static {p0}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/f5;

    invoke-direct {v1, v0}, Lk32/f5;-><init>(Ljava/lang/String;)V

    return-object v1
.end method
