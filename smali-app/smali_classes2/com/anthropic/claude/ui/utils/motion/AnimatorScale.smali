.class final Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj6/x;


# static fields
.field public static final CF:Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;

.field public static final CG:Lh9/cf;

.field private static final listener:Landroid/animation/ValueAnimator$DurationScaleChangeListener;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;->CF:Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;

    new-instance v0, Lh9/cf;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lh9/cf;-><init>(I)V

    sput-object v0, Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;->CG:Lh9/cf;

    new-instance v0, Lcom/anthropic/claude/ui/utils/motion/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;->listener:Landroid/animation/ValueAnimator$DurationScaleChangeListener;

    invoke-static {v0}, Lb6/c;->X(Lcom/anthropic/claude/ui/utils/motion/b;)V

    return-void
.end method


# virtual methods
.method public final B4(Lp58/j;)Lp58/k;
    .locals 1

    invoke-static {p0, p1}, Lm90/jm;->B6(Lp58/h;Lp58/j;)Lp58/k;

    move-result-object v0

    return-object v0
.end method

.method public final BC(Ljava/lang/Object;Lp69/j;)Ljava/lang/Object;
    .locals 1

    invoke-interface {p2, p1, p0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final BH()F
    .locals 2

    sget-object v0, Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;->CG:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    invoke-static {}, Lb6/c;->B()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v1, v0, v1

    if-ltz v1, :cond_0

    return v0

    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    return v0
.end method

.method public final BV(Lp58/k;)Lp58/k;
    .locals 1

    invoke-static {p0, p1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    return-object v0
.end method

.method public final F0(Lp58/j;)Lp58/h;
    .locals 1

    invoke-static {p0, p1}, Lm90/jm;->V(Lp58/h;Lp58/j;)Lp58/h;

    move-result-object v0

    return-object v0
.end method
