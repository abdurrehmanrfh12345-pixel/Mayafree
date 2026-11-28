package defpackage;

import java.security.MessageDigest;
import java.util.List;

/* renamed from: qB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6758qB {
    public final int[] a;
    public final int[] b;
    public final boolean[] c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;

    public C6758qB(int[] iArr, int[] iArr2, boolean[] zArr, int i, boolean z, int i2, int i3, int i4) {
        this.a = iArr;
        this.b = iArr2;
        this.c = zArr;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public final String a() {
        String j;
        StringBuilder sb = new StringBuilder("carrom1 turn=");
        sb.append(this.f);
        sb.append(" win=");
        int i = this.g;
        sb.append(i >= 0 ? String.valueOf(i) : "-");
        sb.append(" queen=");
        boolean[] zArr = this.c;
        if (zArr[18]) {
            j = "b";
        } else {
            boolean z = this.e;
            int i2 = this.d;
            j = z ? AbstractC4244g8.j("c", i2) : AbstractC4244g8.j("p", i2);
        }
        sb.append(j);
        for (int i3 = 0; i3 < 19; i3++) {
            sb.append(' ');
            sb.append(i3);
            sb.append('=');
            if (zArr[i3]) {
                sb.append(this.a[i3]);
                sb.append(',');
                sb.append(this.b[i3]);
            } else {
                sb.append('-');
            }
        }
        return sb.toString();
    }

    public final boolean b() {
        return this.g >= 0;
    }

    public final String c() {
        List list = C3504dB.a;
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(a().getBytes(GC.a));
        StringBuilder sb = new StringBuilder(16);
        int i = 0;
        while (i < 8) {
            byte b = digest[i];
            sb.append("0123456789abcdef".charAt((b & 255) >> 4));
            i = AbstractC5894mj.c("0123456789abcdef", b & 15, sb, i, 1);
        }
        return sb.toString();
    }

    public final int d(int i) {
        int i2 = 0;
        int i3 = i == 0 ? 0 : 9;
        int i4 = i3 + 9;
        while (i3 < i4) {
            if (!this.c[i3]) {
                i2++;
            }
            i3++;
        }
        return i2;
    }

    public final boolean e(int i) {
        return (this.c[18] || this.e || this.d != i) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6758qB) {
            C6758qB c6758qB = (C6758qB) obj;
            if (c6758qB.a().equals(a()) && c6758qB.h == this.h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a();
    }
}
