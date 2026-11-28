package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* loaded from: classes.dex */
public final class CF0 implements InterfaceC5024jF0 {
    public final AF0 a;
    public final C4524hF0 b;
    public final long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ C4524hF0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ O8 h;
    public final /* synthetic */ C2553Yo i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;
    public final /* synthetic */ JF0 n;

    public CF0(long j, boolean z, AF0 af0, C4524hF0 c4524hF0, int i, int i2, O8 o8, C2553Yo c2553Yo, boolean z2, int i3, int i4, long j2, JF0 jf0) {
        this.d = z;
        this.e = c4524hF0;
        this.f = i;
        this.g = i2;
        this.h = o8;
        this.i = c2553Yo;
        this.j = z2;
        this.k = i3;
        this.l = i4;
        this.m = j2;
        this.n = jf0;
        this.a = af0;
        this.b = c4524hF0;
        this.c = I03.b(z ? JQ.i(j) : Integer.MAX_VALUE, z ? Reader.READ_DONE : JQ.h(j), 5);
    }

    public final EF0 a(int i, long j) {
        AF0 af0 = this.a;
        Object key = af0.getKey(i);
        Object g = af0.b.g(i);
        List b = this.b.b(i, j);
        int i2 = i == this.f + (-1) ? 0 : this.g;
        return new EF0(i, b, this.d, this.h, this.i, this.e.O.getLayoutDirection(), this.j, this.k, this.l, i2, this.m, key, g, this.n.n, j);
    }
}
