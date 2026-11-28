package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* renamed from: jE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5022jE2 {
    public static final C5523lE2 b;
    public final C5523lE2 a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 30 ? new C2767aE2() : i >= 29 ? new ZD2() : new YD2()).b().a.a().a.b().a.c();
    }

    public C5022jE2(C5523lE2 c5523lE2) {
        this.a = c5523lE2;
    }

    public C5523lE2 a() {
        return this.a;
    }

    public C5523lE2 b() {
        return this.a;
    }

    public C5523lE2 c() {
        return this.a;
    }

    public void d(View view) {
    }

    public C8099vY e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5022jE2)) {
            return false;
        }
        C5022jE2 c5022jE2 = (C5022jE2) obj;
        return o() == c5022jE2.o() && n() == c5022jE2.n() && Objects.equals(k(), c5022jE2.k()) && Objects.equals(i(), c5022jE2.i()) && Objects.equals(e(), c5022jE2.e());
    }

    public C0095Ax0 f(int i) {
        return C0095Ax0.e;
    }

    public C0095Ax0 g(int i) {
        if ((i & 8) == 0) {
            return C0095Ax0.e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public C0095Ax0 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public C0095Ax0 i() {
        return C0095Ax0.e;
    }

    public C0095Ax0 j() {
        return k();
    }

    public C0095Ax0 k() {
        return C0095Ax0.e;
    }

    public C0095Ax0 l() {
        return k();
    }

    public C5523lE2 m(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i) {
        return true;
    }

    public void q(C0095Ax0[] c0095Ax0Arr) {
    }

    public void r(C5523lE2 c5523lE2) {
    }

    public void s(C0095Ax0 c0095Ax0) {
    }
}
