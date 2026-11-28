package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class l13 implements InterfaceC4219g13 {
    public final C6271oE0 a;
    public final C6271oE0 b;
    public final C3968f13 c;

    public l13(Context context, C3968f13 c3968f13) {
        this.c = c3968f13;
        C2932au c2932au = C2932au.e;
        C2556Yo2.b(context);
        C0556Fi1 c = C2556Yo2.a().c(c2932au);
        if (C2932au.d.contains(new C7230s40("json"))) {
            this.a = new C6271oE0(new PV2(c, 2));
        }
        this.b = new C6271oE0(new PV2(c, 3));
    }

    @Override // defpackage.InterfaceC4219g13
    public final void a(C3874ef c3874ef) {
        C3968f13 c3968f13 = this.c;
        int i = c3968f13.c;
        EnumC7763uC1 enumC7763uC1 = EnumC7763uC1.O;
        EnumC7763uC1 enumC7763uC12 = EnumC7763uC1.N;
        int i2 = c3968f13.c;
        if (i != 0) {
            ((C2452Xo2) this.b.get()).a(c3874ef.O != 0 ? new C4149fl(c3874ef.r(i2), enumC7763uC12) : new C4149fl(c3874ef.r(i2), enumC7763uC1));
            return;
        }
        C6271oE0 c6271oE0 = this.a;
        if (c6271oE0 != null) {
            ((C2452Xo2) c6271oE0.get()).a(c3874ef.O != 0 ? new C4149fl(c3874ef.r(i2), enumC7763uC12) : new C4149fl(c3874ef.r(i2), enumC7763uC1));
        }
    }
}
