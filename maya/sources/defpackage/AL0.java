package defpackage;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class AL0 {
    public static final AL0 a = new Object();

    public final Object a(C8298wL0 c8298wL0) {
        ArrayList arrayList = new ArrayList(UK.t(c8298wL0, 10));
        Iterator<E> it = c8298wL0.iterator();
        while (it.hasNext()) {
            arrayList.add(((C8048vL0) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(C6116nc c6116nc, C8298wL0 c8298wL0) {
        ArrayList arrayList = new ArrayList(UK.t(c8298wL0, 10));
        Iterator<E> it = c8298wL0.iterator();
        while (it.hasNext()) {
            arrayList.add(((C8048vL0) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        c6116nc.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
