package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;

/* renamed from: Ws1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2363Ws1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Context P;
    public final /* synthetic */ C6315oP0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2363Ws1(C7797uL c7797uL, Context context, C6315oP0 c6315oP0) {
        super(0);
        this.P = context;
        this.Q = c6315oP0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object rk1;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.P;
        C6315oP0 c6315oP0 = this.Q;
        switch (this.O) {
            case 0:
                try {
                    c6315oP0.b(((MediaProjectionManager) context.getSystemService("media_projection")).createScreenCaptureIntent());
                } catch (Throwable unused) {
                }
                return c0589Fq2;
            default:
                if (context.getPackageManager().canRequestPackageInstalls()) {
                    C7892ui2 c7892ui2 = C7892ui2.a;
                    C7892ui2.e(context, context);
                } else {
                    try {
                        c6315oP0.b(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                        rk1 = c0589Fq2;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (SK1.a(rk1) != null) {
                        try {
                            context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                        } catch (Throwable unused2) {
                        }
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2363Ws1(Context context, C6315oP0 c6315oP0) {
        super(0);
        this.P = context;
        this.Q = c6315oP0;
    }
}
