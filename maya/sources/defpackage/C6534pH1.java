package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: pH1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6534pH1 implements Serializable {
    public final Pattern N;

    public C6534pH1(Pattern pattern) {
        this.N = pattern;
    }

    public static C3577dT0 b(C6534pH1 c6534pH1, CharSequence charSequence) {
        return YV2.a(c6534pH1.N.matcher(charSequence), 0, charSequence);
    }

    public static C1590Ph0 c(C6534pH1 c6534pH1, CharSequence charSequence) {
        c6534pH1.getClass();
        int i = 0;
        if (charSequence.length() >= 0) {
            return new C1590Ph0(0, new C7491t7(c6534pH1, charSequence, i, 1), C6284oH1.V);
        }
        StringBuilder h = AbstractC1815Rl1.h("Start index out of bounds: ", 0, ", input length: ");
        h.append(charSequence.length());
        throw new IndexOutOfBoundsException(h.toString());
    }

    public final boolean a(CharSequence charSequence) {
        return this.N.matcher(charSequence).find();
    }

    public final C3577dT0 d(String str) {
        Matcher matcher = this.N.matcher(str);
        if (matcher.matches()) {
            return new C3577dT0(matcher, str);
        }
        return null;
    }

    public final boolean e(CharSequence charSequence) {
        return this.N.matcher(charSequence).matches();
    }

    public final String f(CharSequence charSequence, InterfaceC0543Ff0 interfaceC0543Ff0) {
        int i = 0;
        C3577dT0 a = YV2.a(this.N.matcher(charSequence), 0, charSequence);
        if (a == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, i, a.b().N);
            sb.append((CharSequence) interfaceC0543Ff0.l(a));
            i = a.b().O + 1;
            a = a.c();
            if (i >= length) {
                break;
            }
        } while (a != null);
        if (i < length) {
            sb.append(charSequence, i, length);
        }
        return sb.toString();
    }

    public final String g(CharSequence charSequence, String str) {
        return this.N.matcher(charSequence).replaceAll(str);
    }

    public final List h(int i, CharSequence charSequence) {
        AbstractC1564Pa2.b0(i);
        Matcher matcher = this.N.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return Collections.singletonList(charSequence.toString());
        }
        int i2 = 10;
        if (i > 0 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = i - 1;
        int i4 = 0;
        do {
            arrayList.add(charSequence.subSequence(i4, matcher.start()).toString());
            i4 = matcher.end();
            if (i3 >= 0 && arrayList.size() == i3) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(i4, charSequence.length()).toString());
        return arrayList;
    }

    public final String toString() {
        return this.N.toString();
    }

    public C6534pH1(String str) {
        this(Pattern.compile(str));
    }

    public C6534pH1(String str, EnumC6784qH1 enumC6784qH1) {
        this(Pattern.compile(str, C0779Hm0.b(enumC6784qH1.N)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6534pH1(String str, Set set) {
        this(Pattern.compile(str, C0779Hm0.b(r0)));
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((EnumC6784qH1) it.next()).N;
        }
    }
}
