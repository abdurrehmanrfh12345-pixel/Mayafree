package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import org.json.JSONObject;

/* renamed from: mv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5944mv1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5944mv1(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5944mv1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5944mv1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C4625he1 c4625he1 = C6444ov1.a;
        SharedPreferences.Editor edit = C6444ov1.d(this.R).edit();
        List list = AbstractC7943uv1.a;
        return Boolean.valueOf(edit.putString("pin_waits", new JSONObject().put("f", 0).put("w", 0L).put("sw", 0L).put("se", 0L).put("b", 0L).toString()).commit());
    }
}
