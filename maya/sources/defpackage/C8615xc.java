package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;

/* renamed from: xc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8615xc implements InterfaceC5194jv2 {
    public final ViewConfiguration a;

    public C8615xc(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // defpackage.InterfaceC5194jv2
    public final float a() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.InterfaceC5194jv2
    public final long b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // defpackage.InterfaceC5194jv2
    public final long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // defpackage.InterfaceC5194jv2
    public final float d() {
        return this.a.getScaledTouchSlop();
    }

    @Override // defpackage.InterfaceC5194jv2
    public final float e() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C8865yc.a.b(this.a);
        }
        return 2.0f;
    }

    @Override // defpackage.InterfaceC5194jv2
    public final float f() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C8865yc.a.a(this.a);
        }
        return 16.0f;
    }
}
