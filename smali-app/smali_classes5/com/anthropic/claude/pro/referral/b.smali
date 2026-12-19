.class public final Lcom/anthropic/claude/pro/referral/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li68/f;


# static fields
.field public static final B:Lcom/anthropic/claude/pro/referral/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/pro/referral/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/pro/referral/b;->B:Lcom/anthropic/claude/pro/referral/b;

    return-void
.end method


# virtual methods
.method public final B(Li68/g;Lp69/b;Lh9/m;I)V
    .locals 5

    check-cast p3, Lh9/bf;

    const v0, 0x684c804a

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p4, 0x6

    move v1, p4

    if-nez v0, :cond_1

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {p3, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v1, 0x4

    :cond_0
    or-int/2addr v1, p4

    :cond_1
    invoke-static {p3, p2, p4, v1}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p0, p4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/anthropic/claude/pro/referral/GuestPass;->CF:Lcom/anthropic/claude/pro/referral/GuestPass;

    const/4 v1, 0x4

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {v0, v2, v3, p3, v1}, Lg32/s;->K(Ljava/lang/Object;ZLjava/lang/Object;Lh9/m;I)Lh9/cs;

    move-result-object v0

    new-instance v1, Lh75/j6;

    const/16 v2, 0x18

    invoke-direct {v1, v2, p1, p2}, Lh75/j6;-><init>(BLjava/lang/Object;Lp69/b;)V

    const v2, 0x1d6c650a

    invoke-static {v2, v1, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v0, v1, p3, v2}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_0

    :cond_2
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v4, Li63/c;

    move p3, p4

    const/4 p4, 0x4

    invoke-direct/range {v4 .. v9}, Li63/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v4, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method
