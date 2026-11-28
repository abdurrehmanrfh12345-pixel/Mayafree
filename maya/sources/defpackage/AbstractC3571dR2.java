package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Base64;
import android.util.Xml;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: dR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3571dR2 {
    public static final long a() {
        return Thread.currentThread().getId();
    }

    public static C3928es1 b(String str) {
        Object rk1;
        JSONArray optJSONArray;
        EnumC5932ms1 enumC5932ms1;
        C3928es1 c3928es1;
        JSONArray jSONArray;
        List list;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        EnumC5932ms1 enumC5932ms12 = null;
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("jobs")) == null) {
            return null;
        }
        C3928es1 c3928es12 = new C3928es1();
        int length = optJSONArray.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("id");
                String optString2 = optJSONObject.optString("state");
                EnumC5932ms1[] values = EnumC5932ms1.values();
                int length2 = values.length;
                int i3 = i;
                while (true) {
                    if (i3 >= length2) {
                        enumC5932ms1 = enumC5932ms12;
                        break;
                    }
                    EnumC5932ms1 enumC5932ms13 = values[i3];
                    if (TX2.b(enumC5932ms13.N, optString2)) {
                        enumC5932ms1 = enumC5932ms13;
                        break;
                    }
                    i3++;
                }
                if (enumC5932ms1 != null && !AbstractC2396Xa2.p(optString)) {
                    LinkedHashMap linkedHashMap = c3928es12.a;
                    String optString3 = optJSONObject.optString("task");
                    int optInt = optJSONObject.optInt("steps");
                    List g = g(optJSONObject.optJSONArray("last"));
                    long optLong = optJSONObject.optLong("started");
                    long optLong2 = optJSONObject.optLong("news");
                    long optLong3 = optJSONObject.optLong("ended");
                    String optString4 = optJSONObject.optString("text");
                    c3928es1 = c3928es12;
                    Double valueOf = Double.valueOf(optJSONObject.optDouble("took", 0.0d));
                    if (!(!Double.isNaN(r9))) {
                        valueOf = null;
                    }
                    double doubleValue = valueOf != null ? valueOf.doubleValue() : 0.0d;
                    boolean optBoolean = optJSONObject.optBoolean("told");
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("seqs");
                    if (optJSONArray2 == null) {
                        jSONArray = optJSONArray;
                        list = H30.N;
                    } else {
                        C9204zy0 v = BU2.v(i, optJSONArray2.length());
                        jSONArray = optJSONArray;
                        ArrayList arrayList = new ArrayList(UK.t(v, 10));
                        C8954yy0 it = v.iterator();
                        while (it.P) {
                            arrayList.add(Integer.valueOf(optJSONArray2.optInt(it.a())));
                        }
                        list = arrayList;
                    }
                    linkedHashMap.put(optString, new C3677ds1(optString, optString3, enumC5932ms1, optInt, g, optLong, optLong2, optLong3, optString4, doubleValue, optBoolean, list, optJSONObject.optBoolean("hidden"), optJSONObject.optString("asked"), optJSONObject.optString("pending_req")));
                    i2++;
                    c3928es12 = c3928es1;
                    optJSONArray = jSONArray;
                    enumC5932ms12 = null;
                    i = 0;
                }
            }
            jSONArray = optJSONArray;
            c3928es1 = c3928es12;
            i2++;
            c3928es12 = c3928es1;
            optJSONArray = jSONArray;
            enumC5932ms12 = null;
            i = 0;
        }
        C3928es1 c3928es13 = c3928es12;
        Iterator it2 = g(jSONObject.optJSONArray("answered")).iterator();
        while (it2.hasNext()) {
            C3928es1 c3928es14 = c3928es13;
            c3928es14.b.add((String) it2.next());
            c3928es13 = c3928es14;
        }
        return c3928es13;
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                if (z && sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(charAt);
                z = false;
            } else {
                z = true;
            }
        }
        return sb.toString();
    }

    public static InterfaceC1782Rd0 d(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (xmlResourceParser.getName().equals("font-family")) {
            TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC8271wE1.b);
            String string = obtainAttributes.getString(0);
            String string2 = obtainAttributes.getString(4);
            String string3 = obtainAttributes.getString(5);
            int resourceId = obtainAttributes.getResourceId(1, 0);
            int integer = obtainAttributes.getInteger(2, 1);
            int integer2 = obtainAttributes.getInteger(3, 500);
            String string4 = obtainAttributes.getString(6);
            obtainAttributes.recycle();
            if (string != null && string2 != null && string3 != null) {
                while (xmlResourceParser.next() != 3) {
                    f(xmlResourceParser);
                }
                return new C2094Ud0(new C6484p5(string, string2, string3, e(resources, resourceId)), integer, integer2, string4);
            }
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray obtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC8271wE1.c);
                        int i = obtainAttributes2.getInt(obtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == obtainAttributes2.getInt(obtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i2 = obtainAttributes2.hasValue(9) ? 9 : 3;
                        String string5 = obtainAttributes2.getString(obtainAttributes2.hasValue(7) ? 7 : 4);
                        int i3 = obtainAttributes2.getInt(i2, 0);
                        int i4 = obtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = obtainAttributes2.getResourceId(i4, 0);
                        String string6 = obtainAttributes2.getString(i4);
                        obtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            f(xmlResourceParser);
                        }
                        arrayList.add(new C1990Td0(i, i3, resourceId2, string6, string5, z));
                    } else {
                        f(xmlResourceParser);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new C1886Sd0((C1990Td0[]) arrayList.toArray(new C1990Td0[0]));
            }
        } else {
            f(xmlResourceParser);
        }
        return null;
    }

    public static List e(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (AbstractC1678Qd0.a(obtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    public static void f(XmlResourceParser xmlResourceParser) {
        int i = 1;
        while (i > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static List g(JSONArray jSONArray) {
        if (jSONArray == null) {
            return H30.N;
        }
        C9204zy0 v = BU2.v(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        C8954yy0 it = v.iterator();
        while (it.P) {
            String optString = jSONArray.optString(it.a());
            if (!(!AbstractC2396Xa2.p(optString))) {
                optString = null;
            }
            if (optString != null) {
                arrayList.add(optString);
            }
        }
        return arrayList;
    }
}
