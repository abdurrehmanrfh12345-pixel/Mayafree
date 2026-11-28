package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class EJ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MJ1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EJ1(MJ1 mj1, CS cs) {
        super(2, cs);
        this.R = mj1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((EJ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new EJ1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List<DJ1> h = this.R.a.h();
        if (h.isEmpty()) {
            return AbstractC8195vw.s("success", "message", "Koi report format save nahi hai. Settings → WhatsApp groups & reports me add ho sakta hai, ya user format bol de to main `save_report_format` se save kar dun.", true);
        }
        ArrayList arrayList = new ArrayList(UK.t(h, 10));
        for (DJ1 dj1 : h) {
            C6534pH1 c6534pH1 = AbstractC8791yJ1.a;
            List e = AbstractC8791yJ1.e(dj1.e);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : e) {
                if (AbstractC8791yJ1.a((String) obj2) == null) {
                    arrayList2.add(obj2);
                }
            }
            long j = dj1.g;
            String s = j == 0 ? "kabhi nahi bheji" : AbstractC5894mj.s("last ", AbstractC3830eU.i(j, new SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.ENGLISH)));
            String str = dj1.d ? " (group)" : "";
            String R = SK.R(arrayList2, ", ", null, null, null, 62);
            if (R.length() == 0) {
                R = "kuch nahi";
            }
            arrayList.add("- " + dj1.b + " → " + dj1.c + str + "; chahiye: " + ((Object) R) + "; " + s);
        }
        return AbstractC8195vw.s("success", "message", "Saved report formats:\n".concat(SK.R(arrayList, "\n", null, null, null, 62)), true);
    }
}
