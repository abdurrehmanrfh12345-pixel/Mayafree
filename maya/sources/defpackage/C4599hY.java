package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: hY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4599hY extends ViewOutlineProvider {
    public final /* synthetic */ int a;

    public /* synthetic */ C4599hY(int i) {
        this.a = i;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 2:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 3:
                if (!(view instanceof C7444sv2) || (outline2 = ((C7444sv2) view).R) == null) {
                    return;
                }
                outline.set(outline2);
                return;
            default:
                outline.set(((C7194rv2) view).R.b());
                return;
        }
    }
}
