package defpackage;

import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: zL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9048zL0 {
    public static final C9048zL0 a = new Object();

    public final void a(EditorInfo editorInfo, C8298wL0 c8298wL0) {
        C8298wL0 c8298wL02 = C8298wL0.P;
        if (TX2.b(c8298wL0, C8298wL0.P)) {
            editorInfo.hintLocales = null;
            return;
        }
        ArrayList arrayList = new ArrayList(UK.t(c8298wL0, 10));
        Iterator<E> it = c8298wL0.iterator();
        while (it.hasNext()) {
            arrayList.add(((C8048vL0) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
