.class public final Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeRoutineHistory\ntriggerId\nentryPoint\nbesideItsChat\nc:V\u00ee\u00efk0MzZ"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Lc70/ld;

.field public final D:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc70/ld;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;->C:Lc70/ld;

    iput-boolean p3, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;->D:Z

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;

    sget-object v0, Lc70/ld;->CG:Lc70/ld;

    return-object v0
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final T7(Z)Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;->B:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;->C:Lc70/ld;

    new-instance v1, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;

    invoke-direct {v1, v0, p0, p1}, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;-><init>(Ljava/lang/String;Lc70/ld;Z)V

    return-object v1
.end method

.method public final VT()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineHistory;->D:Z

    return v0
.end method
