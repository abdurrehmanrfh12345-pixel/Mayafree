package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.getmaya.android.R;

/* renamed from: gr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4424gr extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Context P;
    public final /* synthetic */ C8970z12 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4424gr(C8970z12 c8970z12, Context context) {
        super(0);
        this.Q = c8970z12;
        this.P = context;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                Intent type = new Intent("android.intent.action.SEND").setType("text/plain");
                C8970z12 c8970z12 = this.Q;
                Intent putExtra = type.putExtra("android.intent.extra.TEXT", AT0.i("MAYA box \"", c8970z12.b(), "\"\nBox ID: ", c8970z12.a, "\n\nIn the Maya Home app (or Maya → Maya Home) choose \"Add with Box ID\", type this ID and the password I give you."));
                Context context = this.P;
                try {
                    context.startActivity(Intent.createChooser(putExtra, AbstractC8320wQ2.h(context, R.string.toolsui_home_share_box_id, new Object[0])).addFlags(268435456));
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            default:
                Context context2 = this.P;
                Object systemService = context2.getSystemService("clipboard");
                ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("Box ID", this.Q.a));
                }
                Toast.makeText(context2, AbstractC8320wQ2.h(context2, R.string.toolsui_home_id_copied, new Object[0]), 0).show();
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4424gr(Context context, C8970z12 c8970z12) {
        super(0);
        this.P = context;
        this.Q = c8970z12;
    }
}
