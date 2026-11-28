package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: Np0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1414Np0 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;

    public C1414Np0(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
        this.j = TX2.b(str, "https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(AbstractC1564Pa2.K(str, ':', length, false, 4) + 1, AbstractC1564Pa2.K(str, '@', 0, false, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.i;
        int K = AbstractC1564Pa2.K(str, '/', length, false, 4);
        return str.substring(K, AbstractC1013Js2.f(K, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.i;
        int K = AbstractC1564Pa2.K(str, '/', length, false, 4);
        int f = AbstractC1013Js2.f(K, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (K < f) {
            int i = K + 1;
            int g = AbstractC1013Js2.g(str, '/', i, f);
            arrayList.add(str.substring(i, g));
            K = g;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int K = AbstractC1564Pa2.K(str, '?', 0, false, 6) + 1;
        return str.substring(K, AbstractC1013Js2.g(str, '#', K, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(length, AbstractC1013Js2.f(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1414Np0) && TX2.b(((C1414Np0) obj).i, this.i);
    }

    public final String f() {
        C1207Lp0 c1207Lp0;
        try {
            c1207Lp0 = new C1207Lp0();
            c1207Lp0.c(this, "/...");
        } catch (IllegalArgumentException unused) {
            c1207Lp0 = null;
        }
        c1207Lp0.b = C1310Mp0.l("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        c1207Lp0.c = C1310Mp0.l("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        return c1207Lp0.a().i;
    }

    public final URI g() {
        String substring;
        C1207Lp0 c1207Lp0 = new C1207Lp0();
        String str = this.a;
        c1207Lp0.a = str;
        c1207Lp0.b = e();
        c1207Lp0.c = a();
        c1207Lp0.d = this.d;
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i2 = this.e;
        c1207Lp0.e = i2 != i ? i2 : -1;
        ArrayList arrayList = c1207Lp0.f;
        arrayList.clear();
        arrayList.addAll(c());
        String d = d();
        c1207Lp0.g = d != null ? C1310Mp0.M(C1310Mp0.l(d, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
        if (this.h == null) {
            substring = null;
        } else {
            String str2 = this.i;
            substring = str2.substring(AbstractC1564Pa2.K(str2, '#', 0, false, 6) + 1);
        }
        c1207Lp0.h = substring;
        String str3 = c1207Lp0.d;
        c1207Lp0.d = str3 != null ? AbstractC1815Rl1.l("[\"<>^`{|}]", str3, "") : null;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.set(i3, C1310Mp0.l((String) arrayList.get(i3), 0, 0, "[]", true, true, false, false, 227));
        }
        ArrayList arrayList2 = c1207Lp0.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                String str4 = (String) arrayList2.get(i4);
                arrayList2.set(i4, str4 != null ? C1310Mp0.l(str4, 0, 0, "\\^`{|}", true, true, true, false, 195) : null);
            }
        }
        String str5 = c1207Lp0.h;
        c1207Lp0.h = str5 != null ? C1310Mp0.l(str5, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 163) : null;
        String c1207Lp02 = c1207Lp0.toString();
        try {
            return new URI(c1207Lp02);
        } catch (URISyntaxException e) {
            try {
                return URI.create(Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").matcher(c1207Lp02).replaceAll(""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return this.i;
    }
}
