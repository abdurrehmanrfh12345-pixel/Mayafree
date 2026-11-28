package defpackage;

import android.graphics.Insets;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class TD2 extends WindowInsetsAnimation$Callback {
    public final RunnableC0199Bx0 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public TD2(RunnableC0199Bx0 runnableC0199Bx0) {
        super(runnableC0199Bx0.O);
        this.d = new HashMap();
        this.a = runnableC0199Bx0;
    }

    public final WD2 a(WindowInsetsAnimation windowInsetsAnimation) {
        WD2 wd2 = (WD2) this.d.get(windowInsetsAnimation);
        if (wd2 == null) {
            wd2 = new WD2(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                wd2.a = new UD2(windowInsetsAnimation);
            }
            this.d.put(windowInsetsAnimation, wd2);
        }
        return wd2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        RunnableC0199Bx0 runnableC0199Bx0 = this.a;
        a(windowInsetsAnimation);
        runnableC0199Bx0.Q = true;
        runnableC0199Bx0.R = true;
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation k = AbstractC3908en1.k(list.get(size));
            WD2 a = a(k);
            fraction = k.getFraction();
            a.a.c(fraction);
            this.c.add(a);
        }
        RunnableC0199Bx0 runnableC0199Bx0 = this.a;
        C5523lE2 c = C5523lE2.c(null, windowInsets);
        C6273oE2 c6273oE2 = runnableC0199Bx0.P;
        C6273oE2.a(c6273oE2, c);
        if (c6273oE2.s) {
            c = C5523lE2.b;
        }
        return c.b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        RunnableC0199Bx0 runnableC0199Bx0 = this.a;
        a(windowInsetsAnimation);
        lowerBound = bounds.getLowerBound();
        C0095Ax0 c = C0095Ax0.c(lowerBound);
        upperBound = bounds.getUpperBound();
        C0095Ax0 c2 = C0095Ax0.c(upperBound);
        runnableC0199Bx0.Q = false;
        AbstractC3908en1.p();
        return AbstractC3908en1.i(c.d(), c2.d());
    }
}
