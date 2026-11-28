package defpackage;

/* renamed from: tc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7616tc0 implements InterfaceC8053vM1 {
    public final InterfaceC2421Xh a;
    public final InterfaceC2629Zh b;
    public final float c;
    public final AbstractC2127Ul1 d;
    public final float e;
    public final int f;
    public final int g;
    public final C7116rc0 h;
    public final AbstractC5016jD0 i = C7809uO.W;
    public final AbstractC5016jD0 j = C7809uO.X;
    public final AbstractC5016jD0 k = C7809uO.Y;

    public C7616tc0(InterfaceC2421Xh interfaceC2421Xh, InterfaceC2629Zh interfaceC2629Zh, float f, QT qt, float f2, int i, int i2, C7116rc0 c7116rc0) {
        this.a = interfaceC2421Xh;
        this.b = interfaceC2629Zh;
        this.c = f;
        this.d = qt;
        this.e = f2;
        this.f = i;
        this.g = i2;
        this.h = c7116rc0;
    }

    @Override // defpackage.InterfaceC8053vM1
    public final void c(int i, int[] iArr, int[] iArr2, K61 k61) {
        this.a.i(k61, i, iArr, k61.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.InterfaceC8053vM1
    public final long d(int i, int i2, int i3, boolean z) {
        return AbstractC8553xM1.a(i, i2, i3, z);
    }

    @Override // defpackage.InterfaceC8053vM1
    public final int e(AbstractC8693xv1 abstractC8693xv1) {
        return abstractC8693xv1.l0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7616tc0)) {
            return false;
        }
        C7616tc0 c7616tc0 = (C7616tc0) obj;
        c7616tc0.getClass();
        return TX2.b(this.a, c7616tc0.a) && TX2.b(this.b, c7616tc0.b) && LZ.a(this.c, c7616tc0.c) && TX2.b(this.d, c7616tc0.d) && LZ.a(this.e, c7616tc0.e) && this.f == c7616tc0.f && this.g == c7616tc0.g && TX2.b(this.h, c7616tc0.h);
    }

    @Override // defpackage.InterfaceC8053vM1
    public final int h(AbstractC8693xv1 abstractC8693xv1) {
        return abstractC8693xv1.m0();
    }

    public final int hashCode() {
        return this.h.hashCode() + IB0.d(this.g, IB0.d(this.f, AbstractC3830eU.g(this.e, (this.d.hashCode() + AbstractC3830eU.g(this.c, (this.b.hashCode() + ((this.a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    @Override // defpackage.InterfaceC8053vM1
    public final J61 j(AbstractC8693xv1[] abstractC8693xv1Arr, K61 k61, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return k61.o(i, i2, I30.N, new C7366sc0(iArr2, i3, i4, i5, abstractC8693xv1Arr, this, i2, k61, iArr));
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.a + ", verticalArrangement=" + this.b + ", mainAxisSpacing=" + ((Object) LZ.b(this.c)) + ", crossAxisAlignment=" + this.d + ", crossAxisArrangementSpacing=" + ((Object) LZ.b(this.e)) + ", maxItemsInMainAxis=" + this.f + ", maxLines=" + this.g + ", overflow=" + this.h + ')';
    }
}
