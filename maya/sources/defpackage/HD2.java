package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class HD2 implements InterfaceC6659pm2 {
    public static final SimpleDateFormat c = new SimpleDateFormat("dd MMM, EEE HH:mm", Locale.US);
    public final Context a;
    public final List b = TK.m("read_page", "recall_episodes", "note_outcome", "list_procedures", "forget_procedure");

    public HD2(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return AbstractC6140ni.v(new JSONObject[]{!(C4526hF2.W.n(this.a).F().isEmpty() ^ true) ? null : C0573Fm2.a("read_page"), C0573Fm2.a("recall_episodes"), C0573Fm2.a("note_outcome"), C0573Fm2.a("list_procedures"), C0573Fm2.a("forget_procedure")});
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        return KX2.h(AbstractC7349sY.b, new GD2(str, this, jSONObject, null), cs);
    }
}
