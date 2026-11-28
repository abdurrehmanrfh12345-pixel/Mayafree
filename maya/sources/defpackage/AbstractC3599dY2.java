package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.getmaya.android.R;
import java.util.concurrent.CancellationException;

/* renamed from: dY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3599dY2 {
    public static C2494Xz0 a() {
        return new C2494Xz0(null);
    }

    public static final void b(InterfaceC5580lT interfaceC5580lT, CancellationException cancellationException) {
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC5580lT.P(C1779Rc1.S);
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.g(cancellationException);
        }
    }

    public static final Object c(InterfaceC1974Sz0 interfaceC1974Sz0, CS cs) {
        interfaceC1974Sz0.g(null);
        Object r0 = interfaceC1974Sz0.r0(cs);
        return r0 == EnumC7579tT.N ? r0 : C0589Fq2.a;
    }

    public static final void d(InterfaceC5580lT interfaceC5580lT) {
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC5580lT.P(C1779Rc1.S);
        if (interfaceC1974Sz0 != null && !interfaceC1974Sz0.c()) {
            throw interfaceC1974Sz0.W();
        }
    }

    public static final InterfaceC1974Sz0 e(InterfaceC5580lT interfaceC5580lT) {
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC5580lT.P(C1779Rc1.S);
        if (interfaceC1974Sz0 != null) {
            return interfaceC1974Sz0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + interfaceC5580lT).toString());
    }

    public static BY f(InterfaceC1974Sz0 interfaceC1974Sz0, boolean z, AbstractC2749aA0 abstractC2749aA0, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        if (interfaceC1974Sz0 instanceof C5004jA0) {
            return ((C5004jA0) interfaceC1974Sz0).b0(z, z2, abstractC2749aA0);
        }
        return interfaceC1974Sz0.y(z, z2, new U9(1, abstractC2749aA0, InterfaceC2074Ty0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 8));
    }

    public static final boolean g(InterfaceC5580lT interfaceC5580lT) {
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC5580lT.P(C1779Rc1.S);
        if (interfaceC1974Sz0 != null) {
            return interfaceC1974Sz0.c();
        }
        return true;
    }

    public static boolean h(Context context, String str) {
        Object rk1;
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)).addFlags(268435456));
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        boolean z = !(rk1 instanceof RK1);
        if (!z) {
            String X = AbstractC1564Pa2.X("mailto:", str);
            try {
                ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya", X));
                Toast.makeText(context, AbstractC8320wQ2.h(context, R.string.shell_comp_link_copied, X), 1).show();
            } catch (Throwable unused) {
            }
        }
        return z;
    }
}
