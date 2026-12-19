.class public final Lcom/anthropic/claude/code/remote/navigation/CodeRoutines;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/CodePage;
.implements Lk58/l;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeRoutines\nentryPoint\nck0M"


# instance fields
.field public final B:Lc70/ld;


# direct methods
.method public constructor <init>(Lc70/ld;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutines;->B:Lc70/ld;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/CodeRoutines;

    sget-object v0, Lc70/ld;->CH:Lc70/ld;

    return-object v0
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 1

    const-class v0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutines;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    return-object v0
.end method
