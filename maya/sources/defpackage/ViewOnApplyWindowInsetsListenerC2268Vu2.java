package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;

/* renamed from: Vu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC2268Vu2 implements View.OnApplyWindowInsetsListener {
    public C5523lE2 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ InterfaceC2115Ui1 c;

    public ViewOnApplyWindowInsetsListenerC2268Vu2(View view, InterfaceC2115Ui1 interfaceC2115Ui1) {
        this.b = view;
        this.c = interfaceC2115Ui1;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C5523lE2 c = C5523lE2.c(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        InterfaceC2115Ui1 interfaceC2115Ui1 = this.c;
        if (i < 30) {
            AbstractC2372Wu2.a(windowInsets, this.b);
            if (c.equals(this.a)) {
                return ((RunnableC0199Bx0) interfaceC2115Ui1).a(view, c).b();
            }
        }
        this.a = c;
        C5523lE2 a = ((RunnableC0199Bx0) interfaceC2115Ui1).a(view, c);
        if (i >= 30) {
            return a.b();
        }
        Field field = AbstractC3941ev2.a;
        AbstractC2164Uu2.c(view);
        return a.b();
    }
}
