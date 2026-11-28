package defpackage;

import java.util.List;

/* renamed from: am, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2900am implements InterfaceC6481p40 {
    public final int a;
    public final int b;
    public final List c;
    public final List d;
    public final C3397cl e;
    public final C3898el f;

    public C2900am(int i, int i2, List list, List list2, C3397cl c3397cl, C3898el c3898el) {
        this.a = i;
        this.b = i2;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.d = list2;
        this.e = c3397cl;
        if (c3898el == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.f = c3898el;
    }

    @Override // defpackage.InterfaceC6481p40
    public final int a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6481p40
    public final List b() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6481p40
    public final List c() {
        return this.d;
    }

    @Override // defpackage.InterfaceC6481p40
    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2900am)) {
            return false;
        }
        C2900am c2900am = (C2900am) obj;
        if (this.a == c2900am.a && this.b == c2900am.b && this.c.equals(c2900am.c) && this.d.equals(c2900am.d)) {
            C3397cl c3397cl = c2900am.e;
            C3397cl c3397cl2 = this.e;
            if (c3397cl2 != null ? c3397cl2.equals(c3397cl) : c3397cl == null) {
                if (this.f.equals(c2900am.f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        C3397cl c3397cl = this.e;
        return ((hashCode ^ (c3397cl == null ? 0 : c3397cl.hashCode())) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.a + ", recommendedFileFormat=" + this.b + ", audioProfiles=" + this.c + ", videoProfiles=" + this.d + ", defaultAudioProfile=" + this.e + ", defaultVideoProfile=" + this.f + "}";
    }
}
