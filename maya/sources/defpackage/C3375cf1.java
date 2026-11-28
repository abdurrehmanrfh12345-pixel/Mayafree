package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: cf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3375cf1 {
    public static final Pattern m = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final Pattern n = Pattern.compile("\\{(.+?)\\}");
    public final String a;
    public final ArrayList b;
    public final String c;
    public final C0021Ae2 d;
    public final C0021Ae2 e;
    public final InterfaceC6021nE0 f;
    public boolean g;
    public final InterfaceC6021nE0 h;
    public final InterfaceC6021nE0 i;
    public final InterfaceC6021nE0 j;
    public final C0021Ae2 k;
    public final boolean l;

    public C3375cf1(String str) {
        this.a = str;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.d = new C0021Ae2(new C2874af1(this, 6));
        this.e = new C0021Ae2(new C2874af1(this, 4));
        this.f = AbstractC3102bZ2.d(new C2874af1(this, 7));
        this.h = AbstractC3102bZ2.d(new C2874af1(this, 1));
        this.i = AbstractC3102bZ2.d(new C2874af1(this, 0));
        this.j = AbstractC3102bZ2.d(new C2874af1(this, 3));
        this.k = new C0021Ae2(new C2874af1(this, 2));
        new C0021Ae2(new C2874af1(this, 5));
        StringBuilder sb = new StringBuilder("^");
        if (!m.matcher(str).find()) {
            sb.append("http[s]?://");
        }
        Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(str);
        matcher.find();
        a(str.substring(0, matcher.start()), sb, arrayList);
        this.l = (AbstractC1564Pa2.x(sb, ".*", false) || AbstractC1564Pa2.x(sb, "([^/]+?)", false)) ? false : true;
        sb.append("($|(\\?(.)*)|(\\#(.)*))");
        this.c = AbstractC2396Xa2.s(sb.toString(), ".*", "\\E.*\\Q", false);
    }

    public static void a(String str, StringBuilder sb, ArrayList arrayList) {
        Matcher matcher = n.matcher(str);
        int i = 0;
        while (matcher.find()) {
            arrayList.add(matcher.group(1));
            if (matcher.start() > i) {
                sb.append(Pattern.quote(str.substring(i, matcher.start())));
            }
            sb.append("([^/]+?)");
            i = matcher.end();
        }
        if (i < str.length()) {
            sb.append(Pattern.quote(str.substring(i)));
        }
    }

    public final boolean b(Matcher matcher, Bundle bundle, Map map) {
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            String str = (String) next;
            String decode = Uri.decode(matcher.group(i2));
            AbstractC8232w42.l(map.get(str));
            try {
                bundle.putString(str, decode);
                arrayList2.add(C0589Fq2.a);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(Uri uri, Bundle bundle, Map map) {
        ArrayList arrayList;
        Iterator it;
        String query;
        loop0: for (Map.Entry entry : ((Map) this.f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            C2619Ze1 c2619Ze1 = (C2619Ze1) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = Collections.singletonList(query);
            }
            if (queryParameters != null) {
                for (String str2 : queryParameters) {
                    String str3 = c2619Ze1.a;
                    Matcher matcher = str3 != null ? Pattern.compile(str3, 32).matcher(str2) : null;
                    int i = 0;
                    if (matcher == null || !matcher.matches()) {
                        return false;
                    }
                    Bundle bundle2 = new Bundle();
                    try {
                        ArrayList arrayList2 = c2619Ze1.b;
                        arrayList = new ArrayList(UK.t(arrayList2, 10));
                        it = arrayList2.iterator();
                    } catch (IllegalArgumentException unused) {
                    }
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            TK.s();
                            throw null;
                            break loop0;
                        }
                        String str4 = (String) next;
                        String group = matcher.group(i2);
                        if (group == null) {
                            group = "";
                        }
                        try {
                            AbstractC8232w42.l(map.get(str4));
                            if (!bundle.containsKey(str4)) {
                                if (!group.equals('{' + str4 + '}')) {
                                    bundle2.putString(str4, group);
                                }
                            }
                            arrayList.add(C0589Fq2.a);
                            i = i2;
                        } catch (IllegalArgumentException unused2) {
                        }
                    }
                    bundle.putAll(bundle2);
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C3375cf1)) {
            return false;
        }
        return TX2.b(this.a, ((C3375cf1) obj).a) && TX2.b(null, null) && TX2.b(null, null);
    }

    public final int hashCode() {
        String str = this.a;
        return (str != null ? str.hashCode() : 0) * 961;
    }
}
