package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* loaded from: classes.dex */
public final class YZ1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ C8105vZ1 Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YZ1(Context context, C8105vZ1 c8105vZ1, String str, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = c8105vZ1;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                String str = this.Q.b;
                Context context = this.P;
                if (!AbstractC5466l02.k(context, str)) {
                    AbstractC5466l02.g(context, this.R);
                }
                return C0589Fq2.a;
            default:
                String str2 = this.Q.b;
                Context context2 = this.P;
                try {
                    ((ClipboardManager) context2.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Site link", str2));
                } catch (Throwable unused) {
                }
                AbstractC5466l02.g(context2, this.R);
                return C0589Fq2.a;
        }
    }
}
