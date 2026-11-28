package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Vu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2265Vu {
    public static final C6534pH1 d = new C6534pH1("[^a-z]+");
    public final InterfaceC0543Ff0 a = P31.V;
    public final long b = 10000;
    public final C3886ei c = new C3886ei();

    public final void a(long j) {
        while (true) {
            C3886ei c3886ei = this.c;
            if (!(!c3886ei.isEmpty()) || j - ((Number) ((C1727Qp1) c3886ei.first()).N).longValue() <= this.b) {
                return;
            } else {
                c3886ei.o();
            }
        }
    }

    public final synchronized void b(long j, String str) {
        Set c = c(str);
        if (c.isEmpty()) {
            return;
        }
        this.c.h(new C1727Qp1(Long.valueOf(j), c));
        a(j);
    }

    public final Set c(String str) {
        List<String> h = d.h(0, ((String) this.a.l(str)).toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (String str2 : h) {
            StringBuilder sb = new StringBuilder();
            int length = str2.length();
            for (int i = 0; i < length; i++) {
                char charAt = str2.charAt(i);
                if ('a' <= charAt && charAt < '{' && !AbstractC1564Pa2.y("aeiouhy", charAt) && (sb.length() == 0 || AbstractC1564Pa2.N(sb) != charAt)) {
                    sb.append(charAt);
                }
            }
            String sb2 = sb.toString();
            if (sb2.length() < 2) {
                sb2 = null;
            }
            if (sb2 != null) {
                arrayList.add(sb2);
            }
        }
        return SK.t0(arrayList);
    }
}
