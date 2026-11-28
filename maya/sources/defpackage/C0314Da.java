package defpackage;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;

/* renamed from: Da, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0314Da {
    public static final C0314Da a = new Object();

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        r0 = r0.getValue("android:text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        r0 = r0.getText();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        C8081vT1 c8081vT1;
        C7581tT1 c7581tT1;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        int i = 0;
        while (i < longSparseArray.size()) {
            int i2 = i + 1;
            long keyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse l = M9.l(longSparseArray.get(keyAt));
            if (l != null && value != null && text != null && (c8081vT1 = (C8081vT1) viewOnAttachStateChangeListenerC0522Fa.b().f((int) keyAt)) != null && (c7581tT1 = c8081vT1.a) != null) {
                I0 i0 = (I0) AbstractC2851aZ2.b(c7581tT1.d, AbstractC6082nT1.j);
                if (i0 != null && (interfaceC0543Ff0 = (InterfaceC0543Ff0) i0.b) != null) {
                }
            }
            i = i2;
        }
    }

    public final void b(ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        C7581tT1 c7581tT1;
        String c;
        TranslationRequestValue forText;
        ViewTranslationRequest build;
        for (long j : jArr) {
            C8081vT1 c8081vT1 = (C8081vT1) viewOnAttachStateChangeListenerC0522Fa.b().f((int) j);
            if (c8081vT1 != null && (c7581tT1 = c8081vT1.a) != null) {
                M9.q();
                ViewTranslationRequest.Builder j2 = M9.j(viewOnAttachStateChangeListenerC0522Fa.N.getAutofillId(), c7581tT1.g);
                List list = (List) AbstractC2851aZ2.b(c7581tT1.d, C8581xT1.u);
                if (list != null && (c = FZ2.c(list, "\n", null, 62)) != null) {
                    forText = TranslationRequestValue.forText(new C9119zd(6, c, null));
                    j2.setValue("android:text", forText);
                    build = j2.build();
                    consumer.accept(build);
                }
            }
        }
    }

    public final void c(ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (TX2.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(viewOnAttachStateChangeListenerC0522Fa, longSparseArray);
        } else {
            viewOnAttachStateChangeListenerC0522Fa.N.post(new D7(1, viewOnAttachStateChangeListenerC0522Fa, longSparseArray));
        }
    }
}
