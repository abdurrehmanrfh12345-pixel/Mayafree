package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* renamed from: dP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3562dP1 {
    public static final LinkedHashMap a = new LinkedHashMap();
    public static final HashMap b = new HashMap();
    public static XO1 c;

    public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String obj;
        String obj2;
        String obj3;
        StringBuilder sb = new StringBuilder();
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        String str2 = "-";
        if (viewIdResourceName == null) {
            viewIdResourceName = "-";
        }
        sb.append(viewIdResourceName);
        sb.append('|');
        CharSequence className = accessibilityNodeInfo.getClassName();
        if (className == null) {
            className = "-";
        }
        sb.append(className);
        sb.append('|');
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || (obj3 = text.toString()) == null || (str = AbstractC1564Pa2.s0(obj3).toString()) == null) {
            str = "-";
        }
        sb.append(str);
        sb.append('|');
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (obj = contentDescription.toString()) != null && (obj2 = AbstractC1564Pa2.s0(obj).toString()) != null) {
            str2 = obj2;
        }
        sb.append(str2);
        return sb.toString();
    }

    public static void b() {
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            linkedHashMap.clear();
            b.clear();
            c = null;
        }
    }
}
