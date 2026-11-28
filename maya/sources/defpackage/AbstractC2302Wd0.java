package defpackage;

/* renamed from: Wd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2302Wd0 {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile C8494x72 b = new C8494x72(0);
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.f((int) 115.0f, new C2406Xd0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.f((int) 130.0f, new C2406Xd0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.f((int) 150.0f, new C2406Xd0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.f((int) 180.0f, new C2406Xd0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.f((int) 200.0f, new C2406Xd0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.e(0) / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static InterfaceC2198Vd0 a(float f) {
        float e;
        InterfaceC2198Vd0 interfaceC2198Vd0;
        if (f < 1.03f) {
            return null;
        }
        int i = (int) (f * 100.0f);
        InterfaceC2198Vd0 interfaceC2198Vd02 = (InterfaceC2198Vd0) b.d(i);
        if (interfaceC2198Vd02 != null) {
            return interfaceC2198Vd02;
        }
        C8494x72 c8494x72 = b;
        if (c8494x72.N) {
            AbstractC6817qP2.a(c8494x72);
        }
        int a2 = AbstractC3539dJ2.a(c8494x72.Q, i, c8494x72.O);
        if (a2 >= 0) {
            return (InterfaceC2198Vd0) b.h(a2);
        }
        int i2 = -(a2 + 1);
        int i3 = i2 - 1;
        if (i2 >= b.g()) {
            C2406Xd0 c2406Xd0 = new C2406Xd0(new float[]{1.0f}, new float[]{f});
            b(f, c2406Xd0);
            return c2406Xd0;
        }
        float[] fArr = a;
        if (i3 < 0) {
            interfaceC2198Vd0 = new C2406Xd0(fArr, fArr);
            e = 1.0f;
        } else {
            e = b.e(i3) / 100.0f;
            interfaceC2198Vd0 = (InterfaceC2198Vd0) b.h(i3);
        }
        float e2 = b.e(i2) / 100.0f;
        float max = (Math.max(0.0f, Math.min(1.0f, e == e2 ? 0.0f : (f - e) / (e2 - e))) * 1.0f) + 0.0f;
        InterfaceC2198Vd0 interfaceC2198Vd03 = (InterfaceC2198Vd0) b.h(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f2 = fArr[i4];
            float b2 = interfaceC2198Vd0.b(f2);
            fArr2[i4] = ((interfaceC2198Vd03.b(f2) - b2) * max) + b2;
        }
        C2406Xd0 c2406Xd02 = new C2406Xd0(fArr, fArr2);
        b(f, c2406Xd02);
        return c2406Xd02;
    }

    public static void b(float f, C2406Xd0 c2406Xd0) {
        synchronized (c) {
            C8494x72 clone = b.clone();
            clone.f((int) (f * 100.0f), c2406Xd0);
            b = clone;
        }
    }
}
