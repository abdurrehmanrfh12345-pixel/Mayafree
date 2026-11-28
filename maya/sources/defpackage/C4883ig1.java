package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* renamed from: ig1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4883ig1 extends EQ {
    public final ConnectivityManager f;
    public final FX g;

    public C4883ig1(Context context, C3773eF2 c3773eF2) {
        super(context, c3773eF2);
        this.f = (ConnectivityManager) this.b.getSystemService("connectivity");
        this.g = new FX(this, 2);
    }

    @Override // defpackage.EQ
    public final Object a() {
        return AbstractC5133jg1.a(this.f);
    }

    @Override // defpackage.EQ
    public final void c() {
        try {
            C7363sb1 m = C7363sb1.m();
            int i = AbstractC5133jg1.a;
            m.getClass();
            AbstractC3129bg1.a(this.f, this.g);
        } catch (IllegalArgumentException unused) {
            C7363sb1 m2 = C7363sb1.m();
            int i2 = AbstractC5133jg1.a;
            m2.getClass();
        } catch (SecurityException unused2) {
            C7363sb1 m3 = C7363sb1.m();
            int i3 = AbstractC5133jg1.a;
            m3.getClass();
        }
    }

    @Override // defpackage.EQ
    public final void d() {
        try {
            C7363sb1 m = C7363sb1.m();
            int i = AbstractC5133jg1.a;
            m.getClass();
            AbstractC2623Zf1.c(this.f, this.g);
        } catch (IllegalArgumentException unused) {
            C7363sb1 m2 = C7363sb1.m();
            int i2 = AbstractC5133jg1.a;
            m2.getClass();
        } catch (SecurityException unused2) {
            C7363sb1 m3 = C7363sb1.m();
            int i3 = AbstractC5133jg1.a;
            m3.getClass();
        }
    }
}
