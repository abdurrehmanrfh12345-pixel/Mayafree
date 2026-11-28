package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.getmaya.android.R;
import java.lang.reflect.Field;

/* renamed from: a91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2746a91 {
    public final Context a;
    public final P81 b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public boolean h;
    public InterfaceC4752i91 i;
    public X81 j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final Y81 l = new Y81(this);

    public C2746a91(int i, int i2, P81 p81, Context context, View view, boolean z) {
        this.a = context;
        this.b = p81;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final X81 a() {
        X81 h82;
        if (this.j == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            Z81.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                h82 = new RB(this.a, this.f, this.d, this.e, this.c);
            } else {
                View view = this.f;
                int i = this.e;
                boolean z = this.c;
                Context context2 = this.a;
                h82 = new H82(this.d, i, this.b, context2, view, z);
            }
            h82.l(this.b);
            h82.r(this.l);
            h82.n(this.f);
            h82.c(this.i);
            h82.o(this.h);
            h82.p(this.g);
            this.j = h82;
        }
        return this.j;
    }

    public final boolean b() {
        X81 x81 = this.j;
        return x81 != null && x81.k();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        X81 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.g;
            View view = this.f;
            Field field = AbstractC3941ev2.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.f.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.N = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.a();
    }
}
