package defpackage;

import android.os.Build;
import android.view.View;
import com.getmaya.android.R;
import java.util.WeakHashMap;

/* renamed from: oE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6273oE2 {
    public static final WeakHashMap v = new WeakHashMap();
    public final C1257Mc a = C0555Fi0.c(4, "captionBar");
    public final C1257Mc b;
    public final C1257Mc c;
    public final C1257Mc d;
    public final C1257Mc e;
    public final C1257Mc f;
    public final C1257Mc g;
    public final C1257Mc h;
    public final C1257Mc i;
    public final C6937qt2 j;
    public final C0485Eq2 k;
    public final C6937qt2 l;
    public final C6937qt2 m;
    public final C6937qt2 n;
    public final C6937qt2 o;
    public final C6937qt2 p;
    public final C6937qt2 q;
    public final C6937qt2 r;
    public final boolean s;
    public int t;
    public final RunnableC0199Bx0 u;

    public C6273oE2(View view) {
        C1257Mc c = C0555Fi0.c(128, "displayCutout");
        this.b = c;
        C1257Mc c2 = C0555Fi0.c(8, "ime");
        this.c = c2;
        C1257Mc c3 = C0555Fi0.c(32, "mandatorySystemGestures");
        this.d = c3;
        this.e = C0555Fi0.c(2, "navigationBars");
        this.f = C0555Fi0.c(1, "statusBars");
        C1257Mc c4 = C0555Fi0.c(7, "systemBars");
        this.g = c4;
        C1257Mc c5 = C0555Fi0.c(16, "systemGestures");
        this.h = c5;
        C1257Mc c6 = C0555Fi0.c(64, "tappableElement");
        this.i = c6;
        C6937qt2 c6937qt2 = new C6937qt2(new C0615Fx0(0, 0, 0, 0), "waterfall");
        this.j = c6937qt2;
        this.k = new C0485Eq2(new C0485Eq2(c4, c2), c);
        new C0485Eq2(new C0485Eq2(new C0485Eq2(c6, c3), c5), c6937qt2);
        this.l = C0555Fi0.d(4, "captionBarIgnoringVisibility");
        this.m = C0555Fi0.d(2, "navigationBarsIgnoringVisibility");
        this.n = C0555Fi0.d(1, "statusBarsIgnoringVisibility");
        this.o = C0555Fi0.d(7, "systemBarsIgnoringVisibility");
        this.p = C0555Fi0.d(64, "tappableElementIgnoringVisibility");
        this.q = C0555Fi0.d(8, "imeAnimationTarget");
        this.r = C0555Fi0.d(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.s = bool != null ? bool.booleanValue() : true;
        this.u = new RunnableC0199Bx0(this);
    }

    public static void a(C6273oE2 c6273oE2, C5523lE2 c5523lE2) {
        boolean z = false;
        c6273oE2.a.f(c5523lE2, 0);
        c6273oE2.c.f(c5523lE2, 0);
        c6273oE2.b.f(c5523lE2, 0);
        c6273oE2.e.f(c5523lE2, 0);
        c6273oE2.f.f(c5523lE2, 0);
        c6273oE2.g.f(c5523lE2, 0);
        c6273oE2.h.f(c5523lE2, 0);
        c6273oE2.i.f(c5523lE2, 0);
        c6273oE2.d.f(c5523lE2, 0);
        c6273oE2.l.f(AbstractC3082bU2.e(c5523lE2.a.g(4)));
        c6273oE2.m.f(AbstractC3082bU2.e(c5523lE2.a.g(2)));
        c6273oE2.n.f(AbstractC3082bU2.e(c5523lE2.a.g(1)));
        c6273oE2.o.f(AbstractC3082bU2.e(c5523lE2.a.g(7)));
        c6273oE2.p.f(AbstractC3082bU2.e(c5523lE2.a.g(64)));
        C8099vY e = c5523lE2.a.e();
        if (e != null) {
            c6273oE2.j.f(AbstractC3082bU2.e(Build.VERSION.SDK_INT >= 30 ? C0095Ax0.c(AbstractC7849uY.b(e.a)) : C0095Ax0.e));
        }
        synchronized (AbstractC2731a52.b) {
            C1056Kd1 c1056Kd1 = ((C8144vj0) AbstractC2731a52.i.get()).h;
            if (c1056Kd1 != null) {
                if (c1056Kd1.h()) {
                    z = true;
                }
            }
        }
        if (z) {
            AbstractC2731a52.a();
        }
    }
}
