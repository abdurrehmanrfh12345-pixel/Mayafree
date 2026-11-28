package defpackage;

import android.graphics.Bitmap;
import androidx.security.crypto.MasterKey;

/* renamed from: lT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5582lT1 {
    public final EnumC1120Kt1 a;
    public final EnumC4330gT1 b;
    public final C4079fT1 c;
    public final float d;
    public final int e;
    public final Bitmap f;
    public final String g;
    public final EnumC4330gT1 h;
    public final String i;
    public final String j;

    public C5582lT1(EnumC1120Kt1 enumC1120Kt1, EnumC4330gT1 enumC4330gT1, C4079fT1 c4079fT1, float f, int i, Bitmap bitmap, String str, EnumC4330gT1 enumC4330gT12, String str2, String str3) {
        this.a = enumC1120Kt1;
        this.b = enumC4330gT1;
        this.c = c4079fT1;
        this.d = f;
        this.e = i;
        this.f = bitmap;
        this.g = str;
        this.h = enumC4330gT12;
        this.i = str2;
        this.j = str3;
    }

    public static C5582lT1 a(C5582lT1 c5582lT1, EnumC1120Kt1 enumC1120Kt1, EnumC4330gT1 enumC4330gT1, C4079fT1 c4079fT1, float f, int i, Bitmap bitmap, String str, EnumC4330gT1 enumC4330gT12, String str2, String str3, int i2) {
        EnumC1120Kt1 enumC1120Kt12 = (i2 & 1) != 0 ? c5582lT1.a : enumC1120Kt1;
        EnumC4330gT1 enumC4330gT13 = (i2 & 2) != 0 ? c5582lT1.b : enumC4330gT1;
        C4079fT1 c4079fT12 = (i2 & 4) != 0 ? c5582lT1.c : c4079fT1;
        float f2 = (i2 & 8) != 0 ? c5582lT1.d : f;
        int i3 = (i2 & 16) != 0 ? c5582lT1.e : i;
        Bitmap bitmap2 = (i2 & 32) != 0 ? c5582lT1.f : bitmap;
        String str4 = (i2 & 64) != 0 ? c5582lT1.g : str;
        EnumC4330gT1 enumC4330gT14 = (i2 & 128) != 0 ? c5582lT1.h : enumC4330gT12;
        String str5 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c5582lT1.i : str2;
        String str6 = (i2 & 512) != 0 ? c5582lT1.j : str3;
        c5582lT1.getClass();
        return new C5582lT1(enumC1120Kt12, enumC4330gT13, c4079fT12, f2, i3, bitmap2, str4, enumC4330gT14, str5, str6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5582lT1)) {
            return false;
        }
        C5582lT1 c5582lT1 = (C5582lT1) obj;
        return this.a == c5582lT1.a && this.b == c5582lT1.b && TX2.b(this.c, c5582lT1.c) && Float.compare(this.d, c5582lT1.d) == 0 && this.e == c5582lT1.e && TX2.b(this.f, c5582lT1.f) && TX2.b(this.g, c5582lT1.g) && this.h == c5582lT1.h && TX2.b(this.i, c5582lT1.i) && TX2.b(this.j, c5582lT1.j);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        EnumC4330gT1 enumC4330gT1 = this.b;
        int hashCode2 = (hashCode + (enumC4330gT1 == null ? 0 : enumC4330gT1.hashCode())) * 31;
        C4079fT1 c4079fT1 = this.c;
        int d = IB0.d(this.e, AbstractC3830eU.g(this.d, (hashCode2 + (c4079fT1 == null ? 0 : c4079fT1.hashCode())) * 31, 31), 31);
        Bitmap bitmap = this.f;
        int hashCode3 = (d + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str = this.g;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        EnumC4330gT1 enumC4330gT12 = this.h;
        int hashCode5 = (hashCode4 + (enumC4330gT12 == null ? 0 : enumC4330gT12.hashCode())) * 31;
        String str2 = this.i;
        int hashCode6 = (hashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        return hashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelfieUi(phase=");
        sb.append(this.a);
        sb.append(", problem=");
        sb.append(this.b);
        sb.append(", face=");
        sb.append(this.c);
        sb.append(", holdProgress=");
        sb.append(this.d);
        sb.append(", countdown=");
        sb.append(this.e);
        sb.append(", shot=");
        sb.append(this.f);
        sb.append(", path=");
        sb.append(this.g);
        sb.append(", timeoutWhy=");
        sb.append(this.h);
        sb.append(", error=");
        sb.append(this.i);
        sb.append(", cameraError=");
        return AbstractC6454oy.g(sb, this.j, ")");
    }

    public /* synthetic */ C5582lT1() {
        this(EnumC1120Kt1.N, null, null, 0.0f, 0, null, null, null, null, null);
    }
}
