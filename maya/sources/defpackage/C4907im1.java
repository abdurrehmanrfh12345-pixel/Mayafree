package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* renamed from: im1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4907im1 implements InterfaceC6659pm2 {
    public static final List c = TK.m("query", "setting", "name", "page", "key", "q");
    public final Context a;
    public final List b = Collections.singletonList("open_setting");

    public C4907im1(Context context) {
        this.a = context;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x01b6 -> B:11:0x01b9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object d(defpackage.C4907im1 r20, defpackage.AU1 r21, java.lang.String r22, defpackage.CS r23) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4907im1.d(im1, AU1, java.lang.String, CS):java.lang.Object");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return Collections.singletonList(C0573Fm2.a("open_setting"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        return KX2.h(AbstractC7349sY.b, new C4155fm1(this, jSONObject, null), cs);
    }
}
