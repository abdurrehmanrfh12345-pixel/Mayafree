package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: xz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8707xz {
    public final I70 a;
    public final int b;
    public final int c;
    public final float d;
    public final boolean e;
    public final EnumC2343Wn1 f;
    public final List g;
    public final String h;

    public C8707xz(I70 i70, int i, int i2, float f, boolean z, EnumC2343Wn1 enumC2343Wn1, List list, String str) {
        this.a = i70;
        this.b = i;
        this.c = i2;
        this.d = f;
        this.e = z;
        this.f = enumC2343Wn1;
        this.g = list;
        this.h = str;
    }

    public static C8707xz a(C8707xz c8707xz, I70 i70, int i, int i2, float f, boolean z, EnumC2343Wn1 enumC2343Wn1, ArrayList arrayList, String str, int i3) {
        I70 i702 = (i3 & 1) != 0 ? c8707xz.a : i70;
        int i4 = (i3 & 2) != 0 ? c8707xz.b : i;
        int i5 = (i3 & 4) != 0 ? c8707xz.c : i2;
        float f2 = (i3 & 8) != 0 ? c8707xz.d : f;
        boolean z2 = (i3 & 16) != 0 ? c8707xz.e : z;
        EnumC2343Wn1 enumC2343Wn12 = (i3 & 32) != 0 ? c8707xz.f : enumC2343Wn1;
        List list = (i3 & 64) != 0 ? c8707xz.g : arrayList;
        String str2 = (i3 & 128) != 0 ? c8707xz.h : str;
        c8707xz.getClass();
        return new C8707xz(i702, i4, i5, f2, z2, enumC2343Wn12, list, str2);
    }

    public final String b() {
        return this.h;
    }

    public final EnumC2343Wn1 c() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8707xz)) {
            return false;
        }
        C8707xz c8707xz = (C8707xz) obj;
        return this.a == c8707xz.a && this.b == c8707xz.b && this.c == c8707xz.c && Float.compare(this.d, c8707xz.d) == 0 && this.e == c8707xz.e && this.f == c8707xz.f && TX2.b(this.g, c8707xz.g) && TX2.b(this.h, c8707xz.h);
    }

    public final int hashCode() {
        int d = IB0.d(this.b, this.a.hashCode() * 31, 31);
        int i = this.c;
        int h = AbstractC2628Zg2.h(AbstractC3830eU.g(this.d, (d + (i == 0 ? 0 : AbstractC8195vw.C(i))) * 31, 31), 31, this.e);
        EnumC2343Wn1 enumC2343Wn1 = this.f;
        int d2 = AbstractC8232w42.d(this.g, (h + (enumC2343Wn1 == null ? 0 : enumC2343Wn1.hashCode())) * 31, 31);
        String str = this.h;
        return d2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CaptureUi(step=");
        sb.append(this.a);
        sb.append(", taken=");
        sb.append(this.b);
        sb.append(", hint=");
        sb.append(AbstractC3830eU.t(this.c));
        sb.append(", progress=");
        sb.append(this.d);
        sb.append(", aligned=");
        sb.append(this.e);
        sb.append(", result=");
        sb.append(this.f);
        sb.append(", live=");
        sb.append(this.g);
        sb.append(", cameraError=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }

    public /* synthetic */ C8707xz() {
        this(I70.N, 0, 0, 0.0f, false, null, H30.N, null);
    }
}
