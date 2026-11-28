package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: dj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3642dj1 {
    public final Runnable a;
    public final C3886ei b = new C3886ei();
    public AbstractC2219Vi1 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public C3642dj1(Runnable runnable) {
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.d = i >= 34 ? C2890aj1.a.a(new C2323Wi1(this, 0), new C2323Wi1(this, 1), new C2427Xi1(this, 0), new C2427Xi1(this, 1)) : C2531Yi1.a.a(new C2427Xi1(this, 2));
        }
    }

    public final void a(InterfaceC9036zI0 interfaceC9036zI0, AbstractC2219Vi1 abstractC2219Vi1) {
        BI0 f = interfaceC9036zI0.f();
        if (f.d == EnumC6037nI0.N) {
            return;
        }
        abstractC2219Vi1.b.add(new C3141bj1(this, f, abstractC2219Vi1));
        f();
        abstractC2219Vi1.c = new T9(0, this, C3642dj1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 7);
    }

    public final C3391cj1 b(AbstractC2219Vi1 abstractC2219Vi1) {
        this.b.h(abstractC2219Vi1);
        C3391cj1 c3391cj1 = new C3391cj1(this, abstractC2219Vi1);
        abstractC2219Vi1.b.add(c3391cj1);
        f();
        abstractC2219Vi1.c = new T9(0, this, C3642dj1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 8);
        return c3391cj1;
    }

    public final void c() {
        Object obj;
        if (this.c == null) {
            C3886ei c3886ei = this.b;
            ListIterator<E> listIterator = c3886ei.listIterator(c3886ei.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                } else {
                    obj = listIterator.previous();
                    if (((AbstractC2219Vi1) obj).a) {
                        break;
                    }
                }
            }
        }
        this.c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void d() {
        AbstractC2219Vi1 abstractC2219Vi1;
        AbstractC2219Vi1 abstractC2219Vi12 = this.c;
        if (abstractC2219Vi12 == null) {
            C3886ei c3886ei = this.b;
            ListIterator listIterator = c3886ei.listIterator(c3886ei.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC2219Vi1 = 0;
                    break;
                } else {
                    abstractC2219Vi1 = listIterator.previous();
                    if (((AbstractC2219Vi1) abstractC2219Vi1).a) {
                        break;
                    }
                }
            }
            abstractC2219Vi12 = abstractC2219Vi1;
        }
        this.c = null;
        if (abstractC2219Vi12 != null) {
            abstractC2219Vi12.a();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        OnBackInvokedCallback onBackInvokedCallback = this.d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        C2531Yi1 c2531Yi1 = C2531Yi1.a;
        if (z && !this.f) {
            c2531Yi1.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            c2531Yi1.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void f() {
        boolean z = this.g;
        C3886ei c3886ei = this.b;
        boolean z2 = false;
        if (!(c3886ei instanceof Collection) || !c3886ei.isEmpty()) {
            Iterator it = c3886ei.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((AbstractC2219Vi1) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        e(z2);
    }
}
