package defpackage;

import android.os.SystemClock;

/* renamed from: js2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5182js2 {
    public final /* synthetic */ int a;

    public final long a() {
        switch (this.a) {
            case 0:
                return SystemClock.elapsedRealtime();
            default:
                return System.currentTimeMillis();
        }
    }
}
