package defpackage;

import android.view.View;
import com.getmaya.android.R;
import java.util.Objects;

/* renamed from: Zu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2684Zu2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View$OnUnhandledKeyEventListener, java.lang.Object] */
    public static void a(View view, InterfaceC3440cv2 interfaceC3440cv2) {
        ZY1 zy1 = (ZY1) view.getTag(R.id.tag_unhandled_key_listeners);
        ZY1 zy12 = zy1;
        if (zy1 == null) {
            ZY1 zy13 = new ZY1(0);
            view.setTag(R.id.tag_unhandled_key_listeners, zy13);
            zy12 = zy13;
        }
        Objects.requireNonNull(interfaceC3440cv2);
        ?? obj = new Object();
        zy12.put(interfaceC3440cv2, obj);
        view.addOnUnhandledKeyEventListener(obj);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, InterfaceC3440cv2 interfaceC3440cv2) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        ZY1 zy1 = (ZY1) view.getTag(R.id.tag_unhandled_key_listeners);
        if (zy1 == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) zy1.get(interfaceC3440cv2)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, AbstractC4153fm abstractC4153fm) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
