package defpackage;

import android.widget.Magnifier;

/* renamed from: xw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C8697xw1 implements InterfaceC8197vw1 {
    public final Magnifier a;

    public C8697xw1(Magnifier magnifier) {
        this.a = magnifier;
    }

    @Override // defpackage.InterfaceC8197vw1
    public void a(float f, long j, long j2) {
        this.a.show(C7891ui1.e(j), C7891ui1.f(j));
    }

    public final void b() {
        this.a.dismiss();
    }

    public final long c() {
        return OX2.a(this.a.getWidth(), this.a.getHeight());
    }

    public final void d() {
        this.a.update();
    }
}
