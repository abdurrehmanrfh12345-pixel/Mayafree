package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public abstract class QN2 {
    public static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        b(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(AbstractC7098rX2.h(new HL2(((String) obj).getBytes(XM2.a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof JL2) {
            sb.append(": \"");
            sb.append(AbstractC7098rX2.h((JL2) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof IM2) {
            sb.append(" {");
            c((IM2) obj, sb, i + 2);
            sb.append("\n");
            b(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i3 = i + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(sb, i3, "key", entry.getKey());
        a(sb, i3, "value", entry.getValue());
        sb.append("\n");
        b(i, sb);
        sb.append("}");
    }

    public static void b(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(a, 0, i2);
            i -= i2;
        }
    }

    public static void c(AbstractC4299gL2 abstractC4299gL2, StringBuilder sb, int i) {
        int i2;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC4299gL2.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (true) {
            i2 = 3;
            if (i3 >= length) {
                break;
            }
            Method method3 = declaredMethods[i3];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i3++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i2);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                a(sb, i, substring.substring(0, substring.length() - 4), IM2.f(method2, abstractC4299gL2, new Object[0]));
            } else if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i, substring.substring(0, substring.length() - 3), IM2.f(method, abstractC4299gL2, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object f = IM2.f(method4, abstractC4299gL2, new Object[0]);
                    if (method5 != null) {
                        if (!((Boolean) IM2.f(method5, abstractC4299gL2, new Object[0])).booleanValue()) {
                        }
                        a(sb, i, substring, f);
                    } else if (f instanceof Boolean) {
                        if (!((Boolean) f).booleanValue()) {
                        }
                        a(sb, i, substring, f);
                    } else if (f instanceof Integer) {
                        if (((Integer) f).intValue() == 0) {
                        }
                        a(sb, i, substring, f);
                    } else if (f instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) f).floatValue()) == 0) {
                        }
                        a(sb, i, substring, f);
                    } else if (f instanceof Double) {
                        if (Double.doubleToRawLongBits(((Double) f).doubleValue()) == 0) {
                        }
                        a(sb, i, substring, f);
                    } else {
                        if (f instanceof String) {
                            equals = f.equals("");
                        } else if (f instanceof JL2) {
                            equals = f.equals(JL2.O);
                        } else if (f instanceof AbstractC4299gL2) {
                            if (f == ((IM2) ((IM2) ((AbstractC4299gL2) f)).m(6, null))) {
                            }
                            a(sb, i, substring, f);
                        } else {
                            if ((f instanceof Enum) && ((Enum) f).ordinal() == 0) {
                            }
                            a(sb, i, substring, f);
                        }
                        if (equals) {
                        }
                        a(sb, i, substring, f);
                    }
                }
            }
            i2 = 3;
        }
        if (abstractC4299gL2 instanceof BM2) {
            Iterator c = ((BM2) abstractC4299gL2).zzb.c();
            while (c.hasNext()) {
                Map.Entry entry2 = (Map.Entry) c.next();
                ((DM2) entry2.getKey()).getClass();
                a(sb, i, AbstractC5894mj.i("[", 0, "]"), entry2.getValue());
            }
        }
        C6317oP2 c6317oP2 = ((IM2) abstractC4299gL2).zzc;
        if (c6317oP2 != null) {
            for (int i4 = 0; i4 < c6317oP2.a; i4++) {
                a(sb, i, String.valueOf(c6317oP2.b[i4] >>> 3), c6317oP2.c[i4]);
            }
        }
    }
}
