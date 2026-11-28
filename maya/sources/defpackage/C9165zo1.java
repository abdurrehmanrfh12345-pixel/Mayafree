package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* renamed from: zo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9165zo1 {
    public final C0164Bo1 a;

    public C9165zo1(int i, Surface surface) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.a = new C0164Bo1(new OutputConfiguration(i, surface));
        } else if (i2 >= 28) {
            this.a = new C0164Bo1(new C0268Co1(new OutputConfiguration(i, surface)));
        } else {
            this.a = new C0164Bo1(new C0060Ao1(new OutputConfiguration(i, surface)));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9165zo1)) {
            return false;
        }
        return this.a.equals(((C9165zo1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C9165zo1(C0164Bo1 c0164Bo1) {
        this.a = c0164Bo1;
    }
}
