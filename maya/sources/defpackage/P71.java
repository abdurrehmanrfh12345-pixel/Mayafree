package defpackage;

import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public final class P71 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Set P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P71(Set set, int i) {
        super(1);
        this.O = i;
        this.P = set;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(this.P.contains(Long.valueOf(((O71) obj).a)));
            case 1:
                return Boolean.valueOf(this.P.contains(Long.valueOf(((O71) obj).a)));
            case 2:
                TB tb = (TB) obj;
                Locale locale = Locale.ROOT;
                String str = tb.a;
                return "- " + str + (this.P.contains(str.toLowerCase(locale)) ? " [installed]" : "") + ": " + tb.b;
            case 3:
                return Boolean.valueOf(!this.P.contains((String) obj));
            default:
                return Boolean.valueOf(!this.P.contains(((C1612Pm2) obj).a));
        }
    }
}
