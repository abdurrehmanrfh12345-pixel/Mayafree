package defpackage;

import android.media.MediaFormat;
import android.util.Size;

/* renamed from: Wl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2333Wl implements Y30 {
    public final String a;
    public final int b;
    public final int c;
    public final Size d;
    public final int e;
    public final C2437Xl f;
    public final int g;
    public final int h;
    public final int i;

    public C2333Wl(String str, int i, int i2, Size size, int i3, C2437Xl c2437Xl, int i4, int i5, int i6) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = size;
        this.e = i3;
        this.f = c2437Xl;
        this.g = i4;
        this.h = i5;
        this.i = i6;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Vl, java.lang.Object] */
    public static C2229Vl d() {
        ?? obj = new Object();
        obj.b = -1;
        obj.h = 1;
        obj.e = 2130708361;
        obj.f = C2437Xl.d;
        return obj;
    }

    @Override // defpackage.Y30
    public final int a() {
        return this.c;
    }

    @Override // defpackage.Y30
    public final MediaFormat b() {
        Size size = this.d;
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(this.a, size.getWidth(), size.getHeight());
        createVideoFormat.setInteger("color-format", this.e);
        createVideoFormat.setInteger("bitrate", this.i);
        createVideoFormat.setInteger("frame-rate", this.g);
        createVideoFormat.setInteger("i-frame-interval", this.h);
        int i = this.b;
        if (i != -1) {
            createVideoFormat.setInteger("profile", i);
        }
        C2437Xl c2437Xl = this.f;
        int i2 = c2437Xl.a;
        if (i2 != 0) {
            createVideoFormat.setInteger("color-standard", i2);
        }
        int i3 = c2437Xl.b;
        if (i3 != 0) {
            createVideoFormat.setInteger("color-transfer", i3);
        }
        int i4 = c2437Xl.c;
        if (i4 != 0) {
            createVideoFormat.setInteger("color-range", i4);
        }
        return createVideoFormat;
    }

    @Override // defpackage.Y30
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2333Wl)) {
            return false;
        }
        C2333Wl c2333Wl = (C2333Wl) obj;
        return this.a.equals(c2333Wl.a) && this.b == c2333Wl.b && AbstractC8195vw.a(this.c, c2333Wl.c) && this.d.equals(c2333Wl.d) && this.e == c2333Wl.e && this.f.equals(c2333Wl.f) && this.g == c2333Wl.g && this.h == c2333Wl.h && this.i == c2333Wl.i;
    }

    public final int hashCode() {
        return ((((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ AbstractC8195vw.C(this.c)) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g) * 1000003) ^ this.h) * 1000003) ^ this.i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoEncoderConfig{mimeType=");
        sb.append(this.a);
        sb.append(", profile=");
        sb.append(this.b);
        sb.append(", inputTimebase=");
        sb.append(AbstractC2628Zg2.B(this.c));
        sb.append(", resolution=");
        sb.append(this.d);
        sb.append(", colorFormat=");
        sb.append(this.e);
        sb.append(", dataSpace=");
        sb.append(this.f);
        sb.append(", frameRate=");
        sb.append(this.g);
        sb.append(", IFrameInterval=");
        sb.append(this.h);
        sb.append(", bitrate=");
        return AbstractC5894mj.m(sb, this.i, "}");
    }
}
