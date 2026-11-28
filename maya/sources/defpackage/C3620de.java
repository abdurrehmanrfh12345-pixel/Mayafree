package defpackage;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* renamed from: de, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3620de {
    public static final C3620de a = new Object();

    public final void a(C7032rH0 c7032rH0, C8900yk2 c8900yk2, HandwritingGesture handwritingGesture, InterfaceC5194jv2 interfaceC5194jv2, Executor executor, IntConsumer intConsumer, InterfaceC0543Ff0 interfaceC0543Ff0) {
        int i = c7032rH0 != null ? C0051Am0.a.i(c7032rH0, handwritingGesture, c8900yk2, interfaceC5194jv2, interfaceC0543Ff0) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new RunnableC3369ce(intConsumer, i, 0));
        } else {
            intConsumer.accept(i);
        }
    }

    public final boolean b(C7032rH0 c7032rH0, C8900yk2 c8900yk2, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (c7032rH0 != null) {
            return C0051Am0.a.A(c7032rH0, previewableHandwritingGesture, c8900yk2, cancellationSignal);
        }
        return false;
    }
}
