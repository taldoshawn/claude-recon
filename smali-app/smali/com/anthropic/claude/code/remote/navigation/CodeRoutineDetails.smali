.class public final Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeRoutineDetails\ntriggerId\nentryPoint\nbesideItsChat\nc:V\u00ee\u00efk0MzZ"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Lc70/ld;

.field public final D:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc70/ld;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;->C:Lc70/ld;

    iput-boolean p3, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;->D:Z

    return-void
.end method

.method public static B38(Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;Ljava/lang/String;ZI)Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;
    .locals 2

    and-int/lit8 v0, p3, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;->B:Ljava/lang/String;

    :cond_0
    iget-object v1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;->C:Lc70/ld;

    and-int/lit8 v0, p3, 0x4

    if-eqz v0, :cond_1

    iget-boolean p2, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;->D:Z

    :cond_1
    new-instance v0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;

    invoke-direct {v0, p1, v1, p2}, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;-><init>(Ljava/lang/String;Lc70/ld;Z)V

    return-object v0
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;

    sget-object v0, Lc70/ld;->CG:Lc70/ld;

    return-object v0
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final SD()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final T7(Z)Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-static {p0, v0, p1, v1}, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;->B38(Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;Ljava/lang/String;ZI)Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;

    move-result-object v0

    return-object v0
.end method

.method public final VT()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;->D:Z

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRoutineDetails;->B:Ljava/lang/String;

    invoke-static {p0}, Lk32/fq;->B(Ljava/lang/String;)Lk32/fq;

    move-result-object v0

    return-object v0
.end method
