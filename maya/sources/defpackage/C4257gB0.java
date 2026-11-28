package defpackage;

import android.view.KeyEvent;

/* renamed from: gB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4257gB0 {
    public final KeyEvent a;

    public final boolean equals(Object obj) {
        if (obj instanceof C4257gB0) {
            return TX2.b(this.a, ((C4257gB0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.a + ')';
    }
}
