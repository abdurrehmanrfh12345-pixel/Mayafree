package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class L31 implements View.OnTouchListener {
    public final View N;
    public final WindowManager.LayoutParams O;
    public final int P;
    public int Q;
    public int R;
    public float S;
    public float T;
    public boolean U;
    public final /* synthetic */ M31 V;

    public L31(M31 m31, View view, WindowManager.LayoutParams layoutParams) {
        this.V = m31;
        this.N = view;
        this.O = layoutParams;
        this.P = ViewConfiguration.get(m31.a).getScaledTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        WindowManager.LayoutParams layoutParams = this.O;
        if (action == 0) {
            this.Q = layoutParams.x;
            this.R = layoutParams.y;
            this.S = motionEvent.getRawX();
            this.T = motionEvent.getRawY();
            this.U = false;
            return true;
        }
        View view2 = this.N;
        M31 m31 = this.V;
        if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX() - this.S;
                float rawY = motionEvent.getRawY() - this.T;
                if (!this.U) {
                    float abs = Math.abs(rawX);
                    float f = this.P;
                    if (abs > f || Math.abs(rawY) > f) {
                        this.U = true;
                    }
                }
                if (this.U) {
                    C1727Qp1 d = m31.d();
                    int intValue = ((Number) d.N).intValue();
                    int intValue2 = ((Number) d.O).intValue();
                    layoutParams.x = this.Q + ((int) rawX);
                    layoutParams.y = this.R + ((int) rawY);
                    M31.b(layoutParams, intValue, intValue2);
                    try {
                        m31.b.updateViewLayout(view2, layoutParams);
                    } catch (Exception unused) {
                    }
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (this.U) {
            ((SharedPreferences) m31.c.getValue()).edit().putInt("orb_x", layoutParams.x).putInt("orb_y", layoutParams.y).apply();
        } else if (motionEvent.getAction() == 1) {
            view2.performClick();
            C0996Jo1 c0996Jo1 = m31.g;
            if (c0996Jo1 != null) {
                c0996Jo1.f.v = true;
            }
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            Context context = m31.a;
            context.startService(new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.TOGGLE_MIC"));
        }
        return true;
    }
}
