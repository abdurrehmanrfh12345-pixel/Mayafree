package defpackage;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.lang.reflect.Field;

/* renamed from: wJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC8290wJ0 implements View.OnTouchListener {
    public static final int e0 = ViewConfiguration.getTapTimeout();
    public final C0666Gk N;
    public final AccelerateInterpolator O;
    public final View P;
    public RunnableC3353ca Q;
    public final float[] R;
    public final float[] S;
    public final int T;
    public final int U;
    public final float[] V;
    public final float[] W;
    public final float[] X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final ListView d0;

    /* JADX WARN: Type inference failed for: r1v0, types: [Gk, java.lang.Object] */
    public ViewOnTouchListenerC8290wJ0(ListView listView) {
        ?? obj = new Object();
        obj.e = Long.MIN_VALUE;
        obj.g = -1L;
        obj.f = 0L;
        this.N = obj;
        this.O = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.R = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.S = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.V = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.W = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.X = fArr5;
        this.P = listView;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.T = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.U = e0;
        obj.a = 500;
        obj.b = 500;
        this.d0 = listView;
    }

    public static float b(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(int i, float f, float f2, float f3) {
        float f4;
        float interpolation;
        float b = b(this.R[i] * f2, 0.0f, this.S[i]);
        float c = c(f2 - f, b) - c(f, b);
        AccelerateInterpolator accelerateInterpolator = this.O;
        if (c < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-c);
        } else {
            if (c <= 0.0f) {
                f4 = 0.0f;
                if (f4 != 0.0f) {
                    return 0.0f;
                }
                float f5 = this.V[i];
                float f6 = this.W[i];
                float f7 = this.X[i];
                float f8 = f5 * f3;
                return f4 > 0.0f ? b(f4 * f8, f6, f7) : -b((-f4) * f8, f6, f7);
            }
            interpolation = accelerateInterpolator.getInterpolation(c);
        }
        f4 = b(interpolation, -1.0f, 1.0f);
        if (f4 != 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.T;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.b0 && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    public final void d() {
        int i = 0;
        if (this.Z) {
            this.b0 = false;
            return;
        }
        C0666Gk c0666Gk = this.N;
        c0666Gk.getClass();
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (currentAnimationTimeMillis - c0666Gk.e);
        int i3 = c0666Gk.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        c0666Gk.i = i;
        c0666Gk.h = c0666Gk.a(currentAnimationTimeMillis);
        c0666Gk.g = currentAnimationTimeMillis;
    }

    public final boolean e() {
        ListView listView;
        int count;
        C0666Gk c0666Gk = this.N;
        float f = c0666Gk.d;
        int abs = (int) (f / Math.abs(f));
        Math.abs(c0666Gk.c);
        if (abs == 0 || (count = (listView = this.d0).getCount()) == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i = firstVisiblePosition + childCount;
        if (abs > 0) {
            if (i >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (abs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r1 != 3) goto L29;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        int i2 = 1;
        if (!this.c0) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            d();
            return false;
        }
        this.a0 = true;
        this.Y = false;
        float x = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.P;
        float a = a(0, x, width, view2.getWidth());
        float a2 = a(1, motionEvent.getY(), view.getHeight(), view2.getHeight());
        C0666Gk c0666Gk = this.N;
        c0666Gk.c = a;
        c0666Gk.d = a2;
        if (!this.b0 && e()) {
            if (this.Q == null) {
                this.Q = new RunnableC3353ca(this, i2);
            }
            this.b0 = true;
            this.Z = true;
            if (this.Y || (i = this.U) <= 0) {
                this.Q.run();
            } else {
                RunnableC3353ca runnableC3353ca = this.Q;
                long j = i;
                Field field = AbstractC3941ev2.a;
                view2.postOnAnimationDelayed(runnableC3353ca, j);
            }
            this.Y = true;
        }
        return false;
    }
}
