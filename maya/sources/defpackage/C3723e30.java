package defpackage;

import android.os.Build;

/* renamed from: e30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3723e30 extends AbstractC9062zO2 {
    public final /* synthetic */ C3974f30 b;

    public C3723e30(C3974f30 c3974f30) {
        this.b = c3974f30;
    }

    @Override // defpackage.AbstractC9062zO2
    public final void d(Throwable th) {
        this.b.a.e(th);
    }

    @Override // defpackage.AbstractC9062zO2
    public final void e(C1476Oe2 c1476Oe2) {
        C3974f30 c3974f30 = this.b;
        c3974f30.c = c1476Oe2;
        C1476Oe2 c1476Oe22 = c3974f30.c;
        C4976j30 c4976j30 = c3974f30.a;
        c3974f30.b = new C4526hF2(c1476Oe22, c4976j30.g, c4976j30.i, Build.VERSION.SDK_INT >= 34 ? AbstractC6227o30.a() : EO2.c());
        c3974f30.a.f();
    }
}
