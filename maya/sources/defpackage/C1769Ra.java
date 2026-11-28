package defpackage;

import android.os.Looper;
import java.util.List;

/* renamed from: Ra, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1769Ra {
    public C2646Zl0 a(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C2646Zl0(AbstractC2901am0.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }

    public int b() {
        return 1073741823;
    }

    public String c() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }
}
