package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;

/* renamed from: xL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8549xL1 extends View {
    public static final int[] S = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] T = new int[0];
    public C7678tr2 N;
    public Boolean O;
    public Long P;
    public WB1 Q;
    public InterfaceC0439Ef0 R;

    private final void setRippleState(boolean z) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.Q;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.P;
        long longValue = currentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || longValue >= 5) {
            int[] iArr = z ? S : T;
            C7678tr2 c7678tr2 = this.N;
            if (c7678tr2 != null) {
                c7678tr2.setState(iArr);
            }
        } else {
            WB1 wb1 = new WB1(this, 3);
            this.Q = wb1;
            postDelayed(wb1, 50L);
        }
        this.P = Long.valueOf(currentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(C8549xL1 c8549xL1) {
        C7678tr2 c7678tr2 = c8549xL1.N;
        if (c7678tr2 != null) {
            c7678tr2.setState(T);
        }
        c8549xL1.Q = null;
    }

    public final void b(SB1 sb1, boolean z, long j, int i, long j2, float f, InterfaceC0439Ef0 interfaceC0439Ef0) {
        if (this.N == null || !Boolean.valueOf(z).equals(this.O)) {
            C7678tr2 c7678tr2 = new C7678tr2(z);
            setBackground(c7678tr2);
            this.N = c7678tr2;
            this.O = Boolean.valueOf(z);
        }
        C7678tr2 c7678tr22 = this.N;
        this.R = interfaceC0439Ef0;
        Integer num = c7678tr22.P;
        if (num == null || num.intValue() != i) {
            c7678tr22.P = Integer.valueOf(i);
            C7428sr2.a.a(c7678tr22, i);
        }
        e(f, j, j2);
        if (z) {
            c7678tr22.setHotspot(C7891ui1.e(sb1.a), C7891ui1.f(sb1.a));
        } else {
            c7678tr22.setHotspot(c7678tr22.getBounds().centerX(), c7678tr22.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.R = null;
        WB1 wb1 = this.Q;
        if (wb1 != null) {
            removeCallbacks(wb1);
            this.Q.run();
        } else {
            C7678tr2 c7678tr2 = this.N;
            if (c7678tr2 != null) {
                c7678tr2.setState(T);
            }
        }
        C7678tr2 c7678tr22 = this.N;
        if (c7678tr22 == null) {
            return;
        }
        c7678tr22.setVisible(false, false);
        unscheduleDrawable(c7678tr22);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(float f, long j, long j2) {
        C7678tr2 c7678tr2 = this.N;
        if (c7678tr2 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            f *= 2;
        }
        long b = ZK.b(BU2.h(f, 1.0f), j2);
        ZK zk = c7678tr2.O;
        if (!(zk == null ? false : ZK.c(zk.a, b))) {
            c7678tr2.O = new ZK(b);
            c7678tr2.setColor(ColorStateList.valueOf(AbstractC5216k03.j(b)));
        }
        Rect rect = new Rect(0, 0, AbstractC4078fT0.e(C5716m02.d(j)), AbstractC4078fT0.e(C5716m02.b(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        c7678tr2.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.R;
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
