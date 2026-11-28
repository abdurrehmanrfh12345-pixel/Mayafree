package defpackage;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* renamed from: Gh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0654Gh implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ C0654Gh(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = this.b;
        switch (this.a) {
            case 0:
                Map map = AbstractC0862Ih.a;
                return AbstractC6467p03.b((Comparable) AbstractC0862Ih.b((C9127zf) obj2, str).N, (Comparable) AbstractC0862Ih.b((C9127zf) obj, str).N);
            default:
                String name = ((C1837Rr) obj2).getName();
                Locale locale = Locale.ROOT;
                return AbstractC6467p03.b(Boolean.valueOf(TX2.b(name, str.toLowerCase(locale))), Boolean.valueOf(TX2.b(((C1837Rr) obj).getName(), str.toLowerCase(locale))));
        }
    }
}
