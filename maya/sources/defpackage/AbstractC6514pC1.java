package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* renamed from: pC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6514pC1 {
    public Size a;
    public final FrameLayout b;
    public final CE0 c;
    public boolean d = false;

    public AbstractC6514pC1(FrameLayout frameLayout, CE0 ce0) {
        this.b = frameLayout;
        this.c = ce0;
    }

    public abstract View a();

    public abstract Bitmap b();

    public abstract void c();

    public abstract void d();

    public abstract void e(C5373kd2 c5373kd2, C6958qz c6958qz);

    public final void f() {
        View a = a();
        if (a == null || !this.d) {
            return;
        }
        FrameLayout frameLayout = this.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        CE0 ce0 = this.c;
        ce0.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            size.toString();
            return;
        }
        if (ce0.h()) {
            if (a instanceof TextureView) {
                ((TextureView) a).setTransform(ce0.f());
            } else {
                Display display = a.getDisplay();
                if (!ce0.d || display == null || display.getRotation() == ce0.b) {
                }
                boolean z = ce0.d;
                if (!z) {
                    if ((!z ? ce0.a : -AbstractC6103nY2.c(ce0.b)) != 0) {
                    }
                }
            }
            RectF g = ce0.g(size, layoutDirection);
            a.setPivotX(0.0f);
            a.setPivotY(0.0f);
            a.setScaleX(g.width() / ((Size) ce0.e).getWidth());
            a.setScaleY(g.height() / ((Size) ce0.e).getHeight());
            a.setTranslationX(g.left - a.getLeft());
            a.setTranslationY(g.top - a.getTop());
        }
    }

    public abstract InterfaceFutureC8790yJ0 g();
}
