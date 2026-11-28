package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* renamed from: d02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3461d02 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ OZ1 Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3461d02(Context context, LZ1 lz1, String str, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = lz1;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        String str = this.R;
        Context context = this.P;
        OZ1 oz1 = this.Q;
        switch (this.O) {
            case 0:
                if (!AbstractC5466l02.k(context, ((LZ1) oz1).d)) {
                    AbstractC5466l02.g(context, str);
                }
                return c0589Fq2;
            default:
                String str2 = ((LZ1) oz1).d;
                C9169zp1 c9169zp1 = AbstractC5466l02.a;
                try {
                    ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Site link", str2));
                } catch (Throwable unused) {
                }
                AbstractC5466l02.g(context, str);
                return c0589Fq2;
        }
    }
}
