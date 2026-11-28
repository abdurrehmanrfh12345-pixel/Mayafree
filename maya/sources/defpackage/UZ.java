package defpackage;

import java.util.Locale;

/* loaded from: classes.dex */
public final class UZ {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public UZ(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final String a() {
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(charAt);
                z = false;
            } else if (!z) {
                sb.append(' ');
                z = true;
            }
        }
        return AbstractC4244g8.l(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UZ)) {
            return false;
        }
        UZ uz = (UZ) obj;
        return TX2.b(this.a, uz.a) && TX2.b(this.b, uz.b) && TX2.b(this.c, uz.c) && TX2.b(this.d, uz.d) && TX2.b(this.e, uz.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(recipient=");
        sb.append(this.a);
        sb.append(", about=");
        sb.append(this.b);
        sb.append(", tone=");
        sb.append(this.c);
        sb.append(", length=");
        sb.append(this.d);
        sb.append(", language=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
