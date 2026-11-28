package defpackage;

import java.util.List;

/* renamed from: Xj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2432Xj2 {
    public final C9119zd a;
    public final C6655pl2 b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final PW g;
    public final InterfaceC0119Bd0 h;
    public final List i;
    public C6484p5 j;
    public HD0 k;

    public C2432Xj2(C9119zd c9119zd, C6655pl2 c6655pl2, int i, int i2, boolean z, int i3, PW pw, InterfaceC0119Bd0 interfaceC0119Bd0, List list) {
        this.a = c9119zd;
        this.b = c6655pl2;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = pw;
        this.h = interfaceC0119Bd0;
        this.i = list;
        if (i <= 0) {
            throw new IllegalArgumentException("no maxLines".toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("no minLines".toString());
        }
        if (i2 > i) {
            throw new IllegalArgumentException("minLines greater than maxLines".toString());
        }
    }

    public final void a(HD0 hd0) {
        C6484p5 c6484p5 = this.j;
        if (c6484p5 == null || hd0 != this.k || c6484p5.b()) {
            this.k = hd0;
            c6484p5 = new C6484p5(this.a, SO2.i(this.b, hd0), this.i, this.g, this.h);
        }
        this.j = c6484p5;
    }
}
