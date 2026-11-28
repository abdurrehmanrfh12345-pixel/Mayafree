package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.getmaya.android.R;
import java.util.Iterator;

/* renamed from: ja, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC5107ja implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public /* synthetic */ ViewOnAttachStateChangeListenerC5107ja(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.N) {
            case 0:
                C7357sa c7357sa = (C7357sa) this.O;
                AccessibilityManager accessibilityManager = c7357sa.g;
                accessibilityManager.addAccessibilityStateChangeListener(c7357sa.i);
                accessibilityManager.addTouchExplorationStateChangeListener(c7357sa.j);
                return;
            case 1:
            case 2:
            case 3:
            default:
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z;
        switch (this.N) {
            case 0:
                C7357sa c7357sa = (C7357sa) this.O;
                c7357sa.l.removeCallbacks(c7357sa.K);
                AccessibilityManager accessibilityManager = c7357sa.g;
                accessibilityManager.removeAccessibilityStateChangeListener(c7357sa.i);
                accessibilityManager.removeTouchExplorationStateChangeListener(c7357sa.j);
                return;
            case 1:
                RB rb = (RB) this.O;
                ViewTreeObserver viewTreeObserver = rb.l0;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        rb.l0 = view.getViewTreeObserver();
                    }
                    rb.l0.removeGlobalOnLayoutListener(rb.W);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 2:
                H82 h82 = (H82) this.O;
                ViewTreeObserver viewTreeObserver2 = h82.c0;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        h82.c0 = view.getViewTreeObserver();
                    }
                    h82.c0.removeGlobalOnLayoutListener(h82.W);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 3:
                L l = (L) this.O;
                Iterator it = XT1.h(l.getParent(), C6695pv2.V).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            Object tag = ((View) obj).getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    return;
                }
                l.d();
                return;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((InterfaceC1974Sz0) this.O).g(null);
                return;
        }
    }
}
