package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.getmaya.android.R;
import java.io.File;

/* renamed from: wZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8353wZ extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ C2848aZ Q;
    public final /* synthetic */ File R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8353wZ(Context context, C2848aZ c2848aZ, File file, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = c2848aZ;
        this.R = file;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object rk1;
        switch (this.O) {
            case 0:
                Context context = this.P;
                try {
                    C2848aZ c2848aZ = this.Q;
                    File file = this.R;
                    c2848aZ.getClass();
                    context.startActivity(new Intent("android.intent.action.VIEW").setDataAndType(c2848aZ.j(file), C2848aZ.d(file)).addFlags(268435457).addFlags(268435456));
                } catch (Exception unused) {
                    Toast.makeText(context, AbstractC8320wQ2.h(context, R.string.settings_safety_docs_no_app_open, new Object[0]), 0).show();
                }
                return C0589Fq2.a;
            default:
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                Context context2 = this.P;
                C2848aZ c2848aZ2 = this.Q;
                File file2 = this.R;
                try {
                    c2848aZ2.getClass();
                    context2.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType(C2848aZ.d(file2)).putExtra("android.intent.extra.STREAM", c2848aZ2.j(file2)).putExtra("android.intent.extra.SUBJECT", file2.getName()).addFlags(1), "Document bhejo").addFlags(268435456));
                    rk1 = c0589Fq2;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (SK1.a(rk1) != null) {
                    Toast.makeText(context2, AbstractC8320wQ2.h(context2, R.string.settings_safety_docs_share_failed, new Object[0]), 0).show();
                }
                return c0589Fq2;
        }
    }
}
