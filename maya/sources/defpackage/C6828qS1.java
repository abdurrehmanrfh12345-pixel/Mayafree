package defpackage;

import java.util.ArrayList;
import java.util.Comparator;

/* renamed from: qS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6828qS1 {
    public final long a;
    public final long b;
    public final GD0 c;
    public final boolean d;
    public final WR1 e;
    public final Comparator f;
    public final C7621td1 g;
    public final ArrayList h;
    public int i;
    public int j;
    public int k;

    public C6828qS1(long j, long j2, GD0 gd0, boolean z, WR1 wr1, F10 f10) {
        this.a = j;
        this.b = j2;
        this.c = gd0;
        this.d = z;
        this.e = wr1;
        this.f = f10;
        int i = AbstractC3549dM0.a;
        this.g = new C7621td1(6);
        this.h = new ArrayList();
        this.i = -1;
        this.j = -1;
        this.k = -1;
    }

    public final int a(int i, int i2, int i3) {
        if (i != -1) {
            return i;
        }
        int C = AbstractC8195vw.C(ZY2.f(i2, i3));
        if (C == 0) {
            return this.k - 1;
        }
        if (C == 1) {
            return this.k;
        }
        if (C == 2) {
            return i;
        }
        throw new RuntimeException();
    }
}
