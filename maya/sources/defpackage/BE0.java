package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.List;

/* loaded from: classes.dex */
public final class BE0 implements InterfaceC5024jF0 {
    public final C8520xE0 a;
    public final C4524hF0 b;
    public final int c;
    public final /* synthetic */ C4524hF0 d;
    public final /* synthetic */ QE0 e;
    public final /* synthetic */ boolean f = true;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ long j;

    public BE0(C8520xE0 c8520xE0, C4524hF0 c4524hF0, int i, QE0 qe0, boolean z, int i2, int i3, long j) {
        this.d = c4524hF0;
        this.e = qe0;
        this.g = z;
        this.h = i2;
        this.i = i3;
        this.j = j;
        this.a = c8520xE0;
        this.b = c4524hF0;
        this.c = i;
    }

    public final FE0 a(int i, int i2, int i3, int i4, long j) {
        int j2;
        C8520xE0 c8520xE0 = this.a;
        Object key = c8520xE0.getKey(i);
        Object g = c8520xE0.b.g(i);
        List b = this.b.b(i, j);
        if (JQ.g(j)) {
            j2 = JQ.k(j);
        } else {
            if (!JQ.f(j)) {
                throw new IllegalArgumentException("does not have fixed height".toString());
            }
            j2 = JQ.j(j);
        }
        int i5 = j2;
        HD0 layoutDirection = this.d.O.getLayoutDirection();
        a aVar = this.e.k;
        return new FE0(i, key, this.f, i5, i4, this.g, layoutDirection, this.h, this.i, b, this.j, g, aVar, j, i2, i3);
    }
}
