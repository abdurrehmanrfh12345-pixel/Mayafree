package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: sJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7291sJ1 {
    public static final C6534pH1 a = new C6534pH1("\\s*\\(\\d+\\s+[^)]*\\)\\s*$");
    public static final C6534pH1 b = new C6534pH1("[^\\p{L}\\p{M}\\p{N}]+");

    public static String a(String str) {
        List h = b.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : h) {
            String str2 = (String) obj;
            int i = 0;
            while (true) {
                if (i >= str2.length()) {
                    break;
                }
                if (Character.isLetterOrDigit(str2.charAt(i))) {
                    arrayList.add(obj);
                    break;
                }
                i++;
            }
        }
        return SK.R(arrayList, " ", null, null, null, 62);
    }
}
