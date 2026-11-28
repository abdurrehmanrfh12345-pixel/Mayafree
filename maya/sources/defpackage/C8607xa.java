package defpackage;

import android.view.PointerIcon;
import android.view.View;

/* renamed from: xa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8607xa {
    public static final C8607xa a = new Object();

    public final void a(View view, LA1 la1) {
        PointerIcon systemIcon = la1 instanceof C1357Nb ? PointerIcon.getSystemIcon(view.getContext(), ((C1357Nb) la1).b) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (TX2.b(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
