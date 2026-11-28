package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: af1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2874af1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3375cf1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2874af1(C3375cf1 c3375cf1, int i) {
        super(0);
        this.O = i;
        this.P = c3375cf1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        List list;
        switch (this.O) {
            case 0:
                C1727Qp1 c1727Qp1 = (C1727Qp1) this.P.h.getValue();
                return (c1727Qp1 == null || (list = (List) c1727Qp1.N) == null) ? new ArrayList() : list;
            case 1:
                String str = this.P.a;
                if (str == null || Uri.parse(str).getFragment() == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                String fragment = Uri.parse(str).getFragment();
                StringBuilder sb = new StringBuilder();
                C3375cf1.a(fragment, sb, arrayList);
                return new C1727Qp1(arrayList, sb.toString());
            case 2:
                String str2 = (String) this.P.j.getValue();
                if (str2 != null) {
                    return Pattern.compile(str2, 2);
                }
                return null;
            case 3:
                C1727Qp1 c1727Qp12 = (C1727Qp1) this.P.h.getValue();
                if (c1727Qp12 != null) {
                    return (String) c1727Qp12.O;
                }
                return null;
            case 4:
                String str3 = this.P.a;
                return Boolean.valueOf((str3 == null || Uri.parse(str3).getQuery() == null) ? false : true);
            case 5:
                this.P.getClass();
                return null;
            case 6:
                String str4 = this.P.c;
                if (str4 != null) {
                    return Pattern.compile(str4, 2);
                }
                return null;
            default:
                C3375cf1 c3375cf1 = this.P;
                c3375cf1.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) c3375cf1.e.getValue()).booleanValue()) {
                    String str5 = c3375cf1.a;
                    Uri parse = Uri.parse(str5);
                    for (String str6 : parse.getQueryParameterNames()) {
                        StringBuilder sb2 = new StringBuilder();
                        List<String> queryParameters = parse.getQueryParameters(str6);
                        if (queryParameters.size() > 1) {
                            throw new IllegalArgumentException(AT0.i("Query parameter ", str6, " must only be present once in ", str5, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                        }
                        String str7 = (String) SK.M(queryParameters);
                        if (str7 == null) {
                            c3375cf1.g = true;
                            str7 = str6;
                        }
                        Matcher matcher = C3375cf1.n.matcher(str7);
                        C2619Ze1 c2619Ze1 = new C2619Ze1();
                        int i = 0;
                        while (matcher.find()) {
                            c2619Ze1.b.add(matcher.group(1));
                            sb2.append(Pattern.quote(str7.substring(i, matcher.start())));
                            sb2.append("(.+?)?");
                            i = matcher.end();
                        }
                        if (i < str7.length()) {
                            sb2.append(Pattern.quote(str7.substring(i)));
                        }
                        c2619Ze1.a = AbstractC2396Xa2.s(sb2.toString(), ".*", "\\E.*\\Q", false);
                        linkedHashMap.put(str6, c2619Ze1);
                    }
                }
                return linkedHashMap;
        }
    }
}
