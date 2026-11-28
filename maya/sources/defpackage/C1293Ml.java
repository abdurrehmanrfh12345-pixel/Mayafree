package defpackage;

import android.util.Size;

/* renamed from: Ml, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1293Ml {
    public final int a;
    public final EnumC1780Rc2 b;
    public final long c;

    public C1293Ml(int i, EnumC1780Rc2 enumC1780Rc2, long j) {
        if (i == 0) {
            throw new NullPointerException("Null configType");
        }
        this.a = i;
        this.b = enumC1780Rc2;
        this.c = j;
    }

    public static C1293Ml a(int i, int i2, Size size, C1917Sl c1917Sl) {
        int i3 = i2 == 35 ? 2 : i2 == 256 ? 3 : i2 == 32 ? 4 : 1;
        EnumC1780Rc2 enumC1780Rc2 = EnumC1780Rc2.NOT_SUPPORT;
        int a = AbstractC6716q02.a(size);
        if (i == 1) {
            if (a <= AbstractC6716q02.a((Size) c1917Sl.b.get(Integer.valueOf(i2)))) {
                enumC1780Rc2 = EnumC1780Rc2.s720p;
            } else {
                if (a <= AbstractC6716q02.a((Size) c1917Sl.d.get(Integer.valueOf(i2)))) {
                    enumC1780Rc2 = EnumC1780Rc2.s1440p;
                }
            }
        } else if (a <= AbstractC6716q02.a(c1917Sl.a)) {
            enumC1780Rc2 = EnumC1780Rc2.VGA;
        } else if (a <= AbstractC6716q02.a(c1917Sl.c)) {
            enumC1780Rc2 = EnumC1780Rc2.PREVIEW;
        } else if (a <= AbstractC6716q02.a(c1917Sl.e)) {
            enumC1780Rc2 = EnumC1780Rc2.RECORD;
        } else {
            if (a <= AbstractC6716q02.a((Size) c1917Sl.f.get(Integer.valueOf(i2)))) {
                enumC1780Rc2 = EnumC1780Rc2.MAXIMUM;
            } else {
                Size size2 = (Size) c1917Sl.g.get(Integer.valueOf(i2));
                if (size2 != null) {
                    if (a <= size2.getHeight() * size2.getWidth()) {
                        enumC1780Rc2 = EnumC1780Rc2.ULTRA_MAXIMUM;
                    }
                }
            }
        }
        return new C1293Ml(i3, enumC1780Rc2, 0L);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1293Ml)) {
            return false;
        }
        C1293Ml c1293Ml = (C1293Ml) obj;
        return AbstractC8195vw.a(this.a, c1293Ml.a) && this.b.equals(c1293Ml.b) && this.c == c1293Ml.c;
    }

    public final int hashCode() {
        int C = (((AbstractC8195vw.C(this.a) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        return C ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceConfig{configType=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RAW" : "JPEG" : "YUV" : "PRIV");
        sb.append(", configSize=");
        sb.append(this.b);
        sb.append(", streamUseCase=");
        return AbstractC5894mj.h(this.c, "}", sb);
    }
}
