package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: Fz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0623Fz0 {
    public final String a;
    public final String b;
    public final boolean c;
    public final C5756mA1 d;
    public final String e;
    public final EnumC0831Hz0 f;
    public final String g;
    public final long h;
    public final long i;
    public final String j;

    public /* synthetic */ C0623Fz0(String str, String str2, boolean z, C5756mA1 c5756mA1, String str3, EnumC0831Hz0 enumC0831Hz0, String str4, long j, long j2, int i) {
        this(str, str2, z, c5756mA1, str3, enumC0831Hz0, (i & 64) != 0 ? null : str4, j, j2, (String) null);
    }

    public static C0623Fz0 a(C0623Fz0 c0623Fz0, String str, String str2, boolean z, C5756mA1 c5756mA1, String str3, EnumC0831Hz0 enumC0831Hz0, String str4, long j, long j2, String str5, int i) {
        return new C0623Fz0((i & 1) != 0 ? c0623Fz0.a : str, (i & 2) != 0 ? c0623Fz0.b : str2, (i & 4) != 0 ? c0623Fz0.c : z, (i & 8) != 0 ? c0623Fz0.d : c5756mA1, (i & 16) != 0 ? c0623Fz0.e : str3, (i & 32) != 0 ? c0623Fz0.f : enumC0831Hz0, (i & 64) != 0 ? c0623Fz0.g : str4, (i & 128) != 0 ? c0623Fz0.h : j, (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c0623Fz0.i : j2, (i & 512) != 0 ? c0623Fz0.j : str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0623Fz0)) {
            return false;
        }
        C0623Fz0 c0623Fz0 = (C0623Fz0) obj;
        return TX2.b(this.a, c0623Fz0.a) && TX2.b(this.b, c0623Fz0.b) && this.c == c0623Fz0.c && TX2.b(this.d, c0623Fz0.d) && TX2.b(this.e, c0623Fz0.e) && this.f == c0623Fz0.f && TX2.b(this.g, c0623Fz0.g) && this.h == c0623Fz0.h && this.i == c0623Fz0.i && TX2.b(this.j, c0623Fz0.j);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (this.f.hashCode() + AbstractC2628Zg2.i((this.d.hashCode() + AbstractC2628Zg2.h((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c)) * 31, this.e, 31)) * 31;
        String str2 = this.g;
        int b = YK1.b(this.i, YK1.b(this.h, (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.j;
        return b + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Invite(key=");
        sb.append(this.a);
        sb.append(", inviteId=");
        sb.append(this.b);
        sb.append(", outgoing=");
        sb.append(this.c);
        sb.append(", peer=");
        sb.append(this.d);
        sb.append(", game=");
        sb.append(this.e);
        sb.append(", status=");
        sb.append(this.f);
        sb.append(", room=");
        sb.append(this.g);
        sb.append(", startedAtMs=");
        sb.append(this.h);
        sb.append(", expiresAtMs=");
        sb.append(this.i);
        sb.append(", failCode=");
        return AbstractC6454oy.g(sb, this.j, ")");
    }

    public C0623Fz0(String str, String str2, boolean z, C5756mA1 c5756mA1, String str3, EnumC0831Hz0 enumC0831Hz0, String str4, long j, long j2, String str5) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = c5756mA1;
        this.e = str3;
        this.f = enumC0831Hz0;
        this.g = str4;
        this.h = j;
        this.i = j2;
        this.j = str5;
    }
}
