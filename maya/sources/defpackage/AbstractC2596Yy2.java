package defpackage;

/* renamed from: Yy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2596Yy2 {
    public static final C0021Ae2 a = new C0021Ae2(C7690tu2.S);

    public static void a(byte[] bArr, int i, int i2, double d) {
        for (int i3 = 0; i3 < i2; i3++) {
            double d2 = i3;
            double d3 = ((6.283185307179586d * d) * d2) / 24000;
            int l = BU2.l((int) ((((Math.sin(d3 * 2.0d) * 0.25d) + Math.sin(d3)) / 1.25d) * (0.5d - (Math.cos((d2 / i2) * 6.283185307179586d) * 0.5d)) * 0.16d * 32767), -32768, 32767);
            int i4 = (i + i3) * 2;
            bArr[i4] = (byte) (l & 255);
            bArr[i4 + 1] = (byte) ((l >> 8) & 255);
        }
    }
}
