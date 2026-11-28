package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;

/* loaded from: classes.dex */
public final class M31 {
    public final Context a;
    public final WindowManager b;
    public View d;
    public N31 e;
    public WindowManager.LayoutParams f;
    public C0996Jo1 g;
    public int h;
    public final C0021Ae2 c = new C0021Ae2(new C7450sx0(this, 11));
    public String i = "Maya";
    public EnumC0576Fn1 j = EnumC0576Fn1.S;
    public EnumC1719Qn1 k = EnumC1719Qn1.S;
    public C0795Hq0 l = C0795Hq0.e;
    public int m = 190;
    public int n = 190;

    public M31(Context context) {
        this.a = context;
        this.b = (WindowManager) context.getSystemService("window");
    }

    public static void b(WindowManager.LayoutParams layoutParams, int i, int i2) {
        int i3 = layoutParams.x;
        int i4 = i - layoutParams.width;
        if (i4 < 0) {
            i4 = 0;
        }
        layoutParams.x = BU2.l(i3, 0, i4);
        int i5 = layoutParams.y;
        int i6 = i2 - layoutParams.height;
        if (i6 < 0) {
            i6 = 0;
        }
        layoutParams.y = BU2.l(i5, 0, i6);
    }

    public final void a() {
        WindowManager.LayoutParams layoutParams;
        View view = this.d;
        if (view == null || (layoutParams = this.f) == null) {
            return;
        }
        C1727Qp1 f = f();
        int intValue = ((Number) f.N).intValue();
        int intValue2 = ((Number) f.O).intValue();
        C1727Qp1 d = d();
        int intValue3 = ((Number) d.N).intValue();
        int intValue4 = ((Number) d.O).intValue();
        layoutParams.x = ((layoutParams.width - intValue) / 2) + layoutParams.x;
        layoutParams.y = ((layoutParams.height - intValue2) / 2) + layoutParams.y;
        layoutParams.width = intValue;
        layoutParams.height = intValue2;
        b(layoutParams, intValue3, intValue4);
        try {
            this.b.updateViewLayout(view, layoutParams);
            ((SharedPreferences) this.c.getValue()).edit().putInt("orb_x", layoutParams.x).putInt("orb_y", layoutParams.y).apply();
        } catch (Exception unused) {
        }
    }

    public final void c() {
        C0996Jo1 c0996Jo1 = this.g;
        if (c0996Jo1 != null) {
            c0996Jo1.b();
        }
        this.e = null;
        View view = this.d;
        if (view != null) {
            try {
                this.b.removeView(view);
            } catch (Exception unused) {
            }
        }
        this.d = null;
        this.f = null;
    }

    public final C1727Qp1 d() {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        int i = Build.VERSION.SDK_INT;
        WindowManager windowManager = this.b;
        if (i >= 30) {
            currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            bounds = currentWindowMetrics.getBounds();
            return new C1727Qp1(Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height()));
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return new C1727Qp1(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    public final void e(int i, String str) {
        View view;
        if (this.d == null) {
            Context context = this.a;
            if (Settings.canDrawOverlays(context)) {
                this.h = i;
                this.i = str;
                C0996Jo1 c0996Jo1 = this.g;
                if (c0996Jo1 != null) {
                    view = c0996Jo1.e;
                    this.e = null;
                } else {
                    N31 n31 = new N31(context);
                    n31.setAccent(i);
                    n31.setTitle(str);
                    n31.setStyle(this.j);
                    n31.setTheme(this.k);
                    n31.setHudLook(this.l);
                    this.e = n31;
                    view = n31;
                }
                C1727Qp1 f = f();
                int intValue = ((Number) f.N).intValue();
                int intValue2 = ((Number) f.O).intValue();
                C1727Qp1 d = d();
                int intValue3 = ((Number) d.N).intValue();
                int intValue4 = ((Number) d.O).intValue();
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(intValue, intValue2, 2038, 264, -3);
                layoutParams.gravity = 8388659;
                C0021Ae2 c0021Ae2 = this.c;
                layoutParams.x = ((SharedPreferences) c0021Ae2.getValue()).getInt("orb_x", (intValue3 - intValue) / 2);
                layoutParams.y = ((SharedPreferences) c0021Ae2.getValue()).getInt("orb_y", (intValue4 - intValue2) / 2);
                b(layoutParams, intValue3, intValue4);
                view.setOnTouchListener(new L31(this, view, layoutParams));
                try {
                    this.b.addView(view, layoutParams);
                    this.d = view;
                    this.f = layoutParams;
                    if (c0996Jo1 != null && !c0996Jo1.n) {
                        c0996Jo1.n = true;
                        c0996Jo1.c.g();
                        c0996Jo1.j.post(c0996Jo1.o);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final C1727Qp1 f() {
        float f = this.a.getResources().getDisplayMetrics().density;
        if (this.g != null) {
            int i = (int) (this.n * f);
            return new C1727Qp1(Integer.valueOf(i), Integer.valueOf((int) (i * 1.8181819f)));
        }
        int i2 = (int) (this.m * f);
        return new C1727Qp1(Integer.valueOf(i2), Integer.valueOf(i2));
    }
}
