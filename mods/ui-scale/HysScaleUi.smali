.class public final Lf/HysScaleUi;
.super Ljava/lang/Object;
.source "HysScaleUi.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static rid(Landroid/app/Activity;Ljava/lang/String;)I
    .locals 3

    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;
    move-result-object v0

    invoke-virtual {p0}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;
    move-result-object v1

    const-string v2, "id"

    invoke-virtual {v0, p1, v2, v1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    move-result v0
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, 0x0

    return v0
.end method

.method public static bind(Landroid/app/Activity;)V
    .locals 9

    :try_start_0
    const-string v0, "toggleScale"

    invoke-static {p0, v0}, Lf/HysScaleUi;->rid(Landroid/app/Activity;Ljava/lang/String;)I
    move-result v0

    if-nez v0, :done

    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;
    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-nez v1, :done

    check-cast v0, Landroid/view/ViewGroup;

    invoke-static {p0}, Lf/HysScale;->pct(Landroid/content/Context;)I
    move-result v1

    const-string v2, "btnScaleM"

    const/16 v3, 0x5a

    if-eq v1, v3, :n1

    const-string v2, "btnScaleS"

    goto :mapped

    :n1
    const/16 v3, 0x6e

    if-eq v1, v3, :n2

    const-string v2, "btnScaleL"

    goto :mapped

    :n2
    const/16 v3, 0x7d

    if-ne v1, v3, :mapped

    const-string v2, "btnScaleXL"

    :mapped
    invoke-static {p0, v2}, Lf/HysScaleUi;->rid(Landroid/app/Activity;Ljava/lang/String;)I
    move-result v1

    new-instance v2, Lf/HysScaleListener;

    invoke-direct {v2, p0}, Lf/HysScaleListener;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I
    move-result v3

    const/4 v4, 0x0

    :loop
    if-ge v4, v3, :end_loop

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;
    move-result-object v5

    if-eqz v5, :next

    instance-of v6, v5, Lcom/google/android/material/button/MaterialButton;

    if-eqz v6, :skip_check

    invoke-virtual {v5}, Landroid/view/View;->getId()I
    move-result v6

    if-eq v6, v1, :skip_check

    move-object v6, v5

    check-cast v6, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v6}, Lcom/google/android/material/button/MaterialButton;->isChecked()Z
    move-result v7

    if-nez v7, :skip_check

    const/4 v7, 0x1

    invoke-virtual {v6, v7}, Lcom/google/android/material/button/MaterialButton;->setChecked(Z)V

    :skip_check
    invoke-virtual {v5, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :next
    add-int/lit8 v4, v4, 0x1

    goto :loop

    :end_loop
    :done
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
