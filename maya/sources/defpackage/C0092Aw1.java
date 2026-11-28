package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* renamed from: Aw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0092Aw1 implements InterfaceC8447ww1 {
    public static final C0092Aw1 a = new Object();

    @Override // defpackage.InterfaceC8447ww1
    public final boolean a() {
        return true;
    }

    @Override // defpackage.InterfaceC8447ww1
    public final InterfaceC8197vw1 b(View view, boolean z, long j, float f, float f2, boolean z2, PW pw, float f3) {
        if (z) {
            return new C8697xw1(new Magnifier(view));
        }
        long f0 = pw.f0(j);
        float B = pw.B(f);
        float B2 = pw.B(f2);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (f0 != 9205357640488583168L) {
            builder.setSize(AbstractC4078fT0.e(C5716m02.d(f0)), AbstractC4078fT0.e(C5716m02.b(f0)));
        }
        if (!Float.isNaN(B)) {
            builder.setCornerRadius(B);
        }
        if (!Float.isNaN(B2)) {
            builder.setElevation(B2);
        }
        if (!Float.isNaN(f3)) {
            builder.setInitialZoom(f3);
        }
        builder.setClippingEnabled(z2);
        return new C8697xw1(builder.build());
    }
}
