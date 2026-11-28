package defpackage;

/* renamed from: Cb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0215Cb0 extends InterfaceC6370od {
    @Override // defpackage.InterfaceC6370od
    default InterfaceC0601Ft2 a(C0897Ip2 c0897Ip2) {
        return new C1476Oe2(this);
    }

    long b(float f, float f2, float f3);

    float c(float f, float f2, float f3, long j);

    float d(float f, float f2, float f3, long j);

    default float e(float f, float f2, float f3) {
        return d(f, f2, f3, b(f, f2, f3));
    }
}
