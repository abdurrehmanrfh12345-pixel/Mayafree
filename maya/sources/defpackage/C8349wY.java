package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.Size;
import android.view.Display;
import java.util.Locale;

/* renamed from: wY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8349wY {
    public static final Size e = new Size(1920, 1080);
    public static final Size f = new Size(320, 240);
    public static final Size g = new Size(640, 480);
    public static final Object h = new Object();
    public static volatile C8349wY i;
    public final DisplayManager a;
    public volatile Size b = null;
    public final C0123Be0 c = new C0123Be0(14);
    public final C4804iM1 d = new C4804iM1(22);

    public C8349wY(Context context) {
        this.a = (DisplayManager) context.getSystemService("display");
    }

    public static C8349wY b(Context context) {
        if (i == null) {
            synchronized (h) {
                try {
                    if (i == null) {
                        i = new C8349wY(context);
                    }
                } finally {
                }
            }
        }
        return i;
    }

    public static Display d(Display[] displayArr, boolean z) {
        Display display = null;
        int i2 = -1;
        for (Display display2 : displayArr) {
            if (!z || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i3 = point.x * point.y;
                if (i3 > i2) {
                    display = display2;
                    i2 = i3;
                }
            }
        }
        return display;
    }

    public final Size a() {
        Size c;
        Point point = new Point();
        c(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        Size size2 = AbstractC6716q02.a;
        if (size.getHeight() * size.getWidth() < AbstractC6716q02.a(f)) {
            size = ((C6970r12) this.d.O) != null ? (Size) C6970r12.a.get(Build.MODEL.toUpperCase(Locale.US)) : null;
            if (size == null) {
                size = g;
            }
        }
        if (size.getHeight() > size.getWidth()) {
            size = new Size(size.getHeight(), size.getWidth());
        }
        int height = size.getHeight() * size.getWidth();
        Size size3 = e;
        if (height > size3.getHeight() * size3.getWidth()) {
            size = size3;
        }
        return (((I60) this.c.O) == null || (c = I60.c(1)) == null) ? size : c.getHeight() * c.getWidth() > size.getHeight() * size.getWidth() ? c : size;
    }

    public final Display c(boolean z) {
        Display[] displays = this.a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display d = d(displays, z);
        if (d == null && z) {
            d = d(displays, false);
        }
        if (d != null) {
            return d;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    public final Size e() {
        if (this.b != null) {
            return this.b;
        }
        this.b = a();
        return this.b;
    }
}
