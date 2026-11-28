package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import android.view.inputmethod.ExtractedText;

/* loaded from: classes.dex */
public abstract class GX2 {
    public static final Integer a(int i) {
        return new Integer(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Activity activity, EnumC5787mI0 enumC5787mI0) {
        if (activity instanceof InterfaceC9036zI0) {
            BI0 f = ((InterfaceC9036zI0) activity).f();
            if (f instanceof BI0) {
                f.d(enumC5787mI0);
            }
        }
    }

    public static void c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            AJ1.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new AJ1());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new BJ1(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static final ExtractedText d(C0669Gk2 c0669Gk2) {
        ExtractedText extractedText = new ExtractedText();
        String str = c0669Gk2.a.N;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = c0669Gk2.b;
        extractedText.selectionStart = C4904il2.e(j);
        extractedText.selectionEnd = C4904il2.d(j);
        extractedText.flags = !AbstractC1564Pa2.y(c0669Gk2.a.N, '\n') ? 1 : 0;
        return extractedText;
    }
}
